package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0755Lf implements View.OnClickListener {
    public final /* synthetic */ C1V A00;
    public final /* synthetic */ C0685Ii A01;
    public final /* synthetic */ C0756Lg A02;
    public final /* synthetic */ InterfaceC0759Lj A03;
    public final /* synthetic */ String A04;

    public ViewOnClickListenerC0755Lf(C0756Lg c0756Lg, C0685Ii c0685Ii, InterfaceC0759Lj interfaceC0759Lj, String str, C1V c1v) {
        this.A02 = c0756Lg;
        this.A01 = c0685Ii;
        this.A03 = interfaceC0759Lj;
        this.A04 = str;
        this.A00 = c1v;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A01.A04(EnumC0684Ih.A0A, null);
            if (this.A02.A02.A0O(this.A02.A03.A01(), true)) {
                this.A03.A8y(this.A04, this.A00);
            } else if (!TextUtils.isEmpty(this.A00.A00())) {
                KS.A0E(new KS(), this.A02.A03, KT.A00(this.A00.A00()), this.A04);
            }
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
