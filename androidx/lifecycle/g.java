package androidx.lifecycle;

import android.annotation.SuppressLint;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g extends Lifecycle {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference<f> f3875c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o3.a<e, a> f3873a = new o3.a<>();
    public int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3876e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3877f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<Lifecycle.State> f3878g = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Lifecycle.State f3874b = Lifecycle.State.INITIALIZED;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3879h = true;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Lifecycle.State f3880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f3881b;

        public a(e eVar, Lifecycle.State state) {
            d reflectiveGenericLifecycleObserver;
            HashMap map = j.f3883a;
            boolean z10 = eVar instanceof d;
            boolean z11 = eVar instanceof b;
            if (z10 && z11) {
                reflectiveGenericLifecycleObserver = new FullLifecycleObserverAdapter((b) eVar, (d) eVar);
            } else if (z11) {
                reflectiveGenericLifecycleObserver = new FullLifecycleObserverAdapter((b) eVar, null);
            } else if (z10) {
                reflectiveGenericLifecycleObserver = (d) eVar;
            } else {
                Class<?> cls = eVar.getClass();
                if (j.c(cls) == 2) {
                    List list = (List) j.f3884b.get(cls);
                    if (list.size() == 1) {
                        reflectiveGenericLifecycleObserver = new SingleGeneratedAdapterObserver(j.a((Constructor) list.get(0), eVar));
                    } else {
                        c[] cVarArr = new c[list.size()];
                        for (int i10 = 0; i10 < list.size(); i10++) {
                            cVarArr[i10] = j.a((Constructor) list.get(i10), eVar);
                        }
                        reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(cVarArr);
                    }
                } else {
                    reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(eVar);
                }
            }
            this.f3881b = reflectiveGenericLifecycleObserver;
            this.f3880a = state;
        }

        public final void a(f fVar, Lifecycle.Event event) {
            Lifecycle.State targetState = event.getTargetState();
            Lifecycle.State state = this.f3880a;
            if (targetState != null && targetState.compareTo(state) < 0) {
                state = targetState;
            }
            this.f3880a = state;
            this.f3881b.a(fVar, event);
            this.f3880a = targetState;
        }
    }

    public g(f fVar) {
        this.f3875c = new WeakReference<>(fVar);
    }

    @Override // androidx.lifecycle.Lifecycle
    public final void a(e eVar) {
        f fVar;
        d("addObserver");
        Lifecycle.State state = this.f3874b;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        a aVar = new a(eVar, state2);
        o3.a<e, a> aVar2 = this.f3873a;
        if (aVar2.c(eVar, aVar) == null && (fVar = this.f3875c.get()) != null) {
            boolean z10 = this.d != 0 || this.f3876e;
            Lifecycle.State stateC = c(eVar);
            this.d++;
            while (aVar.f3880a.compareTo(stateC) < 0 && aVar2.f14953e.containsKey(eVar)) {
                Lifecycle.State state3 = aVar.f3880a;
                ArrayList<Lifecycle.State> arrayList = this.f3878g;
                arrayList.add(state3);
                Lifecycle.Event eventUpFrom = Lifecycle.Event.upFrom(aVar.f3880a);
                if (eventUpFrom == null) {
                    throw new IllegalStateException("no event up from " + aVar.f3880a);
                }
                aVar.a(fVar, eventUpFrom);
                arrayList.remove(arrayList.size() - 1);
                stateC = c(eVar);
            }
            if (!z10) {
                g();
            }
            this.d--;
        }
    }

    @Override // androidx.lifecycle.Lifecycle
    public final void b(e eVar) {
        d("removeObserver");
        this.f3873a.b(eVar);
    }

    public final Lifecycle.State c(e eVar) {
        o3.a<e, a> aVar = this.f3873a;
        o3.b.c<e, a> cVar = aVar.f14953e.containsKey(eVar) ? aVar.f14953e.get(eVar).d : null;
        Lifecycle.State state = cVar != null ? cVar.f14958b.f3880a : null;
        ArrayList<Lifecycle.State> arrayList = this.f3878g;
        Lifecycle.State state2 = arrayList.isEmpty() ? null : arrayList.get(arrayList.size() - 1);
        Lifecycle.State state3 = this.f3874b;
        if (state == null || state.compareTo(state3) >= 0) {
            state = state3;
        }
        return (state2 == null || state2.compareTo(state) >= 0) ? state : state2;
    }

    @SuppressLint({"RestrictedApi"})
    public final void d(String str) {
        if (this.f3879h && !n3.a.H().I()) {
            throw new IllegalStateException(androidx.appcompat.widget.wps.fc.codec.a.i("Method ", str, " must be called on the main thread"));
        }
    }

    public final void e(Lifecycle.Event event) {
        d("handleLifecycleEvent");
        f(event.getTargetState());
    }

    public final void f(Lifecycle.State state) {
        if (this.f3874b == state) {
            return;
        }
        this.f3874b = state;
        if (this.f3876e || this.d != 0) {
            this.f3877f = true;
            return;
        }
        this.f3876e = true;
        g();
        this.f3876e = false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void g() {
        boolean z10;
        f fVar = this.f3875c.get();
        if (fVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            o3.a<e, a> aVar = this.f3873a;
            if (aVar.d == 0) {
                z10 = true;
            } else {
                Lifecycle.State state = aVar.f14954a.f14958b.f3880a;
                Lifecycle.State state2 = aVar.f14955b.f14958b.f3880a;
                if (state == state2 && this.f3874b == state2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            this.f3877f = false;
            if (z10) {
                return;
            }
            int iCompareTo = this.f3874b.compareTo(aVar.f14954a.f14958b.f3880a);
            ArrayList<Lifecycle.State> arrayList = this.f3878g;
            HashMap<e, o3.b.c<e, a>> map = aVar.f14953e;
            WeakHashMap<o3.b.f<K, V>, Boolean> weakHashMap = aVar.f14956c;
            if (iCompareTo < 0) {
                o3.b.C0172b c0172b = new o3.b.C0172b(aVar.f14955b, aVar.f14954a);
                weakHashMap.put(c0172b, Boolean.FALSE);
                while (c0172b.hasNext() && !this.f3877f) {
                    Map.Entry entry = (Map.Entry) c0172b.next();
                    a aVar2 = (a) entry.getValue();
                    while (aVar2.f3880a.compareTo(this.f3874b) > 0 && !this.f3877f && map.containsKey(entry.getKey())) {
                        Lifecycle.Event eventDownFrom = Lifecycle.Event.downFrom(aVar2.f3880a);
                        if (eventDownFrom == null) {
                            throw new IllegalStateException("no event down from " + aVar2.f3880a);
                        }
                        arrayList.add(eventDownFrom.getTargetState());
                        aVar2.a(fVar, eventDownFrom);
                        arrayList.remove(arrayList.size() - 1);
                    }
                }
            }
            o3.b.c<e, a> cVar = aVar.f14955b;
            if (!this.f3877f && cVar != null && this.f3874b.compareTo(cVar.f14958b.f3880a) > 0) {
                o3.b.d dVar = new o3.b.d();
                weakHashMap.put(dVar, Boolean.FALSE);
                while (dVar.hasNext() && !this.f3877f) {
                    Map.Entry entry2 = (Map.Entry) dVar.next();
                    a aVar3 = (a) entry2.getValue();
                    while (aVar3.f3880a.compareTo(this.f3874b) < 0 && !this.f3877f && map.containsKey(entry2.getKey())) {
                        arrayList.add(aVar3.f3880a);
                        Lifecycle.Event eventUpFrom = Lifecycle.Event.upFrom(aVar3.f3880a);
                        if (eventUpFrom == null) {
                            throw new IllegalStateException("no event up from " + aVar3.f3880a);
                        }
                        aVar3.a(fVar, eventUpFrom);
                        arrayList.remove(arrayList.size() - 1);
                    }
                }
            }
        }
    }
}
