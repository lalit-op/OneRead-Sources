package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzghx extends zzgqm implements zzgrx {
    private static final zzghx zzb;
    private zzgia zzd;
    private int zze;

    static {
        zzghx zzghxVar = new zzghx();
        zzb = zzghxVar;
        zzgqm.zzaT(zzghx.class, zzghxVar);
    }

    private zzghx() {
    }

    public static zzghw zzc() {
        return (zzghw) zzb.zzaA();
    }

    public static zzghx zze(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzghx) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
    }

    public static /* synthetic */ void zzg(zzghx zzghxVar, zzgia zzgiaVar) {
        zzgiaVar.getClass();
        zzghxVar.zzd = zzgiaVar;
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
            return new zzghx();
        }
        zzghv zzghvVar = null;
        if (i11 == 4) {
            return new zzghw(zzghvVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgia zzf() {
        zzgia zzgiaVar = this.zzd;
        return zzgiaVar == null ? zzgia.zze() : zzgiaVar;
    }
}
