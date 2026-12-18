package com.facebook.ads.redexgen.X;

import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ua, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0982Ua implements InterfaceC0643Gq {
    public HandlerC0637Gk<? extends InterfaceC0638Gl> A00;
    public IOException A01;
    public final ExecutorService A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final <T extends InterfaceC0638Gl> long A04(T t, InterfaceC0636Gj<T> interfaceC0636Gj, int i10) {
        Looper looperMyLooper = Looper.myLooper();
        HD.A04(looperMyLooper != null);
        this.A01 = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new HandlerC0637Gk(this, looperMyLooper, t, interfaceC0636Gj, i10, jElapsedRealtime).A06(0L);
        return jElapsedRealtime;
    }

    public C0982Ua(String str) {
        this.A02 = C0671Hs.A0T(str);
    }

    public final void A05() {
        this.A00.A07(false);
    }

    public final void A06(int i10) throws IOException {
        IOException iOException = this.A01;
        if (iOException == null) {
            HandlerC0637Gk<? extends InterfaceC0638Gl> handlerC0637Gk = this.A00;
            if (handlerC0637Gk != null) {
                if (i10 == Integer.MIN_VALUE) {
                    i10 = handlerC0637Gk.A03;
                }
                handlerC0637Gk.A05(i10);
                return;
            }
            return;
        }
        throw iOException;
    }

    public final void A07(@Nullable InterfaceC0639Gm interfaceC0639Gm) {
        HandlerC0637Gk<? extends InterfaceC0638Gl> handlerC0637Gk = this.A00;
        if (handlerC0637Gk != null) {
            handlerC0637Gk.A07(true);
        }
        if (interfaceC0639Gm != null) {
            this.A02.execute(new RunnableC0640Gn(interfaceC0639Gm));
        }
        this.A02.shutdown();
    }

    public final boolean A08() {
        return this.A00 != null;
    }
}
