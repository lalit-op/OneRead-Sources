package com.facebook.ads.redexgen.X;

import com.facebook.ads.VideoStartReason;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class LH {
    public static PK A00(VideoStartReason videoStartReason) {
        int i10 = LG.A00[videoStartReason.ordinal()];
        if (i10 == 1) {
            return PK.A02;
        }
        if (i10 == 2) {
            return PK.A03;
        }
        if (i10 != 3) {
            return PK.A03;
        }
        return PK.A04;
    }
}
