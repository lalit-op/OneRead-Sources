package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0624Fv {
    public static byte[] A02;
    public static String[] A03 = {"o6dtQbEX6DUU2ZPrt5fMpvPTiwhNIFVw", "", "MFXGqw4wC6wJal5", "uC7LPUo8IknDiYQWYNCx", "R0uPVJBemfZgswV0fGveV9P1kI7oDQdd", "Ua883bT78DPlxnLPMdUDySsZEoLcqfDA", "dE9C57ZljM4PWQ1xUFFc", "KkKO0GZU5SD8UwtXdKEVEJnvfx0O6Fgr"};
    public static final Pattern A04;
    public final C0655Hc A00 = new C0655Hc();
    public final StringBuilder A01 = new StringBuilder();

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 6);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A02 = new byte[]{119, -114, -93, -114, -114, -73, -55, -71, Field.DOCPROPERTY, -81, -127, -36, -37, -10, -17, -23, -29, -27, -67, -94, -88, -37, -34, -94, -35, -86, -87, -94, -36, -35, -128, 127, -127, -119, -123, -112, -115, -109, -116, -126, Field.MERGESEQ, -127, -115, -118, -115, -112, -72, -59, -62, -70, -97, -85, -88, -85, -82, 123, -124, -125, -119, Field.SECTIONPAGES, 123, 118, -126, 126, -127, -114, -90, -81, -82, -76, 109, -77, -76, -71, -84, -91, -74, -65, -66, -60, 125, -57, -75, -71, -73, -72, -60, -36, -25, -44, -33, -36, -42, -33, -48, -29, -33, -104, -49, -48, -50, -38, -35, -52, -33, -44, -38, -39, -80, -87, -97, -96, -83, -89, -92, -87, -96, -103, -124};
    }

    static {
        A07();
        A04 = Pattern.compile(A01(11, 19, ShapeTypes.RIBBON));
    }

    public static char A00(C0655Hc c0655Hc, int i10) {
        return (char) c0655Hc.A00[i10];
    }

    public static String A02(C0655Hc c0655Hc) {
        int limit = c0655Hc.A06();
        int iA07 = c0655Hc.A07();
        char c4 = 0;
        while (limit < iA07 && c4 == 0) {
            int i10 = limit + 1;
            int position = c0655Hc.A00[limit];
            int limit2 = (char) position;
            c4 = limit2 == 41 ? (char) 1 : (char) 0;
            limit = i10;
        }
        int position2 = c0655Hc.A06();
        return c0655Hc.A0S((limit - 1) - position2).trim();
    }

    public static String A03(C0655Hc c0655Hc, StringBuilder sb2) {
        sb2.setLength(0);
        int iA06 = c0655Hc.A06();
        int iA07 = c0655Hc.A07();
        boolean z10 = false;
        while (iA06 < iA07 && !z10) {
            int position = c0655Hc.A00[iA06];
            char c4 = (char) position;
            if ((c4 >= 'A' && c4 <= 'Z') || ((c4 >= 'a' && c4 <= 'z') || ((c4 >= '0' && c4 <= '9') || c4 == '#' || c4 == '-' || c4 == '.' || c4 == '_'))) {
                iA06++;
                sb2.append(c4);
            } else {
                z10 = true;
            }
        }
        int position2 = c0655Hc.A06();
        c0655Hc.A0Z(iA06 - position2);
        return sb2.toString();
    }

    public static String A04(C0655Hc c0655Hc, StringBuilder sb2) {
        A0A(c0655Hc);
        if (c0655Hc.A04() == 0) {
            return null;
        }
        String strA03 = A03(c0655Hc, sb2);
        String strA01 = A01(0, 0, ShapeTypes.ACCENT_BORDER_CALLOUT_2);
        if (!strA01.equals(strA03)) {
            return strA03;
        }
        String identifier = strA01 + ((char) c0655Hc.A0E());
        return identifier;
    }

    public static String A05(C0655Hc c0655Hc, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder();
        boolean z10 = false;
        while (!z10) {
            int iA06 = c0655Hc.A06();
            String token = A04(c0655Hc, sb2);
            if (token == null) {
                return null;
            }
            if (A01(ShapeTypes.WEDGE_ROUND_RECT_CALLOUT, 1, 1).equals(token) || A01(8, 1, 20).equals(token)) {
                c0655Hc.A0Y(iA06);
                z10 = true;
            } else {
                sb3.append(token);
            }
        }
        return sb3.toString();
    }

    public static String A06(C0655Hc c0655Hc, StringBuilder sb2) {
        A0A(c0655Hc);
        if (c0655Hc.A04() < 5) {
            return null;
        }
        String strA0S = c0655Hc.A0S(5);
        String cueSelector = A01(3, 5, 78);
        if (!cueSelector.equals(strA0S)) {
            return null;
        }
        int iA06 = c0655Hc.A06();
        String token = A04(c0655Hc, sb2);
        if (token == null) {
            return null;
        }
        String cueSelector2 = A01(ShapeTypes.WEDGE_RECT_CALLOUT, 1, 24);
        if (cueSelector2.equals(token)) {
            c0655Hc.A0Y(iA06);
            String cueSelector3 = A01(0, 0, ShapeTypes.ACCENT_BORDER_CALLOUT_2);
            return cueSelector3;
        }
        String target = null;
        String cueSelector4 = A01(0, 1, 73);
        if (cueSelector4.equals(token)) {
            target = A02(c0655Hc);
        }
        String token2 = A04(c0655Hc, sb2);
        String cueSelector5 = A01(1, 1, 95);
        if (!cueSelector5.equals(token2) || token2 == null) {
            return null;
        }
        return target;
    }

    private void A08(C0628Fz c0628Fz, String str) {
        if (A01(0, 0, ShapeTypes.ACCENT_BORDER_CALLOUT_2).equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        String[] strArr = A03;
        String str2 = strArr[6];
        String str3 = strArr[3];
        int length = str2.length();
        int voiceStartIndex = str3.length();
        if (length != voiceStartIndex) {
            throw new RuntimeException();
        }
        A03[2] = "CW487BEDmC1UFYo";
        if (iIndexOf != -1) {
            Matcher matcher = A04.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                c0628Fz.A0K(matcher.group(1));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrA0l = C0671Hs.A0l(str, A01(9, 2, 77));
        String str4 = strArrA0l[0];
        int iIndexOf2 = str4.indexOf(35);
        if (iIndexOf2 != -1) {
            c0628Fz.A0J(str4.substring(0, iIndexOf2));
            int voiceStartIndex2 = iIndexOf2 + 1;
            c0628Fz.A0I(str4.substring(voiceStartIndex2));
        } else {
            c0628Fz.A0J(str4);
        }
        int voiceStartIndex3 = strArrA0l.length;
        if (voiceStartIndex3 > 1) {
            int voiceStartIndex4 = strArrA0l.length;
            c0628Fz.A0L((String[]) Arrays.copyOfRange(strArrA0l, 1, voiceStartIndex4));
        }
    }

    public static void A09(C0655Hc c0655Hc) {
        String line;
        do {
            line = c0655Hc.A0P();
        } while (!TextUtils.isEmpty(line));
    }

    public static void A0A(C0655Hc c0655Hc) {
        boolean skipping = true;
        while (c0655Hc.A04() > 0 && skipping) {
            boolean skipping2 = A0D(c0655Hc);
            if (!skipping2) {
                boolean skipping3 = A0C(c0655Hc);
                if (!skipping3) {
                    skipping = false;
                }
            }
            skipping = true;
        }
    }

    public static void A0B(C0655Hc c0655Hc, C0628Fz c0628Fz, StringBuilder sb2) {
        A0A(c0655Hc);
        String strA03 = A03(c0655Hc, sb2);
        String strA01 = A01(0, 0, ShapeTypes.ACCENT_BORDER_CALLOUT_2);
        if (strA01.equals(strA03)) {
            return;
        }
        String strA04 = A04(c0655Hc, sb2);
        String property = A01(2, 1, 99);
        if (!property.equals(strA04)) {
            return;
        }
        A0A(c0655Hc);
        String strA05 = A05(c0655Hc, sb2);
        if (strA05 == null || strA01.equals(strA05)) {
            return;
        }
        int iA06 = c0655Hc.A06();
        String strA06 = A04(c0655Hc, sb2);
        String[] strArr = A03;
        String str = strArr[4];
        String value = strArr[7];
        int position = str.charAt(25);
        if (position != value.charAt(25)) {
            A03[2] = "4K4C1V7x7MHXc7r";
            String property2 = A01(8, 1, 20);
            if (!property2.equals(strA06)) {
                String property3 = A03[2];
                int position2 = property3.length();
                if (position2 != 15) {
                    String property4 = A01(ShapeTypes.WEDGE_ROUND_RECT_CALLOUT, 1, 1);
                    if (!property4.equals(strA06)) {
                        return;
                    }
                } else {
                    A03[2] = "7FFtYIqbw4CKtyv";
                    String property5 = A01(ShapeTypes.WEDGE_ROUND_RECT_CALLOUT, 1, 1);
                    if (!property5.equals(strA06)) {
                        return;
                    }
                }
                c0655Hc.A0Y(iA06);
            }
            String property6 = A01(50, 5, 54);
            if (property6.equals(strA03)) {
                c0628Fz.A0C(HI.A02(strA05));
                return;
            }
            String property7 = A01(30, 16, 24);
            if (property7.equals(strA03)) {
                c0628Fz.A0B(HI.A02(strA05));
                return;
            }
            String property8 = A01(93, 15, 101);
            if (!property8.equals(strA03)) {
                String property9 = A01(55, 11, 15);
                if (property9.equals(strA03)) {
                    c0628Fz.A0D(strA05);
                    return;
                }
                String property10 = A01(76, 11, 74);
                if (property10.equals(strA03)) {
                    String property11 = A01(46, 4, 80);
                    if (!property11.equals(strA05)) {
                        return;
                    }
                    c0628Fz.A0E(true);
                    return;
                }
                String property12 = A01(66, 10, 58);
                if (!property12.equals(strA03)) {
                    return;
                }
                String property13 = A01(87, 6, 109);
                if (!property13.equals(strA05)) {
                    return;
                }
                c0628Fz.A0F(true);
                return;
            }
            String[] strArr2 = A03;
            String str2 = strArr2[6];
            String property14 = strArr2[3];
            int position3 = str2.length();
            if (position3 == property14.length()) {
                String[] strArr3 = A03;
                strArr3[6] = "4EBATBo3G3iJZ8CvpiMB";
                strArr3[3] = "oi6BgvCdqkOJFnhZ1QlM";
                String property15 = A01(108, 9, 53);
                if (!property15.equals(strA05)) {
                    return;
                }
                c0628Fz.A0G(true);
                return;
            }
        }
        throw new RuntimeException();
    }

    public static boolean A0C(C0655Hc c0655Hc) {
        int position = c0655Hc.A06();
        int limit = c0655Hc.A07();
        byte[] bArr = c0655Hc.A00;
        if (position + 2 > limit) {
            return false;
        }
        int i10 = position + 1;
        if (bArr[position] != 47) {
            return false;
        }
        int i11 = i10 + 1;
        if (bArr[i10] == 42) {
            while (i11 + 1 < limit) {
                int i12 = i11 + 1;
                char skippedChar = (char) bArr[i11];
                if (skippedChar == '*') {
                    char skippedChar2 = bArr[i12];
                    if (skippedChar2 == '/') {
                        limit = i12 + 1;
                        i11 = limit;
                    }
                }
                i11 = i12;
            }
            c0655Hc.A0Z(limit - c0655Hc.A06());
            return true;
        }
        return false;
    }

    public static boolean A0D(C0655Hc c0655Hc) {
        char cA00 = A00(c0655Hc, c0655Hc.A06());
        if (cA00 == '\t' || cA00 == '\n' || cA00 == '\f' || cA00 == '\r' || cA00 == ' ') {
            c0655Hc.A0Z(1);
            return true;
        }
        if (A03[1].length() != 0) {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[0] = "c8QkZbI4noOL8wyv5UVu1yVoiaVzXznj";
        strArr[5] = "zwQitblJxfAgZEcrekBT6B8PznpmFSm8";
        return false;
    }

    public final C0628Fz A0E(C0655Hc c0655Hc) {
        this.A01.setLength(0);
        int iA06 = c0655Hc.A06();
        A09(c0655Hc);
        C0655Hc c0655Hc2 = this.A00;
        byte[] bArr = c0655Hc.A00;
        int initialInputPosition = c0655Hc.A06();
        c0655Hc2.A0b(bArr, initialInputPosition);
        this.A00.A0Y(iA06);
        String strA06 = A06(this.A00, this.A01);
        if (strA06 != null) {
            if (A01(ShapeTypes.WEDGE_RECT_CALLOUT, 1, 24).equals(A04(this.A00, this.A01))) {
                C0628Fz c0628Fz = new C0628Fz();
                A08(c0628Fz, strA06);
                String strA04 = null;
                boolean z10 = false;
                while (A03[2].length() == 15) {
                    String[] strArr = A03;
                    strArr[0] = "u1M5SbGaD18kT3mlqswMZWeIcd6Kf1Bl";
                    strArr[5] = "tCvfJbvExhfaq7uM8GkpPqKnHxthSgb1";
                    String strA01 = A01(ShapeTypes.WEDGE_ROUND_RECT_CALLOUT, 1, 1);
                    if (!z10) {
                        int iA07 = this.A00.A06();
                        strA04 = A04(this.A00, this.A01);
                        z10 = strA04 == null || strA01.equals(strA04);
                        if (!z10) {
                            this.A00.A0Y(iA07);
                            A0B(this.A00, c0628Fz, this.A01);
                        }
                    } else {
                        if (strA01.equals(strA04)) {
                            return c0628Fz;
                        }
                        return null;
                    }
                }
                throw new RuntimeException();
            }
        }
        return null;
    }
}
