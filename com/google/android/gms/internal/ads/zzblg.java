package com.google.android.gms.internal.ads;

import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
final class zzblg implements zzbzw {
    final /* synthetic */ zzblq zza;
    final /* synthetic */ zzfec zzb;
    final /* synthetic */ zzblr zzc;

    public zzblg(zzblr zzblrVar, zzblq zzblqVar, zzfec zzfecVar) {
        this.zzc = zzblrVar;
        this.zza = zzblqVar;
        this.zzb = zzfecVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbzw
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        synchronized (this.zzc.zza) {
            this.zzc.zzi = 0;
            zzblr zzblrVar = this.zzc;
            if (zzblrVar.zzh != null && this.zza != zzblrVar.zzh) {
                x0.a("New JS engine is loaded, marking previous one as destroyable.");
                this.zzc.zzh.zzb();
            }
            this.zzc.zzh = this.zza;
            if (((Boolean) zzbcd.zzd.zze()).booleanValue()) {
                zzblr zzblrVar2 = this.zzc;
                if (zzblrVar2.zze != null) {
                    zzfep zzfepVar = zzblrVar2.zze;
                    zzfec zzfecVar = this.zzb;
                    zzfecVar.zzf(true);
                    zzfepVar.zzb(zzfecVar.zzl());
                }
            }
        }
    }
}
