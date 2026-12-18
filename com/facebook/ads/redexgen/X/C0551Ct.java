package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ct, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@TargetApi(16)
public final class C0551Ct {
    public static byte[] A07;
    public static String[] A08 = {"l47F2JAJicAi7iJT7Ur8ZlCw", "pcnHbOoGzPExKCHxm2AK1l1xVYlhX3pn", "L7qDH0sZJIKjQPetVGF", "mKMCCcAhi76NHeIY7m5kov", "q39HFngYrns05eD5pjaqNYndLlzCP1N1", "S0mWvWCgmnvtEg9hs9CnV7qg", "HTiL2pHQ4MkdfTxzAGhBA6OvrbDKlrFs", "nbOKc9xHpWJnEmTOZOJWDKzO97xo4CwF"};

    @Nullable
    public final MediaCodecInfo.CodecCapabilities A00;

    @Nullable
    public final String A01;
    public final String A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 121);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A07 = new byte[]{-54, 30, 25, -54, 29, 17, -39, -51, 8, Field.AUTONUMOUT, 102, 102, 104, 96, Field.HYPERLINK, Field.CONTROL, 64, Field.ADVANCE, 107, Field.AUTONUM, Field.HTMLCONTROL, Field.ADVANCE, 97, 97, Field.HYPERLINK, Field.SHAPE, Field.AUTONUMOUT, Field.CONTROL, Field.ADDRESSBLOCK, 104, 102, 103, 96, Field.HYPERLINK, 97, 103, Field.DDE, 19, 56, 106, 106, 108, 100, Field.BIDIOUTLINE, Field.HTMLCONTROL, 74, 108, 103, 103, 102, 105, 107, 23, 82, Field.AUTONUMLGL, 77, 76, Field.ADDIN, Field.TOA, 43, Field.CONTROL, 76, 77, Field.MERGESEQ, Field.EQ, 86, 78, Field.CONTROL, 4, Field.PAGEREF, 9, 43, Field.ASK, Field.ASK, Field.PAGEREF, Field.DATA, 42, -42, 17, 77, 58, -3, 56, 36, Field.FILLIN, 36, Field.MACROBUTTON, Field.IMPORT, 44, Field.SYMBOL, Field.DATA, -16, Field.MACROBUTTON, Field.GLOSSARY, 36, 60, Field.PAGEREF, 36, Field.ASK, Field.DDEAUTO, Field.NUMCHARS, Field.FILLIN, 36, 34, 41, -23, 30, Field.NUMCHARS, 43, Field.DDEAUTO, -31, -20, -23, -25, -18, -82, -10, -61, -31, -16, -13, 58, 78, 61, Field.SECTIONPAGES, Field.NOTEREF, 8, 12, 64, Field.TOA, Field.TOA, 6, 26, 9, 14, 20, -44, 6, 8, -40, 59, Field.AUTOTEXT, Field.USERADDRESS, Field.INCLUDEPICTURE, Field.TOA, 9, 59, Field.FORMCHECKBOX, 76, 7, Field.ADDIN, 60, 20, Field.DATA, 23, Field.NUMCHARS, 34, -30, 24, 20, 22, -26, Field.INCLUDETEXT, Field.HYPERLINK, Field.FORMCHECKBOX, 76, 82, 18, Field.TOA, Field.AUTOTEXT, Field.INCLUDETEXT, Field.FORMTEXT, 24, 44, Field.NUMWORDS, 32, Field.ASK, -26, 30, -18, -24, -24, -28, 24, Field.QUOTE, 24, Field.DDEAUTO, -25, -5, -22, -17, -11, -75, -19, -67, -73, -73, -77, -13, -14, -25, -3, 36, 56, Field.FILLIN, 44, Field.GOTOBUTTON, -14, 42, Field.AUTONUM, 48, -3, 17, 0, 5, 11, -53, 9, 12, -48, -3, -55, 8, -3, 16, 9, 7, Field.NUMWORDS, 10, 15, 21, -43, 19, 22, 11, 13, Field.AUTONUM, 74, Field.SYMBOL, Field.USERADDRESS, Field.INCLUDETEXT, 4, Field.INCLUDETEXT, Field.FILESIZE, 74, Field.NOTEREF, Field.BARCODE, Field.FORMDROPDOWN, Field.SECTIONPAGES, Field.FORMCHECKBOX, 77, 13, 80, Field.BARCODE, Field.DOCPROPERTY, Field.FILLIN, 59, 42, Field.GLOSSARY, Field.AUTONUMLGL, -11, 60, Field.AUTONUMLGL, 56, Field.DATA, Field.GLOSSARY, Field.SYMBOL, 14, 19, 12, 25, 25, 16, 23, -18, 26, 32, 25, 31, -39, 12, -18, 12, Field.NUMWORDS, 30, 5, 10, 3, 16, 16, 7, 14, -27, 17, 23, 16, 22, -48, 5, 3, 18, 21, 44, Field.EQ, 42, Field.IMPORT, Field.IMPORT, Field.DDEAUTO, Field.AUTONUMLGL, 12, 56, Field.USERADDRESS, Field.IMPORT, 61, -9, 60, Field.USERADDRESS, Field.SYMBOL, Field.SYMBOL, 56, 59, 61, -11, -23, -17, -5, -16, -15, -17, -70, -7, -11, -7, -15, -84, Field.CONTROL, 99, Field.HYPERLINK, Field.AUTOTEXTLIST, Field.CONTROL, 34, 100, 102, 99, Field.LISTNUM, Field.ADDRESSBLOCK, 96, Field.AUTOTEXTLIST, 64, Field.AUTOTEXTLIST, 106, Field.AUTOTEXTLIST, 96, 32, 20, 16, -2, 10, 13, 9, 2, -17, -2, 17, 2, -53, -2, -32, -2, 13, 16, Field.CONTROL, Field.FILESIZE, Field.ADDIN, Field.ADVANCE, 80, Field.TOA, Field.AUTONUM, Field.FILESIZE, Field.HYPERLINK, Field.TOA, 18, Field.FORMCHECKBOX, Field.FILESIZE, Field.ADVANCE, Field.CONTROL, Field.DDEAUTO, Field.NUMCHARS, Field.DATA, 43, Field.FILLIN, 32, 13, Field.NUMCHARS, Field.GLOSSARY, 32, -23, Field.DDEAUTO, 48, 43, 43, 42, Field.DDE, Field.GLOSSARY, -25, -37, 20, 6, 4, 22, 19, 6, -50, 17, 13, 2, 26, 3, 2, 4, 12, Field.ADDIN, Field.FORMCHECKBOX, Field.HYPERLINK, Field.INCLUDEPICTURE, 31, 76, Field.SECTIONPAGES, 48, Field.BARCODE, 82, Field.INCLUDEPICTURE, 12, Field.SECTION, Field.BARCODE, 78, Field.ADDIN, 9, -1, 16, -5, -41, 4, -6, -24, -9, 10, -5, -60, 8, 5, 10, -9, 10, -5, -6, -62, -74, 80, Field.FORMTEXT, Field.CONTROL, Field.SECTIONPAGES, 30, Field.MERGESEQ, Field.SECTION, Field.GLOSSARY, Field.USERADDRESS, Field.ADDIN, Field.SECTIONPAGES, 11, 80, 82, 77, 77, 76, Field.AUTOTEXT, Field.ADDIN, 9, -3, Field.DATA, 30, Field.GLOSSARY, 26, -10, Field.QUOTE, 25, 7, 22, 41, 26, -29, 43, -8, 22, Field.PAGEREF, Field.DATA, 30, 31, 24, 24, 15, 22, 15, 14, -41, 26, 22, 11, Field.QUOTE, 12, 11, 13, 21, 58};
    }

    static {
        A04();
    }

    public C0551Ct(String str, @Nullable String str2, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12) {
        this.A02 = (String) HD.A01(str);
        this.A01 = str2;
        this.A00 = codecCapabilities;
        this.A04 = z10;
        boolean z13 = true;
        this.A03 = (z11 || codecCapabilities == null || !A07(codecCapabilities)) ? false : true;
        this.A06 = codecCapabilities != null && A0B(codecCapabilities);
        if (!z12 && (codecCapabilities == null || !A09(codecCapabilities))) {
            z13 = false;
        }
        this.A05 = z13;
    }

    public static int A00(String str, String str2, int i10) {
        int i11;
        if (i10 > 1 || ((C0671Hs.A02 >= 26 && i10 > 0) || A03(226, 10, 45).equals(str2) || A03(ShapeTypes.CLOUD, 10, 96).equals(str2) || A03(ShapeTypes.FLOW_CHART_PREPARATION, 12, 97).equals(str2) || A03(211, 15, 35).equals(str2) || A03(FunctionEval.FunctionID.EXTERNAL_FUNC, 12, 77).equals(str2) || A03(236, 10, 92).equals(str2) || A03(246, 9, 101).equals(str2) || A03(ShapeTypes.ACTION_BUTTON_HOME, 10, 106).equals(str2) || A03(ShapeTypes.ACTION_BUTTON_MOVIE, 15, 62).equals(str2) || A03(ShapeTypes.CHART_PLUS, 15, 13).equals(str2) || A03(202, 9, 74).equals(str2))) {
            return i10;
        }
        if (A03(ShapeTypes.PLUS, 9, 44).equals(str2)) {
            i11 = 6;
        } else {
            String strA03 = A03(ShapeTypes.FLOW_CHART_OFFLINE_STORAGE, 10, 58);
            if (A08[4].charAt(25) == 'Z') {
                throw new RuntimeException();
            }
            A08[4] = "P3Nhh7RBH5ErFPjvJQxGDiPekJNUcZJn";
            if (strA03.equals(str2)) {
                i11 = 16;
            } else {
                i11 = 30;
            }
        }
        Log.w(A03(54, 14, 111), A03(9, 29, ShapeTypes.RIBBON) + str + A03(6, 3, 52) + i10 + A03(0, 4, 49) + i11 + A03(79, 1, ShapeTypes.WEDGE_ELLIPSE_CALLOUT));
        return i11;
    }

    public static C0551Ct A01(String str) {
        return new C0551Ct(str, null, null, true, false, false);
    }

    public static C0551Ct A02(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11) {
        return new C0551Ct(str, str2, codecCapabilities, false, z10, z11);
    }

    private void A05(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(A03(38, 16, ShapeTypes.LEFT_RIGHT_RIBBON));
        sb2.append(str);
        String strA03 = A03(80, 3, 100);
        sb2.append(strA03);
        sb2.append(this.A02);
        sb2.append(A03(4, 2, ShapeTypes.CLOUD_CALLOUT));
        sb2.append(this.A01);
        sb2.append(strA03);
        sb2.append(C0671Hs.A04);
        sb2.append(A03(79, 1, ShapeTypes.WEDGE_ELLIPSE_CALLOUT));
        sb2.toString();
    }

    private void A06(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(A03(68, 11, 61));
        sb2.append(str);
        String strA03 = A03(80, 3, 100);
        sb2.append(strA03);
        sb2.append(this.A02);
        sb2.append(A03(4, 2, ShapeTypes.CLOUD_CALLOUT));
        sb2.append(this.A01);
        sb2.append(strA03);
        sb2.append(C0671Hs.A04);
        sb2.append(A03(79, 1, ShapeTypes.WEDGE_ELLIPSE_CALLOUT));
        sb2.toString();
    }

    public static boolean A07(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C0671Hs.A02 >= 19 && A08(codecCapabilities);
    }

    @TargetApi(19)
    public static boolean A08(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(A03(83, 17, 74));
    }

    public static boolean A09(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C0671Hs.A02 >= 21 && A0A(codecCapabilities);
    }

    @TargetApi(21)
    public static boolean A0A(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(A03(406, 15, 40));
    }

    public static boolean A0B(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C0671Hs.A02 >= 21 && A0C(codecCapabilities);
    }

    @TargetApi(21)
    public static boolean A0C(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(A03(496, 17, 49));
    }

    @TargetApi(21)
    public static boolean A0D(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d) {
        if (d == -1.0d || d <= 0.0d) {
            return videoCapabilities.isSizeSupported(i10, i11);
        }
        return videoCapabilities.areSizeAndRateSupported(i10, i11, d);
    }

    @TargetApi(21)
    public final Point A0E(int i10, int i11) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.A00;
        if (codecCapabilities == null) {
            A06(A03(100, 10, 66));
            return null;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            A06(A03(110, 11, 7));
            return null;
        }
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int heightAlignment2 = C0671Hs.A04(i10, widthAlignment);
        return new Point(heightAlignment2 * widthAlignment, C0671Hs.A04(i11, heightAlignment) * heightAlignment);
    }

    @TargetApi(21)
    public final boolean A0F(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.A00;
        if (codecCapabilities == null) {
            A06(A03(285, 17, 41));
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            A06(A03(267, 18, 50));
            return false;
        }
        if (A00(this.A02, this.A01, audioCapabilities.getMaxInputChannelCount()) < i10) {
            A06(A03(302, 22, 80) + i10);
            return false;
        }
        return true;
    }

    @TargetApi(21)
    public final boolean A0G(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.A00;
        if (codecCapabilities == null) {
            String strA03 = A03(371, 15, 107);
            String[] strArr = A08;
            if (strArr[7].charAt(27) == strArr[1].charAt(27)) {
                throw new RuntimeException();
            }
            A08[4] = "1TDMmIQfG5hcmUgl4hLs4ptEQsykv9BZ";
            A06(strA03);
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            A06(A03(355, 16, 36));
            return false;
        }
        if (!audioCapabilities.isSampleRateSupported(i10)) {
            A06(A03(386, 20, 66) + i10);
            return false;
        }
        return true;
    }

    @TargetApi(21)
    public final boolean A0H(int i10, int i11, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.A00;
        if (codecCapabilities == null) {
            A06(A03(421, 16, 101));
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            A06(A03(479, 17, 60));
            return false;
        }
        if (!A0D(videoCapabilities, i10, i11, d)) {
            String strA03 = A03(513, 1, 73);
            if (i10 >= i11 || !A0D(videoCapabilities, i11, i10, d)) {
                A06(A03(458, 21, 100) + i10 + strA03 + i11 + strA03 + d);
                return false;
            }
            A05(A03(437, 21, 29) + i10 + strA03 + i11 + strA03 + d);
            return true;
        }
        return true;
    }

    public final boolean A0I(String str) {
        if (str == null || this.A01 == null) {
            return true;
        }
        String strA05 = HV.A05(str);
        if (A08[4].charAt(25) != 'Z') {
            String[] strArr = A08;
            strArr[7] = "DCoMJKO3SQRZ9AZ8Punft1OMrNVoZ9FQ";
            strArr[1] = "kGwQMpRYxL2xz4mLYOs80Kob4iU3fTuT";
            if (strA05 == null) {
                return true;
            }
            boolean zEquals = this.A01.equals(strA05);
            String strA03 = A03(4, 2, ShapeTypes.CLOUD_CALLOUT);
            String codecMimeType = A08[6];
            if (codecMimeType.charAt(14) != 'p') {
                A08[6] = "vbTHdtkviQLZpSNmsPVzchXkRABJSF9Q";
                if (!zEquals) {
                    A06(A03(324, 11, 19) + str + strA03 + strA05);
                    return false;
                }
                Pair<Integer, Integer> pairA02 = D4.A02(str);
                if (pairA02 == null) {
                    return true;
                }
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : A0J()) {
                    if (codecProfileLevel.profile == ((Integer) pairA02.first).intValue() && codecProfileLevel.level >= ((Integer) pairA02.second).intValue()) {
                        return true;
                    }
                }
                A06(A03(335, 20, ShapeTypes.RIBBON_2) + str + strA03 + strA05);
                return false;
            }
        }
        throw new RuntimeException();
    }

    public final MediaCodecInfo.CodecProfileLevel[] A0J() {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.A00;
        if (codecCapabilities == null || codecCapabilities.profileLevels == null) {
            return new MediaCodecInfo.CodecProfileLevel[0];
        }
        return this.A00.profileLevels;
    }
}
