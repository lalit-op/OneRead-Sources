package com.google.android.gms.internal.ads;

import t3.h;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdgr {
    zzbey zza;
    zzbev zzb;
    zzbfl zzc;
    zzbfi zzd;
    zzbkg zze;
    final h zzf = new h();
    final h zzg = new h();

    public final zzdgr zza(zzbev zzbevVar) {
        this.zzb = zzbevVar;
        return this;
    }

    public final zzdgr zzb(zzbey zzbeyVar) {
        this.zza = zzbeyVar;
        return this;
    }

    public final zzdgr zzc(String str, zzbfe zzbfeVar, zzbfb zzbfbVar) {
        this.zzf.put(str, zzbfeVar);
        if (zzbfbVar != null) {
            this.zzg.put(str, zzbfbVar);
        }
        return this;
    }

    public final zzdgr zzd(zzbkg zzbkgVar) {
        this.zze = zzbkgVar;
        return this;
    }

    public final zzdgr zze(zzbfi zzbfiVar) {
        this.zzd = zzbfiVar;
        return this;
    }

    public final zzdgr zzf(zzbfl zzbflVar) {
        this.zzc = zzbflVar;
        return this;
    }

    public final zzdgt zzg() {
        return new zzdgt(this);
    }
}
