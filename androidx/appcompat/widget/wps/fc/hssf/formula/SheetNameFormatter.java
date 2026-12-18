package androidx.appcompat.widget.wps.fc.hssf.formula;

import androidx.appcompat.widget.wps.fc.ss.SpreadsheetVersion;
import androidx.appcompat.widget.wps.fc.ss.util.CellReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class SheetNameFormatter {
    private static final Pattern CELL_REF_PATTERN = Pattern.compile("([A-Za-z]+)([0-9]+)");
    private static final char DELIMITER = '\'';

    private SheetNameFormatter() {
    }

    private static void appendAndEscape(StringBuffer stringBuffer, String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\'') {
                stringBuffer.append(DELIMITER);
            }
            stringBuffer.append(cCharAt);
        }
    }

    public static void appendFormat(StringBuffer stringBuffer, String str) {
        if (!needsDelimiting(str)) {
            stringBuffer.append(str);
            return;
        }
        stringBuffer.append(DELIMITER);
        appendAndEscape(stringBuffer, str);
        stringBuffer.append(DELIMITER);
    }

    public static void appendFormat(StringBuffer stringBuffer, String str, String str2) {
        if (!(needsDelimiting(str) || needsDelimiting(str2))) {
            stringBuffer.append('[');
            stringBuffer.append(str);
            stringBuffer.append(']');
            stringBuffer.append(str2);
            return;
        }
        stringBuffer.append(DELIMITER);
        stringBuffer.append('[');
        appendAndEscape(stringBuffer, str.replace('[', '(').replace(']', ')'));
        stringBuffer.append(']');
        appendAndEscape(stringBuffer, str2);
        stringBuffer.append(DELIMITER);
    }

    public static boolean cellReferenceIsWithinRange(String str, String str2) {
        return CellReference.cellReferenceIsWithinRange(str, str2, SpreadsheetVersion.EXCEL97);
    }

    public static String format(String str) {
        StringBuffer stringBuffer = new StringBuffer(str.length() + 2);
        appendFormat(stringBuffer, str);
        return stringBuffer.toString();
    }

    public static boolean isSpecialChar(char c4) {
        if (Character.isLetterOrDigit(c4)) {
            return false;
        }
        if (c4 != '\t' && c4 != '\n' && c4 != '\r') {
            return (c4 == '.' || c4 == '_') ? false : true;
        }
        throw new RuntimeException("Illegal character (0x" + Integer.toHexString(c4) + ") found in sheet name");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001d  */
    private static boolean nameLooksLikeBooleanLiteral(String str) {
        String str2;
        char cCharAt = str.charAt(0);
        if (cCharAt == 'F') {
            str2 = "FALSE";
        } else {
            if (cCharAt != 'T') {
                if (cCharAt == 'f') {
                    str2 = "FALSE";
                } else if (cCharAt != 't') {
                    return false;
                }
            }
            str2 = "TRUE";
        }
        return str2.equalsIgnoreCase(str);
    }

    public static boolean nameLooksLikePlainCellReference(String str) {
        Matcher matcher = CELL_REF_PATTERN.matcher(str);
        if (matcher.matches()) {
            return cellReferenceIsWithinRange(matcher.group(1), matcher.group(2));
        }
        return false;
    }

    private static boolean needsDelimiting(String str) {
        int length = str.length();
        if (length < 1) {
            throw new RuntimeException("Zero length string is an invalid sheet name");
        }
        if (Character.isDigit(str.charAt(0))) {
            return true;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (isSpecialChar(str.charAt(i10))) {
                return true;
            }
        }
        return (Character.isLetter(str.charAt(0)) && Character.isDigit(str.charAt(length - 1)) && nameLooksLikePlainCellReference(str)) || nameLooksLikeBooleanLiteral(str);
    }
}
