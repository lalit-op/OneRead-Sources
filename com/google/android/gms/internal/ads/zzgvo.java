package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgvo extends zzgqm implements zzgrx {
    private static final zzgvo zzb;
    private int zzd;
    private int zze;
    private zzgvb zzg;
    private zzgvf zzh;
    private int zzi;
    private int zzl;
    private byte zzn = 2;
    private String zzf = "";
    private zzgqr zzj = zzgqm.zzaJ();
    private String zzk = "";
    private zzgqv zzm = zzgqm.zzaM();

    static {
        zzgvo zzgvoVar = new zzgvo();
        zzb = zzgvoVar;
        zzgqm.zzaT(zzgvo.class, zzgvoVar);
    }

    private zzgvo() {
    }

    public static zzgvn zzc() {
        return (zzgvn) zzb.zzaA();
    }

    public static /* synthetic */ void zzf(zzgvo zzgvoVar, int i10) {
        zzgvoVar.zzd |= 1;
        zzgvoVar.zze = i10;
    }

    public static /* synthetic */ void zzg(zzgvo zzgvoVar, String str) {
        str.getClass();
        zzgvoVar.zzd |= 2;
        zzgvoVar.zzf = str;
    }

    public static /* synthetic */ void zzh(zzgvo zzgvoVar, zzgvb zzgvbVar) {
        zzgvbVar.getClass();
        zzgvoVar.zzg = zzgvbVar;
        zzgvoVar.zzd |= 4;
    }

    public static /* synthetic */ void zzi(zzgvo zzgvoVar, String str) {
        str.getClass();
        zzgqv zzgqvVar = zzgvoVar.zzm;
        if (!zzgqvVar.zzc()) {
            zzgvoVar.zzm = zzgqm.zzaN(zzgqvVar);
        }
        zzgvoVar.zzm.add(str);
    }

    public static /* synthetic */ void zzj(zzgvo zzgvoVar, int i10) {
        zzgvoVar.zzl = i10 - 1;
        zzgvoVar.zzd |= 64;
    }

    public final int zza() {
        return this.zzm.size();
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzn);
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0002\u0003\u0001ᔄ\u0000\u0002ဈ\u0001\u0003ᐉ\u0002\u0004ᐉ\u0003\u0005င\u0004\u0006\u0016\u0007ဈ\u0005\bဌ\u0006\t\u001a", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", zzgvl.zza, "zzm"});
        }
        if (i11 == 3) {
            return new zzgvo();
        }
        zzgub zzgubVar = null;
        if (i11 == 4) {
            return new zzgvn(zzgubVar);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzn = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final String zze() {
        return this.zzf;
    }
}
