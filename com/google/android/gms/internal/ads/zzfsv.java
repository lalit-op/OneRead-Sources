package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzfsv extends zzftz implements Runnable {

    @CheckForNull
    zzfut zza;

    @CheckForNull
    Class zzb;

    @CheckForNull
    Object zzc;

    public zzfsv(zzfut zzfutVar, Class cls, Object obj) {
        zzfutVar.getClass();
        this.zza = zzfutVar;
        this.zzb = cls;
        obj.getClass();
        this.zzc = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable e4;
        Object objZzo;
        zzfut zzfutVar = this.zza;
        Class cls = this.zzb;
        Object obj = this.zzc;
        if (((obj == null) || ((zzfutVar == 0) | (cls == null))) || isCancelled()) {
            return;
        }
        this.zza = null;
        try {
            e4 = zzfutVar instanceof zzfvm ? ((zzfvm) zzfutVar).zzm() : null;
            objZzo = e4 == null ? zzfuj.zzo(zzfutVar) : null;
        } catch (Error e10) {
            e4 = e10;
        } catch (RuntimeException e11) {
            e4 = e11;
        } catch (ExecutionException e12) {
            Throwable cause = e12.getCause();
            if (cause == null) {
                cause = new NullPointerException("Future type " + String.valueOf(zzfutVar.getClass()) + " threw " + String.valueOf(e12.getClass()) + " without a cause");
            }
            e4 = cause;
        }
        if (e4 == null) {
            zzd(objZzo);
            return;
        }
        if (!cls.isInstance(e4)) {
            zzt(zzfutVar);
            return;
        }
        try {
            Object objZzf = zzf(obj, e4);
            this.zzb = null;
            this.zzc = null;
            zzg(objZzf);
        } catch (Throwable th2) {
            try {
                zzfvb.zza(th2);
                zze(th2);
            } finally {
                this.zzb = null;
                this.zzc = null;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfsx
    @CheckForNull
    public final String zza() {
        zzfut zzfutVar = this.zza;
        Class cls = this.zzb;
        Object obj = this.zzc;
        String strZza = super.zza();
        String strI = zzfutVar != null ? androidx.appcompat.widget.wps.fc.codec.a.i("inputFuture=[", zzfutVar.toString(), "], ") : "";
        if (cls == null || obj == null) {
            if (strZza != null) {
                return strI.concat(strZza);
            }
            return null;
        }
        return strI + "exceptionType=[" + cls.toString() + "], fallback=[" + obj.toString() + "]";
    }

    @Override // com.google.android.gms.internal.ads.zzfsx
    public final void zzb() {
        zzs(this.zza);
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }

    public abstract Object zzf(Object obj, Throwable th2);

    public abstract void zzg(Object obj);
}
