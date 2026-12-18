package wb;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class i6 implements ServiceConnection, com.google.android.gms.common.internal.b.a, com.google.android.gms.common.internal.b.InterfaceC0072b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f18052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile e3 f18053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j6 f18054c;

    public i6(j6 j6Var) {
        this.f18054c = j6Var;
    }

    public final void a(Intent intent) {
        this.f18054c.b();
        Context context = this.f18054c.f18367a.f18124a;
        pb.a aVarB = pb.a.b();
        synchronized (this) {
            if (this.f18052a) {
                i3 i3Var = this.f18054c.f18367a.f18131i;
                l4.g(i3Var);
                i3Var.f18043n.a("Connection attempt already in progress");
            } else {
                i3 i3Var2 = this.f18054c.f18367a.f18131i;
                l4.g(i3Var2);
                i3Var2.f18043n.a("Using local app measurement service");
                this.f18052a = true;
                aVarB.a(context, intent, this.f18054c.f18083c, 129);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.b.a
    public final void onConnected(Bundle bundle) {
        com.google.android.gms.common.internal.l.d("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                com.google.android.gms.common.internal.l.h(this.f18053b);
                z2 z2Var = (z2) this.f18053b.getService();
                k4 k4Var = this.f18054c.f18367a.f18132j;
                l4.g(k4Var);
                k4Var.k(new wa.u2(5, this, z2Var));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f18053b = null;
                this.f18052a = false;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.b.InterfaceC0072b
    public final void onConnectionFailed(lb.b bVar) {
        com.google.android.gms.common.internal.l.d("MeasurementServiceConnection.onConnectionFailed");
        i3 i3Var = this.f18054c.f18367a.f18131i;
        if (i3Var == null || !i3Var.f18439b) {
            i3Var = null;
        }
        if (i3Var != null) {
            i3Var.f18038i.b(bVar, "Service connection failed");
        }
        synchronized (this) {
            this.f18052a = false;
            this.f18053b = null;
        }
        k4 k4Var = this.f18054c.f18367a.f18132j;
        l4.g(k4Var);
        k4Var.k(new h6(this));
    }

    @Override // com.google.android.gms.common.internal.b.a
    public final void onConnectionSuspended(int i10) {
        com.google.android.gms.common.internal.l.d("MeasurementServiceConnection.onConnectionSuspended");
        j6 j6Var = this.f18054c;
        i3 i3Var = j6Var.f18367a.f18131i;
        l4.g(i3Var);
        i3Var.f18042m.a("Service connection suspended");
        k4 k4Var = j6Var.f18367a.f18132j;
        l4.g(k4Var);
        k4Var.k(new ya.n(this, 2));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.common.internal.l.d("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.f18052a = false;
                i3 i3Var = this.f18054c.f18367a.f18131i;
                l4.g(i3Var);
                i3Var.f18035f.a("Service connected with null binder");
                return;
            }
            Object x2Var = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    x2Var = iInterfaceQueryLocalInterface instanceof z2 ? (z2) iInterfaceQueryLocalInterface : new x2(iBinder);
                    i3 i3Var2 = this.f18054c.f18367a.f18131i;
                    l4.g(i3Var2);
                    i3Var2.f18043n.a("Bound to IMeasurementService interface");
                } else {
                    i3 i3Var3 = this.f18054c.f18367a.f18131i;
                    l4.g(i3Var3);
                    i3Var3.f18035f.b(interfaceDescriptor, "Got binder with a wrong descriptor");
                }
            } catch (RemoteException unused) {
                i3 i3Var4 = this.f18054c.f18367a.f18131i;
                l4.g(i3Var4);
                i3Var4.f18035f.a("Service connect failed to get IMeasurementService");
            }
            if (x2Var == null) {
                this.f18052a = false;
                try {
                    pb.a aVarB = pb.a.b();
                    j6 j6Var = this.f18054c;
                    aVarB.c(j6Var.f18367a.f18124a, j6Var.f18083c);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                k4 k4Var = this.f18054c.f18367a.f18132j;
                l4.g(k4Var);
                k4Var.k(new mb.j0(6, this, x2Var));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.common.internal.l.d("MeasurementServiceConnection.onServiceDisconnected");
        j6 j6Var = this.f18054c;
        i3 i3Var = j6Var.f18367a.f18131i;
        l4.g(i3Var);
        i3Var.f18042m.a("Service disconnected");
        k4 k4Var = j6Var.f18367a.f18132j;
        l4.g(k4Var);
        k4Var.k(new wa.t2(6, this, componentName));
    }
}
