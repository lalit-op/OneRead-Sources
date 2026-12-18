package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgjp extends zzgqm implements zzgrx {
    private static final zzgjp zzb;
    private int zzd;
    private zzgjj zze;
    private zzgpe zzf;
    private zzgpe zzg;

    static {
        zzgjp zzgjpVar = new zzgjp();
        zzb = zzgjpVar;
        zzgqm.zzaT(zzgjp.class, zzgjpVar);
    }

    private zzgjp() {
        zzgpe zzgpeVar = zzgpe.zzb;
        this.zzf = zzgpeVar;
        this.zzg = zzgpeVar;
    }

    public static zzgjo zzd() {
        return (zzgjo) zzb.zzaA();
    }

    public static zzgjp zzf() {
        return zzb;
    }

    public static zzgjp zzg(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzgjp) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
    }

    public static /* synthetic */ void zzk(zzgjp zzgjpVar, zzgjj zzgjjVar) {
        zzgjjVar.getClass();
        zzgjpVar.zze = zzgjjVar;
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
            return zzgqm.zzaQ(zzb, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n\u0004\n", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzgjp();
        }
        zzgjn zzgjnVar = null;
        if (i11 == 4) {
            return new zzgjo(zzgjnVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgjj zzc() {
        zzgjj zzgjjVar = this.zze;
        return zzgjjVar == null ? zzgjj.zze() : zzgjjVar;
    }

    public final zzgpe zzh() {
        return this.zzf;
    }

    public final zzgpe zzi() {
        return this.zzg;
    }
}
