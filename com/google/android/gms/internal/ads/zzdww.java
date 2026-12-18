package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.Locale;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdww extends zzdwz {
    private zzbsr zzh;

    public zzdww(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.zze = context;
        this.zzf = q.B.f17174r.a();
        this.zzg = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzdwz, com.google.android.gms.common.internal.b.a
    public final synchronized void onConnected(Bundle bundle) {
        if (this.zzc) {
            return;
        }
        this.zzc = true;
        try {
            try {
                this.zzd.zzp().zzf(this.zzh, new zzdwy(this));
            } catch (Throwable th2) {
                q.B.f17163g.zzu(th2, "RemoteAdsServiceSignalClientTask.onConnected");
                this.zza.zze(th2);
            }
        } catch (RemoteException unused) {
            this.zza.zze(new zzdvi(1));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdwz, com.google.android.gms.common.internal.b.a
    public final void onConnectionSuspended(int i10) {
        String str = String.format(Locale.US, "Remote ad service connection suspended, cause: %d.", Integer.valueOf(i10));
        zzbza.zze(str);
        this.zza.zze(new zzdvi(1, str));
    }

    public final synchronized zzfut zza(zzbsr zzbsrVar, long j10) {
        if (this.zzb) {
            return zzfuj.zzn(this.zza, j10, TimeUnit.MILLISECONDS, this.zzg);
        }
        this.zzb = true;
        this.zzh = zzbsrVar;
        zzb();
        zzfut zzfutVarZzn = zzfuj.zzn(this.zza, j10, TimeUnit.MILLISECONDS, this.zzg);
        zzfutVarZzn.zzc(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdwv
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzc();
            }
        }, zzbzn.zzf);
        return zzfutVarZzn;
    }
}
