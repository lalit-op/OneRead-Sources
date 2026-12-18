package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ar, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public final class C1175ar {
    public final C1186b2 A00;
    public final C1184b0 A01;

    public C1175ar(AbstractC1191b7 abstractC1191b7, C1184b0 c1184b0, C1186b2 c1186b2) {
        this.A00 = c1186b2;
        this.A01 = c1184b0;
        abstractC1191b7.A02(new C0620Fr(c1184b0));
    }

    public static C1175ar A00(AbstractC1191b7 abstractC1191b7, InterfaceC1195bB interfaceC1195bB, InterfaceC0621Fs interfaceC0621Fs) {
        C1186b2 c1186b2 = new C1186b2();
        C1184b0 viewpointScanner = new C1184b0(interfaceC1195bB, new C0627Fy(), interfaceC0621Fs, c1186b2, new Handler(Looper.getMainLooper()));
        return new C1175ar(abstractC1191b7, viewpointScanner, c1186b2);
    }

    public final void A01(View view) {
        this.A00.A01(view);
    }

    public final void A02(View view, C1193b9 c1193b9) {
        this.A00.A02(view, c1193b9);
    }

    public final void A03(@Nullable InterfaceC1190b6 interfaceC1190b6) {
        this.A01.A09(interfaceC1190b6);
    }

    public final void A04(@Nullable InterfaceC1188b4 interfaceC1188b4) {
        this.A01.A0A(interfaceC1188b4);
    }
}
