package com.google.ads.mediation;

import ab.v;
import oa.b;
import oa.j;
import ra.e;
import ra.h;

/* JADX INFO: loaded from: classes.dex */
final class zze extends b implements h.a, e.c, e.b {
    final AbstractAdViewAdapter zza;
    final v zzb;

    public zze(AbstractAdViewAdapter abstractAdViewAdapter, v vVar) {
        this.zza = abstractAdViewAdapter;
        this.zzb = vVar;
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
    public final void onAdImpression() {
        this.zzb.onAdImpression(this.zza);
    }

    @Override // oa.b
    public final void onAdLoaded() {
    }

    @Override // oa.b
    public final void onAdOpened() {
        this.zzb.onAdOpened(this.zza);
    }

    @Override // ra.e.b
    public final void onCustomClick(e eVar, String str) {
        this.zzb.zze(this.zza, eVar, str);
    }

    @Override // ra.e.c
    public final void onCustomTemplateAdLoaded(e eVar) {
        this.zzb.zzc(this.zza, eVar);
    }

    @Override // ra.h.a
    public final void onUnifiedNativeAdLoaded(h hVar) {
        this.zzb.onAdLoaded(this.zza, new zza(hVar));
    }
}
