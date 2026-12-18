package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
final class zzegq implements va.f {
    final /* synthetic */ zzdcw zza;

    public zzegq(zzegr zzegrVar, zzdcw zzdcwVar) {
        this.zza = zzdcwVar;
    }

    @Override // va.f
    public final void zza(View view) {
    }

    @Override // va.f
    public final void zzb() {
        this.zza.zzb().onAdClicked();
    }

    @Override // va.f
    public final void zzc() {
        this.zza.zzc().zza();
        this.zza.zzf().zza();
    }
}
