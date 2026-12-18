package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class t0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f7352b;

    public t0(b bVar, int i10) {
        this.f7352b = bVar;
        this.f7351a = i10;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        b bVar = this.f7352b;
        if (iBinder == null) {
            b.zzk(bVar, 16);
            return;
        }
        synchronized (bVar.zzq) {
            b bVar2 = this.f7352b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            bVar2.zzr = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof i)) ? new k0(iBinder) : (i) iInterfaceQueryLocalInterface;
        }
        this.f7352b.zzl(0, null, this.f7351a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f7352b.zzq) {
            this.f7352b.zzr = null;
        }
        Handler handler = this.f7352b.zzb;
        handler.sendMessage(handler.obtainMessage(6, this.f7351a, 1));
    }
}
