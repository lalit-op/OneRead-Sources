package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdma implements zzgwy {
    private final zzgxl zza;
    private final zzgxl zzb;
    private final zzgxl zzc;

    public zzdma(zzgxl zzgxlVar, zzgxl zzgxlVar2, zzgxl zzgxlVar3) {
        this.zza = zzgxlVar;
        this.zzb = zzgxlVar2;
        this.zzc = zzgxlVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    public final /* synthetic */ Object zzb() {
        zzgxl zzgxlVar = this.zza;
        zzgxl zzgxlVar2 = this.zzb;
        int i10 = ((zzcuf) this.zzc).zza().zzo.zza;
        int i11 = i10 - 1;
        if (i10 != 0) {
            return i11 != 0 ? ((zzefx) zzgxlVar2).zzb() : ((zzefx) zzgxlVar).zzb();
        }
        throw null;
    }
}
