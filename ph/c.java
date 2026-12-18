package ph;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends a {
    public static final c d = new c(1, 0);

    public c(int i10, int i11) {
        super(i10, i11, 1);
    }

    public final boolean a(int i10) {
        return this.f15372a <= i10 && i10 <= this.f15373b;
    }

    @Override // ph.a
    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (this.f15372a == cVar.f15372a) {
                    if (this.f15373b == cVar.f15373b) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // ph.a
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f15372a * 31) + this.f15373b;
    }

    @Override // ph.a
    public final boolean isEmpty() {
        return this.f15372a > this.f15373b;
    }

    @Override // ph.a
    public final String toString() {
        return this.f15372a + ".." + this.f15373b;
    }
}
