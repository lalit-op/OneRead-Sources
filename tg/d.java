package tg;

import a.m;
import android.text.TextUtils;
import java.util.concurrent.Callable;
import te.f;
import te.i;
import zb.j;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static d f16344c = null;
    public static long d = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public te.e f16345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16346b;

    public d() {
        f.a aVar;
        this.f16346b = false;
        synchronized (this) {
            try {
                if (System.currentTimeMillis() - d > 43200000) {
                    d = -1L;
                    if (!this.f16346b) {
                        this.f16346b = true;
                        b bVar = new b(this);
                        c cVar = new c(this);
                        if (m.x) {
                            aVar = new f.a();
                            aVar.a(5L);
                        } else {
                            aVar = new f.a();
                            aVar.a(3600L);
                        }
                        aVar.f16320a = 60L;
                        final f fVar = new f(aVar);
                        fd.e eVarB = fd.e.b();
                        eVarB.a();
                        final te.e eVarC = ((i) eVarB.d.a(i.class)).c();
                        this.f16345a = eVarC;
                        eVarC.getClass();
                        j.c(new Callable() { // from class: te.d
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                e eVar = eVarC;
                                f fVar2 = fVar;
                                com.google.firebase.remoteconfig.internal.b bVar2 = eVar.f16315g;
                                synchronized (bVar2.f8561b) {
                                    bVar2.f8560a.edit().putLong("fetch_timeout_in_seconds", fVar2.f16318a).putLong("minimum_fetch_interval_in_seconds", fVar2.f16319b).commit();
                                }
                                return null;
                            }
                        }, eVarC.f16311b);
                        this.f16345a.a().g(bVar).e(cVar);
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                this.f16346b = false;
            }
        }
    }

    public static synchronized d a() {
        if (f16344c == null) {
            f16344c = new d();
        }
        return f16344c;
    }

    public final String b(String str, String str2) {
        try {
            if (this.f16345a == null) {
                fd.e eVarB = fd.e.b();
                eVarB.a();
                this.f16345a = ((i) eVarB.d.a(i.class)).c();
            }
            if (!TextUtils.isEmpty(str)) {
                ae.b bVarB = this.f16345a.b(str);
                if (bVarB.f270b == 0) {
                    return "";
                }
                Comparable comparable = bVarB.f269a;
                if (((String) comparable) != null) {
                    return (String) comparable;
                }
                throw new IllegalArgumentException("Value is null, and cannot be converted to the desired type.");
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return str2;
    }
}
