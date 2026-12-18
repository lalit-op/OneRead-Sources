package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;

/* JADX INFO: loaded from: classes2.dex */
final class zzgor {
    public static int zza(byte[] bArr, int i10, zzgoq zzgoqVar) {
        int iZzj = zzj(bArr, i10, zzgoqVar);
        int i11 = zzgoqVar.zza;
        if (i11 < 0) {
            throw zzgqy.zzf();
        }
        if (i11 > bArr.length - iZzj) {
            throw zzgqy.zzj();
        }
        if (i11 == 0) {
            zzgoqVar.zzc = zzgpe.zzb;
            return iZzj;
        }
        zzgoqVar.zzc = zzgpe.zzw(bArr, iZzj, i11);
        return iZzj + i11;
    }

    public static int zzb(byte[] bArr, int i10) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    public static int zzc(zzgsp zzgspVar, byte[] bArr, int i10, int i11, int i12, zzgoq zzgoqVar) {
        Object objZze = zzgspVar.zze();
        int iZzn = zzn(objZze, zzgspVar, bArr, i10, i11, i12, zzgoqVar);
        zzgspVar.zzf(objZze);
        zzgoqVar.zzc = objZze;
        return iZzn;
    }

    public static int zzd(zzgsp zzgspVar, byte[] bArr, int i10, int i11, zzgoq zzgoqVar) {
        Object objZze = zzgspVar.zze();
        int iZzo = zzo(objZze, zzgspVar, bArr, i10, i11, zzgoqVar);
        zzgspVar.zzf(objZze);
        zzgoqVar.zzc = objZze;
        return iZzo;
    }

    public static int zze(zzgsp zzgspVar, int i10, byte[] bArr, int i11, int i12, zzgqv zzgqvVar, zzgoq zzgoqVar) {
        int iZzd = zzd(zzgspVar, bArr, i11, i12, zzgoqVar);
        while (true) {
            zzgqvVar.add(zzgoqVar.zzc);
            if (iZzd >= i12) {
                break;
            }
            int iZzj = zzj(bArr, iZzd, zzgoqVar);
            if (i10 != zzgoqVar.zza) {
                break;
            }
            iZzd = zzd(zzgspVar, bArr, iZzj, i12, zzgoqVar);
        }
        return iZzd;
    }

    public static int zzf(byte[] bArr, int i10, zzgqv zzgqvVar, zzgoq zzgoqVar) {
        zzgqn zzgqnVar = (zzgqn) zzgqvVar;
        int iZzj = zzj(bArr, i10, zzgoqVar);
        int i11 = zzgoqVar.zza + iZzj;
        while (iZzj < i11) {
            iZzj = zzj(bArr, iZzj, zzgoqVar);
            zzgqnVar.zzh(zzgoqVar.zza);
        }
        if (iZzj == i11) {
            return iZzj;
        }
        throw zzgqy.zzj();
    }

    public static int zzg(byte[] bArr, int i10, zzgoq zzgoqVar) throws zzgqy {
        int iZzj = zzj(bArr, i10, zzgoqVar);
        int i11 = zzgoqVar.zza;
        if (i11 < 0) {
            throw zzgqy.zzf();
        }
        if (i11 == 0) {
            zzgoqVar.zzc = "";
            return iZzj;
        }
        zzgoqVar.zzc = new String(bArr, iZzj, i11, zzgqw.zzb);
        return iZzj + i11;
    }

    public static int zzh(byte[] bArr, int i10, zzgoq zzgoqVar) throws zzgqy {
        int iZzj = zzj(bArr, i10, zzgoqVar);
        int i11 = zzgoqVar.zza;
        if (i11 < 0) {
            throw zzgqy.zzf();
        }
        if (i11 == 0) {
            zzgoqVar.zzc = "";
            return iZzj;
        }
        zzgoqVar.zzc = zzgtv.zzh(bArr, iZzj, i11);
        return iZzj + i11;
    }

