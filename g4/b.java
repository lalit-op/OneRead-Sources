package g4;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f11446e = new b(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11449c;
    public final int d;

    public b(int i10, int i11, int i12, int i13) {
        this.f11447a = i10;
        this.f11448b = i11;
        this.f11449c = i12;
        this.d = i13;
    }

    public static b a(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? f11446e : new b(i10, i11, i12, i13);
    }

    public static b b(Insets insets) {
        return a(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets c() {
        return Insets.of(this.f11447a, this.f11448b, this.f11449c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.d == bVar.d && this.f11447a == bVar.f11447a && this.f11449c == bVar.f11449c && this.f11448b == bVar.f11448b;
    }

    public final int hashCode() {
        return (((((this.f11447a * 31) + this.f11448b) * 31) + this.f11449c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.f11447a + ", top=" + this.f11448b + ", right=" + this.f11449c + ", bottom=" + this.d + '}';
    }
}
