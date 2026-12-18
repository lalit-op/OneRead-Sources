package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.l;
import ya.x;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzblq extends zzbzz {
    private final x zzb;
    private final Object zza = new Object();
    private boolean zzc = false;
    private int zzd = 0;

    public zzblq(x xVar) {
        this.zzb = xVar;
    }

    public final zzbll zza() {
        zzbll zzbllVar = new zzbll(this);
        synchronized (this.zza) {
            zzi(new zzblm(this, zzbllVar), new zzbln(this, zzbllVar));
            l.k(this.zzd >= 0);
            this.zzd++;
        }
        return zzbllVar;
    }

    public final void zzb() {
        synchronized (this.zza) {
            l.k(this.zzd >= 0);
            x0.a("Releasing root reference. JS Engine will be destroyed once other references are released.");
            this.zzc = true;
            zzc();
        }
    }

    public final void zzc() {
        synchronized (this.zza) {
            l.k(this.zzd >= 0);
            if (this.zzc && this.zzd == 0) {
                x0.a("No reference is left (including root). Cleaning up engine.");
                zzi(new zzblp(this), new zzbzv());
            } else {
                x0.a("There are still references to the engine. Not destroying.");
            }
        }
    }

    public final void zzd() {
        synchronized (this.zza) {
            l.k(this.zzd > 0);
            x0.a("Releasing 1 reference for JS Engine");
            this.zzd--;
            zzc();
        }
    }
}
