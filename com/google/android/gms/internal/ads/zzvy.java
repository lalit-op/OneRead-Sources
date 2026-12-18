package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzvy {
    public final int zza;
    public final zzcp zzb;
    public final int zzc;
    public final zzaf zzd;

    public zzvy(int i10, zzcp zzcpVar, int i11) {
        this.zza = i10;
        this.zzb = zzcpVar;
        this.zzc = i11;
        this.zzd = zzcpVar.zzb(i11);
    }

    public abstract int zzb();

    public abstract boolean zzc(zzvy zzvyVar);
}
