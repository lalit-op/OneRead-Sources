package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.exoplayer2.PlaybackException;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzpl extends zzra implements zzjq {
    private final Context zzb;
    private final zzob zzc;
    private final zzoi zzd;
    private int zze;
    private boolean zzf;
    private zzaf zzg;
    private long zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private zzkm zzl;

    public zzpl(Context context, zzqt zzqtVar, zzrc zzrcVar, boolean z10, Handler handler, zzoc zzocVar, zzoi zzoiVar) {
        super(1, zzqtVar, zzrcVar, false, 44100.0f);
        this.zzb = context.getApplicationContext();
        this.zzd = zzoiVar;
        this.zzc = new zzob(handler, zzocVar);
        zzoiVar.zzn(new zzpk(this, null));
    }

    private final int zzax(zzqx zzqxVar, zzaf zzafVar) {
        int i10;
        if (!"OMX.google.raw.decoder".equals(zzqxVar.zza) || (i10 = zzew.zza) >= 24 || (i10 == 23 && zzew.zzY(this.zzb))) {
            return zzafVar.zzn;
        }
        return -1;
    }

    private static List zzay(zzrc zzrcVar, zzaf zzafVar, boolean z10, zzoi zzoiVar) {
        zzqx zzqxVarZzd;
        String str = zzafVar.zzm;
        if (str == null) {
            return zzfqk.zzo();
        }
        if (zzoiVar.zzw(zzafVar) && (zzqxVarZzd = zzrp.zzd()) != null) {
            return zzfqk.zzp(zzqxVarZzd);
        }
        List listZzf = zzrp.zzf(str, false, false);
        String strZze = zzrp.zze(zzafVar);
        if (strZze == null) {
            return zzfqk.zzm(listZzf);
        }
        List listZzf2 = zzrp.zzf(strZze, false, false);
        zzfqh zzfqhVarZzi = zzfqk.zzi();
        zzfqhVarZzi.zzh(listZzf);
        zzfqhVarZzi.zzh(listZzf2);
        return zzfqhVarZzi.zzi();
    }

    private final void zzaz() {
        long jZzb = this.zzd.zzb(zzM());
        if (jZzb != Long.MIN_VALUE) {
            if (!this.zzj) {
                jZzb = Math.max(this.zzh, jZzb);
            }
            this.zzh = jZzb;
            this.zzj = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzkn, com.google.android.gms.internal.ads.zzko
    public final String zzK() {
        return "MediaCodecAudioRenderer";
    }

    @Override // com.google.android.gms.internal.ads.zzra, com.google.android.gms.internal.ads.zzkn
    public final boolean zzM() {
        return super.zzM() && this.zzd.zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzra, com.google.android.gms.internal.ads.zzkn
    public final boolean zzN() {
        return this.zzd.zzu() || super.zzN();
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final float zzP(float f10, zzaf zzafVar, zzaf[] zzafVarArr) {
        int iMax = -1;
        for (zzaf zzafVar2 : zzafVarArr) {
            int i10 = zzafVar2.zzA;
            if (i10 != -1) {
                iMax = Math.max(iMax, i10);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f10;
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final int zzQ(zzrc zzrcVar, zzaf zzafVar) {
        boolean z10;
        if (!zzbt.zzg(zzafVar.zzm)) {
            return 128;
        }
        int i10 = zzew.zza >= 21 ? 32 : 0;
        int i11 = zzafVar.zzF;
        boolean zZzaw = zzra.zzaw(zzafVar);
        if (zZzaw && this.zzd.zzw(zzafVar) && (i11 == 0 || zzrp.zzd() != null)) {
            return i10 | ShapeTypes.FLOW_CHART_PREPARATION;
        }
        if (("audio/raw".equals(zzafVar.zzm) && !this.zzd.zzw(zzafVar)) || !this.zzd.zzw(zzew.zzF(2, zzafVar.zzz, zzafVar.zzA))) {
            return 129;
        }
        List listZzay = zzay(zzrcVar, zzafVar, false, this.zzd);
        if (listZzay.isEmpty()) {
            return 129;
        }
        if (!zZzaw) {
            return ShapeTypes.DOUBLE_WAVE;
        }
        zzqx zzqxVar = (zzqx) listZzay.get(0);
        boolean zZze = zzqxVar.zze(zzafVar);
        if (!zZze) {
            int i12 = 1;
            while (true) {
                if (i12 >= listZzay.size()) {
                    z10 = true;
                    break;
                }
                zzqx zzqxVar2 = (zzqx) listZzay.get(i12);
                if (zzqxVar2.zze(zzafVar)) {
                    zzqxVar = zzqxVar2;
                    z10 = false;
                    zZze = true;
                    break;
                }
                i12++;
            }
        } else {
            z10 = true;
            break;
        }
        int i13 = true != zZze ? 3 : 4;
        int i14 = 8;
        if (zZze && zzqxVar.zzf(zzafVar)) {
            i14 = 16;
        }
        return i13 | i14 | i10 | (true != zzqxVar.zzg ? 0 : 64) | (true != z10 ? 0 : 128);
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final zzhc zzR(zzqx zzqxVar, zzaf zzafVar, zzaf zzafVar2) {
        int i10;
        int i11;
        zzhc zzhcVarZzb = zzqxVar.zzb(zzafVar, zzafVar2);
        int i12 = zzhcVarZzb.zze;
        if (zzax(zzqxVar, zzafVar2) > this.zze) {
            i12 |= 64;
        }
        String str = zzqxVar.zza;
        if (i12 != 0) {
            i11 = i12;
            i10 = 0;
        } else {
            i10 = zzhcVarZzb.zzd;
            i11 = 0;
        }
        return new zzhc(str, zzafVar, zzafVar2, i10, i11);
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final zzhc zzS(zzjo zzjoVar) {
        zzhc zzhcVarZzS = super.zzS(zzjoVar);
        this.zzc.zzg(zzjoVar.zza, zzhcVarZzS);
        return zzhcVarZzS;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa  */
    @Override // com.google.android.gms.internal.ads.zzra
    public final zzqs zzV(zzqx zzqxVar, zzaf zzafVar, MediaCrypto mediaCrypto, float f10) {
        boolean z10;
        zzaf[] zzafVarArrZzJ = zzJ();
        int length = zzafVarArrZzJ.length;
        int iZzax = zzax(zzqxVar, zzafVar);
        if (length != 1) {
            for (zzaf zzafVar2 : zzafVarArrZzJ) {
                if (zzqxVar.zzb(zzafVar, zzafVar2).zzd != 0) {
                    iZzax = Math.max(iZzax, zzax(zzqxVar, zzafVar2));
                }
            }
        }
        this.zze = iZzax;
        String str = zzqxVar.zza;
        int i10 = zzew.zza;
        if (i10 < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(zzew.zzc)) {
            String str2 = zzew.zzb;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.zzf = z10;
        String str3 = zzqxVar.zzc;
        int i11 = this.zze;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str3);
        mediaFormat.setInteger("channel-count", zzafVar.zzz);
        mediaFormat.setInteger("sample-rate", zzafVar.zzA);
        zzeg.zzb(mediaFormat, zzafVar.zzo);
        zzeg.zza(mediaFormat, "max-input-size", i11);
        if (i10 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f10 != -1.0f) {
                if (i10 == 23) {
                    String str4 = zzew.zzd;
                    if (!"ZTE B2017G".equals(str4) && !"AXON 7 mini".equals(str4)) {
                        mediaFormat.setFloat("operating-rate", f10);
                    }
                } else {
                    mediaFormat.setFloat("operating-rate", f10);
                }
            }
        }
        if (i10 <= 28 && "audio/ac4".equals(zzafVar.zzm)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i10 >= 24 && this.zzd.zza(zzew.zzF(4, zzafVar.zzz, zzafVar.zzA)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i10 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        this.zzg = (!"audio/raw".equals(zzqxVar.zzb) || "audio/raw".equals(zzafVar.zzm)) ? null : zzafVar;
        return zzqs.zza(zzqxVar, mediaFormat, zzafVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final List zzW(zzrc zzrcVar, zzaf zzafVar, boolean z10) {
        return zzrp.zzg(zzay(zzrcVar, zzafVar, false, this.zzd), zzafVar);
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final void zzX(Exception exc) {
        zzee.zzc("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.zzc.zza(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final void zzY(String str, zzqs zzqsVar, long j10, long j11) {
        this.zzc.zzc(str, j10, j11);
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final void zzZ(String str) {
        this.zzc.zzd(str);
    }

    @Override // com.google.android.gms.internal.ads.zzjq
    public final long zza() {
        if (zzbc() == 2) {
            zzaz();
        }
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final void zzaa(zzaf zzafVar, MediaFormat mediaFormat) throws zzhj {
        int iZzn;
        int i10;
        zzaf zzafVar2 = this.zzg;
        int[] iArr = null;
        if (zzafVar2 != null) {
            zzafVar = zzafVar2;
        } else if (zzaj() != null) {
            if ("audio/raw".equals(zzafVar.zzm)) {
                iZzn = zzafVar.zzB;
            } else if (zzew.zza < 24 || !mediaFormat.containsKey("pcm-encoding")) {
                iZzn = mediaFormat.containsKey("v-bits-per-sample") ? zzew.zzn(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            } else {
                iZzn = mediaFormat.getInteger("pcm-encoding");
            }
            zzad zzadVar = new zzad();
            zzadVar.zzS("audio/raw");
            zzadVar.zzN(iZzn);
            zzadVar.zzC(zzafVar.zzC);
            zzadVar.zzD(zzafVar.zzD);
            zzadVar.zzw(mediaFormat.getInteger("channel-count"));
            zzadVar.zzT(mediaFormat.getInteger("sample-rate"));
            zzaf zzafVarZzY = zzadVar.zzY();
            if (this.zzf && zzafVarZzY.zzz == 6 && (i10 = zzafVar.zzz) < 6) {
                iArr = new int[i10];
                for (int i11 = 0; i11 < zzafVar.zzz; i11++) {
                    iArr[i11] = i11;
                }
            }
            zzafVar = zzafVarZzY;
        }
        try {
            this.zzd.zzd(zzafVar, 0, iArr);
        } catch (zzod e4) {
            throw zzbe(e4, e4.zza, false, PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED);
        }
    }

    public final void zzab() {
        this.zzj = true;
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final void zzac() {
        this.zzd.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final void zzad(zzgr zzgrVar) {
        if (!this.zzi || zzgrVar.zzf()) {
            return;
        }
        if (Math.abs(zzgrVar.zzd - this.zzh) > 500000) {
            this.zzh = zzgrVar.zzd;
        }
        this.zzi = false;
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final void zzae() throws zzhj {
        try {
            this.zzd.zzi();
        } catch (zzoh e4) {
            throw zzbe(e4, e4.zzc, e4.zzb, PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final boolean zzaf(long j10, long j11, zzqu zzquVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, zzaf zzafVar) throws zzhj {
        byteBuffer.getClass();
        if (this.zzg != null && (i11 & 2) != 0) {
            zzquVar.getClass();
            zzquVar.zzn(i10, false);
            return true;
        }
        if (z10) {
            if (zzquVar != null) {
                zzquVar.zzn(i10, false);
            }
            ((zzra) this).zza.zzf += i12;
            this.zzd.zzf();
            return true;
        }
        try {
            if (!this.zzd.zzt(byteBuffer, j12, i12)) {
                return false;
            }
            if (zzquVar != null) {
                zzquVar.zzn(i10, false);
            }
            ((zzra) this).zza.zze += i12;
            return true;
        } catch (zzoe e4) {
            throw zzbe(e4, e4.zzc, e4.zzb, PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED);
        } catch (zzoh e10) {
            throw zzbe(e10, zzafVar, e10.zzb, PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final boolean zzag(zzaf zzafVar) {
        return this.zzd.zzw(zzafVar);
    }

    @Override // com.google.android.gms.internal.ads.zzjq
    public final zzby zzc() {
        return this.zzd.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzjq
    public final void zzg(zzby zzbyVar) {
        this.zzd.zzo(zzbyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzha, com.google.android.gms.internal.ads.zzkn
    public final zzjq zzi() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzha, com.google.android.gms.internal.ads.zzkj
    public final void zzp(int i10, Object obj) {
        if (i10 == 2) {
            this.zzd.zzs(((Float) obj).floatValue());
            return;
        }
        if (i10 == 3) {
            this.zzd.zzk((zzk) obj);
            return;
        }
        if (i10 == 6) {
            this.zzd.zzm((zzl) obj);
            return;
        }
        switch (i10) {
            case 9:
                this.zzd.zzr(((Boolean) obj).booleanValue());
                break;
            case 10:
                this.zzd.zzl(((Integer) obj).intValue());
                break;
            case 11:
                this.zzl = (zzkm) obj;
                break;
            case 12:
                if (zzew.zza >= 23) {
                    zzpi.zza(this.zzd, obj);
                }
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzra, com.google.android.gms.internal.ads.zzha
    public final void zzs() {
        this.zzk = true;
        try {
            this.zzd.zze();
            try {
                super.zzs();
            } finally {
                this.zzc.zze(((zzra) this).zza);
            }
        } catch (Throwable th2) {
            try {
                super.zzs();
                throw th2;
            } finally {
                this.zzc.zze(((zzra) this).zza);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzra, com.google.android.gms.internal.ads.zzha
    public final void zzt(boolean z10, boolean z11) {
        super.zzt(z10, z11);
        this.zzc.zzf(((zzra) this).zza);
        zzk();
        this.zzd.zzp(zzl());
    }

    @Override // com.google.android.gms.internal.ads.zzra, com.google.android.gms.internal.ads.zzha
    public final void zzu(long j10, boolean z10) {
        super.zzu(j10, z10);
        this.zzd.zze();
        this.zzh = j10;
        this.zzi = true;
        this.zzj = true;
    }

    @Override // com.google.android.gms.internal.ads.zzra, com.google.android.gms.internal.ads.zzha
    public final void zzv() {
        try {
            super.zzv();
            if (this.zzk) {
            }
        } finally {
            if (this.zzk) {
                this.zzk = false;
                this.zzd.zzj();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzha
    public final void zzw() {
        this.zzd.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzha
    public final void zzx() {
        zzaz();
        this.zzd.zzg();
    }
}
