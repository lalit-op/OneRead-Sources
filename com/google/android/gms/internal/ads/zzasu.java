package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzasu extends zzgqm implements zzgrx {
    private static final zzasu zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private long zzg;
    private long zzh;
    private long zzi;

    static {
        zzasu zzasuVar = new zzasu();
        zzb = zzasuVar;
        zzgqm.zzaT(zzasu.class, zzasuVar);
    }

    private zzasu() {
    }

    public static zzast zze() {
        return (zzast) zzb.zzaA();
    }

    public static zzasu zzg() {
        return zzb;
    }

    public static zzasu zzh(zzgpe zzgpeVar) {
        return (zzasu) zzgqm.zzaE(zzb, zzgpeVar);
    }

    public static zzasu zzi(zzgpe zzgpeVar, zzgpy zzgpyVar) {
        return (zzasu) zzgqm.zzaG(zzb, zzgpeVar, zzgpyVar);
    }

    public static /* synthetic */ void zzl(zzasu zzasuVar, String str) {
        str.getClass();
        zzasuVar.zzd |= 1;
        zzasuVar.zze = str;
    }

    public static /* synthetic */ void zzm(zzasu zzasuVar, long j10) {
        zzasuVar.zzd |= 16;
        zzasuVar.zzi = j10;
    }

    public static /* synthetic */ void zzn(zzasu zzasuVar, String str) {
        str.getClass();
        zzasuVar.zzd |= 2;
        zzasuVar.zzf = str;
    }

    public static /* synthetic */ void zzo(zzasu zzasuVar, long j10) {
        zzasuVar.zzd |= 4;
        zzasuVar.zzg = j10;
    }

    public static /* synthetic */ void zzp(zzasu zzasuVar, long j10) {
        zzasuVar.zzd |= 8;
        zzasuVar.zzh = j10;
    }

    public final long zza() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဃ\u0002\u0004ဃ\u0003\u0005ဃ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzasu();
        }
        zzass zzassVar = null;
        if (i11 == 4) {
            return new zzast(zzassVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final long zzc() {
        return this.zzg;
    }

    public final long zzd() {
        return this.zzi;
    }

    public final String zzj() {
        return this.zzf;
    }

    public final String zzk() {
        return this.zze;
    }
}
