package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import com.google.android.exoplayer2.decoder.DecoderException;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public class MediaCodecDecoderException extends DecoderException {
    public final d codecInfo;
    public final String diagnosticInfo;

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaCodecDecoderException(Throwable th2, d dVar) {
        String diagnosticInfo = null;
        String strValueOf = String.valueOf(dVar == null ? null : dVar.f6331a);
        super(strValueOf.length() != 0 ? "Decoder failed: ".concat(strValueOf) : new String("Decoder failed: "), th2);
        this.codecInfo = dVar;
        if (z.f13456a >= 21 && (th2 instanceof MediaCodec.CodecException)) {
            diagnosticInfo = ((MediaCodec.CodecException) th2).getDiagnosticInfo();
        }
        this.diagnosticInfo = diagnosticInfo;
    }
}
