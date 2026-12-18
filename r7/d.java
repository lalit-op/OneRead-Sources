package r7;

import a7.g;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f15768a = new ArrayList();

    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f15769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g<T> f15770b;

        public a(Class<T> cls, g<T> gVar) {
            this.f15769a = cls;
            this.f15770b = gVar;
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final synchronized <Z> g<Z> a(Class<Z> cls) {
        int size = this.f15768a.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) this.f15768a.get(i10);
            if (aVar.f15769a.isAssignableFrom((Class<?>) cls)) {
                return aVar.f15770b;
            }
        }
        return null;
    }
}
