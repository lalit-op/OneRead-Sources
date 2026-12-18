package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzann extends zzgqm implements zzgrx {
    private static final zzann zzb;
    private int zzd;
    private long zze = -1;
    private int zzf = 1000;

    static {
        zzann zzannVar = new zzann();
        zzb = zzannVar;
        zzgqm.zzaT(zzann.class, zzannVar);
    }

    private zzann() {
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဌ\u0001", new Object[]{"zzd", "zze", "zzf", zzany.zza});
        }
        if (i11 == 3) {
            return new zzann();
        }
        zzamu zzamuVar = null;
        if (i11 == 4) {
            return new zzanm(zzamuVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
