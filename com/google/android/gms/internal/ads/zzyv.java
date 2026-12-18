package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import androidx.appcompat.widget.wps.fc.hssf.record.BOFRecord;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class zzyv {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {1, 2, 3, 6};
    private static final int[] zzc = {48000, 44100, 32000};
    private static final int[] zzd = {24000, 22050, 16000};
    private static final int[] zze = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] zzf = {32, 40, 48, 56, 64, 80, 96, ShapeTypes.BORDER_CALLOUT_2, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};
    private static final int[] zzg = {69, 87, 104, ShapeTypes.CLOUD, ShapeTypes.FLOW_CHART_TERMINATOR, ShapeTypes.GEAR_9, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, Constants.CP_WINDOWS_1253, 1393};

    public static int zza(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return zzb[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return BOFRecord.VERSION;
    }

    public static int zzb(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) <= 10) {
            byte b10 = bArr[4];
            return zzf((b10 & 192) >> 6, b10 & Field.BARCODE);
        }
        int i10 = bArr[2] & 7;
        int i11 = ((bArr[3] & 255) | (i10 << 8)) + 1;
        return i11 + i11;
    }

    public static zzaf zzc(zzen zzenVar, String str, String str2, zzx zzxVar) {
        zzem zzemVar = new zzem();
        zzemVar.zzh(zzenVar);
        int i10 = zzc[zzemVar.zzd(2)];
        zzemVar.zzl(8);
        int i11 = zze[zzemVar.zzd(3)];
        if (zzemVar.zzd(1) != 0) {
            i11++;
        }
        int i12 = zzf[zzemVar.zzd(5)] * 1000;
        zzemVar.zze();
        zzenVar.zzF(zzemVar.zzb());
        zzad zzadVar = new zzad();
        zzadVar.zzH(str);
        zzadVar.zzS("audio/ac3");
        zzadVar.zzw(i11);
        zzadVar.zzT(i10);
        zzadVar.zzB(zzxVar);
        zzadVar.zzK(str2);
        zzadVar.zzv(i12);
        zzadVar.zzO(i12);
        return zzadVar.zzY();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    public static zzaf zzd(zzen zzenVar, String str, String str2, zzx zzxVar) {
        String str3;
        zzem zzemVar = new zzem();
        zzemVar.zzh(zzenVar);
        int iZzd = zzemVar.zzd(13) * 1000;
        zzemVar.zzl(3);
        int i10 = zzc[zzemVar.zzd(2)];
        zzemVar.zzl(10);
        int i11 = zze[zzemVar.zzd(3)];
        if (zzemVar.zzd(1) != 0) {
            i11++;
        }
        zzemVar.zzl(3);
        int iZzd2 = zzemVar.zzd(4);
        zzemVar.zzl(1);
        if (iZzd2 > 0) {
            zzemVar.zzm(6);
            if (zzemVar.zzd(1) != 0) {
                i11 += 2;
            }
            zzemVar.zzl(1);
        }
        if (zzemVar.zza() > 7) {
            zzemVar.zzl(7);
            if (zzemVar.zzd(1) != 0) {
                str3 = "audio/eac3-joc";
            } else {
                str3 = "audio/eac3";
            }
        } else {
            str3 = "audio/eac3";
        }
        zzemVar.zze();
        zzenVar.zzF(zzemVar.zzb());
        zzad zzadVar = new zzad();
        zzadVar.zzH(str);
        zzadVar.zzS(str3);
        zzadVar.zzw(i11);
        zzadVar.zzT(i10);
        zzadVar.zzB(zzxVar);
        zzadVar.zzK(str2);
        zzadVar.zzO(iZzd);
        return zzadVar.zzY();
    }

    public static zzyu zze(zzem zzemVar) {
        String str;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int iZzc = zzemVar.zzc();
        zzemVar.zzl(40);
        int iZzd = zzemVar.zzd(5);
        zzemVar.zzj(iZzc);
        int i21 = -1;
        if (iZzd > 10) {
            zzemVar.zzl(16);
            int iZzd2 = zzemVar.zzd(2);
            if (iZzd2 == 0) {
                i21 = 0;
            } else if (iZzd2 == 1) {
                i21 = 1;
            } else if (iZzd2 == 2) {
                i21 = 2;
            }
            zzemVar.zzl(3);
            int iZzd3 = zzemVar.zzd(11) + 1;
            int iZzd4 = zzemVar.zzd(2);
            if (iZzd4 == 3) {
                i17 = zzd[zzemVar.zzd(2)];
                i16 = 3;
                i18 = 6;
            } else {
                int iZzd5 = zzemVar.zzd(2);
                int i22 = zzb[iZzd5];
                i16 = iZzd5;
                i17 = zzc[iZzd4];
                i18 = i22;
            }
            int i23 = iZzd3 + iZzd3;
            int i24 = (i23 * i17) / (i18 * 32);
            int iZzd6 = zzemVar.zzd(3);
            boolean zZzn = zzemVar.zzn();
            int i25 = zze[iZzd6] + (zZzn ? 1 : 0);
            zzemVar.zzl(10);
            if (zzemVar.zzn()) {
                zzemVar.zzl(8);
            }
            if (iZzd6 == 0) {
                zzemVar.zzl(5);
                if (zzemVar.zzn()) {
                    zzemVar.zzl(8);
                }
                i19 = 0;
                iZzd6 = 0;
            } else {
                i19 = iZzd6;
            }
            if (i21 == 1) {
                if (zzemVar.zzn()) {
                    zzemVar.zzl(16);
                }
                i20 = 1;
            } else {
                i20 = i21;
            }
            if (zzemVar.zzn()) {
                if (i19 > 2) {
                    zzemVar.zzl(2);
                }
                if ((i19 & 1) != 0 && i19 > 2) {
                    zzemVar.zzl(6);
                }
                if ((i19 & 4) != 0) {
                    zzemVar.zzl(6);
                }
                if (zZzn && zzemVar.zzn()) {
                    zzemVar.zzl(5);
                }
                if (i20 == 0) {
                    if (zzemVar.zzn()) {
                        zzemVar.zzl(6);
                    }
                    if (i19 == 0 && zzemVar.zzn()) {
                        zzemVar.zzl(6);
                    }
                    if (zzemVar.zzn()) {
                        zzemVar.zzl(6);
                    }
                    int iZzd7 = zzemVar.zzd(2);
                    if (iZzd7 == 1) {
                        zzemVar.zzl(5);
                    } else if (iZzd7 == 2) {
                        zzemVar.zzl(12);
                    } else if (iZzd7 == 3) {
                        int iZzd8 = zzemVar.zzd(5);
                        if (zzemVar.zzn()) {
                            zzemVar.zzl(5);
                            if (zzemVar.zzn()) {
                                zzemVar.zzl(4);
                            }
                            if (zzemVar.zzn()) {
                                zzemVar.zzl(4);
                            }
                            if (zzemVar.zzn()) {
                                zzemVar.zzl(4);
                            }
                            if (zzemVar.zzn()) {
                                zzemVar.zzl(4);
                            }
                            if (zzemVar.zzn()) {
                                zzemVar.zzl(4);
                            }
                            if (zzemVar.zzn()) {
                                zzemVar.zzl(4);
                            }
                            if (zzemVar.zzn()) {
                                zzemVar.zzl(4);
                            }
                            if (zzemVar.zzn()) {
                                if (zzemVar.zzn()) {
                                    zzemVar.zzl(4);
                                }
                                if (zzemVar.zzn()) {
                                    zzemVar.zzl(4);
                                }
                            }
                        }
                        if (zzemVar.zzn()) {
                            zzemVar.zzl(5);
                            if (zzemVar.zzn()) {
                                zzemVar.zzl(7);
                                if (zzemVar.zzn()) {
                                    zzemVar.zzl(8);
                                }
                            }
                        }
                        zzemVar.zzl((iZzd8 + 2) * 8);
                        zzemVar.zze();
                    }
                    if (i19 < 2) {
                        if (zzemVar.zzn()) {
                            zzemVar.zzl(14);
                        }
                        if (iZzd6 == 0 && zzemVar.zzn()) {
                            zzemVar.zzl(14);
                        }
                    }
                    if (!zzemVar.zzn()) {
                        i20 = 0;
                    } else if (i16 == 0) {
                        zzemVar.zzl(5);
                        i20 = 0;
                        i16 = 0;
                    } else {
                        for (int i26 = 0; i26 < i18; i26++) {
                            if (zzemVar.zzn()) {
                                zzemVar.zzl(5);
                            }
                        }
                        i20 = 0;
                    }
                }
            }
            if (zzemVar.zzn()) {
                zzemVar.zzl(5);
                if (i19 == 2) {
                    zzemVar.zzl(4);
                    i19 = 2;
                }
                if (i19 >= 6) {
                    zzemVar.zzl(2);
                }
                if (zzemVar.zzn()) {
                    zzemVar.zzl(8);
                }
                if (i19 == 0 && zzemVar.zzn()) {
                    zzemVar.zzl(8);
                }
                if (iZzd4 < 3) {
                    zzemVar.zzk();
                }
            }
            if (i20 == 0 && i16 != 3) {
                zzemVar.zzk();
            }
            if (i20 == 2 && (i16 == 3 || zzemVar.zzn())) {
                zzemVar.zzl(6);
            }
            str = (zzemVar.zzn() && zzemVar.zzd(6) == 1 && zzemVar.zzd(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i14 = i21;
            i11 = i23;
            i12 = i17;
            i15 = i18 * 256;
            i10 = i24;
            i13 = i25;
        } else {
            zzemVar.zzl(32);
            int iZzd9 = zzemVar.zzd(2);
            String str2 = iZzd9 == 3 ? null : "audio/ac3";
            int iZzd10 = zzemVar.zzd(6);
            int i27 = zzf[iZzd10 / 2] * 1000;
            int iZzf = zzf(iZzd9, iZzd10);
            zzemVar.zzl(8);
            int iZzd11 = zzemVar.zzd(3);
            if ((iZzd11 & 1) != 0 && iZzd11 != 1) {
                zzemVar.zzl(2);
            }
            if ((iZzd11 & 4) != 0) {
                zzemVar.zzl(2);
            }
            if (iZzd11 == 2) {
                zzemVar.zzl(2);
            }
            str = str2;
            i10 = i27;
            i11 = iZzf;
            i12 = iZzd9 < 3 ? zzc[iZzd9] : -1;
            i13 = zze[iZzd11] + (zzemVar.zzn() ? 1 : 0);
            i14 = -1;
            i15 = BOFRecord.VERSION;
        }
        return new zzyu(str, i14, i13, i12, i11, i15, i10, null);
    }

    private static int zzf(int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 >= 3 || i11 < 0 || (i12 = i11 >> 1) >= 19) {
            return -1;
        }
        int i13 = zzc[i10];
        if (i13 == 44100) {
            int i14 = zzg[i12] + (i11 & 1);
            return i14 + i14;
        }
        int i15 = zzf[i12];
        return i13 == 32000 ? i15 * 6 : i15 * 4;
    }
}
