package com.google.android.gms.internal.ads;

import ab.w;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
final class zzbpn implements ab.e {
    final /* synthetic */ zzboz zza;
    final /* synthetic */ zzbnl zzb;
    final /* synthetic */ zzbpo zzc;

    public zzbpn(zzbpo zzbpoVar, zzboz zzbozVar, zzbnl zzbnlVar) {
        this.zzc = zzbpoVar;
        this.zza = zzbozVar;
        this.zzb = zzbnlVar;
    }

    public final void onFailure(String str) {
        onFailure(new oa.a(0, str, "undefined", null));
    }

    @Override // ab.e
    public final void onFailure(oa.a aVar) {
        try {
            this.zza.zzf(aVar.a());
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    @Override // ab.e
    public final /* bridge */ /* synthetic */ Object onSuccess(Object obj) {
        w wVar = (w) obj;
        if (wVar != null) {
            try {
                this.zzc.zzc = wVar;
                this.zza.zzg();
            } catch (RemoteException e4) {
                zzbza.zzh("", e4);
            }
            return new zzbpp(this.zzb);
        }
        zzbza.zzj("Adapter incorrectly returned a null ad. The onFailure() callback should be called if an adapter fails to load an ad.");
        try {
            this.zza.zze("Adapter returned null.");
            return null;
        } catch (RemoteException e10) {
            zzbza.zzh("", e10);
            return null;
        }
    }
}
