package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.At, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0511At extends AbstractC1000Us {
    public final int A00;

    @Nullable
    public final Object A01;

    public C0511At(TrackGroup trackGroup, int i10) {
        this(trackGroup, i10, 0, null);
    }

    public C0511At(TrackGroup trackGroup, int i10, int i11, @Nullable Object obj) {
        super(trackGroup, i10);
        this.A00 = i11;
        this.A01 = obj;
    }

    @Override // com.facebook.ads.redexgen.X.GJ
    public final int A7c() {
        return 0;
    }
}
