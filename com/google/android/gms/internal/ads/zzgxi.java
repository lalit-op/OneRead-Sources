package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgxi {
    private final List zza;
    private final List zzb;

    public /* synthetic */ zzgxi(int i10, int i11, zzgxh zzgxhVar) {
        this.zza = zzgwv.zzc(i10);
        this.zzb = zzgwv.zzc(i11);
    }

    public final zzgxi zza(zzgxl zzgxlVar) {
        this.zzb.add(zzgxlVar);
        return this;
    }

    public final zzgxi zzb(zzgxl zzgxlVar) {
        this.zza.add(zzgxlVar);
        return this;
    }

    public final zzgxj zzc() {
        return new zzgxj(this.zza, this.zzb, null);
    }
}
