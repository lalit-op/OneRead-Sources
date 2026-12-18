package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfes extends zzgqm implements zzgrx {
    private static final zzfes zzb;
    private int zzd;
    private boolean zze;
    private long zzf;
    private int zzg;
    private int zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private int zzo;
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";
    private String zzs = "";
    private String zzt = "";
    private String zzu = "";
    private String zzv = "";
    private String zzw = "";

    static {
        zzfes zzfesVar = new zzfes();
        zzb = zzfesVar;
        zzgqm.zzaT(zzfes.class, zzfesVar);
    }

    private zzfes() {
    }

    public static zzfer zza() {
        return (zzfer) zzb.zzaA();
    }

    public static /* synthetic */ void zzd(zzfes zzfesVar, String str) {
        str.getClass();
        zzfesVar.zzh = str;
    }

    public static /* synthetic */ void zze(zzfes zzfesVar, String str) {
        str.getClass();
        zzfesVar.zzi = str;
    }

    public static /* synthetic */ void zzf(zzfes zzfesVar, String str) {
        str.getClass();
        zzfesVar.zzj = str;
    }

    public static /* synthetic */ void zzj(zzfes zzfesVar, String str) {
        str.getClass();
        zzfesVar.zzp = str;
    }

    public static /* synthetic */ void zzk(zzfes zzfesVar, String str) {
        str.getClass();
        zzfesVar.zzq = str;
    }

    public static /* synthetic */ void zzl(zzfes zzfesVar, String str) {
        str.getClass();
        zzfesVar.zzr = str;
    }

    public static /* synthetic */ void zzo(zzfes zzfesVar, String str) {
        str.getClass();
        zzfesVar.zzt = str;
    }

    public static /* synthetic */ void zzp(zzfes zzfesVar, String str) {
        str.getClass();
        zzfesVar.zzu = str;
    }

    public static /* synthetic */ void zzq(zzfes zzfesVar, String str) {
        str.getClass();
        zzfesVar.zzv = str;
    }

    public static /* synthetic */ void zzr(zzfes zzfesVar, String str) {
        str.getClass();
        zzfesVar.zzw = str;
    }

    public static /* synthetic */ void zzu(zzfes zzfesVar, int i10) {
        if (i10 == 1) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        zzfesVar.zzl = i10 - 2;
    }

    public static /* synthetic */ void zzv(zzfes zzfesVar, int i10) {
        if (i10 == 1) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        zzfesVar.zzo = i10 - 2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0000\u0014\u0000\u0000\u0001\u0014\u0014\u0000\u0000\u0000\u0001\f\u0002\u0007\u0003\u0002\u0004\f\u0005Ȉ\u0006Ȉ\u0007Ȉ\b\u0004\t\f\n\u0004\u000b\u0002\f\f\rȈ\u000eȈ\u000fȈ\u0010Ȉ\u0011Ȉ\u0012Ȉ\u0013Ȉ\u0014Ȉ", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw"});
        }
        if (i11 == 3) {
            return new zzfes();
        }
        zzfeq zzfeqVar = null;
        if (i11 == 4) {
            return new zzfer(zzfeqVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
