package ka;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class v<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f13449a = new long[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V[] f13450b = (V[]) new Object[10];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13451c;
    public int d;

    public final synchronized void a(long j10, V v10) {
        int i10 = this.d;
        if (i10 > 0) {
            if (j10 <= this.f13449a[((this.f13451c + i10) - 1) % this.f13450b.length]) {
                b();
            }
        }
        c();
        int i11 = this.f13451c;
        int i12 = this.d;
        V[] vArr = this.f13450b;
        int length = (i11 + i12) % vArr.length;
        this.f13449a[length] = j10;
        vArr[length] = v10;
        this.d = i12 + 1;
    }

    public final synchronized void b() {
        this.f13451c = 0;
        this.d = 0;
        Arrays.fill(this.f13450b, (Object) null);
    }

    public final void c() {
        int length = this.f13450b.length;
        if (this.d < length) {
            return;
        }
        int i10 = length * 2;
        long[] jArr = new long[i10];
        V[] vArr = (V[]) new Object[i10];
        int i11 = this.f13451c;
        int i12 = length - i11;
        System.arraycopy(this.f13449a, i11, jArr, 0, i12);
        System.arraycopy(this.f13450b, this.f13451c, vArr, 0, i12);
        int i13 = this.f13451c;
        if (i13 > 0) {
            System.arraycopy(this.f13449a, 0, jArr, i12, i13);
            System.arraycopy(this.f13450b, 0, vArr, i12, this.f13451c);
        }
        this.f13449a = jArr;
        this.f13450b = vArr;
        this.f13451c = 0;
    }

    public final V d(long j10, boolean z10) {
        V vF = null;
        long j11 = Long.MAX_VALUE;
        while (this.d > 0) {
            long j12 = j10 - this.f13449a[this.f13451c];
            if (j12 < 0 && (z10 || (-j12) >= j11)) {
                break;
            }
            vF = f();
            j11 = j12;
        }
        return vF;
    }

    public final synchronized V e(long j10) {
        return d(j10, true);
    }

    public final V f() {
        a.e(this.d > 0);
        V[] vArr = this.f13450b;
        int i10 = this.f13451c;
        V v10 = vArr[i10];
        vArr[i10] = null;
        this.f13451c = (i10 + 1) % vArr.length;
        this.d--;
        return v10;
    }
}
