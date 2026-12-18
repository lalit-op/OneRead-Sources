package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import ya.u;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
final class zzdxl implements zzfuf {
    final /* synthetic */ zzbtj zza;

    public zzdxl(zzdxp zzdxpVar, zzbtj zzbtjVar) {
        this.zza = zzbtjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zza(Throwable th2) {
        try {
            this.zza.zze(u.s(th2));
        } catch (RemoteException e4) {
            x0.b("Service can't call client", e4);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        try {
            this.zza.zzf((ParcelFileDescriptor) obj);
        } catch (RemoteException e4) {
            x0.b("Service can't call client", e4);
        }
    }
}
