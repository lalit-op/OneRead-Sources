package com.google.android.gms.internal.ads;

import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
final class zzblh implements zzbzu {
    final /* synthetic */ zzblq zza;
    final /* synthetic */ zzfec zzb;
    final /* synthetic */ zzblr zzc;

    public zzblh(zzblr zzblrVar, zzblq zzblqVar, zzfec zzfecVar) {
        this.zzc = zzblrVar;
        this.zza = zzblqVar;
        this.zzb = zzfecVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbzu
    public final void zza() {
        synchronized (this.zzc.zza) {
            this.zzc.zzi = 1;
            x0.a("Failed loading new engine. Marking new engine destroyable.");
            this.zza.zzb();
            if (((Boolean) zzbcd.zzd.zze()).booleanValue()) {
                zzblr zzblrVar = this.zzc;
                if (zzblrVar.zze != null) {
                    zzfep zzfepVar = zzblrVar.zze;
                    zzfec zzfecVar = this.zzb;
                    zzfecVar.zzf(false);
                    zzfepVar.zzb(zzfecVar.zzl());
                }
            }
        }
    }
}
