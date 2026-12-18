package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes2.dex */
final class zzfug implements Runnable {
    final Future zza;
    final zzfuf zzb;

    public zzfug(Future future, zzfuf zzfufVar) {
        this.zza = future;
        this.zzb = zzfufVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable thZza;
        Object obj = this.zza;
        if ((obj instanceof zzfvm) && (thZza = zzfvn.zza((zzfvm) obj)) != null) {
            this.zzb.zza(thZza);
            return;
        }
        try {
            this.zzb.zzb(zzfuj.zzo(this.zza));
        } catch (Error e4) {
            e = e4;
            this.zzb.zza(e);
        } catch (RuntimeException e10) {
            e = e10;
            this.zzb.zza(e);
        } catch (ExecutionException e11) {
            this.zzb.zza(e11.getCause());
        }
    }

    public final String toString() {
        zzfnn zzfnnVarZza = zzfno.zza(this);
        zzfnnVarZza.zza(this.zzb);
        return zzfnnVarZza.toString();
    }
}
