package wa;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.internal.measurement.zzcl;
import com.google.android.gms.internal.measurement.zzos;
import com.google.android.gms.measurement.internal.zzah;
import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import wb.a6;
import wb.b5;
import wb.j6;
import wb.k7;
import wb.m5;
import wb.o7;
import wb.u6;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17754c;

    public /* synthetic */ p2(int i10, Object obj, Object obj2) {
        this.f17752a = i10;
        this.f17753b = obj;
        this.f17754c = obj2;
    }

    private final void a() {
        synchronized (((zb.r) this.f17754c).f19935b) {
            zb.d dVar = ((zb.r) this.f17754c).f19936c;
            if (dVar != null) {
                Exception excK = ((zb.g) this.f17753b).k();
                com.google.android.gms.common.internal.l.h(excK);
                dVar.onFailure(excK);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x0434  */
    /* JADX WARN: Code duplicated, block: B:161:0x046d  */
    /* JADX WARN: Code duplicated, block: B:163:0x048e  */
    /* JADX WARN: Code duplicated, block: B:181:0x054b  */
    /* JADX WARN: Code duplicated, block: B:183:0x0553  */
    /* JADX WARN: Code duplicated, block: B:184:0x0555  */
    /* JADX WARN: Code duplicated, block: B:190:0x056a  */
    @Override // java.lang.Runnable
    public final void run() {
        wb.g gVar;
        String strI;
        String string;
        String str;
        String string2;
        Boolean boolJ;
        boolean zC;
        SharedPreferences sharedPreferences;
        boolean zContains;
        String strConcat;
        zb.n nVar;
        zb.x xVar;
        int i10 = 100;
        switch (this.f17752a) {
            case 0:
                s2 s2Var = (s2) this.f17753b;
                sb.a aVar = (sb.a) this.f17754c;
                s2Var.getClass();
                s2Var.f17788l.addView((View) sb.b.I(aVar));
                return;
            case 1:
                wb.l4 l4Var = (wb.l4) this.f17754c;
                b5 b5Var = (b5) this.f17753b;
                wb.k4 k4Var = l4Var.f18132j;
                wb.l4.g(k4Var);
                k4Var.b();
                wb.f fVar = l4Var.f18129g;
                fVar.f18367a.getClass();
                wb.m mVar = new wb.m(l4Var);
                mVar.f();
                l4Var.f18143v = mVar;
                wb.a3 a3Var = new wb.a3(l4Var, b5Var.f17880f);
                a3Var.e();
                l4Var.f18144w = a3Var;
                wb.c3 c3Var = new wb.c3(l4Var);
                c3Var.e();
                l4Var.t = c3Var;
                j6 j6Var = new j6(l4Var);
                j6Var.e();
                l4Var.f18142u = j6Var;
                k7 k7Var = l4Var.f18134l;
                if (k7Var.f18439b) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                k7Var.G();
                k7Var.f18367a.b();
                k7Var.f18439b = true;
                wb.w3 w3Var = l4Var.f18130h;
                if (w3Var.f18439b) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                w3Var.h();
                w3Var.f18367a.b();
                w3Var.f18439b = true;
                wb.a3 a3Var2 = l4Var.f18144w;
                if (a3Var2.f18218b) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                a3Var2.g();
                a3Var2.f18367a.b();
                a3Var2.f18218b = true;
                wb.i3 i3Var = l4Var.f18131i;
                wb.l4.g(i3Var);
                fVar.g();
                wb.g3 g3Var = i3Var.f18041l;
                g3Var.b(77000L, "App measurement initialized, version");
                wb.l4.g(i3Var);
                g3Var.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                String strH = a3Var.h();
                if (TextUtils.isEmpty(l4Var.f18125b)) {
                    if (TextUtils.isEmpty(strH) ? false : k7Var.f18367a.f18129g.c("debug.firebase.analytics.app").equals(strH)) {
                        wb.l4.g(i3Var);
                        strConcat = "Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.";
                    } else {
                        wb.l4.g(i3Var);
                        strConcat = "To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strH));
                    }
                    g3Var.a(strConcat);
                }
                wb.l4.g(i3Var);
                i3Var.f18042m.a("Debug-level message logging enabled");
                int i11 = l4Var.E;
                AtomicInteger atomicInteger = l4Var.F;
                if (i11 != atomicInteger.get()) {
                    wb.l4.g(i3Var);
                    i3Var.f18035f.c(Integer.valueOf(l4Var.E), "Not all components initialized", Integer.valueOf(atomicInteger.get()));
                }
                l4Var.x = true;
                zzcl zzclVar = b5Var.f17881g;
                wb.k4 k4Var2 = l4Var.f18132j;
                wb.l4.g(k4Var2);
                k4Var2.b();
                wb.w3 w3Var2 = l4Var.f18130h;
                wb.l4.e(w3Var2);
                wb.g gVarI = w3Var2.i();
                w3Var2.b();
                int i12 = w3Var2.g().getInt("consent_source", 100);
                wb.f fVar2 = l4Var.f18129g;
                wb.l4 l4Var2 = fVar2.f18367a;
                Boolean boolJ2 = fVar2.j("google_analytics_default_allow_ad_storage");
                Boolean boolJ3 = fVar2.j("google_analytics_default_allow_analytics_storage");
                long j10 = l4Var.G;
                m5 m5Var = l4Var.f18138p;
                if (!(boolJ2 == null && boolJ3 == null) && w3Var2.n(-10)) {
                    gVar = new wb.g(boolJ2, boolJ3);
                    i10 = -10;
                } else {
                    if (!TextUtils.isEmpty(l4Var.l().i()) && (i12 == 0 || i12 == 30 || i12 == 10 || i12 == 30 || i12 == 30 || i12 == 40)) {
                        wb.l4.f(m5Var);
                        m5Var.p(wb.g.f17994b, -10, j10);
                    } else if (TextUtils.isEmpty(l4Var.l().i()) && zzclVar != null && zzclVar.zzg != null && w3Var2.n(30)) {
                        gVar = wb.g.a(zzclVar.zzg);
                        if (!gVar.equals(wb.g.f17994b)) {
                            i10 = 30;
                        }
                    }
                    gVar = null;
                }
                if (gVar != null) {
                    wb.l4.f(m5Var);
                    m5Var.p(gVar, i10, j10);
                    gVarI = gVar;
                }
                wb.l4.f(m5Var);
                m5Var.q(gVarI);
                wb.t3 t3Var = w3Var2.f18421e;
                long jA = t3Var.a();
                wb.i3 i3Var2 = l4Var.f18131i;
                if (jA == 0) {
                    wb.l4.g(i3Var2);
                    i3Var2.f18043n.b(Long.valueOf(j10), "Persisting first open");
                    t3Var.b(j10);
                }
                wb.l4.f(m5Var);
                o7 o7Var = m5Var.f18179n;
                if (o7Var.b() && o7Var.c()) {
                    wb.w3 w3Var3 = o7Var.f18245a.f18130h;
                    wb.l4.e(w3Var3);
                    w3Var3.f18436u.b(null);
                }
                boolean zD = l4Var.d();
                k7 k7Var2 = l4Var.f18134l;
                if (zD) {
                    boolean zIsEmpty = TextUtils.isEmpty(l4Var.l().i());
                    wb.v3 v3Var = w3Var2.f18422f;
                    if (zIsEmpty) {
                        wb.a3 a3VarL = l4Var.l();
                        a3VarL.c();
                        if (!TextUtils.isEmpty(a3VarL.f17860m)) {
                            wb.l4.e(k7Var2);
                            strI = l4Var.l().i();
                            w3Var2.b();
                            string = w3Var2.g().getString("gmp_app_id", null);
                            wb.a3 a3VarL2 = l4Var.l();
                            a3VarL2.c();
                            str = a3VarL2.f17860m;
                            w3Var2.b();
                            string2 = w3Var2.g().getString("admob_app_id", null);
                            k7Var2.getClass();
                            if (k7.T(strI, string, str, string2)) {
                                wb.l4.g(i3Var2);
                                i3Var2.f18041l.a("Rechecking which service to use due to a GMP App Id change");
                                w3Var2.b();
                                boolJ = w3Var2.j();
                                SharedPreferences.Editor editorEdit = w3Var2.g().edit();
                                editorEdit.clear();
                                editorEdit.apply();
                                if (boolJ != null) {
                                    w3Var2.k(boolJ);
                                }
                                l4Var.m().h();
                                l4Var.f18142u.r();
                                l4Var.f18142u.q();
                                t3Var.b(j10);
                                v3Var.b(null);
                            }
                            String strI2 = l4Var.l().i();
                            w3Var2.b();
                            SharedPreferences.Editor editorEdit2 = w3Var2.g().edit();
                            editorEdit2.putString("gmp_app_id", strI2);
                            editorEdit2.apply();
                            wb.a3 a3VarL3 = l4Var.l();
                            a3VarL3.c();
                            String str2 = a3VarL3.f17860m;
                            w3Var2.b();
                            SharedPreferences.Editor editorEdit3 = w3Var2.g().edit();
                            editorEdit3.putString("admob_app_id", str2);
                            editorEdit3.apply();
                        }
                    } else {
                        wb.l4.e(k7Var2);
                        strI = l4Var.l().i();
                        w3Var2.b();
                        string = w3Var2.g().getString("gmp_app_id", null);
                        wb.a3 a3VarL4 = l4Var.l();
                        a3VarL4.c();
                        str = a3VarL4.f17860m;
                        w3Var2.b();
                        string2 = w3Var2.g().getString("admob_app_id", null);
                        k7Var2.getClass();
                        if (k7.T(strI, string, str, string2)) {
                            wb.l4.g(i3Var2);
                            i3Var2.f18041l.a("Rechecking which service to use due to a GMP App Id change");
                            w3Var2.b();
                            boolJ = w3Var2.j();
                            SharedPreferences.Editor editorEdit4 = w3Var2.g().edit();
                            editorEdit4.clear();
                            editorEdit4.apply();
                            if (boolJ != null) {
                                w3Var2.k(boolJ);
                            }
                            l4Var.m().h();
                            l4Var.f18142u.r();
                            l4Var.f18142u.q();
                            t3Var.b(j10);
                            v3Var.b(null);
                        }
                        String strI3 = l4Var.l().i();
                        w3Var2.b();
                        SharedPreferences.Editor editorEdit5 = w3Var2.g().edit();
                        editorEdit5.putString("gmp_app_id", strI3);
                        editorEdit5.apply();
                        wb.a3 a3VarL5 = l4Var.l();
                        a3VarL5.c();
                        String str3 = a3VarL5.f17860m;
                        w3Var2.b();
                        SharedPreferences.Editor editorEdit6 = w3Var2.g().edit();
                        editorEdit6.putString("admob_app_id", str3);
                        editorEdit6.apply();
                    }
                    if (!w3Var2.i().f(zzah.ANALYTICS_STORAGE)) {
                        v3Var.b(null);
                    }
                    wb.l4.f(m5Var);
                    m5Var.f18172g.set(v3Var.a());
                    zzos.zzc();
                    if (fVar2.k(null, wb.w2.f18383e0)) {
                        wb.l4.e(k7Var2);
                        try {
                            k7Var2.f18367a.f18124a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                        } catch (ClassNotFoundException unused) {
                            wb.v3 v3Var2 = w3Var2.t;
                            if (!TextUtils.isEmpty(v3Var2.a())) {
                                wb.l4.g(i3Var2);
                                i3Var2.f18038i.a("Remote config removed with active feature rollouts");
                                v3Var2.b(null);
                            }
                        }
                    }
                    if (TextUtils.isEmpty(l4Var.l().i())) {
                        wb.a3 a3VarL6 = l4Var.l();
                        a3VarL6.c();
                        if (!TextUtils.isEmpty(a3VarL6.f17860m)) {
                            zC = l4Var.c();
                            sharedPreferences = w3Var2.f18420c;
                            if (sharedPreferences == null) {
                                zContains = false;
                            } else {
                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                            }
                            if (!zContains && !fVar2.m()) {
                                w3Var2.l(!zC);
                            }
                            if (zC) {
                                wb.l4.f(m5Var);
                                m5Var.y();
                            }
                            u6 u6Var = l4Var.f18133k;
                            wb.l4.f(u6Var);
                            u6Var.d.a();
                            l4Var.p().s(new AtomicReference());
                            j6 j6VarP = l4Var.p();
                            Bundle bundleA = w3Var2.f18438w.a();
                            j6VarP.b();
                            j6VarP.c();
                            j6VarP.o(new a6(j6VarP, j6VarP.l(false), bundleA));
                        }
                    } else {
                        zC = l4Var.c();
                        sharedPreferences = w3Var2.f18420c;
                        if (sharedPreferences == null) {
                            zContains = false;
                        } else {
                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                        }
                        if (!zContains) {
                            w3Var2.l(!zC);
                        }
                        if (zC) {
                            wb.l4.f(m5Var);
                            m5Var.y();
                        }
                        u6 u6Var2 = l4Var.f18133k;
                        wb.l4.f(u6Var2);
                        u6Var2.d.a();
                        l4Var.p().s(new AtomicReference());
                        j6 j6VarP2 = l4Var.p();
                        Bundle bundleA2 = w3Var2.f18438w.a();
                        j6VarP2.b();
                        j6VarP2.c();
                        j6VarP2.o(new a6(j6VarP2, j6VarP2.l(false), bundleA2));
                    }
                    break;
                } else if (l4Var.c()) {
                    wb.l4.e(k7Var2);
                    if (!k7Var2.L("android.permission.INTERNET")) {
                        wb.l4.g(i3Var2);
                        i3Var2.f18035f.a("App is missing INTERNET permission");
                    }
                    if (!k7Var2.L("android.permission.ACCESS_NETWORK_STATE")) {
                        wb.l4.g(i3Var2);
                        i3Var2.f18035f.a("App is missing ACCESS_NETWORK_STATE permission");
                    }
                    Context context = l4Var.f18124a;
                    if (!rb.c.a(context).c() && !fVar2.o()) {
                        if (!k7.R(context)) {
                            wb.l4.g(i3Var2);
                            i3Var2.f18035f.a("AppMeasurementReceiver not registered/enabled");
                        }
                        if (!k7.S(context)) {
                            wb.l4.g(i3Var2);
                            i3Var2.f18035f.a("AppMeasurementService not registered/enabled");
                        }
                    }
                    wb.l4.g(i3Var2);
                    i3Var2.f18035f.a("Uploading is not possible. App measurement disabled");
                }
                w3Var2.f18429m.a(true);
                return;
            case 2:
                m5 m5Var2 = (m5) this.f17753b;
                Bundle bundle = (Bundle) this.f17754c;
                wb.l4 l4Var3 = m5Var2.f18367a;
                if (bundle == null) {
                    wb.w3 w3Var4 = l4Var3.f18130h;
                    wb.l4.e(w3Var4);
                    w3Var4.f18438w.b(new Bundle());
                    return;
                }
                wb.w3 w3Var5 = l4Var3.f18130h;
                wb.l4.e(w3Var5);
                Bundle bundleA3 = w3Var5.f18438w.a();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    c2.a aVar2 = m5Var2.f18181p;
                    wb.i3 i3Var3 = l4Var3.f18131i;
                    k7 k7Var3 = l4Var3.f18134l;
                    if (!zHasNext) {
                        wb.l4.e(k7Var3);
                        k7 k7Var4 = l4Var3.f18129g.f18367a.f18134l;
                        wb.l4.e(k7Var4);
                        i10 = k7Var4.O(201500000) ? 100 : 25;
                        if (bundleA3.size() > i10) {
                            int i13 = 0;
                            for (String str4 : new TreeSet(bundleA3.keySet())) {
                                i13++;
                                if (i13 > i10) {
                                    bundleA3.remove(str4);
                                }
                            }
                            wb.l4.e(k7Var3);
                            k7Var3.getClass();
                            k7.t(aVar2, null, 26, null, null, 0);
                            wb.l4.g(i3Var3);
                            i3Var3.f18040k.a("Too many default event parameters set. Discarding beyond event parameter limit");
                        }
                        wb.w3 w3Var6 = l4Var3.f18130h;
                        wb.l4.e(w3Var6);
                        w3Var6.f18438w.b(bundleA3);
                        j6 j6VarP3 = l4Var3.p();
                        j6VarP3.b();
                        j6VarP3.c();
                        j6VarP3.o(new a6(j6VarP3, j6VarP3.l(false), bundleA3));
                        return;
                    }
                    String next = it.next();
                    Object obj = bundle.get(next);
                    if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                        wb.l4.e(k7Var3);
                        k7Var3.getClass();
                        if (k7.M(obj)) {
                            k7.t(aVar2, null, 27, null, null, 0);
                        }
                        wb.l4.g(i3Var3);
                        i3Var3.f18040k.c(next, "Invalid default event parameter type. Name, value", obj);
                    } else if (k7.P(next)) {
                        wb.l4.g(i3Var3);
                        i3Var3.f18040k.b(next, "Invalid default event parameter name. Name");
                    } else if (obj == null) {
                        bundleA3.remove(next);
                    } else {
                        wb.l4.e(k7Var3);
                        if (k7Var3.I("param", next, 100, obj)) {
                            k7Var3.u(bundleA3, next, obj);
                        }
                    }
                }
                break;
            case 3:
                synchronized (((AtomicReference) this.f17753b)) {
                    try {
                        AtomicReference atomicReference = (AtomicReference) this.f17753b;
                        Object obj2 = this.f17754c;
                        atomicReference.set(Integer.valueOf(((m5) obj2).f18367a.f18129g.e(((m5) obj2).f18367a.l().h(), wb.w2.O)));
                        ((AtomicReference) this.f17753b).notify();
                    } catch (Throwable th2) {
                        ((AtomicReference) this.f17753b).notify();
                        throw th2;
                    }
                }
                return;
            case 4:
                Object obj3 = this.f17753b;
                boolean zM = ((zb.g) obj3).m();
                Object obj4 = this.f17754c;
                if (zM) {
                    ((zb.n) obj4).f19924c.t();
                    return;
                }
                try {
                    ((zb.n) obj4).f19924c.s(((zb.n) obj4).f19923b.then((zb.g) obj3));
                    return;
                } catch (RuntimeExecutionException e4) {
                    e = e4;
                    nVar = (zb.n) obj4;
                    if (e.getCause() instanceof Exception) {
                        xVar = nVar.f19924c;
                        e = (Exception) e.getCause();
                    } else {
                        xVar = nVar.f19924c;
                    }
                    xVar.r(e);
                    return;
                } catch (Exception e10) {
                    e = e10;
                    nVar = (zb.n) obj4;
                    xVar = nVar.f19924c;
                    xVar.r(e);
                    return;
                }
            default:
                a();
                return;
        }
    }

    public /* synthetic */ p2(Object obj, Object obj2, int i10) {
        this.f17752a = i10;
        this.f17754c = obj;
        this.f17753b = obj2;
    }
}
