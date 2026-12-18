package com.google.android.gms.internal.ads;

import javax.annotation.concurrent.GuardedBy;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeyb {
    private final qb.c zza;
    private final Object zzb = new Object();

    @GuardedBy("lock")
    private volatile int zzd = 1;
    private volatile long zzc = 0;

    public zzeyb(qb.c cVar) {
        this.zza = cVar;
    }

    private final void zze() {
        long jB = this.zza.b();
        synchronized (this.zzb) {
            try {
                if (this.zzd == 3) {
                    if (this.zzc + ((Long) u.d.f17802c.zzb(zzbar.zzfz)).longValue() <= jB) {
                        this.zzd = 1;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void zzf(int i10, int i11) {
        zze();
        long jB = this.zza.b();
        synchronized (this.zzb) {
            if (this.zzd != i10) {
                return;
            }
            this.zzd = i11;
            if (this.zzd == 3) {
                this.zzc = jB;
            }
        }
    }

    public final void zza() {
        zzf(2, 3);
    }

    public final void zzb(boolean z10) {
        if (z10) {
            zzf(1, 2);
        } else {
            zzf(2, 1);
        }
    }

    public final boolean zzc() {
        boolean z10;
        synchronized (this.zzb) {
            zze();
            z10 = this.zzd == 3;
        }
        return z10;
    }

    public final boolean zzd() {
        boolean z10;
        synchronized (this.zzb) {
            zze();
            z10 = this.zzd == 2;
        }
        return z10;
    }
}
