package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzayi extends zzgqm implements zzgrx {
    private static final zzayi zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zzayi zzayiVar = new zzayi();
        zzb = zzayiVar;
        zzgqm.zzaT(zzayi.class, zzayiVar);
    }

    private zzayi() {
    }

    public static zzayb zza() {
        return (zzayb) zzb.zzaA();
    }

    public static zzayi zzd() {
        return zzb;
    }

    public static /* synthetic */ void zzi(zzayi zzayiVar, int i10) {
        zzayiVar.zze = i10 - 1;
        zzayiVar.zzd |= 1;
    }

    public static /* synthetic */ void zzj(zzayi zzayiVar, int i10) {
        zzayiVar.zzf = i10 - 1;
        zzayiVar.zzd |= 2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001", new Object[]{"zzd", "zze", zzayg.zza, "zzf", zzayd.zza});
        }
        if (i11 == 3) {
            return new zzayi();
        }
        zzawl zzawlVar = null;
        if (i11 == 4) {
            return new zzayb(zzawlVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final boolean zze() {
        return (this.zzd & 2) != 0;
    }

    public final boolean zzf() {
        return (this.zzd & 1) != 0;
    }

    public final int zzg() {
        int iZza = zzaye.zza(this.zzf);
        if (iZza == 0) {
            return 1;
        }
        return iZza;
    }

    public final int zzh() {
        int iZza = zzayh.zza(this.zze);
        if (iZza == 0) {
            return 1;
        }
        return iZza;
    }
}
