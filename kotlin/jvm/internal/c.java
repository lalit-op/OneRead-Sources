package kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import lh.k;
import lh.l;
import lh.m;
import lh.n;
import lh.o;
import lh.p;
import lh.q;
import lh.r;
import lh.s;
import lh.t;
import lh.u;
import lh.v;
import lh.w;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements qh.c<Object>, b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<Class<? extends eh.a<?>>, Integer> f13512b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f13513a;

    static {
        Map mapY;
        List listN = fd.b.N(lh.a.class, l.class, p.class, q.class, r.class, s.class, t.class, u.class, v.class, w.class, lh.b.class, lh.c.class, lh.d.class, lh.e.class, lh.f.class, lh.g.class, lh.h.class, lh.i.class, lh.j.class, k.class, m.class, n.class, o.class);
        ArrayList<Pair> arrayList = new ArrayList(fh.c.Y(listN));
        int i10 = 0;
        for (Object obj : listN) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                fd.b.V();
                throw null;
            }
            arrayList.add(new Pair((Class) obj, Integer.valueOf(i10)));
            i10 = i11;
        }
        int size = arrayList.size();
        if (size == 0) {
            mapY = kotlin.collections.b.Y();
        } else if (size != 1) {
            mapY = new LinkedHashMap(fd.b.R(arrayList.size()));
            for (Pair pair : arrayList) {
                mapY.put(pair.component1(), pair.component2());
            }
        } else {
            Pair pair2 = (Pair) arrayList.get(0);
            f.f(pair2, "pair");
            mapY = Collections.singletonMap(pair2.getFirst(), pair2.getSecond());
            f.e(mapY, "singletonMap(pair.first, pair.second)");
        }
        f13512b = mapY;
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        f.e(collectionValues, "primitiveFqNames.values");
        for (String kotlinName : collectionValues) {
            StringBuilder sb2 = new StringBuilder("kotlin.jvm.internal.");
            f.e(kotlinName, "kotlinName");
            sb2.append(kotlin.text.j.o0(kotlinName, kotlinName));
            sb2.append("CompanionObject");
            Pair pair3 = new Pair(sb2.toString(), kotlinName.concat(".Companion"));
            map3.put(pair3.getFirst(), pair3.getSecond());
        }
        for (Map.Entry<Class<? extends eh.a<?>>, Integer> entry : f13512b.entrySet()) {
            Class<? extends eh.a<?>> key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            map3.put(key.getName(), "kotlin.Function" + iIntValue);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(fd.b.R(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            Object key2 = entry2.getKey();
            String str = (String) entry2.getValue();
            linkedHashMap.put(key2, kotlin.text.j.o0(str, str));
        }
    }

    public c(Class<?> jClass) {
        f.f(jClass, "jClass");
        this.f13513a = jClass;
    }

    @Override // kotlin.jvm.internal.b
    public final Class<?> a() {
        return this.f13513a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c) && f.a(rb.a.F(this), rb.a.F((qh.c) obj));
    }

    public final int hashCode() {
        return rb.a.F(this).hashCode();
    }

    public final String toString() {
        return this.f13513a.toString() + " (Kotlin reflection is not available)";
    }
}
