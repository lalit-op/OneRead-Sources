package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
final class zzegh implements va.f {
    final /* synthetic */ zzbzs zza;
    final /* synthetic */ zzeyo zzb;
    final /* synthetic */ zzeyc zzc;
    final /* synthetic */ zzegn zzd;
    final /* synthetic */ zzegi zze;

    public zzegh(zzegi zzegiVar, zzbzs zzbzsVar, zzeyo zzeyoVar, zzeyc zzeycVar, zzegn zzegnVar) {
        this.zze = zzegiVar;
        this.zza = zzbzsVar;
        this.zzb = zzeyoVar;
        this.zzc = zzeycVar;
        this.zzd = zzegnVar;
    }

    @Override // va.f
    public final void zza(View view) {
        this.zza.zzd(this.zze.zzd.zza(this.zzb, this.zzc, view, this.zzd));
    }

    @Override // va.f
    public final void zzb() {
    }

    @Override // va.f
    public final void zzc() {
    }
}
