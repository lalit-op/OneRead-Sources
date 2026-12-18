package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzagf {
    private static final int[] zza = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    public static boolean zza(zzzv zzzvVar) {
        return zzc(zzzvVar, true, false);
    }

    public static boolean zzb(zzzv zzzvVar, boolean z10) {
        return zzc(zzzvVar, false, false);
    }

    private static boolean zzc(zzzv zzzvVar, boolean z10, boolean z11) {
        boolean z12;
        long jZzr;
        int i10;
        long jZzd = zzzvVar.zzd();
        long j10 = 4096;
        long j11 = -1;
        if (jZzd != -1 && jZzd <= 4096) {
            j10 = jZzd;
        }
        zzen zzenVar = new zzen(64);
        int i11 = (int) j10;
        int i12 = 0;
        boolean z13 = false;
        while (true) {
            if (i12 < i11) {
                zzenVar.zzC(8);
                if (zzzvVar.zzm(zzenVar.zzH(), 0, 8, true)) {
                    long jZzs = zzenVar.zzs();
                    int iZze = zzenVar.zze();
                    if (jZzs == 1) {
                        zzzvVar.zzh(zzenVar.zzH(), 8, 8);
                        i10 = 16;
                        zzenVar.zzE(16);
                        jZzr = zzenVar.zzr();
                    } else {
                        if (jZzs == 0) {
                            long jZzd2 = zzzvVar.zzd();
                            if (jZzd2 != j11) {
                                jZzs = (jZzd2 - zzzvVar.zze()) + 8;
                            }
                        }
                        jZzr = jZzs;
                        i10 = 8;
                    }
                    long j12 = i10;
                    if (jZzr < j12) {
                        return false;
                    }
                    i12 += i10;
                    if (iZze == 1836019574) {
                        i11 += (int) jZzr;
                        if (jZzd != -1 && i11 > jZzd) {
                            i11 = (int) jZzd;
                        }
                    } else {
                        if (iZze == 1836019558 || iZze == 1836475768) {
                            z12 = true;
                            return !z13 && z10 == z12;
                        }
                        long j13 = jZzd;
                        if ((((long) i12) + jZzr) - j12 < i11) {
                            int i13 = (int) (jZzr - j12);
                            i12 += i13;
                            if (iZze == 1718909296) {
                                if (i13 < 8) {
                                    return false;
                                }
                                zzenVar.zzC(i13);
                                zzzvVar.zzh(zzenVar.zzH(), 0, i13);
                                int i14 = i13 >> 2;
                                for (int i15 = 0; i15 < i14; i15++) {
                                    if (i15 != 1) {
                                        int iZze2 = zzenVar.zze();
                                        if ((iZze2 >>> 8) != 3368816) {
                                            if (iZze2 == 1751476579) {
                                                iZze2 = 1751476579;
                                            }
                                            int[] iArr = zza;
                                            int i16 = 0;
                                            while (true) {
                                                if (i16 >= 29) {
                                                    continue;
                                                } else if (iArr[i16] != iZze2) {
                                                    i16++;
                                                }
                                            }
                                        }
                                        z13 = true;
                                        break;
                                    }
                                    zzenVar.zzG(4);
                                }
                                if (!z13) {
                                    return false;
                                }
                            } else if (i13 != 0) {
                                zzzvVar.zzg(i13);
                            }
                            jZzd = j13;
                        }
                    }
                    j11 = -1;
                }
            }
            z12 = false;
            if (z13) {
            }
        }
    }
}
