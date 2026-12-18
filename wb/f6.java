package wb;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class f6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f17990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f17992c;
    public final /* synthetic */ m7 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j6 f17993e;

    public f6(j6 j6Var, AtomicReference atomicReference, String str, String str2, m7 m7Var) {
        this.f17993e = j6Var;
        this.f17990a = atomicReference;
        this.f17991b = str;
        this.f17992c = str2;
        this.d = m7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        List listF;
        synchronized (this.f17990a) {
            try {
                try {
                    j6 j6Var = this.f17993e;
                    z2 z2Var = j6Var.d;
                    if (z2Var == null) {
                        i3 i3Var = j6Var.f18367a.f18131i;
                        l4.g(i3Var);
                        i3Var.f18035f.d("(legacy) Failed to get conditional properties; not connected to service", null, this.f17991b, this.f17992c);
                        this.f17990a.set(Collections.emptyList());
                        this.f17990a.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(null)) {
                        com.google.android.gms.common.internal.l.h(this.d);
                        atomicReference = this.f17990a;
                        listF = z2Var.C(this.f17991b, this.f17992c, this.d);
                    } else {
                        atomicReference = this.f17990a;
                        listF = z2Var.f(null, this.f17991b, this.f17992c);
                    }
                    atomicReference.set(listF);
                    this.f17993e.n();
                    this.f17990a.notify();
                } catch (RemoteException e4) {
                    i3 i3Var2 = this.f17993e.f18367a.f18131i;
                    l4.g(i3Var2);
                    i3Var2.f18035f.d("(legacy) Failed to get conditional properties; remote exception", null, this.f17991b, e4);
                    this.f17990a.set(Collections.emptyList());
                }
            } catch (Throwable th2) {
                this.f17990a.notify();
                throw th2;
            }
        }
    }
}
