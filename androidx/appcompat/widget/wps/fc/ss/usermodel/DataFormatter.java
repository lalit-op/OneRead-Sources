package androidx.appcompat.widget.wps.fc.ss.usermodel;

import a.j;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import androidx.appcompat.widget.wps.ss.util.DateUtil;
import com.google.ads.ADRequestList;
import java.lang.reflect.InvocationTargetException;
import java.math.RoundingMode;
import java.text.DateFormatSymbols;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class DataFormatter {
    private static final String invalidDateTimeString;
    private final DateFormatSymbols dateSymbols;
    private final DecimalFormatSymbols decimalSymbols;
    private Format defaultNumFormat;
    private boolean emulateCsv;
    private final Map<String, Format> formats;
    private final Format generalDecimalNumFormat;
    private final Format generalWholeNumFormat;
    private static final Pattern numPattern = Pattern.compile("[0#]+");
    private static final Pattern daysAsText = Pattern.compile("([d]{3,})", 2);
    private static final Pattern amPmPattern = Pattern.compile("((A|P)[M/P]*)", 2);
    private static final Pattern specialPatternGroup = Pattern.compile("(\\[\\$[^-\\]]*-[0-9A-Z]+\\])");
    private static final Pattern colorPattern = Pattern.compile("(\\[BLACK\\])|(\\[BLUE\\])|(\\[CYAN\\])|(\\[GREEN\\])|(\\[MAGENTA\\])|(\\[RED\\])|(\\[WHITE\\])|(\\[YELLOW\\])|(\\[COLOR\\s*\\d\\])|(\\[COLOR\\s*[0-5]\\d\\])", 2);

    public static final class ConstantStringFormat extends Format {

        /* JADX INFO: renamed from: df, reason: collision with root package name */
        private static final DecimalFormat f2530df = DataFormatter.createIntegerOnlyFormat("##########");
        private final String str;

        public ConstantStringFormat(String str) {
            this.str = str;
        }

        @Override // java.text.Format
        public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
            stringBuffer.append(this.str);
            return stringBuffer;
        }

        @Override // java.text.Format
        public Object parseObject(String str, ParsePosition parsePosition) {
            return f2530df.parseObject(str, parsePosition);
        }
    }

    public static final class PhoneFormat extends Format {
        public static final Format instance = new PhoneFormat();

        /* JADX INFO: renamed from: df, reason: collision with root package name */
        private static final DecimalFormat f2531df = DataFormatter.createIntegerOnlyFormat("##########");

        private PhoneFormat() {
        }

        public static String format(Number number) {
            String str = f2531df.format(number);
            StringBuffer stringBuffer = new StringBuffer();
            int length = str.length();
            if (length <= 4) {
                return str;
            }
            int i10 = length - 4;
            String strSubstring = str.substring(i10, length);
            int i11 = length - 7;
            String strSubstring2 = str.substring(Math.max(0, i11), i10);
            String strSubstring3 = str.substring(Math.max(0, length - 10), Math.max(0, i11));
            if (strSubstring3 != null && strSubstring3.trim().length() > 0) {
                stringBuffer.append('(');
                stringBuffer.append(strSubstring3);
                stringBuffer.append(") ");
            }
            if (strSubstring2 != null && strSubstring2.trim().length() > 0) {
                stringBuffer.append(strSubstring2);
                stringBuffer.append('-');
            }
            stringBuffer.append(strSubstring);
            return stringBuffer.toString();
        }

        @Override // java.text.Format
        public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
            stringBuffer.append(format((Number) obj));
            return stringBuffer;
        }

        @Override // java.text.Format
        public Object parseObject(String str, ParsePosition parsePosition) {
            return f2531df.parseObject(str, parsePosition);
        }
    }

    public static final class SSNFormat extends Format {
        public static final Format instance = new SSNFormat();

        /* JADX INFO: renamed from: df, reason: collision with root package name */
        private static final DecimalFormat f2532df = DataFormatter.createIntegerOnlyFormat("000000000");

        private SSNFormat() {
        }

        public static String format(Number number) {
            String str = f2532df.format(number);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str.substring(0, 3));
            stringBuffer.append('-');
            stringBuffer.append(str.substring(3, 5));
            stringBuffer.append('-');
            stringBuffer.append(str.substring(5, 9));
            return stringBuffer.toString();
        }

        @Override // java.text.Format
        public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
            stringBuffer.append(format((Number) obj));
            return stringBuffer;
        }

        @Override // java.text.Format
        public Object parseObject(String str, ParsePosition parsePosition) {
            return f2532df.parseObject(str, parsePosition);
        }
    }

    public static final class ZipPlusFourFormat extends Format {
        public static final Format instance = new ZipPlusFourFormat();

        /* JADX INFO: renamed from: df, reason: collision with root package name */
        private static final DecimalFormat f2533df = DataFormatter.createIntegerOnlyFormat("000000000");

        private ZipPlusFourFormat() {
        }

        public static String format(Number number) {
            String str = f2533df.format(number);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str.substring(0, 5));
            stringBuffer.append('-');
            stringBuffer.append(str.substring(5, 9));
            return stringBuffer.toString();
        }

        @Override // java.text.Format
        public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
            stringBuffer.append(format((Number) obj));
            return stringBuffer;
        }

        @Override // java.text.Format
        public Object parseObject(String str, ParsePosition parsePosition) {
            return f2533df.parseObject(str, parsePosition);
        }
    }

    static {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 255; i10++) {
            sb2.append('#');
        }
        invalidDateTimeString = sb2.toString();
    }

    public DataFormatter() {
        this(false);
    }

    public DataFormatter(Locale locale) {
        this.emulateCsv = false;
        this.dateSymbols = new DateFormatSymbols(locale);
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(locale);
        this.decimalSymbols = decimalFormatSymbols;
        this.generalWholeNumFormat = new DecimalFormat("#", decimalFormatSymbols);
        this.generalDecimalNumFormat = new DecimalFormat("#.##########", decimalFormatSymbols);
        this.formats = new HashMap();
        Format format = ZipPlusFourFormat.instance;
        addFormat("00000\\-0000", format);
        addFormat("00000-0000", format);
        Format format2 = PhoneFormat.instance;
        addFormat("[<=9999999]###\\-####;\\(###\\)\\ ###\\-####", format2);
        addFormat("[<=9999999]###-####;(###) ###-####", format2);
        addFormat("###\\-####;\\(###\\)\\ ###\\-####", format2);
        addFormat("###-####;(###) ###-####", format2);
        Format format3 = SSNFormat.instance;
        addFormat("000\\-00\\-0000", format3);
        addFormat("000-00-0000", format3);
    }

    public DataFormatter(Locale locale, boolean z10) {
        this(locale);
        this.emulateCsv = z10;
    }

    public DataFormatter(boolean z10) {
        this(Locale.getDefault());
        this.emulateCsv = z10;
    }

    private String cleanFormatForNumber(String str) {
        StringBuffer stringBuffer = new StringBuffer(str);
        int i10 = 0;
        if (this.emulateCsv) {
            for (int i11 = 0; i11 < stringBuffer.length(); i11++) {
                char cCharAt = stringBuffer.charAt(i11);
                if ((cCharAt == '_' || cCharAt == '*' || cCharAt == '?') && (i11 <= 0 || stringBuffer.charAt(i11 - 1) != '\\')) {
                    if (cCharAt == '?') {
                        stringBuffer.setCharAt(i11, ' ');
                    } else if (i11 < stringBuffer.length() - 1) {
                        if (cCharAt == '_') {
                            stringBuffer.setCharAt(i11 + 1, ' ');
                        } else {
                            stringBuffer.deleteCharAt(i11 + 1);
                        }
                        stringBuffer.deleteCharAt(i11);
                    }
                }
            }
        } else {
            for (int i12 = 0; i12 < stringBuffer.length(); i12++) {
                char cCharAt2 = stringBuffer.charAt(i12);
                if ((cCharAt2 == '_' || cCharAt2 == '*') && (i12 <= 0 || stringBuffer.charAt(i12 - 1) != '\\')) {
                    if (i12 < stringBuffer.length() - 1) {
                        stringBuffer.deleteCharAt(i12 + 1);
                    }
                    stringBuffer.deleteCharAt(i12);
                }
            }
        }
        while (i10 < stringBuffer.length()) {
            char cCharAt3 = stringBuffer.charAt(i10);
            if (cCharAt3 == '\\' || cCharAt3 == '\"' || (cCharAt3 == '+' && i10 > 0 && stringBuffer.charAt(i10 - 1) == 'E')) {
                stringBuffer.deleteCharAt(i10);
                i10--;
            }
            i10++;
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:58:0x010c A[PHI: r3
  0x010c: PHI (r3v16 char) = (r3v15 char), (r3v15 char), (r3v17 char), (r3v17 char) binds: [B:48:0x00f8, B:50:0x00fc, B:53:0x0101, B:55:0x0105] A[DONT_GENERATE, DONT_INLINE]] */
    private Format createDateFormat(String str, double d) {
        String strReplaceAll = str.replaceAll("\\\\-", "-").replaceAll("\\\\,", ",").replaceAll("\\\\\\.", ".").replaceAll("\\\\ ", " ").replaceAll("\\\\/", PackagingURIHelper.FORWARD_SLASH_STRING).replaceAll(";@", "").replaceAll("\"/\"", PackagingURIHelper.FORWARD_SLASH_STRING);
        Matcher matcher = amPmPattern.matcher(strReplaceAll);
        boolean z10 = false;
        while (matcher.find()) {
            strReplaceAll = matcher.replaceAll("@");
            matcher = amPmPattern.matcher(strReplaceAll);
            z10 = true;
        }
        String strReplaceAll2 = strReplaceAll.replaceAll("@", "a");
        Matcher matcher2 = daysAsText.matcher(strReplaceAll2);
        if (matcher2.find()) {
            strReplaceAll2 = matcher2.replaceAll(matcher2.group(0).toUpperCase().replaceAll("D", "E"));
        }
        StringBuffer stringBuffer = new StringBuffer();
        char[] charArray = strReplaceAll2.toCharArray();
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        boolean z12 = true;
        for (char c4 : charArray) {
            if (c4 != '[' || z11) {
                if (c4 == ']' && z11) {
                    stringBuffer.append(c4);
                    z11 = false;
                } else if (z11) {
                    if (c4 == 'h' || c4 == 'H') {
                        stringBuffer.append('H');
                    } else if (c4 == 'm' || c4 == 'M') {
                        stringBuffer.append('m');
                    } else if (c4 == 's' || c4 == 'S') {
                        stringBuffer.append('s');
                    } else {
                        stringBuffer.append(c4);
                    }
                } else if (c4 == 'h' || c4 == 'H') {
                    if (z10) {
                        stringBuffer.append('h');
                    } else {
                        stringBuffer.append('H');
                    }
                } else if (c4 != 'm' && c4 != 'M') {
                    if (c4 == 's' || c4 == 'S') {
                        stringBuffer.append('s');
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            int iIntValue = ((Integer) arrayList.get(i10)).intValue();
                            if (stringBuffer.charAt(iIntValue) == 'M') {
                                stringBuffer.replace(iIntValue, iIntValue + 1, ADRequestList.ORDER_M);
                            }
                        }
                        arrayList.clear();
                    } else if (Character.isLetter(c4)) {
                        arrayList.clear();
                        char c10 = 'y';
                        if (c4 == 'y' || c4 == 'Y') {
                            stringBuffer.append(c10);
                        } else {
                            c10 = 'd';
                            if (c4 == 'd' || c4 == 'D') {
                                stringBuffer.append(c10);
                            } else {
                                stringBuffer.append(c4);
                            }
                        }
                    } else {
                        stringBuffer.append(c4);
                    }
                    z12 = true;
                } else if (z12) {
                    stringBuffer.append('M');
                    arrayList.add(Integer.valueOf(stringBuffer.length() - 1));
                } else {
                    stringBuffer.append('m');
                }
            } else {
                stringBuffer.append(c4);
                z11 = true;
            }
            z12 = false;
        }
        try {
            return new ExcelStyleDateFormatter(stringBuffer.toString(), this.dateSymbols);
        } catch (IllegalArgumentException unused) {
            return getDefaultFormat(d);
        }
    }

    private Format createFormat(double d, int i10, String str) {
        String strGroup;
        int iIndexOf;
        Matcher matcher = colorPattern.matcher(str);
        String strReplaceAll = str;
        while (matcher.find() && (iIndexOf = strReplaceAll.indexOf((strGroup = matcher.group()))) != -1) {
            String str2 = strReplaceAll.substring(0, iIndexOf) + strReplaceAll.substring(strGroup.length() + iIndexOf);
            if (str2.equals(strReplaceAll)) {
                break;
            }
            matcher = colorPattern.matcher(str2);
            strReplaceAll = str2;
        }
        while (true) {
            Matcher matcher2 = specialPatternGroup.matcher(strReplaceAll);
            if (!matcher2.find()) {
                break;
            }
            String strGroup2 = matcher2.group();
            String strSubstring = strGroup2.substring(strGroup2.indexOf(36) + 1, strGroup2.indexOf(45));
            if (strSubstring.indexOf(36) > -1) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(strSubstring.substring(0, strSubstring.indexOf(36)));
                stringBuffer.append('\\');
                stringBuffer.append(strSubstring.substring(strSubstring.indexOf(36), strSubstring.length()));
                strSubstring = stringBuffer.toString();
            }
            strReplaceAll = matcher2.replaceAll(strSubstring);
        }
        if (strReplaceAll == null || strReplaceAll.trim().length() == 0) {
            return getDefaultFormat(d);
        }
        if (DateUtil.isADateFormat(i10, strReplaceAll) && DateUtil.isValidExcelDate(d)) {
            return createDateFormat(strReplaceAll, d);
        }
        if (numPattern.matcher(strReplaceAll).find()) {
            return createNumberFormat(strReplaceAll, d);
        }
        if (this.emulateCsv) {
            return new ConstantStringFormat(cleanFormatForNumber(strReplaceAll));
        }
        return null;
    }

    public static DecimalFormat createIntegerOnlyFormat(String str) {
        DecimalFormat decimalFormat = new DecimalFormat(str);
        decimalFormat.setParseIntegerOnly(true);
        return decimalFormat;
    }

    private Format createNumberFormat(String str, double d) {
        try {
            DecimalFormat decimalFormat = new DecimalFormat(cleanFormatForNumber(str), this.decimalSymbols);
            setExcelStyleRoundingMode(decimalFormat);
            return decimalFormat;
        } catch (IllegalArgumentException unused) {
            return getDefaultFormat(d);
        }
    }

    private Format getDefaultFormat(double d) {
        Format format = this.defaultNumFormat;
        if (format != null) {
            return format;
        }
        return isWholeNumber(d) ? this.generalWholeNumFormat : this.generalDecimalNumFormat;
    }

    private Format getFormat(double d, int i10, String str) {
        int iIndexOf = str.indexOf(59);
        int iLastIndexOf = str.lastIndexOf(59);
        if (iIndexOf != -1 && iIndexOf != iLastIndexOf) {
            int iIndexOf2 = str.indexOf(59, iIndexOf + 1);
            if (iIndexOf2 == iLastIndexOf) {
                str = d == 0.0d ? str.substring(iLastIndexOf + 1) : str.substring(0, iLastIndexOf);
            } else {
                str = d == 0.0d ? str.substring(iIndexOf2 + 1, iLastIndexOf) : str.substring(0, iIndexOf2);
            }
        }
        if (this.emulateCsv && d == 0.0d && str.contains("#") && !str.contains("0")) {
            str = str.replaceAll("#", "");
        }
        Format format = this.formats.get(str);
        if (format != null) {
            return format;
        }
        if ("General".equalsIgnoreCase(str) || "@".equals(str)) {
            return isWholeNumber(d) ? this.generalWholeNumFormat : this.generalDecimalNumFormat;
        }
        Format formatCreateFormat = createFormat(d, i10, str);
        this.formats.put(str, formatCreateFormat);
        return formatCreateFormat;
    }

    private Format getFormat(ICell iCell) {
        if (iCell.getCellStyle() == null) {
            return null;
        }
        short dataFormat = iCell.getCellStyle().getDataFormat();
        String dataFormatString = iCell.getCellStyle().getDataFormatString();
        if (dataFormatString == null || dataFormatString.trim().length() == 0) {
            return null;
        }
        return getFormat(iCell.getNumericCellValue(), dataFormat, dataFormatString);
    }

    private String getFormattedDateString(ICell iCell) {
        Format format = getFormat(iCell);
        if (format instanceof ExcelStyleDateFormatter) {
            ((ExcelStyleDateFormatter) format).setDateToBeFormatted(iCell.getNumericCellValue());
        }
        return performDateFormatting(iCell.getDateCellValue(), format);
    }

    private String getFormattedNumberString(ICell iCell) {
        Format format = getFormat(iCell);
        double numericCellValue = iCell.getNumericCellValue();
        return format == null ? String.valueOf(numericCellValue) : format.format(new Double(numericCellValue));
    }

    private static boolean isWholeNumber(double d) {
        return d == Math.floor(d);
    }

    private String performDateFormatting(Date date, Format format) {
        return format != null ? format.format(date) : date.toString();
    }

    public static void setExcelStyleRoundingMode(DecimalFormat decimalFormat) {
        setExcelStyleRoundingMode(decimalFormat, RoundingMode.HALF_UP);
    }

    public static void setExcelStyleRoundingMode(DecimalFormat decimalFormat, RoundingMode roundingMode) {
        try {
            decimalFormat.getClass().getMethod("setRoundingMode", RoundingMode.class).invoke(decimalFormat, roundingMode);
        } catch (IllegalAccessException e4) {
            throw new RuntimeException("Unable to set rounding mode", e4);
        } catch (NoSuchMethodException | SecurityException unused) {
        } catch (InvocationTargetException e10) {
            throw new RuntimeException("Unable to set rounding mode", e10);
        }
    }

    public void addFormat(String str, Format format) {
        this.formats.put(str, format);
    }

    public Format createFormat(ICell iCell) {
        return createFormat(iCell.getNumericCellValue(), iCell.getCellStyle().getDataFormat(), iCell.getCellStyle().getDataFormatString());
    }

    public String formatCellValue(ICell iCell) {
        return formatCellValue(iCell, null);
    }

    public String formatCellValue(ICell iCell, FormulaEvaluator formulaEvaluator) {
        if (iCell == null) {
            return "";
        }
        int cellType = iCell.getCellType();
        if (cellType == 2) {
            if (formulaEvaluator == null) {
                return iCell.getCellFormula();
            }
            cellType = formulaEvaluator.evaluateFormulaCell(iCell);
        }
        if (cellType == 0) {
            return getFormattedNumberString(iCell);
        }
        if (cellType == 1) {
            return iCell.getRichStringCellValue().getString();
        }
        if (cellType == 3) {
            return "";
        }
        if (cellType == 4) {
            return String.valueOf(iCell.getBooleanCellValue());
        }
        throw new RuntimeException(j.h("Unexpected celltype (", cellType, ")"));
    }

    public String formatRawCellContents(double d, int i10, String str) {
        return formatRawCellContents(d, i10, str, false);
    }

    public String formatRawCellContents(double d, int i10, String str, boolean z10) {
        if (DateUtil.isADateFormat(i10, str)) {
            if (DateUtil.isValidExcelDate(d)) {
                Format format = getFormat(d, i10, str);
                if (format instanceof ExcelStyleDateFormatter) {
                    ((ExcelStyleDateFormatter) format).setDateToBeFormatted(d);
                }
                return performDateFormatting(DateUtil.getJavaDate(d, z10), format);
            }
            if (this.emulateCsv) {
                return invalidDateTimeString;
            }
        }
        Format format2 = getFormat(d, i10, str);
        if (format2 == null) {
            return String.valueOf(d);
        }
        String str2 = format2.format(new Double(d));
        return (!str2.contains("E") || str2.contains("E-")) ? str2 : str2.replaceFirst("E", "E+");
    }

    public Format getDefaultFormat(ICell iCell) {
        return getDefaultFormat(iCell.getNumericCellValue());
    }

    public void setDefaultNumberFormat(Format format) {
        for (Map.Entry<String, Format> entry : this.formats.entrySet()) {
            if (entry.getValue() == this.generalDecimalNumFormat || entry.getValue() == this.generalWholeNumFormat) {
                entry.setValue(format);
            }
        }
        this.defaultNumFormat = format;
    }
}
