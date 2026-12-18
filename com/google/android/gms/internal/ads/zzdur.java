package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdur extends zzdut {
    public zzdur(Context context) {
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
                            this.zzf.zzp().zzg(this.zze, new zzdus(this));
                        } catch (Throwable th2) {
                            q.B.f17163g.zzu(th2, "RemoteAdRequestClientTask.onConnected");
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

    @Override // com.google.android.gms.internal.ads.zzdut, com.google.android.gms.common.internal.b.InterfaceC0072b
    public final void onConnectionFailed(lb.b bVar) {
        zzbza.zze("Cannot connect to remote service, fallback to local instance.");
        this.zza.zze(new zzdvi(1));
    }
}
