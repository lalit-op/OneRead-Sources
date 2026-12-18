package i0;

import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12262b = false;

    public b(String str) {
        this.f12261a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f.a(this.f12261a, bVar.f12261a) && this.f12262b == bVar.f12262b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        int iHashCode = this.f12261a.hashCode() * 31;
        boolean z10 = this.f12262b;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        return iHashCode + r3;
    }

    public final String toString() {
        return "ReasonType(content=" + this.f12261a + ", selected=" + this.f12262b + ')';
    }
}
