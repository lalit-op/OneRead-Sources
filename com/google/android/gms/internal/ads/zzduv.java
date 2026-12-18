package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
public final class zzduv extends zzdut {
    public zzduv(Context context) {
        this.zzf = new zzbsn(context, q.B.f17174r.a(), this, this);
    }

    @Override // com.google.android.gms.internal.ads.zzdut, com.google.android.gms.common.internal.b.a
    public final void onConnected(Bundle bundle) {
        zzbzs zzbzsVar;
        zzdvi zzdviVar;
        synchronized (this.zzb) {
            try {
                if (!this.zzd) {
                    this.zzd = true;
                    try {
                        try {
                            this.zzf.zzp().zzf(this.zze, new zzdus(this));
                        } catch (Throwable th2) {
                            q.B.f17163g.zzu(th2, "RemoteSignalsClientTask.onConnected");
                            zzbzsVar = this.zza;
                            zzdviVar = new zzdvi(1);
                            zzbzsVar.zze(zzdviVar);
                        }
                    } catch (RemoteException | IllegalArgumentException unused) {
                        zzbzsVar = this.zza;
                        zzdviVar = new zzdvi(1);
                        zzbzsVar.zze(zzdviVar);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final zzfut zzb(zzbtn zzbtnVar) {
        synchronized (this.zzb) {
            if (this.zzc) {
                return this.zza;
            }
            this.zzc = true;
            this.zze = zzbtnVar;
            this.zzf.checkAvailabilityAndConnect();
            this.zza.zzc(new Runnable() { // from class: com.google.android.gms.internal.ads.zzduu
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zza();
                }
            }, zzbzn.zzf);
            return this.zza;
        }
    }
}
