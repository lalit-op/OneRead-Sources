package com.google.android.gms.internal.ads;

import wa.r2;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
final class zzewe implements zzfuf {
    final /* synthetic */ zzeiq zza;
    final /* synthetic */ zzfen zzb;
    final /* synthetic */ zzfec zzc;
    final /* synthetic */ zzddw zzd;
    final /* synthetic */ zzewf zze;

    public zzewe(zzewf zzewfVar, zzeiq zzeiqVar, zzfen zzfenVar, zzfec zzfecVar, zzddw zzddwVar) {
        this.zze = zzewfVar;
        this.zza = zzeiqVar;
        this.zzb = zzfenVar;
        this.zzc = zzfecVar;
        this.zzd = zzddwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zza(Throwable th2) {
        zzfen zzfenVar;
        final r2 r2VarZza = this.zzd.zza().zza(th2);
        synchronized (this.zze) {
            this.zze.zzi = null;
            this.zzd.zzb().zza(r2VarZza);
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzhA)).booleanValue()) {
                this.zze.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzewc
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzewe zzeweVar = this.zza;
                        zzeweVar.zze.zzd.zza(r2VarZza);
                    }
                });
                this.zze.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzewd
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzewe zzeweVar = this.zza;
                        zzeweVar.zze.zze.zza(r2VarZza);
                    }
                });
            }
            zzezr.zzb(r2VarZza.f17767a, th2, "InterstitialAdLoader.onFailure");
            this.zza.zza();
            if (!((Boolean) zzbcd.zzc.zze()).booleanValue() || (zzfenVar = this.zzb) == null) {
                zzfep zzfepVar = this.zze.zzg;
                zzfec zzfecVar = this.zzc;
                zzfecVar.zza(r2VarZza);
                zzfecVar.zzg(th2);
                zzfecVar.zzf(false);
                zzfepVar.zzb(zzfecVar.zzl());
            } else {
                zzfenVar.zzc(r2VarZza);
                zzfec zzfecVar2 = this.zzc;
                zzfecVar2.zzg(th2);
                zzfecVar2.zzf(false);
                zzfenVar.zza(zzfecVar2);
                zzfenVar.zzg();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zzb(Object obj) {
        zzfen zzfenVar;
        zzdcv zzdcvVar = (zzdcv) obj;
        synchronized (this.zze) {
            this.zze.zzi = null;
            zzbaj zzbajVar = zzbar.zzhA;
            u uVar = u.d;
            if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                zzcyt zzcytVarZzn = zzdcvVar.zzn();
                zzcytVarZzn.zza(this.zze.zzd);
                zzcytVarZzn.zzd(this.zze.zze);
            }
            this.zza.zzb(zzdcvVar);
            if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                this.zze.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzewa
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zze.zzd.zzn();
                    }
                });
                this.zze.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzewb
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zze.zze.zzn();
                    }
                });
            }
            if (!((Boolean) zzbcd.zzc.zze()).booleanValue() || (zzfenVar = this.zzb) == null) {
                zzfep zzfepVar = this.zze.zzg;
                zzfec zzfecVar = this.zzc;
                zzfecVar.zzb(zzdcvVar.zzp().zzb);
                zzfecVar.zzd(zzdcvVar.zzl().zzg());
                zzfecVar.zzf(true);
                zzfepVar.zzb(zzfecVar.zzl());
            } else {
                zzfenVar.zzf(zzdcvVar.zzp().zzb);
                zzfenVar.zze(zzdcvVar.zzl().zzg());
                zzfec zzfecVar2 = this.zzc;
                zzfecVar2.zzf(true);
                zzfenVar.zza(zzfecVar2);
                zzfenVar.zzg();
            }
        }
    }
}
