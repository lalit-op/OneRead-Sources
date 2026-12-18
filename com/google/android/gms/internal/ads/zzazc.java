package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzazc extends zzgqm implements zzgrx {
    private static final zzazc zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zzazc zzazcVar = new zzazc();
        zzb = zzazcVar;
        zzgqm.zzaT(zzazc.class, zzazcVar);
    }

    private zzazc() {
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzazc();
        }
        zzawl zzawlVar = null;
        if (i11 == 4) {
            return new zzazb(zzawlVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
