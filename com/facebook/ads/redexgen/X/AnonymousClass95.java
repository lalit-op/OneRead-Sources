package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.95, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class AnonymousClass95 extends AbstractC0836Oj {
    public final /* synthetic */ C0805Nd A00;

    public AnonymousClass95(C0805Nd c0805Nd) {
        this.A00 = c0805Nd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C8V
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(P8 p10) {
        new Handler(Looper.getMainLooper()).post(new RunnableC0804Nc(this));
    }
}
