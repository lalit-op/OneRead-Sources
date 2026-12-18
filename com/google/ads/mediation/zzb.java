package com.google.ads.mediation;

import ab.m;
import oa.b;
import oa.j;
import pa.d;
import wa.a;

/* JADX INFO: loaded from: classes.dex */
final class zzb extends b implements d, a {
    final AbstractAdViewAdapter zza;
    final m zzb;

    public zzb(AbstractAdViewAdapter abstractAdViewAdapter, m mVar) {
        this.zza = abstractAdViewAdapter;
        this.zzb = mVar;
    }

    @Override // oa.b, wa.a
    public final void onAdClicked() {
        this.zzb.onAdClicked(this.zza);
    }

    @Override // oa.b
    public final void onAdClosed() {
        this.zzb.onAdClosed(this.zza);
    }

    @Override // oa.b
    public final void onAdFailedToLoad(j jVar) {
        this.zzb.onAdFailedToLoad(this.zza, jVar);
    }

    @Override // oa.b
    public final void onAdLoaded() {
        this.zzb.onAdLoaded(this.zza);
    }

    @Override // oa.b
    public final void onAdOpened() {
        this.zzb.onAdOpened(this.zza);
    }

    @Override // pa.d
    public final void onAppEvent(String str, String str2) {
        this.zzb.zzd(this.zza, str, str2);
    }
}
