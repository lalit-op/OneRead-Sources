package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaar {
    public static final byte[] zza = {0, 0, 0, 1};
    public static final float[] zzb = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object zzc = new Object();
    private static int[] zzd = new int[10];

    public static int zza(byte[] bArr, int i10, int i11, boolean[] zArr) {
        int i12 = i11 - i10;
        zzdl.zzf(i12 >= 0);
        if (i12 == 0) {
            return i11;
        }
        if (zArr[0]) {
            zze(zArr);
            return i10 - 3;
        }
        if (i12 > 1 && zArr[1] && bArr[i10] == 1) {
            zze(zArr);
            return i10 - 2;
        }
        if (i12 > 2 && zArr[2] && bArr[i10] == 0 && bArr[i10 + 1] == 1) {
            zze(zArr);
            return i10 - 1;
        }
        int i13 = i11 - 1;
        int i14 = i10 + 2;
        while (i14 < i13) {
            byte b10 = bArr[i14];
            if ((b10 & 254) == 0) {
                int i15 = i14 - 2;
                if (bArr[i15] == 0 && bArr[i14 - 1] == 0 && b10 == 1) {
                    zze(zArr);
                    return i15;
                }
                i14 = i15;
            }
            i14 += 3;
        }
        zArr[0] = i12 <= 2 ? !(i12 != 2 ? !(zArr[1] && bArr[i13] == 1) : !(zArr[2] && bArr[i11 + (-2)] == 0 && bArr[i13] == 1)) : bArr[i11 + (-3)] == 0 && bArr[i11 + (-2)] == 0 && bArr[i13] == 1;
        zArr[1] = i12 <= 1 ? zArr[2] && bArr[i13] == 0 : bArr[i11 + (-2)] == 0 && bArr[i13] == 0;
        zArr[2] = bArr[i13] == 0;
        return i11;
    }

    public static int zzb(byte[] bArr, int i10) {
        int i11;
        synchronized (zzc) {
            int i12 = 0;
            int i13 = 0;
            while (i12 < i10) {
                while (true) {
                    try {
                        if (i12 >= i10 - 2) {
                            i12 = i10;
                            break;
                        }
                        if (bArr[i12] == 0 && bArr[i12 + 1] == 0 && bArr[i12 + 2] == 3) {
                            break;
                        }
                        i12++;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (i12 < i10) {
                    int[] iArr = zzd;
                    int length = iArr.length;
                    if (length <= i13) {
                        zzd = Arrays.copyOf(iArr, length + length);
                    }
                    zzd[i13] = i12;
                    i12 += 3;
                    i13++;
                }
            }
            i11 = i10 - i13;
            int i14 = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < i13; i16++) {
                int i17 = zzd[i16] - i14;
                System.arraycopy(bArr, i14, bArr, i15, i17);
                int i18 = i15 + i17;
                int i19 = i18 + 1;
                bArr[i18] = 0;
                i15 = i19 + 1;
                bArr[i19] = 0;
                i14 += i17 + 3;
            }
            System.arraycopy(bArr, i14, bArr, i15, i11 - i15);
        }
        return i11;
    }

    public static zzaap zzc(byte[] bArr, int i10, int i11) {
        zzaat zzaatVar = new zzaat(bArr, 4, i11);
        int iZzc = zzaatVar.zzc();
        int iZzc2 = zzaatVar.zzc();
        zzaatVar.zzd();
        return new zzaap(iZzc, iZzc2, zzaatVar.zzf());
    }

    /* JADX WARN: Code duplicated, block: B:100:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:30:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX WARN: Code duplicated, block: B:37:0x007d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0080  */
    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:43:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x008e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0099  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:66:0x0111  */
    /* JADX WARN: Code duplicated, block: B:69:0x0124  */
    /* JADX WARN: Code duplicated, block: B:71:0x0127  */
    /* JADX WARN: Code duplicated, block: B:72:0x012b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0131  */
    /* JADX WARN: Code duplicated, block: B:92:0x0188  */
    /* JADX WARN: Code duplicated, block: B:97:0x009d A[SYNTHETIC] */
    public static zzaaq zzd(byte[] bArr, int i10, int i11) {
        int iZzc;
        boolean zZzf;
        int i12;
        boolean z10;
        int i13;
        int i14;
        int i15;
        int i16;
        int iZzb;
        int i17;
        int iZzc2;
        boolean z11;
        int i18;
        int i19;
        boolean zZzf2;
        int i20;
        int i21;
        int i22;
        float f10;
        int i23;
        zzaat zzaatVar = new zzaat(bArr, i10, i11);
        int iZza = zzaatVar.zza(8);
        int iZza2 = zzaatVar.zza(8);
        int iZza3 = zzaatVar.zza(8);
        int iZzc3 = zzaatVar.zzc();
        int i24 = 1;
        if (iZza == 100 || iZza == 110 || iZza == 122 || iZza == 244 || iZza == 44 || iZza == 83 || iZza == 86 || iZza == 118 || iZza == 128) {
            iZzc = zzaatVar.zzc();
            if (iZzc == 3) {
                zZzf = zzaatVar.zzf();
                i12 = 3;
            } else {
                zZzf = false;
                i12 = iZzc;
            }
            zzaatVar.zzc();
            zzaatVar.zzc();
            zzaatVar.zzd();
            if (zzaatVar.zzf()) {
                if (i12 != 3) {
                    i13 = 8;
                } else {
                    i13 = 12;
                }
                for (i14 = 0; i14 < i13; i14++) {
                    if (!zzaatVar.zzf()) {
                        if (i14 < 6) {
                            i15 = 16;
                        } else {
                            i15 = 64;
                        }
                        iZzb = 8;
                        i17 = 8;
                        for (i16 = 0; i16 < i15; i16++) {
                            if (iZzb != 0) {
                                iZzb = ((zzaatVar.zzb() + i17) + 256) % 256;
                            }
                            if (iZzb != 0) {
                                i17 = iZzb;
                            }
                        }
                    }
                }
            }
            z10 = zZzf;
        } else if (iZza == 138) {
            iZza = ShapeTypes.FLOW_CHART_MULTIDOCUMENT;
            iZzc = zzaatVar.zzc();
            if (iZzc == 3) {
                zZzf = zzaatVar.zzf();
                i12 = 3;
            } else {
                zZzf = false;
                i12 = iZzc;
            }
            zzaatVar.zzc();
            zzaatVar.zzc();
            zzaatVar.zzd();
            if (zzaatVar.zzf()) {
                if (i12 != 3) {
                    i13 = 8;
                } else {
                    i13 = 12;
                }
                while (i14 < i13) {
                    if (!zzaatVar.zzf()) {
                        if (i14 < 6) {
                            i15 = 16;
                        } else {
                            i15 = 64;
                        }
                        iZzb = 8;
                        i17 = 8;
                        while (i16 < i15) {
                            if (iZzb != 0) {
                                iZzb = ((zzaatVar.zzb() + i17) + 256) % 256;
                            }
                            if (iZzb != 0) {
                                i17 = iZzb;
                            }
                        }
                    }
                }
            }
            z10 = zZzf;
        } else {
            iZzc = 1;
            z10 = false;
        }
        int iZzc4 = zzaatVar.zzc() + 4;
        int iZzc5 = zzaatVar.zzc();
        if (iZzc5 != 0) {
            if (iZzc5 == 1) {
                boolean zZzf3 = zzaatVar.zzf();
                zzaatVar.zzb();
                zzaatVar.zzb();
                long jZzc = zzaatVar.zzc();
                iZza2 = iZza2;
                for (int i25 = 0; i25 < jZzc; i25++) {
                    zzaatVar.zzc();
                }
                z11 = zZzf3;
                i18 = 1;
                i19 = 0;
            } else {
                iZzc2 = 0;
            }
            int iZzc6 = zzaatVar.zzc();
            zzaatVar.zzd();
            int iZzc7 = zzaatVar.zzc() + 1;
            int iZzc8 = zzaatVar.zzc() + 1;
            zZzf2 = zzaatVar.zzf();
            i20 = 2 - (zZzf2 ? 1 : 0);
            if (!zZzf2) {
                zzaatVar.zzd();
            }
            zzaatVar.zzd();
            i21 = iZzc7 * 16;
            i22 = iZzc8 * i20 * 16;
            if (zzaatVar.zzf()) {
                int iZzc9 = zzaatVar.zzc();
                int iZzc10 = zzaatVar.zzc();
                int iZzc11 = zzaatVar.zzc();
                int iZzc12 = zzaatVar.zzc();
                if (iZzc != 0) {
                    if (iZzc == 3) {
                        i23 = 1;
                    } else {
                        i23 = 2;
                    }
                    i20 *= iZzc == 1 ? 2 : 1;
                    i24 = i23;
                }
                i21 -= (iZzc9 + iZzc10) * i24;
                i22 -= (iZzc11 + iZzc12) * i20;
            }
            int i26 = i21;
            int i27 = i22;
            if (zzaatVar.zzf() || !zzaatVar.zzf()) {
                f10 = 1.0f;
            } else {
                int iZza4 = zzaatVar.zza(8);
                if (iZza4 == 255) {
                    int iZza5 = zzaatVar.zza(16);
                    int iZza6 = zzaatVar.zza(16);
                    if (iZza5 == 0 || iZza6 == 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = iZza5 / iZza6;
                    }
                } else if (iZza4 < 17) {
                    f10 = zzb[iZza4];
                } else {
                    zzee.zze("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iZza4);
                    f10 = 1.0f;
                }
            }
            return new zzaaq(iZza, iZza2, iZza3, iZzc3, iZzc6, i26, i27, f10, z10, zZzf2, iZzc4, i18, i19, z11);
        }
        iZzc2 = zzaatVar.zzc() + 4;
        i18 = iZzc5;
        i19 = iZzc2;
        z11 = false;
        int iZzc13 = zzaatVar.zzc();
        zzaatVar.zzd();
        int iZzc14 = zzaatVar.zzc() + 1;
        int iZzc15 = zzaatVar.zzc() + 1;
        zZzf2 = zzaatVar.zzf();
        i20 = 2 - (zZzf2 ? 1 : 0);
        if (!zZzf2) {
            zzaatVar.zzd();
        }
        zzaatVar.zzd();
        i21 = iZzc14 * 16;
        i22 = iZzc15 * i20 * 16;
        if (zzaatVar.zzf()) {
            int iZzc16 = zzaatVar.zzc();
            int iZzc17 = zzaatVar.zzc();
            int iZzc18 = zzaatVar.zzc();
            int iZzc19 = zzaatVar.zzc();
            if (iZzc != 0) {
                if (iZzc == 3) {
                    i23 = 1;
                } else {
                    i23 = 2;
                }
                i20 *= iZzc == 1 ? 2 : 1;
                i24 = i23;
            }
            i21 -= (iZzc16 + iZzc17) * i24;
            i22 -= (iZzc18 + iZzc19) * i20;
        }
        int i28 = i21;
        int i29 = i22;
        if (zzaatVar.zzf()) {
            f10 = 1.0f;
        } else {
            f10 = 1.0f;
        }
        return new zzaaq(iZza, iZza2, iZza3, iZzc3, iZzc13, i28, i29, f10, z10, zZzf2, iZzc4, i18, i19, z11);
    }

    public static void zze(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }
}
