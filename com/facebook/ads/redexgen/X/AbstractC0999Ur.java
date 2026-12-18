package com.facebook.ads.redexgen.X;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ur, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC0999Ur extends GM {
    public static String[] A01 = {"JXADnguvwbjBsYgslHoSHgr2xxMnawNn", "", "jNEAQ3UZ70aM1hHDYV2CS20ieNSkmYbb", "bnkACY5tQbsoiCdyBJgaOjSRI0w0kmrQ", "gVGuKveDeddXJzh5PaouiQlIwgfOoZnh", "qzMEUGGJ0FpDLYRljtzJ24rj8XT6rBKz", "LijUR", "ZVB7ZDT4TSe2rtQPBLBW6RwhtV59NTLq"};

    @Nullable
    public GH A00;

    public abstract Pair<C04819o[], GJ[]> A0V(GH gh2, int[][][] iArr, int[] iArr2) throws C9F;

    public static int A0Q(InterfaceC04809n[] interfaceC04809nArr, TrackGroup trackGroup) throws C9F {
        int formatSupportLevel = interfaceC04809nArr.length;
        int trackIndex = 0;
        for (int i10 = 0; i10 < bestRendererIndex; i10++) {
            InterfaceC04809n interfaceC04809n = interfaceC04809nArr[i10];
            for (int bestFormatSupportLevel = 0; bestFormatSupportLevel < bestRendererIndex; bestFormatSupportLevel++) {
                int bestRendererIndex = interfaceC04809n.AFY(trackGroup.A01(bestFormatSupportLevel));
                int bestRendererIndex2 = bestRendererIndex & 7;
                if (bestRendererIndex2 > trackIndex) {
                    formatSupportLevel = i10;
                    trackIndex = bestRendererIndex2;
                    if (trackIndex == 4) {
                        return formatSupportLevel;
                    }
                }
            }
        }
        return formatSupportLevel;
    }

    public static int[] A0R(InterfaceC04809n interfaceC04809n, TrackGroup trackGroup) throws C9F {
        int[] iArr = new int[trackGroup.A01];
        for (int i10 = 0; i10 < trackGroup.A01; i10++) {
            iArr[i10] = interfaceC04809n.AFY(trackGroup.A01(i10));
        }
        return iArr;
    }

    public static int[] A0S(InterfaceC04809n[] interfaceC04809nArr) throws C9F {
        int[] iArr = new int[interfaceC04809nArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr[i10] = interfaceC04809nArr[i10].AFa();
        }
        return iArr;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0067  */
    /* JADX WARN: Code duplicated, block: B:22:0x008d  */
    /* JADX WARN: Code duplicated, block: B:24:0x009d  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a2  */
    @Override // com.facebook.ads.redexgen.X.GM
    public final GN A0T(InterfaceC04809n[] interfaceC04809nArr, TrackGroupArray trackGroupArray) throws C9F {
        InterfaceC04809n interfaceC04809n;
        int[] iArrA0R;
        int[] iArr = new int[interfaceC04809nArr.length + 1];
        TrackGroup[][] trackGroupArr = new TrackGroup[interfaceC04809nArr.length + 1][];
        int[][][] iArr2 = new int[interfaceC04809nArr.length + 1][][];
        for (int i10 = 0; i10 < trackGroupArr.length; i10++) {
            trackGroupArr[i10] = new TrackGroup[trackGroupArray.A01];
            iArr2[i10] = new int[trackGroupArray.A01][];
            if (A01[2].charAt(17) != 'V') {
                throw new RuntimeException();
            }
            A01[1] = "";
        }
        int[] iArrA0S = A0S(interfaceC04809nArr);
        for (int i11 = 0; i11 < trackGroupArray.A01; i11++) {
            TrackGroup trackGroupA01 = trackGroupArray.A01(i11);
            int iA0Q = A0Q(interfaceC04809nArr, trackGroupA01);
            int groupIndex = interfaceC04809nArr.length;
            if (A01[4].charAt(3) != 'u') {
                A01[6] = "flHuZy9qfiSfYNp536tqdaojA4";
                if (iA0Q == groupIndex) {
                    iArrA0R = new int[trackGroupA01.A01];
                } else {
                    interfaceC04809n = interfaceC04809nArr[iA0Q];
                    if (A01[4].charAt(3) != 'u') {
                        iArrA0R = A0R(interfaceC04809n, trackGroupA01);
                    } else {
                        A01[1] = "";
                        iArrA0R = A0R(interfaceC04809n, trackGroupA01);
                    }
                }
            } else {
                String[] strArr = A01;
                strArr[7] = "D4rc1OneeydPNAn3BWDV4yQ6n9XdhHzA";
                strArr[3] = "1lNTPVAxZlA71NpHB66K3LVNnVnwQcNq";
                if (iA0Q == groupIndex) {
                    iArrA0R = new int[trackGroupA01.A01];
                } else {
                    interfaceC04809n = interfaceC04809nArr[iA0Q];
                    if (A01[4].charAt(3) != 'u') {
                        iArrA0R = A0R(interfaceC04809n, trackGroupA01);
                    } else {
                        A01[1] = "";
                        iArrA0R = A0R(interfaceC04809n, trackGroupA01);
                    }
                }
            }
            int i12 = iArr[iA0Q];
            trackGroupArr[iA0Q][i12] = trackGroupA01;
            iArr2[iA0Q][i12] = iArrA0R;
            iArr[iA0Q] = iArr[iA0Q] + 1;
        }
        TrackGroupArray[] trackGroupArrayArr = new TrackGroupArray[interfaceC04809nArr.length];
        int[] iArr3 = new int[interfaceC04809nArr.length];
        for (int i13 = 0; i13 < interfaceC04809nArr.length; i13++) {
            int i14 = iArr[i13];
            trackGroupArrayArr[i13] = new TrackGroupArray((TrackGroup[]) C0671Hs.A0k(trackGroupArr[i13], i14));
            iArr2[i13] = (int[][]) C0671Hs.A0k(iArr2[i13], i14);
            iArr3[i13] = interfaceC04809nArr[i13].A7u();
        }
        GH gh2 = new GH(iArr3, trackGroupArrayArr, iArrA0S, iArr2, new TrackGroupArray((TrackGroup[]) C0671Hs.A0k(trackGroupArr[interfaceC04809nArr.length], iArr[interfaceC04809nArr.length])));
        Pair<C04819o[], GJ[]> pairA0V = A0V(gh2, iArr2, iArrA0S);
        return new GN((C04819o[]) pairA0V.first, (GJ[]) pairA0V.second, gh2);
    }

    @Override // com.facebook.ads.redexgen.X.GM
    public final void A0U(Object obj) {
        this.A00 = (GH) obj;
    }
}
