package qd;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes2.dex */
public final class r<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<? extends Annotation> f15636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class<T> f15637b;

    public @interface a {
    }

    public r(Class<? extends Annotation> cls, Class<T> cls2) {
        this.f15636a = cls;
        this.f15637b = cls2;
    }

    public static <T> r<T> a(Class<T> cls) {
        return new r<>(a.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        r rVar = (r) obj;
        if (this.f15637b.equals(rVar.f15637b)) {
            return this.f15636a.equals(rVar.f15636a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f15636a.hashCode() + (this.f15637b.hashCode() * 31);
    }

    public final String toString() {
        Class<T> cls = this.f15637b;
        Class<? extends Annotation> cls2 = this.f15636a;
        if (cls2 == a.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
