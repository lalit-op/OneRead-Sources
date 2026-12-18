package com.google.android.gms.internal.ads;

import java.util.Deque;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingDeque;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public final class zzezt {

    @GuardedBy("this")
    private final Deque zza = new LinkedBlockingDeque();
    private final Callable zzb;
    private final zzfuu zzc;

    public zzezt(Callable callable, zzfuu zzfuuVar) {
        this.zzb = callable;
        this.zzc = zzfuuVar;
    }

    public final synchronized zzfut zza() {
        zzc(1);
        return (zzfut) this.zza.poll();
    }

    public final synchronized void zzb(zzfut zzfutVar) {
        this.zza.addFirst(zzfutVar);
    }

    public final synchronized void zzc(int i10) {
        int size = i10 - this.zza.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.zza.add(this.zzc.zzb(this.zzb));
        }
    }
}
