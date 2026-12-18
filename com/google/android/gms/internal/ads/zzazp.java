package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzazp extends zzgqm implements zzgrx {
    private static final zzazp zzb;
    private int zzd;
    private int zze = 1000;
    private zzazl zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        zzazp zzazpVar = new zzazp();
        zzb = zzazpVar;
        zzgqm.zzaT(zzazp.class, zzazpVar);
    }

    private zzazp() {
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", zzaxr.zza, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzazp();
        }
        zzawl zzawlVar = null;
        if (i11 == 4) {
            return new zzazo(zzawlVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
