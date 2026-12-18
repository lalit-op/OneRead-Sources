package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.HandlerThread;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f7303a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d1 f7304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static HandlerThread f7305c;

    public static d1 a(Context context) {
        synchronized (f7303a) {
            if (f7304b == null) {
                f7304b = new d1(context.getApplicationContext(), context.getMainLooper());
            }
        }
        return f7304b;
    }

    public static HandlerThread b() {
        synchronized (f7303a) {
            HandlerThread handlerThread = f7305c;
            if (handlerThread != null) {
                return handlerThread;
            }
            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
            f7305c = handlerThread2;
            handlerThread2.start();
            return f7305c;
        }
    }

    public final void c(String str, String str2, int i10, t0 t0Var, boolean z10) {
        a1 a1Var = new a1(str, i10, str2, z10);
        d1 d1Var = (d1) this;
        synchronized (d1Var.d) {
            b1 b1Var = (b1) d1Var.d.get(a1Var);
            if (b1Var == null) {
                throw new IllegalStateException("Nonexistent connection status for service config: ".concat(a1Var.toString()));
            }
            if (!b1Var.f7253a.containsKey(t0Var)) {
                throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(a1Var.toString()));
            }
            b1Var.f7253a.remove(t0Var);
            if (b1Var.f7253a.isEmpty()) {
                d1Var.f7280f.sendMessageDelayed(d1Var.f7280f.obtainMessage(0, a1Var), d1Var.f7282h);
            }
        }
    }

    public abstract boolean d(a1 a1Var, t0 t0Var, String str, Executor executor);
}
