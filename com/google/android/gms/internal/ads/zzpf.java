package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.PlaybackException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class zzpf implements zzoi {
    private static final Object zza = new Object();
    private static ExecutorService zzb;
    private static int zzc;
    private long zzA;
    private long zzB;
    private long zzC;
    private int zzD;
    private boolean zzE;
    private boolean zzF;
    private long zzG;
    private float zzH;
    private ByteBuffer zzI;
    private int zzJ;
    private ByteBuffer zzK;
    private byte[] zzL;
    private int zzM;
    private boolean zzN;
    private boolean zzO;
    private boolean zzP;
    private boolean zzQ;
    private int zzR;
    private zzl zzS;
    private zzor zzT;
    private long zzU;
    private boolean zzV;
    private boolean zzW;
    private final zzov zzX;
    private final zznq zzd;
    private final zzon zze;
    private final zzpo zzf;
    private final zzfqk zzg;
    private final zzfqk zzh;
    private final zzdo zzi;
    private final zzom zzj;
    private final ArrayDeque zzk;
    private zzpd zzl;
    private final zzoy zzm;
    private final zzoy zzn;
    private final zzos zzo;
    private zzno zzp;
    private zzof zzq;
    private zzou zzr;
    private zzou zzs;
    private zzdb zzt;
    private AudioTrack zzu;
    private zzk zzv;
    private zzox zzw;
    private zzox zzx;
    private final zzby zzy;
    private long zzz;

    public /* synthetic */ zzpf(zzot zzotVar, zzpe zzpeVar) {
        this.zzd = zzotVar.zzb;
        this.zzX = zzotVar.zzc;
        int i10 = zzew.zza;
        this.zzo = zzotVar.zza;
        zzdo zzdoVar = new zzdo(zzdm.zza);
        this.zzi = zzdoVar;
        zzdoVar.zze();
        this.zzj = new zzom(new zzpa(this, null));
        zzon zzonVar = new zzon();
        this.zze = zzonVar;
        zzpo zzpoVar = new zzpo();
        this.zzf = zzpoVar;
        this.zzg = zzfqk.zzr(new zzdi(), zzonVar, zzpoVar);
        this.zzh = zzfqk.zzp(new zzpn());
        this.zzH = 1.0f;
        this.zzv = zzk.zza;
        this.zzR = 0;
        this.zzS = new zzl(0, 0.0f);
        zzby zzbyVar = zzby.zza;
        this.zzx = new zzox(zzbyVar, false, 0L, 0L, null);
        this.zzy = zzbyVar;
        this.zzk = new ArrayDeque();
        this.zzm = new zzoy(100L);
        this.zzn = new zzoy(100L);
    }

    public static /* synthetic */ void zzD(AudioTrack audioTrack, zzdo zzdoVar) {
        try {
            audioTrack.flush();
            audioTrack.release();
            zzdoVar.zze();
            synchronized (zza) {
                int i10 = zzc - 1;
                zzc = i10;
                if (i10 == 0) {
                    zzb.shutdown();
                    zzb = null;
                }
            }
        } catch (Throwable th2) {
            zzdoVar.zze();
            synchronized (zza) {
                int i11 = zzc - 1;
                zzc = i11;
                if (i11 == 0) {
                    zzb.shutdown();
                    zzb = null;
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zzF() {
        zzou zzouVar = this.zzs;
        return zzouVar.zzc == 0 ? this.zzz / ((long) zzouVar.zzb) : this.zzA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zzG() {
        zzou zzouVar = this.zzs;
        return zzouVar.zzc == 0 ? this.zzB / ((long) zzouVar.zzd) : this.zzC;
    }

    private final AudioTrack zzH(zzou zzouVar) throws zzoe {
        try {
            return zzouVar.zzb(false, this.zzv, this.zzR);
        } catch (zzoe e4) {
            zzof zzofVar = this.zzq;
            if (zzofVar != null) {
                zzofVar.zza(e4);
            }
            throw e4;
        }
    }

    private final zzox zzI() {
        zzox zzoxVar = this.zzw;
        if (zzoxVar != null) {
            return zzoxVar;
        }
        return !this.zzk.isEmpty() ? (zzox) this.zzk.getLast() : this.zzx;
    }

    private final void zzJ(long j10) {
        zzby zzbyVar;
        boolean z10;
        if (zzT()) {
            zzov zzovVar = this.zzX;
            zzbyVar = zzI().zza;
            zzovVar.zzc(zzbyVar);
        } else {
            zzbyVar = zzby.zza;
        }
        zzby zzbyVar2 = zzbyVar;
        if (zzT()) {
            zzov zzovVar2 = this.zzX;
            z10 = zzI().zzb;
            zzovVar2.zzd(z10);
        } else {
            z10 = false;
        }
        this.zzk.add(new zzox(zzbyVar2, z10, Math.max(0L, j10), this.zzs.zza(zzG()), null));
        zzO();
        zzof zzofVar = this.zzq;
        if (zzofVar != null) {
            ((zzpk) zzofVar).zza.zzc.zzs(z10);
        }
    }

    private final void zzK() {
        if (this.zzO) {
            return;
        }
        this.zzO = true;
        this.zzj.zzc(zzG());
        this.zzu.stop();
    }

    private final void zzL(long j10) throws Exception {
        ByteBuffer byteBufferZzb;
        if (!this.zzt.zzh()) {
            ByteBuffer byteBuffer = this.zzI;
            if (byteBuffer == null) {
                byteBuffer = zzde.zza;
            }
            zzP(byteBuffer, j10);
            return;
        }
        while (!this.zzt.zzg()) {
            do {
                byteBufferZzb = this.zzt.zzb();
                if (byteBufferZzb.hasRemaining()) {
                    zzP(byteBufferZzb, j10);
                } else {
                    ByteBuffer byteBuffer2 = this.zzI;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.zzt.zze(this.zzI);
                    }
                }
            } while (!byteBufferZzb.hasRemaining());
            return;
        }
    }

    private final void zzM(zzby zzbyVar, boolean z10) {
        zzox zzoxVarZzI = zzI();
        if (zzbyVar.equals(zzoxVarZzI.zza) && z10 == zzoxVarZzI.zzb) {
            return;
        }
        long j10 = -9223372036854775807L;
        zzox zzoxVar = new zzox(zzbyVar, z10, j10, j10, null);
        if (zzR()) {
            this.zzw = zzoxVar;
        } else {
            this.zzx = zzoxVar;
        }
    }

    private final void zzN() {
        if (zzR()) {
            if (zzew.zza >= 21) {
                this.zzu.setVolume(this.zzH);
                return;
            }
            AudioTrack audioTrack = this.zzu;
            float f10 = this.zzH;
            audioTrack.setStereoVolume(f10, f10);
        }
    }

    private final void zzO() {
        zzdb zzdbVar = this.zzs.zzi;
        this.zzt = zzdbVar;
        zzdbVar.zzc();
    }

    private final void zzP(ByteBuffer byteBuffer, long j10) throws Exception {
        int iWrite;
        zzof zzofVar;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.zzK;
            if (byteBuffer2 != null) {
                zzdl.zzd(byteBuffer2 == byteBuffer);
            } else {
                this.zzK = byteBuffer;
                if (zzew.zza < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.zzL;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.zzL = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.zzL, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.zzM = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            int i10 = zzew.zza;
            if (i10 < 21) {
                int iZza = this.zzj.zza(this.zzB);
                if (iZza > 0) {
                    iWrite = this.zzu.write(this.zzL, this.zzM, Math.min(iRemaining2, iZza));
                    if (iWrite > 0) {
                        this.zzM += iWrite;
                        byteBuffer.position(byteBuffer.position() + iWrite);
                    }
                } else {
                    iWrite = 0;
                }
            } else {
                iWrite = this.zzu.write(byteBuffer, iRemaining2, 1);
            }
            this.zzU = SystemClock.elapsedRealtime();
            if (iWrite < 0) {
                zzoh zzohVar = new zzoh(iWrite, this.zzs.zza, ((i10 >= 24 && iWrite == -6) || iWrite == -32) && this.zzC > 0);
                zzof zzofVar2 = this.zzq;
                if (zzofVar2 != null) {
                    zzofVar2.zza(zzohVar);
                }
                if (zzohVar.zzb) {
                    throw zzohVar;
                }
                this.zzn.zzb(zzohVar);
                return;
            }
            this.zzn.zza();
            if (zzS(this.zzu)) {
                if (this.zzC > 0) {
                    this.zzW = false;
                }
                if (this.zzP && (zzofVar = this.zzq) != null && iWrite < iRemaining2 && !this.zzW) {
                    zzpl zzplVar = ((zzpk) zzofVar).zza;
                    if (zzplVar.zzl != null) {
                        zzplVar.zzl.zza();
                    }
                }
            }
            int i11 = this.zzs.zzc;
            if (i11 == 0) {
                this.zzB += (long) iWrite;
            }
            if (iWrite == iRemaining2) {
                if (i11 != 0) {
                    zzdl.zzf(byteBuffer == this.zzI);
                    this.zzC = (((long) this.zzD) * ((long) this.zzJ)) + this.zzC;
                }
                this.zzK = null;
            }
        }
    }

    private final boolean zzQ() throws Exception {
        if (!this.zzt.zzh()) {
            ByteBuffer byteBuffer = this.zzK;
            if (byteBuffer == null) {
                return true;
            }
            zzP(byteBuffer, Long.MIN_VALUE);
            return this.zzK == null;
        }
        this.zzt.zzd();
        zzL(Long.MIN_VALUE);
        if (!this.zzt.zzg()) {
            return false;
        }
        ByteBuffer byteBuffer2 = this.zzK;
        return byteBuffer2 == null || !byteBuffer2.hasRemaining();
    }

    private final boolean zzR() {
        return this.zzu != null;
    }

    private static boolean zzS(AudioTrack audioTrack) {
        return zzew.zza >= 29 && audioTrack.isOffloadedPlayback();
    }

    private final boolean zzT() {
        if (!"audio/raw".equals(this.zzs.zza.zzm)) {
            return false;
        }
        int i10 = this.zzs.zza.zzB;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final int zza(zzaf zzafVar) {
        if (!"audio/raw".equals(zzafVar.zzm)) {
            if (!this.zzV) {
                int i10 = zzew.zza;
            }
            return this.zzd.zza(zzafVar) != null ? 2 : 0;
        }
        boolean zZzW = zzew.zzW(zzafVar.zzB);
        int i11 = zzafVar.zzB;
        if (zZzW) {
            return i11 != 2 ? 1 : 2;
        }
        zzee.zze("DefaultAudioSink", "Invalid PCM encoding: " + i11);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final long zzb(boolean z10) {
        long jZzs;
        if (!zzR() || this.zzF) {
            return Long.MIN_VALUE;
        }
        long jMin = Math.min(this.zzj.zzb(z10), this.zzs.zza(zzG()));
        while (!this.zzk.isEmpty() && jMin >= ((zzox) this.zzk.getFirst()).zzd) {
            this.zzx = (zzox) this.zzk.remove();
        }
        zzox zzoxVar = this.zzx;
        long j10 = jMin - zzoxVar.zzd;
        if (zzoxVar.zza.equals(zzby.zza)) {
            jZzs = this.zzx.zzc + j10;
        } else if (this.zzk.isEmpty()) {
            jZzs = this.zzX.zza(j10) + this.zzx.zzc;
        } else {
            zzox zzoxVar2 = (zzox) this.zzk.getFirst();
            jZzs = zzoxVar2.zzc - zzew.zzs(zzoxVar2.zzd - jMin, this.zzx.zza.zzc);
        }
        return jZzs + this.zzs.zza(this.zzX.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final zzby zzc() {
        return zzI().zza;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0158  */
    /* JADX WARN: Code duplicated, block: B:55:0x015b  */
    @Override // com.google.android.gms.internal.ads.zzoi
    public final void zzd(zzaf zzafVar, int i10, int[] iArr) throws zzod {
        int iIntValue;
        int i11;
        zzdb zzdbVar;
        int iIntValue2;
        int iZzo;
        int i12;
        int iZzo2;
        int iZzf;
        int i13;
        zzou zzouVar;
        int[] iArr2;
        if ("audio/raw".equals(zzafVar.zzm)) {
            zzdl.zzd(zzew.zzW(zzafVar.zzB));
            iZzo = zzew.zzo(zzafVar.zzB, zzafVar.zzz);
            zzfqh zzfqhVar = new zzfqh();
            zzfqhVar.zzh(this.zzg);
            zzfqhVar.zzg(this.zzX.zze());
            zzdb zzdbVar2 = new zzdb(zzfqhVar.zzi());
            if (zzdbVar2.equals(this.zzt)) {
                zzdbVar2 = this.zzt;
            }
            this.zzf.zzq(zzafVar.zzC, zzafVar.zzD);
            if (zzew.zza < 21 && zzafVar.zzz == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i14 = 0; i14 < 6; i14++) {
                    iArr2[i14] = i14;
                }
            } else {
                iArr2 = iArr;
            }
            this.zze.zzo(iArr2);
            try {
                zzdc zzdcVarZza = zzdbVar2.zza(new zzdc(zzafVar.zzA, zzafVar.zzz, zzafVar.zzB));
                iIntValue = zzdcVarZza.zzd;
                int i15 = zzdcVarZza.zzb;
                int i16 = zzdcVarZza.zzc;
                iIntValue2 = zzew.zzj(i16);
                iZzo2 = zzew.zzo(iIntValue, i16);
                zzdbVar = zzdbVar2;
                i12 = i15;
                i11 = 0;
            } catch (zzdd e4) {
                throw new zzod(e4, zzafVar);
            }
        } else {
            zzdb zzdbVar3 = new zzdb(zzfqk.zzo());
            int i17 = zzafVar.zzA;
            int i18 = zzew.zza;
            Pair pairZza = this.zzd.zza(zzafVar);
            if (pairZza == null) {
                throw new zzod("Unable to configure passthrough for: ".concat(String.valueOf(zzafVar)), zzafVar);
            }
            iIntValue = ((Integer) pairZza.first).intValue();
            i11 = 2;
            zzdbVar = zzdbVar3;
            iIntValue2 = ((Integer) pairZza.second).intValue();
            iZzo = -1;
            i12 = i17;
            iZzo2 = -1;
        }
        if (iIntValue == 0) {
            throw new zzod("Invalid output encoding (mode=" + i11 + ") for: " + String.valueOf(zzafVar), zzafVar);
        }
        if (iIntValue2 == 0) {
            throw new zzod("Invalid output channel config (mode=" + i11 + ") for: " + String.valueOf(zzafVar), zzafVar);
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i12, iIntValue2, iIntValue);
        zzdl.zzf(minBufferSize != -2);
        int i19 = iZzo2 != -1 ? iZzo2 : 1;
        int i20 = zzafVar.zzi;
        int i21 = 250000;
        if (i11 != 0) {
            if (i11 != 1) {
                int i22 = 5;
                if (iIntValue == 5) {
                    i21 = 500000;
                    iIntValue = 5;
                } else {
                    i22 = iIntValue;
                }
                iZzo2 = iZzo2;
                iZzf = zzfsr.zza((((long) i21) * ((long) (i20 != -1 ? zzfsp.zza(i20, 8, RoundingMode.CEILING) : zzph.zzb(iIntValue)))) / 1000000);
                i13 = i22;
            } else {
                iZzf = zzfsr.zza((((long) zzph.zzb(iIntValue)) * 50000000) / 1000000);
            }
            int iMax = (((Math.max(minBufferSize, iZzf) + i19) - 1) / i19) * i19;
            this.zzV = false;
            zzouVar = new zzou(zzafVar, iZzo, i11, iZzo2, i12, iIntValue2, i13, iMax, zzdbVar);
            if (zzR()) {
                this.zzr = zzouVar;
            } else {
                this.zzs = zzouVar;
            }
        }
        iZzf = zzew.zzf(minBufferSize * 4, zzph.zza(250000, i12, i19), zzph.zza(750000, i12, i19));
        i13 = iIntValue;
        int iMax2 = (((Math.max(minBufferSize, iZzf) + i19) - 1) / i19) * i19;
        this.zzV = false;
        zzouVar = new zzou(zzafVar, iZzo, i11, iZzo2, i12, iIntValue2, i13, iMax2, zzdbVar);
        if (zzR()) {
            this.zzr = zzouVar;
        } else {
            this.zzs = zzouVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final void zze() {
        if (zzR()) {
            this.zzz = 0L;
            this.zzA = 0L;
            this.zzB = 0L;
            this.zzC = 0L;
            this.zzW = false;
            this.zzD = 0;
            this.zzx = new zzox(zzI().zza, zzI().zzb, 0L, 0L, null);
            this.zzG = 0L;
            this.zzw = null;
            this.zzk.clear();
            this.zzI = null;
            this.zzJ = 0;
            this.zzK = null;
            this.zzO = false;
            this.zzN = false;
            this.zzf.zzp();
            zzO();
            if (this.zzj.zzh()) {
                this.zzu.pause();
            }
            if (zzS(this.zzu)) {
                zzpd zzpdVar = this.zzl;
                zzpdVar.getClass();
                zzpdVar.zzb(this.zzu);
            }
            if (zzew.zza < 21 && !this.zzQ) {
                this.zzR = 0;
            }
            zzou zzouVar = this.zzr;
            if (zzouVar != null) {
                this.zzs = zzouVar;
                this.zzr = null;
            }
            this.zzj.zzd();
            final AudioTrack audioTrack = this.zzu;
            final zzdo zzdoVar = this.zzi;
            zzdoVar.zzc();
            synchronized (zza) {
                if (zzb == null) {
                    zzb = zzew.zzR("ExoPlayer:AudioTrackReleaseThread");
                }
                zzc++;
                zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzoo
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzpf.zzD(audioTrack, zzdoVar);
                    }
                });
            }
            this.zzu = null;
        }
        this.zzn.zza();
        this.zzm.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final void zzf() {
        this.zzE = true;
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final void zzg() {
        this.zzP = false;
        if (zzR() && this.zzj.zzk()) {
            this.zzu.pause();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final void zzh() {
        this.zzP = true;
        if (zzR()) {
            this.zzj.zzf();
            this.zzu.play();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final void zzi() {
        if (!this.zzN && zzR() && zzQ()) {
            zzK();
            this.zzN = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final void zzj() {
        zze();
        zzfqk zzfqkVar = this.zzg;
        int size = zzfqkVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((zzde) zzfqkVar.get(i10)).zzf();
        }
        zzfqk zzfqkVar2 = this.zzh;
        int size2 = zzfqkVar2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((zzde) zzfqkVar2.get(i11)).zzf();
        }
        zzdb zzdbVar = this.zzt;
        if (zzdbVar != null) {
            zzdbVar.zzf();
        }
        this.zzP = false;
        this.zzV = false;
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final void zzk(zzk zzkVar) {
        if (this.zzv.equals(zzkVar)) {
            return;
        }
        this.zzv = zzkVar;
        zze();
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final void zzl(int i10) {
        if (this.zzR != i10) {
            this.zzR = i10;
            this.zzQ = i10 != 0;
            zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final void zzm(zzl zzlVar) {
        if (this.zzS.equals(zzlVar)) {
            return;
        }
        int i10 = zzlVar.zza;
        if (this.zzu != null) {
            int i11 = this.zzS.zza;
        }
        this.zzS = zzlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final void zzn(zzof zzofVar) {
        this.zzq = zzofVar;
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final void zzo(zzby zzbyVar) {
        zzM(new zzby(zzew.zza(zzbyVar.zzc, 0.1f, 8.0f), zzew.zza(zzbyVar.zzd, 0.1f, 8.0f)), zzI().zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final void zzp(zzno zznoVar) {
        this.zzp = zznoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final void zzq(AudioDeviceInfo audioDeviceInfo) {
        zzor zzorVar = audioDeviceInfo == null ? null : new zzor(audioDeviceInfo);
        this.zzT = zzorVar;
        AudioTrack audioTrack = this.zzu;
        if (audioTrack != null) {
            zzop.zza(audioTrack, zzorVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final void zzr(boolean z10) {
        zzM(zzI().zza, z10);
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final void zzs(float f10) {
        if (this.zzH != f10) {
            this.zzH = f10;
            zzN();
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0297 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:182:0x0375 A[Catch: zzoe -> 0x0379, TryCatch #2 {zzoe -> 0x0379, blocks: (B:37:0x0089, B:50:0x00cc, B:52:0x00d4, B:54:0x00da, B:55:0x00e1, B:56:0x00f3, B:58:0x00f9, B:60:0x00fd, B:61:0x0102, B:65:0x0118, B:69:0x0130, B:70:0x0135, B:46:0x009e, B:48:0x00a7, B:180:0x036d, B:182:0x0375, B:183:0x0378, B:40:0x0092, B:42:0x0097), top: B:195:0x0089, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:200:? A[Catch: zzoe -> 0x0379, SYNTHETIC, TRY_LEAVE, TryCatch #2 {zzoe -> 0x0379, blocks: (B:37:0x0089, B:50:0x00cc, B:52:0x00d4, B:54:0x00da, B:55:0x00e1, B:56:0x00f3, B:58:0x00f9, B:60:0x00fd, B:61:0x0102, B:65:0x0118, B:69:0x0130, B:70:0x0135, B:46:0x009e, B:48:0x00a7, B:180:0x036d, B:182:0x0375, B:183:0x0378, B:40:0x0092, B:42:0x0097), top: B:195:0x0089, inners: #3 }] */
    @Override // com.google.android.gms.internal.ads.zzoi
    public final boolean zzt(ByteBuffer byteBuffer, long j10, int i10) throws Exception {
        AudioTrack audioTrackZzH;
        zzno zznoVar;
        boolean z10;
        int iZza;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        ByteBuffer byteBuffer2 = this.zzI;
        zzdl.zzd(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.zzr != null) {
            if (!zzQ()) {
                return false;
            }
            zzou zzouVar = this.zzr;
            zzou zzouVar2 = this.zzs;
            if (zzouVar2.zzc == zzouVar.zzc && zzouVar2.zzg == zzouVar.zzg && zzouVar2.zze == zzouVar.zze && zzouVar2.zzf == zzouVar.zzf && zzouVar2.zzd == zzouVar.zzd) {
                this.zzs = zzouVar;
                this.zzr = null;
                if (zzS(this.zzu)) {
                    if (this.zzu.getPlayState() == 3) {
                        this.zzu.setOffloadEndOfStream();
                    }
                    AudioTrack audioTrack = this.zzu;
                    zzaf zzafVar = this.zzs.zza;
                    audioTrack.setOffloadDelayPadding(zzafVar.zzC, zzafVar.zzD);
                    this.zzW = true;
                }
            } else {
                zzK();
                if (zzu()) {
                    return false;
                }
                zze();
            }
            zzJ(j10);
        }
        if (!zzR()) {
            try {
                if (!this.zzi.zzd()) {
                    return false;
                }
                try {
                    zzou zzouVar3 = this.zzs;
                    zzouVar3.getClass();
                    audioTrackZzH = zzH(zzouVar3);
                } catch (zzoe e4) {
                    zzou zzouVar4 = this.zzs;
                    if (zzouVar4.zzh > 1000000) {
                        zzou zzouVar5 = new zzou(zzouVar4.zza, zzouVar4.zzb, zzouVar4.zzc, zzouVar4.zzd, zzouVar4.zze, zzouVar4.zzf, zzouVar4.zzg, PlaybackException.CUSTOM_ERROR_CODE_BASE, zzouVar4.zzi);
                        try {
                            audioTrackZzH = zzH(zzouVar5);
                            this.zzs = zzouVar5;
                        } catch (zzoe e10) {
                            try {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e4, e10);
                            } catch (Exception unused) {
                            }
                            if (this.zzs.zzc()) {
                                throw e4;
                            }
                            this.zzV = true;
                            throw e4;
                        }
                    }
                    if (this.zzs.zzc()) {
                        throw e4;
                    }
                    this.zzV = true;
                    throw e4;
                }
                this.zzu = audioTrackZzH;
                if (zzS(audioTrackZzH)) {
                    AudioTrack audioTrack2 = this.zzu;
                    if (this.zzl == null) {
                        this.zzl = new zzpd(this);
                    }
                    this.zzl.zza(audioTrack2);
                    AudioTrack audioTrack3 = this.zzu;
                    zzaf zzafVar2 = this.zzs.zza;
                    audioTrack3.setOffloadDelayPadding(zzafVar2.zzC, zzafVar2.zzD);
                }
                int i18 = zzew.zza;
                if (i18 >= 31 && (zznoVar = this.zzp) != null) {
                    zzoq.zza(this.zzu, zznoVar);
                }
                this.zzR = this.zzu.getAudioSessionId();
                zzom zzomVar = this.zzj;
                AudioTrack audioTrack4 = this.zzu;
                zzou zzouVar6 = this.zzs;
                zzomVar.zze(audioTrack4, zzouVar6.zzc == 2, zzouVar6.zzg, zzouVar6.zzd, zzouVar6.zzh);
                zzN();
                int i19 = this.zzS.zza;
                zzor zzorVar = this.zzT;
                if (zzorVar != null && i18 >= 23) {
                    zzop.zza(this.zzu, zzorVar);
                }
                this.zzF = true;
            } catch (zzoe e11) {
                if (e11.zzb) {
                    throw e11;
                }
                this.zzm.zzb(e11);
                return false;
            }
        }
        this.zzm.zza();
        if (this.zzF) {
            this.zzG = Math.max(0L, j10);
            this.zzE = false;
            this.zzF = false;
            zzJ(j10);
            if (this.zzP) {
                zzh();
            }
        }
        if (!this.zzj.zzj(zzG())) {
            return false;
        }
        if (this.zzI == null) {
            zzdl.zzd(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            zzou zzouVar7 = this.zzs;
            if (zzouVar7.zzc != 0 && this.zzD == 0) {
                int i20 = zzouVar7.zzg;
                switch (i20) {
                    case 5:
                    case 6:
                    case 18:
                        z10 = true;
                        iZza = zzyv.zza(byteBuffer);
                        this.zzD = iZza;
                        if (iZza == 0) {
                            return z10;
                        }
                        break;
                    case 7:
                    case 8:
                        int iPosition = byteBuffer.position();
                        byte b10 = byteBuffer.get(iPosition);
                        if (b10 != -2) {
                            if (b10 != -1) {
                                if (b10 != 31) {
                                    i11 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                                    i16 = byteBuffer.get(iPosition + 5) & 252;
                                    i15 = 2;
                                } else {
                                    i13 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                                    i14 = iPosition + 6;
                                }
                                i12 = i16 >> i15;
                            } else {
                                i13 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                                i14 = iPosition + 7;
                            }
                            i11 = i13;
                            i15 = 2;
                            i16 = byteBuffer.get(i14) & 60;
                            i12 = i16 >> i15;
                        } else {
                            i11 = (byteBuffer.get(iPosition + 5) & 1) << 6;
                            i12 = (byteBuffer.get(iPosition + 4) & 252) >> 2;
                        }
                        int i21 = i12 | i11;
                        z10 = true;
                        iZza = (i21 + 1) * 32;
                        this.zzD = iZza;
                        if (iZza == 0) {
                            return z10;
                        }
                        break;
                    case 9:
                        iZza = zzaao.zzc(zzew.zzk(byteBuffer, byteBuffer.position()));
                        if (iZza == -1) {
                            throw new IllegalArgumentException();
                        }
                        z10 = true;
                        this.zzD = iZza;
                        if (iZza == 0) {
                            return z10;
                        }
                        break;
                    case 10:
                    case 16:
                        iZza = 1024;
                        z10 = true;
                        this.zzD = iZza;
                        if (iZza == 0) {
                            return z10;
                        }
                        break;
                    case 11:
                    case 12:
                        iZza = 2048;
                        z10 = true;
                        this.zzD = iZza;
                        if (iZza == 0) {
                            return z10;
                        }
                        break;
                    case 13:
                    case 19:
                    default:
                        throw new IllegalStateException(alldocumentreader.office.viewer.filereader.utils.d.b("Unexpected audio encoding: ", i20));
                    case 14:
                        int iPosition2 = byteBuffer.position();
                        int iLimit = byteBuffer.limit() - 10;
                        int i22 = iPosition2;
                        while (true) {
                            if (i22 > iLimit) {
                                i17 = -1;
                            } else if ((zzew.zzk(byteBuffer, i22 + 4) & (-2)) == -126718022) {
                                i17 = i22 - iPosition2;
                            } else {
                                i22++;
                            }
                        }
                        if (i17 == -1) {
                            iZza = 0;
                        } else {
                            iZza = (40 << ((byteBuffer.get((byteBuffer.position() + i17) + ((byteBuffer.get((byteBuffer.position() + i17) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7)) * 16;
                        }
                        z10 = true;
                        this.zzD = iZza;
                        if (iZza == 0) {
                            return z10;
                        }
                        break;
                    case 15:
                        iZza = 512;
                        z10 = true;
                        this.zzD = iZza;
                        if (iZza == 0) {
                            return z10;
                        }
                        break;
                    case 17:
                        byte[] bArr = new byte[16];
                        int iPosition3 = byteBuffer.position();
                        byteBuffer.get(bArr);
                        byteBuffer.position(iPosition3);
                        iZza = zzyy.zza(new zzem(bArr, 16)).zzc;
                        z10 = true;
                        this.zzD = iZza;
                        if (iZza == 0) {
                            return z10;
                        }
                        break;
                    case 20:
                        iZza = zzaas.zza(byteBuffer);
                        z10 = true;
                        this.zzD = iZza;
                        if (iZza == 0) {
                            return z10;
                        }
                        break;
                }
            }
            if (this.zzw != null) {
                if (!zzQ()) {
                    return false;
                }
                zzJ(j10);
                this.zzw = null;
            }
            long jZzF = (((zzF() - this.zzf.zzo()) * 1000000) / ((long) this.zzs.zza.zzA)) + this.zzG;
            if (!this.zzE && Math.abs(jZzF - j10) > 200000) {
                zzof zzofVar = this.zzq;
                if (zzofVar != null) {
                    zzofVar.zza(new zzog(j10, jZzF));
                }
                this.zzE = true;
            }
            if (this.zzE) {
                if (!zzQ()) {
                    return false;
                }
                long j11 = j10 - jZzF;
                this.zzG += j11;
                this.zzE = false;
                zzJ(j10);
                zzof zzofVar2 = this.zzq;
                if (zzofVar2 != null && j11 != 0) {
                    ((zzpk) zzofVar2).zza.zzab();
                }
            }
            if (this.zzs.zzc == 0) {
                this.zzz += (long) byteBuffer.remaining();
            } else {
                this.zzA = (((long) this.zzD) * ((long) i10)) + this.zzA;
            }
            this.zzI = byteBuffer;
            this.zzJ = i10;
        }
        zzL(j10);
        if (!this.zzI.hasRemaining()) {
            this.zzI = null;
            this.zzJ = 0;
            return true;
        }
        if (!this.zzj.zzi(zzG())) {
            return false;
        }
        zzee.zze("DefaultAudioSink", "Resetting stalled audio track");
        zze();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final boolean zzu() {
        return zzR() && this.zzj.zzg(zzG());
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final boolean zzv() {
        if (zzR()) {
            return this.zzN && !zzu();
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final boolean zzw(zzaf zzafVar) {
        return zza(zzafVar) != 0;
    }
}
