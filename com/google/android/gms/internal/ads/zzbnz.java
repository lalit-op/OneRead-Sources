package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
final class zzbnz implements ab.b {
    final /* synthetic */ zzbjp zza;

    public zzbnz(zzbof zzbofVar, zzbjp zzbjpVar) {
        this.zza = zzbjpVar;
    }

    @Override // ab.b
    public final void onInitializationFailed(String str) {
        try {
            this.zza.zze(str);
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    @Override // ab.b
    public final void onInitializationSucceeded() {
        try {
            this.zza.zzf();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }
}
