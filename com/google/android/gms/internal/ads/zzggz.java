package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzggz extends zzgqm implements zzgrx {
    private static final zzggz zzb;
    private int zzd;
    private zzghc zze;

    static {
        zzggz zzggzVar = new zzggz();
        zzb = zzggzVar;
        zzgqm.zzaT(zzggz.class, zzggzVar);
    }

    private zzggz() {
    }

    public static zzggy zzc() {
        return (zzggy) zzb.zzaA();
    }

    public static zzggz zze(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzggz) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
    }

    public static /* synthetic */ void zzh(zzggz zzggzVar, zzghc zzghcVar) {
        zzghcVar.getClass();
        zzggzVar.zze = zzghcVar;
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
            return zzgqm.zzaQ(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new zzggz();
        }
        zzggx zzggxVar = null;
        if (i11 == 4) {
            return new zzggy(zzggxVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzghc zzf() {
        zzghc zzghcVar = this.zze;
        return zzghcVar == null ? zzghc.zze() : zzghcVar;
    }
}
