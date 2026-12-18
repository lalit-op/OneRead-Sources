package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdvz implements zzgwy {
    private final zzgxl zza;
    private final zzgxl zzb;
    private final zzgxl zzc;
    private final zzgxl zzd;

    public zzdvz(zzgxl zzgxlVar, zzgxl zzgxlVar2, zzgxl zzgxlVar3, zzgxl zzgxlVar4) {
        this.zza = zzgxlVar;
        this.zzb = zzgxlVar2;
        this.zzc = zzgxlVar3;
        this.zzd = zzgxlVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzdvy zzb() {
        zzfuu zzfuuVar = zzbzn.zzb;
        zzgxg.zzb(zzfuuVar);
        zzfuu zzfuuVar2 = zzbzn.zza;
        zzgxg.zzb(zzfuuVar2);
        return new zzdvy(zzfuuVar, zzfuuVar2, ((zzdwu) this.zzc).zzb(), zzgwx.zza(this.zzd));
    }
}
