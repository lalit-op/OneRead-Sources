package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.nonagon.signalgeneration.v;
import java.util.concurrent.Callable;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzejl implements zzepn {
    private final zzfuu zza;
    private final zzeyx zzb;
    private final zzezj zzc;

    public zzejl(zzfuu zzfuuVar, zzeyx zzeyxVar, zzezj zzezjVar) {
        this.zza = zzfuuVar;
        this.zzb = zzeyxVar;
        this.zzc = zzezjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 5;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzejk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc();
            }
        });
    }

    public final zzejm zzc() {
        String strZza = null;
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzgL)).booleanValue() && "requester_type_2".equals(v.b(this.zzb.zzd))) {
            strZza = zzezj.zza();
        }
        return new zzejm(strZza);
    }
}
