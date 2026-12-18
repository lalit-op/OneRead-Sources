package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.HandlerThread;
import android.os.Trace;

/* JADX INFO: loaded from: classes2.dex */
public final class zzqf implements zzqt {
    private final zzfok zzb;
    private final zzfok zzc;

    public zzqf(int i10, boolean z10) {
        zzqd zzqdVar = new zzqd(i10);
        zzqe zzqeVar = new zzqe(i10);
        this.zzb = zzqdVar;
        this.zzc = zzqeVar;
    }

    public static /* synthetic */ HandlerThread zza(int i10) {
        return new HandlerThread(zzqh.zzs(i10, "ExoPlayer:MediaCodecAsyncAdapter:"));
    }

    public static /* synthetic */ HandlerThread zzb(int i10) {
        return new HandlerThread(zzqh.zzs(i10, "ExoPlayer:MediaCodecQueueingThread:"));
    }

    public final zzqh zzc(zzqs zzqsVar) throws Exception {
        MediaCodec mediaCodecCreateByCodecName;
        String str = zzqsVar.zza.zza;
        zzqh zzqhVar = null;
        try {
            int i10 = zzew.zza;
            Trace.beginSection("createCodec:" + str);
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                zzqh zzqhVar2 = new zzqh(mediaCodecCreateByCodecName, zza(((zzqd) this.zzb).zza), zzb(((zzqe) this.zzc).zza), false, null);
                try {
                    Trace.endSection();
                    zzqh.zzh(zzqhVar2, zzqsVar.zzb, zzqsVar.zzd, null, 0);
                    return zzqhVar2;
                } catch (Exception e4) {
                    e = e4;
                    zzqhVar = zzqhVar2;
                    if (zzqhVar != null) {
                        zzqhVar.zzl();
                    } else if (mediaCodecCreateByCodecName != null) {
                        mediaCodecCreateByCodecName.release();
                    }
                    throw e;
                }
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
            mediaCodecCreateByCodecName = null;
        }
    }
}
