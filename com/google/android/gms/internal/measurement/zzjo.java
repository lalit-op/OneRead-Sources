package com.google.android.gms.internal.measurement;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;

/* JADX INFO: loaded from: classes2.dex */
final class zzjo {
    public static int zza(byte[] bArr, int i10, zzjn zzjnVar) {
        int iZzj = zzj(bArr, i10, zzjnVar);
        int i11 = zzjnVar.zza;
        if (i11 < 0) {
            throw zzll.zzd();
        }
        if (i11 > bArr.length - iZzj) {
            throw zzll.zzf();
        }
        if (i11 == 0) {
            zzjnVar.zzc = zzka.zzb;
            return iZzj;
        }
        zzjnVar.zzc = zzka.zzl(bArr, iZzj, i11);
        return iZzj + i11;
    }

    public static int zzb(byte[] bArr, int i10) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    public static int zzc(zzmt zzmtVar, byte[] bArr, int i10, int i11, int i12, zzjn zzjnVar) {
        Object objZze = zzmtVar.zze();
        int iZzn = zzn(objZze, zzmtVar, bArr, i10, i11, i12, zzjnVar);
        zzmtVar.zzf(objZze);
        zzjnVar.zzc = objZze;
        return iZzn;
    }

    public static int zzd(zzmt zzmtVar, byte[] bArr, int i10, int i11, zzjn zzjnVar) {
        Object objZze = zzmtVar.zze();
        int iZzo = zzo(objZze, zzmtVar, bArr, i10, i11, zzjnVar);
        zzmtVar.zzf(objZze);
        zzjnVar.zzc = objZze;
        return iZzo;
    }

    public static int zze(zzmt zzmtVar, int i10, byte[] bArr, int i11, int i12, zzli zzliVar, zzjn zzjnVar) {
        int iZzd = zzd(zzmtVar, bArr, i11, i12, zzjnVar);
        while (true) {
            zzliVar.add(zzjnVar.zzc);
            if (iZzd >= i12) {
                break;
            }
            int iZzj = zzj(bArr, iZzd, zzjnVar);
            if (i10 != zzjnVar.zza) {
                break;
            }
            iZzd = zzd(zzmtVar, bArr, iZzj, i12, zzjnVar);
        }
        return iZzd;
    }

    public static int zzf(byte[] bArr, int i10, zzli zzliVar, zzjn zzjnVar) {
        zzlc zzlcVar = (zzlc) zzliVar;
        int iZzj = zzj(bArr, i10, zzjnVar);
        int i11 = zzjnVar.zza + iZzj;
        while (iZzj < i11) {
            iZzj = zzj(bArr, iZzj, zzjnVar);
            zzlcVar.zzh(zzjnVar.zza);
        }
        if (iZzj == i11) {
            return iZzj;
        }
        throw zzll.zzf();
    }

    public static int zzg(byte[] bArr, int i10, zzjn zzjnVar) throws zzll {
        int iZzj = zzj(bArr, i10, zzjnVar);
        int i11 = zzjnVar.zza;
        if (i11 < 0) {
            throw zzll.zzd();
        }
        if (i11 == 0) {
            zzjnVar.zzc = "";
            return iZzj;
        }
        zzjnVar.zzc = new String(bArr, iZzj, i11, zzlj.zzb);
        return iZzj + i11;
    }

