package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1007Uz implements FR {
    public final long[] A00;
    public final FQ[] A01;

    public C1007Uz(FQ[] fqArr, long[] jArr) {
        this.A01 = fqArr;
        this.A00 = jArr;
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final List<FQ> A6H(long j10) {
        int iA0B = C0671Hs.A0B(this.A00, j10, true, false);
        if (iA0B != -1) {
            FQ[] fqArr = this.A01;
            if (fqArr[iA0B] != null) {
                return Collections.singletonList(fqArr[iA0B]);
            }
        }
        return Collections.emptyList();
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final long A6i(int i10) {
        boolean z10 = true;
        HD.A03(i10 >= 0);
        if (i10 >= this.A00.length) {
            z10 = false;
        }
        HD.A03(z10);
        return this.A00[i10];
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final int A6j() {
        return this.A00.length;
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final int A7A(long j10) {
        int iA0A = C0671Hs.A0A(this.A00, j10, false, false);
        int index = this.A00.length;
        if (iA0A < index) {
            return iA0A;
        }
        return -1;
    }
}
