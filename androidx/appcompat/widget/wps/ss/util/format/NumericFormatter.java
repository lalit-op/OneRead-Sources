package androidx.appcompat.widget.wps.ss.util.format;

import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import com.google.ads.ADRequestList;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.regex.Pattern;
import v2.a;

/* JADX INFO: loaded from: classes.dex */
public final class NumericFormatter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final NumericFormatter f2756b = new NumericFormatter();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f2757c = Pattern.compile("((A|P)[M/P]*)", 2);
    public static final Pattern d = Pattern.compile("(\\[BLACK\\])|(\\[BLUE\\])|(\\[CYAN\\])|(\\[GREEN\\])|(\\[MAGENTA\\])|(\\[RED\\])|(\\[WHITE\\])|(\\[YELLOW\\])|(\\[COLOR\\s*\\d\\])|(\\[COLOR\\s*[0-5]\\d\\])", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f2758a = new HashMap();

    public static final class PhoneFormat extends Format {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final DecimalFormat f2759a;
        public static final Format instance = new PhoneFormat();

        static {
            DecimalFormat decimalFormat = new DecimalFormat("##########");
            decimalFormat.setParseIntegerOnly(true);
            f2759a = decimalFormat;
        }

        private PhoneFormat() {
        }

        public static String format(Number number) {
            String str = f2759a.format(number);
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
            return f2759a.parseObject(str, parsePosition);
        }
    }

    public static final class SSNFormat extends Format {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final DecimalFormat f2760a;
        public static final Format instance = new SSNFormat();

        static {
            DecimalFormat decimalFormat = new DecimalFormat("000000000");
            decimalFormat.setParseIntegerOnly(true);
            f2760a = decimalFormat;
        }

        private SSNFormat() {
        }

        public static String format(Number number) {
            String str = f2760a.format(number);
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
            return f2760a.parseObject(str, parsePosition);
        }
    }

    public static final class ZipPlusFourFormat extends Format {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final DecimalFormat f2761a;
        public static final Format instance = new ZipPlusFourFormat();

        static {
            DecimalFormat decimalFormat = new DecimalFormat("000000000");
            decimalFormat.setParseIntegerOnly(true);
            f2761a = decimalFormat;
        }

        private ZipPlusFourFormat() {
        }

        public static String format(Number number) {
            String str = f2761a.format(number);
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
            return f2761a.parseObject(str, parsePosition);
        }
    }

    public NumericFormatter() {
        Format format = ZipPlusFourFormat.instance;
        a("00000\\-0000", format);
        a("00000-0000", format);
        Format format2 = PhoneFormat.instance;
        a("[<=9999999]###\\-####;\\(###\\)\\ ###\\-####", format2);
        a("[<=9999999]###-####;(###) ###-####", format2);
        a("###\\-####;\\(###\\)\\ ###\\-####", format2);
        a("###-####;(###) ###-####", format2);
        a("[<=9999999]000\\-0000;\\(000\\)\\ 000\\-0000", format2);
        a("[<=9999999]000-0000;(000) 000-0000", format2);
        a("000\\-0000;\\(000\\)\\ 000\\-0000", format2);
        a("000-0000;(000) 000-0000", format2);
        Format format3 = SSNFormat.instance;
        a("000\\-00\\-0000", format3);
        a("000-00-0000", format3);
    }

    public static String b(String str) {
        return str != null ? str.replaceAll("\\\\-", "-").replaceAll("\\\\,", ",").replaceAll("\\\\\\.", ".").replaceAll("\\\\ ", " ").replaceAll("\\\\/", PackagingURIHelper.FORWARD_SLASH_STRING).replaceAll("\"/\"", PackagingURIHelper.FORWARD_SLASH_STRING).replace("_-", " ").replace("_(", " ").replace("_)", "").replace("\\(", "(").replace("\\)", ")").replace("\\", "").replace("_", "") : str;
    }

    public static String d(String str, Date date) {
        try {
            return new a(i(str)).c(date);
        } catch (Exception unused) {
            return new a("m/d/yy").c(date);
        }
    }

    public static String e(String str) {
        while (true) {
            int iIndexOf = str.indexOf("[");
            int iIndexOf2 = str.indexOf("]");
            if (iIndexOf < 0 || iIndexOf2 < 0) {
                return null;
            }
            String strSubstring = str.substring(iIndexOf, iIndexOf2 + 1);
            int iIndexOf3 = strSubstring.indexOf("$");
            if (iIndexOf3 >= 0) {
                int iIndexOf4 = strSubstring.indexOf(45);
                if (iIndexOf4 < 0) {
                    iIndexOf4 = strSubstring.indexOf("]");
                }
                String strSubstring2 = strSubstring.substring(iIndexOf3 + 1, iIndexOf4);
                if (strSubstring2 != null) {
                    return strSubstring2;
                }
            }
            str = str.replace(strSubstring, "");
        }
    }

    public static short f(String str) {
        int length = str.length();
        if (str.length() != 0 && !str.equalsIgnoreCase("General")) {
            if ("@".equals(str)) {
                return (short) 11;
            }
            if (str.replace("?/", "").length() < length) {
                return (short) 9;
            }
            if (str.indexOf(42) > -1) {
                return (short) 8;
            }
            String strI = i(str);
            if (strI.length() != 0 && !strI.equalsIgnoreCase("General")) {
                String strReplace = strI.replace("E+", "");
                boolean z10 = false;
                for (int i10 = 0; i10 < 19; i10++) {
                    if (strReplace.indexOf("GyMdkHmsSEDFwWahKzZ".charAt(i10)) > -1) {
                        z10 = true;
                        break;
                    }
                }
                return z10 ? (short) 10 : (short) 7;
            }
        }
        return (short) 6;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    public static boolean g(String str) {
        String strSubstring;
        int iIndexOf;
        String strSubstring2;
        int iIndexOf2;
        int iIndexOf3 = str.indexOf("[");
        int iIndexOf4 = str.indexOf("]");
        if (iIndexOf3 < 0 || iIndexOf4 < 0) {
            strSubstring = null;
        } else {
            strSubstring = str.substring(iIndexOf3, iIndexOf4 + 1);
            if (strSubstring.indexOf("$") < 0 || strSubstring.length() != 8) {
                strSubstring = null;
            }
        }
        return strSubstring != null && (iIndexOf = str.indexOf(59)) >= 0 && (iIndexOf2 = (strSubstring2 = str.substring(iIndexOf)).indexOf(strSubstring)) > 0 && strSubstring2.charAt(iIndexOf2 - 1) == '-';
    }

    public static String h(String str) {
        while (true) {
            int iIndexOf = str.indexOf("[");
            int iIndexOf2 = str.indexOf("]");
            if (iIndexOf < 0 || iIndexOf2 < 0) {
                break;
            }
            str = str.replace(str.substring(iIndexOf, iIndexOf2 + 1), "");
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00a3 A[PHI: r7
  0x00a3: PHI (r7v7 char) = (r7v6 char), (r7v6 char), (r7v8 char), (r7v8 char) binds: [B:46:0x008f, B:48:0x0093, B:51:0x0098, B:53:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e6  */
    public static String i(String str) {
        String strJ = j(str);
        boolean z10 = false;
        while (f2757c.matcher(strJ).find()) {
            z10 = true;
        }
        StringBuffer stringBuffer = new StringBuffer();
        char[] charArray = strJ.toCharArray();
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
                    } else if ((c4 < 'a' || c4 > 'z') && (c4 < 'A' || c4 > 'Z')) {
                        stringBuffer.append(c4);
                    } else {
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
        String string = stringBuffer.toString();
        while (true) {
            int iIndexOf = string.indexOf(91);
            if (iIndexOf <= -1) {
                return string;
            }
            string = string.substring(0, iIndexOf) + string.substring(string.indexOf(93) + 1, string.length());
        }
    }

    public static String j(String str) {
        String string = "";
        String strReplace = str.replace(";@", "");
        while (true) {
            int iIndexOf = strReplace.indexOf(34);
            if (iIndexOf < 0) {
                StringBuilder sbH = a.a.h(string);
                sbH.append(b(strReplace));
                return sbH.toString();
            }
            String strSubstring = strReplace.substring(0, iIndexOf);
            String strSubstring2 = strReplace.substring(iIndexOf + 1, strReplace.length());
            int iIndexOf2 = strSubstring2.indexOf(34);
            if (iIndexOf2 >= 0) {
                strSubstring = b(strSubstring);
            }
            StringBuilder sbK = a.a.k(string, strSubstring);
            sbK.append(strSubstring2.substring(0, iIndexOf2));
            string = sbK.toString();
            strReplace = strSubstring2.substring(iIndexOf2 + 1, strSubstring2.length());
        }
    }

    public final void a(String str, Format format) {
        this.f2758a.put(str, format);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0083 A[PHI: r7
  0x0083: PHI (r7v11 java.lang.String) = (r7v7 java.lang.String), (r7v13 java.lang.String) binds: [B:41:0x00c8, B:20:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x0100 A[Catch: IllegalArgumentException -> 0x0106, PHI: r2 r7
  0x0100: PHI (r2v19 java.lang.String) = (r2v16 java.lang.String), (r2v16 java.lang.String), (r2v21 java.lang.String), (r2v21 java.lang.String) binds: [B:46:0x00e9, B:47:0x00eb, B:22:0x006e, B:23:0x0070] A[DONT_GENERATE, DONT_INLINE]
  0x0100: PHI (r7v12 java.lang.String) = (r7v7 java.lang.String), (r7v7 java.lang.String), (r7v13 java.lang.String), (r7v13 java.lang.String) binds: [B:46:0x00e9, B:47:0x00eb, B:22:0x006e, B:23:0x0070] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {IllegalArgumentException -> 0x0106, blocks: (B:9:0x0033, B:11:0x0046, B:13:0x004f, B:15:0x005f, B:19:0x0066, B:24:0x0072, B:25:0x007e, B:49:0x00fa, B:50:0x0100, B:18:0x0065, B:27:0x0086, B:29:0x0096, B:31:0x00a0, B:34:0x00ab, B:36:0x00b9, B:40:0x00c0, B:42:0x00ca, B:44:0x00d2, B:48:0x00ed, B:39:0x00bf, B:52:0x0108, B:54:0x0114, B:56:0x011a, B:58:0x0123, B:60:0x012a, B:62:0x0130, B:64:0x0136, B:66:0x0143, B:68:0x0149, B:70:0x0151, B:72:0x0155, B:73:0x0158, B:75:0x015c, B:76:0x015e), top: B:88:0x002e }] */
    public final String c(String str, double d10, short s10) {
        int iIndexOf;
        int iIndexOf2;
        String strE;
        String strY;
        StringBuilder sb2;
        String strReplace;
        double d11 = d10;
        Format format = (Format) this.f2758a.get(str);
        if (format != null) {
            return format.format(Double.valueOf(d10));
        }
        String strJ = j(str);
        int i10 = 0;
        String strValueOf = "";
        try {
            switch (s10) {
                case 6:
                case 11:
                    String strValueOf2 = String.valueOf(d10);
                    if (!strValueOf2.contains("E") && (iIndexOf2 = strValueOf2.indexOf(46)) > 0 && strValueOf2.length() - iIndexOf2 > 10) {
                        strValueOf2 = strValueOf2.substring(0, iIndexOf2 + 10);
                    }
                    if (strValueOf2 == null || strValueOf2.length() <= 1 || strValueOf2.contains("E") || strValueOf2.charAt(strValueOf2.length() - 1) != '0' || (iIndexOf = strValueOf2.indexOf(46)) <= 0) {
                        strValueOf = strValueOf2;
                    } else {
                        char[] charArray = strValueOf2.toCharArray();
                        int length = charArray.length - 1;
                        while (length > iIndexOf && charArray[length] == '0') {
                            length--;
                        }
                        if (charArray[length] == '.') {
                            length--;
                        }
                        strValueOf = String.valueOf(charArray, 0, length + 1);
                    }
                    break;
                case 7:
                    strE = e(strJ);
                    boolean zG = g(strJ);
                    String strH = h(strJ);
                    if (d11 < 0.0d) {
                        String[] strArrSplit = strH.split(";");
                        if (strArrSplit.length == 2 && strArrSplit[0].equals(strArrSplit[1])) {
                            d11 = -d11;
                        }
                    }
                    DecimalFormat decimalFormat = new DecimalFormat(strH);
                    if (d11 > 0.0d) {
                        d11 += 1.0E-9d;
                    } else if (d11 < 0.0d) {
                        d11 -= 1.0E-9d;
                    }
                    strY = decimalFormat.format(Double.valueOf(d11));
                    if (strE == null) {
                        strValueOf = strY;
                    } else if (strY.charAt(0) == '(') {
                        strValueOf = "(" + strE + strY.substring(1);
                    } else if (d11 >= 0.0d || !zG) {
                        strValueOf = strE.concat(strY);
                    } else {
                        sb2 = new StringBuilder("-");
                        sb2.append(strE);
                        strReplace = strY.replace("-", "");
                        sb2.append(strReplace);
                        strValueOf = sb2.toString();
                    }
                    break;
                case 8:
                    strE = e(strJ);
                    boolean zG2 = g(strJ);
                    String strH2 = h(strJ);
                    if (d11 > 0.0d) {
                        d11 += 1.0E-9d;
                    } else if (d11 < 0.0d) {
                        d11 -= 1.0E-9d;
                    }
                    strY = rb.a.y(strH2, d11);
                    if (strE == null) {
                        strValueOf = strY;
                    } else if (d11 >= 0.0d || !zG2) {
                        strValueOf = strE.concat(strY);
                    } else {
                        sb2 = new StringBuilder("-");
                        sb2.append(strE);
                        strReplace = strY.replace("-", "");
                        sb2.append(strReplace);
                        strValueOf = sb2.toString();
                    }
                    break;
                case 9:
                    String str2 = new FractionalFormat(strJ).format(Double.valueOf(d10));
                    strValueOf = str2.length() == 0 ? String.valueOf(0) : str2;
                    break;
            }
            return strValueOf;
        } catch (IllegalArgumentException unused) {
            if (strJ.replace("0", "").replace("-", "").length() != 0) {
                return String.valueOf(d11);
            }
            StringBuilder sb3 = new StringBuilder(new DecimalFormat(strJ.replace("-", "")).format(Double.valueOf(d11)));
            String[] strArrSplit2 = strJ.split("-");
            for (int length2 = strArrSplit2.length - 1; length2 > 0; length2--) {
                int length3 = strArrSplit2[length2].length() + i10;
                sb3.insert(sb3.length() - length3, "-");
                i10 = length3 + 1;
            }
            return sb3.toString();
        }
    }
}
