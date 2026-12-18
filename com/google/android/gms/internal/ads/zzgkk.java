package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgkk extends zzgqm implements zzgrx {
    private static final zzgkk zzb;
    private zzgkn zzd;

    static {
        zzgkk zzgkkVar = new zzgkk();
        zzb = zzgkkVar;
        zzgqm.zzaT(zzgkk.class, zzgkkVar);
    }

    private zzgkk() {
    }

    public static zzgkj zza() {
        return (zzgkj) zzb.zzaA();
    }

    public static zzgkk zzd(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzgkk) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
    }

    public static /* synthetic */ void zzf(zzgkk zzgkkVar, zzgkn zzgknVar) {
        zzgknVar.getClass();
        zzgkkVar.zzd = zzgknVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"zzd"});
        }
        if (i11 == 3) {
            return new zzgkk();
        }
        zzgki zzgkiVar = null;
        if (i11 == 4) {
            return new zzgkj(zzgkiVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgkn zze() {
        zzgkn zzgknVar = this.zzd;
        return zzgknVar == null ? zzgkn.zzd() : zzgknVar;
    }
}
