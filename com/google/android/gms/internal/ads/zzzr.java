package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hssf.record.BOFRecord;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzzr {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    private static final int[] zzc = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    private static final int[] zzd = {64, ShapeTypes.BORDER_CALLOUT_2, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, BOFRecord.VERSION, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    public static zzaf zza(byte[] bArr, String str, String str2, zzx zzxVar) {
        zzem zzemVar;
        if (bArr[0] == 127) {
            zzemVar = new zzem(bArr, bArr.length);
        } else {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            byte b10 = bArrCopyOf[0];
            if (b10 == -2 || b10 == -1) {
                for (int i10 = 0; i10 < bArrCopyOf.length - 1; i10 += 2) {
                    byte b11 = bArrCopyOf[i10];
                    int i11 = i10 + 1;
                    bArrCopyOf[i10] = bArrCopyOf[i11];
                    bArrCopyOf[i11] = b11;
                }
            }
            int length = bArrCopyOf.length;
            zzemVar = new zzem(bArrCopyOf, length);
            if (bArrCopyOf[0] == 31) {
                zzem zzemVar2 = new zzem(bArrCopyOf, length);
                while (zzemVar2.zza() >= 16) {
                    zzemVar2.zzl(2);
                    zzemVar.zzf(zzemVar2.zzd(14), 14);
                }
            }
            zzemVar.zzi(bArrCopyOf, bArrCopyOf.length);
        }
        zzemVar.zzl(60);
        int i12 = zzb[zzemVar.zzd(6)];
        int i13 = zzc[zzemVar.zzd(4)];
        int iZzd = zzemVar.zzd(5);
        int i14 = iZzd < 29 ? (zzd[iZzd] * 1000) / 2 : -1;
        zzemVar.zzl(10);
        int i15 = i12 + (zzemVar.zzd(2) > 0 ? 1 : 0);
        zzad zzadVar = new zzad();
        zzadVar.zzH(str);
        zzadVar.zzS("audio/vnd.dts");
        zzadVar.zzv(i14);
        zzadVar.zzw(i15);
        zzadVar.zzT(i13);
        zzadVar.zzB(null);
        zzadVar.zzK(str2);
        return zzadVar.zzY();
    }
}
