package com.google.android.gms.internal.ads;

import android.media.MediaCodec;

/* JADX INFO: loaded from: classes2.dex */
public class zzqv extends zzgp {
    public final zzqx zza;
    public final String zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzqv(Throwable th2, zzqx zzqxVar) {
        super("Decoder failed: ".concat(String.valueOf(zzqxVar == null ? null : zzqxVar.zza)), th2);
        String diagnosticInfo = null;
        this.zza = zzqxVar;
        if (zzew.zza >= 21 && (th2 instanceof MediaCodec.CodecException)) {
            diagnosticInfo = ((MediaCodec.CodecException) th2).getDiagnosticInfo();
        }
        this.zzb = diagnosticInfo;
    }
}
