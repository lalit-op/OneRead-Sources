package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzelw implements zzgwy {
    private final zzgxl zza;
    private final zzgxl zzb;

    public zzelw(zzgxl zzgxlVar, zzgxl zzgxlVar2) {
        this.zza = zzgxlVar;
        this.zzb = zzgxlVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    public final Object zzb() {
        zzfqp zzfqpVarZzm;
        zzelm zzelmVarZza = zzelo.zza();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.zzb.zzb();
        zzbaj zzbajVar = zzbar.zzdC;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            zzfqpVarZzm = zzfqp.zzn(new zzent(zzelmVarZza, ((Integer) uVar.f17802c.zzb(zzbar.zzdD)).intValue(), scheduledExecutorService));
        } else {
            zzfqpVarZzm = zzfqp.zzm();
        }
        zzgxg.zzb(zzfqpVarZzm);
        return zzfqpVarZzm;
    }
}
