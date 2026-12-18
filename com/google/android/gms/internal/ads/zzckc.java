package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.nonagon.signalgeneration.w;
import com.google.android.gms.ads.nonagon.signalgeneration.x;

/* JADX INFO: loaded from: classes2.dex */
final class zzckc implements w {
    private final zzchy zza;
    private zzctz zzb;
    private com.google.android.gms.ads.nonagon.signalgeneration.f zzc;

    public /* synthetic */ zzckc(zzchy zzchyVar, zzckb zzckbVar) {
        this.zza = zzchyVar;
    }

    @Override // com.google.android.gms.ads.nonagon.signalgeneration.w
    public final /* synthetic */ w zza(zzctz zzctzVar) {
        this.zzb = zzctzVar;
        return this;
    }

    @Override // com.google.android.gms.ads.nonagon.signalgeneration.w
    public final /* synthetic */ w zzb(com.google.android.gms.ads.nonagon.signalgeneration.f fVar) {
        this.zzc = fVar;
        return this;
    }

    @Override // com.google.android.gms.ads.nonagon.signalgeneration.w
    public final x zzc() {
        zzgxg.zzc(this.zzb, zzctz.class);
        zzgxg.zzc(this.zzc, com.google.android.gms.ads.nonagon.signalgeneration.f.class);
        return new zzcke(this.zza, this.zzc, new zzcrv(), new zzdpv(), this.zzb, null, null, null);
    }
}
