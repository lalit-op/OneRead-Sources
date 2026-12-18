package qd;

import com.google.firebase.components.DependencyCycleException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c<?> f15617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashSet f15618b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashSet f15619c = new HashSet();

        public a(c<?> cVar) {
            this.f15617a = cVar;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r<?> f15620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f15621b;

        public b() {
            throw null;
        }

        public b(r rVar, boolean z10) {
            this.f15620a = rVar;
            this.f15621b = z10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.f15620a.equals(this.f15620a) && bVar.f15621b == this.f15621b;
        }

        public final int hashCode() {
            return ((this.f15620a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f15621b).hashCode();
        }
    }

    public static void a(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i10 = 0;
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (a aVar : (Set) it2.next()) {
                        for (m mVar : aVar.f15617a.f15594c) {
                            if (mVar.f15624c == 0) {
                                Set<a> set = (Set) map.get(new b(mVar.f15622a, mVar.f15623b == 2));
                                if (set != null) {
                                    for (a aVar2 : set) {
                                        aVar.f15618b.add(aVar2);
                                        aVar2.f15619c.add(aVar);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet<a> hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                HashSet hashSet2 = new HashSet();
                for (a aVar3 : hashSet) {
                    if (aVar3.f15619c.isEmpty()) {
                        hashSet2.add(aVar3);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    a aVar4 = (a) hashSet2.iterator().next();
                    hashSet2.remove(aVar4);
                    i10++;
                    for (a aVar5 : aVar4.f15618b) {
                        aVar5.f15619c.remove(aVar4);
                        if (aVar5.f15619c.isEmpty()) {
                            hashSet2.add(aVar5);
                        }
                    }
                }
                if (i10 == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (a aVar6 : hashSet) {
                    if (!aVar6.f15619c.isEmpty() && !aVar6.f15618b.isEmpty()) {
                        arrayList2.add(aVar6.f15617a);
                    }
                }
                throw new DependencyCycleException(arrayList2);
            }
            c cVar = (c) it.next();
            a aVar7 = new a(cVar);
            Iterator it4 = cVar.f15593b.iterator();
            while (it4.hasNext()) {
                r rVar = (r) it4.next();
                boolean z10 = !(cVar.f15595e == 0);
                b bVar = new b(rVar, z10);
                if (!map.containsKey(bVar)) {
                    map.put(bVar, new HashSet());
                }
                Set set2 = (Set) map.get(bVar);
                if (!set2.isEmpty() && !z10) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", rVar));
                }
                set2.add(aVar7);
            }
        }
    }
}
