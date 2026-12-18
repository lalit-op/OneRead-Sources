package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.NativeAd;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class YB implements OB {
    public final /* synthetic */ NativeAd A00;
    public final /* synthetic */ Y6 A01;
    public final /* synthetic */ C0971Tp A02;

    public YB(Y6 y7, C0971Tp c0971Tp, NativeAd nativeAd) {
        this.A01 = y7;
        this.A02 = c0971Tp;
        this.A00 = nativeAd;
    }

    @Override // com.facebook.ads.redexgen.X.OB
    public final void A8x() {
    }

    @Override // com.facebook.ads.redexgen.X.OB
    public final void AAs(C04628v c04628v) {
        new Handler(Looper.getMainLooper()).postDelayed(new YC(this, c04628v), 1L);
    }

    @Override // com.facebook.ads.redexgen.X.OB
    public final void AB6() {
        if (this.A01.A0A != null) {
            this.A01.A0A.A08();
        }
    }

    @Override // com.facebook.ads.redexgen.X.OB
    public final void ACm(View view, MotionEvent motionEvent) throws Throwable {
        this.A02.A19().A06(this.A01.A07, motionEvent, view, view);
        if (motionEvent.getAction() == 1 && !this.A01.A0J(this.A00) && this.A02.A12() != null) {
            this.A02.A12().onClick(view);
        }
    }
}
