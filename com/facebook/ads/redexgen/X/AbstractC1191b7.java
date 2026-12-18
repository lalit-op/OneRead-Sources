package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public abstract class AbstractC1191b7 {

    @Nullable
    public InterfaceC1192b8 A00;

    public final void A00() {
        InterfaceC1192b8 interfaceC1192b8 = this.A00;
        if (interfaceC1192b8 != null) {
            interfaceC1192b8.onStart();
        }
    }

    public final void A01() {
        InterfaceC1192b8 interfaceC1192b8 = this.A00;
        if (interfaceC1192b8 != null) {
            interfaceC1192b8.onStop();
        }
    }

    public final void A02(InterfaceC1192b8 interfaceC1192b8) {
        this.A00 = interfaceC1192b8;
    }
}
