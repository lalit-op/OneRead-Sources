package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public final class zzahj implements zzahn {
    private static final byte[] zza = {Field.TOA, Field.INCLUDETEXT, Field.MACROBUTTON};
    private final boolean zzb;
    private final zzem zzc = new zzem(new byte[7], 7);
    private final zzen zzd = new zzen(Arrays.copyOf(zza, 10));
    private final String zze;
    private String zzf;
    private zzabb zzg;
    private zzabb zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private boolean zzl;
    private boolean zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private boolean zzq;
    private long zzr;
    private int zzs;
    private long zzt;
    private zzabb zzu;
    private long zzv;

    public zzahj(boolean z10, String str) {
        zzh();
        this.zzn = -1;
        this.zzo = -1;
        this.zzr = -9223372036854775807L;
        this.zzt = -9223372036854775807L;
        this.zzb = z10;
        this.zze = str;
    }

    public static boolean zzf(int i10) {
        return (i10 & 65526) == 65520;
    }

    private final void zzg() {
        this.zzm = false;
        zzh();
    }

    private final void zzh() {
        this.zzi = 0;
        this.zzj = 0;
        this.zzk = 256;
    }

    private final void zzi() {
        this.zzi = 3;
        this.zzj = 0;
    }

    private final void zzj(zzabb zzabbVar, long j10, int i10, int i11) {
        this.zzi = 4;
        this.zzj = i10;
        this.zzu = zzabbVar;
        this.zzv = j10;
        this.zzs = i11;
    }

    private final boolean zzk(zzen zzenVar, byte[] bArr, int i10) {
        int iMin = Math.min(zzenVar.zza(), i10 - this.zzj);
        zzenVar.zzB(bArr, this.zzj, iMin);
        int i11 = this.zzj + iMin;
        this.zzj = i11;
        return i11 == i10;
    }

    private static final boolean zzl(byte b10, byte b11) {
        return zzf((b11 & 255) | 65280);
    }

    private static final boolean zzm(zzen zzenVar, byte[] bArr, int i10) {
        if (zzenVar.zza() < i10) {
            return false;
        }
        zzenVar.zzB(bArr, 0, i10);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x026a  */
    /* JADX WARN: Code duplicated, block: B:107:0x026e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0272  */
    /* JADX WARN: Code duplicated, block: B:111:0x0276  */
    /* JADX WARN: Code duplicated, block: B:113:0x027a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0282  */
    /* JADX WARN: Code duplicated, block: B:117:0x0297  */
    /* JADX WARN: Code duplicated, block: B:118:0x029c  */
    /* JADX WARN: Code duplicated, block: B:119:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:144:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x0285 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:74:0x020c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0217  */
    /* JADX WARN: Code duplicated, block: B:78:0x021b  */
    /* JADX WARN: Code duplicated, block: B:80:0x021f  */
    /* JADX WARN: Code duplicated, block: B:85:0x022d  */
    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zza(zzen zzenVar) {
        int iZzj;
        zzabb zzabbVar;
        long j10;
        int i10;
        int i11;
        int i12;
        int i13;
        int iZzd;
        byte[] bArrZzH;
        int iZzd2;
        int i14;
        byte b10;
        int i15;
        int i16;
        int i17;
        byte b11;
        this.zzg.getClass();
        int i18 = zzew.zza;
        while (zzenVar.zza() > 0) {
            int i19 = this.zzi;
            int i20 = 13;
            int i21 = 2;
            if (i19 == 0) {
                byte[] bArrZzH2 = zzenVar.zzH();
                int iZzc = zzenVar.zzc();
                int iZzd3 = zzenVar.zzd();
                while (true) {
                    if (iZzc < iZzd3) {
                        int i22 = iZzc + 1;
                        int i23 = bArrZzH2[iZzc] & 255;
                        if (this.zzk == 512 && zzl((byte) -1, (byte) i23)) {
                            if (!this.zzm) {
                                int i24 = i22 - 2;
                                zzenVar.zzF(i24 + 1);
                                if (zzm(zzenVar, this.zzc.zza, 1)) {
                                    this.zzc.zzj(4);
                                    int iZzd4 = this.zzc.zzd(1);
                                    int i25 = this.zzn;
                                    if (i25 == -1 || iZzd4 == i25) {
                                        if (this.zzo == -1) {
                                            if (zzm(zzenVar, this.zzc.zza, 4)) {
                                                this.zzc.zzj(14);
                                                iZzd = this.zzc.zzd(i20);
                                                if (iZzd >= 7) {
                                                    bArrZzH = zzenVar.zzH();
                                                    iZzd2 = zzenVar.zzd();
                                                    i14 = i24 + iZzd;
                                                    if (i14 >= iZzd2) {
                                                        b10 = bArrZzH[i14];
                                                        if (b10 == -1) {
                                                            i17 = i14 + 1;
                                                            if (i17 != iZzd2) {
                                                                b11 = bArrZzH[i17];
                                                                if (zzl((byte) -1, b11) || ((b11 & 8) >> 3) != iZzd4) {
                                                                }
                                                            }
                                                        } else if (b10 == 73 || ((i15 = i14 + 1) != iZzd2 && (bArrZzH[i15] != 68 || ((i16 = i14 + 2) != iZzd2 && bArrZzH[i16] != 51)))) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (zzm(zzenVar, this.zzc.zza, 1)) {
                                            this.zzc.zzj(i21);
                                            if (this.zzc.zzd(4) == this.zzo) {
                                                zzenVar.zzF(i24 + 2);
                                                if (zzm(zzenVar, this.zzc.zza, 4)) {
                                                    this.zzc.zzj(14);
                                                    iZzd = this.zzc.zzd(i20);
                                                    if (iZzd >= 7) {
                                                        bArrZzH = zzenVar.zzH();
                                                        iZzd2 = zzenVar.zzd();
                                                        i14 = i24 + iZzd;
                                                        if (i14 >= iZzd2) {
                                                            b10 = bArrZzH[i14];
                                                            if (b10 == -1) {
                                                                i17 = i14 + 1;
                                                                if (i17 != iZzd2) {
                                                                    b11 = bArrZzH[i17];
                                                                    if (zzl((byte) -1, b11)) {
                                                                    }
                                                                }
                                                            } else if (b10 == 73) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                i11 = this.zzk;
                                i12 = i11 | i23;
                                if (i12 != 329) {
                                    i13 = 768;
                                } else if (i12 != 511) {
                                    if (i12 != 836) {
                                        i13 = 1024;
                                    } else if (i12 != 1075) {
                                        this.zzi = 2;
                                        this.zzj = 3;
                                        this.zzs = 0;
                                        this.zzd.zzF(0);
                                    } else if (i11 != 256) {
                                        this.zzk = 256;
                                        iZzc = i22 - 1;
                                        i20 = 13;
                                    } else {
                                        iZzc = i22;
                                        i20 = 13;
                                    }
                                    i21 = 2;
                                } else {
                                    i13 = 512;
                                }
                                this.zzk = i13;
                                iZzc = i22;
                                i20 = 13;
                                i21 = 2;
                            }
                            this.zzp = (i23 & 8) >> 3;
                            this.zzl = 1 == ((i23 & 1) ^ 1);
                            if (this.zzm) {
                                zzi();
                            } else {
                                this.zzi = 1;
                                this.zzj = 0;
                            }
                        } else {
                            i11 = this.zzk;
                            i12 = i11 | i23;
                            if (i12 != 329) {
                                i13 = 768;
                            } else if (i12 != 511) {
                                if (i12 != 836) {
                                    i13 = 1024;
                                } else if (i12 != 1075) {
                                    this.zzi = 2;
                                    this.zzj = 3;
                                    this.zzs = 0;
                                    this.zzd.zzF(0);
                                } else if (i11 != 256) {
                                    this.zzk = 256;
                                    iZzc = i22 - 1;
                                    i20 = 13;
                                } else {
                                    iZzc = i22;
                                    i20 = 13;
                                }
                                i21 = 2;
                            } else {
                                i13 = 512;
                            }
                            this.zzk = i13;
                            iZzc = i22;
                            i20 = 13;
                            i21 = 2;
                        }
                        zzenVar.zzF(i22);
                    } else {
                        zzenVar.zzF(iZzc);
                    }
                }
            } else if (i19 != 1) {
                if (i19 != 2) {
                    if (i19 != 3) {
                        int iMin = Math.min(zzenVar.zza(), this.zzs - this.zzj);
                        this.zzu.zzq(zzenVar, iMin);
                        int i26 = this.zzj + iMin;
                        this.zzj = i26;
                        int i27 = this.zzs;
                        if (i26 == i27) {
                            long j11 = this.zzt;
                            if (j11 != -9223372036854775807L) {
                                this.zzu.zzs(j11, 1, i27, 0, null);
                                this.zzt += this.zzv;
                            }
                            zzh();
                        }
                    } else {
                        if (zzk(zzenVar, this.zzc.zza, true != this.zzl ? 5 : 7)) {
                            this.zzc.zzj(0);
                            if (this.zzq) {
                                this.zzc.zzl(10);
                            } else {
                                int iZzd5 = this.zzc.zzd(2) + 1;
                                if (iZzd5 != 2) {
                                    zzee.zze("AdtsReader", "Detected audio object type: " + iZzd5 + ", but assuming AAC LC.");
                                }
                                this.zzc.zzl(5);
                                int iZzd6 = this.zzc.zzd(3);
                                int i28 = this.zzo;
                                byte[] bArr = {(byte) (((i28 >> 1) & 7) | 16), (byte) (((iZzd6 << 3) & ShapeTypes.CLOUD_CALLOUT) | ((i28 << 7) & 128))};
                                zzyr zzyrVarZza = zzys.zza(bArr);
                                zzad zzadVar = new zzad();
                                zzadVar.zzH(this.zzf);
                                zzadVar.zzS("audio/mp4a-latm");
                                zzadVar.zzx(zzyrVarZza.zzc);
                                zzadVar.zzw(zzyrVarZza.zzb);
                                zzadVar.zzT(zzyrVarZza.zza);
                                zzadVar.zzI(Collections.singletonList(bArr));
                                zzadVar.zzK(this.zze);
                                zzaf zzafVarZzY = zzadVar.zzY();
                                this.zzr = 1024000000 / ((long) zzafVarZzY.zzA);
                                this.zzg.zzk(zzafVarZzY);
                                this.zzq = true;
                            }
                            this.zzc.zzl(4);
                            int iZzd7 = this.zzc.zzd(13) - 7;
                            if (this.zzl) {
                                iZzd7 -= 2;
                            }
                            iZzj = iZzd7;
                            zzabbVar = this.zzg;
                            j10 = this.zzr;
                            i10 = 0;
                            zzj(zzabbVar, j10, i10, iZzj);
                        }
                    }
                } else if (zzk(zzenVar, this.zzd.zzH(), 10)) {
                    this.zzh.zzq(this.zzd, 10);
                    this.zzd.zzF(6);
                    zzabbVar = this.zzh;
                    j10 = 0;
                    iZzj = 10 + this.zzd.zzj();
                    i10 = 10;
                    zzj(zzabbVar, j10, i10, iZzj);
                }
            } else if (zzenVar.zza() != 0) {
                zzem zzemVar = this.zzc;
                zzemVar.zza[0] = zzenVar.zzH()[zzenVar.zzc()];
                zzemVar.zzj(2);
                int iZzd8 = this.zzc.zzd(4);
                int i29 = this.zzo;
                if (i29 == -1 || iZzd8 == i29) {
                    if (!this.zzm) {
                        this.zzm = true;
                        this.zzn = this.zzp;
                        this.zzo = iZzd8;
                    }
                    zzi();
                } else {
                    zzg();
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzb(zzzx zzzxVar, zzaiz zzaizVar) {
        zzaizVar.zzc();
        this.zzf = zzaizVar.zzb();
        zzabb zzabbVarZzv = zzzxVar.zzv(zzaizVar.zza(), 1);
        this.zzg = zzabbVarZzv;
        this.zzu = zzabbVarZzv;
        if (!this.zzb) {
            this.zzh = new zzzt();
            return;
        }
        zzaizVar.zzc();
        zzabb zzabbVarZzv2 = zzzxVar.zzv(zzaizVar.zza(), 5);
        this.zzh = zzabbVarZzv2;
        zzad zzadVar = new zzad();
        zzadVar.zzH(zzaizVar.zzb());
        zzadVar.zzS("application/id3");
        zzabbVarZzv2.zzk(zzadVar.zzY());
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzd(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.zzt = j10;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zze() {
        this.zzt = -9223372036854775807L;
        zzg();
    }
}
