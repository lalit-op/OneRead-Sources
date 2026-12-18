package com.google.android.gms.internal.ads;

import ab.p;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
final class zzbpj implements ab.e {
    final /* synthetic */ zzbot zza;
    final /* synthetic */ zzbnl zzb;
    final /* synthetic */ zzbpo zzc;

    public zzbpj(zzbpo zzbpoVar, zzbot zzbotVar, zzbnl zzbnlVar) {
        this.zzc = zzbpoVar;
        this.zza = zzbotVar;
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
        p pVar = (p) obj;
        if (pVar != null) {
            try {
                this.zzc.zzb = pVar;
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
