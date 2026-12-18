package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzglp extends zzgqm implements zzgrx {
    private static final zzglp zzb;
    private String zzd = "";
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzglp zzglpVar = new zzglp();
        zzb = zzglpVar;
        zzgqm.zzaT(zzglp.class, zzglpVar);
    }

    private zzglp() {
    }

    public static zzglo zza() {
        return (zzglo) zzb.zzaA();
    }

    public static /* synthetic */ void zzd(zzglp zzglpVar, String str) {
        str.getClass();
        zzglpVar.zzd = str;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzglp();
        }
        zzglm zzglmVar = null;
        if (i11 == 4) {
            return new zzglo(zzglmVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
