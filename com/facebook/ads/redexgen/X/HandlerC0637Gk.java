package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.redexgen.X.InterfaceC0638Gl;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@SuppressLint({"HandlerLeak"})
public final class HandlerC0637Gk<T extends InterfaceC0638Gl> extends Handler implements Runnable {
    public static byte[] A0A;
    public int A00;

    @Nullable
    public InterfaceC0636Gj<T> A01;
    public IOException A02;
    public final int A03;
    public final long A04;
    public final T A05;
    public volatile Thread A06;
    public volatile boolean A07;
    public volatile boolean A08;
    public final /* synthetic */ C0982Ua A09;

    static {
        A04();
    }

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 25);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A0A = new byte[]{-124, 119, -85, -76, -69, -122, -70, -35, -49, -46, -62, -49, -31, -39, -80, -42, -43, -80, -57, -82, -58, -50, -48, -45, -38, -127, -58, -45, -45, -48, -45, -127, -51, -48, -62, -59, -54, -49, -56, -127, -44, -43, -45, -58, -62, -50, -29, -4, -13, 6, -2, -13, -15, 2, -13, -14, -82, -13, 0, 0, -3, 0, -82, -6, -3, -17, -14, -9, -4, -11, -82, 1, 2, 0, -13, -17, -5, 118, -113, -122, -103, -111, -122, -124, -107, -122, -123, Field.SECTION, -122, -103, -124, -122, -111, -107, -118, -112, -113, Field.SECTION, -119, -126, -113, -123, -115, -118, -113, -120, Field.SECTION, -115, -112, -126, -123, Field.SECTION, -124, -112, -114, -111, -115, -122, -107, -122, -123, 120, -111, -120, -101, -109, -120, -122, -105, -120, -121, Field.INCLUDEPICTURE, -120, -101, -122, -120, -109, -105, -116, -110, -111, Field.INCLUDEPICTURE, -113, -110, -124, -121, -116, -111, -118, Field.INCLUDEPICTURE, -106, -105, -107, -120, -124, -112, -4, -1, -15, -12, -54, -52, -13, -4, 3, -50};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gj != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$Callback<T extends com.facebook.ads.redexgen.X.Gl> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gk != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.Gl> */
    public HandlerC0637Gk(C0982Ua c0982Ua, Looper looper, T loadable, InterfaceC0636Gj<T> interfaceC0636Gj, int i10, long j10) {
        super(looper);
        this.A09 = c0982Ua;
        this.A05 = loadable;
        this.A01 = interfaceC0636Gj;
        this.A03 = i10;
        this.A04 = j10;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gk != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.Gl> */
    private long A00() {
        return Math.min((this.A00 - 1) * 1000, 5000);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gk != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.Gl> */
    private void A02() {
        this.A02 = null;
        this.A09.A02.execute(this.A09.A00);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gk != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.Gl> */
    private void A03() {
        this.A09.A00 = null;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gk != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.Gl> */
    public final void A05(int i10) throws IOException {
        IOException iOException = this.A02;
        if (iOException == null || this.A00 <= i10) {
        } else {
            throw iOException;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gk != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.Gl> */
    public final void A06(long j10) {
        HD.A04(this.A09.A00 == null);
        this.A09.A00 = this;
        if (j10 > 0) {
            sendEmptyMessageDelayed(0, j10);
        } else {
            A02();
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gk != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.Gl> */
    public final void A07(boolean z10) {
        this.A08 = z10;
        this.A02 = null;
        if (hasMessages(0)) {
            removeMessages(0);
            if (!z10) {
                sendEmptyMessage(1);
            }
        } else {
            this.A07 = true;
            this.A05.A3z();
            if (this.A06 != null) {
                this.A06.interrupt();
            }
        }
        if (z10) {
            A03();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.A01.ABS(this.A05, jElapsedRealtime, jElapsedRealtime - this.A04, true);
            this.A01 = null;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gk != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.Gl> */
    @Override // android.os.Handler
    public final void handleMessage(Message message) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            if (this.A08) {
                return;
            }
            if (message.what == 0) {
                A02();
                return;
            }
            if (message.what != 4) {
                A03();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j10 = jElapsedRealtime - this.A04;
                if (this.A07) {
                    this.A01.ABS(this.A05, jElapsedRealtime, j10, false);
                    return;
                }
                int i10 = message.what;
                if (i10 == 1) {
                    this.A01.ABS(this.A05, jElapsedRealtime, j10, false);
                    return;
                }
                if (i10 == 2) {
                    try {
                        this.A01.ABU(this.A05, jElapsedRealtime, j10);
                        return;
                    } catch (RuntimeException e4) {
                        Log.e(A01(6, 8, 85), A01(77, 44, 8), e4);
                        this.A09.A01 = new C0642Gp(e4);
                        return;
                    }
                }
                if (i10 != 3) {
                    return;
                }
                this.A02 = (IOException) message.obj;
                int iABV = this.A01.ABV(this.A05, jElapsedRealtime, j10, this.A02);
                if (iABV != 3) {
                    if (iABV == 2) {
                        return;
                    }
                    this.A00 = iABV == 1 ? 1 : this.A00 + 1;
                    A06(A00());
                    return;
                }
                this.A09.A01 = this.A02;
                return;
            }
            throw ((Error) message.obj);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gk != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.Gl> */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        String strA01 = A01(6, 8, 85);
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            try {
                try {
                    try {
                        try {
                            this.A06 = Thread.currentThread();
                            if (!this.A07) {
                                C0668Hp.A02(A01(ShapeTypes.FLOW_CHART_MAGNETIC_DRUM, 10, ShapeTypes.WEDGE_ELLIPSE_CALLOUT) + this.A05.getClass().getSimpleName() + A01(0, 6, 47));
                                try {
                                    this.A05.A91();
                                    C0668Hp.A00();
                                } catch (Throwable th2) {
                                    C0668Hp.A00();
                                    throw th2;
                                }
                            }
                            if (!this.A08) {
                                sendEmptyMessage(2);
                            }
                        } catch (IOException e4) {
                            if (!this.A08) {
                                obtainMessage(3, e4).sendToTarget();
                            }
                        } catch (Exception e10) {
                            Log.e(strA01, A01(ShapeTypes.CLOUD, 35, 10), e10);
                            if (!this.A08) {
                                obtainMessage(3, new C0642Gp(e10)).sendToTarget();
                            }
                        }
                    } catch (Error e11) {
                        Log.e(strA01, A01(46, 31, ShapeTypes.WEDGE_RECT_CALLOUT), e11);
                        if (!this.A08) {
                            obtainMessage(4, e11).sendToTarget();
                        }
                        throw e11;
                    }
                } catch (OutOfMemoryError e12) {
                    Log.e(strA01, A01(14, 32, 72), e12);
                    if (!this.A08) {
                        obtainMessage(3, new C0642Gp(e12)).sendToTarget();
                    }
                }
            } catch (InterruptedException unused) {
                HD.A04(this.A07);
                if (!this.A08) {
                    sendEmptyMessage(2);
                }
            }
        } catch (Throwable th3) {
            C0720Jt.A00(th3, this);
        }
    }
}
