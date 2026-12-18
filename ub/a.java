package ub;

import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.ads.nonagon.signalgeneration.u;
import com.google.android.gms.common.internal.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import wb.g7;
import wb.i3;
import wb.i5;
import wb.k4;
import wb.k7;
import wb.l4;
import wb.m5;
import wb.p1;
import wb.s5;
import wb.w5;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l4 f16722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m5 f16723b;

    public a(l4 l4Var) {
        l.h(l4Var);
        this.f16722a = l4Var;
        m5 m5Var = l4Var.f18138p;
        l4.f(m5Var);
        this.f16723b = m5Var;
    }

    @Override // wb.n5
    public final List a(String str, String str2) {
        m5 m5Var = this.f16723b;
        l4 l4Var = m5Var.f18367a;
        k4 k4Var = l4Var.f18132j;
        l4.g(k4Var);
        boolean zM = k4Var.m();
        i3 i3Var = l4Var.f18131i;
        if (zM) {
            l4.g(i3Var);
            i3Var.f18035f.a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if (fd.b.X()) {
            l4.g(i3Var);
            i3Var.f18035f.a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        k4 k4Var2 = l4Var.f18132j;
        l4.g(k4Var2);
        k4Var2.h(atomicReference, 5000L, "get conditional user properties", new u(m5Var, atomicReference, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return k7.m(list);
        }
        l4.g(i3Var);
        i3Var.f18035f.b(null, "Timed out waiting for get conditional user properties");
        return new ArrayList();
    }

    @Override // wb.n5
    public final void b(Bundle bundle, String str, String str2) {
        m5 m5Var = this.f16722a.f18138p;
        l4.f(m5Var);
        m5Var.g(bundle, str, str2);
    }

    @Override // wb.n5
    public final Map c(String str, String str2, boolean z10) {
        String str3;
        m5 m5Var = this.f16723b;
        l4 l4Var = m5Var.f18367a;
        k4 k4Var = l4Var.f18132j;
        l4.g(k4Var);
        boolean zM = k4Var.m();
        i3 i3Var = l4Var.f18131i;
        if (!zM) {
            if (fd.b.X()) {
                l4.g(i3Var);
                str3 = "Cannot get user properties from main thread";
            } else {
                AtomicReference atomicReference = new AtomicReference();
                k4 k4Var2 = l4Var.f18132j;
                l4.g(k4Var2);
                k4Var2.h(atomicReference, 5000L, "get user properties", new i5(m5Var, atomicReference, str, str2, z10));
                List<g7> list = (List) atomicReference.get();
                if (list != null) {
                    t3.b bVar = new t3.b(list.size());
                    for (g7 g7Var : list) {
                        Object objS = g7Var.s();
                        if (objS != null) {
                            bVar.put(g7Var.f18010b, objS);
                        }
                    }
                    return bVar;
                }
                l4.g(i3Var);
                i3Var.f18035f.b(Boolean.valueOf(z10), "Timed out waiting for handle get user properties, includeInternal");
            }
            return Collections.emptyMap();
        }
        l4.g(i3Var);
        str3 = "Cannot get user properties from analytics worker thread";
        i3Var.f18035f.a(str3);
        return Collections.emptyMap();
    }

    @Override // wb.n5
    public final void d(Bundle bundle) {
        m5 m5Var = this.f16723b;
        m5Var.f18367a.f18136n.getClass();
        m5Var.n(bundle, System.currentTimeMillis());
    }

    @Override // wb.n5
    public final void e(Bundle bundle, String str, String str2) {
        m5 m5Var = this.f16723b;
        m5Var.f18367a.f18136n.getClass();
        m5Var.i(str, str2, bundle, true, true, System.currentTimeMillis());
    }

    @Override // wb.n5
    public final int zza(String str) {
        m5 m5Var = this.f16723b;
        m5Var.getClass();
        l.e(str);
        m5Var.f18367a.getClass();
        return 25;
    }

    @Override // wb.n5
    public final long zzb() {
        k7 k7Var = this.f16722a.f18134l;
        l4.e(k7Var);
        return k7Var.h0();
    }

    @Override // wb.n5
    public final String zzh() {
        return this.f16723b.v();
    }

    @Override // wb.n5
    public final String zzi() {
        w5 w5Var = this.f16723b.f18367a.f18137o;
        l4.f(w5Var);
        s5 s5Var = w5Var.f18440c;
        if (s5Var != null) {
            return s5Var.f18308b;
        }
        return null;
    }

    @Override // wb.n5
    public final String zzj() {
        w5 w5Var = this.f16723b.f18367a.f18137o;
        l4.f(w5Var);
        s5 s5Var = w5Var.f18440c;
        if (s5Var != null) {
            return s5Var.f18307a;
        }
        return null;
    }

    @Override // wb.n5
    public final String zzk() {
        return this.f16723b.v();
    }

    @Override // wb.n5
    public final void zzp(String str) {
        l4 l4Var = this.f16722a;
        p1 p1VarI = l4Var.i();
        l4Var.f18136n.getClass();
        p1VarI.c(str, SystemClock.elapsedRealtime());
    }

    @Override // wb.n5
    public final void zzr(String str) {
        l4 l4Var = this.f16722a;
        p1 p1VarI = l4Var.i();
        l4Var.f18136n.getClass();
        p1VarI.e(str, SystemClock.elapsedRealtime());
    }
}
