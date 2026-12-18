package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.google.android.exoplayer2.PlaybackException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzra extends zzha {
    private static final byte[] zzb = {0, 0, 1, 103, Field.SECTIONPAGES, -64, 11, -38, Field.PAGEREF, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, Field.GLOSSARY, -65, Field.NUMCHARS, Field.EQ, -61, Field.FILLIN, Field.ADDRESSBLOCK, 120};
    private float zzA;
    private ArrayDeque zzB;
    private zzqz zzC;
    private zzqx zzD;
    private int zzE;
    private boolean zzF;
    private boolean zzG;
    private boolean zzH;
    private boolean zzI;
    private boolean zzJ;
    private boolean zzK;
    private boolean zzL;
    private boolean zzM;
    private boolean zzN;
    private zzqp zzO;
    private long zzP;
    private int zzQ;
    private int zzR;
    private ByteBuffer zzS;
    private boolean zzT;
    private boolean zzU;
    private boolean zzV;
    private boolean zzW;
    private boolean zzX;
    private boolean zzY;
    private int zzZ;
    protected zzhb zza;
    private int zzaa;
    private int zzab;
    private boolean zzac;
    private boolean zzad;
    private boolean zzae;
    private long zzaf;
    private long zzag;
    private boolean zzah;
    private boolean zzai;
    private boolean zzaj;
    private long zzak;
    private long zzal;
    private int zzam;
    private zzqa zzan;
    private zzqa zzao;
    private final zzqt zzc;
    private final zzrc zzd;
    private final float zze;
    private final zzgr zzf;
    private final zzgr zzg;
    private final zzgr zzh;
    private final zzqo zzi;
    private final zzet zzj;
    private final ArrayList zzk;
    private final MediaCodec.BufferInfo zzl;
    private final long[] zzm;
    private final long[] zzn;
    private final long[] zzo;
    private zzaf zzp;
    private zzaf zzq;
    private MediaCrypto zzr;
    private boolean zzs;
    private long zzt;
    private float zzu;
    private float zzv;
    private zzqu zzw;
    private zzaf zzx;
    private MediaFormat zzy;
    private boolean zzz;

    public zzra(int i10, zzqt zzqtVar, zzrc zzrcVar, boolean z10, float f10) {
        super(i10);
        this.zzc = zzqtVar;
        zzrcVar.getClass();
        this.zzd = zzrcVar;
        this.zze = f10;
        this.zzf = new zzgr(0, 0);
        this.zzg = new zzgr(0, 0);
        this.zzh = new zzgr(2, 0);
        zzqo zzqoVar = new zzqo();
        this.zzi = zzqoVar;
        this.zzj = new zzet(10);
        this.zzk = new ArrayList();
        this.zzl = new MediaCodec.BufferInfo();
        this.zzu = 1.0f;
        this.zzv = 1.0f;
        this.zzt = -9223372036854775807L;
        this.zzm = new long[10];
        this.zzn = new long[10];
        this.zzo = new long[10];
        this.zzak = -9223372036854775807L;
        this.zzal = -9223372036854775807L;
        zzqoVar.zzi(0);
        zzqoVar.zzb.order(ByteOrder.nativeOrder());
        this.zzA = -1.0f;
        this.zzE = 0;
        this.zzZ = 0;
        this.zzQ = -1;
        this.zzR = -1;
        this.zzP = -9223372036854775807L;
        this.zzaf = -9223372036854775807L;
        this.zzag = -9223372036854775807L;
        this.zzaa = 0;
        this.zzab = 0;
    }

    private final void zzT() {
        this.zzX = false;
        this.zzi.zzb();
        this.zzh.zzb();
        this.zzW = false;
        this.zzV = false;
    }

    private final void zzU() throws zzhj {
        if (this.zzac) {
            this.zzaa = 1;
            this.zzab = 3;
        } else {
            zzaq();
            zzan();
        }
    }

    private final void zzaA() {
        this.zzR = -1;
        this.zzS = null;
    }

    private final void zzaB() throws zzhj {
        try {
            throw null;
        } catch (MediaCryptoException e4) {
            throw zzbe(e4, this.zzp, false, PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR);
        }
    }

    @TargetApi(23)
    private final boolean zzaC() throws zzhj {
        if (this.zzac) {
            this.zzaa = 1;
            if (this.zzG || this.zzI) {
                this.zzab = 3;
                return false;
            }
            this.zzab = 2;
        } else {
            zzaB();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    private final boolean zzaD() throws zzhj {
        zzqu zzquVar = this.zzw;
        boolean z10 = 0;
        if (zzquVar == null || this.zzaa == 2 || this.zzah) {
            return false;
        }
        if (this.zzQ < 0) {
            int iZza = zzquVar.zza();
            this.zzQ = iZza;
            if (iZza < 0) {
                return false;
            }
            this.zzg.zzb = this.zzw.zzf(iZza);
            this.zzg.zzb();
        }
        if (this.zzaa == 1) {
            if (!this.zzN) {
                this.zzad = true;
                this.zzw.zzj(this.zzQ, 0, 0, 0L, 4);
                zzaz();
            }
            this.zzaa = 2;
            return false;
        }
        if (this.zzL) {
            this.zzL = false;
            this.zzg.zzb.put(zzb);
            this.zzw.zzj(this.zzQ, 0, 38, 0L, 0);
            zzaz();
            this.zzac = true;
            return true;
        }
        if (this.zzZ == 1) {
            for (int i10 = 0; i10 < this.zzx.zzo.size(); i10++) {
                this.zzg.zzb.put((byte[]) this.zzx.zzo.get(i10));
            }
            this.zzZ = 2;
        }
        int iPosition = this.zzg.zzb.position();
        zzjo zzjoVarZzh = zzh();
        try {
            int iZzbd = zzbd(zzjoVarZzh, this.zzg, 0);
            if (zzG()) {
                this.zzag = this.zzaf;
            }
            if (iZzbd == -3) {
                return false;
            }
            if (iZzbd == -5) {
                if (this.zzZ == 2) {
                    this.zzg.zzb();
                    this.zzZ = 1;
                }
                zzS(zzjoVarZzh);
                return true;
            }
            zzgr zzgrVar = this.zzg;
            if (zzgrVar.zzg()) {
                if (this.zzZ == 2) {
                    zzgrVar.zzb();
                    this.zzZ = 1;
                }
                this.zzah = true;
                if (!this.zzac) {
                    zzay();
                    return false;
                }
                try {
                    if (!this.zzN) {
                        this.zzad = true;
                        this.zzw.zzj(this.zzQ, 0, 0, 0L, 4);
                        zzaz();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e4) {
                    throw zzbe(e4, this.zzp, false, zzew.zzl(e4.getErrorCode()));
                }
            }
            if (!this.zzac && !zzgrVar.zzh()) {
                zzgrVar.zzb();
                if (this.zzZ == 2) {
                    this.zzZ = 1;
                }
                return true;
            }
            boolean zZzk = zzgrVar.zzk();
            if (zZzk) {
                zzgrVar.zza.zzb(iPosition);
            }
            if (this.zzF && !zZzk) {
                ByteBuffer byteBuffer = this.zzg.zzb;
                byte[] bArr = zzaar.zza;
                int iPosition2 = byteBuffer.position();
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    int i13 = i11 + 1;
                    if (i13 >= iPosition2) {
                        byteBuffer.clear();
                        break;
                    }
                    int i14 = byteBuffer.get(i11) & 255;
                    if (i12 == 3) {
                        if (i14 == 1) {
                            if ((byteBuffer.get(i13) & 31) == 7) {
                                ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                                byteBufferDuplicate.position(i11 - 3);
                                byteBufferDuplicate.limit(iPosition2);
                                byteBuffer.position(0);
                                byteBuffer.put(byteBufferDuplicate);
                                break;
                            }
                            i14 = 1;
                        }
                    } else if (i14 == 0) {
                        i12++;
                    }
                    if (i14 != 0) {
                        i12 = 0;
                    }
                    i11 = i13;
                }
                if (this.zzg.zzb.position() == 0) {
                    return true;
                }
                this.zzF = false;
            }
            zzgr zzgrVar2 = this.zzg;
            long jZzb = zzgrVar2.zzd;
            zzqp zzqpVar = this.zzO;
            if (zzqpVar != null) {
                jZzb = zzqpVar.zzb(this.zzp, zzgrVar2);
                this.zzaf = Math.max(this.zzaf, this.zzO.zza(this.zzp));
            }
            long j10 = jZzb;
            if (this.zzg.zzf()) {
                this.zzk.add(Long.valueOf(j10));
            }
            if (this.zzaj) {
                this.zzj.zzd(j10, this.zzp);
                this.zzaj = false;
            }
            this.zzaf = Math.max(this.zzaf, j10);
            this.zzg.zzj();
            zzgr zzgrVar3 = this.zzg;
            if (zzgrVar3.zze()) {
                zzam(zzgrVar3);
            }
            zzad(this.zzg);
            try {
                if (zZzk) {
                    this.zzw.zzk(this.zzQ, 0, this.zzg.zza, j10, 0);
                } else {
                    this.zzw.zzj(this.zzQ, 0, this.zzg.zzb.limit(), j10, 0);
                }
                zzaz();
                this.zzac = true;
                this.zzZ = 0;
                zzhb zzhbVar = this.zza;
                z10 = zzhbVar.zzc + 1;
                zzhbVar.zzc = z10;
                return true;
            } catch (MediaCodec.CryptoException e10) {
                throw zzbe(e10, this.zzp, z10, zzew.zzl(e10.getErrorCode()));
            }
        } catch (zzgq e11) {
            zzX(e11);
            zzaF(0);
            zzab();
            return true;
        }
    }

    private final boolean zzaE() {
        return this.zzR >= 0;
    }

    private final boolean zzaF(int i10) throws zzhj {
        zzjo zzjoVarZzh = zzh();
        this.zzf.zzb();
        int iZzbd = zzbd(zzjoVarZzh, this.zzf, i10 | 4);
        if (iZzbd == -5) {
            zzS(zzjoVarZzh);
            return true;
        }
        if (iZzbd != -4 || !this.zzf.zzg()) {
            return false;
        }
        this.zzah = true;
        zzay();
        return false;
    }

    private final boolean zzaG(long j10) {
        return this.zzt == -9223372036854775807L || SystemClock.elapsedRealtime() - j10 < this.zzt;
    }

    private final boolean zzaH(zzaf zzafVar) throws zzhj {
        if (zzew.zza >= 23 && this.zzw != null && this.zzab != 3 && zzbc() != 0) {
            float fZzP = zzP(this.zzv, zzafVar, zzJ());
            float f10 = this.zzA;
            if (f10 == fZzP) {
                return true;
            }
            if (fZzP == -1.0f) {
                zzU();
                return false;
            }
            if (f10 == -1.0f && fZzP <= this.zze) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fZzP);
            this.zzw.zzp(bundle);
            this.zzA = fZzP;
        }
        return true;
    }

    private final void zzab() {
        try {
            this.zzw.zzi();
        } finally {
            zzar();
        }
    }

    public static boolean zzaw(zzaf zzafVar) {
        return zzafVar.zzF == 0;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0222  */
    /* JADX WARN: Code duplicated, block: B:40:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0146  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a1  */
    private final void zzax(zzqx zzqxVar, MediaCrypto mediaCrypto) {
        zzqu zzrrVar;
        int i10;
        boolean z10;
        boolean z11;
        String str = zzqxVar.zza;
        int i11 = zzew.zza;
        float fZzP = i11 < 23 ? -1.0f : zzP(this.zzv, this.zzp, zzJ());
        float f10 = fZzP > this.zze ? fZzP : -1.0f;
        zzap(this.zzp);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        MediaCodec mediaCodec = null;
        zzqs zzqsVarZzV = zzV(zzqxVar, this.zzp, null, f10);
        if (i11 >= 31) {
            zzqy.zza(zzqsVarZzV, zzl());
        }
        try {
            Trace.beginSection("createCodec:" + str);
            if (i11 < 23 || i11 < 31) {
                try {
                    zzqx zzqxVar2 = zzqsVarZzV.zza;
                    zzqxVar2.getClass();
                    String str2 = zzqxVar2.zza;
                    Trace.beginSection("createCodec:".concat(str2));
                    MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str2);
                    Trace.endSection();
                    try {
                        Trace.beginSection("configureCodec");
                        mediaCodecCreateByCodecName.configure(zzqsVarZzV.zzb, zzqsVarZzV.zzd, (MediaCrypto) null, 0);
                        Trace.endSection();
                        Trace.beginSection("startCodec");
                        mediaCodecCreateByCodecName.start();
                        Trace.endSection();
                        zzrrVar = new zzrr(mediaCodecCreateByCodecName, null);
                    } catch (IOException | RuntimeException e4) {
                        e = e4;
                        mediaCodec = mediaCodecCreateByCodecName;
                        if (mediaCodec != null) {
                            mediaCodec.release();
                        }
                        throw e;
                    }
                } catch (IOException e10) {
                    e = e10;
                } catch (RuntimeException e11) {
                    e = e11;
                }
            } else {
                int iZzb = zzbt.zzb(zzqsVarZzV.zzc.zzm);
                zzee.zzd("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(zzew.zzO(iZzb)));
                zzrrVar = new zzqf(iZzb, false).zzc(zzqsVarZzV);
            }
            this.zzw = zzrrVar;
            Trace.endSection();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!zzqxVar.zze(this.zzp)) {
                zzee.zze("MediaCodecRenderer", zzew.zzI("Format exceeds selected codec's capabilities [%s, %s]", zzaf.zzd(this.zzp), str));
            }
            this.zzD = zzqxVar;
            this.zzA = f10;
            this.zzx = this.zzp;
            if (i11 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str3 = zzew.zzd;
                if (str3.startsWith("SM-T585") || str3.startsWith("SM-A510") || str3.startsWith("SM-A520") || str3.startsWith("SM-J700")) {
                    i10 = 2;
                } else if (i11 < 24) {
                    i10 = 0;
                } else {
                    i10 = 0;
                }
            } else if (i11 < 24 || !("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str))) {
                i10 = 0;
            } else {
                String str4 = zzew.zzb;
                if ("flounder".equals(str4) || "flounder_lte".equals(str4) || "grouper".equals(str4) || "tilapia".equals(str4)) {
                    i10 = 1;
                } else {
                    i10 = 0;
                }
            }
            this.zzE = i10;
            this.zzF = i11 < 21 && this.zzx.zzo.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
            this.zzG = i11 == 19 && zzew.zzd.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str));
            this.zzH = i11 == 29 && "c2.android.aac.decoder".equals(str);
            if (i11 > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
                if (i11 <= 19) {
                    String str5 = zzew.zzb;
                    z10 = ("hb2000".equals(str5) || "stvm8".equals(str5)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str));
                }
            }
            this.zzI = z10;
            this.zzJ = i11 == 21 && "OMX.google.aac.decoder".equals(str);
            if (i11 < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(zzew.zzc)) {
                String str6 = zzew.zzb;
                if (str6.startsWith("baffin") || str6.startsWith("grand") || str6.startsWith("fortuna") || str6.startsWith("gprimelte") || str6.startsWith("j2y18lte") || str6.startsWith("ms01")) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
            this.zzK = z11;
            String str7 = zzqxVar.zza;
            this.zzN = (i11 <= 25 && "OMX.rk.video_decoder.avc".equals(str7)) || (i11 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str7) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str7) || "OMX.bcm.vdec.avc.tunnel".equals(str7) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str7) || "OMX.bcm.vdec.hevc.tunnel".equals(str7) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str7))) || ("Amazon".equals(zzew.zzc) && "AFTS".equals(zzew.zzd) && zzqxVar.zzf);
            this.zzw.zzr();
            if ("c2.android.mp3.decoder".equals(zzqxVar.zza)) {
                this.zzO = new zzqp();
            }
            if (zzbc() == 2) {
                this.zzP = SystemClock.elapsedRealtime() + 1000;
            }
            this.zza.zza++;
            zzY(str, zzqsVarZzV, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @TargetApi(23)
    private final void zzay() throws zzhj {
        int i10 = this.zzab;
        if (i10 == 1) {
            zzab();
            return;
        }
        if (i10 == 2) {
            zzab();
            zzaB();
        } else if (i10 != 3) {
            this.zzai = true;
            zzae();
        } else {
            zzaq();
            zzan();
        }
    }

    private final void zzaz() {
        this.zzQ = -1;
        this.zzg.zzb = null;
    }

    @Override // com.google.android.gms.internal.ads.zzha, com.google.android.gms.internal.ads.zzkn
    public void zzD(float f10, float f11) throws zzhj {
        this.zzu = f10;
        this.zzv = f11;
        zzaH(this.zzx);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9251. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // com.google.android.gms.internal.ads.zzkn
    public final void zzL(long r24, long r26) {
        /*
            Method dump skipped, instruction units count: 925
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzra.zzL(long, long):void");
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public boolean zzM() {
        return this.zzai;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public boolean zzN() {
        if (this.zzp == null) {
            return false;
        }
        if (zzI() || zzaE()) {
            return true;
        }
        return this.zzP != -9223372036854775807L && SystemClock.elapsedRealtime() < this.zzP;
    }

    @Override // com.google.android.gms.internal.ads.zzko
    public final int zzO(zzaf zzafVar) throws zzhj {
        try {
            return zzQ(this.zzd, zzafVar);
        } catch (zzrj e4) {
            throw zzbe(e4, zzafVar, false, PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED);
        }
    }

    public float zzP(float f10, zzaf zzafVar, zzaf[] zzafVarArr) {
        throw null;
    }

    public abstract int zzQ(zzrc zzrcVar, zzaf zzafVar);

    public zzhc zzR(zzqx zzqxVar, zzaf zzafVar, zzaf zzafVar2) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    public zzhc zzS(zzjo zzjoVar) {
        int i10;
        boolean z10 = true;
        this.zzaj = true;
        zzaf zzafVar = zzjoVar.zza;
        zzafVar.getClass();
        if (zzafVar.zzm == null) {
            throw zzbe(new IllegalArgumentException(), zzafVar, false, PlaybackException.ERROR_CODE_DECODING_FORMAT_UNSUPPORTED);
        }
        zzqa zzqaVar = zzjoVar.zzb;
        this.zzao = zzqaVar;
        this.zzp = zzafVar;
        if (this.zzV) {
            this.zzX = true;
            return null;
        }
        zzqu zzquVar = this.zzw;
        if (zzquVar == null) {
            this.zzB = null;
            zzan();
            return null;
        }
        zzqx zzqxVar = this.zzD;
        zzaf zzafVar2 = this.zzx;
        zzqa zzqaVar2 = this.zzan;
        if (zzqaVar2 != zzqaVar) {
            if (zzqaVar != null && zzqaVar2 != null) {
                UUID uuid = zzo.zza;
                if (uuid.equals(uuid) && zzew.zza >= 23) {
                    UUID uuid2 = zzo.zze;
                    if (!uuid2.equals(uuid)) {
                        uuid2.equals(uuid);
                    }
                }
            }
            zzU();
            return new zzhc(zzqxVar.zza, zzafVar2, zzafVar, 0, 128);
        }
        boolean z11 = zzqaVar != zzqaVar2;
        zzdl.zzf(!z11 || zzew.zza >= 23);
        zzhc zzhcVarZzR = zzR(zzqxVar, zzafVar2, zzafVar);
        int i11 = zzhcVarZzR.zzd;
        if (i11 != 0) {
            i10 = 2;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (zzaH(zzafVar)) {
                        this.zzx = zzafVar;
                        if (!z11 || zzaC()) {
                        }
                    } else {
                        i10 = 16;
                    }
                } else if (zzaH(zzafVar)) {
                    this.zzY = true;
                    this.zzZ = 1;
                    int i12 = this.zzE;
                    if (i12 != 2 && (i12 != 1 || zzafVar.zzr != zzafVar2.zzr || zzafVar.zzs != zzafVar2.zzs)) {
                        z10 = false;
                    }
                    this.zzL = z10;
                    this.zzx = zzafVar;
                    if (!z11 || zzaC()) {
                    }
                } else {
                    i10 = 16;
                }
            } else if (zzaH(zzafVar)) {
                this.zzx = zzafVar;
                if (z11) {
                    if (zzaC()) {
                    }
                } else if (this.zzac) {
                    this.zzaa = 1;
                    if (this.zzG || this.zzI) {
                        this.zzab = 3;
                    } else {
                        this.zzab = 1;
                    }
                }
            } else {
                i10 = 16;
            }
            return (zzhcVarZzR.zzd != 0 || (this.zzw == zzquVar && this.zzab != 3)) ? zzhcVarZzR : new zzhc(zzqxVar.zza, zzafVar2, zzafVar, 0, i10);
        }
        zzU();
        i10 = 0;
        if (zzhcVarZzR.zzd != 0) {
        }
    }

    public abstract zzqs zzV(zzqx zzqxVar, zzaf zzafVar, MediaCrypto mediaCrypto, float f10);

    public abstract List zzW(zzrc zzrcVar, zzaf zzafVar, boolean z10);

    public void zzX(Exception exc) {
        throw null;
    }

    public void zzY(String str, zzqs zzqsVar, long j10, long j11) {
        throw null;
    }

    public void zzZ(String str) {
        throw null;
    }

    public void zzaa(zzaf zzafVar, MediaFormat mediaFormat) {
        throw null;
    }

    public void zzac() {
    }

    public void zzad(zzgr zzgrVar) {
        throw null;
    }

    public void zzae() {
    }

    public abstract boolean zzaf(long j10, long j11, zzqu zzquVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, zzaf zzafVar);

    public boolean zzag(zzaf zzafVar) {
        return false;
    }

    public final float zzah() {
        return this.zzu;
    }

    public final long zzai() {
        return this.zzal;
    }

    public final zzqu zzaj() {
        return this.zzw;
    }

    public zzqv zzak(Throwable th2, zzqx zzqxVar) {
        return new zzqv(th2, zzqxVar);
    }

    public final zzqx zzal() {
        return this.zzD;
    }

    public void zzam(zzgr zzgrVar) {
    }

    public final void zzan() throws zzhj {
        zzaf zzafVar;
        if (this.zzw != null || this.zzV || (zzafVar = this.zzp) == null) {
            return;
        }
        if (this.zzao == null && zzag(zzafVar)) {
            zzaf zzafVar2 = this.zzp;
            zzT();
            String str = zzafVar2.zzm;
            if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                this.zzi.zzn(32);
            } else {
                this.zzi.zzn(1);
            }
            this.zzV = true;
            return;
        }
        zzqa zzqaVar = this.zzao;
        this.zzan = zzqaVar;
        zzaf zzafVar3 = this.zzp;
        String str2 = zzafVar3.zzm;
        if (zzqaVar != null && zzqb.zza) {
            zzpr zzprVarZza = zzqaVar.zza();
            throw zzbe(zzprVarZza, this.zzp, false, zzprVarZza.zza);
        }
        try {
            if (this.zzB == null) {
                try {
                    List listZzW = zzW(this.zzd, zzafVar3, false);
                    listZzW.isEmpty();
                    this.zzB = new ArrayDeque();
                    if (!listZzW.isEmpty()) {
                        this.zzB.add((zzqx) listZzW.get(0));
                    }
                    this.zzC = null;
                } catch (zzrj e4) {
                    throw new zzqz(this.zzp, (Throwable) e4, false, -49998);
                }
            }
            if (this.zzB.isEmpty()) {
                throw new zzqz(this.zzp, (Throwable) null, false, -49999);
            }
            zzqx zzqxVar = (zzqx) this.zzB.peekFirst();
            while (this.zzw == null) {
                zzqx zzqxVar2 = (zzqx) this.zzB.peekFirst();
                if (!zzav(zzqxVar2)) {
                    return;
                }
                try {
                    zzax(zzqxVar2, null);
                } catch (Exception e10) {
                    if (zzqxVar2 != zzqxVar) {
                        throw e10;
                    }
                    try {
                        zzee.zze("MediaCodecRenderer", "Preferred decoder instantiation failed. Sleeping for 50ms then retrying.");
                        Thread.sleep(50L);
                        zzax(zzqxVar2, null);
                    } catch (Exception e11) {
                        zzee.zzf("MediaCodecRenderer", "Failed to initialize decoder: ".concat(String.valueOf(zzqxVar2)), e11);
                        this.zzB.removeFirst();
                        zzqz zzqzVar = new zzqz(this.zzp, (Throwable) e11, false, zzqxVar2);
                        zzX(zzqzVar);
                        zzqz zzqzVar2 = this.zzC;
                        if (zzqzVar2 == null) {
                            this.zzC = zzqzVar;
                        } else {
                            this.zzC = zzqz.zza(zzqzVar2, zzqzVar);
                        }
                        if (this.zzB.isEmpty()) {
                            throw this.zzC;
                        }
                    }
                }
            }
            this.zzB = null;
        } catch (zzqz e12) {
            throw zzbe(e12, this.zzp, false, PlaybackException.ERROR_CODE_DECODER_INIT_FAILED);
        }
    }

    public void zzao(long j10) {
        while (true) {
            int i10 = this.zzam;
            if (i10 == 0 || j10 < this.zzo[0]) {
                return;
            }
            long[] jArr = this.zzm;
            this.zzak = jArr[0];
            this.zzal = this.zzn[0];
            int i11 = i10 - 1;
            this.zzam = i11;
            System.arraycopy(jArr, 1, jArr, 0, i11);
            long[] jArr2 = this.zzn;
            System.arraycopy(jArr2, 1, jArr2, 0, this.zzam);
            long[] jArr3 = this.zzo;
            System.arraycopy(jArr3, 1, jArr3, 0, this.zzam);
            zzac();
        }
    }

    public void zzap(zzaf zzafVar) {
    }

    public final void zzaq() {
        try {
            zzqu zzquVar = this.zzw;
            if (zzquVar != null) {
                zzquVar.zzl();
                this.zza.zzb++;
                zzZ(this.zzD.zza);
            }
        } finally {
            this.zzw = null;
            this.zzr = null;
            this.zzan = null;
            zzas();
        }
    }

    public void zzar() {
        zzaz();
        zzaA();
        this.zzP = -9223372036854775807L;
        this.zzad = false;
        this.zzac = false;
        this.zzL = false;
        this.zzM = false;
        this.zzT = false;
        this.zzU = false;
        this.zzk.clear();
        this.zzaf = -9223372036854775807L;
        this.zzag = -9223372036854775807L;
        zzqp zzqpVar = this.zzO;
        if (zzqpVar != null) {
            zzqpVar.zzc();
        }
        this.zzaa = 0;
        this.zzab = 0;
        this.zzZ = this.zzY ? 1 : 0;
    }

    public final void zzas() {
        zzar();
        this.zzO = null;
        this.zzB = null;
        this.zzD = null;
        this.zzx = null;
        this.zzy = null;
        this.zzz = false;
        this.zzae = false;
        this.zzA = -1.0f;
        this.zzE = 0;
        this.zzF = false;
        this.zzG = false;
        this.zzH = false;
        this.zzI = false;
        this.zzJ = false;
        this.zzK = false;
        this.zzN = false;
        this.zzY = false;
        this.zzZ = 0;
        this.zzs = false;
    }

    public final boolean zzat() throws zzhj {
        boolean zZzau = zzau();
        if (zZzau) {
            zzan();
        }
        return zZzau;
    }

    public final boolean zzau() {
        if (this.zzw == null) {
            return false;
        }
        int i10 = this.zzab;
        if (i10 == 3 || this.zzG || ((this.zzH && !this.zzae) || (this.zzI && this.zzad))) {
            zzaq();
            return true;
        }
        if (i10 == 2) {
            int i11 = zzew.zza;
            zzdl.zzf(i11 >= 23);
            if (i11 >= 23) {
                try {
                    zzaB();
                } catch (zzhj e4) {
                    zzee.zzf("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e4);
                    zzaq();
                    return true;
                }
            }
        }
        zzab();
        return false;
    }

    public boolean zzav(zzqx zzqxVar) {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzha, com.google.android.gms.internal.ads.zzko
    public final int zze() {
        return 8;
    }

    @Override // com.google.android.gms.internal.ads.zzha
    public void zzs() {
        this.zzp = null;
        this.zzak = -9223372036854775807L;
        this.zzal = -9223372036854775807L;
        this.zzam = 0;
        zzau();
    }

    @Override // com.google.android.gms.internal.ads.zzha
    public void zzt(boolean z10, boolean z11) {
        this.zza = new zzhb();
    }

    @Override // com.google.android.gms.internal.ads.zzha
    public void zzu(long j10, boolean z10) {
        this.zzah = false;
        this.zzai = false;
        if (this.zzV) {
            this.zzi.zzb();
            this.zzh.zzb();
            this.zzW = false;
        } else {
            zzat();
        }
        zzet zzetVar = this.zzj;
        if (zzetVar.zza() > 0) {
            this.zzaj = true;
        }
        zzetVar.zze();
        int i10 = this.zzam;
        if (i10 != 0) {
            int i11 = i10 - 1;
            this.zzal = this.zzn[i11];
            this.zzak = this.zzm[i11];
            this.zzam = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzha
    public void zzv() {
        try {
            zzT();
            zzaq();
        } finally {
            this.zzao = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzha
    public final void zzy(zzaf[] zzafVarArr, long j10, long j11) {
        if (this.zzal == -9223372036854775807L) {
            zzdl.zzf(this.zzak == -9223372036854775807L);
            this.zzak = j10;
            this.zzal = j11;
            return;
        }
        int i10 = this.zzam;
        if (i10 == 10) {
            zzee.zze("MediaCodecRenderer", "Too many stream changes, so dropping offset: " + this.zzn[9]);
        } else {
            this.zzam = i10 + 1;
        }
        long[] jArr = this.zzm;
        int i11 = this.zzam - 1;
        jArr[i11] = j10;
        this.zzn[i11] = j11;
        this.zzo[i11] = this.zzaf;
    }
}
