package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzazx extends zzgqm implements zzgrx {
    private static final zzazx zzb;
    private int zzd;
    private int zze = 1000;
    private zzazl zzf;

    static {
        zzazx zzazxVar = new zzazx();
        zzb = zzazxVar;
        zzgqm.zzaT(zzazx.class, zzazxVar);
    }

    private zzazx() {
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", zzaxr.zza, "zzf"});
        }
        if (i11 == 3) {
            return new zzazx();
        }
        zzawl zzawlVar = null;
        if (i11 == 4) {
            return new zzazw(zzawlVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
