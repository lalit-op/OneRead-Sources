package androidx.appcompat.widget.wps.ss.util;

import a.i;
import a.j;
import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ICell;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.regex.Pattern;
import n2.a;
import r2.e;
import r2.f;

/* JADX INFO: loaded from: classes.dex */
public class DateUtil {
    private static final int BAD_DATE = -1;
    private static final long DAY_MILLISECONDS = 86400000;
    private static final int HOURS_PER_DAY = 24;
    private static final int MINUTES_PER_HOUR = 60;
    private static final int SECONDS_PER_DAY = 86400;
    private static final int SECONDS_PER_MINUTE = 60;
    private static final Pattern TIME_SEPARATOR_PATTERN = Pattern.compile(":");
    private static final Pattern date_ptrn1 = Pattern.compile("^\\[\\$\\-.*?\\]");
    private static final Pattern date_ptrn2 = Pattern.compile("^\\[[a-zA-Z]+\\]");
    private static final Pattern date_ptrn3 = Pattern.compile("^[\\[\\]yYmMdDhHsS\\-/,. :\"\\\\]+0*[ampAMP/]*$");
    private static final Pattern date_ptrn4 = Pattern.compile("^\\[([hH]+|[mM]+|[sS]+)\\]");

    public static final class FormatException extends Exception {
        public FormatException(String str) {
            super(str);
        }
    }

    public static int absoluteDay(Calendar calendar, boolean z10) {
        return calendar.get(6) + daysInPriorYears(calendar.get(1), z10);
    }

    public static double convertTime(String str) {
        try {
            return convertTimeInternal(str);
        } catch (FormatException e4) {
            StringBuilder sbF = d.f("Bad time format '", str, "' expected 'HH:MM' or 'HH:MM:SS' - ");
            sbF.append(e4.getMessage());
            throw new IllegalArgumentException(sbF.toString());
        }
    }

    private static double convertTimeInternal(String str) throws FormatException {
        String str2;
        int length = str.length();
        if (length < 4 || length > 8) {
            throw new FormatException("Bad length");
        }
        String[] strArrSplit = TIME_SEPARATOR_PATTERN.split(str);
        int length2 = strArrSplit.length;
        if (length2 == 2) {
            str2 = "00";
        } else {
            if (length2 != 3) {
                throw new FormatException(j.j(new StringBuilder("Expected 2 or 3 fields but got ("), strArrSplit.length, ")"));
            }
            str2 = strArrSplit[2];
        }
        String str3 = strArrSplit[0];
        String str4 = strArrSplit[1];
        int i10 = parseInt(str3, "hour", 24);
        return ((double) ((((i10 * 60) + parseInt(str4, "minute", 60)) * 60) + parseInt(str2, "second", 60))) / 86400.0d;
    }

    private static Calendar dayStart(Calendar calendar) {
        calendar.get(11);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.get(11);
        return calendar;
    }

    private static int daysInPriorYears(int i10, boolean z10) {
        if ((!z10 && i10 < 1900) || (z10 && i10 < 1900)) {
            throw new IllegalArgumentException("'year' must be 1900 or greater");
        }
        int i11 = i10 - 1;
        return ((i10 - (z10 ? 1904 : 1900)) * 365) + (((i11 / 400) + ((i11 / 4) - (i11 / 100))) - 460);
    }

    public static double getExcelDate(Calendar calendar, boolean z10) {
        return internalGetExcelDate((Calendar) calendar.clone(), z10);
    }

    public static double getExcelDate(Date date) {
        return getExcelDate(date, false);
    }