    public static int zzh(byte[] bArr, int i10, zzjn zzjnVar) throws zzll {
        int iZzj = zzj(bArr, i10, zzjnVar);
        int i11 = zzjnVar.zza;
        if (i11 < 0) {
            throw zzll.zzd();
        }
        if (i11 == 0) {
            zzjnVar.zzc = "";
            return iZzj;
        }
        int i12 = zznz.zza;
        int length = bArr.length;
        if ((((length - iZzj) - i11) | iZzj | i11) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iZzj), Integer.valueOf(i11)));
        }
        int i13 = iZzj + i11;
        char[] cArr = new char[i11];
        int i14 = 0;
        while (iZzj < i13) {
            byte b10 = bArr[iZzj];
            if (!zznv.zzd(b10)) {
                break;
            }
            iZzj++;
            cArr[i14] = (char) b10;
            i14++;
        }
        while (iZzj < i13) {
            int i15 = iZzj + 1;
            byte b11 = bArr[iZzj];
            if (zznv.zzd(b11)) {
                int i16 = i14 + 1;
                cArr[i14] = (char) b11;
                iZzj = i15;
                while (true) {
                    i14 = i16;
                    if (iZzj >= i13) {
                        break;
                    }
                    byte b12 = bArr[iZzj];
                    if (!zznv.zzd(b12)) {
                        break;
                    }
                    iZzj++;
                    i16 = i14 + 1;
                    cArr[i14] = (char) b12;
                }
            } else if (b11 < -32) {
                if (i15 >= i13) {
                    throw zzll.zzc();
                }
                zznv.zzc(b11, bArr[i15], cArr, i14);
                iZzj = i15 + 1;
                i14++;
            } else if (b11 < -16) {
                if (i15 >= i13 - 1) {
                    throw zzll.zzc();
                }
                int i17 = i15 + 1;
                zznv.zzb(b11, bArr[i15], bArr[i17], cArr, i14);
                iZzj = i17 + 1;
                i14++;
            } else {
                if (i15 >= i13 - 2) {
                    throw zzll.zzc();
                }
                int i18 = i15 + 1;
                byte b13 = bArr[i15];
                int i19 = i18 + 1;
                zznv.zza(b11, b13, bArr[i18], bArr[i19], cArr, i14);
                i14 += 2;
                iZzj = i19 + 1;
            }
        }
        zzjnVar.zzc = new String(cArr, 0, i14);
        return i13;
    }

    public static int zzi(int i10, byte[] bArr, int i11, int i12, zznl zznlVar, zzjn zzjnVar) {
        if ((i10 >>> 3) == 0) {
            throw zzll.zzb();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iZzm = zzm(bArr, i11, zzjnVar);
            zznlVar.zzj(i10, Long.valueOf(zzjnVar.zzb));
            return iZzm;
        }
        if (i13 == 1) {
            zznlVar.zzj(i10, Long.valueOf(zzp(bArr, i11)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iZzj = zzj(bArr, i11, zzjnVar);
            int i14 = zzjnVar.zza;
            if (i14 < 0) {
                throw zzll.zzd();
            }
            if (i14 > bArr.length - iZzj) {
                throw zzll.zzf();
            }
            zznlVar.zzj(i10, i14 == 0 ? zzka.zzb : zzka.zzl(bArr, iZzj, i14));
            return iZzj + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw zzll.zzb();
            }
            zznlVar.zzj(i10, Integer.valueOf(zzb(bArr, i11)));
            return i11 + 4;
        }
        int i15 = (i10 & (-8)) | 4;
        zznl zznlVarZzf = zznl.zzf();
        int i16 = 0;
        while (i11 < i12) {
            int iZzj2 = zzj(bArr, i11, zzjnVar);
            int i17 = zzjnVar.zza;
            i16 = i17;
            if (i17 == i15) {
                i11 = iZzj2;
                break;
            }
            int iZzi = zzi(i16, bArr, iZzj2, i12, zznlVarZzf, zzjnVar);
            i16 = i17;
            i11 = iZzi;
        }
        if (i11 > i12 || i16 != i15) {
            throw zzll.zze();
        }
        zznlVar.zzj(i10, zznlVarZzf);
        return i11;
    }

    public static int zzj(byte[] bArr, int i10, zzjn zzjnVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return zzk(b10, bArr, i11, zzjnVar);
        }
        zzjnVar.zza = b10;
        return i11;
    }

    public static int zzk(int i10, byte[] bArr, int i11, zzjn zzjnVar) {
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
                                zzjnVar.zza = i18;
                                return i19;
                            }
                            i17 = i19;
                        }
                    }
                }
            }
            zzjnVar.zza = i16 | i12;
            return i17;
        }
        i13 = b10 << 7;
        zzjnVar.zza = i15 | i13;
        return i14;
    }

    public static int zzl(int i10, byte[] bArr, int i11, int i12, zzli zzliVar, zzjn zzjnVar) {
        zzlc zzlcVar = (zzlc) zzliVar;
        int iZzj = zzj(bArr, i11, zzjnVar);
        while (true) {
            zzlcVar.zzh(zzjnVar.zza);
            if (iZzj >= i12) {
                break;
            }
            int iZzj2 = zzj(bArr, iZzj, zzjnVar);
            if (i10 != zzjnVar.zza) {
                break;
            }
            iZzj = zzj(bArr, iZzj2, zzjnVar);
        }
        return iZzj;
    }

    public static int zzm(byte[] bArr, int i10, zzjn zzjnVar) {
        long j10 = bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            zzjnVar.zzb = j10;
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
        zzjnVar.zzb = j11;
        return i12;
    }

    public static int zzn(Object obj, zzmt zzmtVar, byte[] bArr, int i10, int i11, int i12, zzjn zzjnVar) {
        int iZzc = ((zzml) zzmtVar).zzc(obj, bArr, i10, i11, i12, zzjnVar);
        zzjnVar.zzc = obj;
        return iZzc;
    }

    public static int zzo(Object obj, zzmt zzmtVar, byte[] bArr, int i10, int i11, zzjn zzjnVar) {
        int iZzk = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iZzk = zzk(i12, bArr, iZzk, zzjnVar);
            i12 = zzjnVar.zza;
        }
        int i13 = iZzk;
        if (i12 < 0 || i12 > i11 - i13) {
            throw zzll.zzf();
        }
        int i14 = i12 + i13;
        zzmtVar.zzh(obj, bArr, i13, i14, zzjnVar);
        zzjnVar.zzc = obj;
        return i14;
    }

    public static long zzp(byte[] bArr, int i10) {
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }
}
