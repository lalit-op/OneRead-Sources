package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Looper;
import java.util.Locale;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzdwz implements com.google.android.gms.common.internal.b.a, com.google.android.gms.common.internal.b.InterfaceC0072b {
    protected final zzbzs zza = new zzbzs();
    protected boolean zzb = false;
    protected boolean zzc = false;
    protected zzbsq zzd;
    protected Context zze;
    protected Looper zzf;
    protected ScheduledExecutorService zzg;

    @Override // com.google.android.gms.common.internal.b.a
    public abstract /* synthetic */ void onConnected(Bundle bundle);

    @Override // com.google.android.gms.common.internal.b.InterfaceC0072b
    public final void onConnectionFailed(lb.b bVar) {
        String str = String.format(Locale.US, "Remote ad service connection failed, cause: %d.", Integer.valueOf(bVar.f13907b));
        zzbza.zze(str);
        this.zza.zze(new zzdvi(1, str));
    }

    @Override // com.google.android.gms.common.internal.b.a
    public void onConnectionSuspended(int i10) {
        String str = String.format(Locale.US, "Remote ad service connection suspended, cause: %d.", Integer.valueOf(i10));
        zzbza.zze(str);
        this.zza.zze(new zzdvi(1, str));
    }

    public final synchronized void zzb() {
        if (this.zzd == null) {
            this.zzd = new zzbsq(this.zze, this.zzf, this, this);
        }
        this.zzd.checkAvailabilityAndConnect();
    }

    public final synchronized void zzc() {
        this.zzc = true;
        zzbsq zzbsqVar = this.zzd;
        if (zzbsqVar == null) {
            return;
        }
        if (zzbsqVar.isConnected() || this.zzd.isConnecting()) {
            this.zzd.disconnect();
        }
        Binder.flushPendingCommands();
    }
}
