package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.codec.a;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class FunctionMetadataReader {
    private static final String[] DIGIT_ENDING_FUNCTION_NAMES;
    private static final Set DIGIT_ENDING_FUNCTION_NAMES_SET;
    private static final String ELLIPSIS = "...";
    private static final String METADATA_FILE_NAME = "functionMetadata.txt";
    private static final Pattern TAB_DELIM_PATTERN = Pattern.compile("\t");
    private static final Pattern SPACE_DELIM_PATTERN = Pattern.compile(" ");
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];

    static {
        String[] strArr = {"LOG10", "ATAN2", "DAYS360", "SUMXMY2", "SUMX2MY2", "SUMX2PY2"};
        DIGIT_ENDING_FUNCTION_NAMES = strArr;
        DIGIT_ENDING_FUNCTION_NAMES_SET = new HashSet(Arrays.asList(strArr));
    }

    public static FunctionMetadataRegistry createRegistry() {
        InputStream resourceAsStream = FunctionMetadataReader.class.getResourceAsStream(METADATA_FILE_NAME);
        if (resourceAsStream == null) {
            throw new RuntimeException("resource 'functionMetadata.txt' not found");
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(resourceAsStream, "UTF-8"));
            FunctionDataBuilder functionDataBuilder = new FunctionDataBuilder(400);
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        return functionDataBuilder.build();
                    }
                    if (line.length() >= 1 && line.charAt(0) != '#' && line.trim().length() >= 1) {
                        processLine(functionDataBuilder, line);
                    }
                } catch (IOException e4) {
                    throw new RuntimeException(e4);
                }
            }
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static boolean isDash(String str) {
        return str.length() == 1 && str.charAt(0) == '-';
    }

    private static int parseInt(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new RuntimeException(a.i("Value '", str, "' could not be parsed as an integer"));
        }
    }

    private static byte parseOperandTypeCode(String str) {
        if (str.length() != 1) {
            throw new RuntimeException(a.i("Bad operand type code format '", str, "' expected single char"));
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == 'A') {
            return (byte) 64;
        }
        if (cCharAt == 'R') {
            return (byte) 0;
        }
        if (cCharAt == 'V') {
            return (byte) 32;
        }
        StringBuilder sbF = d.f("Unexpected operand type code '", str, "' (");
        sbF.append((int) str.charAt(0));
        sbF.append(")");
        throw new IllegalArgumentException(sbF.toString());
    }

    private static byte[] parseOperandTypeCodes(String str) {
        if (str.length() >= 1 && !isDash(str)) {
            String[] strArrSplit = SPACE_DELIM_PATTERN.split(str);
            int length = strArrSplit.length;
            if (ELLIPSIS.equals(strArrSplit[length - 1])) {
                length--;
            }
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                bArr[i10] = parseOperandTypeCode(strArrSplit[i10]);
            }
            return bArr;
        }
        return EMPTY_BYTE_ARRAY;
    }

    private static byte parseReturnTypeCode(String str) {
        if (str.length() == 0) {
            return (byte) 0;
        }
        return parseOperandTypeCode(str);
    }

    private static void processLine(FunctionDataBuilder functionDataBuilder, String str) {
        String[] strArrSplit = TAB_DELIM_PATTERN.split(str, -2);
        if (strArrSplit.length != 8) {
            throw new RuntimeException(a.i("Bad line format '", str, "' - expected 8 data fields"));
        }
        int i10 = parseInt(strArrSplit[0]);
        String str2 = strArrSplit[1];
        int i11 = parseInt(strArrSplit[2]);
        int i12 = parseInt(strArrSplit[3]);
        byte returnTypeCode = parseReturnTypeCode(strArrSplit[4]);
        byte[] operandTypeCodes = parseOperandTypeCodes(strArrSplit[5]);
        boolean z10 = strArrSplit[7].length() > 0;
        validateFunctionName(str2);
        functionDataBuilder.add(i10, str2, i11, i12, returnTypeCode, operandTypeCodes, z10);
    }

    private static void validateFunctionName(String str) {
        int length = str.length() - 1;
        if (Character.isDigit(str.charAt(length))) {
            while (length >= 0 && Character.isDigit(str.charAt(length))) {
                length--;
            }
            if (!DIGIT_ENDING_FUNCTION_NAMES_SET.contains(str)) {
                throw new RuntimeException(a.i("Invalid function name '", str, "' (is footnote number incorrectly appended)"));
            }
        }
    }
}
