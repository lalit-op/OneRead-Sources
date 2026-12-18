package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.internal.common.zzi;
import java.util.HashMap;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class d1 extends g {

    @GuardedBy("connectionStatus")
    public final HashMap d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f7279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile zzi f7280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final pb.a f7281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f7282h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f7283i;

    public d1(Context context, Looper looper) {
        c1 c1Var = new c1(this);
        this.f7279e = context.getApplicationContext();
        this.f7280f = new zzi(looper, c1Var);
        this.f7281g = pb.a.b();
        this.f7282h = 5000L;
        this.f7283i = 300000L;
    }

    @Override // com.google.android.gms.common.internal.g
    public final boolean d(a1 a1Var, t0 t0Var, String str, Executor executor) {
        boolean z10;
        synchronized (this.d) {
            try {
                b1 b1Var = (b1) this.d.get(a1Var);
                if (b1Var == null) {
                    b1Var = new b1(this, a1Var);
                    b1Var.f7253a.put(t0Var, t0Var);
                    b1Var.a(str, executor);
                    this.d.put(a1Var, b1Var);
                } else {
                    this.f7280f.removeMessages(0, a1Var);
                    if (b1Var.f7253a.containsKey(t0Var)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(a1Var.toString()));
                    }
                    b1Var.f7253a.put(t0Var, t0Var);
                    int i10 = b1Var.f7254b;
                    if (i10 == 1) {
                        t0Var.onServiceConnected(b1Var.f7257f, b1Var.d);
                    } else if (i10 == 2) {
                        b1Var.a(str, executor);
                    }
                }
                z10 = b1Var.f7255c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }
}
