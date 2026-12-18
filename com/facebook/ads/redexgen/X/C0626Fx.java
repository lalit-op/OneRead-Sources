package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0626Fx implements InterfaceC1197bD {
    public final List<InterfaceC1198bE> A00 = new ArrayList();

    @Override // com.facebook.ads.redexgen.X.InterfaceC1197bD
    public final InterfaceC1198bE A5a(int i10) {
        return this.A00.get(i10);
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC1198bE> iterator() {
        return this.A00.iterator();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1197bD
    public final int size() {
        return this.A00.size();
    }
}
