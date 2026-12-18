package qd;

import alldocumentreader.office.viewer.filereader.viewer.pdf.h0;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements ke.d, ke.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f15625a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayDeque f15626b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f15627c;

    public n(Executor executor) {
        this.f15627c = executor;
    }

    @Override // ke.d
    public final synchronized void a() {
        jd.d dVar = new Executor() { // from class: jd.d
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                runnable.run();
            }
        };
        jd.e eVar = new ke.b() { // from class: jd.e
            @Override // ke.b
            public final void a(ke.a aVar) {
                aVar.getClass();
                throw null;
            }
        };
        synchronized (this) {
            if (!this.f15625a.containsKey(fd.b.class)) {
                this.f15625a.put(fd.b.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f15625a.get(fd.b.class)).put(eVar, dVar);
        }
    }

    public final synchronized Set<Map.Entry<ke.b<Object>, Executor>> b(ke.a<?> aVar) {
        Map map;
        HashMap map2 = this.f15625a;
        aVar.getClass();
        map = (Map) map2.get(null);
        return map == null ? Collections.emptySet() : map.entrySet();
    }

    public final void c(ke.a<?> aVar) {
        aVar.getClass();
        synchronized (this) {
            ArrayDeque arrayDeque = this.f15626b;
            if (arrayDeque != null) {
                arrayDeque.add(aVar);
                return;
            }
            for (Map.Entry<ke.b<Object>, Executor> entry : b(aVar)) {
                entry.getValue().execute(new h0(6, entry, aVar));
            }
        }
    }
}
