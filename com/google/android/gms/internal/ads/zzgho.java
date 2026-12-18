package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgho extends zzgqm implements zzgrx {
    private static final zzgho zzb;
    private zzghr zzd;
    private int zze;

    static {
        zzgho zzghoVar = new zzgho();
        zzb = zzghoVar;
        zzgqm.zzaT(zzgho.class, zzghoVar);
    }

    private zzgho() {
    }

    public static zzghn zzc() {
        return (zzghn) zzb.zzaA();
    }

    public static zzgho zze() {
        return zzb;
    }

    public static zzgho zzf(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzgho) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
    }

    public static /* synthetic */ void zzh(zzgho zzghoVar, zzghr zzghrVar) {
        zzghrVar.getClass();
        zzghoVar.zzd = zzghrVar;
    }

    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u000b", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new zzgho();
        }
        zzghm zzghmVar = null;
        if (i11 == 4) {
            return new zzghn(zzghmVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzghr zzg() {
        zzghr zzghrVar = this.zzd;
        return zzghrVar == null ? zzghr.zze() : zzghrVar;
    }
}
