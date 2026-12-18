package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzca {
    private final zzy zza = new zzy();

    public final zzca zza(int i10) {
        this.zza.zza(i10);
        return this;
    }

    public final zzca zzb(zzcc zzccVar) {
        zzy zzyVar = this.zza;
        zzaa zzaaVar = zzccVar.zzd;
        for (int i10 = 0; i10 < zzaaVar.zzb(); i10++) {
            zzyVar.zza(zzaaVar.zza(i10));
        }
        return this;
    }

    public final zzca zzc(int... iArr) {
        zzy zzyVar = this.zza;
        for (int i10 = 0; i10 < 21; i10++) {
            zzyVar.zza(iArr[i10]);
        }
        return this;
    }

    public final zzca zzd(int i10, boolean z10) {
        zzy zzyVar = this.zza;
        if (z10) {
            zzyVar.zza(i10);
        }
        return this;
    }

    public final zzcc zze() {
        return new zzcc(this.zza.zzb(), null);
    }
}
