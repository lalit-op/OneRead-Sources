package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ij, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnAttachStateChangeListenerC0686Ij implements View.OnAttachStateChangeListener {
    public final /* synthetic */ EnumC0684Ih A00;
    public final /* synthetic */ C0685Ii A01;

    public ViewOnAttachStateChangeListenerC0686Ij(C0685Ii c0685Ii, EnumC0684Ih enumC0684Ih) {
        this.A01 = c0685Ii;
        this.A00 = enumC0684Ih;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.A01.A04(this.A00, null);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
