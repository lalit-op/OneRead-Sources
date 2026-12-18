package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
public final class zzduz extends zzdut {
    private String zzg;
    private int zzh = 1;

    public zzduz(Context context) {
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
                        int i10 = this.zzh;
                        if (i10 == 2) {
                            this.zzf.zzp().zze(this.zze, new zzdus(this));
                        } else if (i10 == 3) {
                            this.zzf.zzp().zzh(this.zzg, new zzdus(this));
                        } else {
                            this.zza.zze(new zzdvi(1));
                        }
                    } catch (RemoteException | IllegalArgumentException unused) {
                        zzbzsVar = this.zza;
                        zzdviVar = new zzdvi(1);
                        zzbzsVar.zze(zzdviVar);
                    } catch (Throwable th2) {
                        q.B.f17163g.zzu(th2, "RemoteUrlAndCacheKeyClientTask.onConnected");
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

    public final zzfut zzb(zzbtn zzbtnVar) {
        synchronized (this.zzb) {
            int i10 = this.zzh;
            if (i10 != 1 && i10 != 2) {
                return zzfuj.zzg(new zzdvi(2));
            }
            if (this.zzc) {
                return this.zza;
            }
            this.zzh = 2;
            this.zzc = true;
            this.zze = zzbtnVar;
            this.zzf.checkAvailabilityAndConnect();
            this.zza.zzc(new Runnable() { // from class: com.google.android.gms.internal.ads.zzduy
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zza();
                }
            }, zzbzn.zzf);
            return this.zza;
        }
    }

    public final zzfut zzc(String str) {
        synchronized (this.zzb) {
            int i10 = this.zzh;
            if (i10 != 1 && i10 != 3) {
                return zzfuj.zzg(new zzdvi(2));
            }
            if (this.zzc) {
                return this.zza;
            }
            this.zzh = 3;
            this.zzc = true;
            this.zzg = str;
            this.zzf.checkAvailabilityAndConnect();
            this.zza.zzc(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdux
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zza();
                }
            }, zzbzn.zzf);
            return this.zza;
        }
    }
}
