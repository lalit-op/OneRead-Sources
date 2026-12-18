package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaak {
    public final List zza;
    public final int zzb;
    public final float zzc;
    public final String zzd;

    private zzaak(List list, int i10, int i11, int i12, float f10, String str) {
        this.zza = list;
        this.zzb = i10;
        this.zzc = f10;
        this.zzd = str;
    }

    /* JADX WARN: Code duplicated, block: B:174:0x0367  */
    /* JADX WARN: Code duplicated, block: B:54:0x011c  */
    /* JADX WARN: Code duplicated, block: B:55:0x011e  */
    public static zzaak zza(zzen zzenVar) throws zzbu {
        int i10;
        int i11;
        byte[] bArr;
        int i12;
        int i13;
        float f10;
        int i14;
        int i15;
        int i16;
        int i17;
        zzen zzenVar2 = zzenVar;
        try {
            zzenVar2.zzG(21);
            int iZzk = zzenVar.zzk() & 3;
            int iZzk2 = zzenVar.zzk();
            int iZzc = zzenVar.zzc();
            int i18 = 0;
            int i19 = 0;
            for (int i20 = 0; i20 < iZzk2; i20++) {
                zzenVar2.zzG(1);
                int iZzo = zzenVar.zzo();
                for (int i21 = 0; i21 < iZzo; i21++) {
                    int iZzo2 = zzenVar.zzo();
                    i19 += iZzo2 + 4;
                    zzenVar2.zzG(iZzo2);
                }
            }
            zzenVar2.zzF(iZzc);
            byte[] bArr2 = new byte[i19];
            String strZzb = null;
            int i22 = 0;
            int i23 = 0;
            int i24 = -1;
            int i25 = -1;
            float f11 = 1.0f;
            while (i22 < iZzk2) {
                int iZzk3 = zzenVar.zzk() & 63;
                int iZzo3 = zzenVar.zzo();
                int i26 = 0;
                while (i26 < iZzo3) {
                    int iZzo4 = zzenVar.zzo();
                    System.arraycopy(zzaar.zza, i18, bArr2, i23, 4);
                    int i27 = i23 + 4;
                    System.arraycopy(zzenVar.zzH(), zzenVar.zzc(), bArr2, i27, iZzo4);
                    if (iZzk3 == 33 && i26 == 0) {
                        zzaat zzaatVar = new zzaat(bArr2, i27 + 2, i27 + iZzo4);
                        zzaatVar.zze(4);
                        int iZza = zzaatVar.zza(3);
                        zzaatVar.zzd();
                        int iZza2 = zzaatVar.zza(2);
                        boolean zZzf = zzaatVar.zzf();
                        int iZza3 = zzaatVar.zza(5);
                        int i28 = 0;
                        for (int i29 = 0; i29 < 32; i29++) {
                            if (zzaatVar.zzf()) {
                                i28 |= 1 << i29;
                            }
                        }
                        int[] iArr = new int[6];
                        for (int i30 = 0; i30 < 6; i30++) {
                            iArr[i30] = zzaatVar.zza(8);
                        }
                        int iZza4 = zzaatVar.zza(8);
                        int i31 = 0;
                        for (int i32 = 0; i32 < iZza; i32++) {
                            if (zzaatVar.zzf()) {
                                i31 += 89;
                            }
                            if (zzaatVar.zzf()) {
                                i31 += 8;
                            }
                        }
                        zzaatVar.zze(i31);
                        if (iZza > 0) {
                            int i33 = 8 - iZza;
                            zzaatVar.zze(i33 + i33);
                        }
                        zzaatVar.zzc();
                        int iZzc2 = zzaatVar.zzc();
                        if (iZzc2 == 3) {
                            zzaatVar.zzd();
                            iZzc2 = 3;
                        }
                        int iZzc3 = zzaatVar.zzc();
                        int iZzc4 = zzaatVar.zzc();
                        if (zzaatVar.zzf()) {
                            int iZzc5 = zzaatVar.zzc();
                            int iZzc6 = zzaatVar.zzc();
                            int iZzc7 = zzaatVar.zzc();
                            int iZzc8 = zzaatVar.zzc();
                            if (iZzc2 != 1) {
                                i11 = iZzk2;
                                i15 = 1;
                                if (iZzc2 == 2) {
                                    iZzc2 = 2;
                                } else {
                                    i16 = 1;
                                }
                                if (iZzc2 == i15) {
                                    i17 = 2;
                                } else {
                                    i17 = 1;
                                }
                                iZzc3 -= (iZzc5 + iZzc6) * i16;
                                iZzc4 -= (iZzc7 + iZzc8) * i17;
                            } else {
                                i11 = iZzk2;
                                i15 = 1;
                            }
                            i16 = 2;
                            if (iZzc2 == i15) {
                                i17 = 2;
                            } else {
                                i17 = 1;
                            }
                            iZzc3 -= (iZzc5 + iZzc6) * i16;
                            iZzc4 -= (iZzc7 + iZzc8) * i17;
                        } else {
                            i11 = iZzk2;
                        }
                        zzaatVar.zzc();
                        zzaatVar.zzc();
                        int iZzc9 = zzaatVar.zzc();
                        for (int i34 = true != zzaatVar.zzf() ? iZza : 0; i34 <= iZza; i34++) {
                            zzaatVar.zzc();
                            zzaatVar.zzc();
                            zzaatVar.zzc();
                        }
                        zzaatVar.zzc();
                        zzaatVar.zzc();
                        zzaatVar.zzc();
                        zzaatVar.zzc();
                        zzaatVar.zzc();
                        zzaatVar.zzc();
                        if (zzaatVar.zzf() && zzaatVar.zzf()) {
                            int i35 = 0;
                            while (i35 < 4) {
                                int i36 = 0;
                                while (i36 < 6) {
                                    if (zzaatVar.zzf()) {
                                        int iMin = Math.min(64, 1 << ((i35 + i35) + 4));
                                        if (i35 > 1) {
                                            zzaatVar.zzb();
                                        }
                                        for (int i37 = 0; i37 < iMin; i37++) {
                                            zzaatVar.zzb();
                                        }
                                    } else {
                                        zzaatVar.zzc();
                                    }
                                    i36 += i35 == 3 ? 3 : 1;
                                    iZzc3 = iZzc3;
                                }
                                i35++;
                                iZzc3 = iZzc3;
                            }
                        }
                        int i38 = iZzc3;
                        zzaatVar.zze(2);
                        if (zzaatVar.zzf()) {
                            zzaatVar.zze(8);
                            zzaatVar.zzc();
                            zzaatVar.zzc();
                            zzaatVar.zzd();
                        }
                        int iZzc10 = zzaatVar.zzc();
                        int i39 = 0;
                        int[] iArr2 = new int[0];
                        int[] iArrCopyOf = new int[0];
                        int i40 = -1;
                        int i41 = -1;
                        while (i39 < iZzc10) {
                            if (i39 == 0 || !zzaatVar.zzf()) {
                                int iZzc11 = zzaatVar.zzc();
                                int iZzc12 = zzaatVar.zzc();
                                int[] iArr3 = new int[iZzc11];
                                for (int i42 = 0; i42 < iZzc11; i42++) {
                                    iArr3[i42] = zzaatVar.zzc() + 1;
                                    zzaatVar.zzd();
                                }
                                int[] iArr4 = new int[iZzc12];
                                for (int i43 = 0; i43 < iZzc12; i43++) {
                                    iArr4[i43] = zzaatVar.zzc() + 1;
                                    zzaatVar.zzd();
                                }
                                i40 = iZzc11;
                                i41 = iZzc12;
                                iArr2 = iArr3;
                                iArrCopyOf = iArr4;
                            } else {
                                int i44 = i40 + i41;
                                boolean zZzf2 = zzaatVar.zzf();
                                int iZzc13 = zzaatVar.zzc() + 1;
                                int i45 = 1 - ((zZzf2 ? 1 : 0) + (zZzf2 ? 1 : 0));
                                int i46 = i44 + 1;
                                boolean[] zArr = new boolean[i46];
                                for (int i47 = 0; i47 <= i44; i47++) {
                                    if (zzaatVar.zzf()) {
                                        zArr[i47] = true;
                                    } else {
                                        zArr[i47] = zzaatVar.zzf();
                                    }
                                }
                                int i48 = i41 - 1;
                                int[] iArr5 = new int[i46];
                                int[] iArr6 = new int[i46];
                                int i49 = 0;
                                while (true) {
                                    i14 = i45 * iZzc13;
                                    if (i48 < 0) {
                                        break;
                                    }
                                    int i50 = iArrCopyOf[i48] + i14;
                                    if (i50 < 0 && zArr[i40 + i48]) {
                                        iArr5[i49] = i50;
                                        i49++;
                                    }
                                    i48--;
                                }
                                if (i14 < 0 && zArr[i44]) {
                                    iArr5[i49] = i14;
                                    i49++;
                                }
                                int i51 = i49;
                                for (int i52 = 0; i52 < i40; i52++) {
                                    int i53 = iArr2[i52] + i14;
                                    if (i53 < 0 && zArr[i52]) {
                                        iArr5[i51] = i53;
                                        i51++;
                                    }
                                }
                                int[] iArrCopyOf2 = Arrays.copyOf(iArr5, i51);
                                int i54 = 0;
                                for (int i55 = i40 - 1; i55 >= 0; i55--) {
                                    int i56 = iArr2[i55] + i14;
                                    if (i56 > 0 && zArr[i55]) {
                                        iArr6[i54] = i56;
                                        i54++;
                                    }
                                }
                                if (i14 > 0 && zArr[i44]) {
                                    iArr6[i54] = i14;
                                    i54++;
                                }
                                int i57 = i54;
                                for (int i58 = 0; i58 < i41; i58++) {
                                    int i59 = iArrCopyOf[i58] + i14;
                                    if (i59 > 0 && zArr[i40 + i58]) {
                                        iArr6[i57] = i59;
                                        i57++;
                                    }
                                }
                                iArr2 = iArrCopyOf2;
                                iArrCopyOf = Arrays.copyOf(iArr6, i57);
                                i41 = i57;
                                i40 = i51;
                            }
                            i39++;
                            iZzc10 = iZzc10;
                            i22 = i22;
                            iZzk = iZzk;
                            bArr2 = bArr2;
                            i19 = i19;
                        }
                        i10 = iZzk;
                        bArr = bArr2;
                        i12 = i19;
                        i13 = i22;
                        if (zzaatVar.zzf()) {
                            for (int i60 = 0; i60 < zzaatVar.zzc(); i60++) {
                                zzaatVar.zze(iZzc9 + 5);
                            }
                        }
                        zzaatVar.zze(2);
                        if (zzaatVar.zzf()) {
                            if (zzaatVar.zzf()) {
                                int iZza5 = zzaatVar.zza(8);
                                if (iZza5 == 255) {
                                    int iZza6 = zzaatVar.zza(16);
                                    int iZza7 = zzaatVar.zza(16);
                                    if (iZza6 == 0 || iZza7 == 0) {
                                        f10 = 1.0f;
                                    } else {
                                        f10 = iZza6 / iZza7;
                                    }
                                } else if (iZza5 < 17) {
                                    f10 = zzaar.zzb[iZza5];
                                } else {
                                    zzee.zze("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iZza5);
                                    f10 = 1.0f;
                                }
                            } else {
                                f10 = 1.0f;
                            }
                            if (zzaatVar.zzf()) {
                                zzaatVar.zzd();
                            }
                            if (zzaatVar.zzf()) {
                                zzaatVar.zze(4);
                                if (zzaatVar.zzf()) {
                                    zzaatVar.zze(24);
                                }
                            }
                            if (zzaatVar.zzf()) {
                                zzaatVar.zzc();
                                zzaatVar.zzc();
                            }
                            zzaatVar.zzd();
                            if (zzaatVar.zzf()) {
                                iZzc4 += iZzc4;
                            }
                        } else {
                            f10 = 1.0f;
                        }
                        strZzb = zzdn.zzb(iZza2, zZzf, iZza3, i28, iArr, iZza4);
                        f11 = f10;
                        i25 = iZzc4;
                        i24 = i38;
                        i26 = 0;
                    } else {
                        i10 = iZzk;
                        i11 = iZzk2;
                        bArr = bArr2;
                        i12 = i19;
                        i13 = i22;
                    }
                    i23 = i27 + iZzo4;
                    zzenVar.zzG(iZzo4);
                    i26++;
                    zzenVar2 = zzenVar;
                    iZzk3 = iZzk3;
                    iZzo3 = iZzo3;
                    i22 = i13;
                    iZzk2 = i11;
                    iZzk = i10;
                    bArr2 = bArr;
                    i19 = i12;
                    i18 = 0;
                }
                i22++;
                zzenVar2 = zzenVar2;
                iZzk = iZzk;
                i18 = 0;
            }
            return new zzaak(i19 == 0 ? Collections.emptyList() : Collections.singletonList(bArr2), iZzk + 1, i24, i25, f11, strZzb);
        } catch (ArrayIndexOutOfBoundsException e4) {
            throw zzbu.zza("Error parsing HEVC config", e4);
        }
    }
}
