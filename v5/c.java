package v5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import y5.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> implements u5.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f17002a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f17003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w5.d<T> f17004c;
    public a d;

    public interface a {
    }

    public c(w5.d<T> dVar) {
        this.f17004c = dVar;
    }

    @Override // u5.a
    public final void a(T t) {
        this.f17003b = t;
        e(this.d, t);
    }

    public abstract boolean b(p pVar);

    public abstract boolean c(T t);

    public final void d(Collection collection) {
        this.f17002a.clear();
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            if (b(pVar)) {
                this.f17002a.add(pVar.f18894a);
            }
        }
        if (this.f17002a.isEmpty()) {
            this.f17004c.b(this);
        } else {
            w5.d<T> dVar = this.f17004c;
            synchronized (dVar.f17509c) {
                if (dVar.d.add(this)) {
                    if (dVar.d.size() == 1) {
                        dVar.f17510e = dVar.a();
                        p5.h.c().a(w5.d.f17506f, String.format("%s: initial state = %s", dVar.getClass().getSimpleName(), dVar.f17510e), new Throwable[0]);
                        dVar.d();
                    }
                    a(dVar.f17510e);
                }
            }
        }
        e(this.d, this.f17003b);
    }

    public final void e(a aVar, T t) {
        if (this.f17002a.isEmpty() || aVar == null) {
            return;
        }
        if (t != null && !c(t)) {
            ((u5.d) aVar).b(this.f17002a);
            return;
        }
        ArrayList arrayList = this.f17002a;
        u5.d dVar = (u5.d) aVar;
        synchronized (dVar.f16479c) {
            u5.c cVar = dVar.f16477a;
            if (cVar != null) {
                cVar.e(arrayList);
            }
        }
    }
}
