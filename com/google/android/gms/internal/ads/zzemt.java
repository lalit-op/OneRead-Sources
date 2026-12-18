package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
public final class zzemt implements zzepn {
    private final zzfuu zza;
    private final zzdsf zzb;

    public zzemt(zzfuu zzfuuVar, zzdsf zzdsfVar) {
        this.zza = zzfuuVar;
        this.zzb = zzdsfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 23;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzems
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc();
            }
        });
    }

    public final zzemu zzc() {
        return new zzemu(this.zzb.zzc(), this.zzb.zzp(), q.B.f17169m.g(), this.zzb.zzn());
    }
}
