package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends i0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IBinder f7355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b f7356h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(b bVar, int i10, IBinder iBinder, Bundle bundle) {
        super(bVar, i10, bundle);
        this.f7356h = bVar;
        this.f7355g = iBinder;
    }

    @Override // com.google.android.gms.common.internal.i0
    public final void e(lb.b bVar) {
        b bVar2 = this.f7356h;
        if (bVar2.zzx != null) {
            bVar2.zzx.onConnectionFailed(bVar);
        }
        bVar2.onConnectionFailed(bVar);
    }

    @Override // com.google.android.gms.common.internal.i0
    public final boolean f() {
        String str;
        IBinder iBinder = this.f7355g;
        try {
            l.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            b bVar = this.f7356h;
            if (!bVar.getServiceDescriptor().equals(interfaceDescriptor)) {
                str = "service descriptor mismatch: " + bVar.getServiceDescriptor() + " vs. " + interfaceDescriptor;
                Log.w("GmsClient", str);
                return false;
            }
            IInterface iInterfaceCreateServiceInterface = bVar.createServiceInterface(iBinder);
            if (iInterfaceCreateServiceInterface == null || !(b.zzn(bVar, 2, 4, iInterfaceCreateServiceInterface) || b.zzn(bVar, 3, 4, iInterfaceCreateServiceInterface))) {
                return false;
            }
            bVar.zzB = null;
            Bundle connectionHint = bVar.getConnectionHint();
            if (bVar.zzw == null) {
                return true;
            }
            bVar.zzw.onConnected(connectionHint);
            return true;
        } catch (RemoteException unused) {
            str = "service probably died";
        }
    }
}
