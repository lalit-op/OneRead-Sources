package com.google.android.gms.internal.ads;

import android.os.Bundle;
import xa.k;
import xa.r;

/* JADX INFO: loaded from: classes2.dex */
public class zzdks implements wa.a, zzbgi, k, zzbgk, r {
    private wa.a zza;
    private zzbgi zzb;
    private k zzc;
    private zzbgk zzd;
    private r zze;

    @Override // wa.a
    public final synchronized void onAdClicked() {
        wa.a aVar = this.zza;
        if (aVar != null) {
            aVar.onAdClicked();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbgi
    public final synchronized void zza(String str, Bundle bundle) {
        zzbgi zzbgiVar = this.zzb;
        if (zzbgiVar != null) {
            zzbgiVar.zza(str, bundle);
        }
    }

    @Override // xa.k
    public final synchronized void zzb() {
        k kVar = this.zzc;
        if (kVar != null) {
            kVar.zzb();
        }
    }

    @Override // xa.k
    public final synchronized void zzbF() {
        k kVar = this.zzc;
        if (kVar != null) {
            kVar.zzbF();
        }
    }

    @Override // xa.k
    public final synchronized void zzbo() {
        k kVar = this.zzc;
        if (kVar != null) {
            kVar.zzbo();
        }
    }

    @Override // xa.k
    public final synchronized void zzby() {
        k kVar = this.zzc;
        if (kVar != null) {
            kVar.zzby();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbgk
    public final synchronized void zzbz(String str, String str2) {
        zzbgk zzbgkVar = this.zzd;
        if (zzbgkVar != null) {
            zzbgkVar.zzbz(str, str2);
        }
    }

    @Override // xa.k
    public final synchronized void zze() {
        k kVar = this.zzc;
        if (kVar != null) {
            kVar.zze();
        }
    }

    @Override // xa.k
    public final synchronized void zzf(int i10) {
        k kVar = this.zzc;
        if (kVar != null) {
            kVar.zzf(i10);
        }
    }

    @Override // xa.r
    public final synchronized void zzg() {
        r rVar = this.zze;
        if (rVar != null) {
            rVar.zzg();
        }
    }

    public final synchronized void zzh(wa.a aVar, zzbgi zzbgiVar, k kVar, zzbgk zzbgkVar, r rVar) {
        this.zza = aVar;
        this.zzb = zzbgiVar;
        this.zzc = kVar;
        this.zzd = zzbgkVar;
        this.zze = rVar;
    }
}
