package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfdl implements zzgwy {
    private final zzgxl zza;
    private final zzgxl zzb;
    private final zzgxl zzc;

    public zzfdl(zzgxl zzgxlVar, zzgxl zzgxlVar2, zzgxl zzgxlVar3) {
        this.zza = zzgxlVar;
        this.zzb = zzgxlVar2;
        this.zzc = zzgxlVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    public final Object zzb() {
        zzgws zzgwsVarZza = zzgwx.zza(this.zza);
        zzgws zzgwsVarZza2 = zzgwx.zza(this.zzb);
        Object zzfdnVar = ((Boolean) u.d.f17802c.zzb(zzbar.zzhT)).booleanValue() ? new zzfdn((zzfdk) zzgwsVarZza.zzb(), (ScheduledExecutorService) this.zzc.zzb()) : (zzfdk) zzgwsVarZza2.zzb();
        zzgxg.zzb(zzfdnVar);
        return zzfdnVar;
    }
}
