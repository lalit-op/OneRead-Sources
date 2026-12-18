package v2;

import java.text.DateFormatSymbols;
import java.text.FieldPosition;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GregorianCalendar f16815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NumberFormat f16816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16817c;
    public final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16818e;

    public a(String str) {
        boolean z10;
        boolean z11;
        Locale locale = Locale.getDefault();
        this.f16818e = false;
        NumberFormat numberFormat = NumberFormat.getInstance(locale);
        this.f16816b = numberFormat;
        numberFormat.setParseIntegerOnly(true);
        numberFormat.setGroupingUsed(false);
        GregorianCalendar gregorianCalendar = new GregorianCalendar(locale);
        this.f16815a = gregorianCalendar;
        gregorianCalendar.add(1, -80);
        if (str.contains("AM/PM") || str.contains("上午/下午")) {
            str = str.replace("AM/PM", "").replace("上午/下午", "");
            this.f16818e = true;
        }
        str.replace("AM", "");
        String strReplace = str.replace("PM", "");
        int i10 = 0;
        while (true) {
            if (i10 >= 12) {
                z10 = false;
                break;
            } else {
                if (strReplace.indexOf("GyMdEDFwWazZ".charAt(i10)) > -1) {
                    z10 = true;
                    break;
                }
                i10++;
            }
        }
        int i11 = 0;
        while (true) {
            if (i11 >= 6) {
                z11 = false;
                break;
            } else {
                if (str.indexOf("HhsSkK".charAt(i11)) > -1) {
                    z11 = true;
                    break;
                }
                i11++;
            }
        }
        if (z11 && z10) {
            while (true) {
                int iIndexOf = str.indexOf("mmm");
                if (iIndexOf <= -1) {
                    break;
                }
                char[] charArray = str.toCharArray();
                int i12 = iIndexOf + 3;
                while (str.charAt(i12) == 'm') {
                    i12++;
                }
                while (iIndexOf < i12) {
                    charArray[iIndexOf] = 'M';
                    iIndexOf++;
                }
                str = String.valueOf(charArray);
            }
            str.toCharArray();
            new ArrayList();
            str.indexOf(109);
        } else if (z10) {
            str = str.replace('m', 'M');
        } else if (!this.f16818e) {
            str = str.replace('h', 'k');
        }
        int length = str.length();
        int i13 = 0;
        int i14 = -1;
        boolean z12 = false;
        for (int i15 = 0; i15 < length; i15++) {
            char cCharAt = str.charAt(i15);
            if (cCharAt == '\'') {
                if (i13 > 0) {
                    d((char) i14);
                    i13 = 0;
                }
                i14 = i14 == cCharAt ? -1 : cCharAt;
                z12 = !z12;
            } else if (z12 || (i14 != cCharAt && ((cCharAt < 'a' || cCharAt > 'z') && (cCharAt < 'A' || cCharAt > 'Z')))) {
                if (i13 > 0) {
                    d((char) i14);
                    i13 = 0;
                }
                i14 = -1;
            } else if (i14 == cCharAt) {
                i13++;
            } else {
                if (i13 > 0) {
                    d((char) i14);
                }
                i14 = cCharAt;
                i13 = 1;
            }
        }
        if (i13 > 0) {
            d((char) i14);
        }
        if (z12) {
            throw new IllegalArgumentException("invalidate pattern");
        }
        this.f16817c = str;
        this.d = new b(locale);
    }

    public static void d(char c4) {
        if ("GyMdkHmsSEDFwWahKzZ".indexOf(c4) == -1) {
            throw new IllegalArgumentException("invalidate char");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:50:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ec A[PHI: r3
  0x00ec: PHI (r3v30 int) = (r3v14 int), (r3v32 int) binds: [B:49:0x00e7, B:23:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:76:0x014e  */
    public final void a(StringBuffer stringBuffer, char c4, int i10) {
        int i11;
        int i12;
        String str;
        int i13;
        int i14;
        char c10;
        int iIndexOf = "GyMdkHmsSEDFwWahKzZ".indexOf(c4);
        if (iIndexOf == -1) {
            throw new IllegalArgumentException("invalidate char");
        }
        GregorianCalendar gregorianCalendar = this.f16815a;
        b bVar = this.d;
        switch (iIndexOf) {
            case 0:
                str = bVar.f16823f.getEras()[gregorianCalendar.get(0)];
                stringBuffer.append(str);
                i11 = -1;
                i12 = -1;
                break;
            case 1:
                i13 = gregorianCalendar.get(1);
                if (i10 == 2) {
                    b(stringBuffer, 2, i13 % 100);
                } else {
                    b(stringBuffer, i10, i13);
                }
                i11 = -1;
                i12 = -1;
                break;
            case 2:
                int i15 = gregorianCalendar.get(2);
                if (i10 > 2) {
                    DateFormatSymbols dateFormatSymbols = bVar.f16823f;
                    str = i10 == 3 ? dateFormatSymbols.getShortMonths()[i15] : dateFormatSymbols.getMonths()[i15];
                    stringBuffer.append(str);
                    i11 = -1;
                    i12 = -1;
                } else {
                    i13 = i15 + 1;
                    b(stringBuffer, i10, i13);
                    i11 = -1;
                    i12 = -1;
                }
                break;
            case 3:
                int i16 = gregorianCalendar.get(7);
                String[] strArr = bVar.f16820b;
                if (i16 < strArr.length) {
                    if (i10 == 3) {
                        str = strArr[i16];
                    } else if (i10 <= 3) {
                        i11 = -1;
                        i12 = 5;
                    } else {
                        str = bVar.f16819a[i16];
                    }
                    stringBuffer.append(str);
                    i11 = -1;
                    i12 = -1;
                } else {
                    i11 = -1;
                    i12 = -1;
                }
                break;
            case 4:
                i13 = gregorianCalendar.get(11);
                if (i13 == 0) {
                    i13 = 24;
                }
                b(stringBuffer, i10, i13);
                i11 = -1;
                i12 = -1;
                break;
            case 5:
                if (this.f16818e) {
                    i14 = gregorianCalendar.get(10);
                    if (i14 == 0) {
                        i13 = 12;
                    } else {
                        i13 = i14;
                    }
                } else {
                    i13 = gregorianCalendar.get(11);
                }
                b(stringBuffer, i10, i13);
                i11 = -1;
                i12 = -1;
                break;
            case 6:
                if (i10 == 3 || i10 > 5) {
                    str = bVar.d[gregorianCalendar.get(2)];
                } else if (i10 == 4) {
                    str = bVar.f16821c[gregorianCalendar.get(2)];
                } else if (i10 != 5) {
                    i11 = -1;
                    i12 = 12;
                } else {
                    str = bVar.f16822e[gregorianCalendar.get(2)];
                }
                stringBuffer.append(str);
                i11 = -1;
                i12 = -1;
                break;
            case 7:
                i12 = 13;
                i11 = -1;
                break;
            case 8:
                i13 = gregorianCalendar.get(14);
                b(stringBuffer, i10, i13);
                i11 = -1;
                i12 = -1;
                break;
            case 9:
            default:
                i11 = -1;
                i12 = -1;
                break;
            case 10:
                i12 = 6;
                i11 = -1;
                break;
            case 11:
                i12 = 8;
                i11 = -1;
                break;
            case 12:
                i11 = -1;
                i12 = 3;
                break;
            case 13:
                i11 = -1;
                i12 = 4;
                break;
            case 14:
                int i17 = gregorianCalendar.get(7);
                if (i10 != 3) {
                    if (i10 > 3) {
                        str = bVar.f16823f.getWeekdays()[i17];
                    }
                    i11 = -1;
                    i12 = -1;
                } else {
                    str = bVar.f16823f.getShortWeekdays()[i17];
                }
                stringBuffer.append(str);
                i11 = -1;
                i12 = -1;
                break;
            case 15:
                if (this.f16818e) {
                    i14 = gregorianCalendar.get(10);
                    if (i14 == 0) {
                        i13 = 12;
                    } else {
                        i13 = i14;
                    }
                } else {
                    i13 = gregorianCalendar.get(11);
                }
                b(stringBuffer, i10, i13);
                i11 = -1;
                i12 = -1;
                break;
            case 16:
                i11 = -1;
                i12 = 10;
                break;
            case 17:
                stringBuffer.append(gregorianCalendar.getTimeZone().getDisplayName(gregorianCalendar.get(16) != 0, i10 < 4 ? 0 : 1, Locale.getDefault()));
                i11 = -1;
                i12 = -1;
                break;
            case 18:
                int i18 = gregorianCalendar.get(16) + gregorianCalendar.get(15);
                if (i18 < 0) {
                    i18 = -i18;
                    c10 = '-';
                } else {
                    c10 = '+';
                }
                stringBuffer.append(c10);
                b(stringBuffer, 2, i18 / 3600000);
                b(stringBuffer, 2, (i18 % 3600000) / 60000);
                i11 = -1;
                i12 = -1;
                break;
        }
        if (i12 != i11) {
            b(stringBuffer, i10, gregorianCalendar.get(i12));
        }
    }

    public final void b(StringBuffer stringBuffer, int i10, int i11) {
        NumberFormat numberFormat = this.f16816b;
        int minimumIntegerDigits = numberFormat.getMinimumIntegerDigits();
        numberFormat.setMinimumIntegerDigits(i10);
        numberFormat.format(Integer.valueOf(i11), stringBuffer, new FieldPosition(0));
        numberFormat.setMinimumIntegerDigits(minimumIntegerDigits);
    }

    public final String c(Date date) {
        StringBuffer stringBuffer = new StringBuffer();
        GregorianCalendar gregorianCalendar = this.f16815a;
        gregorianCalendar.setTime(date);
        String str = this.f16817c;
        int length = str.length();
        int i10 = 0;
        int i11 = -1;
        boolean z10 = false;
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt == '\'') {
                if (i10 > 0) {
                    a(stringBuffer, (char) i11, i10);
                    i10 = 0;
                }
                if (i11 == cCharAt) {
                    stringBuffer.append('\'');
                    i11 = -1;
                } else {
                    i11 = cCharAt;
                }
                z10 = !z10;
            } else if (z10 || (i11 != cCharAt && ((cCharAt < 'a' || cCharAt > 'z') && (cCharAt < 'A' || cCharAt > 'Z')))) {
                if (i10 > 0) {
                    a(stringBuffer, (char) i11, i10);
                    i10 = 0;
                }
                stringBuffer.append(cCharAt);
                i11 = -1;
            } else if (i11 == cCharAt) {
                i10++;
            } else {
                if (i10 > 0) {
                    a(stringBuffer, (char) i11, i10);
                }
                i10 = 1;
                i11 = cCharAt;
            }
        }
        if (i10 > 0) {
            a(stringBuffer, (char) i11, i10);
        }
        if (this.f16818e) {
            stringBuffer.append(this.d.f16823f.getAmPmStrings()[gregorianCalendar.get(9)]);
        }
        return stringBuffer.toString();
    }
}
