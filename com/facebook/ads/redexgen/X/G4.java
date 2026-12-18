package com.facebook.ads.redexgen.X;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class G4 {
    public static byte[] A01;
    public static String[] A02 = {"JYYG6mQudNNGYNEgDR02nAMcKzDjIK4P", "2FeNcZ4AMvklOu4dQ", "gTW6toOfk8MVsyPSs", "RutE2HgswW2Ba8ERBuDpKSxIcN55U9", "rp2dSjsGIei", "VbvhM5GUqSDZ5Gwz8nmiFAQ41xb0JLlL", "3r4p5hSJjLrlxa79edZPjpayqJig4NbN", "nYAJe"};
    public static final Pattern A03;
    public static final Pattern A04;
    public final StringBuilder A00 = new StringBuilder();

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 77);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A01 = new byte[]{Field.FILLIN, 124, Field.FORMCHECKBOX, 101, 17, 30, 102, 114, 100, 119, 101, 17, 30, 102, 100, 100, Field.GREETINGLINE, Field.SECTIONPAGES, 56, 31, 7, 16, 29, 24, 21, Field.ADDIN, 16, 29, 24, 22, 31, Field.NUMCHARS, 20, 31, 5, Field.ADDIN, 7, 16, 29, 4, 20, Field.MERGESEQ, Field.ADDIN, 25, Field.USERADDRESS, Field.ASK, Field.EQ, 60, Field.SYMBOL, Field.AUTONUMOUT, 112, Field.EQ, Field.USERADDRESS, Field.MACROBUTTON, 56, Field.BARCODE, 34, 112, Field.ASK, Field.EQ, 60, Field.PAGEREF, Field.AUTONUMLGL, 106, 112, Field.ADDIN, 105, 107, 114, 114, 107, 108, 101, 34, 96, 99, 102, 34, 97, 119, 103, 34, 113, 103, 118, 118, 107, 108, 101, 56, 34, 105, Field.ADDIN, Field.FORMDROPDOWN, 74, 74, Field.FORMDROPDOWN, Field.ADVANCE, Field.ADDRESSBLOCK, 26, Field.AUTOTEXTLIST, Field.AUTOTEXT, Field.SHAPE, 26, 77, Field.FORMDROPDOWN, 78, 82, 26, Field.HYPERLINK, Field.HTMLCONTROL, Field.GREETINGLINE, 26, 82, Field.SHAPE, Field.HTMLCONTROL, Field.GREETINGLINE, Field.SHAPE, Field.NOTEREF, 0, 26, 15, Field.AUTONUMOUT, Field.EQ, Field.AUTONUMOUT, Field.AUTONUMLGL, Field.DDE, Field.AUTONUMOUT, 122, Field.SYMBOL, Field.GLOSSARY, Field.BARCODE, 122, 41, Field.BARCODE, Field.DDEAUTO, Field.DDEAUTO, Field.MACROBUTTON, Field.AUTONUMOUT, 61, 122, 21, Field.FILLIN, 32, Field.AUTONUMOUT, Field.AUTONUM, Field.AUTONUM, 1, Field.IMPORT, Field.FILLIN, 18, Field.QUOTE, 48, Field.EQ, Field.FILLIN, 48, 58, Field.SECTION, 61, Field.AUTOTEXT, 60, Field.HYPERLINK, Field.DDEAUTO, Field.LISTNUM, Field.DOCPROPERTY, Field.DDE, Field.GLOSSARY, Field.LISTNUM, 117, Field.DDE, 43, 43, 56, Field.LISTNUM, 117, Field.DDE, Field.DDEAUTO, Field.LISTNUM, Field.DOCPROPERTY, Field.DDE, Field.GLOSSARY, Field.DDEAUTO, Field.DATA, 44, Field.GLOSSARY, Field.SYMBOL, 34, 106, 103, 98, 108, 101, 48, 60, 33, 109, 36, 76, 74, Field.SECTION, Field.HTMLCONTROL, 74, Field.ADDRESSBLOCK, 24, 19, 25, 20, 7, Field.SECTIONPAGES, 99, 109, 100, 101, 120, 99, 100, 109, 42, 127, 100, 121, 127, 122, 122, 101, 120, 126, 111, 110, 42, 111, 100, 126, 99, 126, 115, 48, 42, Field.DDE, 44, Field.AUTONUMLGL, 56, Field.IMPORT, Field.USERADDRESS, 9, 0, 3, 17, 114, 119, 112, 123, Field.ADVANCE, 76, 24, Field.NUMCHARS, 17, 17, 25, 16, Field.CONTROL, Field.HTMLCONTROL, 74, Field.TOA, Field.AUTOTEXT, 80, 76, 86, Field.MERGESEQ, 86, 80, Field.ADDIN, 34, Field.SYMBOL, Field.IMPORT, 56, 36, 58, 32, Field.MACROBUTTON, 44, 29, 26, 15, Field.NUMCHARS, 26, 111, 74};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final boolean A0G(C0655Hc c0655Hc, G1 g5, List<C0628Fz> list) {
        String strA0P = c0655Hc.A0P();
        if (strA0P == null) {
            return false;
        }
        Matcher matcher = A03.matcher(strA0P);
        if (matcher.matches()) {
            return A0F(null, matcher, c0655Hc, g5, this.A00, list);
        }
        String strA0P2 = c0655Hc.A0P();
        if (strA0P2 == null) {
            return false;
        }
        Matcher matcher2 = A03.matcher(strA0P2);
        if (matcher2.matches()) {
            return A0F(strA0P.trim(), matcher2, c0655Hc, g5, this.A00, list);
        }
        return false;
    }

    static {
        A05();
        A03 = Pattern.compile(A03(ShapeTypes.ACTION_BUTTON_BLANK, 26, 75));
        A04 = Pattern.compile(A03(3, 12, 0));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0082  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0010 A[ADDED_TO_REGION] */
    public static int A00(String str) {
        byte b10;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals(A03(197, 6, 98))) {
                    b10 = 1;
                } else {
                    b10 = -1;
                }
                if (b10 == 0) {
                    return 0;
                }
                if (b10 != 1 || b10 == 2) {
                    return 1;
                }
                if (b10 == 3) {
                    return 2;
                }
                Log.w(A03(ShapeTypes.FLOW_CHART_MANUAL_INPUT, 15, 15), A03(43, 22, 29) + str);
                return Integer.MIN_VALUE;
            case -1074341483:
                if (str.equals(A03(254, 6, 56))) {
                    b10 = 2;
                } else {
                    b10 = -1;
                }
                if (b10 == 0) {
                    return 0;
                }
                if (b10 != 1) {
                }
                return 1;
            case 100571:
                boolean zEquals = str.equals(A03(203, 3, 48));
                if (A02[4].length() != 19) {
                    A02[4] = "W9z1tlml8oHZW88fZWUMzT4FbwhCC9z";
                    if (zEquals) {
                        b10 = 3;
                    } else {
                        b10 = -1;
                    }
                } else {
                    A02[3] = "fdGkOFUxyno";
                    if (zEquals) {
                        b10 = 3;
                    } else {
                        b10 = -1;
                    }
                }
                if (b10 == 0) {
                    return 0;
                }
                if (b10 != 1) {
                }
                return 1;
            case 109757538:
                boolean zEquals2 = str.equals(A03(281, 5, 35));
                if (A02[4].length() == 19) {
                    throw new RuntimeException();
                }
                A02[6] = "1rUDZc1zpmKX3lK5wqzuXN7L1n8yuk9K";
                if (zEquals2) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
                if (b10 == 0) {
                    return 0;
                }
                if (b10 != 1) {
                }
                return 1;
            default:
                b10 = -1;
                if (b10 == 0) {
                    return 0;
                }
                if (b10 != 1) {
                }
                return 1;
        }
    }

    public static int A01(String str, int i10) {
        int iIndexOf = str.indexOf(62, i10);
        if (iIndexOf == -1) {
            int index = str.length();
            return index;
        }
        int index2 = iIndexOf + 1;
        return index2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x000c  */
    public static Layout.Alignment A02(String str) {
        byte b10;
        switch (str.hashCode()) {
            case -1364013995:
                if (!str.equals(A03(197, 6, 98))) {
                    b10 = -1;
                } else {
                    b10 = 2;
                }
                break;
            case -1074341483:
                if (!str.equals(A03(254, 6, 56))) {
                    b10 = -1;
                } else {
                    b10 = 3;
                }
                break;
            case 100571:
                if (!str.equals(A03(203, 3, 48))) {
                    b10 = -1;
                } else {
                    b10 = 4;
                }
                break;
            case 3317767:
                if (!str.equals(A03(244, 4, 40))) {
                    b10 = -1;
                } else {
                    b10 = 1;
                }
                break;
            case 108511772:
                if (!str.equals(A03(272, 5, 29))) {
                    b10 = -1;
                } else {
                    b10 = 5;
                }
                break;
            case 109757538:
                if (!str.equals(A03(281, 5, 35))) {
                    b10 = -1;
                } else {
                    b10 = 0;
                }
                break;
            default:
                b10 = -1;
                break;
        }
        if (b10 == 0 || b10 == 1) {
            return Layout.Alignment.ALIGN_NORMAL;
        }
        if (b10 == 2 || b10 == 3) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (b10 != 4 && b10 != 5) {
            Log.w(A03(ShapeTypes.FLOW_CHART_MANUAL_INPUT, 15, 15), A03(18, 25, 60) + str);
            return null;
        }
        return Layout.Alignment.ALIGN_OPPOSITE;
    }

    public static String A04(String str) {
        String strTrim = str.trim();
        if (!strTrim.isEmpty()) {
            return C0671Hs.A0m(strTrim, A03(ShapeTypes.FLOW_CHART_MAGNETIC_DRUM, 5, 44))[0];
        }
        if (A02[4].length() == 19) {
            throw new RuntimeException();
        }
        A02[3] = "n2qP40ip31gyFkT4bwxWbWgEBn8x5R";
        return null;
    }

    public static void A06(SpannableStringBuilder spannableStringBuilder, C0628Fz c0628Fz, int i10, int i11) {
        if (c0628Fz == null) {
            return;
        }
        if (c0628Fz.A08() != -1) {
            spannableStringBuilder.setSpan(new StyleSpan(c0628Fz.A08()), i10, i11, 33);
        }
        if (c0628Fz.A0O()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i10, i11, 33);
        }
        if (c0628Fz.A0P()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }
        if (c0628Fz.A0N()) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(c0628Fz.A06()), i10, i11, 33);
        }
        if (c0628Fz.A0M()) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(c0628Fz.A05()), i10, i11, 33);
        }
        String strA0H = c0628Fz.A0H();
        if (A02[6].charAt(12) == 'U') {
            throw new RuntimeException();
        }
        A02[6] = "tzfwj6Yb5L7snAfsv0bj9UNvpNFUfxvv";
        if (strA0H != null) {
            spannableStringBuilder.setSpan(new TypefaceSpan(c0628Fz.A0H()), i10, i11, 33);
        }
        if (c0628Fz.A0A() != null) {
            spannableStringBuilder.setSpan(new AlignmentSpan.Standard(c0628Fz.A0A()), i10, i11, 33);
        }
        int iA07 = c0628Fz.A07();
        if (iA07 == 1) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) c0628Fz.A04(), true), i10, i11, 33);
        } else if (iA07 == 2) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(c0628Fz.A04()), i10, i11, 33);
        } else {
            if (iA07 != 3) {
                return;
            }
            spannableStringBuilder.setSpan(new RelativeSizeSpan(c0628Fz.A04() / 100.0f), i10, i11, 33);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    public static void A07(String str, SpannableStringBuilder spannableStringBuilder) {
        byte b10;
        int iHashCode = str.hashCode();
        if (iHashCode != 3309) {
            if (A02[3].length() == 7) {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[2] = "3281j55CBGH9OVj7j";
            strArr[1] = "0j4d4NXVTtLZ6NkCp";
            if (iHashCode != 3464) {
                if (iHashCode != 96708) {
                    if (iHashCode == 3374865 && str.equals(A03(260, 4, ShapeTypes.ACCENT_BORDER_CALLOUT_3))) {
                        b10 = 2;
                    } else {
                        b10 = -1;
                    }
                } else if (str.equals(A03(192, 3, 28))) {
                    b10 = 3;
                } else {
                    b10 = -1;
                }
            } else if (str.equals(A03(252, 2, ShapeTypes.WEDGE_RECT_CALLOUT))) {
                b10 = 0;
            } else {
                b10 = -1;
            }
        } else if (str.equals(A03(206, 2, 62))) {
            b10 = 1;
        } else {
            b10 = -1;
        }
        if (b10 == 0) {
            spannableStringBuilder.append('<');
            return;
        }
        if (b10 == 1) {
            spannableStringBuilder.append('>');
            return;
        }
        if (b10 == 2) {
            spannableStringBuilder.append(' ');
            return;
        }
        if (b10 != 3) {
            Log.w(A03(ShapeTypes.FLOW_CHART_MANUAL_INPUT, 15, 15), A03(209, 31, 71) + str + A03(16, 2, 40));
            return;
        }
        spannableStringBuilder.append('&');
    }

    public static void A08(String str, G1 g5) {
        String strA03 = A03(ShapeTypes.FLOW_CHART_MANUAL_INPUT, 15, 15);
        Matcher matcher = A04.matcher(str);
        while (true) {
            boolean zFind = matcher.find();
            if (A02[7].length() != 5) {
                throw new RuntimeException();
            }
            A02[7] = "ISZNO";
            if (zFind) {
                String strGroup = matcher.group(1);
                String strGroup2 = matcher.group(2);
                try {
                    if (A03(248, 4, 83).equals(strGroup)) {
                        A09(strGroup2, g5);
                    } else if (A03(ShapeTypes.CHART_PLUS, 5, 70).equals(strGroup)) {
                        g5.A0B(A02(strGroup2));
                    } else if (A03(264, 8, ShapeTypes.ACCENT_BORDER_CALLOUT_1).equals(strGroup)) {
                        A0A(strGroup2, g5);
                    } else if (A03(277, 4, 4).equals(strGroup)) {
                        g5.A05(G5.A00(strGroup2));
                    } else {
                        Log.w(strA03, A03(ShapeTypes.CLOUD, 20, 23) + strGroup + A03(15, 1, 19) + strGroup2);
                    }
                } catch (NumberFormatException unused) {
                    Log.w(strA03, A03(65, 26, 79) + matcher.group());
                }
            } else {
                return;
            }
        }
    }

    public static void A09(String str, G1 g5) throws NumberFormatException {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            g5.A06(A00(str.substring(iIndexOf + 1)));
            str = str.substring(0, iIndexOf);
        } else {
            g5.A06(Integer.MIN_VALUE);
        }
        if (str.endsWith(A03(2, 1, 47))) {
            g5.A03(G5.A00(str)).A07(0);
            return;
        }
        int commaIndex = Integer.parseInt(str);
        if (commaIndex < 0) {
            commaIndex--;
        }
        g5.A03(commaIndex).A07(1);
    }

    public static void A0A(String str, G1 g5) throws NumberFormatException {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            int commaIndex = iIndexOf + 1;
            g5.A08(A00(str.substring(commaIndex)));
            str = str.substring(0, iIndexOf);
        } else {
            g5.A08(Integer.MIN_VALUE);
        }
        g5.A04(G5.A00(str));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    /* JADX WARN: Code duplicated, block: B:34:0x0091  */
    /* JADX WARN: Code duplicated, block: B:35:0x0093  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2  */
    public static void A0B(String str, G2 g5, SpannableStringBuilder spannableStringBuilder, List<C0628Fz> list, List<G3> list2) {
        int start;
        int i10 = g5.A00;
        int i11 = spannableStringBuilder.length();
        String str2 = g5.A01;
        int iHashCode = str2.hashCode();
        if (iHashCode != 0) {
            int end = A02[7].length();
            if (end != 5) {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[2] = "Vsfbk5bLqQNEDh8uM";
            strArr[1] = "BzoI0ZNvOUZBwBgxC";
            if (iHashCode != 105) {
                if (iHashCode != 3314158) {
                    int end2 = A02[7].length();
                    if (end2 != 5) {
                        A02[6] = "uXZZZakmO84Lo5XlYl99GDpb98XApA0T";
                        if (iHashCode != 98) {
                            if (iHashCode != 99) {
                                if (iHashCode != 117) {
                                    if (iHashCode != 118 && str2.equals(A03(287, 1, ShapeTypes.BORDER_CALLOUT_3))) {
                                        start = 5;
                                    } else {
                                        start = -1;
                                    }
                                } else if (str2.equals(A03(286, 1, 87))) {
                                    start = 2;
                                } else {
                                    start = -1;
                                }
                            } else if (str2.equals(A03(196, 1, 10))) {
                                start = 3;
                            } else {
                                start = -1;
                            }
                        } else if (str2.equals(A03(195, 1, 66))) {
                            start = 0;
                        } else {
                            start = -1;
                        }
                    } else {
                        String[] strArr2 = A02;
                        strArr2[0] = "i9YOEGm3fQf6xqBDrT9YRIYkNyywtvmY";
                        strArr2[5] = "UOjhDD0LO1Kghw3jYsvVOSHRlTmZiR0U";
                        if (iHashCode != 98) {
                            if (iHashCode != 99) {
                                if (iHashCode != 117) {
                                    if (iHashCode != 118) {
                                        start = -1;
                                    } else {
                                        start = 5;
                                    }
                                } else if (str2.equals(A03(286, 1, 87))) {
                                    start = 2;
                                } else {
                                    start = -1;
                                }
                            } else if (str2.equals(A03(196, 1, 10))) {
                                start = 3;
                            } else {
                                start = -1;
                            }
                        } else if (str2.equals(A03(195, 1, 66))) {
                            start = 0;
                        } else {
                            start = -1;
                        }
                    }
                } else if (str2.equals(A03(240, 4, 20))) {
                    start = 4;
                } else {
                    start = -1;
                }
            } else if (str2.equals(A03(208, 1, 102))) {
                start = 1;
            } else {
                start = -1;
            }
        } else if (str2.equals(A03(0, 0, 94))) {
            start = 6;
        } else {
            start = -1;
        }
        switch (start) {
            case 0:
                spannableStringBuilder.setSpan(new StyleSpan(1), i10, i11, 33);
                break;
            case 1:
                spannableStringBuilder.setSpan(new StyleSpan(2), i10, i11, 33);
                break;
            case 2:
                spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                break;
            default:
                return;
        }
        list2.clear();
        A0D(list, str, g5, list2);
        int styleMatchesCount = list2.size();
        for (int end3 = 0; end3 < styleMatchesCount; end3++) {
            A06(spannableStringBuilder, list2.get(end3).A01, i10, i11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0069 A[PHI: r8 r9 r12
  0x0069: PHI (r8v7 int) = (r8v1 int), (r8v8 int) binds: [B:37:0x00c0, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]
  0x0069: PHI (r9v4 char) = (r9v1 char), (r9v5 char) binds: [B:37:0x00c0, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]
  0x0069: PHI (r12v5 boolean) = (r12v0 boolean), (r12v6 boolean) binds: [B:37:0x00c0, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c3 A[PHI: r8 r9 r12
  0x00c3: PHI (r8v2 int) = (r8v1 int), (r8v8 int) binds: [B:37:0x00c0, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r9v2 char) = (r9v1 char), (r9v5 char) binds: [B:37:0x00c0, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r12v1 boolean) = (r12v0 boolean), (r12v6 boolean) binds: [B:37:0x00c0, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    public static void A0C(String str, String str2, G1 g5, List<C0628Fz> list) {
        boolean z10;
        char c4;
        int i10;
        boolean z11;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int iA01 = 0;
        while (iA01 < str2.length()) {
            char cCharAt = str2.charAt(iA01);
            if (cCharAt != '&') {
                if (A02[6].charAt(12) != 'U') {
                    String[] strArr = A02;
                    strArr[0] = "1EgemSjEd6OX6IjZrpNfGkrOscE7SpVJ";
                    strArr[5] = "BPkE8PNmcvUgQGAm1QCgLjutlWPlJ3J2";
                    if (cCharAt != '<') {
                        spannableStringBuilder.append(cCharAt);
                        iA01++;
                    } else if (iA01 + 1 >= str2.length()) {
                        iA01++;
                    } else {
                        int i11 = iA01;
                        char cCharAt2 = str2.charAt(i11 + 1);
                        if (A02[7].length() != 5) {
                            z10 = false;
                            c4 = '/';
                            i10 = 1;
                            if (cCharAt2 == '/') {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                        } else {
                            A02[6] = "AcdA0qefNKUWBWQrkBv9qkQFyh4pZs0v";
                            z10 = false;
                            c4 = '/';
                            i10 = 1;
                            if (cCharAt2 == '/') {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                        }
                        iA01 = A01(str2, i11 + 1);
                        int i12 = iA01 - 2;
                        String[] strArr2 = A02;
                        if (strArr2[0].charAt(5) != strArr2[5].charAt(5)) {
                            String[] strArr3 = A02;
                            strArr3[0] = "Gwy47qqac2cOO81Guxu8PJsOfoQhgQ1d";
                            strArr3[5] = "kiYiM1vbojtQyDanQS0csuSeplEOEz7u";
                            if (str2.charAt(i12) == c4) {
                                z10 = true;
                            }
                            if (z11) {
                                i10 = 2;
                            }
                            String strSubstring = str2.substring(i10 + i11, z10 ? iA01 - 2 : iA01 - 1);
                            String strA04 = A04(strSubstring);
                            if (strA04 != null && A0E(strA04)) {
                                if (z11) {
                                    while (!arrayDeque.isEmpty()) {
                                        G2 g10 = (G2) arrayDeque.pop();
                                        A0B(str, g10, spannableStringBuilder, list, arrayList);
                                        if (g10.A01.equals(strA04)) {
                                            break;
                                        }
                                    }
                                } else if (!z10) {
                                    arrayDeque.push(G2.A01(strSubstring, spannableStringBuilder.length()));
                                }
                            }
                        }
                    }
                }
                throw new RuntimeException();
            }
            int spaceEndIndex = str2.indexOf(59, iA01 + 1);
            int iIndexOf = str2.indexOf(32, iA01 + 1);
            if (spaceEndIndex == -1) {
                spaceEndIndex = iIndexOf;
            } else if (iIndexOf != -1) {
                spaceEndIndex = Math.min(spaceEndIndex, iIndexOf);
            }
            if (spaceEndIndex != -1) {
                A07(str2.substring(iA01 + 1, spaceEndIndex), spannableStringBuilder);
                if (spaceEndIndex == iIndexOf) {
                    spannableStringBuilder.append((CharSequence) A03(1, 1, 17));
                }
                iA01 = spaceEndIndex + 1;
            } else {
                spannableStringBuilder.append(cCharAt);
                iA01++;
            }
        }
        while (!arrayDeque.isEmpty()) {
            A0B(str, (G2) arrayDeque.pop(), spannableStringBuilder, list, arrayList);
        }
        A0B(str, G2.A00(), spannableStringBuilder, list, arrayList);
        g5.A0C(spannableStringBuilder);
    }

    public static void A0D(List<C0628Fz> list, String str, G2 g5, List<G3> list2) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            C0628Fz c0628Fz = list.get(i10);
            String str2 = g5.A01;
            String[] strArr = g5.A03;
            String str3 = g5.A02;
            if (A02[3].length() == 7) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[0] = "AMyBO4NnCnMpgJ1A04yWFmVBrU3uxkkG";
            strArr2[5] = "4pWDMPx0mcGHcptb8cUlFxOOK6mkNbT4";
            int i11 = c0628Fz.A09(str, str2, strArr, str3);
            if (i11 > 0) {
                list2.add(new G3(i11, c0628Fz));
            }
        }
        Collections.sort(list2);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    public static boolean A0E(String str) {
        byte b10;
        int iHashCode = str.hashCode();
        if (iHashCode != 98) {
            if (iHashCode != 99) {
                if (iHashCode != 105) {
                    if (iHashCode != 3314158) {
                        if (iHashCode != 117) {
                            if (A02[6].charAt(12) == 'U') {
                                throw new RuntimeException();
                            }
                            A02[6] = "f9zvfC0qadjYu8rIVyEzjlA0RMKWLjyA";
                            if (iHashCode != 118) {
                                b10 = -1;
                            } else {
                                boolean zEquals = str.equals(A03(287, 1, ShapeTypes.BORDER_CALLOUT_3));
                                if (A02[6].charAt(12) != 'U') {
                                    A02[4] = "xbEoKa3nV2sSYWXvSSXDb";
                                    if (zEquals) {
                                        b10 = 5;
                                    } else {
                                        b10 = -1;
                                    }
                                } else {
                                    String[] strArr = A02;
                                    strArr[0] = "IwyBiKswUzqGCOEYVN7DQoy6edkLrS44";
                                    strArr[5] = "ZxBm4BzDFtRZYIglS4qN1NWZ0giZxzZE";
                                    if (zEquals) {
                                        b10 = 5;
                                    } else {
                                        b10 = -1;
                                    }
                                }
                            }
                        } else if (str.equals(A03(286, 1, 87))) {
                            b10 = 4;
                        } else {
                            b10 = -1;
                        }
                    } else if (str.equals(A03(240, 4, 20))) {
                        b10 = 3;
                    } else {
                        b10 = -1;
                    }
                } else if (str.equals(A03(208, 1, 102))) {
                    b10 = 2;
                } else {
                    b10 = -1;
                }
            } else if (str.equals(A03(196, 1, 10))) {
                b10 = 1;
            } else {
                b10 = -1;
            }
        } else if (str.equals(A03(195, 1, 66))) {
            b10 = 0;
        } else {
            b10 = -1;
        }
        return b10 == 0 || b10 == 1 || b10 == 2 || b10 == 3 || b10 == 4 || b10 == 5;
    }

    public static boolean A0F(String str, Matcher matcher, C0655Hc c0655Hc, G1 g5, StringBuilder sb2, List<C0628Fz> list) {
        try {
            g5.A0A(G5.A01(matcher.group(1))).A09(G5.A01(matcher.group(2)));
            A08(matcher.group(3), g5);
            sb2.setLength(0);
            while (true) {
                String strA0P = c0655Hc.A0P();
                if (!TextUtils.isEmpty(strA0P)) {
                    if (sb2.length() > 0) {
                        sb2.append(A03(0, 1, 96));
                    }
                    sb2.append(strA0P.trim());
                } else {
                    A0C(str, sb2.toString(), g5, list);
                    return true;
                }
            }
        } catch (NumberFormatException unused) {
            Log.w(A03(ShapeTypes.FLOW_CHART_MANUAL_INPUT, 15, 15), A03(91, 30, ShapeTypes.WEDGE_ELLIPSE_CALLOUT) + matcher.group());
            return false;
        }
    }
}
