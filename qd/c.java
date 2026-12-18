package qd;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<r<? super T>> f15593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<m> f15594c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15595e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f<T> f15596f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Set<Class<?>> f15597g;

    public static class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f15598a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashSet f15599b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashSet f15600c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15601e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public f<T> f15602f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final HashSet f15603g;

        public a(Class cls, Class[] clsArr) {
            HashSet hashSet = new HashSet();
            this.f15599b = hashSet;
            this.f15600c = new HashSet();
            this.d = 0;
            this.f15601e = 0;
            this.f15603g = new HashSet();
            hashSet.add(r.a(cls));
            for (Class cls2 : clsArr) {
                if (cls2 == null) {
                    throw new NullPointerException("Null interface");
                }
                this.f15599b.add(r.a(cls2));
            }
        }

        public final void a(m mVar) {
            if (!(!this.f15599b.contains(mVar.f15622a))) {
                throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
            }
            this.f15600c.add(mVar);
        }

        public final c<T> b() {
            if (this.f15602f != null) {
                return new c<>(this.f15598a, new HashSet(this.f15599b), new HashSet(this.f15600c), this.d, this.f15601e, this.f15602f, this.f15603g);
            }
            throw new IllegalStateException("Missing required property: factory.");
        }

        public final void c() {
            if (!(this.d == 0)) {
                throw new IllegalStateException("Instantiation type has already been set.");
            }
            this.d = 2;
        }
    }

    public c(String str, Set<r<? super T>> set, Set<m> set2, int i10, int i11, f<T> fVar, Set<Class<?>> set3) {
        this.f15592a = str;
        this.f15593b = Collections.unmodifiableSet(set);
        this.f15594c = Collections.unmodifiableSet(set2);
        this.d = i10;
        this.f15595e = i11;
        this.f15596f = fVar;
        this.f15597g = Collections.unmodifiableSet(set3);
    }

    public static <T> a<T> a(Class<T> cls) {
        return new a<>(cls, new Class[0]);
    }

    @SafeVarargs
    public static <T> c<T> b(final T t, Class<T> cls, Class<? super T>... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(r.a(cls));
        for (Class<? super T> cls2 : clsArr) {
            if (cls2 == null) {
                throw new NullPointerException("Null interface");
            }
            hashSet.add(r.a(cls2));
        }
        return new c<>(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new f() { // from class: qd.b
            @Override // qd.f
            public final Object g(s sVar) {
                return t;
            }
        }, hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f15593b.toArray()) + ">{" + this.d + ", type=" + this.f15595e + ", deps=" + Arrays.toString(this.f15594c.toArray()) + "}";
    }
}
