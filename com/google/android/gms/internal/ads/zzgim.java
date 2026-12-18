package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgim extends zzgqm implements zzgrx {
    private static final zzgim zzb;
    private int zzd;
    private int zze;

    static {
        zzgim zzgimVar = new zzgim();
        zzb = zzgimVar;
        zzgqm.zzaT(zzgim.class, zzgimVar);
    }

    private zzgim() {
    }

    public static zzgil zzc() {
        return (zzgil) zzb.zzaA();
    }

    public static zzgim zze(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzgim) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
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
            return zzgqm.zzaQ(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zze", "zzd"});
        }
        if (i11 == 3) {
            return new zzgim();
        }
        zzgik zzgikVar = null;
        if (i11 == 4) {
            return new zzgil(zzgikVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