    public static int zzi(int i10, byte[] bArr, int i11, int i12, zzgth zzgthVar, zzgoq zzgoqVar) {
        if ((i10 >>> 3) == 0) {
            throw zzgqy.zzc();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iZzm = zzm(bArr, i11, zzgoqVar);
            zzgthVar.zzj(i10, Long.valueOf(zzgoqVar.zzb));
            return iZzm;
        }
        if (i13 == 1) {
            zzgthVar.zzj(i10, Long.valueOf(zzp(bArr, i11)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iZzj = zzj(bArr, i11, zzgoqVar);
            int i14 = zzgoqVar.zza;
            if (i14 < 0) {
                throw zzgqy.zzf();
            }
            if (i14 > bArr.length - iZzj) {
                throw zzgqy.zzj();
            }
            zzgthVar.zzj(i10, i14 == 0 ? zzgpe.zzb : zzgpe.zzw(bArr, iZzj, i14));
            return iZzj + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw zzgqy.zzc();
            }
            zzgthVar.zzj(i10, Integer.valueOf(zzb(bArr, i11)));
            return i11 + 4;
        }
        int i15 = (i10 & (-8)) | 4;
        zzgth zzgthVarZzf = zzgth.zzf();
        int i16 = 0;
        while (i11 < i12) {
            int iZzj2 = zzj(bArr, i11, zzgoqVar);
            int i17 = zzgoqVar.zza;
            i16 = i17;
            if (i17 == i15) {
                i11 = iZzj2;
                break;
            }
            int iZzi = zzi(i16, bArr, iZzj2, i12, zzgthVarZzf, zzgoqVar);
            i16 = i17;
            i11 = iZzi;
        }
        if (i11 > i12 || i16 != i15) {
            throw zzgqy.zzg();
        }
        zzgthVar.zzj(i10, zzgthVarZzf);
        return i11;
    }

    public static int zzj(byte[] bArr, int i10, zzgoq zzgoqVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return zzk(b10, bArr, i11, zzgoqVar);
        }
        zzgoqVar.zza = b10;
        return i11;
    }

    public static int zzk(int i10, byte[] bArr, int i11, zzgoq zzgoqVar) {
        int i12;
        int i13;
        byte b10 = bArr[i11];
        int i14 = i11 + 1;
        int i15 = i10 & ShapeTypes.VERTICAL_SCROLL;
        if (b10 < 0) {
            int i16 = i15 | ((b10 & 127) << 7);
            int i17 = i14 + 1;
            byte b11 = bArr[i14];
            if (b11 >= 0) {
                i12 = b11 << 14;
            } else {
                i15 = i16 | ((b11 & 127) << 14);
                i14 = i17 + 1;
                byte b12 = bArr[i17];
                if (b12 >= 0) {
                    i13 = b12 << 21;
                } else {
                    i16 = i15 | ((b12 & 127) << 21);
                    i17 = i14 + 1;
                    byte b13 = bArr[i14];
                    if (b13 >= 0) {
                        i12 = b13 << Field.NUMCHARS;
                    } else {
                        int i18 = i16 | ((b13 & 127) << 28);
                        while (true) {
                            int i19 = i17 + 1;
                            if (bArr[i17] >= 0) {
                                zzgoqVar.zza = i18;
                                return i19;
                            }
                            i17 = i19;
                        }
                    }
                }
            }
            zzgoqVar.zza = i16 | i12;
            return i17;
        }
        i13 = b10 << 7;
        zzgoqVar.zza = i15 | i13;
        return i14;
    }

    public static int zzl(int i10, byte[] bArr, int i11, int i12, zzgqv zzgqvVar, zzgoq zzgoqVar) {
        zzgqn zzgqnVar = (zzgqn) zzgqvVar;
        int iZzj = zzj(bArr, i11, zzgoqVar);
        while (true) {
            zzgqnVar.zzh(zzgoqVar.zza);
            if (iZzj >= i12) {
                break;
            }
            int iZzj2 = zzj(bArr, iZzj, zzgoqVar);
            if (i10 != zzgoqVar.zza) {
                break;
            }
            iZzj = zzj(bArr, iZzj2, zzgoqVar);
        }
        return iZzj;
    }

    public static int zzm(byte[] bArr, int i10, zzgoq zzgoqVar) {
        long j10 = bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            zzgoqVar.zzb = j10;
            return i11;
        }
        int i12 = i11 + 1;
        byte b10 = bArr[i11];
        long j11 = (j10 & 127) | (((long) (b10 & 127)) << 7);
        int i13 = 7;
        while (b10 < 0) {
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            i13 += 7;
            j11 |= ((long) (b11 & 127)) << i13;
            i12 = i14;
            b10 = b11;
        }
        zzgoqVar.zzb = j11;
        return i12;
    }

    public static int zzn(Object obj, zzgsp zzgspVar, byte[] bArr, int i10, int i11, int i12, zzgoq zzgoqVar) {
        int iZzc = ((zzgrz) zzgspVar).zzc(obj, bArr, i10, i11, i12, zzgoqVar);
        zzgoqVar.zzc = obj;
        return iZzc;
    }

    public static int zzo(Object obj, zzgsp zzgspVar, byte[] bArr, int i10, int i11, zzgoq zzgoqVar) {
        int iZzk = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iZzk = zzk(i12, bArr, iZzk, zzgoqVar);
            i12 = zzgoqVar.zza;
        }
        int i13 = iZzk;
        if (i12 < 0 || i12 > i11 - i13) {
            throw zzgqy.zzj();
        }
        int i14 = i12 + i13;
        zzgspVar.zzi(obj, bArr, i13, i14, zzgoqVar);
        zzgoqVar.zzc = obj;
        return i14;
    }

    public static long zzp(byte[] bArr, int i10) {
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }
}
