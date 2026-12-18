package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public final class zzyo {
    private final Handler zza;
    private final zzyp zzb;

    public zzyo(Handler handler, zzyp zzypVar) {
        this.zza = zzypVar == null ? null : handler;
        this.zzb = zzypVar;
    }

    public final void zza(final String str, final long j10, final long j11) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzyk
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzg(str, j10, j11);
                }
            });
        }
    }

    public final void zzb(final String str) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzyn
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzh(str);
                }
            });
        }
    }

    public final void zzc(final zzhb zzhbVar) {
        zzhbVar.zza();
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzyj
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzi(zzhbVar);
                }
            });
        }
    }

    public final void zzd(final int i10, final long j10) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzye
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzj(i10, j10);
                }
            });
        }
    }

    public final void zze(final zzhb zzhbVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzyi
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzk(zzhbVar);
                }
            });
        }
    }

    public final void zzf(final zzaf zzafVar, final zzhc zzhcVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzyl
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzl(zzafVar, zzhcVar);
                }
            });
        }
    }

    public final /* synthetic */ void zzg(String str, long j10, long j11) {
        zzyp zzypVar = this.zzb;
        int i10 = zzew.zza;
        zzypVar.zzo(str, j10, j11);
    }

    public final /* synthetic */ void zzh(String str) {
        zzyp zzypVar = this.zzb;
        int i10 = zzew.zza;
        zzypVar.zzp(str);
    }

    public final /* synthetic */ void zzi(zzhb zzhbVar) {
        zzhbVar.zza();
        zzyp zzypVar = this.zzb;
        int i10 = zzew.zza;
        zzypVar.zzq(zzhbVar);
    }

    public final /* synthetic */ void zzj(int i10, long j10) {
        zzyp zzypVar = this.zzb;
        int i11 = zzew.zza;
        zzypVar.zzk(i10, j10);
    }

    public final /* synthetic */ void zzk(zzhb zzhbVar) {
        zzyp zzypVar = this.zzb;
        int i10 = zzew.zza;
        zzypVar.zzr(zzhbVar);
    }

    public final /* synthetic */ void zzl(zzaf zzafVar, zzhc zzhcVar) {
        int i10 = zzew.zza;
        this.zzb.zzt(zzafVar, zzhcVar);
    }

    public final /* synthetic */ void zzm(Object obj, long j10) {
        zzyp zzypVar = this.zzb;
        int i10 = zzew.zza;
        zzypVar.zzl(obj, j10);
    }

    public final /* synthetic */ void zzn(long j10, int i10) {
        zzyp zzypVar = this.zzb;
        int i11 = zzew.zza;
        zzypVar.zzs(j10, i10);
    }

    public final /* synthetic */ void zzo(Exception exc) {
        zzyp zzypVar = this.zzb;
        int i10 = zzew.zza;
        zzypVar.zzn(exc);
    }

    public final /* synthetic */ void zzp(zzda zzdaVar) {
        zzyp zzypVar = this.zzb;
        int i10 = zzew.zza;
        zzypVar.zzu(zzdaVar);
    }

    public final void zzq(final Object obj) {
        if (this.zza != null) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzyf
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzm(obj, jElapsedRealtime);
                }
            });
        }
    }

    public final void zzr(final long j10, final int i10) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzyh
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzn(j10, i10);
                }
            });
        }
    }

    public final void zzs(final Exception exc) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzyg
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzo(exc);
                }
            });
        }
    }

    public final void zzt(final zzda zzdaVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzym
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzp(zzdaVar);
                }
            });
        }
    }
}
