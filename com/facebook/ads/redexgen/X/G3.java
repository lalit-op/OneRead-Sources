package com.facebook.ads.redexgen.X;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class G3 implements Comparable<G3> {
    public final int A00;
    public final C0628Fz A01;

    public G3(int i10, C0628Fz c0628Fz) {
        this.A00 = i10;
        this.A01 = c0628Fz;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(@NonNull G3 g5) {
        return this.A00 - g5.A00;
    }
}
