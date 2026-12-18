package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzwl {
    public final int zza;
    public final zzkp[] zzb;
    public final zzwe[] zzc;
    public final zzcy zzd;
    public final Object zze;

    public zzwl(zzkp[] zzkpVarArr, zzwe[] zzweVarArr, zzcy zzcyVar, Object obj) {
        this.zzb = zzkpVarArr;
        this.zzc = (zzwe[]) zzweVarArr.clone();
        this.zzd = zzcyVar;
        this.zze = obj;
        this.zza = zzkpVarArr.length;
    }

    public final boolean zza(zzwl zzwlVar, int i10) {
        return zzwlVar != null && zzew.zzU(this.zzb[i10], zzwlVar.zzb[i10]) && zzew.zzU(this.zzc[i10], zzwlVar.zzc[i10]);
    }

    public final boolean zzb(int i10) {
        return this.zzb[i10] != null;
    }
}
