package com.google.android.gms.internal.ads;

import wa.r2;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
final class zzeth implements zzfuf {
    final /* synthetic */ zzeiq zza;
    final /* synthetic */ zzfen zzb;
    final /* synthetic */ zzfec zzc;
    final /* synthetic */ zzetj zzd;
    final /* synthetic */ zzetk zze;

    public zzeth(zzetk zzetkVar, zzeiq zzeiqVar, zzfen zzfenVar, zzfec zzfecVar, zzetj zzetjVar) {
        this.zze = zzetkVar;
        this.zza = zzeiqVar;
        this.zzb = zzfenVar;
        this.zzc = zzfecVar;
        this.zzd = zzetjVar;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [com.google.android.gms.internal.ads.zzctw, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zza(Throwable th2) {
        zzfen zzfenVar;
        zzcnu zzcnuVar = (zzcnu) this.zze.zze.zzd();
        final r2 r2VarZzb = zzcnuVar == null ? zzezx.zzb(th2, null) : zzcnuVar.zzb().zza(th2);
        synchronized (this.zze) {
            try {
                this.zze.zzj = null;
                if (zzcnuVar != null) {
                    zzcnuVar.zzc().zza(r2VarZzb);
                    if (((Boolean) u.d.f17802c.zzb(zzbar.zzhz)).booleanValue()) {
                        this.zze.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzetg
                            @Override // java.lang.Runnable
                            public final void run() {
                                zzeth zzethVar = this.zza;
                                zzethVar.zze.zzd.zza(r2VarZzb);
                            }
                        });
                    }
                } else {
                    this.zze.zzd.zza(r2VarZzb);
                    this.zze.zzm(this.zzd).zzh().zzb().zzc().zzd();
                }
                zzezr.zzb(r2VarZzb.f17767a, th2, "AppOpenAdLoader.onFailure");
                this.zza.zza();
                if (!((Boolean) zzbcd.zzc.zze()).booleanValue() || (zzfenVar = this.zzb) == null) {
                    zzfep zzfepVar = this.zze.zzh;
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
    public final void zzb(Object obj) {
        zzfen zzfenVar;
        zzcqm zzcqmVar = (zzcqm) obj;
        synchronized (this.zze) {
            this.zze.zzj = null;
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzhz)).booleanValue()) {
                zzcqmVar.zzn().zzb(this.zze.zzd);
            }
            this.zza.zzb(zzcqmVar);
            if (!((Boolean) zzbcd.zzc.zze()).booleanValue() || (zzfenVar = this.zzb) == null) {
                zzfep zzfepVar = this.zze.zzh;
                zzfec zzfecVar = this.zzc;
                zzfecVar.zzb(zzcqmVar.zzp().zzb);
                zzfecVar.zzd(zzcqmVar.zzl().zzg());
                zzfecVar.zzf(true);
                zzfepVar.zzb(zzfecVar.zzl());
            } else {
                zzfenVar.zzf(zzcqmVar.zzp().zzb);
                zzfenVar.zze(zzcqmVar.zzl().zzg());
                zzfec zzfecVar2 = this.zzc;
                zzfecVar2.zzf(true);
                zzfenVar.zza(zzfecVar2);
                zzfenVar.zzg();
            }
        }
    }
}
