package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import javax.annotation.concurrent.GuardedBy;
import wa.e2;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeim {
    private final zzeir zza;
    private final String zzb;

    @GuardedBy("this")
    private e2 zzc;

    public zzeim(zzeir zzeirVar, String str) {
        this.zza = zzeirVar;
        this.zzb = str;
    }

    public final synchronized String zza() {
        e2 e2Var;
        try {
            e2Var = this.zzc;
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
            return null;
        }
        return e2Var != null ? e2Var.zzg() : null;
    }

    public final synchronized String zzb() {
        e2 e2Var;
        try {
            e2Var = this.zzc;
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
            return null;
        }
        return e2Var != null ? e2Var.zzg() : null;
    }

    public final synchronized void zzd(z3 z3Var, int i10) {
        this.zzc = null;
        this.zza.zzb(z3Var, this.zzb, new zzeis(i10), new zzeil(this));
    }

    public final synchronized boolean zze() {
        return this.zza.zza();
    }
}
