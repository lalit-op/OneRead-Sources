package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgva extends zzgqm implements zzgrx {
    private static final zzgva zzb;
    private int zzd;
    private zzgpe zze;
    private zzgpe zzf;
    private zzgpe zzg;

    static {
        zzgva zzgvaVar = new zzgva();
        zzb = zzgvaVar;
        zzgqm.zzaT(zzgva.class, zzgvaVar);
    }

    private zzgva() {
        zzgpe zzgpeVar = zzgpe.zzb;
        this.zze = zzgpeVar;
        this.zzf = zzgpeVar;
        this.zzg = zzgpeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzgva();
        }
        zzgub zzgubVar = null;
        if (i11 == 4) {
            return new zzguz(zzgubVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
