package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import java.util.concurrent.TimeUnit;
import wa.u;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcbd {
    private long zzb;
    private final long zza = TimeUnit.MILLISECONDS.toNanos(((Long) u.d.f17802c.zzb(zzbar.zzB)).longValue());
    private boolean zzc = true;

    public final void zza(SurfaceTexture surfaceTexture, final zzcao zzcaoVar) {
        if (zzcaoVar == null) {
            return;
        }
        long timestamp = surfaceTexture.getTimestamp();
        if (this.zzc || Math.abs(timestamp - this.zzb) >= this.zza) {
            this.zzc = false;
            this.zzb = timestamp;
            h1.f19160i.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcbc
                @Override // java.lang.Runnable
                public final void run() {
                    zzcaoVar.zzk();
                }
            });
        }
    }

    public final void zzb() {
        this.zzc = true;
    }
}
