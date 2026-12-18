package com.facebook.ads.redexgen.X;

import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ai, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0500Ai implements US, Comparator<H1> {
    public long A00;
    public final long A01;
    public final TreeSet<H1> A02 = new TreeSet<>(this);

    public C0500Ai(long j10) {
        this.A01 = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compare(H1 h10, H1 h11) {
        if (h10.A00 - h11.A00 == 0) {
            return h10.compareTo(h11);
        }
        return h10.A00 < h11.A00 ? -1 : 1;
    }

    private void A01(InterfaceC0650Gx interfaceC0650Gx, long j10) {
        while (this.A00 + j10 > this.A01 && !this.A02.isEmpty()) {
            try {
                interfaceC0650Gx.AEF(this.A02.first());
            } catch (C0648Gv unused) {
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0649Gw
    public final void ACc(InterfaceC0650Gx interfaceC0650Gx, H1 h10) {
        this.A02.add(h10);
        this.A00 += h10.A01;
        A01(interfaceC0650Gx, 0L);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0649Gw
    public final void ACd(InterfaceC0650Gx interfaceC0650Gx, H1 h10) {
        this.A02.remove(h10);
        this.A00 -= h10.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0649Gw
    public final void ACe(InterfaceC0650Gx interfaceC0650Gx, H1 h10, H1 h11) {
        ACd(interfaceC0650Gx, h10);
        ACc(interfaceC0650Gx, h11);
    }

    @Override // com.facebook.ads.redexgen.X.US
    public final void ACf(InterfaceC0650Gx interfaceC0650Gx, String str, long j10, long j11) {
        A01(interfaceC0650Gx, j11);
    }
}
