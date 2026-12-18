package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgiy extends zzgqm implements zzgrx {
    private static final zzgiy zzb;

    static {
        zzgiy zzgiyVar = new zzgiy();
        zzb = zzgiyVar;
        zzgqm.zzaT(zzgiy.class, zzgiyVar);
    }

    private zzgiy() {
    }

    public static zzgiy zzc() {
        return zzb;
    }

    public static zzgiy zzd(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzgiy) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        zzgiw zzgiwVar = null;
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0000\u0000", null);
        }
        if (i11 == 3) {
            return new zzgiy();
        }
        if (i11 == 4) {
            return new zzgix(zzgiwVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
