package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.List;
import wa.h2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdki extends zzbel {
    private final String zza;
    private final zzdgd zzb;
    private final zzdgi zzc;

    public zzdki(String str, zzdgd zzdgdVar, zzdgi zzdgiVar) {
        this.zza = str;
        this.zzb = zzdgdVar;
        this.zzc = zzdgiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbem
    public final double zzb() {
        return this.zzc.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzbem
    public final Bundle zzc() {
        return this.zzc.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzbem
    public final h2 zzd() {
        return this.zzc.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzbem
    public final zzbdp zze() {
        return this.zzc.zzl();
    }

    @Override // com.google.android.gms.internal.ads.zzbem
    public final zzbdx zzf() {
        return this.zzc.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzbem
    public final sb.a zzg() {
        return this.zzc.zzt();
    }

    @Override // com.google.android.gms.internal.ads.zzbem
    public final sb.a zzh() {
        return new sb.b(this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzbem
    public final String zzi() {
        return this.zzc.zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzbem
    public final String zzj() {
        return this.zzc.zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzbem
    public final String zzk() {
        return this.zzc.zzA();
    }

    @Override // com.google.android.gms.internal.ads.zzbem
    public final String zzl() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbem
    public final String zzm() {
        return this.zzc.zzC();
    }

    @Override // com.google.android.gms.internal.ads.zzbem
    public final String zzn() {
        return this.zzc.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzbem
    public final List zzo() {
        return this.zzc.zzF();
    }

    @Override // com.google.android.gms.internal.ads.zzbem
    public final void zzp() {
        this.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzbem
    public final void zzq(Bundle bundle) {
        this.zzb.zzF(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzbem
    public final void zzr(Bundle bundle) {
        this.zzb.zzK(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzbem
    public final boolean zzs(Bundle bundle) {
        return this.zzb.zzX(bundle);
    }
}
