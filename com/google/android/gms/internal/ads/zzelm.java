package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
public final class zzelm implements zzepn {
    private final zzfuu zza;

    public zzelm(zzfuu zzfuuVar) {
        this.zza = zzfuuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 55;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzell
            @Override // java.util.concurrent.Callable
            public final Object call() {
                q qVar = q.B;
                qVar.f17166j.getClass();
                return new zzeln(Long.valueOf(System.currentTimeMillis() - qVar.f17163g.zzh().zzh().zza()).longValue());
            }
        });
    }
}
