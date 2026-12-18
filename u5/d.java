package u5;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p5.h;
import v5.e;
import v5.f;
import v5.g;

/* JADX INFO: loaded from: classes.dex */
public final class d implements v5.c.a {
    public static final String d = h.e("WorkConstraintsTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f16477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v5.c<?>[] f16478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f16479c;

    public d(Context context, a6.a aVar, c cVar) {
        Context applicationContext = context.getApplicationContext();
        this.f16477a = cVar;
        this.f16478b = new v5.c[]{new v5.a(applicationContext, aVar), new v5.b(applicationContext, aVar), new v5.h(applicationContext, aVar), new v5.d(applicationContext, aVar), new g(applicationContext, aVar), new f(applicationContext, aVar), new e(applicationContext, aVar)};
        this.f16479c = new Object();
    }

    public final boolean a(String str) {
        synchronized (this.f16479c) {
            for (v5.c<?> cVar : this.f16478b) {
                Object obj = cVar.f17003b;
                if (obj != null && cVar.c(obj) && cVar.f17002a.contains(str)) {
                    h.c().a(d, String.format("Work %s constrained by %s", str, cVar.getClass().getSimpleName()), new Throwable[0]);
                    return false;
                }
            }
            return true;
        }
    }

    public final void b(ArrayList arrayList) {
        synchronized (this.f16479c) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (a(str)) {
                    h.c().a(d, String.format("Constraints met for %s", str), new Throwable[0]);
                    arrayList2.add(str);
                }
            }
            c cVar = this.f16477a;
            if (cVar != null) {
                cVar.f(arrayList2);
            }
        }
    }

    public final void c(Collection collection) {
        synchronized (this.f16479c) {
            for (v5.c<?> cVar : this.f16478b) {
                if (cVar.d != null) {
                    cVar.d = null;
                    cVar.e(null, cVar.f17003b);
                }
            }
            for (v5.c<?> cVar2 : this.f16478b) {
                cVar2.d(collection);
            }
            for (v5.c<?> cVar3 : this.f16478b) {
                if (cVar3.d != this) {
                    cVar3.d = this;
                    cVar3.e(this, cVar3.f17003b);
                }
            }
        }
    }

    public final void d() {
        synchronized (this.f16479c) {
            for (v5.c<?> cVar : this.f16478b) {
                ArrayList arrayList = cVar.f17002a;
                if (!arrayList.isEmpty()) {
                    arrayList.clear();
                    cVar.f17004c.b(cVar);
                }
            }
        }
    }
}
