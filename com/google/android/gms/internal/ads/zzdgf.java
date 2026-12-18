package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdgf {
    private zzbdu zza;

    public zzdgf(zzdfr zzdfrVar) {
        this.zza = zzdfrVar;
    }

    public final synchronized zzbdu zza() {
        return this.zza;
    }

    public final synchronized void zzb(zzbdu zzbduVar) {
        this.zza = zzbduVar;
    }
}
