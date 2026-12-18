package com.google.android.gms.internal.ads;

import ab.c0;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
final class zzbpk implements ab.e {
    final /* synthetic */ zzbow zza;
    final /* synthetic */ zzbnl zzb;

    public zzbpk(zzbpo zzbpoVar, zzbow zzbowVar, zzbnl zzbnlVar) {
        this.zza = zzbowVar;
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
        c0 c0Var = (c0) obj;
        if (c0Var != null) {
            try {
                this.zza.zzg(new zzbok(c0Var));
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
