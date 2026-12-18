package d7;

import d7.k;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f<K extends k, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a<K, V> f10224a = new a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f10225b = new HashMap();

    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f10226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f10227b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a<K, V> f10228c;
        public a<K, V> d;

        public a() {
            this(null);
        }

        public a(K k10) {
            this.d = this;
            this.f10228c = this;
            this.f10226a = k10;
        }
    }

    public final V a(K k10) {
        a aVar;
        HashMap map = this.f10225b;
        a aVar2 = (a) map.get(k10);
        if (aVar2 == null) {
            a aVar3 = new a(k10);
            map.put(k10, aVar3);
            aVar = aVar3;
        } else {
            k10.a();
            aVar = aVar2;
        }
        a<K, V> aVar4 = aVar.d;
        aVar4.f10228c = aVar.f10228c;
        aVar.f10228c.d = aVar4;
        a<K, V> aVar5 = this.f10224a;
        aVar.d = aVar5;
        a<K, V> aVar6 = aVar5.f10228c;
        aVar.f10228c = aVar6;
        aVar6.d = aVar;
        aVar.d.f10228c = aVar;
        ArrayList arrayList = aVar.f10227b;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return (V) aVar.f10227b.remove(size - 1);
        }
        return null;
    }

    public final void b(K k10, V v10) {
        HashMap map = this.f10225b;
        a aVar = (a) map.get(k10);
        if (aVar == null) {
            aVar = new a(k10);
            a<K, V> aVar2 = aVar.d;
            aVar2.f10228c = aVar.f10228c;
            aVar.f10228c.d = aVar2;
            a<K, V> aVar3 = this.f10224a;
            aVar.d = aVar3.d;
            aVar.f10228c = aVar3;
            aVar3.d = aVar;
            aVar.d.f10228c = aVar;
            map.put(k10, aVar);
        } else {
            k10.a();
        }
        if (aVar.f10227b == null) {
            aVar.f10227b = new ArrayList();
        }
        aVar.f10227b.add(v10);
    }

    public final V c() {
        a<K, V> aVar = this.f10224a;
        a aVar2 = aVar.d;
        while (true) {
            V v10 = null;
            if (aVar2.equals(aVar)) {
                return null;
            }
            ArrayList arrayList = aVar2.f10227b;
            int size = arrayList != null ? arrayList.size() : 0;
            if (size > 0) {
                v10 = (V) aVar2.f10227b.remove(size - 1);
            }
            if (v10 != null) {
                return v10;
            }
            a<K, V> aVar3 = aVar2.d;
            aVar3.f10228c = aVar2.f10228c;
            aVar2.f10228c.d = aVar3;
            HashMap map = this.f10225b;
            Object obj = aVar2.f10226a;
            map.remove(obj);
            ((k) obj).a();
            aVar2 = aVar2.d;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        a<K, V> aVar = this.f10224a;
        a aVar2 = aVar.f10228c;
        boolean z10 = false;
        while (!aVar2.equals(aVar)) {
            sb2.append('{');
            sb2.append(aVar2.f10226a);
            sb2.append(':');
            ArrayList arrayList = aVar2.f10227b;
            sb2.append(arrayList != null ? arrayList.size() : 0);
            sb2.append("}, ");
            aVar2 = aVar2.f10228c;
            z10 = true;
        }
        if (z10) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }
}
