package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ut, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1001Ut implements GI {
    public final float A00;
    public final float A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final long A05;
    public final GS A06;
    public final HG A07;

    public C1001Ut(GS gs) {
        this(gs, Constants.CP_MAC_ROMAN, 25000, 25000, 0.75f, 0.75f, 2000L, HG.A00);
    }

    public C1001Ut(GS gs, int i10, int i11, int i12, float f10, float f11, long j10, HG hg2) {
        this.A06 = gs;
        this.A03 = i10;
        this.A02 = i11;
        this.A04 = i12;
        this.A00 = f10;
        this.A01 = f11;
        this.A05 = j10;
        this.A07 = hg2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.GI
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final BD A4X(TrackGroup trackGroup, int... iArr) {
        return new BD(trackGroup, iArr, this.A06, this.A03, this.A02, this.A04, this.A00, this.A01, this.A05, this.A07);
    }
}
