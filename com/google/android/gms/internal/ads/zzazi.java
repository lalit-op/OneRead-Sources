package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzazi extends zzgqm implements zzgrx {
    private static final zzazi zzb;
    private int zzd;
    private int zze = 1000;
    private zzazl zzf;
    private zzazc zzg;

    static {
        zzazi zzaziVar = new zzazi();
        zzb = zzaziVar;
        zzgqm.zzaT(zzazi.class, zzaziVar);
    }

    private zzazi() {
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", zzaxr.zza, "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzazi();
        }
        zzawl zzawlVar = null;
        if (i11 == 4) {
            return new zzazh(zzawlVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
