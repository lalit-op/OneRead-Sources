package com.facebook.ads.redexgen.X;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ya, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1083Ya implements InterfaceC03724y {
    public final /* synthetic */ E9 A00;

    public C1083Ya(E9 e10) {
        this.A00 = e10;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03724y
    public final void ADd(AbstractC03654r abstractC03654r, C4U c4u, C4U c4u2) {
        this.A00.A1o(abstractC03654r, c4u, c4u2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03724y
    public final void ADf(AbstractC03654r abstractC03654r, @NonNull C4U c4u, @Nullable C4U c4u2) {
        this.A00.A0r.A0c(abstractC03654r);
        this.A00.A1p(abstractC03654r, c4u, c4u2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03724y
    public final void ADh(AbstractC03654r abstractC03654r, @NonNull C4U c4u, @NonNull C4U c4u2) {
        abstractC03654r.A0Z(false);
        if (this.A00.A0C) {
            if (this.A00.A05.A0H(abstractC03654r, abstractC03654r, c4u, c4u2)) {
                this.A00.A1N();
            }
        } else {
            if (!this.A00.A05.A0G(abstractC03654r, c4u, c4u2)) {
                return;
            }
            this.A00.A1N();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03724y
    public final void AFi(AbstractC03654r abstractC03654r) {
        this.A00.A06.A1D(abstractC03654r.A0H, this.A00.A0r);
    }
}
