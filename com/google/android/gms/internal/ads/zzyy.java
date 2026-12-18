package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;

/* JADX INFO: loaded from: classes2.dex */
public final class zzyy {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* JADX WARN: Code duplicated, block: B:48:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4  */
    public static zzyx zza(zzem zzemVar) {
        int i10;
        int i11;
        int i12;
        int iZzd;
        int iZzd2 = zzemVar.zzd(16);
        int iZzd3 = zzemVar.zzd(16);
        if (iZzd3 == 65535) {
            iZzd3 = zzemVar.zzd(24);
            i10 = 7;
        } else {
            i10 = 4;
        }
        int i13 = iZzd3 + i10;
        if (iZzd2 == 44097) {
            i13 += 2;
        }
        int i14 = i13;
        int iZzd4 = zzemVar.zzd(2);
        if (iZzd4 == 3) {
            int i15 = 0;
            while (true) {
                iZzd = zzemVar.zzd(2) + i15;
                if (!zzemVar.zzn()) {
                    break;
                }
                i15 = (iZzd + 1) << 2;
            }
            i11 = iZzd + 3;
        } else {
            i11 = iZzd4;
        }
        int iZzd5 = zzemVar.zzd(10);
        if (zzemVar.zzn() && zzemVar.zzd(3) > 0) {
            zzemVar.zzl(2);
        }
        int i16 = true != zzemVar.zzn() ? 44100 : 48000;
        int iZzd6 = zzemVar.zzd(4);
        if (i16 == 44100 && iZzd6 == 13) {
            i12 = zzb[13];
        } else if (i16 != 48000 || iZzd6 >= 14) {
            i12 = 0;
        } else {
            int i17 = zzb[iZzd6];
            int i18 = iZzd5 % 5;
            if (i18 == 1) {
                if (iZzd6 != 3 || iZzd6 == 8) {
                    i17++;
                }
            } else if (i18 != 2) {
                if (i18 != 3) {
                    if (i18 == 4 && (iZzd6 == 3 || iZzd6 == 8 || iZzd6 == 11)) {
                        i17++;
                    }
                } else if (iZzd6 != 3) {
                    i17++;
                } else {
                    i17++;
                }
            } else if (iZzd6 == 8 || iZzd6 == 11) {
                i17++;
            }
            i12 = i17;
        }
        return new zzyx(i11, 2, i16, i14, i12, null);
    }

    public static void zzb(int i10, zzen zzenVar) {
        zzenVar.zzC(7);
        byte[] bArrZzH = zzenVar.zzH();
        bArrZzH[0] = -84;
        bArrZzH[1] = 64;
        bArrZzH[2] = -1;
        bArrZzH[3] = -1;
        bArrZzH[4] = (byte) ((i10 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC);
        bArrZzH[5] = (byte) ((i10 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
        bArrZzH[6] = (byte) (i10 & FunctionEval.FunctionID.EXTERNAL_FUNC);
    }
}
