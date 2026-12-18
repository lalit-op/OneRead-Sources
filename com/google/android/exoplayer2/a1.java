package com.google.android.exoplayer2;

import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f5795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f5796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ka.c f5797c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f5798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Looper f5799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5800g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5801h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5802i;

    public interface a {
    }

    public interface b {
        void r(int i10, Object obj);
    }

    public a1(h0 h0Var, b bVar, l1 l1Var, int i10, ka.c cVar, Looper looper) {
        this.f5796b = h0Var;
        this.f5795a = bVar;
        this.f5799f = looper;
        this.f5797c = cVar;
    }

    public final synchronized void a(long j10) {
        boolean z10;
        ka.a.e(this.f5800g);
        ka.a.e(this.f5799f.getThread() != Thread.currentThread());
        long jA = this.f5797c.a() + j10;
        while (true) {
            z10 = this.f5802i;
            if (z10 || j10 <= 0) {
                break;
            }
            this.f5797c.d();
            wait(j10);
            j10 = jA - this.f5797c.a();
        }
        if (!z10) {
            throw new TimeoutException("Message delivery timed out.");
        }
    }

    public final synchronized void b(boolean z10) {
        this.f5801h = z10 | this.f5801h;
        this.f5802i = true;
        notifyAll();
    }

    public final void c() {
        ka.a.e(!this.f5800g);
        this.f5800g = true;
        h0 h0Var = (h0) this.f5796b;
        synchronized (h0Var) {
            if (h0Var.f6130z || !h0Var.f6115i.isAlive()) {
                Log.w("ExoPlayerImplInternal", "Ignoring messages sent after release.");
                b(false);
            } else {
                h0Var.f6114h.k(14, this).a();
            }
        }
    }
}
