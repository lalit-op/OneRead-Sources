package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgkc extends zzgqm implements zzgrx {
    private static final zzgkc zzb;
    private zzgkf zzd;
    private int zze;
    private int zzf;

    static {
        zzgkc zzgkcVar = new zzgkc();
        zzb = zzgkcVar;
        zzgqm.zzaT(zzgkc.class, zzgkcVar);
    }

    private zzgkc() {
    }

    public static zzgkb zzc() {
        return (zzgkb) zzb.zzaA();
    }

    public static zzgkc zze() {
        return zzb;
    }

    public static zzgkc zzf(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzgkc) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
    }

    public static /* synthetic */ void zzh(zzgkc zzgkcVar, zzgkf zzgkfVar) {
        zzgkfVar.getClass();
        zzgkcVar.zzd = zzgkfVar;
    }

    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\u000b\u0003\u000b", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzgkc();
        }
        zzgka zzgkaVar = null;
        if (i11 == 4) {
            return new zzgkb(zzgkaVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgkf zzg() {
        zzgkf zzgkfVar = this.zzd;
        return zzgkfVar == null ? zzgkf.zze() : zzgkfVar;
    }
}
