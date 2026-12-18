package ph;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class a implements Iterable<Integer>, mh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15374c;

    public a(int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i12 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f15372a = i10;
        if (i12 > 0) {
            if (i10 < i11) {
                int i13 = i11 % i12;
                int i14 = i10 % i12;
                int i15 = ((i13 < 0 ? i13 + i12 : i13) - (i14 < 0 ? i14 + i12 : i14)) % i12;
                i11 -= i15 < 0 ? i15 + i12 : i15;
            }
        } else {
            if (i12 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i10 > i11) {
                int i16 = -i12;
                int i17 = i10 % i16;
                int i18 = i11 % i16;
                int i19 = ((i17 < 0 ? i17 + i16 : i17) - (i18 < 0 ? i18 + i16 : i18)) % i16;
                i11 += i19 < 0 ? i19 + i16 : i19;
            }
        }
        this.f15373b = i11;
        this.f15374c = i12;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            if (!isEmpty() || !((a) obj).isEmpty()) {
                a aVar = (a) obj;
                if (this.f15372a != aVar.f15372a || this.f15373b != aVar.f15373b || this.f15374c != aVar.f15374c) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f15372a * 31) + this.f15373b) * 31) + this.f15374c;
    }

    public boolean isEmpty() {
        int i10 = this.f15374c;
        int i11 = this.f15373b;
        int i12 = this.f15372a;
        if (i10 > 0) {
            if (i12 > i11) {
                return true;
            }
        } else if (i12 < i11) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator<Integer> iterator() {
        return new b(this.f15372a, this.f15373b, this.f15374c);
    }

    public String toString() {
        StringBuilder sb2;
        int i10 = this.f15373b;
        int i11 = this.f15372a;
        int i12 = this.f15374c;
        if (i12 > 0) {
            sb2 = new StringBuilder();
            sb2.append(i11);
            sb2.append("..");
            sb2.append(i10);
            sb2.append(" step ");
            sb2.append(i12);
        } else {
            sb2 = new StringBuilder();
            sb2.append(i11);
            sb2.append(" downTo ");
            sb2.append(i10);
            sb2.append(" step ");
            sb2.append(-i12);
        }
        return sb2.toString();
    }
}
