package wb;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzcf;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class g6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f18005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m7 f18007c;
    public final /* synthetic */ zzcf d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j6 f18008e;

    public g6(j6 j6Var, String str, String str2, m7 m7Var, zzcf zzcfVar) {
        this.f18008e = j6Var;
        this.f18005a = str;
        this.f18006b = str2;
        this.f18007c = m7Var;
        this.d = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k7 k7Var;
        m7 m7Var = this.f18007c;
        String str = this.f18006b;
        String str2 = this.f18005a;
        zzcf zzcfVar = this.d;
        j6 j6Var = this.f18008e;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                z2 z2Var = j6Var.d;
                l4 l4Var = j6Var.f18367a;
                if (z2Var == null) {
                    i3 i3Var = l4Var.f18131i;
                    l4.g(i3Var);
                    i3Var.f18035f.c(str2, "Failed to get conditional properties; not connected to service", str);
                } else {
                    com.google.android.gms.common.internal.l.h(m7Var);
                    arrayList = k7.m(z2Var.C(str2, str, m7Var));
                    j6Var.n();
                }
                k7Var = l4Var.f18134l;
            } catch (RemoteException e4) {
                i3 i3Var2 = j6Var.f18367a.f18131i;
                l4.g(i3Var2);
                i3Var2.f18035f.d("Failed to get conditional properties; remote exception", str2, str, e4);
                k7Var = j6Var.f18367a.f18134l;
            }
            l4.e(k7Var);
            k7Var.w(zzcfVar, arrayList);
        } catch (Throwable th2) {
            k7 k7Var2 = j6Var.f18367a.f18134l;
            l4.e(k7Var2);
            k7Var2.w(zzcfVar, arrayList);
            throw th2;
        }
    }
}
