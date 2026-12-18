package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgig extends zzgqm implements zzgrx {
    private static final zzgig zzb;
    private int zzd;
    private int zze;

    static {
        zzgig zzgigVar = new zzgig();
        zzb = zzgigVar;
        zzgqm.zzaT(zzgig.class, zzgigVar);
    }

    private zzgig() {
    }

    public static zzgif zzc() {
        return (zzgif) zzb.zzaA();
    }

    public static zzgig zze(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzgig) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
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
            return zzgqm.zzaQ(zzb, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\u000b\u0003\u000b", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new zzgig();
        }
        zzgie zzgieVar = null;
        if (i11 == 4) {
            return new zzgif(zzgieVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
