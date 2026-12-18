package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import javax.annotation.Nullable;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
final class zzdri implements zzfuf {
    final /* synthetic */ zzdrk zza;

    public zzdri(zzdrk zzdrkVar) {
        this.zza = zzdrkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zza(Throwable th2) {
        synchronized (this) {
            this.zza.zzc = true;
            zzdrk zzdrkVar = this.zza;
            q.B.f17166j.getClass();
            zzdrkVar.zzv("com.google.android.gms.ads.MobileAds", false, "Internal Error.", (int) (SystemClock.elapsedRealtime() - this.zza.zzd));
            this.zza.zze.zze(new Exception());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zzb(@Nullable Object obj) {
        final String str = (String) obj;
        synchronized (this) {
            this.zza.zzc = true;
            zzdrk zzdrkVar = this.zza;
            q.B.f17166j.getClass();
            zzdrkVar.zzv("com.google.android.gms.ads.MobileAds", true, "", (int) (SystemClock.elapsedRealtime() - this.zza.zzd));
            this.zza.zzi.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdrh
                @Override // java.lang.Runnable
                public final void run() {
                    zzdri zzdriVar = this.zza;
                    zzdrk.zzj(zzdriVar.zza, str);
                }
            });
        }
    }
}
