package wb;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzcf;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class x5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18456a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f18458c;
    public final /* synthetic */ m7 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f18459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j6 f18460f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f18461g;

    public x5(j6 j6Var, String str, String str2, m7 m7Var, boolean z10, zzcf zzcfVar) {
        this.f18460f = j6Var;
        this.f18457b = str;
        this.f18458c = str2;
        this.d = m7Var;
        this.f18459e = z10;
        this.f18461g = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        List listB;
        Bundle bundle;
        switch (this.f18456a) {
            case 0:
                m7 m7Var = this.d;
                String str = this.f18457b;
                Object obj = this.f18461g;
                j6 j6Var = this.f18460f;
                Bundle bundle2 = new Bundle();
                try {
                    try {
                        z2 z2Var = j6Var.d;
                        String str2 = this.f18458c;
                        if (z2Var == null) {
                            i3 i3Var = j6Var.f18367a.f18131i;
                            l4.g(i3Var);
                            i3Var.f18035f.c(str, "Failed to get user properties; not connected to service", str2);
                            k7 k7Var = j6Var.f18367a.f18134l;
                            l4.e(k7Var);
                            k7Var.x((zzcf) obj, bundle2);
                            return;
                        }
                        com.google.android.gms.common.internal.l.h(m7Var);
                        List<g7> listJ = z2Var.j(str, str2, this.f18459e, m7Var);
                        bundle = new Bundle();
                        if (listJ != null) {
                            for (g7 g7Var : listJ) {
                                String str3 = g7Var.f18012e;
                                String str4 = g7Var.f18010b;
                                if (str3 != null) {
                                    bundle.putString(str4, str3);
                                } else {
                                    Long l10 = g7Var.d;
                                    if (l10 != null) {
                                        bundle.putLong(str4, l10.longValue());
                                    } else {
                                        Double d = g7Var.f18014g;
                                        if (d != null) {
                                            bundle.putDouble(str4, d.doubleValue());
                                        }
                                    }
                                }
                            }
                        }
                        try {
                            j6Var.n();
                            k7 k7Var2 = j6Var.f18367a.f18134l;
                            l4.e(k7Var2);
                            k7Var2.x((zzcf) obj, bundle);
                            return;
                        } catch (RemoteException e4) {
                            e = e4;
                            bundle2 = bundle;
                            i3 i3Var2 = j6Var.f18367a.f18131i;
                            l4.g(i3Var2);
                            i3Var2.f18035f.c(str, "Failed to get user properties; remote exception", e);
                            k7 k7Var3 = j6Var.f18367a.f18134l;
                            l4.e(k7Var3);
                            k7Var3.x((zzcf) obj, bundle2);
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            k7 k7Var4 = j6Var.f18367a.f18134l;
                            l4.e(k7Var4);
                            k7Var4.x((zzcf) obj, bundle);
                            throw th;
                        }
                    } catch (RemoteException e10) {
                        e = e10;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bundle = bundle2;
                }
                break;
            default:
                synchronized (((AtomicReference) this.f18461g)) {
                    try {
                        try {
                            j6 j6Var2 = this.f18460f;
                            z2 z2Var2 = j6Var2.d;
                            if (z2Var2 == null) {
                                i3 i3Var3 = j6Var2.f18367a.f18131i;
                                l4.g(i3Var3);
                                i3Var3.f18035f.d("(legacy) Failed to get user properties; not connected to service", null, this.f18457b, this.f18458c);
                                ((AtomicReference) this.f18461g).set(Collections.emptyList());
                                atomicReference = (AtomicReference) this.f18461g;
                            } else {
                                if (TextUtils.isEmpty(null)) {
                                    com.google.android.gms.common.internal.l.h(this.d);
                                    atomicReference2 = (AtomicReference) this.f18461g;
                                    listB = z2Var2.j(this.f18457b, this.f18458c, this.f18459e, this.d);
                                } else {
                                    atomicReference2 = (AtomicReference) this.f18461g;
                                    listB = z2Var2.b(null, this.f18457b, this.f18458c, this.f18459e);
                                }
                                atomicReference2.set(listB);
                                this.f18460f.n();
                                atomicReference = (AtomicReference) this.f18461g;
                            }
                        } catch (RemoteException e11) {
                            i3 i3Var4 = this.f18460f.f18367a.f18131i;
                            l4.g(i3Var4);
                            i3Var4.f18035f.d("(legacy) Failed to get user properties; remote exception", null, this.f18457b, e11);
                            ((AtomicReference) this.f18461g).set(Collections.emptyList());
                        }
                        atomicReference.notify();
                    } catch (Throwable th4) {
                        ((AtomicReference) this.f18461g).notify();
                        throw th4;
                    }
                }
                return;
        }
    }

    public x5(j6 j6Var, AtomicReference atomicReference, String str, String str2, m7 m7Var, boolean z10) {
        this.f18460f = j6Var;
        this.f18461g = atomicReference;
        this.f18457b = str;
        this.f18458c = str2;
        this.d = m7Var;
        this.f18459e = z10;
    }
}
