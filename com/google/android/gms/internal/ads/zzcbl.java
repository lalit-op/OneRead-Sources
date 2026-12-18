package com.google.android.gms.internal.ads;

import ya.h1;
import ya.y0;

/* JADX INFO: loaded from: classes2.dex */
final class zzcbl implements Runnable {
    private final zzcax zza;
    private boolean zzb = false;

    public zzcbl(zzcax zzcaxVar) {
        this.zza = zzcaxVar;
    }

    private final void zzc() {
        y0 y0Var = h1.f19160i;
        y0Var.removeCallbacks(this);
        y0Var.postDelayed(this, 250L);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzb) {
            return;
        }
        this.zza.zzt();
        zzc();
    }

    public final void zza() {
        this.zzb = true;
        this.zza.zzt();
    }

    public final void zzb() {
        this.zzb = false;
        zzc();
    }
}
