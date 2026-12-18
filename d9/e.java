package d9;

import java.util.Arrays;
import ka.q;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f10319b;

    public /* synthetic */ e() {
        this.f10319b = new long[32];
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(int i10) {
        this();
        if (i10 != 2) {
            this.f10319b = new q(8);
        }
    }

    public /* synthetic */ e(String str, int i10) {
        this.f10319b = str;
        this.f10318a = i10;
    }

    public final void a(long j10) {
        int i10 = this.f10318a;
        Object obj = this.f10319b;
        if (i10 == ((long[]) obj).length) {
            this.f10319b = Arrays.copyOf((long[]) obj, i10 * 2);
        }
        long[] jArr = (long[]) this.f10319b;
        int i11 = this.f10318a;
        this.f10318a = i11 + 1;
        jArr[i11] = j10;
    }

    public final long b(int i10) {
        if (i10 >= 0 && i10 < this.f10318a) {
            return ((long[]) this.f10319b)[i10];
        }
        int i11 = this.f10318a;
        StringBuilder sb2 = new StringBuilder(46);
        sb2.append("Invalid index ");
        sb2.append(i10);
        sb2.append(", size is ");
        sb2.append(i11);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    public final long c(y8.e eVar) {
        int i10 = 0;
        eVar.e(((q) this.f10319b).f13436a, 0, 1, false);
        int i11 = ((q) this.f10319b).f13436a[0] & 255;
        if (i11 == 0) {
            return Long.MIN_VALUE;
        }
        int i12 = 128;
        int i13 = 0;
        while ((i11 & i12) == 0) {
            i12 >>= 1;
            i13++;
        }
        int i14 = i11 & (~i12);
        eVar.e(((q) this.f10319b).f13436a, 1, i13, false);
        while (i10 < i13) {
            i10++;
            i14 = (((q) this.f10319b).f13436a[i10] & 255) + (i14 << 8);
        }
        this.f10318a = i13 + 1 + this.f10318a;
        return i14;
    }
}
