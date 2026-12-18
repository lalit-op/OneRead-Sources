package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgmk extends zzgqm implements zzgrx {
    private static final zzgmk zzb;
    private int zzd;
    private zzgpe zze = zzgpe.zzb;

    static {
        zzgmk zzgmkVar = new zzgmk();
        zzb = zzgmkVar;
        zzgqm.zzaT(zzgmk.class, zzgmkVar);
    }

    private zzgmk() {
    }

    public static zzgmj zzc() {
        return (zzgmj) zzb.zzaA();
    }

    public static zzgmk zze(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzgmk) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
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
            return zzgqm.zzaQ(zzb, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new zzgmk();
        }
        zzgmi zzgmiVar = null;
        if (i11 == 4) {
            return new zzgmj(zzgmiVar);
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
