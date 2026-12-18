package te;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<String> f16307a;

    public a(HashSet hashSet) {
        this.f16307a = hashSet;
    }

    @Override // te.b
    public final Set<String> a() {
        return this.f16307a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            return this.f16307a.equals(((b) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f16307a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "ConfigUpdate{updatedKeys=" + this.f16307a + "}";
    }
}
