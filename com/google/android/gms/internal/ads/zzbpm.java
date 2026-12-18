package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
final class zzbpm implements cb.b {
    final /* synthetic */ zzbpf zza;

    public zzbpm(zzbpo zzbpoVar, zzbpf zzbpfVar) {
        this.zza = zzbpfVar;
    }

    public final void onFailure(String str) {
        try {
            this.zza.zzf(str);
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    public final void onFailure(oa.a aVar) {
        try {
            this.zza.zzg(aVar.a());
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    @Override // cb.b
    public final void onSuccess(String str) {
        try {
            this.zza.zze(str);
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }
}
