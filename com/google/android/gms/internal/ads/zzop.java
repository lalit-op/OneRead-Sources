package com.google.android.gms.internal.ads;

import android.media.AudioTrack;

/* JADX INFO: loaded from: classes2.dex */
final class zzop {
    public static void zza(AudioTrack audioTrack, zzor zzorVar) {
        audioTrack.setPreferredDevice(zzorVar == null ? null : zzorVar.zza);
    }
}
