package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzggw extends zzgqm implements zzgrx {
    private static final zzggw zzb;
    private int zzd;
    private zzgpe zze = zzgpe.zzb;
    private zzghc zzf;

    static {
        zzggw zzggwVar = new zzggw();
        zzb = zzggwVar;
        zzgqm.zzaT(zzggw.class, zzggwVar);
    }

    private zzggw() {
    }

    public static zzggv zzc() {
        return (zzggv) zzb.zzaA();
    }

    public static zzggw zze(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzggw) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
    }

    public static /* synthetic */ void zzj(zzggw zzggwVar, zzghc zzghcVar) {
        zzghcVar.getClass();
        zzggwVar.zzf = zzghcVar;
    }

    public final int zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003\t", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzggw();
        }
        zzggu zzgguVar = null;
        if (i11 == 4) {
            return new zzggv(zzgguVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzghc zzf() {
        zzghc zzghcVar = this.zzf;
        return zzghcVar == null ? zzghc.zze() : zzghcVar;
    }

    public final zzgpe zzg() {
        return this.zze;
    }
}
