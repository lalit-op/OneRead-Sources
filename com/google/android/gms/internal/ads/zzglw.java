package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzglw extends zzgqm implements zzgrx {
    private static final zzglw zzb;
    private String zzd = "";

    static {
        zzglw zzglwVar = new zzglw();
        zzb = zzglwVar;
        zzgqm.zzaT(zzglw.class, zzglwVar);
    }

    private zzglw() {
    }

    public static zzglw zzc() {
        return zzb;
    }

    public static zzglw zzd(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzglw) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zzd"});
        }
        if (i11 == 3) {
            return new zzglw();
        }
        zzglu zzgluVar = null;
        if (i11 == 4) {
            return new zzglv(zzgluVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final String zze() {
        return this.zzd;
    }
}
