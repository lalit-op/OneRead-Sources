package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ContentTypes;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class zzado {
    public static final zzadm zza = new zzadm() { // from class: com.google.android.gms.internal.ads.zzadl
    };

    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:34:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00af  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00e9 A[SYNTHETIC] */
    public static final zzbq zza(byte[] bArr, int i10, zzadm zzadmVar, zzacp zzacpVar) throws Throwable {
        String strB;
        boolean z10;
        zzadn zzadnVar;
        int i11;
        int iZze;
        zzadp zzadpVarZzf;
        ArrayList arrayList = new ArrayList();
        zzen zzenVar = new zzen(bArr, i10);
        boolean z11 = false;
        if (zzenVar.zza() < 10) {
            strB = "Data too short to be an ID3 tag";
        } else {
            int iZzm = zzenVar.zzm();
            if (iZzm == 4801587) {
                int iZzk = zzenVar.zzk();
                zzenVar.zzG(1);
                int iZzk2 = zzenVar.zzk();
                int iZzj = zzenVar.zzj();
                if (iZzk != 2) {
                    if (iZzk == 3) {
                        if ((iZzk2 & 64) != 0) {
                            int iZze2 = zzenVar.zze();
                            zzenVar.zzG(iZze2);
                            iZzj -= iZze2 + 4;
                        }
                    } else if (iZzk == 4) {
                        if ((iZzk2 & 64) != 0) {
                            int iZzj2 = zzenVar.zzj();
                            zzenVar.zzG(iZzj2 - 4);
                            iZzj -= iZzj2;
                        }
                        if ((iZzk2 & 16) != 0) {
                            iZzj -= 10;
                        }
                    } else {
                        strB = alldocumentreader.office.viewer.filereader.utils.d.b("Skipped ID3 tag with unsupported majorVersion=", iZzk);
                    }
                    if (iZzk < 4) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    zzadnVar = new zzadn(iZzk, z10, iZzj);
                } else if ((iZzk2 & 64) != 0) {
                    strB = "Skipped ID3 tag with majorVersion=2 and undefined compression scheme";
                } else {
                    if (iZzk < 4 || (iZzk2 & 128) == 0) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    zzadnVar = new zzadn(iZzk, z10, iZzj);
                }
                if (zzadnVar == null) {
                    return null;
                }
                int iZzc = zzenVar.zzc();
                i11 = zzadnVar.zza == 2 ? 6 : 10;
                iZze = zzadnVar.zzc;
                if (zzadnVar.zzb) {
                    iZze = zze(zzenVar, zzadnVar.zzc);
                }
                zzenVar.zzE(iZzc + iZze);
                if (!zzk(zzenVar, zzadnVar.zza, i11, false)) {
                    if (zzadnVar.zza == 4 || !zzk(zzenVar, 4, i11, true)) {
                        zzee.zze("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + zzadnVar.zza);
                        return null;
                    }
                    z11 = true;
                }
                while (zzenVar.zza() >= i11) {
                    zzadpVarZzf = zzf(zzadnVar.zza, zzenVar, z11, i11, zzadmVar);
                    if (zzadpVarZzf != null) {
                        arrayList.add(zzadpVarZzf);
                    }
                }
                return new zzbq(arrayList);
            }
            strB = "Unexpected first three bytes of ID3 tag header: 0x".concat(String.valueOf(String.format("%06X", Integer.valueOf(iZzm))));
        }
        zzee.zze("Id3Decoder", strB);
        zzadnVar = null;
        if (zzadnVar == null) {
            return null;
        }
        int iZzc2 = zzenVar.zzc();
        if (zzadnVar.zza == 2) {
        }
        iZze = zzadnVar.zzc;
        if (zzadnVar.zzb) {
            iZze = zze(zzenVar, zzadnVar.zzc);
        }
        zzenVar.zzE(iZzc2 + iZze);
        if (!zzk(zzenVar, zzadnVar.zza, i11, false)) {
            if (zzadnVar.zza == 4) {
            }
            zzee.zze("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + zzadnVar.zza);
            return null;
        }
        while (zzenVar.zza() >= i11) {
            zzadpVarZzf = zzf(zzadnVar.zza, zzenVar, z11, i11, zzadmVar);
            if (zzadpVarZzf != null) {
                arrayList.add(zzadpVarZzf);
            }
        }
        return new zzbq(arrayList);
    }

    private static int zzb(int i10) {
        return (i10 == 0 || i10 == 3) ? 1 : 2;
    }

    private static int zzc(byte[] bArr, int i10, int i11) {
        int iZzd = zzd(bArr, i10);
        if (i11 == 0 || i11 == 3) {
            return iZzd;
        }
        while (true) {
            int length = bArr.length;
            if (iZzd >= length - 1) {
                return length;
            }
            if ((iZzd - i10) % 2 == 0 && bArr[iZzd + 1] == 0) {
                return iZzd;
            }
            iZzd = zzd(bArr, iZzd + 1);
        }
    }

    private static int zzd(byte[] bArr, int i10) {
        while (true) {
            int length = bArr.length;
            if (i10 >= length) {
                return length;
            }
            if (bArr[i10] == 0) {
                return i10;
            }
            i10++;
        }
    }

    private static int zze(zzen zzenVar, int i10) {
        byte[] bArrZzH = zzenVar.zzH();
        int iZzc = zzenVar.zzc();
        int i11 = iZzc;
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iZzc + i10) {
                return i10;
            }
            if ((bArrZzH[i11] & 255) == 255 && bArrZzH[i12] == 0) {
                System.arraycopy(bArrZzH, i11 + 2, bArrZzH, i12, (i10 - (i11 - iZzc)) - 2);
                i10--;
            }
            i11 = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:141:0x027b A[Catch: all -> 0x0513, TryCatch #0 {all -> 0x0513, blocks: (B:222:0x04ee, B:123:0x0212, B:139:0x0269, B:141:0x027b, B:148:0x02bc, B:145:0x029d, B:147:0x02b6, B:160:0x02fe, B:169:0x0345, B:172:0x037a, B:175:0x038b, B:176:0x0393, B:178:0x0399, B:180:0x03a0, B:181:0x03a4, B:188:0x03c6, B:192:0x03f3, B:194:0x03fd, B:195:0x0430, B:196:0x043c, B:198:0x0442, B:200:0x0449, B:201:0x044d, B:205:0x0462, B:214:0x048d, B:216:0x04b7, B:217:0x04c6, B:220:0x04dd), top: B:234:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0299  */
    /* JADX WARN: Code duplicated, block: B:145:0x029d A[Catch: all -> 0x0513, TryCatch #0 {all -> 0x0513, blocks: (B:222:0x04ee, B:123:0x0212, B:139:0x0269, B:141:0x027b, B:148:0x02bc, B:145:0x029d, B:147:0x02b6, B:160:0x02fe, B:169:0x0345, B:172:0x037a, B:175:0x038b, B:176:0x0393, B:178:0x0399, B:180:0x03a0, B:181:0x03a4, B:188:0x03c6, B:192:0x03f3, B:194:0x03fd, B:195:0x0430, B:196:0x043c, B:198:0x0442, B:200:0x0449, B:201:0x044d, B:205:0x0462, B:214:0x048d, B:216:0x04b7, B:217:0x04c6, B:220:0x04dd), top: B:234:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:147:0x02b6 A[Catch: all -> 0x0513, TryCatch #0 {all -> 0x0513, blocks: (B:222:0x04ee, B:123:0x0212, B:139:0x0269, B:141:0x027b, B:148:0x02bc, B:145:0x029d, B:147:0x02b6, B:160:0x02fe, B:169:0x0345, B:172:0x037a, B:175:0x038b, B:176:0x0393, B:178:0x0399, B:180:0x03a0, B:181:0x03a4, B:188:0x03c6, B:192:0x03f3, B:194:0x03fd, B:195:0x0430, B:196:0x043c, B:198:0x0442, B:200:0x0449, B:201:0x044d, B:205:0x0462, B:214:0x048d, B:216:0x04b7, B:217:0x04c6, B:220:0x04dd), top: B:234:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:149:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:163:0x0339 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x033b  */
    /* JADX WARN: Code duplicated, block: B:183:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:206:0x0473  */
    /* JADX WARN: Code duplicated, block: B:208:0x047b  */
    /* JADX WARN: Code duplicated, block: B:210:0x0481  */
    /* JADX WARN: Code duplicated, block: B:212:0x0489  */
    /* JADX WARN: Code duplicated, block: B:218:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:219:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:222:0x04ee A[Catch: all -> 0x0513, TRY_LEAVE, TryCatch #0 {all -> 0x0513, blocks: (B:222:0x04ee, B:123:0x0212, B:139:0x0269, B:141:0x027b, B:148:0x02bc, B:145:0x029d, B:147:0x02b6, B:160:0x02fe, B:169:0x0345, B:172:0x037a, B:175:0x038b, B:176:0x0393, B:178:0x0399, B:180:0x03a0, B:181:0x03a4, B:188:0x03c6, B:192:0x03f3, B:194:0x03fd, B:195:0x0430, B:196:0x043c, B:198:0x0442, B:200:0x0449, B:201:0x044d, B:205:0x0462, B:214:0x048d, B:216:0x04b7, B:217:0x04c6, B:220:0x04dd), top: B:234:0x00ed }] */
    /* JADX WARN: Instruction removed from duplicated block: B:222:0x04ee, please report this as an issue */
    private static zzadp zzf(int i10, zzen zzenVar, boolean z10, int i11, zzadm zzadmVar) throws Throwable {
        int iZzn;
        int i12;
        boolean z11;
        int i13;
        boolean z12;
        boolean z13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z14;
        byte[] bArr;
        int iZzd;
        String strZza;
        int iZzk = zzenVar.zzk();
        int iZzk2 = zzenVar.zzk();
        int iZzk3 = zzenVar.zzk();
        int iZzk4 = i10 >= 3 ? zzenVar.zzk() : 0;
        if (i10 == 4) {
            iZzn = zzenVar.zzn();
            if (!z10) {
                iZzn = ((iZzn >> 24) << 21) | (iZzn & FunctionEval.FunctionID.EXTERNAL_FUNC) | (((iZzn >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC) << 7) | (((iZzn >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC) << 14);
            }
        } else {
            iZzn = i10 == 3 ? zzenVar.zzn() : zzenVar.zzm();
        }
        int iZzo = i10 >= 3 ? zzenVar.zzo() : 0;
        zzadp zzadcVar = null;
        if (iZzk != 0 || iZzk2 != 0 || iZzk3 != 0 || iZzk4 != 0 || iZzn != 0 || iZzo != 0) {
            int iZzc = zzenVar.zzc() + iZzn;
            String str = "Id3Decoder";
            if (iZzc <= zzenVar.zzd()) {
                if (zzadmVar != null) {
                    zzenVar.zzF(iZzc);
                    return null;
                }
                if (i10 == 3) {
                    i12 = (iZzo & 128) != 0 ? 1 : 0;
                    boolean z15 = (iZzo & 64) != 0;
                    z11 = (iZzo & 32) != 0;
                    z12 = z15;
                    z13 = false;
                    i13 = i12;
                } else if (i10 == 4) {
                    boolean z16 = (iZzo & 64) != 0;
                    i13 = (iZzo & 8) != 0 ? 1 : 0;
                    z12 = (iZzo & 4) != 0;
                    z13 = (iZzo & 2) != 0;
                    int i18 = iZzo & 1;
                    z11 = z16;
                    i12 = i18;
                } else {
                    i12 = 0;
                    z11 = false;
                    i13 = 0;
                    z12 = false;
                    z13 = false;
                }
                if (i13 != 0 || z12) {
                    zzee.zze("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
                    zzenVar.zzF(iZzc);
                    return null;
                }
                if (z11) {
                    zzenVar.zzG(1);
                    iZzn--;
                }
                if (i12 != 0) {
                    zzenVar.zzG(4);
                    iZzn -= 4;
                }
                if (z13) {
                    iZzn = zze(zzenVar, iZzn);
                }
                try {
                    try {
                        if (iZzk != 84 || iZzk2 != 88 || iZzk3 != 88 || (i10 != 2 && iZzk4 != 88)) {
                            if (iZzk == 84) {
                                String strZzi = zzi(i10, 84, iZzk2, iZzk3, iZzk4);
                                if (iZzn > 0) {
                                    int iZzk5 = zzenVar.zzk();
                                    int i19 = iZzn - 1;
                                    byte[] bArr2 = new byte[i19];
                                    zzenVar.zzB(bArr2, 0, i19);
                                    zzadcVar = new zzadx(strZzi, null, zzg(bArr2, iZzk5, 0));
                                }
                                i16 = iZzk4;
                                iZzc = iZzc;
                                if (zzadcVar == null) {
                                    zzee.zze(str, "Failed to decode frame: id=" + zzi(i10, iZzk, iZzk2, iZzk3, i16) + ", frameSize=" + iZzn);
                                }
                                zzenVar.zzF(iZzc);
                                return zzadcVar;
                            }
                            if (iZzk != 87) {
                                i14 = iZzk;
                            } else if (iZzk2 != 88 || iZzk3 != 88 || (i10 != 2 && iZzk4 != 88)) {
                                i14 = 87;
                            } else if (iZzn > 0) {
                                int iZzk6 = zzenVar.zzk();
                                int i20 = iZzn - 1;
                                byte[] bArr3 = new byte[i20];
                                zzenVar.zzB(bArr3, 0, i20);
                                int iZzc2 = zzc(bArr3, 0, iZzk6);
                                String str2 = new String(bArr3, 0, iZzc2, zzj(iZzk6));
                                int iZzb = iZzc2 + zzb(iZzk6);
                                zzadcVar = new zzadz("WXXX", str2, zzh(bArr3, iZzb, zzd(bArr3, iZzb), zzfnh.zzb));
                            }
                            if (i14 != 87) {
                                if (i14 == 80) {
                                    if (iZzk2 == 82 && iZzk3 == 73 && iZzk4 == 86) {
                                        byte[] bArr4 = new byte[iZzn];
                                        zzenVar.zzB(bArr4, 0, iZzn);
                                        int iZzd2 = zzd(bArr4, 0);
                                        zzadcVar = new zzadv(new String(bArr4, 0, iZzd2, zzfnh.zzb), zzl(bArr4, iZzd2 + 1, iZzn));
                                    } else {
                                        i14 = 80;
                                    }
                                }
                                if (i14 == 71) {
                                    if (iZzk2 == 69 && iZzk3 == 79 && (iZzk4 == 66 || i10 == 2)) {
                                        int iZzk7 = zzenVar.zzk();
                                        Charset charsetZzj = zzj(iZzk7);
                                        int i21 = iZzn - 1;
                                        byte[] bArr5 = new byte[i21];
                                        zzenVar.zzB(bArr5, 0, i21);
                                        int iZzd3 = zzd(bArr5, 0);
                                        iZzc = iZzc;
                                        String str3 = new String(bArr5, 0, iZzd3, zzfnh.zzb);
                                        int i22 = iZzd3 + 1;
                                        int iZzc3 = zzc(bArr5, i22, iZzk7);
                                        String strZzh = zzh(bArr5, i22, iZzc3, charsetZzj);
                                        int iZzb2 = iZzc3 + zzb(iZzk7);
                                        int iZzc4 = zzc(bArr5, iZzb2, iZzk7);
                                        iZzk = iZzk;
                                        str = "Id3Decoder";
                                        zzadcVar = new zzadk(str3, strZzh, zzh(bArr5, iZzb2, iZzc4, charsetZzj), zzl(bArr5, iZzc4 + zzb(iZzk7), i21));
                                    } else {
                                        i14 = 71;
                                    }
                                    i16 = iZzk4;
                                    if (zzadcVar == null) {
                                        zzee.zze(str, "Failed to decode frame: id=" + zzi(i10, iZzk, iZzk2, iZzk3, i16) + ", frameSize=" + iZzn);
                                    }
                                    zzenVar.zzF(iZzc);
                                    return zzadcVar;
                                }
                                if (i10 == 2) {
                                    if (i14 == 80 && iZzk2 == 73 && iZzk3 == 67) {
                                        int iZzk8 = zzenVar.zzk();
                                        Charset charsetZzj2 = zzj(iZzk8);
                                        int i23 = iZzn - 1;
                                        bArr = new byte[i23];
                                        zzenVar.zzB(bArr, 0, i23);
                                        if (i10 == 2) {
                                            strZza = "image/".concat(String.valueOf(zzfnb.zza(new String(bArr, 0, 3, zzfnh.zzb))));
                                            if ("image/jpg".equals(strZza)) {
                                                strZza = ContentTypes.IMAGE_JPEG;
                                            }
                                            iZzd = 2;
                                        } else {
                                            iZzd = zzd(bArr, 0);
                                            strZza = zzfnb.zza(new String(bArr, 0, iZzd, zzfnh.zzb));
                                            if (strZza.indexOf(47) == -1) {
                                                strZza = "image/".concat(strZza);
                                            }
                                        }
                                        int i24 = bArr[iZzd + 1] & 255;
                                        int i25 = iZzd + 2;
                                        int iZzc5 = zzc(bArr, i25, iZzk8);
                                        str = "Id3Decoder";
                                        iZzk = iZzk;
                                        zzadcVar = new zzada(strZza, new String(bArr, i25, iZzc5 - i25, charsetZzj2), i24, zzl(bArr, iZzc5 + zzb(iZzk8), i23));
                                    } else {
                                        iZzk = iZzk;
                                        str = "Id3Decoder";
                                        if (i14 != 67 && iZzk2 == 79 && iZzk3 == 77 && (iZzk4 == 77 || i10 == 2)) {
                                            if (iZzn < 4) {
                                                iZzk2 = iZzk2;
                                                iZzk3 = iZzk3;
                                                i16 = iZzk4;
                                                zzadcVar = null;
                                            } else {
                                                int iZzk9 = zzenVar.zzk();
                                                Charset charsetZzj3 = zzj(iZzk9);
                                                byte[] bArr6 = new byte[3];
                                                zzenVar.zzB(bArr6, 0, 3);
                                                String str4 = new String(bArr6, 0, 3);
                                                int i26 = iZzn - 4;
                                                byte[] bArr7 = new byte[i26];
                                                zzenVar.zzB(bArr7, 0, i26);
                                                int iZzc6 = zzc(bArr7, 0, iZzk9);
                                                String str5 = new String(bArr7, 0, iZzc6, charsetZzj3);
                                                int iZzb3 = iZzc6 + zzb(iZzk9);
                                                zzadcVar = new zzadi(str4, str5, zzh(bArr7, iZzb3, zzc(bArr7, iZzb3, iZzk9), charsetZzj3));
                                            }
                                        } else if (i14 != 67 && iZzk2 == 72 && iZzk3 == 65 && iZzk4 == 80) {
                                            int iZzc7 = zzenVar.zzc();
                                            int iZzd4 = zzd(zzenVar.zzH(), iZzc7);
                                            String str6 = new String(zzenVar.zzH(), iZzc7, iZzd4 - iZzc7, zzfnh.zzb);
                                            zzenVar.zzF(iZzd4 + 1);
                                            int iZze = zzenVar.zze();
                                            int iZze2 = zzenVar.zze();
                                            long jZzs = zzenVar.zzs();
                                            if (jZzs == 4294967295L) {
                                                jZzs = -1;
                                            }
                                            long j10 = jZzs;
                                            long jZzs2 = zzenVar.zzs();
                                            if (jZzs2 == 4294967295L) {
                                                jZzs2 = -1;
                                            }
                                            long j11 = jZzs2;
                                            ArrayList arrayList = new ArrayList();
                                            int i27 = iZzc7 + iZzn;
                                            while (zzenVar.zzc() < i27) {
                                                zzadp zzadpVarZzf = zzf(i10, zzenVar, z10, i11, null);
                                                if (zzadpVarZzf != null) {
                                                    arrayList.add(zzadpVarZzf);
                                                }
                                            }
                                            zzadcVar = new zzade(str6, iZze, iZze2, j10, j11, (zzadp[]) arrayList.toArray(new zzadp[0]));
                                        } else if (i14 != 67 && iZzk2 == 84 && iZzk3 == 79 && iZzk4 == 67) {
                                            int iZzc8 = zzenVar.zzc();
                                            int iZzd5 = zzd(zzenVar.zzH(), iZzc8);
                                            String str7 = new String(zzenVar.zzH(), iZzc8, iZzd5 - iZzc8, zzfnh.zzb);
                                            zzenVar.zzF(iZzd5 + 1);
                                            int iZzk10 = zzenVar.zzk();
                                            if ((iZzk10 & 2) != 0) {
                                                i17 = 1;
                                                z14 = true;
                                            } else {
                                                i17 = 1;
                                                z14 = false;
                                            }
                                            int i28 = iZzk10 & i17;
                                            int iZzk11 = zzenVar.zzk();
                                            String[] strArr = new String[iZzk11];
                                            int i29 = 0;
                                            while (i29 < iZzk11) {
                                                int iZzc9 = zzenVar.zzc();
                                                int iZzd6 = zzd(zzenVar.zzH(), iZzc9);
                                                strArr[i29] = new String(zzenVar.zzH(), iZzc9, iZzd6 - iZzc9, zzfnh.zzb);
                                                zzenVar.zzF(iZzd6 + 1);
                                                i29++;
                                                iZzk11 = iZzk11;
                                                iZzk4 = iZzk4;
                                                iZzk3 = iZzk3;
                                                iZzk2 = iZzk2;
                                            }
                                            int i30 = iZzk2;
                                            int i31 = iZzk3;
                                            int i32 = iZzk4;
                                            ArrayList arrayList2 = new ArrayList();
                                            int i33 = iZzc8 + iZzn;
                                            while (zzenVar.zzc() < i33) {
                                                zzadp zzadpVarZzf2 = zzf(i10, zzenVar, z10, i11, null);
                                                if (zzadpVarZzf2 != null) {
                                                    arrayList2.add(zzadpVarZzf2);
                                                }
                                            }
                                            zzadcVar = new zzadg(str7, z14, 1 == i28, strArr, (zzadp[]) arrayList2.toArray(new zzadp[0]));
                                            i16 = i32;
                                            iZzk3 = i31;
                                            iZzk2 = i30;
                                        } else {
                                            i15 = iZzk4;
                                            if (i14 == 77) {
                                                iZzk2 = iZzk2;
                                                if (iZzk2 == 76) {
                                                    iZzk3 = iZzk3;
                                                    i16 = i15;
                                                    if (iZzk3 != 76 && i16 == 84) {
                                                        int iZzo2 = zzenVar.zzo();
                                                        int iZzm = zzenVar.zzm();
                                                        int iZzm2 = zzenVar.zzm();
                                                        int iZzk12 = zzenVar.zzk();
                                                        int iZzk13 = zzenVar.zzk();
                                                        zzem zzemVar = new zzem();
                                                        zzemVar.zzh(zzenVar);
                                                        int i34 = ((iZzn - 10) * 8) / (iZzk12 + iZzk13);
                                                        int[] iArr = new int[i34];
                                                        int[] iArr2 = new int[i34];
                                                        for (int i35 = 0; i35 < i34; i35++) {
                                                            int iZzd7 = zzemVar.zzd(iZzk12);
                                                            int iZzd8 = zzemVar.zzd(iZzk13);
                                                            iArr[i35] = iZzd7;
                                                            iArr2[i35] = iZzd8;
                                                        }
                                                        zzadcVar = new zzadt(iZzo2, iZzm, iZzm2, iArr, iArr2);
                                                    }
                                                } else {
                                                    i16 = i15;
                                                    iZzk3 = iZzk3;
                                                }
                                            } else {
                                                i16 = i15;
                                                iZzk3 = iZzk3;
                                                iZzk2 = iZzk2;
                                            }
                                            String strZzi2 = zzi(i10, i14, iZzk2, iZzk3, i16);
                                            byte[] bArr8 = new byte[iZzn];
                                            zzenVar.zzB(bArr8, 0, iZzn);
                                            zzadcVar = new zzadc(strZzi2, bArr8);
                                        }
                                    }
                                    if (zzadcVar == null) {
                                        zzee.zze(str, "Failed to decode frame: id=" + zzi(i10, iZzk, iZzk2, iZzk3, i16) + ", frameSize=" + iZzn);
                                    }
                                    zzenVar.zzF(iZzc);
                                    return zzadcVar;
                                }
                                if (i14 != 65 || iZzk2 != 80 || iZzk3 != 73 || iZzk4 != 67) {
                                    iZzk = iZzk;
                                    str = "Id3Decoder";
                                    if (i14 != 67) {
                                        if (i14 != 67) {
                                        }
                                        if (i14 != 67) {
                                            i15 = iZzk4;
                                            if (i14 == 77) {
                                                iZzk2 = iZzk2;
                                                if (iZzk2 == 76) {
                                                    iZzk3 = iZzk3;
                                                    i16 = i15;
                                                    if (iZzk3 != 76) {
                                                    }
                                                } else {
                                                    i16 = i15;
                                                    iZzk3 = iZzk3;
                                                }
                                            } else {
                                                i16 = i15;
                                                iZzk3 = iZzk3;
                                                iZzk2 = iZzk2;
                                            }
                                            String strZzi3 = zzi(i10, i14, iZzk2, iZzk3, i16);
                                            byte[] bArr9 = new byte[iZzn];
                                            zzenVar.zzB(bArr9, 0, iZzn);
                                            zzadcVar = new zzadc(strZzi3, bArr9);
                                        } else {
                                            i15 = iZzk4;
                                            if (i14 == 77) {
                                                iZzk2 = iZzk2;
                                                if (iZzk2 == 76) {
                                                    iZzk3 = iZzk3;
                                                    i16 = i15;
                                                    if (iZzk3 != 76) {
                                                    }
                                                } else {
                                                    i16 = i15;
                                                    iZzk3 = iZzk3;
                                                }
                                            } else {
                                                i16 = i15;
                                                iZzk3 = iZzk3;
                                                iZzk2 = iZzk2;
                                            }
                                            String strZzi4 = zzi(i10, i14, iZzk2, iZzk3, i16);
                                            byte[] bArr10 = new byte[iZzn];
                                            zzenVar.zzB(bArr10, 0, iZzn);
                                            zzadcVar = new zzadc(strZzi4, bArr10);
                                        }
                                    } else {
                                        if (i14 != 67) {
                                        }
                                        if (i14 != 67) {
                                            i15 = iZzk4;
                                            if (i14 == 77) {
                                                iZzk2 = iZzk2;
                                                if (iZzk2 == 76) {
                                                    iZzk3 = iZzk3;
                                                    i16 = i15;
                                                    if (iZzk3 != 76) {
                                                    }
                                                } else {
                                                    i16 = i15;
                                                    iZzk3 = iZzk3;
                                                }
                                            } else {
                                                i16 = i15;
                                                iZzk3 = iZzk3;
                                                iZzk2 = iZzk2;
                                            }
                                            String strZzi5 = zzi(i10, i14, iZzk2, iZzk3, i16);
                                            byte[] bArr11 = new byte[iZzn];
                                            zzenVar.zzB(bArr11, 0, iZzn);
                                            zzadcVar = new zzadc(strZzi5, bArr11);
                                        } else {
                                            i15 = iZzk4;
                                            if (i14 == 77) {
                                                iZzk2 = iZzk2;
                                                if (iZzk2 == 76) {
                                                    iZzk3 = iZzk3;
                                                    i16 = i15;
                                                    if (iZzk3 != 76) {
                                                    }
                                                } else {
                                                    i16 = i15;
                                                    iZzk3 = iZzk3;
                                                }
                                            } else {
                                                i16 = i15;
                                                iZzk3 = iZzk3;
                                                iZzk2 = iZzk2;
                                            }
                                            String strZzi6 = zzi(i10, i14, iZzk2, iZzk3, i16);
                                            byte[] bArr12 = new byte[iZzn];
                                            zzenVar.zzB(bArr12, 0, iZzn);
                                            zzadcVar = new zzadc(strZzi6, bArr12);
                                        }
                                    }
                                    if (zzadcVar == null) {
                                        zzee.zze(str, "Failed to decode frame: id=" + zzi(i10, iZzk, iZzk2, iZzk3, i16) + ", frameSize=" + iZzn);
                                    }
                                    zzenVar.zzF(iZzc);
                                    return zzadcVar;
                                }
                                int iZzk14 = zzenVar.zzk();
                                Charset charsetZzj4 = zzj(iZzk14);
                                int i210 = iZzn - 1;
                                bArr = new byte[i210];
                                zzenVar.zzB(bArr, 0, i210);
                                if (i10 == 2) {
                                    strZza = "image/".concat(String.valueOf(zzfnb.zza(new String(bArr, 0, 3, zzfnh.zzb))));
                                    if ("image/jpg".equals(strZza)) {
                                        strZza = ContentTypes.IMAGE_JPEG;
                                    }
                                    iZzd = 2;
                                } else {
                                    iZzd = zzd(bArr, 0);
                                    strZza = zzfnb.zza(new String(bArr, 0, iZzd, zzfnh.zzb));
                                    if (strZza.indexOf(47) == -1) {
                                        strZza = "image/".concat(strZza);
                                    }
                                }
                                int i211 = bArr[iZzd + 1] & 255;
                                int i212 = iZzd + 2;
                                int iZzc10 = zzc(bArr, i212, iZzk14);
                                str = "Id3Decoder";
                                iZzk = iZzk;
                                zzadcVar = new zzada(strZza, new String(bArr, i212, iZzc10 - i212, charsetZzj4), i211, zzl(bArr, iZzc10 + zzb(iZzk14), i210));
                                i16 = iZzk4;
                                if (zzadcVar == null) {
                                    zzee.zze(str, "Failed to decode frame: id=" + zzi(i10, iZzk, iZzk2, iZzk3, i16) + ", frameSize=" + iZzn);
                                }
                                zzenVar.zzF(iZzc);
                                return zzadcVar;
                            }
                            String strZzi7 = zzi(i10, 87, iZzk2, iZzk3, iZzk4);
                            byte[] bArr13 = new byte[iZzn];
                            zzenVar.zzB(bArr13, 0, iZzn);
                            zzadcVar = new zzadz(strZzi7, null, new String(bArr13, 0, zzd(bArr13, 0), zzfnh.zzb));
                        } else if (iZzn > 0) {
                            int iZzk15 = zzenVar.zzk();
                            int i36 = iZzn - 1;
                            byte[] bArr14 = new byte[i36];
                            zzenVar.zzB(bArr14, 0, i36);
                            int iZzc11 = zzc(bArr14, 0, iZzk15);
                            zzadcVar = new zzadx("TXXX", new String(bArr14, 0, iZzc11, zzj(iZzk15)), zzg(bArr14, iZzk15, iZzc11 + zzb(iZzk15)));
                        }
                        i16 = iZzk4;
                        iZzc = iZzc;
                        if (zzadcVar == null) {
                            zzee.zze(str, "Failed to decode frame: id=" + zzi(i10, iZzk, iZzk2, iZzk3, i16) + ", frameSize=" + iZzn);
                        }
                        zzenVar.zzF(iZzc);
                        return zzadcVar;
                    } catch (Throwable th2) {
                        th = th2;
                        zzenVar.zzF(iZzc);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    iZzc = iZzc;
                    zzenVar.zzF(iZzc);
                    throw th;
                }
            }
            zzee.zze("Id3Decoder", "Frame size exceeds remaining tag data");
        }
        zzenVar.zzF(zzenVar.zzd());
        return null;
    }

    private static zzfqk zzg(byte[] bArr, int i10, int i11) {
        if (i11 >= bArr.length) {
            return zzfqk.zzp("");
        }
        zzfqh zzfqhVarZzi = zzfqk.zzi();
        while (true) {
            int iZzc = zzc(bArr, i11, i10);
            if (i11 >= iZzc) {
                break;
            }
            zzfqhVarZzi.zzf(new String(bArr, i11, iZzc - i11, zzj(i10)));
            i11 = zzb(i10) + iZzc;
        }
        zzfqk zzfqkVarZzi = zzfqhVarZzi.zzi();
        return zzfqkVarZzi.isEmpty() ? zzfqk.zzp("") : zzfqkVarZzi;
    }

    private static String zzh(byte[] bArr, int i10, int i11, Charset charset) {
        return (i11 <= i10 || i11 > bArr.length) ? "" : new String(bArr, i10, i11 - i10, charset);
    }

    private static String zzi(int i10, int i11, int i12, int i13, int i14) {
        return i10 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
    }

    private static Charset zzj(int i10) {
        if (i10 == 1) {
            return zzfnh.zzf;
        }
        if (i10 != 2) {
            return i10 != 3 ? zzfnh.zzb : zzfnh.zzc;
        }
        return zzfnh.zzd;
    }

    private static boolean zzk(zzen zzenVar, int i10, int i11, boolean z10) {
        int iZzm;
        long jZzm;
        int iZzo;
        int i12;
        int iZzc = zzenVar.zzc();
        while (true) {
            try {
                int i13 = 1;
                if (zzenVar.zza() < i11) {
                    zzenVar.zzF(iZzc);
                    return true;
                }
                if (i10 >= 3) {
                    iZzm = zzenVar.zze();
                    jZzm = zzenVar.zzs();
                    iZzo = zzenVar.zzo();
                } else {
                    iZzm = zzenVar.zzm();
                    jZzm = zzenVar.zzm();
                    iZzo = 0;
                }
                if (iZzm == 0 && jZzm == 0 && iZzo == 0) {
                    zzenVar.zzF(iZzc);
                    return true;
                }
                if (i10 == 4 && !z10) {
                    if ((8421504 & jZzm) != 0) {
                        zzenVar.zzF(iZzc);
                        return false;
                    }
                    jZzm = ((jZzm >> 24) << 21) | (((jZzm >> 16) & 255) << 14) | (jZzm & 255) | (((jZzm >> 8) & 255) << 7);
                }
                if (i10 == 4) {
                    i13 = iZzo & 1;
                    i12 = (iZzo & 64) == 0 ? 0 : 1;
                } else {
                    if (i10 == 3) {
                        i12 = (iZzo & 32) != 0 ? 1 : 0;
                        if ((iZzo & 128) == 0) {
                        }
                    } else {
                        i12 = 0;
                    }
                    i13 = 0;
                }
                if (i13 != 0) {
                    i12 += 4;
                }
                if (jZzm < i12) {
                    zzenVar.zzF(iZzc);
                    return false;
                }
                if (zzenVar.zza() < jZzm) {
                    zzenVar.zzF(iZzc);
                    return false;
                }
                zzenVar.zzG((int) jZzm);
            } catch (Throwable th2) {
                zzenVar.zzF(iZzc);
                throw th2;
            }
        }
    }

    private static byte[] zzl(byte[] bArr, int i10, int i11) {
        return i11 <= i10 ? zzew.zzf : Arrays.copyOfRange(bArr, i10, i11);
    }
}
