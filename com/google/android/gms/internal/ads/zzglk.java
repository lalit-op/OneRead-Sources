package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzglk extends zzgqm implements zzgrx {
    private static final zzglk zzb;
    private zzgky zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzglk zzglkVar = new zzglk();
        zzb = zzglkVar;
        zzgqm.zzaT(zzglk.class, zzglkVar);
    }

    private zzglk() {
    }

    public static zzglj zzd() {
        return (zzglj) zzb.zzaA();
    }

    public static /* synthetic */ void zzg(zzglk zzglkVar, zzgky zzgkyVar) {
        zzgkyVar.getClass();
        zzglkVar.zzd = zzgkyVar;
    }

    public final int zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzglk();
        }
        zzglh zzglhVar = null;
        if (i11 == 4) {
            return new zzglj(zzglhVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgky zzc() {
        zzgky zzgkyVar = this.zzd;
        return zzgkyVar == null ? zzgky.zze() : zzgkyVar;
    }

    public final zzgme zzf() {
        zzgme zzgmeVarZzb = zzgme.zzb(this.zzg);
        return zzgmeVarZzb == null ? zzgme.UNRECOGNIZED : zzgmeVarZzb;
    }

    public final boolean zzj() {
        return this.zzd != null;
    }

    public final int zzk() {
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
}
