package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzwh extends zzwk {
    private zzwg zza;

    public abstract Pair zzb(zzwg zzwgVar, int[][][] iArr, int[] iArr2, zzss zzssVar, zzcn zzcnVar);

    @Override // com.google.android.gms.internal.ads.zzwk
    public final zzwl zzn(zzko[] zzkoVarArr, zzur zzurVar, zzss zzssVar, zzcn zzcnVar) {
        boolean z10;
        int[] iArr;
        int[] iArr2 = new int[3];
        zzcp[][] zzcpVarArr = new zzcp[3][];
        int[][][] iArr3 = new int[3][][];
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = zzurVar.zzc;
            zzcpVarArr[i10] = new zzcp[i11];
            iArr3[i10] = new int[i11][];
        }
        int i12 = 2;
        int[] iArr4 = new int[2];
        for (int i13 = 0; i13 < 2; i13++) {
            iArr4[i13] = zzkoVarArr[i13].zze();
        }
        int i14 = 0;
        while (i14 < zzurVar.zzc) {
            zzcp zzcpVarZzb = zzurVar.zzb(i14);
            int i15 = zzcpVarZzb.zzd;
            int i16 = 0;
            int i17 = 2;
            int i18 = 0;
            boolean z11 = true;
            while (i16 < i12) {
                zzko zzkoVar = zzkoVarArr[i16];
                int iMax = 0;
                for (int i19 = 0; i19 <= 0; i19++) {
                    iMax = Math.max(iMax, zzkoVar.zzO(zzcpVarZzb.zzb(i19)) & 7);
                }
                boolean z12 = iArr2[i16] == 0;
                if (iMax > i18) {
                    z11 = z12;
                    i17 = i16;
                    i18 = iMax;
                } else if (iMax == i18 && i15 == 5 && !z11 && z12) {
                    i17 = i16;
                    i18 = iMax;
                    z11 = true;
                }
                i16++;
                i12 = 2;
            }
            if (i17 == i12) {
                iArr = new int[1];
            } else {
                zzko zzkoVar2 = zzkoVarArr[i17];
                int[] iArr5 = new int[1];
                for (int i20 = 0; i20 <= 0; i20++) {
                    iArr5[i20] = zzkoVar2.zzO(zzcpVarZzb.zzb(i20));
                }
                iArr = iArr5;
            }
            int i21 = iArr2[i17];
            zzcpVarArr[i17][i21] = zzcpVarZzb;
            iArr3[i17][i21] = iArr;
            iArr2[i17] = i21 + 1;
            i14++;
            i12 = 2;
        }
        zzur[] zzurVarArr = new zzur[i12];
        String[] strArr = new String[i12];
        int[] iArr6 = new int[i12];
        int i22 = 0;
        while (i22 < i12) {
            int i23 = iArr2[i22];
            zzurVarArr[i22] = new zzur((zzcp[]) zzew.zzaf(zzcpVarArr[i22], i23));
            iArr3[i22] = (int[][]) zzew.zzaf(iArr3[i22], i23);
            strArr[i22] = zzkoVarArr[i22].zzK();
            iArr6[i22] = zzkoVarArr[i22].zzb();
            i22++;
            i12 = 2;
        }
        zzwg zzwgVar = new zzwg(strArr, iArr6, zzurVarArr, iArr4, iArr3, new zzur((zzcp[]) zzew.zzaf(zzcpVarArr[2], iArr2[2])));
        Pair pairZzb = zzb(zzwgVar, iArr3, iArr4, zzssVar, zzcnVar);
        zzwi[] zzwiVarArr = (zzwi[]) pairZzb.second;
        List[] listArr = new List[zzwiVarArr.length];
        for (int i24 = 0; i24 < zzwiVarArr.length; i24++) {
            zzwi zzwiVar = zzwiVarArr[i24];
            listArr[i24] = zzwiVar != null ? zzfqk.zzp(zzwiVar) : zzfqk.zzo();
        }
        zzfqh zzfqhVar = new zzfqh();
        for (int i25 = 0; i25 < 2; i25++) {
            zzur zzurVarZzd = zzwgVar.zzd(i25);
            List list = listArr[i25];
            for (int i26 = 0; i26 < zzurVarZzd.zzc; i26++) {
                zzcp zzcpVarZzb2 = zzurVarZzd.zzb(i26);
                boolean z13 = zzwgVar.zza(i25, i26, false) != 0;
                int i27 = zzcpVarZzb2.zzb;
                int[] iArr7 = new int[1];
                boolean[] zArr = new boolean[1];
                for (int i28 = 0; i28 <= 0; i28++) {
                    iArr7[i28] = zzwgVar.zzb(i25, i26, i28) & 7;
                    int i29 = 0;
                    while (true) {
                        if (i29 >= list.size()) {
                            z10 = false;
                            break;
                        }
                        zzwi zzwiVar2 = (zzwi) list.get(i29);
                        if (zzwiVar2.zze().equals(zzcpVarZzb2) && zzwiVar2.zzb(i28) != -1) {
                            z10 = true;
                            break;
                        }
                        i29++;
                    }
                    zArr[i28] = z10;
                }
                zzfqhVar.zzf(new zzcx(zzcpVarZzb2, z13, iArr7, zArr));
            }
        }
        zzur zzurVarZze = zzwgVar.zze();
        for (int i30 = 0; i30 < zzurVarZze.zzc; i30++) {
            zzcp zzcpVarZzb3 = zzurVarZze.zzb(i30);
            int i31 = zzcpVarZzb3.zzb;
            int[] iArr8 = new int[1];
            Arrays.fill(iArr8, 0);
            zzfqhVar.zzf(new zzcx(zzcpVarZzb3, false, iArr8, new boolean[1]));
        }
        return new zzwl((zzkp[]) pairZzb.first, (zzwe[]) pairZzb.second, new zzcy(zzfqhVar.zzi()), zzwgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwk
    public final void zzo(Object obj) {
        this.zza = (zzwg) obj;
    }
}
