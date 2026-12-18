package og;

import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15090c;

    public b(int i10, int i11, String floorName) {
        f.f(floorName, "floorName");
        this.f15088a = i10;
        this.f15089b = i11;
        this.f15090c = floorName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f15088a == bVar.f15088a && this.f15089b == bVar.f15089b && f.a(this.f15090c, bVar.f15090c);
    }

    public final int hashCode() {
        return this.f15090c.hashCode() + (((this.f15088a * 31) + this.f15089b) * 31);
    }

    public final String toString() {
        return "ADOrder(index=" + this.f15088a + ", totalFloors=" + this.f15089b + ", floorName=" + this.f15090c + ')';
    }
}
