package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgvt extends zzgqm implements zzgrx {
    private static final zzgvt zzb;
    private int zzd;
    private String zze = "";
    private zzgpe zzf = zzgpe.zzb;

    static {
        zzgvt zzgvtVar = new zzgvt();
        zzb = zzgvtVar;
        zzgqm.zzaT(zzgvt.class, zzgvtVar);
    }

    private zzgvt() {
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzgvt();
        }
        zzgub zzgubVar = null;
        if (i11 == 4) {
            return new zzgvs(zzgubVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
