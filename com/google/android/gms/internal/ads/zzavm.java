package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.RemoteException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.GuardedBy;
import va.q;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzavm {
    private ScheduledFuture zza = null;
    private final Runnable zzb = new zzavi(this);
    private final Object zzc = new Object();

    @GuardedBy("lock")
    private zzavp zzd;

    @GuardedBy("lock")
    private Context zze;

    @GuardedBy("lock")
    private zzavs zzf;

    public static /* bridge */ /* synthetic */ void zzh(zzavm zzavmVar) {
        synchronized (zzavmVar.zzc) {
            zzavp zzavpVar = zzavmVar.zzd;
            if (zzavpVar == null) {
                return;
            }
            if (zzavpVar.isConnected() || zzavmVar.zzd.isConnecting()) {
                zzavmVar.zzd.disconnect();
            }
            zzavmVar.zzd = null;
            zzavmVar.zzf = null;
            Binder.flushPendingCommands();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzl() {
        synchronized (this.zzc) {
            if (this.zze != null && this.zzd == null) {
                zzavp zzavpVarZzd = zzd(new zzavk(this), new zzavl(this));
                this.zzd = zzavpVarZzd;
                zzavpVarZzd.checkAvailabilityAndConnect();
            }
        }
    }

    public final long zza(zzavq zzavqVar) {
        synchronized (this.zzc) {
            if (this.zzf == null) {
                return -2L;
            }
            if (this.zzd.zzp()) {
                try {
                    return this.zzf.zze(zzavqVar);
                } catch (RemoteException e4) {
                    zzbza.zzh("Unable to call into cache service.", e4);
                }
            }
            return -2L;
        }
    }

    public final zzavn zzb(zzavq zzavqVar) {
        synchronized (this.zzc) {
            if (this.zzf == null) {
                return new zzavn();
            }
            try {
                if (this.zzd.zzp()) {
                    return this.zzf.zzg(zzavqVar);
                }
                return this.zzf.zzf(zzavqVar);
            } catch (RemoteException e4) {
                zzbza.zzh("Unable to call into cache service.", e4);
                return new zzavn();
            }
        }
    }

    public final synchronized zzavp zzd(com.google.android.gms.common.internal.b.a aVar, com.google.android.gms.common.internal.b.InterfaceC0072b interfaceC0072b) {
        return new zzavp(this.zze, q.B.f17174r.a(), aVar, interfaceC0072b);
    }

    public final void zzi(Context context) {
        if (context == null) {
            return;
        }
        synchronized (this.zzc) {
            try {
                if (this.zze != null) {
                    return;
                }
                this.zze = context.getApplicationContext();
                zzbaj zzbajVar = zzbar.zzdM;
                u uVar = u.d;
                if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                    zzl();
                } else {
                    if (((Boolean) uVar.f17802c.zzb(zzbar.zzdL)).booleanValue()) {
                        q.B.f17162f.zzc(new zzavj(this));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void zzj() {
        zzbaj zzbajVar = zzbar.zzdN;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            synchronized (this.zzc) {
                zzl();
                ScheduledFuture scheduledFuture = this.zza;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.zza = zzbzn.zzd.schedule(this.zzb, ((Long) uVar.f17802c.zzb(zzbar.zzdO)).longValue(), TimeUnit.MILLISECONDS);
            }
        }
    }
}
