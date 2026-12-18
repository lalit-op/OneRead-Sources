package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class BD extends AbstractC1000Us {
    public float A00;
    public int A01;
    public int A02;
    public long A03;
    public final float A04;
    public final float A05;
    public final long A06;
    public final long A07;
    public final long A08;
    public final long A09;
    public final GS A0A;
    public final HG A0B;

    public BD(TrackGroup trackGroup, int[] iArr, GS gs, long j10, long j11, long j12, float f10, float f11, long j13, HG hg2) {
        super(trackGroup, iArr);
        this.A0A = gs;
        this.A07 = j10 * 1000;
        this.A06 = j11 * 1000;
        this.A08 = 1000 * j12;
        this.A04 = f10;
        this.A05 = f11;
        this.A09 = j13;
        this.A0B = hg2;
        this.A00 = 1.0f;
        this.A01 = 1;
        this.A03 = -9223372036854775807L;
        this.A02 = A00(Long.MIN_VALUE);
    }

    private int A00(long j10) {
        long jA5q = (long) (this.A0A.A5q() * this.A04);
        int i10 = 0;
        for (int i11 = 0; i11 < super.A03; i11++) {
            if (j10 == Long.MIN_VALUE || !A00(i11, j10)) {
                if (Math.round(A6o(i11).A04 * this.A00) <= jA5q) {
                    return i11;
                }
                i10 = i11;
            }
        }
        return i10;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1000Us, com.facebook.ads.redexgen.X.GJ
    public final void A5C() {
        this.A03 = -9223372036854775807L;
    }

    @Override // com.facebook.ads.redexgen.X.GJ
    public final int A7c() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1000Us, com.facebook.ads.redexgen.X.GJ
    public final void AC2(float f10) {
        this.A00 = f10;
    }
}
