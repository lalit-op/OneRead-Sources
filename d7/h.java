package d7;

import a.m;
import android.util.Log;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class h implements d7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f<a, Object> f10229a = new f<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f10230b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f10231c = new HashMap();
    public final HashMap d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10233f;

    public static final class a implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f10234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Class<?> f10236c;

        public a(b bVar) {
            this.f10234a = bVar;
        }

        @Override // d7.k
        public final void a() {
            this.f10234a.c(this);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f10235b == aVar.f10235b && this.f10236c == aVar.f10236c;
        }

        public final int hashCode() {
            int i10 = this.f10235b * 31;
            Class<?> cls = this.f10236c;
            return i10 + (cls != null ? cls.hashCode() : 0);
        }

        public final String toString() {
            return "Key{size=" + this.f10235b + "array=" + this.f10236c + '}';
        }
    }

    public static final class b extends i6.k {
        public b() {
            super(1);
        }

        @Override // i6.k
        public final k a() {
            return new a(this);
        }
    }

    public h(int i10) {
        this.f10232e = i10;
    }

    @Override // d7.b
    public final synchronized void a(int i10) {
        try {
            if (i10 >= 40) {
                b();
            } else if (i10 >= 20 || i10 == 15) {
                f(this.f10232e / 2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // d7.b
    public final synchronized void b() {
        f(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d7.b
    public final synchronized <T> T c(int i10, Class<T> cls) {
        a aVar;
        Integer numCeilingKey = i(cls).ceilingKey(Integer.valueOf(i10));
        boolean z10 = false;
        if (numCeilingKey != null) {
            int i11 = this.f10233f;
            if ((i11 == 0 || this.f10232e / i11 >= 2) || numCeilingKey.intValue() <= i10 * 8) {
                z10 = true;
            }
        }
        if (z10) {
            b bVar = this.f10230b;
            int iIntValue = numCeilingKey.intValue();
            aVar = (a) bVar.b();
            aVar.f10235b = iIntValue;
            aVar.f10236c = cls;
        } else {
            a aVar2 = (a) this.f10230b.b();
            aVar2.f10235b = i10;
            aVar2.f10236c = cls;
            aVar = aVar2;
        }
        return (T) h(aVar, cls);
    }

    @Override // d7.b
    public final synchronized Object d() {
        a aVar;
        aVar = (a) this.f10230b.b();
        aVar.f10235b = 8;
        aVar.f10236c = byte[].class;
        return h(aVar, byte[].class);
    }

    public final void e(int i10, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapI = i(cls);
        Integer num = navigableMapI.get(Integer.valueOf(i10));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i10 + ", this: " + this);
        }
        int iIntValue = num.intValue();
        Integer numValueOf = Integer.valueOf(i10);
        if (iIntValue == 1) {
            navigableMapI.remove(numValueOf);
        } else {
            navigableMapI.put(numValueOf, Integer.valueOf(num.intValue() - 1));
        }
    }

    public final void f(int i10) {
        while (this.f10233f > i10) {
            Object objC = this.f10229a.c();
            m.q(objC);
            d7.a aVarG = g(objC.getClass());
            this.f10233f -= aVarG.a() * aVarG.c(objC);
            e(aVarG.c(objC), objC.getClass());
            if (Log.isLoggable(aVarG.b(), 2)) {
                Log.v(aVarG.b(), "evicted: " + aVarG.c(objC));
            }
        }
    }

    public final <T> d7.a<T> g(Class<T> cls) {
        HashMap map = this.d;
        d7.a<T> eVar = (d7.a) map.get(cls);
        if (eVar == null) {
            if (cls.equals(int[].class)) {
                eVar = new g();
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: ".concat(cls.getSimpleName()));
                }
                eVar = new e();
            }
            map.put(cls, eVar);
        }
        return eVar;
    }

    public final <T> T h(a aVar, Class<T> cls) {
        d7.a<T> aVarG = g(cls);
        T t = (T) this.f10229a.a(aVar);
        if (t != null) {
            this.f10233f -= aVarG.a() * aVarG.c(t);
            e(aVarG.c(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(aVarG.b(), 2)) {
            Log.v(aVarG.b(), "Allocated " + aVar.f10235b + " bytes");
        }
        return aVarG.newArray(aVar.f10235b);
    }

    public final NavigableMap<Integer, Integer> i(Class<?> cls) {
        HashMap map = this.f10231c;
        NavigableMap<Integer, Integer> navigableMap = (NavigableMap) map.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(cls, treeMap);
        return treeMap;
    }

    @Override // d7.b
    public final synchronized <T> void put(T t) {
        Class<?> cls = t.getClass();
        d7.a<T> aVarG = g(cls);
        int iC = aVarG.c(t);
        int iA = aVarG.a() * iC;
        int iIntValue = 1;
        if (iA <= this.f10232e / 2) {
            a aVar = (a) this.f10230b.b();
            aVar.f10235b = iC;
            aVar.f10236c = cls;
            this.f10229a.b(aVar, t);
            NavigableMap<Integer, Integer> navigableMapI = i(cls);
            Integer num = navigableMapI.get(Integer.valueOf(aVar.f10235b));
            Integer numValueOf = Integer.valueOf(aVar.f10235b);
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapI.put(numValueOf, Integer.valueOf(iIntValue));
            this.f10233f += iA;
            f(this.f10232e);
        }
    }
}
