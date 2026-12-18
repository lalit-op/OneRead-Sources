package com.google.android.gms.internal.ads;

import android.os.Binder;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzdut implements com.google.android.gms.common.internal.b.a, com.google.android.gms.common.internal.b.InterfaceC0072b {
    protected final zzbzs zza = new zzbzs();
    protected final Object zzb = new Object();
    protected boolean zzc = false;
    protected boolean zzd = false;
    protected zzbtn zze;
    protected zzbsn zzf;

    @Override // com.google.android.gms.common.internal.b.a
    public abstract /* synthetic */ void onConnected(Bundle bundle);

    public void onConnectionFailed(lb.b bVar) {
        zzbza.zze("Disconnected from remote ad request service.");
        this.zza.zze(new zzdvi(1));
    }

    @Override // com.google.android.gms.common.internal.b.a
    public final void onConnectionSuspended(int i10) {
        zzbza.zze("Cannot connect to remote service, fallback to local instance.");
    }

    public final void zza() {
        synchronized (this.zzb) {
            this.zzd = true;
            if (this.zzf.isConnected() || this.zzf.isConnecting()) {
                this.zzf.disconnect();
            }
            Binder.flushPendingCommands();
        }
    }
}
