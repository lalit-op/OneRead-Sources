package com.facebook.ads.redexgen.X;

import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import com.facebook.ads.internal.exoplayer2.thirdparty.trackselection.DefaultTrackSelector$Parameters;
import com.facebook.ads.internal.exoplayer2.thirdparty.trackselection.DefaultTrackSelector$SelectionOverride;
import com.google.android.gms.common.api.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class B7 extends AbstractC0999Ur {
    public static byte[] A02;
    public static String[] A03 = {"x6AsNgj7kZHrnoNYywGy3amTsD0l", "S34B6ywREx44pNmlWPMRcx17PIA7Fyf2", "1XorlyLpztZAXiZGzmiFCBwFfMWU", "T5Z409y2ECpb8uf8T6KWShvwgb", "8Qiq8HU85lCoFhvN1dBY3zigvCratExc", "EyxqnSMNDXwhS4zpORn6ov", "S8xh7faol6xkg145s9aDIWkyvYFJ4njt", "Q6jD8cwEOZ"};
    public static final int[] A04;

    @Nullable
    public final GI A00;
    public final AtomicReference<DefaultTrackSelector$Parameters> A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static int A03(TrackGroup trackGroup, int[] iArr, int i10, @Nullable String str, int i11, int i12, int i13, List<Integer> list) {
        int i14 = 0;
        for (int i15 = 0; i15 < list.size(); i15++) {
            int iIntValue = list.get(i15).intValue();
            if (A0L(trackGroup.A01(iIntValue), str, iArr[iIntValue], i10, i11, i12, i13)) {
                i14++;
            }
        }
        return i14;
    }

    public static String A0C(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.ACCENT_BORDER_CALLOUT_3);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0E() {
        A02 = new byte[]{96, 123, 113};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0F(TrackGroup trackGroup, int[] iArr, int i10, @Nullable String str, int i11, int i12, int i13, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int iIntValue = list.get(size).intValue();
            if (!A0L(trackGroup.A01(iIntValue), str, iArr[iIntValue], i10, i11, i12, i13)) {
                list.remove(size);
            }
        }
    }

    static {
        A0E();
        A04 = new int[0];
    }

    public B7() {
        this((GI) null);
    }

    public B7(@Nullable GI gi2) {
        this.A00 = gi2;
        this.A01 = new AtomicReference<>(DefaultTrackSelector$Parameters.A0J);
    }

    public static int A00(int i10, int i11) {
        if (i10 == -1) {
            return i11 == -1 ? 0 : -1;
        }
        if (i11 == -1) {
            return 1;
        }
        return i10 - i11;
    }

    public static int A01(int i10, int i11) {
        if (i10 > i11) {
            return 1;
        }
        return i11 > i10 ? -1 : 0;
    }

    public static int A04(TrackGroup trackGroup, int[] iArr, G9 g10) {
        int i10 = 0;
        for (int i11 = 0; i11 < count; i11++) {
            Format formatA01 = trackGroup.A01(i11);
            int count = iArr[i11];
            if (A0J(formatA01, count, g10)) {
                i10++;
            }
        }
        return i10;
    }

    public static Point A05(boolean z10, int tempViewportWidth, int i10, int i11, int i12) {
        if (z10) {
            if ((i11 > i12) != (tempViewportWidth > i10)) {
                tempViewportWidth = i10;
                i10 = tempViewportWidth;
            }
        }
        if (i11 * i10 >= i12 * tempViewportWidth) {
            return new Point(tempViewportWidth, C0671Hs.A04(tempViewportWidth * i12, i11));
        }
        return new Point(C0671Hs.A04(i10 * i11, i12), i10);
    }

    @Nullable
    private final GJ A06(int i10, TrackGroupArray trackGroupArray, int[][] iArr, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters) throws C9F {
        TrackGroup trackGroup = null;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int selectedTrackScore = trackGroupArray.A01;
            String[] strArr = A03;
            if (strArr[2].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            A03[6] = "SAKR2CqoaYLk1divdPOMyt7jgjpsUw2M";
            if (i13 < selectedTrackScore) {
                TrackGroup trackGroupA01 = trackGroupArray.A01(i13);
                int[] iArr2 = iArr[i13];
                for (int selectedTrackScore2 = 0; selectedTrackScore2 < trackGroupA01.A01; selectedTrackScore2++) {
                    if (A0H(iArr2[selectedTrackScore2], defaultTrackSelector$Parameters.A0B)) {
                        int selectedTrackIndex = (trackGroupA01.A01(selectedTrackScore2).A0D & 1) != 0 ? 2 : 1;
                        if (A0H(iArr2[selectedTrackScore2], false)) {
                            selectedTrackIndex += 1000;
                        }
                        if (selectedTrackIndex > i12) {
                            trackGroup = trackGroupA01;
                            i11 = selectedTrackScore2;
                            i12 = selectedTrackIndex;
                        }
                    }
                }
                i13++;
            } else {
                if (trackGroup == null) {
                    return null;
                }
                return new C0511At(trackGroup, i11);
            }
        }
    }

    @Nullable
    public static GJ A07(TrackGroupArray trackGroupArray, int[][] iArr, int i10, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters, GI gi2) throws C9F {
        int i11;
        if (defaultTrackSelector$Parameters.A0A) {
            i11 = 24;
        } else {
            i11 = 16;
        }
        boolean z10 = defaultTrackSelector$Parameters.A09 && (i10 & i11) != 0;
        for (int i12 = 0; i12 < trackGroupArray.A01; i12++) {
            TrackGroup trackGroupA01 = trackGroupArray.A01(i12);
            int[] iArrA0O = A0O(trackGroupA01, iArr[i12], z10, i11, defaultTrackSelector$Parameters.A03, defaultTrackSelector$Parameters.A02, defaultTrackSelector$Parameters.A01, defaultTrackSelector$Parameters.A06, defaultTrackSelector$Parameters.A05, defaultTrackSelector$Parameters.A0F);
            if (iArrA0O.length > 0) {
                return ((GI) HD.A01(gi2)).A4X(trackGroupA01, iArrA0O);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    @Nullable
    private final GJ A08(TrackGroupArray trackGroupArray, int[][] iArr, int i10, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters, @Nullable GI gi2) throws C9F {
        int groupIndex = -1;
        int i11 = -1;
        GA trackScore = null;
        for (int i12 = 0; i12 < selectedTrackIndex; i12++) {
            TrackGroup trackGroupA01 = trackGroupArray.A01(i12);
            int[] iArr2 = iArr[i12];
            for (int i13 = 0; i13 < selectedTrackIndex; i13++) {
                int selectedGroupIndex = iArr2[i13];
                if (A0H(selectedGroupIndex, defaultTrackSelector$Parameters.A0B)) {
                    Format formatA01 = trackGroupA01.A01(i13);
                    int selectedTrackIndex = iArr2[i13];
                    GA ga2 = new GA(formatA01, defaultTrackSelector$Parameters, selectedTrackIndex);
                    if (trackScore != null) {
                        int selectedTrackIndex2 = ga2.A00(trackScore);
                        if (selectedTrackIndex2 > 0) {
                            i11 = i12;
                            groupIndex = i13;
                            trackScore = ga2;
                        }
                    } else {
                        i11 = i12;
                        groupIndex = i13;
                        trackScore = ga2;
                    }
                }
            }
        }
        if (i11 == -1) {
            return null;
        }
        TrackGroup trackGroupA02 = trackGroupArray.A01(i11);
        if (!defaultTrackSelector$Parameters.A0D && gi2 != null) {
            int[] iArrA0N = A0N(trackGroupA02, iArr[i11], defaultTrackSelector$Parameters.A09);
            int selectedTrackIndex3 = iArrA0N.length;
            if (selectedTrackIndex3 > 0) {
                return gi2.A4X(trackGroupA02, iArrA0N);
            }
        }
        return new C0511At(trackGroupA02, groupIndex);
    }

    @Nullable
    private final GJ A09(TrackGroupArray trackGroupArray, int[][] iArr, int i10, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters, @Nullable GI gi2) throws C9F {
        GJ gjA07 = null;
        if (!defaultTrackSelector$Parameters.A0D && gi2 != null) {
            gjA07 = A07(trackGroupArray, iArr, i10, defaultTrackSelector$Parameters, gi2);
        }
        if (gjA07 == null) {
            return A0A(trackGroupArray, iArr, defaultTrackSelector$Parameters);
        }
        return gjA07;
    }

    @Nullable
    public static GJ A0A(TrackGroupArray trackGroupArray, int[][] iArr, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters) {
        int formatPixelCount;
        TrackGroup trackGroup = null;
        int selectedPixelCount = 0;
        int i10 = 0;
        int selectedBitrate = -1;
        int selectedTrackScore = -1;
        int selectedTrackIndex = 0;
        while (selectedTrackIndex < trackGroupArray.A01) {
            TrackGroup trackGroupA01 = trackGroupArray.A01(selectedTrackIndex);
            List<Integer> listA0D = A0D(trackGroupA01, defaultTrackSelector$Parameters.A06, defaultTrackSelector$Parameters.A05, defaultTrackSelector$Parameters.A0F);
            int[] iArr2 = iArr[selectedTrackIndex];
            for (int i11 = 0; i11 < trackGroupA01.A01; i11++) {
                if (A0H(iArr2[i11], defaultTrackSelector$Parameters.A0B)) {
                    Format formatA01 = trackGroupA01.A01(i11);
                    int trackScore = (!listA0D.contains(Integer.valueOf(i11)) || (formatA01.A0F != -1 && formatA01.A0F > defaultTrackSelector$Parameters.A03) || ((formatA01.A08 != -1 && formatA01.A08 > defaultTrackSelector$Parameters.A02) || (formatA01.A04 != -1 && formatA01.A04 > defaultTrackSelector$Parameters.A01))) ? 0 : 1;
                    if (trackScore != 0 || defaultTrackSelector$Parameters.A0C) {
                        int i12 = trackScore != 0 ? 2 : 1;
                        boolean zA0H = A0H(iArr2[i11], false);
                        if (zA0H) {
                            i12 += 1000;
                        }
                        int comparisonResult = i12 > i10 ? 1 : 0;
                        if (i12 == i10) {
                            if (defaultTrackSelector$Parameters.A0D) {
                                comparisonResult = A00(formatA01.A04, selectedBitrate) < 0 ? 1 : 0;
                            } else {
                                int formatPixelCount2 = formatA01.A0E();
                                if (formatPixelCount2 != selectedTrackScore) {
                                    formatPixelCount = A00(formatPixelCount2, selectedTrackScore);
                                } else {
                                    int comparisonResult2 = formatA01.A04;
                                    formatPixelCount = A00(comparisonResult2, selectedBitrate);
                                }
                                if (zA0H && trackScore != 0) {
                                    comparisonResult = formatPixelCount > 0 ? 1 : 0;
                                } else {
                                    comparisonResult = formatPixelCount < 0 ? 1 : 0;
                                }
                            }
                        }
                        if (comparisonResult != 0) {
                            trackGroup = trackGroupA01;
                            selectedPixelCount = i11;
                            i10 = i12;
                            selectedBitrate = formatA01.A04;
                            selectedTrackScore = formatA01.A0E();
                        }
                    }
                }
            }
            selectedTrackIndex++;
            if (A03[0].length() == 12) {
                throw new RuntimeException();
            }
            A03[4] = "bCwtkc2wOedKECeOVuhxXwTg9CG4Se5g";
        }
        if (trackGroup == null) {
            return null;
        }
        return new C0511At(trackGroup, selectedPixelCount);
    }

    @Nullable
    private final GJ A0B(TrackGroupArray trackGroupArray, int[][] iArr, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters) throws C9F {
        int i10;
        int i11;
        TrackGroup trackGroup = null;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < trackGroupArray.A01; i14++) {
            TrackGroup trackGroupA01 = trackGroupArray.A01(i14);
            int[] iArr2 = iArr[i14];
            int i15 = 0;
            while (true) {
                int i16 = trackGroupA01.A01;
                String[] strArr = A03;
                if (strArr[2].length() == strArr[5].length()) {
                    throw new RuntimeException();
                }
                A03[4] = "g6y39jHfRyWLL92XZpLOvUojVqW51SGk";
                if (i15 < i16) {
                    if (A0H(iArr2[i15], defaultTrackSelector$Parameters.A0B)) {
                        Format formatA01 = trackGroupA01.A01(i15);
                        int i17 = formatA01.A0D & (defaultTrackSelector$Parameters.A00 ^ (-1));
                        boolean z10 = (i17 & 1) != 0;
                        boolean z11 = (i17 & 2) != 0;
                        boolean zA0K = A0K(formatA01, defaultTrackSelector$Parameters.A08);
                        if (zA0K || (defaultTrackSelector$Parameters.A0E && A0I(formatA01))) {
                            if (z10) {
                                i10 = 8;
                            } else if (!z11) {
                                i10 = 6;
                            } else {
                                i10 = 4;
                            }
                            i11 = i10 + (zA0K ? 1 : 0);
                        } else if (z10) {
                            i11 = 3;
                        } else if (z11) {
                            if (A0K(formatA01, defaultTrackSelector$Parameters.A07)) {
                                i11 = 2;
                            } else {
                                i11 = 1;
                            }
                        }
                        if (A0H(iArr2[i15], false)) {
                            i11 += 1000;
                        }
                        if (i11 > i13) {
                            trackGroup = trackGroupA01;
                            i12 = i15;
                            i13 = i11;
                        }
                    }
                    i15++;
                }
            }
        }
        if (trackGroup == null) {
            return null;
        }
        return new C0511At(trackGroup, i12);
    }

    public static List<Integer> A0D(TrackGroup trackGroup, int i10, int i11, boolean z10) {
        ArrayList arrayList = new ArrayList(trackGroup.A01);
        for (int i12 = 0; i12 < trackGroup.A01; i12++) {
            arrayList.add(Integer.valueOf(i12));
        }
        if (i10 == Integer.MAX_VALUE || i11 == Integer.MAX_VALUE) {
            return arrayList;
        }
        int i13 = a.d.API_PRIORITY_OTHER;
        for (int videoPixels = 0; videoPixels < trackGroup.A01; videoPixels++) {
            Format formatA01 = trackGroup.A01(videoPixels);
            if (formatA01.A0F > 0 && formatA01.A08 > 0) {
                Point pointA05 = A05(z10, i10, i11, formatA01.A0F, formatA01.A08);
                int i14 = formatA01.A0F * formatA01.A08;
                if (formatA01.A0F >= ((int) (pointA05.x * 0.98f)) && formatA01.A08 >= ((int) (pointA05.y * 0.98f)) && i14 < i13) {
                    i13 = i14;
                }
            }
        }
        if (i13 != Integer.MAX_VALUE) {
            for (int maxVideoPixelsToRetain = arrayList.size() - 1; maxVideoPixelsToRetain >= 0; maxVideoPixelsToRetain--) {
                int i15 = trackGroup.A01(((Integer) arrayList.get(maxVideoPixelsToRetain)).intValue()).A0E();
                if (i15 == -1 || i15 > i13) {
                    arrayList.remove(maxVideoPixelsToRetain);
                }
            }
        }
        return arrayList;
    }

    public static void A0G(GH gh2, int[][][] iArr, C04819o[] c04819oArr, GJ[] gjArr, int i10) {
        if (i10 == 0) {
            return;
        }
        int i11 = -1;
        int i12 = -1;
        boolean z10 = true;
        int i13 = 0;
        while (true) {
            int tunnelingAudioRendererIndex = gh2.A00();
            if (i13 >= tunnelingAudioRendererIndex) {
                break;
            }
            int i14 = gh2.A01(i13);
            GJ gj = gjArr[i13];
            if ((i14 == 1 || i14 == 2) && gj != null && A0M(iArr[i13], gh2.A02(i13), gj)) {
                if (i14 == 1) {
                    if (i11 != -1) {
                        z10 = false;
                        break;
                    }
                    i11 = i13;
                } else {
                    if (i12 != -1) {
                        z10 = false;
                        break;
                    }
                    i12 = i13;
                }
            }
            i13++;
        }
        if (z10 & ((i11 == -1 || i12 == -1) ? false : true)) {
            C04819o c04819o = new C04819o(i10);
            c04819oArr[i11] = c04819o;
            c04819oArr[i12] = c04819o;
        }
    }

    public static boolean A0H(int i10, boolean z10) {
        int i11 = i10 & 7;
        return i11 == 4 || (z10 && i11 == 3);
    }

    public static boolean A0I(Format format) {
        return TextUtils.isEmpty(format.A0N) || A0K(format, A0C(0, 3, 97));
    }

    public static boolean A0J(Format format, int i10, G9 g10) {
        if (!A0H(i10, false) || format.A05 != g10.A00 || format.A0C != g10.A01) {
            return false;
        }
        String str = g10.A02;
        String[] strArr = A03;
        if (strArr[3].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        A03[4] = "Z4TnxuroRrU42RhZWOmYjmwLcPTU1MVO";
        return str == null || TextUtils.equals(g10.A02, format.A0O);
    }

    public static boolean A0K(Format format, @Nullable String str) {
        if (str != null) {
            boolean zEquals = TextUtils.equals(str, C0671Hs.A0L(format.A0N));
            if (A03[1].charAt(28) != 'F') {
                throw new RuntimeException();
            }
            A03[6] = "X09dGmvImKzkjml92Go2OBGPrO7s8ElS";
            if (zEquals) {
                return true;
            }
        }
        return false;
    }

    public static boolean A0L(Format format, @Nullable String str, int i10, int i11, int i12, int i13, int i14) {
        if (!A0H(i10, false) || (i10 & i11) == 0) {
            return false;
        }
        if (str != null && !C0671Hs.A0g(format.A0O, str)) {
            return false;
        }
        if (format.A0F != -1 && format.A0F > i12) {
            return false;
        }
        int i15 = format.A08;
        String[] strArr = A03;
        if (strArr[2].length() == strArr[5].length()) {
            throw new RuntimeException();
        }
        A03[4] = "SWfcLm8XXzRqeXuobK6MjvAJ3gvDaDv7";
        if (i15 == -1 || format.A08 <= i13) {
            return format.A04 == -1 || format.A04 <= i14;
        }
        return false;
    }

    public static boolean A0M(int[][] iArr, TrackGroupArray trackGroupArray, GJ gj) {
        if (gj == null) {
            return false;
        }
        int iA00 = trackGroupArray.A00(gj.A7s());
        for (int i10 = 0; i10 < gj.length(); i10++) {
            int trackGroupIndex = iArr[iA00][gj.A6u(i10)] & 32;
            if (trackGroupIndex != 32) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0052  */
    public static int[] A0N(TrackGroup trackGroup, int[] iArr, boolean z10) {
        int index;
        int configurationCount = 0;
        G9 g10 = null;
        HashSet hashSet = new HashSet();
        int i10 = 0;
        while (true) {
            int i11 = trackGroup.A01;
            if (A03[4].charAt(23) == 'I') {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[2] = "meGLfV23Rzl9igGpAxJQFKheW1LS";
            strArr[5] = "FiWVyQMXAFPncybwnc3GZ7";
            if (i10 < i11) {
                Format formatA01 = trackGroup.A01(i10);
                G9 g11 = new G9(formatA01.A05, formatA01.A0C, z10 ? null : formatA01.A0O);
                if (hashSet.add(g11)) {
                    int i12 = A04(trackGroup, iArr, g11);
                    if (A03[1].charAt(28) != 'F') {
                        if (i12 > configurationCount) {
                            g10 = g11;
                            configurationCount = i12;
                        }
                    } else {
                        A03[1] = "qbEeyg8BdzMApnixm7aM3K2w4BJzFZ2Y";
                        if (i12 > configurationCount) {
                            g10 = g11;
                            configurationCount = i12;
                        }
                    }
                }
                i10++;
            } else {
                if (configurationCount > 1) {
                    int[] iArr2 = new int[configurationCount];
                    int i13 = 0;
                    if (A03[4].charAt(23) != 'I') {
                        String[] strArr2 = A03;
                        strArr2[2] = "4LRww03tsnXN2lDzEbKe5Z8dH5qv";
                        strArr2[5] = "mlJWR4ilrpKl1KfE3NcYmb";
                        index = 0;
                    } else {
                        index = 0;
                    }
                    while (index < selectedConfigurationTrackCount) {
                        Format formatA02 = trackGroup.A01(index);
                        int configurationCount2 = iArr[index];
                        Object objA01 = HD.A01(g10);
                        if (A03[1].charAt(28) != 'F') {
                            throw new RuntimeException();
                        }
                        A03[4] = "nSxM8ZPkvfs0IWAG7eseSPBOLfK4wpcw";
                        if (A0J(formatA02, configurationCount2, (G9) objA01)) {
                            int selectedConfigurationTrackCount = i13 + 1;
                            iArr2[i13] = index;
                            i13 = selectedConfigurationTrackCount;
                        }
                        index++;
                    }
                    return iArr2;
                }
                return A04;
            }
        }
    }

    public static int[] A0O(TrackGroup trackGroup, int[] iArr, boolean z10, int trackIndex, int i10, int selectedMimeTypeTrackCount, int trackIndex2, int i11, int i12, boolean z11) {
        int countForMimeType;
        if (trackGroup.A01 >= 2) {
            List<Integer> listA0D = A0D(trackGroup, i11, i12, z11);
            if (listA0D.size() < 2) {
                return A04;
            }
            String str = null;
            if (!z10) {
                HashSet hashSet = new HashSet();
                int selectedMimeTypeTrackCount2 = 0;
                for (int selectedMimeTypeTrackCount3 = 0; selectedMimeTypeTrackCount3 < listA0D.size(); selectedMimeTypeTrackCount3++) {
                    String str2 = trackGroup.A01(listA0D.get(selectedMimeTypeTrackCount3).intValue()).A0O;
                    if (hashSet.add(str2) && (countForMimeType = A03(trackGroup, iArr, trackIndex, str2, i10, selectedMimeTypeTrackCount, trackIndex2, listA0D)) > selectedMimeTypeTrackCount2) {
                        str = str2;
                        selectedMimeTypeTrackCount2 = countForMimeType;
                    }
                }
            }
            A0F(trackGroup, iArr, trackIndex, str, i10, selectedMimeTypeTrackCount, trackIndex2, listA0D);
            return listA0D.size() < 2 ? A04 : C0671Hs.A0j(listA0D);
        }
        return A04;
    }

    private final GJ[] A0P(GH gh2, int[][][] iArr, int[] iArr2, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters) throws C9F {
        boolean z10;
        int iA00 = gh2.A00();
        GJ[] gjArr = new GJ[iA00];
        boolean seenVideoRendererWithMappedTracks = false;
        boolean z11 = false;
        for (int i10 = 0; i10 < iA00; i10++) {
            if (2 == gh2.A01(i10)) {
                if (!z11) {
                    z10 = true;
                    gjArr[i10] = A09(gh2.A02(i10), iArr[i10], iArr2[i10], defaultTrackSelector$Parameters, this.A00);
                    z11 = gjArr[i10] != null;
                } else {
                    z10 = true;
                }
                if (gh2.A02(i10).A01 <= 0) {
                    z10 = false;
                }
                seenVideoRendererWithMappedTracks |= z10;
            }
        }
        boolean selectedVideoTracks = false;
        int i11 = 0;
        for (int i12 = 0; i12 < iA00; i12++) {
            int iA01 = gh2.A01(i12);
            if (iA01 != 1) {
                if (iA01 == 2) {
                    continue;
                } else if (iA01 != 3) {
                    gjArr[i12] = A06(iA01, gh2.A02(i12), iArr[i12], defaultTrackSelector$Parameters);
                } else if (i11 == 0) {
                    TrackGroupArray trackGroupArrayA02 = gh2.A02(i12);
                    int rendererCount = A03[1].charAt(28);
                    if (rendererCount != 70) {
                        throw new RuntimeException();
                    }
                    String[] strArr = A03;
                    strArr[2] = "QJl7DztNVPNycYqDWlGKy9194VAG";
                    strArr[5] = "9kW2zRUIc2UhcVCPTVcu4Y";
                    gjArr[i12] = A0B(trackGroupArrayA02, iArr[i12], defaultTrackSelector$Parameters);
                    i11 = gjArr[i12] != null ? 1 : 0;
                } else {
                    continue;
                }
            } else if (!selectedVideoTracks) {
                gjArr[i12] = A08(gh2.A02(i12), iArr[i12], iArr2[i12], defaultTrackSelector$Parameters, seenVideoRendererWithMappedTracks ? null : this.A00);
                selectedVideoTracks = gjArr[i12] != null;
            }
        }
        return gjArr;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0083  */
    @Override // com.facebook.ads.redexgen.X.AbstractC0999Ur
    public final Pair<C04819o[], GJ[]> A0V(GH gh2, int[][][] iArr, int[] iArr2) throws C9F {
        boolean z10;
        DefaultTrackSelector$Parameters defaultTrackSelector$Parameters = this.A01.get();
        int iA00 = gh2.A00();
        GJ[] gjArrA0P = A0P(gh2, iArr, iArr2, defaultTrackSelector$Parameters);
        for (int i10 = 0; i10 < iA00; i10++) {
            if (defaultTrackSelector$Parameters.A06(i10)) {
                gjArrA0P[i10] = null;
            } else {
                TrackGroupArray trackGroupArrayA02 = gh2.A02(i10);
                if (defaultTrackSelector$Parameters.A07(i10, trackGroupArrayA02)) {
                    DefaultTrackSelector$SelectionOverride defaultTrackSelector$SelectionOverrideA05 = defaultTrackSelector$Parameters.A05(i10, trackGroupArrayA02);
                    if (defaultTrackSelector$SelectionOverrideA05 == null) {
                        gjArrA0P[i10] = null;
                    } else if (defaultTrackSelector$SelectionOverrideA05.A01 == 1) {
                        TrackGroup trackGroupA01 = trackGroupArrayA02.A01(defaultTrackSelector$SelectionOverrideA05.A00);
                        int rendererCount = defaultTrackSelector$SelectionOverrideA05.A02[0];
                        gjArrA0P[i10] = new C0511At(trackGroupA01, rendererCount);
                    } else {
                        gjArrA0P[i10] = ((GI) HD.A01(this.A00)).A4X(trackGroupArrayA02.A01(defaultTrackSelector$SelectionOverrideA05.A00), defaultTrackSelector$SelectionOverrideA05.A02);
                    }
                }
            }
        }
        C04819o[] rendererConfigurations = new C04819o[iA00];
        for (int i11 = 0; i11 < iA00; i11++) {
            if (!defaultTrackSelector$Parameters.A06(i11)) {
                int rendererCount2 = gh2.A01(i11);
                if (rendererCount2 == 5 || gjArrA0P[i11] != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            rendererConfigurations[i11] = z10 ? C04819o.A01 : null;
        }
        A0G(gh2, iArr, rendererConfigurations, gjArrA0P, defaultTrackSelector$Parameters.A04);
        return Pair.create(rendererConfigurations, gjArrA0P);
    }
}
