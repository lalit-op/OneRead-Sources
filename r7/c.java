package r7;

import a7.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f15763a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f15764b = new HashMap();

    public static class a<T, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f15765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<R> f15766b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final f<T, R> f15767c;

        public a(Class<T> cls, Class<R> cls2, f<T, R> fVar) {
            this.f15765a = cls;
            this.f15766b = cls2;
            this.f15767c = fVar;
        }
    }

    public final synchronized List<a<?, ?>> a(String str) {
        List<a<?, ?>> arrayList;
        if (!this.f15763a.contains(str)) {
            this.f15763a.add(str);
        }
        arrayList = (List) this.f15764b.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f15764b.put(str, arrayList);
        }
        return arrayList;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final synchronized ArrayList b(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f15763a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f15764b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if ((aVar.f15765a.isAssignableFrom((Class<?>) cls) && cls2.isAssignableFrom(aVar.f15766b)) && !arrayList.contains(aVar.f15766b)) {
                        arrayList.add(aVar.f15766b);
                    }
                }
            }
        }
        return arrayList;
    }
}
