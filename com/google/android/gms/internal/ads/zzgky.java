package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgky extends zzgqm implements zzgrx {
    private static final zzgky zzb;
    private String zzd = "";
    private zzgpe zze = zzgpe.zzb;
    private int zzf;

    static {
        zzgky zzgkyVar = new zzgky();
        zzb = zzgkyVar;
        zzgqm.zzaT(zzgky.class, zzgkyVar);
    }

    private zzgky() {
    }

    public static zzgkv zza() {
        return (zzgkv) zzb.zzaA();
    }

    public static zzgky zze() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzgky();
        }
        zzgku zzgkuVar = null;
        if (i11 == 4) {
            return new zzgkv(zzgkuVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgkx zzc() {
        zzgkx zzgkxVarZzb = zzgkx.zzb(this.zzf);
        return zzgkxVarZzb == null ? zzgkx.UNRECOGNIZED : zzgkxVarZzb;
    }

    public final zzgpe zzf() {
        return this.zze;
    }

    public final String zzg() {
        return this.zzd;
    }
}
