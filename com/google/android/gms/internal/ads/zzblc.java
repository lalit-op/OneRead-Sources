package com.google.android.gms.internal.ads;

import java.util.Map;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
final class zzblc implements zzbhp {
    final /* synthetic */ zzblq zza;
    final /* synthetic */ zzbkm zzb;
    final /* synthetic */ zzblr zzc;

    public zzblc(zzblr zzblrVar, zzblq zzblqVar, zzbkm zzbkmVar) {
        this.zzc = zzblrVar;
        this.zza = zzblqVar;
        this.zzb = zzbkmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbhp
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        synchronized (this.zzc.zza) {
            if (this.zza.zze() != -1 && this.zza.zze() != 1) {
                this.zzc.zzi = 0;
                zzbkm zzbkmVar = this.zzb;
                zzbkmVar.zzq("/log", zzbho.zzg);
                zzbkmVar.zzq("/result", zzbho.zzo);
                this.zza.zzh(this.zzb);
                this.zzc.zzh = this.zza;
                x0.a("Successfully loaded JS Engine.");
            }
        }
    }
}
