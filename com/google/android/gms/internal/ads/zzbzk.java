package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import va.q;
import ya.h1;
import ya.y0;

/* JADX INFO: loaded from: classes2.dex */
final class zzbzk implements Executor {
    private final Handler zza = new y0(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            this.zza.post(runnable);
            return;
        }
        try {
            runnable.run();
        } catch (Throwable th2) {
            h1 h1Var = q.B.f17160c;
            Context contextZzc = q.B.f17163g.zzc();
            if (contextZzc != null) {
                try {
                    if (((Boolean) zzbct.zzb.zze()).booleanValue()) {
                        qb.d.a(contextZzc, th2);
                    }
                } catch (IllegalStateException unused) {
                }
            }
            throw th2;
        }
    }
}
