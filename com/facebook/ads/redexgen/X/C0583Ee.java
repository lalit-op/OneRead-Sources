package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ee, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0583Ee {
    public static String[] A04 = {"XHo", "ubtbrXFiKU0aMD9WZdFFXMvL5SNCKhBD", "k9cdhOGQS1oEdCdR21VeueSE4nGT", "BZNadIlHUT8LbNbZ8qdMYncW4fXCJJFh", "22DNreJXUwzG5I9t9ymbmjKefjfUTWMr", "OkM0GcBH5aVjMNZagw1JqhxPR8ijdnHI", "ik3Hzc9el9B7KCBCFVHKN4tCPL2D2JGF", "0FgMGgJ2UsG2ZcXwt2m5OtQLezKmVI44"};
    public final int A00;

    @Nullable
    public final ER A01;
    public final long A02;
    public final CopyOnWriteArrayList<C0582Ed> A03;

    public C0583Ee() {
        this(new CopyOnWriteArrayList(), 0, null, 0L);
    }

    public C0583Ee(CopyOnWriteArrayList<C0582Ed> copyOnWriteArrayList, int i10, @Nullable ER er, long j10) {
        this.A03 = copyOnWriteArrayList;
        this.A00 = i10;
        this.A01 = er;
        this.A02 = j10;
    }

    private long A00(long j10) {
        long jA01 = AnonymousClass99.A01(j10);
        if (jA01 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long mediaTimeMs = this.A02;
        return mediaTimeMs + jA01;
    }

    private void A01(Handler handler, Runnable runnable) {
        if (handler.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    @CheckResult
    public final C0583Ee A02(int i10, @Nullable ER er, long j10) {
        return new C0583Ee(this.A03, i10, er, j10);
    }

    public final void A03() {
        HD.A04(this.A01 != null);
        for (C0582Ed c0582Ed : this.A03) {
            InterfaceC0586Eh listener = c0582Ed.A01;
            A01(c0582Ed.A00, new EU(this, listener));
        }
    }

    public final void A04() {
        HD.A04(this.A01 != null);
        String[] strArr = A04;
        if (strArr[4].charAt(4) != strArr[1].charAt(4)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[4] = "rYA4ryMG3XFm73cnSWA4HWNW3HUxv7KC";
        strArr2[1] = "1YJ2rSWw51hvYcz1kikUBhJeKIWd76IZ";
        for (C0582Ed c0582Ed : this.A03) {
            InterfaceC0586Eh listener = c0582Ed.A01;
            A01(c0582Ed.A00, new EV(this, listener));
        }
    }

    public final void A05() {
        HD.A04(this.A01 != null);
        for (C0582Ed c0582Ed : this.A03) {
            InterfaceC0586Eh listener = c0582Ed.A01;
            A01(c0582Ed.A00, new RunnableC0579Ea(this, listener));
        }
    }

    public final void A06(int i10, @Nullable Format format, int i11, @Nullable Object obj, long j10) {
        A0C(new C0585Eg(1, i10, format, i11, obj, A00(j10), -9223372036854775807L));
    }

    public final void A07(Handler handler, InterfaceC0586Eh interfaceC0586Eh) {
        HD.A03((handler == null || interfaceC0586Eh == null) ? false : true);
        this.A03.add(new C0582Ed(handler, interfaceC0586Eh));
    }

    public final void A08(C0584Ef c0584Ef, C0585Eg c0585Eg) {
        for (C0582Ed c0582Ed : this.A03) {
            InterfaceC0586Eh listener = c0582Ed.A01;
            A01(c0582Ed.A00, new EY(this, listener, c0584Ef, c0585Eg));
        }
    }

    public final void A09(C0584Ef c0584Ef, C0585Eg c0585Eg) {
        for (C0582Ed c0582Ed : this.A03) {
            InterfaceC0586Eh listener = c0582Ed.A01;
            A01(c0582Ed.A00, new EX(this, listener, c0584Ef, c0585Eg));
        }
    }

    public final void A0A(C0584Ef c0584Ef, C0585Eg c0585Eg) {
        for (C0582Ed c0582Ed : this.A03) {
            InterfaceC0586Eh listener = c0582Ed.A01;
            A01(c0582Ed.A00, new EW(this, listener, c0584Ef, c0585Eg));
        }
    }

    public final void A0B(C0584Ef c0584Ef, C0585Eg c0585Eg, IOException iOException, boolean z10) {
        for (C0582Ed c0582Ed : this.A03) {
            A01(c0582Ed.A00, new EZ(this, c0582Ed.A01, c0584Ef, c0585Eg, iOException, z10));
        }
    }

    public final void A0C(C0585Eg c0585Eg) {
        for (C0582Ed c0582Ed : this.A03) {
            InterfaceC0586Eh listener = c0582Ed.A01;
            A01(c0582Ed.A00, new RunnableC0581Ec(this, listener, c0585Eg));
        }
    }

    public final void A0D(InterfaceC0586Eh interfaceC0586Eh) {
        for (C0582Ed listenerAndHandler : this.A03) {
            if (listenerAndHandler.A01 == interfaceC0586Eh) {
                this.A03.remove(listenerAndHandler);
            }
        }
    }

    public final void A0E(C0630Gb c0630Gb, int i10, int i11, @Nullable Format format, int i12, @Nullable Object obj, long j10, long j11, long j12) {
        A0A(new C0584Ef(c0630Gb, j12, 0L, 0L), new C0585Eg(i10, i11, format, i12, obj, A00(j10), A00(j11)));
    }

    public final void A0F(C0630Gb c0630Gb, int i10, int i11, @Nullable Format format, int i12, @Nullable Object obj, long j10, long j11, long j12, long j13, long j14) {
        A08(new C0584Ef(c0630Gb, j12, j13, j14), new C0585Eg(i10, i11, format, i12, obj, A00(j10), A00(j11)));
    }

    public final void A0G(C0630Gb c0630Gb, int i10, int i11, @Nullable Format format, int i12, @Nullable Object obj, long j10, long j11, long j12, long j13, long j14) {
        A09(new C0584Ef(c0630Gb, j12, j13, j14), new C0585Eg(i10, i11, format, i12, obj, A00(j10), A00(j11)));
    }

    public final void A0H(C0630Gb c0630Gb, int i10, int i11, @Nullable Format format, int i12, @Nullable Object obj, long j10, long j11, long j12, long j13, long j14, IOException iOException, boolean z10) {
        A0B(new C0584Ef(c0630Gb, j12, j13, j14), new C0585Eg(i10, i11, format, i12, obj, A00(j10), A00(j11)), iOException, z10);
    }
}
