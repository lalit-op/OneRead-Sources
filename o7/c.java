package o7;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f14992a = new ArrayList();

    public static final class a<Z, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<Z> f14993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<R> f14994b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b<Z, R> f14995c;

        public a(Class<Z> cls, Class<R> cls2, b<Z, R> bVar) {
            this.f14993a = cls;
            this.f14994b = cls2;
            this.f14995c = bVar;
        }
    }

    public final synchronized <Z, R> b<Z, R> a(Class<Z> cls, Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return a0.a.A0;
        }
        for (a aVar : this.f14992a) {
            if (aVar.f14993a.isAssignableFrom(cls) && cls2.isAssignableFrom(aVar.f14994b)) {
                return aVar.f14995c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final synchronized ArrayList b(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a aVar : this.f14992a) {
            if (aVar.f14993a.isAssignableFrom((Class<?>) cls) && cls2.isAssignableFrom(aVar.f14994b)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }
}