    public static double getExcelDate(Date date, boolean z10) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(date);
        return internalGetExcelDate(gregorianCalendar, z10);
    }

    public static Date getJavaDate(double d) {
        return getJavaDate(d, false);
    }

    public static Date getJavaDate(double d, boolean z10) {
        if (!isValidExcelDate(d)) {
            return null;
        }
        int iFloor = (int) Math.floor(d);
        int iA = (int) i.a(d, iFloor, 8.64E7d, 0.5d);
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        setCalendar(gregorianCalendar, iFloor, iA, z10);
        return gregorianCalendar.getTime();
    }

    private static double internalGetExcelDate(Calendar calendar, boolean z10) {
        if (!z10 && calendar.get(1) < 1900) {
            return -1.0d;
        }
        if (z10 && calendar.get(1) < 1904) {
            return -1.0d;
        }
        double dAbsoluteDay = (((double) (calendar.get(14) + ((calendar.get(13) + ((calendar.get(12) + (calendar.get(11) * 60)) * 60)) * 1000))) / 8.64E7d) + ((double) absoluteDay(dayStart(calendar), z10));
        if (z10 || dAbsoluteDay < 60.0d) {
            return z10 ? dAbsoluteDay - 1.0d : dAbsoluteDay;
        }
        return dAbsoluteDay + 1.0d;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    public static boolean isADateFormat(int i10, String str) {
        if (isInternalDateFormat(i10)) {
            return true;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        int i11 = 0;
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            if (i11 < str.length() - 1) {
                int i12 = i11 + 1;
                char cCharAt2 = str.charAt(i12);
                if (cCharAt == '\\') {
                    if (cCharAt2 != ' ' && cCharAt2 != '\\') {
                        switch (cCharAt2) {
                            case ',':
                            case '-':
                            case '.':
                                break;
                            default:
                                sb2.append(cCharAt);
                                break;
                        }
                    }
                } else if (cCharAt == ';' && cCharAt2 == '@') {
                    i11 = i12;
                } else {
                    sb2.append(cCharAt);
                }
            } else {
                sb2.append(cCharAt);
            }
            i11++;
        }
        String string = sb2.toString();
        if (date_ptrn4.matcher(string).matches()) {
            return true;
        }
        String strReplaceAll = date_ptrn2.matcher(date_ptrn1.matcher(string).replaceAll("")).replaceAll("");
        if (strReplaceAll.indexOf(59) > 0 && strReplaceAll.indexOf(59) < strReplaceAll.length() - 1) {
            strReplaceAll = strReplaceAll.substring(0, strReplaceAll.indexOf(59));
        }
        return date_ptrn3.matcher(strReplaceAll).matches();
    }

    public static boolean isCellDateFormatted(a aVar) {
        e eVarC;
        if (aVar == null || !isValidExcelDate(aVar.f()) || (eVarC = aVar.c()) == null) {
            return false;
        }
        if (eVarC.f15693a == null) {
            eVarC.f15693a = new f();
        }
        f fVar = eVarC.f15693a;
        short s10 = fVar.f15697a;
        if (fVar == null) {
            eVarC.f15693a = new f();
        }
        return isADateFormat(s10, eVarC.f15693a.f15698b);
    }

    public static boolean isCellInternalDateFormatted(ICell iCell) {
        if (iCell != null && isValidExcelDate(iCell.getNumericCellValue())) {
            return isInternalDateFormat(iCell.getCellStyle().getDataFormat());
        }
        return false;
    }

    public static boolean isInternalDateFormat(int i10) {
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
                return true;
            default:
                switch (i10) {
                    case 45:
                    case 46:
                    case 47:
                        return true;
                    default:
                        return false;
                }
        }
    }

    public static boolean isValidExcelDate(double d) {
        return d > -4.9E-324d;
    }

    private static int parseInt(String str, String str2, int i10) {
        return parseInt(str, str2, 0, i10 - 1);
    }

    private static int parseInt(String str, String str2, int i10, int i11) throws FormatException {
        try {
            int i12 = Integer.parseInt(str);
            if (i12 >= i10 && i12 <= i11) {
                return i12;
            }
            throw new FormatException(str2 + " value (" + i12 + ") is outside the allowable range(0.." + i11 + ")");
        } catch (NumberFormatException unused) {
            throw new FormatException("Bad int format '" + str + "' for " + str2 + " field");
        }
    }

    public static Date parseYYYYMMDDDate(String str) {
        try {
            return parseYYYYMMDDDateInternal(str);
        } catch (FormatException e4) {
            StringBuilder sbF = d.f("Bad time format ", str, " expected 'YYYY/MM/DD' - ");
            sbF.append(e4.getMessage());
            throw new IllegalArgumentException(sbF.toString());
        }
    }

    private static Date parseYYYYMMDDDateInternal(String str) throws FormatException {
        if (str.length() != 10) {
            throw new FormatException("Bad length");
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(parseInt(str.substring(0, 4), "year", -32768, 32767), parseInt(str.substring(5, 7), "month", 1, 12) - 1, parseInt(str.substring(8, 10), "day", 1, 31), 0, 0, 0);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTime();
    }

    public static void setCalendar(Calendar calendar, int i10, int i11, boolean z10) {
        int i12;
        int i13;
        if (z10) {
            i12 = 1;
            i13 = 1904;
        } else {
            i12 = i10 < 61 ? 0 : -1;
            i13 = 1900;
        }
        calendar.set(i13, 0, i10 + i12, 0, 0, 0);
        calendar.set(14, i11);
    }
}
