package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgmn extends zzgqm implements zzgrx {
    private static final zzgmn zzb;
    private int zzd;

    static {
        zzgmn zzgmnVar = new zzgmn();
        zzb = zzgmnVar;
        zzgqm.zzaT(zzgmn.class, zzgmnVar);
    }

    private zzgmn() {
    }

    public static zzgmn zzc() {
        return zzb;
    }

    public static zzgmn zzd(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzgmn) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zzd"});
        }
        if (i11 == 3) {
            return new zzgmn();
        }
        zzgml zzgmlVar = null;
        if (i11 == 4) {
            return new zzgmm(zzgmlVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
