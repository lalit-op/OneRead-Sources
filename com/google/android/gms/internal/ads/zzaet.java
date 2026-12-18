package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaet {
    public byte[] zzM;
    public zzabc zzS;
    public boolean zzT;
    public zzabb zzV;
    public int zzW;
    private int zzX;
    public String zza;
    public String zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public boolean zzg;
    public byte[] zzh;
    public zzaba zzi;
    public byte[] zzj;
    public zzx zzk;
    public int zzl = -1;
    public int zzm = -1;
    public int zzn = -1;
    public int zzo = -1;
    public int zzp = 0;
    public int zzq = -1;
    public float zzr = 0.0f;
    public float zzs = 0.0f;
    public float zzt = 0.0f;
    public byte[] zzu = null;
    public int zzv = -1;
    public boolean zzw = false;
    public int zzx = -1;
    public int zzy = -1;
    public int zzz = -1;
    public int zzA = 1000;
    public int zzB = 200;
    public float zzC = -1.0f;
    public float zzD = -1.0f;
    public float zzE = -1.0f;
    public float zzF = -1.0f;
    public float zzG = -1.0f;
    public float zzH = -1.0f;
    public float zzI = -1.0f;
    public float zzJ = -1.0f;
    public float zzK = -1.0f;
    public float zzL = -1.0f;
    public int zzN = 1;
    public int zzO = -1;
    public int zzP = 8000;
    public long zzQ = 0;
    public long zzR = 0;
    public boolean zzU = true;
    private String zzY = "eng";

    private static Pair zzf(zzen zzenVar) throws zzbu {
        try {
            zzenVar.zzG(16);
            long jZzq = zzenVar.zzq();
            if (jZzq == 1482049860) {
                return new Pair("video/divx", null);
            }
            if (jZzq == 859189832) {
                return new Pair("video/3gpp", null);
            }
            if (jZzq != 826496599) {
                zzee.zze("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair("video/x-unknown", null);
            }
            int iZzc = zzenVar.zzc() + 20;
            byte[] bArrZzH = zzenVar.zzH();
            while (true) {
                int length = bArrZzH.length;
                if (iZzc >= length - 4) {
                    throw zzbu.zza("Failed to find FourCC VC1 initialization data", null);
                }
                if (bArrZzH[iZzc] == 0 && bArrZzH[iZzc + 1] == 0 && bArrZzH[iZzc + 2] == 1 && bArrZzH[iZzc + 3] == 15) {
                    return new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrZzH, iZzc, length)));
                }
                iZzc++;
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzbu.zza("Error parsing FourCC private data", null);
        }
    }

    private static List zzg(byte[] bArr) throws zzbu {
        int i10;
        int i11;
        try {
            if (bArr[0] != 2) {
                throw zzbu.zza("Error parsing vorbis codec private", null);
            }
            int i12 = 1;
            int i13 = 0;
            while (true) {
                i10 = bArr[i12] & FunctionEval.FunctionID.EXTERNAL_FUNC;
                if (i10 != 255) {
                    break;
                }
                i12++;
                i13 += FunctionEval.FunctionID.EXTERNAL_FUNC;
            }
            int i14 = i13 + i10;
            int i15 = i12 + 1;
            int i16 = 0;
            while (true) {
                i11 = bArr[i15] & FunctionEval.FunctionID.EXTERNAL_FUNC;
                if (i11 != 255) {
                    break;
                }
                i15++;
                i16 += FunctionEval.FunctionID.EXTERNAL_FUNC;
            }
            int i17 = i15 + 1;
            int i18 = i16 + i11;
            if (bArr[i17] != 1) {
                throw zzbu.zza("Error parsing vorbis codec private", null);
            }
            byte[] bArr2 = new byte[i14];
            System.arraycopy(bArr, i17, bArr2, 0, i14);
            int i19 = i17 + i14;
            if (bArr[i19] != 3) {
                throw zzbu.zza("Error parsing vorbis codec private", null);
            }
            int i20 = i19 + i18;
            if (bArr[i20] != 5) {
                throw zzbu.zza("Error parsing vorbis codec private", null);
            }
            int length = bArr.length - i20;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, i20, bArr3, 0, length);
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(bArr2);
            arrayList.add(bArr3);
            return arrayList;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzbu.zza("Error parsing vorbis codec private", null);
        }
    }

    private static boolean zzh(zzen zzenVar) throws zzbu {
        try {
            int iZzi = zzenVar.zzi();
            if (iZzi == 1) {
                return true;
            }
            if (iZzi == 65534) {
                zzenVar.zzF(24);
                if (zzenVar.zzr() == zzaeu.zzf.getMostSignificantBits() && zzenVar.zzr() == zzaeu.zzf.getLeastSignificantBits()) {
                    return true;
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzbu.zza("Error parsing MS/ACM codec private", null);
        }
    }

    @EnsuresNonNull({"codecPrivate"})
    private final byte[] zzi(String str) throws zzbu {
        byte[] bArr = this.zzj;
        if (bArr != null) {
            return bArr;
        }
        throw zzbu.zza("Missing CodecPrivate for codec ".concat(String.valueOf(str)), null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:104:0x0193  */
    /* JADX WARN: Code duplicated, block: B:129:0x022b A[PHI: r9
  0x022b: PHI (r9v6 int) = (r9v2 int), (r9v3 int), (r9v4 int), (r9v0 int) binds: [B:133:0x0247, B:126:0x0215, B:123:0x0204, B:116:0x01ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:171:0x0376  */
    /* JADX WARN: Code duplicated, block: B:176:0x038f  */
    /* JADX WARN: Code duplicated, block: B:177:0x0391  */
    /* JADX WARN: Code duplicated, block: B:180:0x039e  */
    /* JADX WARN: Code duplicated, block: B:181:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:183:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:185:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:187:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:190:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:194:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:197:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:200:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:202:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:222:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:224:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:227:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:232:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:251:0x0522  */
    /* JADX WARN: Code duplicated, block: B:253:0x0542  */
    /* JADX WARN: Code duplicated, block: B:255:0x0548  */
    /* JADX WARN: Code duplicated, block: B:271:0x057a  */
    @EnsuresNonNull({"this.output"})
    @RequiresNonNull({"codecId"})
    public final void zze(zzzx zzzxVar, int i10) throws zzbu {
        byte b10;
        List listSingletonList;
        List listZzg;
        String str;
        String str2;
        int i11;
        String string;
        int i12;
        StringBuilder sb2;
        String str3;
        int i13;
        zzad zzadVar;
        int i14;
        float f10;
        zzq zzqVar;
        byte[] bArr;
        int i15;
        int i16;
        int i17;
        zzzq zzzqVarZza;
        String str4 = this.zzb;
        int i18 = 1;
        int iZzn = 4;
        int i19 = 0;
        int iIntValue = -1;
        switch (str4) {
            case "V_MPEG4/ISO/AP":
                b10 = 6;
                break;
            case "V_MPEG4/ISO/SP":
                b10 = 4;
                break;
            case "A_MS/ACM":
                b10 = 23;
                break;
            case "A_TRUEHD":
                b10 = 18;
                break;
            case "A_VORBIS":
                b10 = 11;
                break;
            case "A_MPEG/L2":
                b10 = 14;
                break;
            case "A_MPEG/L3":
                b10 = 15;
                break;
            case "V_MS/VFW/FOURCC":
                b10 = 9;
                break;
            case "S_DVBSUB":
                b10 = 32;
                break;
            case "V_MPEG4/ISO/ASP":
                b10 = 5;
                break;
            case "V_MPEG4/ISO/AVC":
                b10 = 7;
                break;
            case "S_VOBSUB":
                b10 = 30;
                break;
            case "A_DTS/LOSSLESS":
                b10 = 21;
                break;
            case "A_AAC":
                b10 = 13;
                break;
            case "A_AC3":
                b10 = 16;
                break;
            case "A_DTS":
                b10 = 19;
                break;
            case "V_AV1":
                b10 = 2;
                break;
            case "V_VP8":
                b10 = 0;
                break;
            case "V_VP9":
                b10 = 1;
                break;
            case "S_HDMV/PGS":
                b10 = 31;
                break;
            case "V_THEORA":
                b10 = 10;
                break;
            case "A_DTS/EXPRESS":
                b10 = 20;
                break;
            case "A_PCM/FLOAT/IEEE":
                b10 = 26;
                break;
            case "A_PCM/INT/BIG":
                b10 = 25;
                break;
            case "A_PCM/INT/LIT":
                b10 = 24;
                break;
            case "S_TEXT/ASS":
                b10 = Field.NUMCHARS;
                break;
            case "V_MPEGH/ISO/HEVC":
                b10 = 8;
                break;
            case "S_TEXT/WEBVTT":
                b10 = 29;
                break;
            case "S_TEXT/UTF8":
                b10 = Field.NUMWORDS;
                break;
            case "V_MPEG2":
                b10 = 3;
                break;
            case "A_EAC3":
                b10 = 17;
                break;
            case "A_FLAC":
                b10 = 22;
                break;
            case "A_OPUS":
                b10 = 12;
                break;
            default:
                b10 = -1;
                break;
        }
        String str5 = "audio/raw";
        switch (b10) {
            case 0:
                str5 = "video/x-vnd.on2.vp8";
                i11 = -1;
                listZzg = null;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null && (zzzqVarZza = zzzq.zza(new zzen(this.zzM))) != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z10 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i20 = (z10 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                } else if (zzbt.zzh(str3)) {
                    if (this.zzp == 0) {
                        i16 = this.zzn;
                        if (i16 == -1) {
                            i16 = this.zzl;
                        }
                        this.zzn = i16;
                        i17 = this.zzo;
                        if (i17 == -1) {
                            i17 = this.zzm;
                        }
                        this.zzo = i17;
                    }
                    i14 = this.zzn;
                    if (i14 != -1 || (i15 = this.zzo) == -1) {
                        f10 = -1.0f;
                    } else {
                        f10 = (this.zzm * i14) / (this.zzl * i15);
                    }
                    if (this.zzw) {
                        if (this.zzC != -1.0f || this.zzD == -1.0f || this.zzE == -1.0f || this.zzF == -1.0f || this.zzG == -1.0f || this.zzH == -1.0f || this.zzI == -1.0f || this.zzJ == -1.0f || this.zzK == -1.0f || this.zzL == -1.0f) {
                            bArr = null;
                        } else {
                            bArr = new byte[25];
                            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                            byteBufferOrder.put((byte) 0);
                            byteBufferOrder.putShort((short) ((this.zzC * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzD * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) (this.zzK + 0.5f));
                            byteBufferOrder.putShort((short) (this.zzL + 0.5f));
                            byteBufferOrder.putShort((short) this.zzA);
                            byteBufferOrder.putShort((short) this.zzB);
                        }
                        zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                    } else {
                        zzqVar = null;
                    }
                    if (this.zza != null && zzaeu.zzg.containsKey(this.zza)) {
                        iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                    }
                    if (this.zzq == 0 || Float.compare(this.zzr, 0.0f) != 0 || Float.compare(this.zzs, 0.0f) != 0) {
                        i19 = iIntValue;
                    } else if (Float.compare(this.zzt, 0.0f) != 0) {
                        if (Float.compare(this.zzs, 90.0f) == 0) {
                            i19 = 90;
                        } else if (Float.compare(this.zzs, -180.0f) == 0 || Float.compare(this.zzs, 180.0f) == 0) {
                            i19 = ShapeTypes.MATH_EQUAL;
                        } else if (Float.compare(this.zzs, -90.0f) == 0) {
                            i19 = 270;
                        } else {
                            i19 = iIntValue;
                        }
                    }
                    zzadVar.zzX(this.zzl);
                    zzadVar.zzF(this.zzm);
                    zzadVar.zzP(f10);
                    zzadVar.zzR(i19);
                    zzadVar.zzQ(this.zzu);
                    zzadVar.zzV(this.zzv);
                    zzadVar.zzy(zzqVar);
                    i18 = 2;
                } else {
                    if ("application/x-subrip".equals(str3) && !"text/x-ssa".equals(str3) && !"text/vtt".equals(str3) && !"application/vobsub".equals(str3) && !"application/pgs".equals(str3) && !"application/dvbsubs".equals(str3)) {
                        throw zzbu.zza("Unexpected MIME type.", null);
                    }
                    i18 = 3;
                }
                if (this.zza != null && !zzaeu.zzg.containsKey(this.zza)) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i20);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY = zzadVar.zzY();
                zzabb zzabbVarZzv = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv;
                zzabbVarZzv.zzk(zzafVarZzY);
                return;
            case 1:
                str5 = "video/x-vnd.on2.vp9";
                i11 = -1;
                listZzg = null;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z11 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i21 = (z11 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i21);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY2 = zzadVar.zzY();
                zzabb zzabbVarZzv2 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv2;
                zzabbVarZzv2.zzk(zzafVarZzY2);
                return;
            case 2:
                str5 = "video/av01";
                i11 = -1;
                listZzg = null;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z12 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i22 = (z12 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i22);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY3 = zzadVar.zzY();
                zzabb zzabbVarZzv3 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv3;
                zzabbVarZzv3.zzk(zzafVarZzY3);
                return;
            case 3:
                str5 = "video/mpeg2";
                i11 = -1;
                listZzg = null;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z13 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i23 = (z13 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i23);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY4 = zzadVar.zzY();
                zzabb zzabbVarZzv4 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv4;
                zzabbVarZzv4.zzk(zzafVarZzY4);
                return;
            case 4:
            case 5:
            case 6:
                byte[] bArr2 = this.zzj;
                listSingletonList = bArr2 == null ? null : Collections.singletonList(bArr2);
                str5 = "video/mp4v-es";
                listZzg = listSingletonList;
                i11 = -1;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z14 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i24 = (z14 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i24);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY5 = zzadVar.zzY();
                zzabb zzabbVarZzv5 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv5;
                zzabbVarZzv5.zzk(zzafVarZzY5);
                return;
            case 7:
                zzyz zzyzVarZza = zzyz.zza(new zzen(zzi(this.zzb)));
                listZzg = zzyzVarZza.zza;
                this.zzW = zzyzVarZza.zzb;
                str = zzyzVarZza.zzf;
                str5 = "video/avc";
                str2 = str;
                i11 = -1;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z15 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i25 = (z15 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i25);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY6 = zzadVar.zzY();
                zzabb zzabbVarZzv6 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv6;
                zzabbVarZzv6.zzk(zzafVarZzY6);
                return;
            case 8:
                zzaak zzaakVarZza = zzaak.zza(new zzen(zzi(this.zzb)));
                listZzg = zzaakVarZza.zza;
                this.zzW = zzaakVarZza.zzb;
                str = zzaakVarZza.zzd;
                str5 = "video/hevc";
                str2 = str;
                i11 = -1;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z16 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i26 = (z16 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i26);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY7 = zzadVar.zzY();
                zzabb zzabbVarZzv7 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv7;
                zzabbVarZzv7.zzk(zzafVarZzY7);
                return;
            case 9:
                Pair pairZzf = zzf(new zzen(zzi(this.zzb)));
                str5 = (String) pairZzf.first;
                listSingletonList = (List) pairZzf.second;
                listZzg = listSingletonList;
                i11 = -1;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z17 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i27 = (z17 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i27);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY8 = zzadVar.zzY();
                zzabb zzabbVarZzv8 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv8;
                zzabbVarZzv8.zzk(zzafVarZzY8);
                return;
            case 10:
                str5 = "video/x-unknown";
                i11 = -1;
                listZzg = null;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z18 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i28 = (z18 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i28);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY9 = zzadVar.zzY();
                zzabb zzabbVarZzv9 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv9;
                zzabbVarZzv9.zzk(zzafVarZzY9);
                return;
            case 11:
                str5 = "audio/vorbis";
                listZzg = zzg(zzi(str4));
                i11 = 8192;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z19 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i29 = (z19 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i29);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY10 = zzadVar.zzY();
                zzabb zzabbVarZzv10 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv10;
                zzabbVarZzv10.zzk(zzafVarZzY10);
                return;
            case 12:
                ArrayList arrayList = new ArrayList(3);
                arrayList.add(zzi(this.zzb));
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                arrayList.add(byteBufferAllocate.order(byteOrder).putLong(this.zzQ).array());
                arrayList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.zzR).array());
                str5 = "audio/opus";
                listZzg = arrayList;
                i11 = 5760;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z110 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i210 = (z110 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i210);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY11 = zzadVar.zzY();
                zzabb zzabbVarZzv11 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv11;
                zzabbVarZzv11.zzk(zzafVarZzY11);
                return;
            case 13:
                List listSingletonList2 = Collections.singletonList(zzi(str4));
                zzyr zzyrVarZza = zzys.zza(this.zzj);
                this.zzP = zzyrVarZza.zza;
                this.zzN = zzyrVarZza.zzb;
                str5 = "audio/mp4a-latm";
                str2 = zzyrVarZza.zzc;
                iZzn = -1;
                listZzg = listSingletonList2;
                i11 = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z111 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i211 = (z111 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i211);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY12 = zzadVar.zzY();
                zzabb zzabbVarZzv12 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv12;
                zzabbVarZzv12.zzk(zzafVarZzY12);
                return;
            case 14:
                str5 = "audio/mpeg-L2";
                i11 = 4096;
                listZzg = null;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z112 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i212 = (z112 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i212);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY13 = zzadVar.zzY();
                zzabb zzabbVarZzv13 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv13;
                zzabbVarZzv13.zzk(zzafVarZzY13);
                return;
            case 15:
                str5 = "audio/mpeg";
                i11 = 4096;
                listZzg = null;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z113 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i213 = (z113 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i213);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY14 = zzadVar.zzY();
                zzabb zzabbVarZzv14 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv14;
                zzabbVarZzv14.zzk(zzafVarZzY14);
                return;
            case 16:
                str5 = "audio/ac3";
                i11 = -1;
                listZzg = null;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z114 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i214 = (z114 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i214);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY15 = zzadVar.zzY();
                zzabb zzabbVarZzv15 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv15;
                zzabbVarZzv15.zzk(zzafVarZzY15);
                return;
            case 17:
                str5 = "audio/eac3";
                i11 = -1;
                listZzg = null;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z115 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i215 = (z115 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i215);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY16 = zzadVar.zzY();
                zzabb zzabbVarZzv16 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv16;
                zzabbVarZzv16.zzk(zzafVarZzY16);
                return;
            case 18:
                this.zzS = new zzabc();
                str5 = "audio/true-hd";
                i11 = -1;
                listZzg = null;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z116 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i216 = (z116 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i216);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY17 = zzadVar.zzY();
                zzabb zzabbVarZzv17 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv17;
                zzabbVarZzv17.zzk(zzafVarZzY17);
                return;
            case 19:
            case 20:
                str5 = "audio/vnd.dts";
                i11 = -1;
                listZzg = null;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z117 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i217 = (z117 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i217);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY18 = zzadVar.zzY();
                zzabb zzabbVarZzv18 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv18;
                zzabbVarZzv18.zzk(zzafVarZzY18);
                return;
            case 21:
                str5 = "audio/vnd.dts.hd";
                i11 = -1;
                listZzg = null;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z118 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i218 = (z118 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i218);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY19 = zzadVar.zzY();
                zzabb zzabbVarZzv19 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv19;
                zzabbVarZzv19.zzk(zzafVarZzY19);
                return;
            case 22:
                listSingletonList = Collections.singletonList(zzi(str4));
                str5 = "audio/flac";
                listZzg = listSingletonList;
                i11 = -1;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z119 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i219 = (z119 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i219);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY110 = zzadVar.zzY();
                zzabb zzabbVarZzv110 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv110;
                zzabbVarZzv110.zzk(zzafVarZzY110);
                return;
            case 23:
                if (zzh(new zzen(zzi(this.zzb)))) {
                    iZzn = zzew.zzn(this.zzO);
                    if (iZzn == 0) {
                        i12 = this.zzO;
                        sb2 = new StringBuilder("Unsupported PCM bit depth: ");
                        sb2.append(i12);
                        sb2.append(". Setting mimeType to audio/x-unknown");
                        string = sb2.toString();
                    } else {
                        i11 = -1;
                        listZzg = null;
                        str2 = null;
                    }
                    if (this.zzM != null) {
                        str2 = zzzqVarZza.zza;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1110 = this.zzU;
                    if (true != this.zzT) {
                        i13 = 0;
                    } else {
                        i13 = 2;
                    }
                    int i2110 = (z1110 ? 1 : 0) | i13;
                    zzadVar = new zzad();
                    if (zzbt.zzg(str3)) {
                        if (zzbt.zzh(str3)) {
                            if (this.zzp == 0) {
                                i16 = this.zzn;
                                if (i16 == -1) {
                                    i16 = this.zzl;
                                }
                                this.zzn = i16;
                                i17 = this.zzo;
                                if (i17 == -1) {
                                    i17 = this.zzm;
                                }
                                this.zzo = i17;
                            }
                            i14 = this.zzn;
                            if (i14 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.zzw) {
                                if (this.zzC != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                            } else {
                                zzqVar = null;
                            }
                            if (this.zza != null) {
                                iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                            }
                            if (this.zzq == 0) {
                                i19 = iIntValue;
                            } else {
                                i19 = iIntValue;
                            }
                            zzadVar.zzX(this.zzl);
                            zzadVar.zzF(this.zzm);
                            zzadVar.zzP(f10);
                            zzadVar.zzR(i19);
                            zzadVar.zzQ(this.zzu);
                            zzadVar.zzV(this.zzv);
                            zzadVar.zzy(zzqVar);
                            i18 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i18 = 3;
                        }
                        break;
                    } else {
                        zzadVar.zzw(this.zzN);
                        zzadVar.zzT(this.zzP);
                        zzadVar.zzN(iZzn);
                    }
                    if (this.zza != null) {
                        zzadVar.zzJ(this.zza);
                    }
                    zzadVar.zzG(i10);
                    zzadVar.zzS(str3);
                    zzadVar.zzL(i11);
                    zzadVar.zzK(this.zzY);
                    zzadVar.zzU(i2110);
                    zzadVar.zzI(listZzg);
                    zzadVar.zzx(str2);
                    zzadVar.zzB(this.zzk);
                    zzaf zzafVarZzY111 = zzadVar.zzY();
                    zzabb zzabbVarZzv111 = zzzxVar.zzv(this.zzc, i18);
                    this.zzV = zzabbVarZzv111;
                    zzabbVarZzv111.zzk(zzafVarZzY111);
                    return;
                }
                string = "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown";
                zzee.zze("MatroskaExtractor", string);
                str5 = "audio/x-unknown";
                i11 = -1;
                listZzg = null;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z1111 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i2111 = (z1111 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i2111);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY112 = zzadVar.zzY();
                zzabb zzabbVarZzv112 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv112;
                zzabbVarZzv112.zzk(zzafVarZzY112);
                return;
            case 24:
                iZzn = zzew.zzn(this.zzO);
                if (iZzn == 0) {
                    i12 = this.zzO;
                    sb2 = new StringBuilder("Unsupported little endian PCM bit depth: ");
                    sb2.append(i12);
                    sb2.append(". Setting mimeType to audio/x-unknown");
                    string = sb2.toString();
                    zzee.zze("MatroskaExtractor", string);
                    str5 = "audio/x-unknown";
                    i11 = -1;
                    listZzg = null;
                    str2 = null;
                    iZzn = -1;
                } else {
                    i11 = -1;
                    listZzg = null;
                    str2 = null;
                }
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z1112 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i2112 = (z1112 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i2112);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY113 = zzadVar.zzY();
                zzabb zzabbVarZzv113 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv113;
                zzabbVarZzv113.zzk(zzafVarZzY113);
                return;
            case 25:
                i12 = this.zzO;
                if (i12 == 8) {
                    i11 = -1;
                    listZzg = null;
                    str2 = null;
                    iZzn = 3;
                } else if (i12 == 16) {
                    iZzn = 268435456;
                    i11 = -1;
                    listZzg = null;
                    str2 = null;
                } else {
                    sb2 = new StringBuilder("Unsupported big endian PCM bit depth: ");
                    sb2.append(i12);
                    sb2.append(". Setting mimeType to audio/x-unknown");
                    string = sb2.toString();
                    zzee.zze("MatroskaExtractor", string);
                    str5 = "audio/x-unknown";
                    i11 = -1;
                    listZzg = null;
                    str2 = null;
                    iZzn = -1;
                }
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z1113 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i2113 = (z1113 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i2113);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY114 = zzadVar.zzY();
                zzabb zzabbVarZzv114 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv114;
                zzabbVarZzv114.zzk(zzafVarZzY114);
                return;
            case 26:
                i12 = this.zzO;
                if (i12 == 32) {
                    i11 = -1;
                    listZzg = null;
                    str2 = null;
                } else {
                    sb2 = new StringBuilder("Unsupported floating point PCM bit depth: ");
                    sb2.append(i12);
                    sb2.append(". Setting mimeType to audio/x-unknown");
                    string = sb2.toString();
                    zzee.zze("MatroskaExtractor", string);
                    str5 = "audio/x-unknown";
                    i11 = -1;
                    listZzg = null;
                    str2 = null;
                    iZzn = -1;
                }
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z1114 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i2114 = (z1114 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i2114);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY115 = zzadVar.zzY();
                zzabb zzabbVarZzv115 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv115;
                zzabbVarZzv115.zzk(zzafVarZzY115);
                return;
            case 27:
                str5 = "application/x-subrip";
                i11 = -1;
                listZzg = null;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z1115 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i2115 = (z1115 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i2115);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY116 = zzadVar.zzY();
                zzabb zzabbVarZzv116 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv116;
                zzabbVarZzv116.zzk(zzafVarZzY116);
                return;
            case 28:
                listZzg = zzfqk.zzq(zzaeu.zzc, zzi(this.zzb));
                str5 = "text/x-ssa";
                i11 = -1;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z1116 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i2116 = (z1116 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i2116);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY117 = zzadVar.zzY();
                zzabb zzabbVarZzv117 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv117;
                zzabbVarZzv117.zzk(zzafVarZzY117);
                return;
            case 29:
                str5 = "text/vtt";
                i11 = -1;
                listZzg = null;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z1117 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i2117 = (z1117 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i2117);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY118 = zzadVar.zzY();
                zzabb zzabbVarZzv118 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv118;
                zzabbVarZzv118.zzk(zzafVarZzY118);
                return;
            case 30:
                listSingletonList = zzfqk.zzp(zzi(str4));
                str5 = "application/vobsub";
                listZzg = listSingletonList;
                i11 = -1;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z1118 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i2118 = (z1118 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i2118);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY119 = zzadVar.zzY();
                zzabb zzabbVarZzv119 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv119;
                zzabbVarZzv119.zzk(zzafVarZzY119);
                return;
            case 31:
                str5 = "application/pgs";
                i11 = -1;
                listZzg = null;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z1119 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i2119 = (z1119 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i2119);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY1110 = zzadVar.zzY();
                zzabb zzabbVarZzv1110 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv1110;
                zzabbVarZzv1110.zzk(zzafVarZzY1110);
                return;
            case 32:
                byte[] bArr3 = new byte[4];
                System.arraycopy(zzi(str4), 0, bArr3, 0, 4);
                listSingletonList = zzfqk.zzp(bArr3);
                str5 = "application/dvbsubs";
                listZzg = listSingletonList;
                i11 = -1;
                str2 = null;
                iZzn = -1;
                if (this.zzM != null) {
                    str2 = zzzqVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z11110 = this.zzU;
                if (true != this.zzT) {
                    i13 = 0;
                } else {
                    i13 = 2;
                }
                int i21110 = (z11110 ? 1 : 0) | i13;
                zzadVar = new zzad();
                if (zzbt.zzg(str3)) {
                    if (zzbt.zzh(str3)) {
                        if (this.zzp == 0) {
                            i16 = this.zzn;
                            if (i16 == -1) {
                                i16 = this.zzl;
                            }
                            this.zzn = i16;
                            i17 = this.zzo;
                            if (i17 == -1) {
                                i17 = this.zzm;
                            }
                            this.zzo = i17;
                        }
                        i14 = this.zzn;
                        if (i14 != -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzqVar = new zzq(this.zzx, this.zzz, this.zzy, bArr);
                        } else {
                            zzqVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaeu.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i19 = iIntValue;
                        } else {
                            i19 = iIntValue;
                        }
                        zzadVar.zzX(this.zzl);
                        zzadVar.zzF(this.zzm);
                        zzadVar.zzP(f10);
                        zzadVar.zzR(i19);
                        zzadVar.zzQ(this.zzu);
                        zzadVar.zzV(this.zzv);
                        zzadVar.zzy(zzqVar);
                        i18 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i18 = 3;
                    }
                    break;
                } else {
                    zzadVar.zzw(this.zzN);
                    zzadVar.zzT(this.zzP);
                    zzadVar.zzN(iZzn);
                }
                if (this.zza != null) {
                    zzadVar.zzJ(this.zza);
                }
                zzadVar.zzG(i10);
                zzadVar.zzS(str3);
                zzadVar.zzL(i11);
                zzadVar.zzK(this.zzY);
                zzadVar.zzU(i21110);
                zzadVar.zzI(listZzg);
                zzadVar.zzx(str2);
                zzadVar.zzB(this.zzk);
                zzaf zzafVarZzY1111 = zzadVar.zzY();
                zzabb zzabbVarZzv1111 = zzzxVar.zzv(this.zzc, i18);
                this.zzV = zzabbVarZzv1111;
                zzabbVarZzv1111.zzk(zzafVarZzY1111);
                return;
            default:
                throw zzbu.zza("Unrecognized codec identifier.", null);
        }
    }
}
