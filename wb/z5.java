package wb;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class z5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m7 f18501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j6 f18502c;

    public /* synthetic */ z5(j6 j6Var, m7 m7Var, int i10) {
        this.f18500a = i10;
        this.f18502c = j6Var;
        this.f18501b = m7Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i10 = this.f18500a;
        j6 j6Var = this.f18502c;
        m7 m7Var = this.f18501b;
        switch (i10) {
            case 0:
                z2 z2Var = j6Var.d;
                l4 l4Var = j6Var.f18367a;
                if (z2Var == null) {
                    i3 i3Var = l4Var.f18131i;
                    l4.g(i3Var);
                    i3Var.f18035f.a("Discarding data. Failed to send app launch");
                } else {
                    try {
                        com.google.android.gms.common.internal.l.h(m7Var);
                        z2Var.D(m7Var);
                        l4Var.m().i();
                        j6Var.g(z2Var, null, m7Var);
                        j6Var.n();
                    } catch (RemoteException e4) {
                        i3 i3Var2 = l4Var.f18131i;
                        l4.g(i3Var2);
                        i3Var2.f18035f.b(e4, "Failed to send app launch to the service");
                    }
                }
                break;
            default:
                z2 z2Var2 = j6Var.d;
                l4 l4Var2 = j6Var.f18367a;
                if (z2Var2 == null) {
                    i3 i3Var3 = l4Var2.f18131i;
                    l4.g(i3Var3);
                    i3Var3.f18035f.a("Failed to send measurementEnabled to service");
                } else {
                    try {
                        com.google.android.gms.common.internal.l.h(m7Var);
                        z2Var2.a(m7Var);
                        j6Var.n();
                    } catch (RemoteException e10) {
                        i3 i3Var4 = l4Var2.f18131i;
                        l4.g(i3Var4);
                        i3Var4.f18035f.b(e10, "Failed to send measurementEnabled to the service");
                        return;
                    }
                }
                break;
        }
    }
}
