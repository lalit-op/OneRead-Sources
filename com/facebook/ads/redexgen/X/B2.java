package com.facebook.ads.redexgen.X;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class B2 {
    public final CopyOnWriteArrayList<B1> A00 = new CopyOnWriteArrayList<>();

    public final void A00() {
        for (B1 b10 : this.A00) {
            B3 listener = b10.A01;
            b10.A00.post(new RunnableC0515Ax(this, listener));
        }
    }

    public final void A01() {
        for (B1 b10 : this.A00) {
            B3 listener = b10.A01;
            b10.A00.post(new B0(this, listener));
        }
    }

    public final void A02() {
        for (B1 b10 : this.A00) {
            B3 listener = b10.A01;
            b10.A00.post(new RunnableC0517Az(this, listener));
        }
    }

    public final void A03(Handler handler, B3 b10) {
        HD.A03((handler == null || b10 == null) ? false : true);
        this.A00.add(new B1(handler, b10));
    }

    public final void A04(Exception exc) {
        for (B1 b10 : this.A00) {
            B3 listener = b10.A01;
            b10.A00.post(new RunnableC0516Ay(this, listener, exc));
        }
    }
}
