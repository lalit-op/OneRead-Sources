package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdtx implements zzgwy {
    private final zzgxl zza;

    public zzdtx(zzgxl zzgxlVar) {
        this.zza = zzgxlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final String zzb() {
        String packageName = ((zzcgj) this.zza).zza().getPackageName();
        zzgxg.zzb(packageName);
        return packageName;
    }
}
