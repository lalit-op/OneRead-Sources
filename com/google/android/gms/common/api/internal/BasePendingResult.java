package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.f;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.internal.l;
import com.google.android.gms.internal.base.zaq;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import mb.y0;
import mb.z0;

/* JADX INFO: loaded from: classes.dex */
@KeepName
public abstract class BasePendingResult<R extends g> extends e<R> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final y0 f7237g = new y0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7238a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CountDownLatch f7239b = new CountDownLatch(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<e.a> f7240c = new ArrayList<>();
    public R d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7242f;

    @KeepName
    private z0 mResultGuardian;

    public static class a<R extends g> extends zaq {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                Pair pair = (Pair) message.obj;
                h hVar = (h) pair.first;
                g gVar = (g) pair.second;
                try {
                    hVar.a();
                    return;
                } catch (RuntimeException e4) {
                    BasePendingResult.f(gVar);
                    throw e4;
                }
            }
            if (i10 == 2) {
                ((BasePendingResult) message.obj).b(Status.f7225h);
                return;
            }
            StringBuilder sb2 = new StringBuilder(45);
            sb2.append("Don't know how to handle message: ");
            sb2.append(i10);
            Log.wtf("BasePendingResult", sb2.toString(), new Exception());
        }
    }

    @Deprecated
    public BasePendingResult() {
        new AtomicReference();
        this.f7242f = false;
        new a(Looper.getMainLooper());
        new WeakReference(null);
    }

    public static void f(g gVar) {
        if (gVar instanceof f) {
            try {
                ((f) gVar).release();
            } catch (RuntimeException e4) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(gVar)), e4);
            }
        }
    }

    public abstract g a();

    @Deprecated
    public final void b(Status status) {
        synchronized (this.f7238a) {
            if (!c()) {
                d(a());
                this.f7241e = true;
            }
        }
    }

    public final boolean c() {
        return this.f7239b.getCount() == 0;
    }

    public final void d(R r3) {
        synchronized (this.f7238a) {
            if (this.f7241e) {
                f(r3);
                return;
            }
            c();
            l.j("Results have already been set", !c());
            l.j("Result has already been consumed", !false);
            e(r3);
        }
    }

    public final void e(R r3) {
        this.d = r3;
        r3.l();
        this.f7239b.countDown();
        if (this.d instanceof f) {
            this.mResultGuardian = new z0(this);
        }
        ArrayList<e.a> arrayList = this.f7240c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).a();
        }
        this.f7240c.clear();
    }
}
