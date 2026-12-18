package com.google.android.gms.internal.ads;

import a.i;
import android.net.Uri;
import android.util.SparseArray;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaeu implements zzzu {
    public static final zzaab zza = new zzaab() { // from class: com.google.android.gms.internal.ads.zzaeq
        @Override // com.google.android.gms.internal.ads.zzaab
        public final zzzu[] zza() {
            return new zzzu[]{new zzaeu(0)};
        }

        @Override // com.google.android.gms.internal.ads.zzaab
        public final /* synthetic */ zzzu[] zzb(Uri uri, Map map) {
            return zzaaa.zza(this, uri, map);
        }
    };
    private static final byte[] zzb = {Field.EQ, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, Field.DDE, Field.DDE, Field.USERADDRESS, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] zzc = zzew.zzab("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] zzd = {Field.INCLUDETEXT, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final byte[] zze = {Field.CONTROL, Field.FILESIZE, Field.SECTIONPAGES, 86, Field.ADVANCE, Field.ADVANCE, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, Field.DDEAUTO, 48, 48, 48, 32, Field.DDE, Field.DDE, Field.USERADDRESS, 32, 48, 48, 58, 48, 48, 58, 48, 48, Field.DDEAUTO, 48, 48, 48, 10};
    private static final UUID zzf = new UUID(72057594037932032L, -9223371306706625679L);
    private static final Map zzg;
    private long zzA;
    private zzaet zzB;
    private boolean zzC;
    private int zzD;
    private long zzE;
    private boolean zzF;
    private long zzG;
    private long zzH;
    private long zzI;
    private zzef zzJ;
    private zzef zzK;
    private boolean zzL;
    private boolean zzM;
    private int zzN;
    private long zzO;
    private long zzP;
    private int zzQ;
    private int zzR;
    private int[] zzS;
    private int zzT;
    private int zzU;
    private int zzV;
    private int zzW;
    private boolean zzX;
    private long zzY;
    private int zzZ;
    private int zzaa;
    private int zzab;
    private boolean zzac;
    private boolean zzad;
    private boolean zzae;
    private int zzaf;
    private byte zzag;
    private boolean zzah;
    private zzzx zzai;
    private final zzaep zzh;
    private final zzaew zzi;
    private final SparseArray zzj;
    private final boolean zzk;
    private final zzen zzl;
    private final zzen zzm;
    private final zzen zzn;
    private final zzen zzo;
    private final zzen zzp;
    private final zzen zzq;
    private final zzen zzr;
    private final zzen zzs;
    private final zzen zzt;
    private final zzen zzu;
    private ByteBuffer zzv;
    private long zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    static {
        HashMap map = new HashMap();
        i.l(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090", ShapeTypes.MATH_EQUAL, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        zzg = Collections.unmodifiableMap(map);
    }

    public zzaeu() {
        this(0);
    }

    public zzaeu(int i10) {
        zzaen zzaenVar = new zzaen();
        this.zzx = -1L;
        this.zzy = -9223372036854775807L;
        this.zzz = -9223372036854775807L;
        this.zzA = -9223372036854775807L;
        this.zzG = -1L;
        this.zzH = -1L;
        this.zzI = -9223372036854775807L;
        this.zzh = zzaenVar;
        zzaenVar.zza(new zzaes(this, null));
        this.zzk = true;
        this.zzi = new zzaew();
        this.zzj = new SparseArray();
        this.zzn = new zzen(4);
        this.zzo = new zzen(ByteBuffer.allocate(4).putInt(-1).array());
        this.zzp = new zzen(4);
        this.zzl = new zzen(zzaar.zza);
        this.zzm = new zzen(4);
        this.zzq = new zzen();
        this.zzr = new zzen();
        this.zzs = new zzen(8);
        this.zzt = new zzen();
        this.zzu = new zzen();
        this.zzS = new int[1];
    }

    public static final int zzn(int i10) {
        switch (i10) {
            case ShapeTypes.PLUS /* 131 */:
            case ShapeTypes.FLOW_CHART_INTERNAL_STORAGE /* 136 */:
            case ShapeTypes.FLOW_CHART_MAGNETIC_DISK /* 155 */:
            case ShapeTypes.FLOW_CHART_ALTERNATE_PROCESS /* 159 */:
            case ShapeTypes.MATH_PLUS /* 176 */:
            case ShapeTypes.MATH_DIVIDE /* 179 */:
            case ShapeTypes.CHART_STAR /* 186 */:
            case 215:
            case 231:
            case 238:
            case 241:
            case 251:
            case 16871:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30114:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case ShapeTypes.FLOW_CHART_INPUT_OUTPUT /* 134 */:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case ShapeTypes.ACTION_BUTTON_BACK_PREVIOUS /* 166 */:
            case ShapeTypes.GEAR_9 /* 174 */:
            case ShapeTypes.SQUARE_TABS /* 183 */:
            case ShapeTypes.CHART_PLUS /* 187 */:
            case 224:
            case 225:
            case 16868:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case ShapeTypes.ACTION_BUTTON_BLANK /* 161 */:
            case ShapeTypes.ACTION_BUTTON_HELP /* 163 */:
            case ShapeTypes.ACTION_BUTTON_FORWARD_NEXT /* 165 */:
            case 16877:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case ShapeTypes.MATH_NOT_EQUAL /* 181 */:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    public static final boolean zzo(int i10) {
        return i10 == 357149030 || i10 == 524531317 || i10 == 475249515 || i10 == 374648427;
    }

    @RequiresNonNull({"#2.output"})
    private final int zzp(zzzv zzzvVar, zzaet zzaetVar, int i10, boolean z10) throws zzbu, EOFException, InterruptedIOException {
        int i11;
        if ("S_TEXT/UTF8".equals(zzaetVar.zzb)) {
            zzx(zzzvVar, zzb, i10);
        } else if ("S_TEXT/ASS".equals(zzaetVar.zzb)) {
            zzx(zzzvVar, zzd, i10);
        } else if ("S_TEXT/WEBVTT".equals(zzaetVar.zzb)) {
            zzx(zzzvVar, zze, i10);
        } else {
            zzabb zzabbVar = zzaetVar.zzV;
            if (!this.zzac) {
                if (zzaetVar.zzg) {
                    this.zzV &= -1073741825;
                    if (!this.zzad) {
                        ((zzzk) zzzvVar).zzn(this.zzn.zzH(), 0, 1, false);
                        this.zzZ++;
                        if ((this.zzn.zzH()[0] & 128) == 128) {
                            throw zzbu.zza("Extension bit is set in signal byte", null);
                        }
                        this.zzag = this.zzn.zzH()[0];
                        this.zzad = true;
                    }
                    byte b10 = this.zzag;
                    if ((b10 & 1) == 1) {
                        int i12 = b10 & 2;
                        this.zzV |= 1073741824;
                        if (!this.zzah) {
                            ((zzzk) zzzvVar).zzn(this.zzs.zzH(), 0, 8, false);
                            this.zzZ += 8;
                            this.zzah = true;
                            this.zzn.zzH()[0] = (byte) ((i12 != 2 ? 0 : 128) | 8);
                            this.zzn.zzF(0);
                            zzabbVar.zzr(this.zzn, 1, 1);
                            this.zzaa++;
                            this.zzs.zzF(0);
                            zzabbVar.zzr(this.zzs, 8, 1);
                            this.zzaa += 8;
                        }
                        if (i12 == 2) {
                            if (!this.zzae) {
                                ((zzzk) zzzvVar).zzn(this.zzn.zzH(), 0, 1, false);
                                this.zzZ++;
                                this.zzn.zzF(0);
                                this.zzaf = this.zzn.zzk();
                                this.zzae = true;
                            }
                            int i13 = this.zzaf * 4;
                            this.zzn.zzC(i13);
                            ((zzzk) zzzvVar).zzn(this.zzn.zzH(), 0, i13, false);
                            this.zzZ += i13;
                            int i14 = (this.zzaf >> 1) + 1;
                            int i15 = (i14 * 6) + 2;
                            ByteBuffer byteBuffer = this.zzv;
                            if (byteBuffer == null || byteBuffer.capacity() < i15) {
                                this.zzv = ByteBuffer.allocate(i15);
                            }
                            this.zzv.position(0);
                            this.zzv.putShort((short) i14);
                            int i16 = 0;
                            int i17 = 0;
                            while (true) {
                                i11 = this.zzaf;
                                if (i16 >= i11) {
                                    break;
                                }
                                int iZzn = this.zzn.zzn();
                                if (i16 % 2 == 0) {
                                    this.zzv.putShort((short) (iZzn - i17));
                                } else {
                                    this.zzv.putInt(iZzn - i17);
                                }
                                i16++;
                                i17 = iZzn;
                            }
                            int i18 = (i10 - this.zzZ) - i17;
                            if ((i11 & 1) == 1) {
                                this.zzv.putInt(i18);
                            } else {
                                this.zzv.putShort((short) i18);
                                this.zzv.putInt(0);
                            }
                            this.zzt.zzD(this.zzv.array(), i15);
                            zzabbVar.zzr(this.zzt, i15, 1);
                            this.zzaa += i15;
                        }
                    }
                } else {
                    byte[] bArr = zzaetVar.zzh;
                    if (bArr != null) {
                        this.zzq.zzD(bArr, bArr.length);
                    }
                }
                if (!"A_OPUS".equals(zzaetVar.zzb) ? zzaetVar.zzf > 0 : z10) {
                    this.zzV |= 268435456;
                    this.zzu.zzC(0);
                    int iZzd = (this.zzq.zzd() + i10) - this.zzZ;
                    this.zzn.zzC(4);
                    this.zzn.zzH()[0] = (byte) ((iZzd >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                    this.zzn.zzH()[1] = (byte) ((iZzd >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                    this.zzn.zzH()[2] = (byte) ((iZzd >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                    this.zzn.zzH()[3] = (byte) (iZzd & FunctionEval.FunctionID.EXTERNAL_FUNC);
                    zzabbVar.zzr(this.zzn, 4, 2);
                    this.zzaa += 4;
                }
                this.zzac = true;
            }
            int iZzd2 = this.zzq.zzd() + i10;
            if (!"V_MPEG4/ISO/AVC".equals(zzaetVar.zzb) && !"V_MPEGH/ISO/HEVC".equals(zzaetVar.zzb)) {
                if (zzaetVar.zzS != null) {
                    zzdl.zzf(this.zzq.zzd() == 0);
                    zzaetVar.zzS.zzd(zzzvVar);
                }
                while (true) {
                    int i19 = this.zzZ;
                    if (i19 >= iZzd2) {
                        break;
                    }
                    int iZzq = zzq(zzzvVar, zzabbVar, iZzd2 - i19);
                    this.zzZ += iZzq;
                    this.zzaa += iZzq;
                }
            } else {
                byte[] bArrZzH = this.zzm.zzH();
                bArrZzH[0] = 0;
                bArrZzH[1] = 0;
                bArrZzH[2] = 0;
                int i20 = zzaetVar.zzW;
                int i21 = 4 - i20;
                while (this.zzZ < iZzd2) {
                    int i22 = this.zzab;
                    if (i22 == 0) {
                        int iMin = Math.min(i20, this.zzq.zza());
                        ((zzzk) zzzvVar).zzn(bArrZzH, i21 + iMin, i20 - iMin, false);
                        if (iMin > 0) {
                            this.zzq.zzB(bArrZzH, i21, iMin);
                        }
                        this.zzZ += i20;
                        this.zzm.zzF(0);
                        this.zzab = this.zzm.zzn();
                        this.zzl.zzF(0);
                        zzaaz.zzb(zzabbVar, this.zzl, 4);
                        this.zzaa += 4;
                    } else {
                        int iZzq2 = zzq(zzzvVar, zzabbVar, i22);
                        this.zzZ += iZzq2;
                        this.zzaa += iZzq2;
                        this.zzab -= iZzq2;
                    }
                }
            }
            if ("A_VORBIS".equals(zzaetVar.zzb)) {
                this.zzo.zzF(0);
                zzaaz.zzb(zzabbVar, this.zzo, 4);
                this.zzaa += 4;
            }
        }
        int i23 = this.zzaa;
        zzw();
        return i23;
    }

    private final int zzq(zzzv zzzvVar, zzabb zzabbVar, int i10) {
        int iZza = this.zzq.zza();
        if (iZza <= 0) {
            return zzaaz.zza(zzabbVar, zzzvVar, i10, false);
        }
        int iMin = Math.min(i10, iZza);
        zzaaz.zzb(zzabbVar, this.zzq, iMin);
        return iMin;
    }

    private final long zzr(long j10) throws zzbu {
        long j11 = this.zzy;
        if (j11 != -9223372036854775807L) {
            return zzew.zzw(j10, j11, 1000L);
        }
        throw zzbu.zza("Can't scale timecode prior to timecodeScale being set.", null);
    }

    @EnsuresNonNull({"cueTimesUs", "cueClusterPositions"})
    private final void zzs(int i10) throws zzbu {
        if (this.zzJ == null || this.zzK == null) {
            throw zzbu.zza("Element " + i10 + " must be in a Cues", null);
        }
    }

    @EnsuresNonNull({"currentTrack"})
    private final void zzt(int i10) throws zzbu {
        if (this.zzB != null) {
            return;
        }
        throw zzbu.zza("Element " + i10 + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    @RequiresNonNull({"#1.output"})
    private final void zzu(zzaet zzaetVar, long j10, int i10, int i11, int i12) {
        byte b10;
        byte[] bArrZzy;
        int i13;
        int iZzd;
        String str;
        zzabc zzabcVar = zzaetVar.zzS;
        if (zzabcVar != null) {
            zzabcVar.zzc(zzaetVar.zzV, j10, i10, i11, i12, zzaetVar.zzi);
        } else {
            if ("S_TEXT/UTF8".equals(zzaetVar.zzb) || "S_TEXT/ASS".equals(zzaetVar.zzb) || "S_TEXT/WEBVTT".equals(zzaetVar.zzb)) {
                if (this.zzR > 1) {
                    str = "Skipping subtitle sample in laced block.";
                } else {
                    long j11 = this.zzP;
                    if (j11 == -9223372036854775807L) {
                        str = "Skipping subtitle sample with no duration.";
                    } else {
                        String str2 = zzaetVar.zzb;
                        byte[] bArrZzH = this.zzr.zzH();
                        int iHashCode = str2.hashCode();
                        if (iHashCode != 738597099) {
                            if (iHashCode != 1045209816) {
                                if (iHashCode == 1422270023 && str2.equals("S_TEXT/UTF8")) {
                                    b10 = 0;
                                } else {
                                    b10 = -1;
                                }
                            } else if (str2.equals("S_TEXT/WEBVTT")) {
                                b10 = 2;
                            } else {
                                b10 = -1;
                            }
                        } else if (str2.equals("S_TEXT/ASS")) {
                            b10 = 1;
                        } else {
                            b10 = -1;
                        }
                        if (b10 == 0) {
                            bArrZzy = zzy(j11, "%02d:%02d:%02d,%03d", 1000L);
                            i13 = 19;
                        } else if (b10 == 1) {
                            bArrZzy = zzy(j11, "%01d:%02d:%02d:%02d", 10000L);
                            i13 = 21;
                        } else {
                            if (b10 != 2) {
                                throw new IllegalArgumentException();
                            }
                            bArrZzy = zzy(j11, "%02d:%02d:%02d.%03d", 1000L);
                            i13 = 25;
                        }
                        System.arraycopy(bArrZzy, 0, bArrZzH, i13, bArrZzy.length);
                        for (int iZzc = this.zzr.zzc(); iZzc < this.zzr.zzd(); iZzc++) {
                            if (this.zzr.zzH()[iZzc] == 0) {
                                this.zzr.zzE(iZzc);
                                break;
                            }
                        }
                        zzabb zzabbVar = zzaetVar.zzV;
                        zzen zzenVar = this.zzr;
                        zzaaz.zzb(zzabbVar, zzenVar, zzenVar.zzd());
                        iZzd = this.zzr.zzd() + i11;
                    }
                }
                zzee.zze("MatroskaExtractor", str);
                iZzd = i11;
            } else {
                iZzd = i11;
            }
            if ((i10 & 268435456) != 0) {
                if (this.zzR > 1) {
                    this.zzu.zzC(0);
                } else {
                    int iZzd2 = this.zzu.zzd();
                    zzaetVar.zzV.zzr(this.zzu, iZzd2, 2);
                    iZzd += iZzd2;
                }
            }
            zzaetVar.zzV.zzs(j10, i10, iZzd, i12, zzaetVar.zzi);
        }
        this.zzM = true;
    }

    private final void zzv(zzzv zzzvVar, int i10) throws EOFException, InterruptedIOException {
        if (this.zzn.zzd() >= i10) {
            return;
        }
        if (this.zzn.zzb() < i10) {
            zzen zzenVar = this.zzn;
            int iZzb = zzenVar.zzb();
            zzenVar.zzz(Math.max(iZzb + iZzb, i10));
        }
        ((zzzk) zzzvVar).zzn(this.zzn.zzH(), this.zzn.zzd(), i10 - this.zzn.zzd(), false);
        this.zzn.zzE(i10);
    }

    private final void zzw() {
        this.zzZ = 0;
        this.zzaa = 0;
        this.zzab = 0;
        this.zzac = false;
        this.zzad = false;
        this.zzae = false;
        this.zzaf = 0;
        this.zzag = (byte) 0;
        this.zzah = false;
        this.zzq.zzC(0);
    }

    private final void zzx(zzzv zzzvVar, byte[] bArr, int i10) throws EOFException, InterruptedIOException {
        int length = bArr.length;
        int i11 = length + i10;
        if (this.zzr.zzb() < i11) {
            zzen zzenVar = this.zzr;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i11 + i10);
            zzenVar.zzD(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, this.zzr.zzH(), 0, length);
        }
        ((zzzk) zzzvVar).zzn(this.zzr.zzH(), length, i10, false);
        this.zzr.zzF(0);
        this.zzr.zzE(i11);
    }

    private static byte[] zzy(long j10, String str, long j11) {
        zzdl.zzd(j10 != -9223372036854775807L);
        int i10 = (int) (j10 / 3600000000L);
        long j12 = j10 - (((long) i10) * 3600000000L);
        int i11 = (int) (j12 / 60000000);
        long j13 = j12 - (((long) i11) * 60000000);
        int i12 = (int) (j13 / 1000000);
        return zzew.zzab(String.format(Locale.US, str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf((int) ((j13 - (((long) i12) * 1000000)) / j11))));
    }

    private static int[] zzz(int[] iArr, int i10) {
        if (iArr == null) {
            return new int[i10];
        }
        int length = iArr.length;
        return length >= i10 ? iArr : new int[Math.max(length + length, i10)];
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final int zza(zzzv zzzvVar, zzaau zzaauVar) {
        this.zzM = false;
        while (!this.zzM) {
            if (!this.zzh.zzc(zzzvVar)) {
                for (int i10 = 0; i10 < this.zzj.size(); i10++) {
                    zzaet zzaetVar = (zzaet) this.zzj.valueAt(i10);
                    zzaetVar.zzV.getClass();
                    zzabc zzabcVar = zzaetVar.zzS;
                    if (zzabcVar != null) {
                        zzabcVar.zza(zzaetVar.zzV, zzaetVar.zzi);
                    }
                }
                return -1;
            }
            long jZzf = zzzvVar.zzf();
            if (this.zzF) {
                this.zzH = jZzf;
                zzaauVar.zza = this.zzG;
                this.zzF = false;
                return 1;
            }
            if (this.zzC) {
                long j10 = this.zzH;
                if (j10 != -1) {
                    zzaauVar.zza = j10;
                    this.zzH = -1L;
                    return 1;
                }
            }
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzb(zzzx zzzxVar) {
        this.zzai = zzzxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzc(long j10, long j11) {
        this.zzI = -9223372036854775807L;
        this.zzN = 0;
        this.zzh.zzb();
        this.zzi.zze();
        zzw();
        for (int i10 = 0; i10 < this.zzj.size(); i10++) {
            zzabc zzabcVar = ((zzaet) this.zzj.valueAt(i10)).zzS;
            if (zzabcVar != null) {
                zzabcVar.zzb();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final boolean zzd(zzzv zzzvVar) {
        return new zzaev().zza(zzzvVar);
    }

    public final void zzg(int i10, int i11, zzzv zzzvVar) {
        long j10;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16 = i10;
        int i17 = 1;
        int i18 = 0;
        if (i16 != 161 && i16 != 163) {
            if (i16 == 165) {
                if (this.zzN != 2) {
                    return;
                }
                zzaet zzaetVar = (zzaet) this.zzj.get(this.zzT);
                if (this.zzW != 4 || !"V_VP9".equals(zzaetVar.zzb)) {
                    ((zzzk) zzzvVar).zzo(i11, false);
                    return;
                }
                this.zzu.zzC(i11);
                ((zzzk) zzzvVar).zzn(this.zzu.zzH(), 0, i11, false);
                return;
            }
            if (i16 == 16877) {
                zzt(i10);
                zzaet zzaetVar2 = this.zzB;
                if (zzaetVar2.zzX != 1685485123 && zzaetVar2.zzX != 1685480259) {
                    ((zzzk) zzzvVar).zzo(i11, false);
                    return;
                }
                byte[] bArr = new byte[i11];
                zzaetVar2.zzM = bArr;
                ((zzzk) zzzvVar).zzn(bArr, 0, i11, false);
                return;
            }
            if (i16 == 16981) {
                zzt(i10);
                byte[] bArr2 = new byte[i11];
                this.zzB.zzh = bArr2;
                ((zzzk) zzzvVar).zzn(bArr2, 0, i11, false);
                return;
            }
            if (i16 == 18402) {
                byte[] bArr3 = new byte[i11];
                ((zzzk) zzzvVar).zzn(bArr3, 0, i11, false);
                zzt(i10);
                this.zzB.zzi = new zzaba(1, bArr3, 0, 0);
                return;
            }
            if (i16 == 21419) {
                Arrays.fill(this.zzp.zzH(), (byte) 0);
                ((zzzk) zzzvVar).zzn(this.zzp.zzH(), 4 - i11, i11, false);
                this.zzp.zzF(0);
                this.zzD = (int) this.zzp.zzs();
                return;
            }
            if (i16 == 25506) {
                zzt(i10);
                byte[] bArr4 = new byte[i11];
                this.zzB.zzj = bArr4;
                ((zzzk) zzzvVar).zzn(bArr4, 0, i11, false);
                return;
            }
            if (i16 != 30322) {
                throw zzbu.zza("Unexpected id: " + i16, null);
            }
            zzt(i10);
            byte[] bArr5 = new byte[i11];
            this.zzB.zzu = bArr5;
            ((zzzk) zzzvVar).zzn(bArr5, 0, i11, false);
            return;
        }
        int i19 = 8;
        if (this.zzN == 0) {
            this.zzT = (int) this.zzi.zzd(zzzvVar, false, true, 8);
            this.zzU = this.zzi.zza();
            this.zzP = -9223372036854775807L;
            this.zzN = 1;
            this.zzn.zzC(0);
        }
        zzaet zzaetVar3 = (zzaet) this.zzj.get(this.zzT);
        if (zzaetVar3 == null) {
            ((zzzk) zzzvVar).zzo(i11 - this.zzU, false);
            this.zzN = 0;
            return;
        }
        zzaetVar3.zzV.getClass();
        if (this.zzN == 1) {
            zzv(zzzvVar, 3);
            int i20 = (this.zzn.zzH()[2] & 6) >> 1;
            if (i20 == 0) {
                this.zzR = 1;
                int[] iArrZzz = zzz(this.zzS, 1);
                this.zzS = iArrZzz;
                iArrZzz[0] = (i11 - this.zzU) - 3;
            } else {
                zzv(zzzvVar, 4);
                int i21 = (this.zzn.zzH()[3] & 255) + 1;
                this.zzR = i21;
                int[] iArrZzz2 = zzz(this.zzS, i21);
                this.zzS = iArrZzz2;
                if (i20 == 2) {
                    int i22 = (i11 - this.zzU) - 4;
                    int i23 = this.zzR;
                    Arrays.fill(iArrZzz2, 0, i23, i22 / i23);
                } else if (i20 == 1) {
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = 4;
                    while (true) {
                        i12 = this.zzR - 1;
                        if (i24 >= i12) {
                            break;
                        }
                        this.zzS[i24] = 0;
                        do {
                            i26++;
                            zzv(zzzvVar, i26);
                            i13 = this.zzn.zzH()[i26 - 1] & 255;
                            int[] iArr = this.zzS;
                            i14 = iArr[i24] + i13;
                            iArr[i24] = i14;
                        } while (i13 == 255);
                        i25 += i14;
                        i24++;
                    }
                    this.zzS[i12] = ((i11 - this.zzU) - i26) - i25;
                } else {
                    if (i20 != 3) {
                        throw zzbu.zza("Unexpected lacing value: 2", null);
                    }
                    int i27 = 0;
                    int i28 = 4;
                    int i29 = 0;
                    while (true) {
                        int i30 = this.zzR - 1;
                        if (i27 >= i30) {
                            this.zzS[i30] = ((i11 - this.zzU) - i28) - i29;
                            break;
                        }
                        this.zzS[i27] = i18;
                        i28++;
                        zzv(zzzvVar, i28);
                        int i31 = i28 - 1;
                        if (this.zzn.zzH()[i31] == 0) {
                            throw zzbu.zza("No valid varint length mask found", null);
                        }
                        int i32 = 0;
                        while (true) {
                            if (i32 >= i19) {
                                j10 = 0;
                                break;
                            }
                            int i33 = i17 << (7 - i32);
                            if ((this.zzn.zzH()[i31] & i33) != 0) {
                                i28 += i32;
                                zzv(zzzvVar, i28);
                                j10 = (~i33) & this.zzn.zzH()[i31] & 255;
                                int i34 = i31 + 1;
                                while (i34 < i28) {
                                    j10 = (j10 << i19) | ((long) (this.zzn.zzH()[i34] & 255));
                                    i34++;
                                    i19 = 8;
                                }
                                if (i27 <= 0) {
                                    break;
                                }
                                j10 -= (1 << ((i32 * 7) + 6)) - 1;
                                break;
                            }
                            i32++;
                            i17 = 1;
                            i19 = 8;
                        }
                        if (j10 < -2147483648L || j10 > 2147483647L) {
                            throw zzbu.zza("EBML lacing sample size out of range.", null);
                        }
                        int[] iArr2 = this.zzS;
                        int i35 = (int) j10;
                        if (i27 != 0) {
                            i35 += iArr2[i27 - 1];
                        }
                        iArr2[i27] = i35;
                        i29 += i35;
                        i27++;
                        i17 = 1;
                        i18 = 0;
                        i19 = 8;
                    }
                }
            }
            this.zzO = this.zzI + zzr((this.zzn.zzH()[0] << 8) | (this.zzn.zzH()[1] & 255));
            if (zzaetVar3.zzd == 2) {
                i15 = 1;
            } else {
                if (i16 == 163) {
                    if ((this.zzn.zzH()[2] & 128) == 128) {
                        i16 = ShapeTypes.ACTION_BUTTON_HELP;
                        i15 = 1;
                    } else {
                        i16 = ShapeTypes.ACTION_BUTTON_HELP;
                    }
                }
                i15 = 0;
            }
            this.zzV = i15;
            this.zzN = 2;
            this.zzQ = 0;
        }
        if (i16 == 163) {
            while (true) {
                int i36 = this.zzQ;
                if (i36 >= this.zzR) {
                    this.zzN = 0;
                    return;
                }
                zzu(zzaetVar3, ((long) ((this.zzQ * zzaetVar3.zze) / 1000)) + this.zzO, this.zzV, zzp(zzzvVar, zzaetVar3, this.zzS[i36], false), 0);
                this.zzQ++;
            }
        } else {
            while (true) {
                int i37 = this.zzQ;
                if (i37 >= this.zzR) {
                    return;
                }
                int[] iArr3 = this.zzS;
                iArr3[i37] = zzp(zzzvVar, zzaetVar3, iArr3[i37], true);
                this.zzQ++;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:187:0x0311  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void zzh(int i10) {
        int i11;
        int i12;
        zzaax zzaawVar;
        int i13;
        zzdl.zzb(this.zzai);
        byte b10 = 8;
        if (i10 == 160) {
            if (this.zzN != 2) {
                return;
            }
            zzaet zzaetVar = (zzaet) this.zzj.get(this.zzT);
            zzaetVar.zzV.getClass();
            if (this.zzY > 0 && "A_OPUS".equals(zzaetVar.zzb)) {
                zzen zzenVar = this.zzu;
                byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.zzY).array();
                zzenVar.zzD(bArrArray, bArrArray.length);
            }
            int i14 = 0;
            for (int i15 = 0; i15 < this.zzR; i15++) {
                i14 += this.zzS[i15];
            }
            int i16 = 0;
            while (i16 < this.zzR) {
                long j10 = this.zzO + ((long) ((zzaetVar.zze * i16) / 1000));
                int i17 = this.zzV;
                if (i16 == 0) {
                    if (!this.zzX) {
                        i17 |= 1;
                    }
                    i12 = i17;
                    i11 = 0;
                } else {
                    i11 = i16;
                    i12 = i17;
                }
                int i18 = this.zzS[i11];
                int i19 = i14 - i18;
                zzu(zzaetVar, j10, i12, i18, i19);
                i16 = i11 + 1;
                i14 = i19;
            }
            this.zzN = 0;
            return;
        }
        if (i10 != 174) {
            if (i10 == 19899) {
                int i20 = this.zzD;
                if (i20 != -1) {
                    long j11 = this.zzE;
                    if (j11 != -1) {
                        if (i20 == 475249515) {
                            this.zzG = j11;
                            return;
                        }
                        return;
                    }
                }
                throw zzbu.zza("Mandatory element SeekID or SeekPosition not found", null);
            }
            if (i10 == 25152) {
                zzt(i10);
                zzaet zzaetVar2 = this.zzB;
                if (zzaetVar2.zzg) {
                    if (zzaetVar2.zzi == null) {
                        throw zzbu.zza("Encrypted Track found but ContentEncKeyID was not found", null);
                    }
                    zzaetVar2.zzk = new zzx(null, new zzw(zzo.zza, null, "video/webm", this.zzB.zzi.zzb));
                    return;
                }
                return;
            }
            if (i10 == 28032) {
                zzt(i10);
                zzaet zzaetVar3 = this.zzB;
                if (zzaetVar3.zzg && zzaetVar3.zzh != null) {
                    throw zzbu.zza("Combining encryption and compression is not supported", null);
                }
                return;
            }
            if (i10 == 357149030) {
                if (this.zzy == -9223372036854775807L) {
                    this.zzy = 1000000L;
                }
                long j12 = this.zzz;
                if (j12 != -9223372036854775807L) {
                    this.zzA = zzr(j12);
                    return;
                }
                return;
            }
            if (i10 == 374648427) {
                if (this.zzj.size() == 0) {
                    throw zzbu.zza("No valid tracks were found", null);
                }
                this.zzai.zzC();
                return;
            }
            if (i10 != 475249515) {
                return;
            }
            if (!this.zzC) {
                zzzx zzzxVar = this.zzai;
                zzef zzefVar = this.zzJ;
                zzef zzefVar2 = this.zzK;
                if (this.zzx == -1 || this.zzA == -9223372036854775807L || zzefVar == null || zzefVar.zza() == 0 || zzefVar2 == null || zzefVar2.zza() != zzefVar.zza()) {
                    zzaawVar = new zzaaw(this.zzA, 0L);
                } else {
                    int iZza = zzefVar.zza();
                    int[] iArrCopyOf = new int[iZza];
                    long[] jArrCopyOf = new long[iZza];
                    long[] jArrCopyOf2 = new long[iZza];
                    long[] jArrCopyOf3 = new long[iZza];
                    for (int i21 = 0; i21 < iZza; i21++) {
                        jArrCopyOf3[i21] = zzefVar.zzb(i21);
                        jArrCopyOf[i21] = zzefVar2.zzb(i21) + this.zzx;
                    }
                    int i22 = 0;
                    while (true) {
                        i13 = iZza - 1;
                        if (i22 >= i13) {
                            break;
                        }
                        int i23 = i22 + 1;
                        iArrCopyOf[i22] = (int) (jArrCopyOf[i23] - jArrCopyOf[i22]);
                        jArrCopyOf2[i22] = jArrCopyOf3[i23] - jArrCopyOf3[i22];
                        i22 = i23;
                    }
                    iArrCopyOf[i13] = (int) ((this.zzx + this.zzw) - jArrCopyOf[i13]);
                    long j13 = this.zzA - jArrCopyOf3[i13];
                    jArrCopyOf2[i13] = j13;
                    if (j13 <= 0) {
                        zzee.zze("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j13);
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i13);
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i13);
                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i13);
                        jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i13);
                    }
                    zzaawVar = new zzzi(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
                }
                zzzxVar.zzN(zzaawVar);
                this.zzC = true;
            }
            this.zzJ = null;
            this.zzK = null;
            return;
        }
        zzaet zzaetVar4 = this.zzB;
        zzdl.zzb(zzaetVar4);
        String str = zzaetVar4.zzb;
        if (str == null) {
            throw zzbu.zza("CodecId is missing in TrackEntry element", null);
        }
        switch (str.hashCode()) {
            case -2095576542:
                if (str.equals("V_MPEG4/ISO/AP")) {
                    b10 = 6;
                } else {
                    b10 = -1;
                }
                break;
            case -2095575984:
                if (str.equals("V_MPEG4/ISO/SP")) {
                    b10 = 4;
                } else {
                    b10 = -1;
                }
                break;
            case -1985379776:
                if (str.equals("A_MS/ACM")) {
                    b10 = 23;
                } else {
                    b10 = -1;
                }
                break;
            case -1784763192:
                if (str.equals("A_TRUEHD")) {
                    b10 = 18;
                } else {
                    b10 = -1;
                }
                break;
            case -1730367663:
                if (str.equals("A_VORBIS")) {
                    b10 = 12;
                } else {
                    b10 = -1;
                }
                break;
            case -1482641358:
                if (str.equals("A_MPEG/L2")) {
                    b10 = 14;
                } else {
                    b10 = -1;
                }
                break;
            case -1482641357:
                if (str.equals("A_MPEG/L3")) {
                    b10 = 15;
                } else {
                    b10 = -1;
                }
                break;
            case -1373388978:
                if (str.equals("V_MS/VFW/FOURCC")) {
                    b10 = 9;
                } else {
                    b10 = -1;
                }
                break;
            case -933872740:
                if (str.equals("S_DVBSUB")) {
                    b10 = 32;
                } else {
                    b10 = -1;
                }
                break;
            case -538363189:
                if (str.equals("V_MPEG4/ISO/ASP")) {
                    b10 = 5;
                } else {
                    b10 = -1;
                }
                break;
            case -538363109:
                if (str.equals("V_MPEG4/ISO/AVC")) {
                    b10 = 7;
                } else {
                    b10 = -1;
                }
                break;
            case -425012669:
                if (str.equals("S_VOBSUB")) {
                    b10 = 30;
                } else {
                    b10 = -1;
                }
                break;
            case -356037306:
                if (str.equals("A_DTS/LOSSLESS")) {
                    b10 = 21;
                } else {
                    b10 = -1;
                }
                break;
            case 62923557:
                if (str.equals("A_AAC")) {
                    b10 = 13;
                } else {
                    b10 = -1;
                }
                break;
            case 62923603:
                if (str.equals("A_AC3")) {
                    b10 = 16;
                } else {
                    b10 = -1;
                }
                break;
            case 62927045:
                if (str.equals("A_DTS")) {
                    b10 = 19;
                } else {
                    b10 = -1;
                }
                break;
            case 82318131:
                if (str.equals("V_AV1")) {
                    b10 = 2;
                } else {
                    b10 = -1;
                }
                break;
            case 82338133:
                if (str.equals("V_VP8")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
                break;
            case 82338134:
                if (str.equals("V_VP9")) {
                    b10 = 1;
                } else {
                    b10 = -1;
                }
                break;
            case 99146302:
                if (str.equals("S_HDMV/PGS")) {
                    b10 = 31;
                } else {
                    b10 = -1;
                }
                break;
            case 444813526:
                if (str.equals("V_THEORA")) {
                    b10 = 10;
                } else {
                    b10 = -1;
                }
                break;
            case 542569478:
                if (str.equals("A_DTS/EXPRESS")) {
                    b10 = 20;
                } else {
                    b10 = -1;
                }
                break;
            case 635596514:
                if (str.equals("A_PCM/FLOAT/IEEE")) {
                    b10 = 26;
                } else {
                    b10 = -1;
                }
                break;
            case 725948237:
                if (str.equals("A_PCM/INT/BIG")) {
                    b10 = 25;
                } else {
                    b10 = -1;
                }
                break;
            case 725957860:
                if (str.equals("A_PCM/INT/LIT")) {
                    b10 = 24;
                } else {
                    b10 = -1;
                }
                break;
            case 738597099:
                if (str.equals("S_TEXT/ASS")) {
                    b10 = Field.NUMCHARS;
                } else {
                    b10 = -1;
                }
                break;
            case 855502857:
                if (!str.equals("V_MPEGH/ISO/HEVC")) {
                    b10 = -1;
                }
                break;
            case 1045209816:
                if (str.equals("S_TEXT/WEBVTT")) {
                    b10 = 29;
                } else {
                    b10 = -1;
                }
                break;
            case 1422270023:
                if (str.equals("S_TEXT/UTF8")) {
                    b10 = Field.NUMWORDS;
                } else {
                    b10 = -1;
                }
                break;
            case 1809237540:
                if (str.equals("V_MPEG2")) {
                    b10 = 3;
                } else {
                    b10 = -1;
                }
                break;
            case 1950749482:
                if (str.equals("A_EAC3")) {
                    b10 = 17;
                } else {
                    b10 = -1;
                }
                break;
            case 1950789798:
                if (str.equals("A_FLAC")) {
                    b10 = 22;
                } else {
                    b10 = -1;
                }
                break;
            case 1951062397:
                if (str.equals("A_OPUS")) {
                    b10 = 11;
                } else {
                    b10 = -1;
                }
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
                zzaetVar4.zze(this.zzai, zzaetVar4.zzc);
                this.zzj.put(zzaetVar4.zzc, zzaetVar4);
                break;
        }
        this.zzB = null;
    }

    public final void zzi(int i10, double d) {
        if (i10 == 181) {
            zzt(i10);
            this.zzB.zzP = (int) d;
            return;
        }
        if (i10 == 17545) {
            this.zzz = (long) d;
            return;
        }
        switch (i10) {
            case 21969:
                zzt(i10);
                this.zzB.zzC = (float) d;
                break;
            case 21970:
                zzt(i10);
                this.zzB.zzD = (float) d;
                break;
            case 21971:
                zzt(i10);
                this.zzB.zzE = (float) d;
                break;
            case 21972:
                zzt(i10);
                this.zzB.zzF = (float) d;
                break;
            case 21973:
                zzt(i10);
                this.zzB.zzG = (float) d;
                break;
            case 21974:
                zzt(i10);
                this.zzB.zzH = (float) d;
                break;
            case 21975:
                zzt(i10);
                this.zzB.zzI = (float) d;
                break;
            case 21976:
                zzt(i10);
                this.zzB.zzJ = (float) d;
                break;
            case 21977:
                zzt(i10);
                this.zzB.zzK = (float) d;
                break;
            case 21978:
                zzt(i10);
                this.zzB.zzL = (float) d;
                break;
            default:
                switch (i10) {
                    case 30323:
                        zzt(i10);
                        this.zzB.zzr = (float) d;
                        break;
                    case 30324:
                        zzt(i10);
                        this.zzB.zzs = (float) d;
                        break;
                    case 30325:
                        zzt(i10);
                        this.zzB.zzt = (float) d;
                        break;
                }
                break;
        }
    }

    public final void zzj(int i10, long j10) {
        if (i10 == 20529) {
            if (j10 == 0) {
                return;
            }
            throw zzbu.zza("ContentEncodingOrder " + j10 + " not supported", null);
        }
        if (i10 == 20530) {
            if (j10 == 1) {
                return;
            }
            throw zzbu.zza("ContentEncodingScope " + j10 + " not supported", null);
        }
        switch (i10) {
            case ShapeTypes.PLUS /* 131 */:
                zzt(i10);
                this.zzB.zzd = (int) j10;
                return;
            case ShapeTypes.FLOW_CHART_INTERNAL_STORAGE /* 136 */:
                zzt(i10);
                this.zzB.zzU = j10 == 1;
                return;
            case ShapeTypes.FLOW_CHART_MAGNETIC_DISK /* 155 */:
                this.zzP = zzr(j10);
                return;
            case ShapeTypes.FLOW_CHART_ALTERNATE_PROCESS /* 159 */:
                zzt(i10);
                this.zzB.zzN = (int) j10;
                return;
            case ShapeTypes.MATH_PLUS /* 176 */:
                zzt(i10);
                this.zzB.zzl = (int) j10;
                return;
            case ShapeTypes.MATH_DIVIDE /* 179 */:
                zzs(i10);
                this.zzJ.zzc(zzr(j10));
                return;
            case ShapeTypes.CHART_STAR /* 186 */:
                zzt(i10);
                this.zzB.zzm = (int) j10;
                return;
            case 215:
                zzt(i10);
                this.zzB.zzc = (int) j10;
                return;
            case 231:
                this.zzI = zzr(j10);
                return;
            case 238:
                this.zzW = (int) j10;
                return;
            case 241:
                if (this.zzL) {
                    return;
                }
                zzs(i10);
                this.zzK.zzc(j10);
                this.zzL = true;
                return;
            case 251:
                this.zzX = true;
                return;
            case 16871:
                zzt(i10);
                this.zzB.zzX = (int) j10;
                return;
            case 16980:
                if (j10 == 3) {
                    return;
                }
                throw zzbu.zza("ContentCompAlgo " + j10 + " not supported", null);
            case 17029:
                if (j10 < 1 || j10 > 2) {
                    throw zzbu.zza("DocTypeReadVersion " + j10 + " not supported", null);
                }
                return;
            case 17143:
                if (j10 == 1) {
                    return;
                }
                throw zzbu.zza("EBMLReadVersion " + j10 + " not supported", null);
            case 18401:
                if (j10 == 5) {
                    return;
                }
                throw zzbu.zza("ContentEncAlgo " + j10 + " not supported", null);
            case 18408:
                if (j10 == 1) {
                    return;
                }
                throw zzbu.zza("AESSettingsCipherMode " + j10 + " not supported", null);
            case 21420:
                this.zzE = j10 + this.zzx;
                return;
            case 21432:
                int i11 = (int) j10;
                zzt(i10);
                if (i11 == 0) {
                    this.zzB.zzv = 0;
                    return;
                }
                if (i11 == 1) {
                    this.zzB.zzv = 2;
                    return;
                } else if (i11 == 3) {
                    this.zzB.zzv = 1;
                    return;
                } else {
                    if (i11 != 15) {
                        return;
                    }
                    this.zzB.zzv = 3;
                    return;
                }
            case 21680:
                zzt(i10);
                this.zzB.zzn = (int) j10;
                return;
            case 21682:
                zzt(i10);
                this.zzB.zzp = (int) j10;
                return;
            case 21690:
                zzt(i10);
                this.zzB.zzo = (int) j10;
                return;
            case 21930:
                zzt(i10);
                this.zzB.zzT = j10 == 1;
                return;
            case 21998:
                zzt(i10);
                this.zzB.zzf = (int) j10;
                return;
            case 22186:
                zzt(i10);
                this.zzB.zzQ = j10;
                return;
            case 22203:
                zzt(i10);
                this.zzB.zzR = j10;
                return;
            case 25188:
                zzt(i10);
                this.zzB.zzO = (int) j10;
                return;
            case 30114:
                this.zzY = j10;
                return;
            case 30321:
                zzt(i10);
                int i12 = (int) j10;
                if (i12 == 0) {
                    this.zzB.zzq = 0;
                    return;
                }
                if (i12 == 1) {
                    this.zzB.zzq = 1;
                    return;
                } else if (i12 == 2) {
                    this.zzB.zzq = 2;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    this.zzB.zzq = 3;
                    return;
                }
            case 2352003:
                zzt(i10);
                this.zzB.zze = (int) j10;
                return;
            case 2807729:
                this.zzy = j10;
                return;
            default:
                switch (i10) {
                    case 21945:
                        zzt(i10);
                        int i13 = (int) j10;
                        if (i13 == 1) {
                            this.zzB.zzz = 2;
                            return;
                        } else {
                            if (i13 != 2) {
                                return;
                            }
                            this.zzB.zzz = 1;
                            return;
                        }
                    case 21946:
                        zzt(i10);
                        int iZzb = zzq.zzb((int) j10);
                        if (iZzb != -1) {
                            this.zzB.zzy = iZzb;
                            return;
                        }
                        return;
                    case 21947:
                        zzt(i10);
                        this.zzB.zzw = true;
                        int iZza = zzq.zza((int) j10);
                        if (iZza != -1) {
                            this.zzB.zzx = iZza;
                            return;
                        }
                        return;
                    case 21948:
                        zzt(i10);
                        this.zzB.zzA = (int) j10;
                        return;
                    case 21949:
                        zzt(i10);
                        this.zzB.zzB = (int) j10;
                        return;
                    default:
                        return;
                }
        }
    }

    public final void zzk(int i10, long j10, long j11) {
        zzdl.zzb(this.zzai);
        if (i10 == 160) {
            this.zzX = false;
            this.zzY = 0L;
            return;
        }
        if (i10 == 174) {
            this.zzB = new zzaet();
            return;
        }
        if (i10 == 187) {
            this.zzL = false;
            return;
        }
        if (i10 == 19899) {
            this.zzD = -1;
            this.zzE = -1L;
            return;
        }
        if (i10 == 20533) {
            zzt(i10);
            this.zzB.zzg = true;
            return;
        }
        if (i10 == 21968) {
            zzt(i10);
            this.zzB.zzw = true;
            return;
        }
        if (i10 == 408125543) {
            long j12 = this.zzx;
            if (j12 != -1 && j12 != j10) {
                throw zzbu.zza("Multiple Segment elements not supported", null);
            }
            this.zzx = j10;
            this.zzw = j11;
            return;
        }
        if (i10 == 475249515) {
            this.zzJ = new zzef(32);
            this.zzK = new zzef(32);
        } else if (i10 == 524531317 && !this.zzC) {
            if (this.zzk && this.zzG != -1) {
                this.zzF = true;
            } else {
                this.zzai.zzN(new zzaaw(this.zzA, 0L));
                this.zzC = true;
            }
        }
    }

    public final void zzl(int i10, String str) {
        if (i10 == 134) {
            zzt(i10);
            this.zzB.zzb = str;
            return;
        }
        if (i10 == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                return;
            }
            throw zzbu.zza("DocType " + str + " not supported", null);
        }
        if (i10 == 21358) {
            zzt(i10);
            this.zzB.zza = str;
        } else {
            if (i10 != 2274716) {
                return;
            }
            zzt(i10);
            this.zzB.zzY = str;
        }
    }
}
