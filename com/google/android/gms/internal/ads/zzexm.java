package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
final class zzexm implements zzfuf {
    final /* synthetic */ zzeiq zza;
    final /* synthetic */ zzfen zzb;
    final /* synthetic */ zzfec zzc;
    final /* synthetic */ zzexo zzd;
    final /* synthetic */ zzexp zze;

    public zzexm(zzexp zzexpVar, zzeiq zzeiqVar, zzfen zzfenVar, zzfec zzfecVar, zzexo zzexoVar) {
        this.zze = zzexpVar;
        this.zza = zzeiqVar;
        this.zzb = zzfenVar;
        this.zzc = zzfecVar;
        this.zzd = zzexoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zza(Throwable th2) {
        zzfen zzfenVar;
        zzdlz zzdlzVar = (zzdlz) this.zze.zze.zzd();
        final r2 r2VarZzb = zzdlzVar == null ? zzezx.zzb(th2, null) : zzdlzVar.zzb().zza(th2);
        synchronized (this.zze) {
            try {
                if (zzdlzVar != null) {
                    zzdlzVar.zza().zza(r2VarZzb);
                    this.zze.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzexl
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzexm zzexmVar = this.zza;
                            zzexmVar.zze.zzd.zza(r2VarZzb);
                        }
                    });
                } else {
                    this.zze.zzd.zza(r2VarZzb);
                    this.zze.zzk(this.zzd).zzh().zzb().zzc().zzd();
                }
                zzezr.zzb(r2VarZzb.f17767a, th2, "RewardedAdLoader.onFailure");
                this.zza.zza();
                if (!((Boolean) zzbcd.zzc.zze()).booleanValue() || (zzfenVar = this.zzb) == null) {
                    zzfep zzfepVar = this.zze.zzg;
                    zzfec zzfecVar = this.zzc;
                    zzfecVar.zza(r2VarZzb);
                    zzfecVar.zzg(th2);
                    zzfecVar.zzf(false);
                    zzfepVar.zzb(zzfecVar.zzl());
                } else {
                    zzfenVar.zzc(r2VarZzb);
                    zzfec zzfecVar2 = this.zzc;
                    zzfecVar2.zzg(th2);
                    zzfecVar2.zzf(false);
                    zzfenVar.zza(zzfecVar2);
                    zzfenVar.zzg();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzfen zzfenVar;
        zzdlu zzdluVar = (zzdlu) obj;
        synchronized (this.zze) {
            zzdluVar.zzn().zzd(this.zze.zzd);
            this.zza.zzb(zzdluVar);
            zzexp zzexpVar = this.zze;
            Executor executor = zzexpVar.zzb;
            final zzexf zzexfVar = zzexpVar.zzd;
            zzexfVar.getClass();
            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzexk
                @Override // java.lang.Runnable
                public final void run() {
                    zzexfVar.zzn();
                }
            });
            this.zze.zzd.onAdMetadataChanged();
            if (!((Boolean) zzbcd.zzc.zze()).booleanValue() || (zzfenVar = this.zzb) == null) {
                zzfep zzfepVar = this.zze.zzg;
                zzfec zzfecVar = this.zzc;
                zzfecVar.zzb(zzdluVar.zzp().zzb);
                zzfecVar.zzd(zzdluVar.zzl().zzg());
                zzfecVar.zzf(true);
                zzfepVar.zzb(zzfecVar.zzl());
            } else {
                zzfenVar.zzf(zzdluVar.zzp().zzb);
                zzfenVar.zze(zzdluVar.zzl().zzg());
                zzfec zzfecVar2 = this.zzc;
                zzfecVar2.zzf(true);
                zzfenVar.zza(zzfecVar2);
                zzfenVar.zzg();
            }
        }
    }
}
