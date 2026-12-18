package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzglt extends zzgqm implements zzgrx {
    private static final zzglt zzb;
    private int zzd;
    private zzglw zze;

    static {
        zzglt zzgltVar = new zzglt();
        zzb = zzgltVar;
        zzgqm.zzaT(zzglt.class, zzgltVar);
    }

    private zzglt() {
    }

    public static zzgls zzc() {
        return (zzgls) zzb.zzaA();
    }

    public static zzglt zze(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzglt) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
    }

    public static /* synthetic */ void zzh(zzglt zzgltVar, zzglw zzglwVar) {
        zzglwVar.getClass();
        zzgltVar.zze = zzglwVar;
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
            return new zzglt();
        }
        zzglr zzglrVar = null;
        if (i11 == 4) {
            return new zzgls(zzglrVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzglw zzf() {
        zzglw zzglwVar = this.zze;
        return zzglwVar == null ? zzglw.zzc() : zzglwVar;
    }
}
