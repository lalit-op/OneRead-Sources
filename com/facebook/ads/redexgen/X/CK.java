package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CK {
    public final int A00;
    public final int A01;
    public final long A02;
    public final CH A03;
    public final int[] A04;
    public final int[] A05;
    public final long[] A06;
    public final long[] A07;

    public CK(CH ch2, long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
        HD.A03(iArr.length == jArr2.length);
        HD.A03(jArr.length == jArr2.length);
        HD.A03(iArr2.length == jArr2.length);
        this.A03 = ch2;
        this.A06 = jArr;
        this.A05 = iArr;
        this.A00 = i10;
        this.A07 = jArr2;
        this.A04 = iArr2;
        this.A02 = j10;
        this.A01 = jArr.length;
    }

    public final int A00(long j10) {
        for (int iA0B = C0671Hs.A0B(this.A07, j10, true, false); iA0B >= 0; iA0B--) {
            int startIndex = this.A04[iA0B];
            if ((startIndex & 1) != 0) {
                return iA0B;
            }
        }
        return -1;
    }

    public final int A01(long j10) {
        for (int iA0A = C0671Hs.A0A(this.A07, j10, true, false); iA0A < startIndex; iA0A++) {
            int startIndex = this.A04[iA0A];
            if ((startIndex & 1) != 0) {
                return iA0A;
            }
        }
        return -1;
    }
}
