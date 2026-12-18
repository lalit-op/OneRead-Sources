package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgiv extends zzgqm implements zzgrx {
    private static final zzgiv zzb;
    private int zzd;
    private zzgpe zze = zzgpe.zzb;

    static {
        zzgiv zzgivVar = new zzgiv();
        zzb = zzgivVar;
        zzgqm.zzaT(zzgiv.class, zzgivVar);
    }

    private zzgiv() {
    }

    public static zzgiu zzc() {
        return (zzgiu) zzb.zzaA();
    }

    public static zzgiv zze(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzgiv) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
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
            return zzgqm.zzaQ(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new zzgiv();
        }
        zzgit zzgitVar = null;
        if (i11 == 4) {
            return new zzgiu(zzgitVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgpe zzf() {
        return this.zze;
    }
}
