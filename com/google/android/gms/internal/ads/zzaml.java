package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaml extends zzgqm implements zzgrx {
    private static final zzaml zzb;
    private int zzd;
    private long zzf;
    private long zzj;
    private long zzk;
    private long zzm;
    private int zzq;
    private String zze = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzl = "";
    private String zzn = "";
    private String zzo = "";
    private zzgqv zzp = zzgqm.zzaM();

    static {
        zzaml zzamlVar = new zzaml();
        zzb = zzamlVar;
        zzgqm.zzaT(zzaml.class, zzamlVar);
    }

    private zzaml() {
    }

    public static zzamh zza() {
        return (zzamh) zzb.zzaA();
    }

    public static /* synthetic */ void zzd(zzaml zzamlVar, long j10) {
        zzamlVar.zzd |= 2;
        zzamlVar.zzf = j10;
    }

    public static /* synthetic */ void zze(zzaml zzamlVar, String str) {
        str.getClass();
        zzamlVar.zzd |= 4;
        zzamlVar.zzg = str;
    }

    public static /* synthetic */ void zzf(zzaml zzamlVar, String str) {
        str.getClass();
        zzamlVar.zzd |= 8;
        zzamlVar.zzh = str;
    }

    public static /* synthetic */ void zzg(zzaml zzamlVar, String str) {
        zzamlVar.zzd |= 16;
        zzamlVar.zzi = str;
    }

    public static /* synthetic */ void zzh(zzaml zzamlVar, String str) {
        zzamlVar.zzd |= 1024;
        zzamlVar.zzo = str;
    }

    public static /* synthetic */ void zzi(zzaml zzamlVar, String str) {
        str.getClass();
        zzamlVar.zzd |= 1;
        zzamlVar.zze = str;
    }

    public static /* synthetic */ void zzj(zzaml zzamlVar, int i10) {
        zzamlVar.zzq = i10 - 1;
        zzamlVar.zzd |= 2048;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဈ\u0007\tဂ\b\nဈ\t\u000bဈ\n\f\u001b\rဌ\u000b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", zzamj.class, "zzq", zzamk.zza});
        }
        if (i11 == 3) {
            return new zzaml();
        }
        zzamg zzamgVar = null;
        if (i11 == 4) {
            return new zzamh(zzamgVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
