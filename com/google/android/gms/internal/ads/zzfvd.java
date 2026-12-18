package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
final class zzfvd implements Runnable {

    @CheckForNull
    zzfvg zza;

    public zzfvd(zzfvg zzfvgVar) {
        this.zza = zzfvgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfut zzfutVar;
        zzfvg zzfvgVar = this.zza;
        if (zzfvgVar == null || (zzfutVar = zzfvgVar.zza) == null) {
            return;
        }
        this.zza = null;
        if (zzfutVar.isDone()) {
            zzfvgVar.zzt(zzfutVar);
            return;
        }
        try {
            ScheduledFuture scheduledFuture = zzfvgVar.zzb;
            zzfvgVar.zzb = null;
            String str = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                    }
                } catch (Throwable th2) {
                    zzfvgVar.zze(new zzfvf(str, null));
                    throw th2;
                }
            }
            zzfvgVar.zze(new zzfvf(str + ": " + zzfutVar.toString(), null));
            zzfutVar.cancel(true);
        } catch (Throwable th3) {
            zzfutVar.cancel(true);
            throw th3;
        }
    }
}
