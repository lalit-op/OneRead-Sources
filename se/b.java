package se;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f16077b;

    public b(Set<d> set, c cVar) {
        this.f16076a = b(set);
        this.f16077b = cVar;
    }

    public static String b(Set<d> set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<d> it = set.iterator();
        while (it.hasNext()) {
            d next = it.next();
            sb2.append(next.a());
            sb2.append('/');
            sb2.append(next.b());
            if (it.hasNext()) {
                sb2.append(' ');
            }
        }
        return sb2.toString();
    }

    @Override // se.g
    public final String a() {
        Set setUnmodifiableSet;
        c cVar = this.f16077b;
        synchronized (cVar.f16079a) {
            setUnmodifiableSet = Collections.unmodifiableSet(cVar.f16079a);
        }
        boolean zIsEmpty = setUnmodifiableSet.isEmpty();
        String str = this.f16076a;
        if (zIsEmpty) {
            return str;
        }
        return str + ' ' + b(cVar.a());
    }
}
