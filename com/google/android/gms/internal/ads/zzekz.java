package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import java.util.concurrent.Callable;
import va.q;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzekz implements zzepn {
    private final zzfuu zza;
    private final Context zzb;

    public zzekz(zzfuu zzfuuVar, Context context) {
        this.zza = zzfuuVar;
        this.zzb = context;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 13;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzeky
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc();
            }
        });
    }

    public final zzela zzc() {
        int iE;
        int streamMaxVolume;
        AudioManager audioManager = (AudioManager) this.zzb.getSystemService("audio");
        int mode = audioManager.getMode();
        boolean zIsMusicActive = audioManager.isMusicActive();
        boolean zIsSpeakerphoneOn = audioManager.isSpeakerphoneOn();
        int streamVolume = audioManager.getStreamVolume(3);
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzjm)).booleanValue()) {
            iE = q.B.f17161e.e(audioManager);
            streamMaxVolume = audioManager.getStreamMaxVolume(3);
        } else {
            iE = -1;
            streamMaxVolume = -1;
        }
        int ringerMode = audioManager.getRingerMode();
        int streamVolume2 = audioManager.getStreamVolume(2);
        q qVar = q.B;
        return new zzela(mode, zIsMusicActive, zIsSpeakerphoneOn, streamVolume, iE, streamMaxVolume, ringerMode, streamVolume2, qVar.f17164h.a(), qVar.f17164h.d());
    }
}
