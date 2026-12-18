package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgij extends zzgqm implements zzgrx {
    private static final zzgij zzb;
    private int zzd;
    private zzgpe zze = zzgpe.zzb;

    static {
        zzgij zzgijVar = new zzgij();
        zzb = zzgijVar;
        zzgqm.zzaT(zzgij.class, zzgijVar);
    }

    private zzgij() {
    }

    public static zzgii zzc() {
        return (zzgii) zzb.zzaA();
    }

    public static zzgij zze(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzgij) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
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
            return new zzgij();
        }
        zzgih zzgihVar = null;
        if (i11 == 4) {
            return new zzgii(zzgihVar);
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
