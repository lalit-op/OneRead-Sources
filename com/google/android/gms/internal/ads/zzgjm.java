package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgjm extends zzgqm implements zzgrx {
    private static final zzgjm zzb;
    private int zzd;
    private zzgjp zze;
    private zzgpe zzf = zzgpe.zzb;

    static {
        zzgjm zzgjmVar = new zzgjm();
        zzb = zzgjmVar;
        zzgqm.zzaT(zzgjm.class, zzgjmVar);
    }

    private zzgjm() {
    }

    public static zzgjl zzc() {
        return (zzgjl) zzb.zzaA();
    }

    public static zzgjm zze(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzgjm) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
    }

    public static /* synthetic */ void zzi(zzgjm zzgjmVar, zzgjp zzgjpVar) {
        zzgjpVar.getClass();
        zzgjmVar.zze = zzgjpVar;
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
            return zzgqm.zzaQ(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzgjm();
        }
        zzgjk zzgjkVar = null;
        if (i11 == 4) {
            return new zzgjl(zzgjkVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgjp zzf() {
        zzgjp zzgjpVar = this.zze;
        return zzgjpVar == null ? zzgjp.zzf() : zzgjpVar;
    }

    public final zzgpe zzg() {
        return this.zzf;
    }
}
