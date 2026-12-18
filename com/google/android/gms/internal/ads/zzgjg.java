package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgjg extends zzgqm implements zzgrx {
    private static final zzgjg zzb;
    private zzgjj zzd;

    static {
        zzgjg zzgjgVar = new zzgjg();
        zzb = zzgjgVar;
        zzgqm.zzaT(zzgjg.class, zzgjgVar);
    }

    private zzgjg() {
    }

    public static zzgjf zza() {
        return (zzgjf) zzb.zzaA();
    }

    public static zzgjg zzd(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzgjg) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
    }

    public static /* synthetic */ void zzf(zzgjg zzgjgVar, zzgjj zzgjjVar) {
        zzgjjVar.getClass();
        zzgjgVar.zzd = zzgjjVar;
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
            return new zzgjg();
        }
        zzgje zzgjeVar = null;
        if (i11 == 4) {
            return new zzgjf(zzgjeVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgjj zze() {
        zzgjj zzgjjVar = this.zzd;
        return zzgjjVar == null ? zzgjj.zze() : zzgjjVar;
    }
}
