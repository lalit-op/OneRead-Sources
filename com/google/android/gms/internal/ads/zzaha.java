package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes2.dex */
final class zzaha extends zzagy {
    private zzagz zza;
    private int zzb;
    private boolean zzc;
    private zzabg zzd;
    private zzabe zze;

    @Override // com.google.android.gms.internal.ads.zzagy
    public final long zza(zzen zzenVar) {
        if ((zzenVar.zzH()[0] & 1) == 1) {
            return -1L;
        }
        byte b10 = zzenVar.zzH()[0];
        zzagz zzagzVar = this.zza;
        zzdl.zzb(zzagzVar);
        int i10 = !zzagzVar.zzd[(b10 >> 1) & (FunctionEval.FunctionID.EXTERNAL_FUNC >>> (8 - zzagzVar.zze))].zza ? zzagzVar.zza.zze : zzagzVar.zza.zzf;
        int i11 = this.zzc ? (this.zzb + i10) / 4 : 0;
        if (zzenVar.zzb() < zzenVar.zzd() + 4) {
            byte[] bArrCopyOf = Arrays.copyOf(zzenVar.zzH(), zzenVar.zzd() + 4);
            zzenVar.zzD(bArrCopyOf, bArrCopyOf.length);
        } else {
            zzenVar.zzE(zzenVar.zzd() + 4);
        }
        long j10 = i11;
        byte[] bArrZzH = zzenVar.zzH();
        bArrZzH[zzenVar.zzd() - 4] = (byte) (j10 & 255);
        bArrZzH[zzenVar.zzd() - 3] = (byte) ((j10 >>> 8) & 255);
        bArrZzH[zzenVar.zzd() - 2] = (byte) ((j10 >>> 16) & 255);
        bArrZzH[zzenVar.zzd() - 1] = (byte) ((j10 >>> 24) & 255);
        this.zzc = true;
        this.zzb = i10;
        return j10;
    }

    @Override // com.google.android.gms.internal.ads.zzagy
    public final void zzb(boolean z10) {
        super.zzb(z10);
        if (z10) {
            this.zza = null;
            this.zzd = null;
            this.zze = null;
        }
        this.zzb = 0;
        this.zzc = false;
    }

