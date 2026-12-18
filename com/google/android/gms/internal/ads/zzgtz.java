package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.PlaybackException;

/* JADX INFO: loaded from: classes2.dex */
final class zzgtz implements zzgqq {
    static final zzgqq zza = new zzgtz();

    private zzgtz() {
    }

    @Override // com.google.android.gms.internal.ads.zzgqq
    public final boolean zza(int i10) {
        if (i10 != 0 && i10 != 1 && i10 != 2 && i10 != 1999) {
            switch (i10) {
                case 1000:
                case 1001:
                case 1002:
                case PlaybackException.ERROR_CODE_TIMEOUT /* 1003 */:
                case PlaybackException.ERROR_CODE_FAILED_RUNTIME_CHECK /* 1004 */:
                case 1005:
                case 1006:
                case 1007:
                case 1008:
                case 1009:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }
}
