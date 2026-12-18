package com.google.android.gms.internal.ads;

import android.media.MediaCodec;

/* JADX INFO: loaded from: classes2.dex */
public final class zzqz extends Exception {
    public final String zza;
    public final boolean zzb;
    public final zzqx zzc;
    public final String zzd;
    public final zzqz zze;

    public zzqz(zzaf zzafVar, Throwable th2, boolean z10, int i10) {
        this("Decoder init failed: [" + i10 + "], " + String.valueOf(zzafVar), th2, zzafVar.zzm, false, null, alldocumentreader.office.viewer.filereader.utils.d.b("com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_neg_", Math.abs(i10)), null);
    }

    public zzqz(zzaf zzafVar, Throwable th2, boolean z10, zzqx zzqxVar) {
        this("Decoder init failed: " + zzqxVar.zza + ", " + String.valueOf(zzafVar), th2, zzafVar.zzm, false, zzqxVar, (zzew.zza < 21 || !(th2 instanceof MediaCodec.CodecException)) ? null : ((MediaCodec.CodecException) th2).getDiagnosticInfo(), null);
    }

    private zzqz(String str, Throwable th2, String str2, boolean z10, zzqx zzqxVar, String str3, zzqz zzqzVar) {
        super(str, th2);
        this.zza = str2;
        this.zzb = false;
        this.zzc = zzqxVar;
        this.zzd = str3;
        this.zze = zzqzVar;
    }

    public static /* bridge */ /* synthetic */ zzqz zza(zzqz zzqzVar, zzqz zzqzVar2) {
        return new zzqz(zzqzVar.getMessage(), zzqzVar.getCause(), zzqzVar.zza, false, zzqzVar.zzc, zzqzVar.zzd, zzqzVar2);
    }
}