    /* JADX WARN: Code duplicated, block: B:171:0x03f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:62:0x017e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0180  */
    /* JADX WARN: Code duplicated, block: B:64:0x0193  */
    @Override // com.google.android.gms.internal.ads.zzagy
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    public final boolean zzc(zzen zzenVar, long j10, zzagv zzagvVar) throws zzbu {
        zzagz zzagzVar;
        int i10;
        int iZzb;
        int i11;
        if (this.zza != null) {
            zzagvVar.zza.getClass();
            return false;
        }
        zzabg zzabgVar = this.zzd;
        if (zzabgVar != null) {
            zzabe zzabeVar = this.zze;
            if (zzabeVar == null) {
                this.zze = zzabh.zzc(zzenVar, true, true);
            } else {
                byte[] bArr = new byte[zzenVar.zzd()];
                System.arraycopy(zzenVar.zzH(), 0, bArr, 0, zzenVar.zzd());
                int i12 = zzabgVar.zza;
                int i13 = 5;
                zzabh.zzd(5, zzenVar, false);
                int iZzk = zzenVar.zzk() + 1;
                zzabd zzabdVar = new zzabd(zzenVar.zzH());
                zzabdVar.zzc(zzenVar.zzc() * 8);
                int i14 = 0;
                while (i14 < iZzk) {
                    if (zzabdVar.zzb(24) != 5653314) {
                        throw zzbu.zza("expected code book to start with [0x56, 0x43, 0x42] at " + zzabdVar.zza(), null);
                    }
                    int iZzb2 = zzabdVar.zzb(16);
                    int iZzb3 = zzabdVar.zzb(24);
                    long[] jArr = new long[iZzb3];
                    long jFloor = 0;
                    if (zzabdVar.zzd()) {
                        i11 = iZzk;
                        int iZzb4 = zzabdVar.zzb(5) + 1;
                        int i15 = 0;
                        while (i15 < iZzb3) {
                            int iZzb5 = zzabdVar.zzb(zzabh.zza(iZzb3 - i15));
                            int i16 = 0;
                            while (i16 < iZzb5 && i15 < iZzb3) {
                                jArr[i15] = iZzb4;
                                i15++;
                                i16++;
                                zzabeVar = zzabeVar;
                                bArr = bArr;
                            }
                            iZzb4++;
                            zzabeVar = zzabeVar;
                            bArr = bArr;
                        }
                    } else {
                        boolean zZzd = zzabdVar.zzd();
                        int i17 = 0;
                        while (i17 < iZzb3) {
                            if (!zZzd) {
                                iZzk = iZzk;
                                jArr[i17] = zzabdVar.zzb(5) + 1;
                            } else if (zzabdVar.zzd()) {
                                jArr[i17] = zzabdVar.zzb(i13) + 1;
                            } else {
                                jArr[i17] = 0;
                            }
                            i17++;
                            iZzk = iZzk;
                            i13 = 5;
                        }
                        i11 = iZzk;
                    }
                    zzabe zzabeVar2 = zzabeVar;
                    byte[] bArr2 = bArr;
                    int iZzb6 = zzabdVar.zzb(4);
                    if (iZzb6 > 2) {
                        throw zzbu.zza("lookup type greater than 2 not decodable: " + iZzb6, null);
                    }
                    if (iZzb6 == 1) {
                        zzabdVar.zzc(32);
                        zzabdVar.zzc(32);
                        int iZzb7 = zzabdVar.zzb(4) + 1;
                        zzabdVar.zzc(1);
                        if (iZzb6 == 1) {
                            jFloor = ((long) iZzb3) * ((long) iZzb2);
                        } else if (iZzb2 != 0) {
                            jFloor = (long) Math.floor(Math.pow(iZzb3, 1.0d / ((double) iZzb2)));
                        }
                        zzabdVar.zzc((int) (((long) iZzb7) * jFloor));
                    } else if (iZzb6 == 2) {
                        iZzb6 = 2;
                        zzabdVar.zzc(32);
                        zzabdVar.zzc(32);
                        int iZzb8 = zzabdVar.zzb(4) + 1;
                        zzabdVar.zzc(1);
                        if (iZzb6 == 1) {
                            jFloor = ((long) iZzb3) * ((long) iZzb2);
                        } else if (iZzb2 != 0) {
                            jFloor = (long) Math.floor(Math.pow(iZzb3, 1.0d / ((double) iZzb2)));
                        }
                        zzabdVar.zzc((int) (((long) iZzb8) * jFloor));
                    }
                    i14++;
                    zzabeVar = zzabeVar2;
                    iZzk = i11;
                    bArr = bArr2;
                    i13 = 5;
                }
                zzabe zzabeVar3 = zzabeVar;
                byte[] bArr3 = bArr;
                int i18 = 6;
                int iZzb9 = zzabdVar.zzb(6) + 1;
                for (int i19 = 0; i19 < iZzb9; i19++) {
                    if (zzabdVar.zzb(16) != 0) {
                        throw zzbu.zza("placeholder of time domain transforms not zeroed out", null);
                    }
                }
                int i20 = 1;
                int iZzb10 = zzabdVar.zzb(6) + 1;
                int i21 = 0;
                while (true) {
                    int i22 = 3;
                    if (i21 >= iZzb10) {
                        int i23 = 1;
                        int iZzb11 = zzabdVar.zzb(i18) + 1;
                        int i24 = 0;
                        while (i24 < iZzb11) {
                            if (zzabdVar.zzb(16) > 2) {
                                throw zzbu.zza("residueType greater than 2 is not decodable", null);
                            }
                            zzabdVar.zzc(24);
                            zzabdVar.zzc(24);
                            zzabdVar.zzc(24);
                            int iZzb12 = zzabdVar.zzb(i18) + i23;
                            int i25 = 8;
                            zzabdVar.zzc(8);
                            int[] iArr = new int[iZzb12];
                            for (int i26 = 0; i26 < iZzb12; i26++) {
                                iArr[i26] = ((zzabdVar.zzd() ? zzabdVar.zzb(5) : 0) * 8) + zzabdVar.zzb(3);
                            }
                            int i27 = 0;
                            while (i27 < iZzb12) {
                                int i28 = 0;
                                while (i28 < i25) {
                                    if ((iArr[i27] & (1 << i28)) != 0) {
                                        zzabdVar.zzc(i25);
                                    }
                                    i28++;
                                    i25 = 8;
                                }
                                i27++;
                                i25 = 8;
                            }
                            i24++;
                            i18 = 6;
                            i23 = 1;
                        }
                        int iZzb13 = zzabdVar.zzb(i18) + 1;
                        for (int i29 = 0; i29 < iZzb13; i29++) {
                            int iZzb14 = zzabdVar.zzb(16);
                            if (iZzb14 != 0) {
                                zzee.zzb("VorbisUtil", "mapping type other than 0 not supported: " + iZzb14);
                            } else {
                                if (zzabdVar.zzd()) {
                                    i10 = 1;
                                    iZzb = zzabdVar.zzb(4) + 1;
                                } else {
                                    i10 = 1;
                                    iZzb = 1;
                                }
                                if (zzabdVar.zzd()) {
                                    int iZzb15 = zzabdVar.zzb(8) + i10;
                                    for (int i30 = 0; i30 < iZzb15; i30++) {
                                        int i31 = i12 - 1;
                                        zzabdVar.zzc(zzabh.zza(i31));
                                        zzabdVar.zzc(zzabh.zza(i31));
                                    }
                                }
                                if (zzabdVar.zzb(2) != 0) {
                                    throw zzbu.zza("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (iZzb > 1) {
                                    for (int i32 = 0; i32 < i12; i32++) {
                                        zzabdVar.zzc(4);
                                    }
                                }
                                for (int i33 = 0; i33 < iZzb; i33++) {
                                    zzabdVar.zzc(8);
                                    zzabdVar.zzc(8);
                                    zzabdVar.zzc(8);
                                }
                            }
                        }
                        int iZzb16 = zzabdVar.zzb(6) + 1;
                        zzabf[] zzabfVarArr = new zzabf[iZzb16];
                        for (int i34 = 0; i34 < iZzb16; i34++) {
                            zzabfVarArr[i34] = new zzabf(zzabdVar.zzd(), zzabdVar.zzb(16), zzabdVar.zzb(16), zzabdVar.zzb(8));
                        }
                        if (!zzabdVar.zzd()) {
                            throw zzbu.zza("framing bit after modes not set as expected", null);
                        }
                        zzagzVar = new zzagz(zzabgVar, zzabeVar3, bArr3, zzabfVarArr, zzabh.zza(iZzb16 - 1));
                        break;
                    }
                    int iZzb17 = zzabdVar.zzb(16);
                    if (iZzb17 == 0) {
                        int i35 = 8;
                        zzabdVar.zzc(8);
                        zzabdVar.zzc(16);
                        zzabdVar.zzc(16);
                        zzabdVar.zzc(6);
                        zzabdVar.zzc(8);
                        int iZzb18 = zzabdVar.zzb(4) + 1;
                        int i36 = 0;
                        while (i36 < iZzb18) {
                            zzabdVar.zzc(i35);
                            i36++;
                            i35 = 8;
                        }
                    } else {
                        if (iZzb17 != i20) {
                            throw zzbu.zza("floor type greater than 1 not decodable: " + iZzb17, null);
                        }
                        int iZzb19 = zzabdVar.zzb(5);
                        int[] iArr2 = new int[iZzb19];
                        int i37 = -1;
                        for (int i38 = 0; i38 < iZzb19; i38++) {
                            int iZzb20 = zzabdVar.zzb(4);
                            iArr2[i38] = iZzb20;
                            if (iZzb20 > i37) {
                                i37 = iZzb20;
                            }
                        }
                        int i39 = i37 + 1;
                        int[] iArr3 = new int[i39];
                        int i40 = 0;
                        while (i40 < i39) {
                            iArr3[i40] = zzabdVar.zzb(i22) + 1;
                            int iZzb21 = zzabdVar.zzb(2);
                            int i41 = 8;
                            if (iZzb21 > 0) {
                                zzabdVar.zzc(8);
                            }
                            int i42 = 0;
                            for (int i43 = 1; i42 < (i43 << iZzb21); i43 = 1) {
                                zzabdVar.zzc(i41);
                                i42++;
                                i41 = 8;
                            }
                            i40++;
                            i22 = 3;
                        }
                        zzabdVar.zzc(2);
                        int iZzb22 = zzabdVar.zzb(4);
                        int i44 = 0;
                        int i45 = 0;
                        for (int i46 = 0; i46 < iZzb19; i46++) {
                            i44 += iArr3[iArr2[i46]];
                            while (i45 < i44) {
                                zzabdVar.zzc(iZzb22);
                                i45++;
                            }
                        }
                    }
                    i21++;
                    i18 = 6;
                    i20 = 1;
                }
            }
            this.zza = zzagzVar;
            if (zzagzVar == null) {
                return true;
            }
            zzabg zzabgVar2 = zzagzVar.zza;
            ArrayList arrayList = new ArrayList();
            arrayList.add(zzabgVar2.zzg);
            arrayList.add(zzagzVar.zzc);
            zzbq zzbqVarZzb = zzabh.zzb(zzfqk.zzn(zzagzVar.zzb.zzb));
            zzad zzadVar = new zzad();
            zzadVar.zzS("audio/vorbis");
            zzadVar.zzv(zzabgVar2.zzd);
            zzadVar.zzO(zzabgVar2.zzc);
            zzadVar.zzw(zzabgVar2.zza);
            zzadVar.zzT(zzabgVar2.zzb);
            zzadVar.zzI(arrayList);
            zzadVar.zzM(zzbqVarZzb);
            zzagvVar.zza = zzadVar.zzY();
            return true;
        }
        zzabh.zzd(1, zzenVar, false);
        int iZzh = zzenVar.zzh();
        int iZzk2 = zzenVar.zzk();
        int iZzh2 = zzenVar.zzh();
        int iZzg = zzenVar.zzg();
        int i47 = iZzg <= 0 ? -1 : iZzg;
        int iZzg2 = zzenVar.zzg();
        int i48 = iZzg2 <= 0 ? -1 : iZzg2;
        int iZzg3 = zzenVar.zzg();
        int i49 = iZzg3 <= 0 ? -1 : iZzg3;
        int iZzk3 = zzenVar.zzk();
        this.zzd = new zzabg(iZzh, iZzk2, iZzh2, i47, i48, i49, (int) Math.pow(2.0d, iZzk3 & 15), (int) Math.pow(2.0d, (iZzk3 & 240) >> 4), 1 == (zzenVar.zzk() & 1), Arrays.copyOf(zzenVar.zzH(), zzenVar.zzd()));
        zzagzVar = null;
        this.zza = zzagzVar;
        if (zzagzVar == null) {
            return true;
        }
        zzabg zzabgVar3 = zzagzVar.zza;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(zzabgVar3.zzg);
        arrayList2.add(zzagzVar.zzc);
        zzbq zzbqVarZzb2 = zzabh.zzb(zzfqk.zzn(zzagzVar.zzb.zzb));
        zzad zzadVar2 = new zzad();
        zzadVar2.zzS("audio/vorbis");
        zzadVar2.zzv(zzabgVar3.zzd);
        zzadVar2.zzO(zzabgVar3.zzc);
        zzadVar2.zzw(zzabgVar3.zza);
        zzadVar2.zzT(zzabgVar3.zzb);
        zzadVar2.zzI(arrayList2);
        zzadVar2.zzM(zzbqVarZzb2);
        zzagvVar.zza = zzadVar2.zzY();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzagy
    public final void zzi(long j10) {
        super.zzi(j10);
        this.zzc = j10 != 0;
        zzabg zzabgVar = this.zzd;
        this.zzb = zzabgVar != null ? zzabgVar.zze : 0;
    }
}
