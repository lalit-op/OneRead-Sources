package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import javax.annotation.Nullable;
import wa.g2;
import wa.h2;
import wa.k2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdgh extends g2 {
    private final Object zza = new Object();

    @Nullable
    private final h2 zzb;

    @Nullable
    private final zzbnu zzc;

    public zzdgh(@Nullable h2 h2Var, @Nullable zzbnu zzbnuVar) {
        this.zzb = h2Var;
        this.zzc = zzbnuVar;
    }

    @Override // wa.h2
    public final float zze() throws RemoteException {
        throw new RemoteException();
    }

    @Override // wa.h2
    public final float zzf() {
        zzbnu zzbnuVar = this.zzc;
        if (zzbnuVar != null) {
            return zzbnuVar.zzg();
        }
        return 0.0f;
    }

    @Override // wa.h2
    public final float zzg() {
        zzbnu zzbnuVar = this.zzc;
        if (zzbnuVar != null) {
            return zzbnuVar.zzh();
        }
        return 0.0f;
    }

    @Override // wa.h2
    public final int zzh() throws RemoteException {
        throw new RemoteException();
    }

    @Override // wa.h2
    @Nullable
    public final k2 zzi() {
        synchronized (this.zza) {
            h2 h2Var = this.zzb;
            if (h2Var == null) {
                return null;
            }
            return h2Var.zzi();
        }
    }

    @Override // wa.h2
    public final void zzj(boolean z10) throws RemoteException {
        throw new RemoteException();
    }

    @Override // wa.h2
    public final void zzk() throws RemoteException {
        throw new RemoteException();
    }

    @Override // wa.h2
    public final void zzl() throws RemoteException {
        throw new RemoteException();
    }

    @Override // wa.h2
    public final void zzm(@Nullable k2 k2Var) {
        synchronized (this.zza) {
            h2 h2Var = this.zzb;
            if (h2Var != null) {
                h2Var.zzm(k2Var);
            }
        }
    }

    @Override // wa.h2
    public final void zzn() throws RemoteException {
        throw new RemoteException();
    }

    @Override // wa.h2
    public final boolean zzo() throws RemoteException {
        throw new RemoteException();
    }

    @Override // wa.h2
    public final boolean zzp() throws RemoteException {
        throw new RemoteException();
    }

    @Override // wa.h2
    public final boolean zzq() throws RemoteException {
        throw new RemoteException();
    }
}
