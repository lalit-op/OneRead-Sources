package ge;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, Object> f11638b;

    public b(String str, Map<Class<?>, Object> map) {
        this.f11637a = str;
        this.f11638b = map;
    }

    public static b a(String str) {
        return new b(str, Collections.emptyMap());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f11637a.equals(bVar.f11637a) && this.f11638b.equals(bVar.f11638b);
    }

    public final int hashCode() {
        return this.f11638b.hashCode() + (this.f11637a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f11637a + ", properties=" + this.f11638b.values() + "}";
    }
}
