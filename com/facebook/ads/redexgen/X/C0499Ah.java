package com.facebook.ads.redexgen.X;

import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ah, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0499Ah implements InterfaceC0970To {
    public NativeAdBase A00;
    public NativeAdListener A01;

    public C0499Ah(NativeAdListener nativeAdListener, NativeAdBase nativeAdBase) {
        this.A01 = nativeAdListener;
        this.A00 = nativeAdBase;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0691Io
    public final void AA4() {
        C0719Js.A00(new C0966Tk(this));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0691Io
    public final void AA8() {
        C0719Js.A00(new C0967Tl(this));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0691Io
    public final void AAv(JA ja2) {
        C0719Js.A00(new C0969Tn(this, ja2));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0691Io
    public final void ABb() {
        C0719Js.A00(new C0965Tj(this));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0970To
    public final void ABg() {
        C0719Js.A00(new C0968Tm(this));
    }
}
