package com.google.android.gms.internal.ads;

import android.media.MediaCodec;

/* JADX INFO: loaded from: classes2.dex */
final class zzgn {
    private final MediaCodec.CryptoInfo zza;
    private final MediaCodec.CryptoInfo.Pattern zzb = new MediaCodec.CryptoInfo.Pattern(0, 0);

    public static /* bridge */ /* synthetic */ void zza(zzgn zzgnVar, int i10, int i11) {
        zzgnVar.zzb.set(i10, i11);
        zzgnVar.zza.setPattern(zzgnVar.zzb);
    }
}
