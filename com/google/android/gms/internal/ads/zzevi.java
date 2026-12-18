package com.google.android.gms.internal.ads;

import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public final class zzevi implements zzevt {

    @GuardedBy("this")
    private zzctw zza;

    @Override // com.google.android.gms.internal.ads.zzevt
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized zzctw zzd() {
        return this.zza;
    }

    public final synchronized zzfut zzb(zzevu zzevuVar, zzevs zzevsVar, zzctw zzctwVar) {
        zzcrt zzcrtVarZzb;
        try {
            if (zzctwVar != null) {
                this.zza = zzctwVar;
            } else {
                this.zza = (zzctw) zzevsVar.zza(zzevuVar.zzb).zzh();
            }
            zzcrtVarZzb = this.zza.zzb();
        } catch (Throwable th2) {
            throw th2;
        }
        return zzcrtVarZzb.zzi(zzcrtVarZzb.zzj());
    }

    @Override // com.google.android.gms.internal.ads.zzevt
    public final /* bridge */ /* synthetic */ zzfut zzc(zzevu zzevuVar, zzevs zzevsVar, Object obj) {
        return zzb(zzevuVar, zzevsVar, null);
    }
}
