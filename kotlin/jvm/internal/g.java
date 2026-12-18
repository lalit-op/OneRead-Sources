package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f13514a;

    public g(Class jClass) {
        f.f(jClass, "jClass");
        this.f13514a = jClass;
    }

    @Override // kotlin.jvm.internal.b
    public final Class<?> a() {
        return this.f13514a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            if (f.a(this.f13514a, ((g) obj).f13514a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f13514a.hashCode();
    }

    public final String toString() {
        return this.f13514a.toString() + " (Kotlin reflection is not available)";
    }
}
