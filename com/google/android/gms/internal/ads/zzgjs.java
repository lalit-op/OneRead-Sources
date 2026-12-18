package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgjs extends zzgqm implements zzgrx {
    private static final zzgjs zzb;
    private int zzd;
    private int zze;
    private zzgpe zzf = zzgpe.zzb;

    static {
        zzgjs zzgjsVar = new zzgjs();
        zzb = zzgjsVar;
        zzgqm.zzaT(zzgjs.class, zzgjsVar);
    }

    private zzgjs() {
    }

    public static zzgjr zza() {
        return (zzgjr) zzb.zzaA();
    }

    public static zzgjs zzd() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0000\u0003\u0000\u0000\u0001\u000b\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u000b\n", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzgjs();
        }
        zzgjq zzgjqVar = null;
        if (i11 == 4) {
            return new zzgjr(zzgjqVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgpe zze() {
        return this.zzf;
    }

    public final int zzg() {
        int i10 = this.zzd;
        int i11 = 2;
        if (i10 != 0) {
            if (i10 == 2) {
                i11 = 4;
            } else if (i10 == 3) {
                i11 = 5;
            } else if (i10 != 4) {
                i11 = i10 != 5 ? 0 : 7;
            } else {
                i11 = 6;
            }
        }
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }

    public final int zzh() {
        int iZzb = zzgjw.zzb(this.zze);
        if (iZzb == 0) {
            return 1;
        }
        return iZzb;
    }
}
