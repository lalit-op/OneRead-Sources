package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgmc extends zzgqm implements zzgrx {
    private static final zzgmc zzb;
    private String zzd = "";
    private zzgld zze;

    static {
        zzgmc zzgmcVar = new zzgmc();
        zzb = zzgmcVar;
        zzgqm.zzaT(zzgmc.class, zzgmcVar);
    }

    private zzgmc() {
    }

    public static zzgmc zzd() {
        return zzb;
    }

    public static zzgmc zze(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzgmc) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
    }

    public final zzgld zza() {
        zzgld zzgldVar = this.zze;
        return zzgldVar == null ? zzgld.zzd() : zzgldVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new zzgmc();
        }
        zzgma zzgmaVar = null;
        if (i11 == 4) {
            return new zzgmb(zzgmaVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final String zzf() {
        return this.zzd;
    }

    public final boolean zzg() {
        return this.zze != null;
    }
}
