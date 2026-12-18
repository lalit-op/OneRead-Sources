package com.google.android.gms.internal.ads;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzftf extends zzftz implements Runnable {
    public static final /* synthetic */ int zzc = 0;

    @CheckForNull
    zzfut zza;

    @CheckForNull
    Object zzb;

    public zzftf(zzfut zzfutVar, Object obj) {
        zzfutVar.getClass();
        this.zza = zzfutVar;
        obj.getClass();
        this.zzb = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfut zzfutVar = this.zza;
        Object obj = this.zzb;
        if ((isCancelled() | (zzfutVar == null)) || (obj == null)) {
            return;
        }
        this.zza = null;
        if (zzfutVar.isCancelled()) {
            zzt(zzfutVar);
            return;
        }
        try {
            try {
                Object objZzf = zzf(obj, zzfuj.zzo(zzfutVar));
                this.zzb = null;
                zzg(objZzf);
            } catch (Throwable th2) {
                try {
                    zzfvb.zza(th2);
                    zze(th2);
                } finally {
                    this.zzb = null;
                }
            }
        } catch (Error e4) {
            zze(e4);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (RuntimeException e10) {
            zze(e10);
        } catch (ExecutionException e11) {
            zze(e11.getCause());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfsx
    @CheckForNull
    public final String zza() {
        zzfut zzfutVar = this.zza;
        Object obj = this.zzb;
        String strZza = super.zza();
        String strI = zzfutVar != null ? androidx.appcompat.widget.wps.fc.codec.a.i("inputFuture=[", zzfutVar.toString(), "], ") : "";
        if (obj == null) {
            if (strZza != null) {
                return strI.concat(strZza);
            }
            return null;
        }
        return strI + "function=[" + obj.toString() + "]";
    }

    @Override // com.google.android.gms.internal.ads.zzfsx
    public final void zzb() {
        zzs(this.zza);
        this.zza = null;
        this.zzb = null;
    }

    public abstract Object zzf(Object obj, Object obj2);

    public abstract void zzg(Object obj);
}
