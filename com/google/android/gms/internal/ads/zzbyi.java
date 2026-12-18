package com.google.android.gms.internal.ads;

import va.q;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
final class zzbyi {
    private final Object zza = new Object();
    private volatile int zzc = 1;
    private volatile long zzb = 0;

    private zzbyi() {
    }

    public /* synthetic */ zzbyi(zzbyh zzbyhVar) {
    }

    public final void zza() {
        q qVar = q.B;
        qVar.f17166j.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.zza) {
            if (this.zzc == 3) {
                if (this.zzb + ((Long) u.d.f17802c.zzb(zzbar.zzfz)).longValue() <= jCurrentTimeMillis) {
                    this.zzc = 1;
                }
            }
        }
        qVar.f17166j.getClass();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        synchronized (this.zza) {
            if (this.zzc != 2) {
                return;
            }
            this.zzc = 3;
            if (this.zzc == 3) {
                this.zzb = jCurrentTimeMillis2;
            }
        }
    }
}
