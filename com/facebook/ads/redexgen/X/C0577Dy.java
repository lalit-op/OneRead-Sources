package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0577Dy {
    public final GU A00;
    public final GW A01;
    public final GW A02;
    public final InterfaceC0650Gx A03;
    public final C0659Hg A04;

    public C0577Dy(InterfaceC0650Gx interfaceC0650Gx, GW gw) {
        this(interfaceC0650Gx, gw, null, null, null);
    }

    public C0577Dy(InterfaceC0650Gx interfaceC0650Gx, GW gw, @Nullable GW gw2, @Nullable GU gu, @Nullable C0659Hg c0659Hg) {
        HD.A01(gw);
        this.A03 = interfaceC0650Gx;
        this.A02 = gw;
        this.A01 = gw2;
        this.A00 = gu;
        this.A04 = c0659Hg;
    }

    public final InterfaceC0650Gx A00() {
        return this.A03;
    }

    public final UU A01(boolean z10) {
        GX c0989Uh;
        GV uv;
        GW gw = this.A01;
        if (gw != null) {
            c0989Uh = gw.A4H();
        } else {
            c0989Uh = new C0989Uh();
        }
        if (z10) {
            return new UU(this.A03, C0990Ui.A02, c0989Uh, null, 1, null);
        }
        GU gu = this.A00;
        if (gu != null) {
            uv = gu.createDataSink();
        } else {
            uv = new UV(this.A03, 2097152L);
        }
        GX gxA4H = this.A02.A4H();
        C0659Hg c0659Hg = this.A04;
        if (c0659Hg != null) {
            gxA4H = new UZ(gxA4H, c0659Hg, -1000);
        }
        GX upstream = c0989Uh;
        return new UU(this.A03, gxA4H, upstream, uv, 1, null);
    }

    public final C0659Hg A02() {
        C0659Hg c0659Hg = this.A04;
        return c0659Hg != null ? c0659Hg : new C0659Hg();
    }
}
