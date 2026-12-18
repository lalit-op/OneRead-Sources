package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1006Uy implements FR {
    public final C0617Fo A00;
    public final Map<String, C0623Fu> A01;
    public final Map<String, C0618Fp> A02;
    public final long[] A03;

    public C1006Uy(C0617Fo c0617Fo, Map<String, C0623Fu> map, Map<String, C0618Fp> map2) {
        Map<String, C0623Fu> mapEmptyMap;
        this.A00 = c0617Fo;
        this.A02 = map2;
        if (map != null) {
            mapEmptyMap = Collections.unmodifiableMap(map);
        } else {
            mapEmptyMap = Collections.emptyMap();
        }
        this.A01 = mapEmptyMap;
        this.A03 = c0617Fo.A0F();
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final List<FQ> A6H(long j10) {
        return this.A00.A0D(j10, this.A01, this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final long A6i(int i10) {
        return this.A03[i10];
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final int A6j() {
        return this.A03.length;
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final int A7A(long j10) {
        int iA0A = C0671Hs.A0A(this.A03, j10, false, false);
        int index = this.A03.length;
        if (iA0A < index) {
            return iA0A;
        }
        return -1;
    }
}
