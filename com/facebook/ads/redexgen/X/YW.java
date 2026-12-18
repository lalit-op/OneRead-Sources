package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class YW implements InterfaceC03684u {
    public final /* synthetic */ C4Z A00;

    public YW(C4Z c4z) {
        this.A00 = c4z;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03684u
    public final View A65(int i10) {
        return this.A00.A0t(i10);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03684u
    public final int A67(View view) {
        return this.A00.A0n(view) + ((C03494a) view.getLayoutParams()).rightMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03684u
    public final int A68(View view) {
        return this.A00.A0k(view) - ((C03494a) view.getLayoutParams()).leftMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03684u
    public final int A7H() {
        return this.A00.A0h() - this.A00.A0f();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03684u
    public final int A7I() {
        return this.A00.A0e();
    }
}
