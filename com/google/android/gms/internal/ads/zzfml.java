package com.google.android.gms.internal.ads;

import zb.h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzfml implements Runnable {
    private final h zza;

    public zzfml() {
        this.zza = null;
    }

    public zzfml(h hVar) {
        this.zza = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            zza();
        } catch (Exception e4) {
            zzc(e4);
        }
    }

    public abstract void zza();

    public final h zzb() {
        return this.zza;
    }

    public final void zzc(Exception exc) {
        h hVar = this.zza;
        if (hVar != null) {
            hVar.c(exc);
        }
    }
}
