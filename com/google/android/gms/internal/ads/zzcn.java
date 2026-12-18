package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcn {
    public static final zzcn zza = new zzci();
    private static final String zzc = zzew.zzP(0);
    private static final String zzd = zzew.zzP(1);
    private static final String zze = zzew.zzP(2);
    public static final zzn zzb = new zzn() { // from class: com.google.android.gms.internal.ads.zzch
    };

    public final boolean equals(Object obj) {
        int iZzh;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcn)) {
            return false;
        }
        zzcn zzcnVar = (zzcn) obj;
        if (zzcnVar.zzc() == zzc() && zzcnVar.zzb() == zzb()) {
            zzcm zzcmVar = new zzcm();
            zzck zzckVar = new zzck();
            zzcm zzcmVar2 = new zzcm();
            zzck zzckVar2 = new zzck();
            for (int i10 = 0; i10 < zzc(); i10++) {
                if (!zze(i10, zzcmVar, 0L).equals(zzcnVar.zze(i10, zzcmVar2, 0L))) {
                    return false;
                }
            }
            for (int i11 = 0; i11 < zzb(); i11++) {
                if (!zzd(i11, zzckVar, true).equals(zzcnVar.zzd(i11, zzckVar2, true))) {
                    return false;
                }
            }
            int iZzg = zzg(true);
            if (iZzg == zzcnVar.zzg(true) && (iZzh = zzh(true)) == zzcnVar.zzh(true)) {
                while (iZzg != iZzh) {
                    int iZzj = zzj(iZzg, 0, true);
                    if (iZzj != zzcnVar.zzj(iZzg, 0, true)) {
                        return false;
                    }
                    iZzg = iZzj;
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        zzcm zzcmVar = new zzcm();
        zzck zzckVar = new zzck();
        int iZzc = zzc() + 217;
        int i11 = 0;
        while (true) {
            i10 = iZzc * 31;
            if (i11 >= zzc()) {
                break;
            }
            iZzc = i10 + zze(i11, zzcmVar, 0L).hashCode();
            i11++;
        }
        int iZzb = zzb() + i10;
        for (int i12 = 0; i12 < zzb(); i12++) {
            iZzb = (iZzb * 31) + zzd(i12, zzckVar, true).hashCode();
        }
        int iZzg = zzg(true);
        while (iZzg != -1) {
            iZzb = (iZzb * 31) + iZzg;
            iZzg = zzj(iZzg, 0, true);
        }
        return iZzb;
    }

    public abstract int zza(Object obj);

    public abstract int zzb();

    public abstract int zzc();

    public abstract zzck zzd(int i10, zzck zzckVar, boolean z10);

    public abstract zzcm zze(int i10, zzcm zzcmVar, long j10);

    public abstract Object zzf(int i10);

    public int zzg(boolean z10) {
        return zzo() ? -1 : 0;
    }

    public int zzh(boolean z10) {
        if (zzo()) {
            return -1;
        }
        return zzc() - 1;
    }

    public final int zzi(int i10, zzck zzckVar, zzcm zzcmVar, int i11, boolean z10) {
        int i12 = zzd(i10, zzckVar, false).zzd;
        if (zze(i12, zzcmVar, 0L).zzp != i10) {
            return i10 + 1;
        }
        int iZzj = zzj(i12, i11, z10);
        if (iZzj == -1) {
            return -1;
        }
        return zze(iZzj, zzcmVar, 0L).zzo;
    }

    public int zzj(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == zzh(z10)) {
                return -1;
            }
            return i10 + 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == zzh(z10) ? zzg(z10) : i10 + 1;
        }
        throw new IllegalStateException();
    }

    public int zzk(int i10, int i11, boolean z10) {
        if (i10 == zzg(false)) {
            return -1;
        }
        return i10 - 1;
    }

    public final Pair zzl(zzcm zzcmVar, zzck zzckVar, int i10, long j10) {
        Pair pairZzm = zzm(zzcmVar, zzckVar, i10, j10, 0L);
        pairZzm.getClass();
        return pairZzm;
    }

    public final Pair zzm(zzcm zzcmVar, zzck zzckVar, int i10, long j10, long j11) {
        zzdl.zza(i10, 0, zzc());
        zze(i10, zzcmVar, j11);
        if (j10 == -9223372036854775807L) {
            long j12 = zzcmVar.zzm;
            j10 = 0;
        }
        int i11 = zzcmVar.zzo;
        zzd(i11, zzckVar, false);
        while (i11 < zzcmVar.zzp) {
            long j13 = zzckVar.zzf;
            if (j10 == 0) {
                break;
            }
            int i12 = i11 + 1;
            long j14 = zzd(i12, zzckVar, false).zzf;
            if (j10 < 0) {
                break;
            }
            i11 = i12;
        }
        zzd(i11, zzckVar, true);
        long j15 = zzckVar.zzf;
        long j16 = zzckVar.zze;
        if (j16 != -9223372036854775807L) {
            j10 = Math.min(j10, j16 - 1);
        }
        long jMax = Math.max(0L, j10);
        Object obj = zzckVar.zzc;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public zzck zzn(Object obj, zzck zzckVar) {
        return zzd(zza(obj), zzckVar, true);
    }

    public final boolean zzo() {
        return zzc() == 0;
    }
}
