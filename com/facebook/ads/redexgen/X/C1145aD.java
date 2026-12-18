package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1145aD implements OB {
    public final /* synthetic */ C1142aA A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.OB
    public final void A8x() {
        String strA00 = this.A00.A02.A0k().A00();
        if (TextUtils.isEmpty(strA00)) {
            return;
        }
        KS.A0E(new KS(), this.A00.A03, KT.A00(strA00), this.A00.A6B());
    }

    public C1145aD(C1142aA c1142aA) {
        this.A00 = c1142aA;
    }

    @Override // com.facebook.ads.redexgen.X.OB
    public final void AAs(C04628v c04628v) {
        new Handler(Looper.getMainLooper()).postDelayed(new C1146aE(this, c04628v), 1L);
    }

    @Override // com.facebook.ads.redexgen.X.OB
    public final void AB6() {
    }

    @Override // com.facebook.ads.redexgen.X.OB
    public final void ACm(View view, MotionEvent motionEvent) {
    }
}
