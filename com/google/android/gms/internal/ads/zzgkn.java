package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgkn extends zzgqm implements zzgrx {
    private static final zzgkn zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zzgkn zzgknVar = new zzgkn();
        zzb = zzgknVar;
        zzgqm.zzaT(zzgkn.class, zzgknVar);
    }

    private zzgkn() {
    }

    public static zzgkm zza() {
        return (zzgkm) zzb.zzaA();
    }

    public static zzgkn zzd() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\f", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzgkn();
        }
        zzgkl zzgklVar = null;
        if (i11 == 4) {
            return new zzgkm(zzgklVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final int zze() {
        int i10 = this.zzf;
        int i11 = 2;
        if (i10 != 0) {
            if (i10 == 1) {
                i11 = 3;
            } else if (i10 != 2) {
                i11 = i10 != 3 ? 0 : 5;
            } else {
                i11 = 4;
            }
        }
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }

    public final int zzf() {
        int i10 = this.zze;
        int i11 = 2;
        if (i10 != 0) {
            if (i10 == 1) {
                i11 = 3;
            } else if (i10 != 2) {
                i11 = i10 != 3 ? 0 : 5;
            } else {
                i11 = 4;
            }
        }
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }

    public final int zzg() {
        int i10 = this.zzd;
        int i11 = 2;
        if (i10 != 0) {
            if (i10 == 1) {
                i11 = 3;
            } else if (i10 == 2) {
                i11 = 4;
            } else if (i10 != 3) {
                i11 = i10 != 4 ? 0 : 6;
            } else {
                i11 = 5;
            }
        }
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }
}
