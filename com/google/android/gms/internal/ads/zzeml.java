package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.nonagon.signalgeneration.v;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeml implements zzepn {
    private final zzfuu zza;
    private final zzeyx zzb;

    public zzeml(zzfuu zzfuuVar, zzeyx zzeyxVar) {
        this.zza = zzfuuVar;
        this.zzb = zzeyxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 21;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzemk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc();
            }
        });
    }

    public final /* synthetic */ zzemm zzc() {
        return new zzemm("requester_type_2".equals(v.b(this.zzb.zzd)));
    }
}
