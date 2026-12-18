package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
final class zzdrj extends zzbjo {
    final /* synthetic */ Object zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzfec zzd;
    final /* synthetic */ zzbzs zze;
    final /* synthetic */ zzdrk zzf;

    public zzdrj(zzdrk zzdrkVar, Object obj, String str, long j10, zzfec zzfecVar, zzbzs zzbzsVar) {
        this.zzf = zzdrkVar;
        this.zza = obj;
        this.zzb = str;
        this.zzc = j10;
        this.zzd = zzfecVar;
        this.zze = zzbzsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbjp
    public final void zze(String str) {
        synchronized (this.zza) {
            zzdrk zzdrkVar = this.zzf;
            String str2 = this.zzb;
            q.B.f17166j.getClass();
            zzdrkVar.zzv(str2, false, str, (int) (SystemClock.elapsedRealtime() - this.zzc));
            this.zzf.zzl.zzb(this.zzb, "error");
            this.zzf.zzo.zzb(this.zzb, "error");
            zzfep zzfepVar = this.zzf.zzp;
            zzfec zzfecVar = this.zzd;
            zzfecVar.zzc(str);
            zzfecVar.zzf(false);
            zzfepVar.zzb(zzfecVar.zzl());
            this.zze.zzd(Boolean.FALSE);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbjp
    public final void zzf() {
        synchronized (this.zza) {
            zzdrk zzdrkVar = this.zzf;
            String str = this.zzb;
            q.B.f17166j.getClass();
            zzdrkVar.zzv(str, true, "", (int) (SystemClock.elapsedRealtime() - this.zzc));
            this.zzf.zzl.zzd(this.zzb);
            this.zzf.zzo.zzd(this.zzb);
            zzfep zzfepVar = this.zzf.zzp;
            zzfec zzfecVar = this.zzd;
            zzfecVar.zzf(true);
            zzfepVar.zzb(zzfecVar.zzl());
            this.zze.zzd(Boolean.TRUE);
        }
    }
}
