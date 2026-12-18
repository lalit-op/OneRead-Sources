package com.google.android.gms.internal.ads;

import xa.k;

/* JADX INFO: loaded from: classes2.dex */
final class zzbps implements k {
    final /* synthetic */ zzbpu zza;

    public zzbps(zzbpu zzbpuVar) {
        this.zza = zzbpuVar;
    }

    @Override // xa.k
    public final void zzb() {
        zzbza.zze("Opening AdMobCustomTabsAdapter overlay.");
        zzbpu zzbpuVar = this.zza;
        zzbpuVar.zzb.onAdOpened(zzbpuVar);
    }

    @Override // xa.k
    public final void zzbF() {
        zzbza.zze("AdMobCustomTabsAdapter overlay is resumed.");
    }

    @Override // xa.k
    public final void zzbo() {
        zzbza.zze("AdMobCustomTabsAdapter overlay is paused.");
    }

    @Override // xa.k
    public final void zzby() {
        zzbza.zze("Delay close AdMobCustomTabsAdapter overlay.");
    }

    @Override // xa.k
    public final void zze() {
    }

    @Override // xa.k
    public final void zzf(int i10) {
        zzbza.zze("AdMobCustomTabsAdapter overlay is closed.");
        zzbpu zzbpuVar = this.zza;
        zzbpuVar.zzb.onAdClosed(zzbpuVar);
    }
}
