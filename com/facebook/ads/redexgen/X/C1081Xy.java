package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1081Xy implements C5Y {
    public final /* synthetic */ ImageView A00;
    public final /* synthetic */ C03745a A01;
    public final /* synthetic */ C0971Tp A02;

    public C1081Xy(C03745a c03745a, ImageView imageView, C0971Tp c0971Tp) {
        this.A01 = c03745a;
        this.A00 = imageView;
        this.A02 = c0971Tp;
    }

    @Override // com.facebook.ads.redexgen.X.C5Y
    public final void ABB(@Nullable Drawable drawable) {
        C0971Tp.A0e(drawable, this.A00);
        this.A02.A1J(drawable);
    }
}
