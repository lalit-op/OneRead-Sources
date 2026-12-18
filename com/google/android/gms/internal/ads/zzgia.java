package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgia extends zzgqm implements zzgrx {
    private static final zzgia zzb;
    private int zzd;

    static {
        zzgia zzgiaVar = new zzgia();
        zzb = zzgiaVar;
        zzgqm.zzaT(zzgia.class, zzgiaVar);
    }

    private zzgia() {
    }

    public static zzghz zzc() {
        return (zzghz) zzb.zzaA();
    }

    public static zzgia zze() {
        return zzb;
    }

    public final int zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zzd"});
        }
        if (i11 == 3) {
            return new zzgia();
        }
        zzghy zzghyVar = null;
        if (i11 == 4) {
            return new zzghz(zzghyVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
