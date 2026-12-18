package qd;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import com.google.firebase.components.MissingDependencyException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements d, fe.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f15611g = new i(0);
    public final n d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f15616f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f15612a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f15613b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f15614c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference<Boolean> f15615e = new AtomicReference<>();

    public k(Executor executor, ArrayList arrayList, ArrayList arrayList2, g gVar) {
        n nVar = new n(executor);
        this.d = nVar;
        this.f15616f = gVar;
        ArrayList<c> arrayList3 = new ArrayList();
        int i10 = 0;
        arrayList3.add(c.b(nVar, n.class, ke.d.class, ke.c.class));
        arrayList3.add(c.b(this, fe.a.class, new Class[0]));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar != null) {
                arrayList3.add(cVar);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(it2.next());
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((me.b) it3.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(this.f15616f.a(componentRegistrar));
                        it3.remove();
                    }
                } catch (InvalidRegistrarException e4) {
                    it3.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e4);
                }
            }
            if (this.f15612a.isEmpty()) {
                l.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.f15612a.keySet());
                arrayList6.addAll(arrayList3);
                l.a(arrayList6);
            }
            for (c cVar2 : arrayList3) {
                this.f15612a.put(cVar2, new o(new h(i10, this, cVar2)));
            }
            arrayList5.addAll(i(arrayList3));
            arrayList5.addAll(j());
            h();
        }
        Iterator it4 = arrayList5.iterator();
        while (it4.hasNext()) {
            ((Runnable) it4.next()).run();
        }
        Boolean bool = this.f15615e.get();
        if (bool != null) {
            g(this.f15612a, bool.booleanValue());
        }
    }

    @Override // qd.d
    public final Object a(Class cls) {
        return b(r.a(cls));
    }

    @Override // qd.d
    public final Object b(r rVar) {
        me.b bVarE = e(rVar);
        if (bVarE == null) {
            return null;
        }
        return bVarE.get();
    }

    @Override // qd.d
    public final <T> me.a<T> c(r<T> rVar) {
        me.b<T> bVarE = e(rVar);
        if (bVarE == null) {
            return new q(q.f15633c, q.d);
        }
        return bVarE instanceof q ? (q) bVarE : new q(null, bVarE);
    }

    @Override // qd.d
    public final me.b d(Class cls) {
        return e(r.a(cls));
    }

    @Override // qd.d
    public final synchronized <T> me.b<T> e(r<T> rVar) {
        try {
            if (rVar == null) {
                throw new NullPointerException("Null interface requested.");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (me.b) this.f15613b.get(rVar);
    }

    @Override // qd.d
    public final Set f(r rVar) {
        return (Set) k(rVar).get();
    }

    public final void g(Map<c<?>, me.b<?>> map, boolean z10) {
        ArrayDeque arrayDeque;
        for (Map.Entry<c<?>, me.b<?>> entry : map.entrySet()) {
            c<?> key = entry.getKey();
            me.b<?> value = entry.getValue();
            int i10 = key.d;
            if (!(i10 == 1)) {
                if (!(i10 == 2) || !z10) {
                }
            }
            value.get();
        }
        n nVar = this.d;
        synchronized (nVar) {
            try {
                arrayDeque = nVar.f15626b;
                if (arrayDeque != null) {
                    nVar.f15626b = null;
                } else {
                    arrayDeque = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                nVar.c((ke.a) it.next());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x006e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x001c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x001c A[SYNTHETIC] */
    public final void h() {
        HashMap map;
        int i10;
        boolean z10;
        Object qVar;
        for (c cVar : this.f15612a.keySet()) {
            for (m mVar : cVar.f15594c) {
                boolean z11 = mVar.f15623b == 2;
                r<?> rVar = mVar.f15622a;
                if (z11) {
                    map = this.f15614c;
                    if (map.containsKey(rVar)) {
                        map = this.f15613b;
                        if (map.containsKey(rVar)) {
                            continue;
                        } else {
                            i10 = mVar.f15623b;
                            if (i10 == 1) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (!z10) {
                                throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", cVar, rVar));
                            }
                            if (!(i10 == 2)) {
                                qVar = new q(q.f15633c, q.d);
                            }
                        }
                    } else {
                        qVar = new p(Collections.emptySet());
                    }
                    map.put(rVar, qVar);
                } else {
                    map = this.f15613b;
                    if (map.containsKey(rVar)) {
                        continue;
                    } else {
                        i10 = mVar.f15623b;
                        if (i10 == 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (!z10) {
                            throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", cVar, rVar));
                        }
                        if (!(i10 == 2)) {
                            qVar = new q(q.f15633c, q.d);
                            map.put(rVar, qVar);
                        }
                    }
                }
            }
        }
    }

    public final ArrayList i(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.f15595e == 0) {
                me.b bVar = (me.b) this.f15612a.get(cVar);
                Iterator it2 = cVar.f15593b.iterator();
                while (it2.hasNext()) {
                    r rVar = (r) it2.next();
                    HashMap map = this.f15613b;
                    if (map.containsKey(rVar)) {
                        arrayList2.add(new com.drojian.pdfedit.relation.ui.base.a(5, (q) ((me.b) map.get(rVar)), bVar));
                    } else {
                        map.put(rVar, bVar);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList j() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f15612a.entrySet()) {
            c cVar = (c) entry.getKey();
            if (!(cVar.f15595e == 0)) {
                me.b bVar = (me.b) entry.getValue();
                Iterator it = cVar.f15593b.iterator();
                while (it.hasNext()) {
                    r rVar = (r) it.next();
                    if (!map.containsKey(rVar)) {
                        map.put(rVar, new HashSet());
                    }
                    ((Set) map.get(rVar)).add(bVar);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            Object key = entry2.getKey();
            HashMap map2 = this.f15614c;
            if (map2.containsKey(key)) {
                p pVar = (p) map2.get(entry2.getKey());
                Iterator it2 = ((Set) entry2.getValue()).iterator();
                while (it2.hasNext()) {
                    arrayList.add(new alldocumentreader.office.viewer.filereader.main.a(9, pVar, (me.b) it2.next()));
                }
            } else {
                map2.put((r) entry2.getKey(), new p((Set) ((Collection) entry2.getValue())));
            }
        }
        return arrayList;
    }

    public final synchronized <T> me.b<Set<T>> k(r<T> rVar) {
        p pVar = (p) this.f15614c.get(rVar);
        if (pVar != null) {
            return pVar;
        }
        return f15611g;
    }
}
