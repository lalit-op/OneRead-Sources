package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaad {
    public static int zza(zzen zzenVar, int i10) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i10 - 2);
            case 6:
                return zzenVar.zzk() + 1;
            case 7:
                return zzenVar.zzo() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i10 - 8);
            default:
                return -1;
        }
    }

    public static long zzb(zzzv zzzvVar, zzaah zzaahVar) throws zzbu, EOFException, InterruptedIOException {
        zzzvVar.zzj();
        zzzk zzzkVar = (zzzk) zzzvVar;
        zzzkVar.zzl(1, false);
        byte[] bArr = new byte[1];
        zzzkVar.zzm(bArr, 0, 1, false);
        int i10 = bArr[0] & 1;
        boolean z10 = 1 == i10;
        zzzkVar.zzl(2, false);
        int i11 = 1 != i10 ? 6 : 7;
        zzen zzenVar = new zzen(i11);
        zzenVar.zzE(zzzy.zza(zzzvVar, zzenVar.zzH(), 0, i11));
        zzzvVar.zzj();
        zzaac zzaacVar = new zzaac();
        if (zzd(zzenVar, zzaahVar, z10, zzaacVar)) {
            return zzaacVar.zza;
        }
        throw zzbu.zza(null, null);
    }

    public static boolean zzc(zzen zzenVar, zzaah zzaahVar, int i10, zzaac zzaacVar) {
        int iZza;
        int iZzc = zzenVar.zzc();
        long jZzs = zzenVar.zzs();
        long j10 = jZzs >>> 16;
        if (j10 != i10) {
            return false;
        }
        boolean z10 = (j10 & 1) == 1;
        long j11 = jZzs >> 12;
        long j12 = jZzs >> 8;
        long j13 = jZzs >> 4;
        long j14 = jZzs >> 1;
        long j15 = jZzs & 1;
        int i11 = (int) (j13 & 15);
        if (i11 <= 7) {
            if (i11 != zzaahVar.zzg - 1) {
                return false;
            }
        } else if (i11 > 10 || zzaahVar.zzg != 2) {
            return false;
        }
        int i12 = (int) (j14 & 7);
        if (!(i12 == 0 || i12 == zzaahVar.zzi) || j15 == 1 || !zzd(zzenVar, zzaahVar, z10, zzaacVar) || (iZza = zza(zzenVar, (int) (j11 & 15))) == -1 || iZza > zzaahVar.zzb) {
            return false;
        }
        int i13 = zzaahVar.zze;
        int i14 = (int) (j12 & 15);
        if (i14 != 0) {
            if (i14 <= 11) {
                if (i14 != zzaahVar.zzf) {
                    return false;
                }
            } else if (i14 == 12) {
                if (zzenVar.zzk() * 1000 != i13) {
                    return false;
                }
            } else {
                if (i14 > 14) {
                    return false;
                }
                int iZzo = zzenVar.zzo();
                if (i14 == 14) {
                    iZzo *= 10;
                }
                if (iZzo != i13) {
                    return false;
                }
            }
        }
        return zzenVar.zzk() == zzew.zzh(zzenVar.zzH(), iZzc, zzenVar.zzc() + (-1), 0);
    }

    private static boolean zzd(zzen zzenVar, zzaah zzaahVar, boolean z10, zzaac zzaacVar) {
        try {
            long jZzu = zzenVar.zzu();
            if (!z10) {
                jZzu *= (long) zzaahVar.zzb;
            }
            zzaacVar.zza = jZzu;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
