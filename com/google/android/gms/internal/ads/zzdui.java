package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
final class zzdui implements zzfuf {
    final /* synthetic */ zzduj zza;

    public zzdui(zzduj zzdujVar) {
        this.zza = zzdujVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zza(Throwable th2) {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzfL)).booleanValue()) {
            Matcher matcher = zzduj.zza.matcher(th2.getMessage());
            if (matcher.matches()) {
                this.zza.zzf.zzi(Integer.parseInt(matcher.group(1)));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zzb(Object obj) {
        zzeyo zzeyoVar = (zzeyo) obj;
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzfL)).booleanValue()) {
            this.zza.zzf.zzi(zzeyoVar.zzb.zzb.zze);
            this.zza.zzf.zzj(zzeyoVar.zzb.zzb.zzf);
        }
    }
}
