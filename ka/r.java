package ka;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f13439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13441c;
    public int d = 0;

    public r(byte[] bArr, int i10, int i11) {
        this.f13439a = bArr;
        this.f13441c = i10;
        this.f13440b = i11;
        a();
    }

    public final void a() {
        int i10;
        int i11 = this.f13441c;
        a.e(i11 >= 0 && (i11 < (i10 = this.f13440b) || (i11 == i10 && this.d == 0)));
    }

    public final boolean b(int i10) {
        int i11 = this.f13441c;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        int i14 = (this.d + i10) - (i12 * 8);
        if (i14 > 7) {
            i13++;
            i14 -= 8;
        }
        while (true) {
            i11++;
            if (i11 > i13 || i13 >= this.f13440b) {
                break;
            }
            if (h(i11)) {
                i13++;
                i11 += 2;
            }
        }
        int i15 = this.f13440b;
        if (i13 >= i15) {
            return i13 == i15 && i14 == 0;
        }
        return true;
    }

    public final boolean c() {
        int i10 = this.f13441c;
        int i11 = this.d;
        int i12 = 0;
        while (this.f13441c < this.f13440b && !d()) {
            i12++;
        }
        boolean z10 = this.f13441c == this.f13440b;
        this.f13441c = i10;
        this.d = i11;
        return !z10 && b((i12 * 2) + 1);
    }

    public final boolean d() {
        boolean z10 = (this.f13439a[this.f13441c] & (128 >> this.d)) != 0;
        i();
        return z10;
    }

    public final int e(int i10) {
        int i11;
        this.d += i10;
        int i12 = 0;
        while (true) {
            i11 = this.d;
            int i13 = 2;
            if (i11 <= 8) {
                break;
            }
            int i14 = i11 - 8;
            this.d = i14;
            byte[] bArr = this.f13439a;
            int i15 = this.f13441c;
            i12 |= (bArr[i15] & 255) << i14;
            if (!h(i15 + 1)) {
                i13 = 1;
            }
            this.f13441c = i15 + i13;
        }
        byte[] bArr2 = this.f13439a;
        int i16 = this.f13441c;
        int i17 = ((-1) >>> (32 - i10)) & (i12 | ((bArr2[i16] & 255) >> (8 - i11)));
        if (i11 == 8) {
            this.d = 0;
            this.f13441c = i16 + (h(i16 + 1) ? 2 : 1);
        }
        a();
        return i17;
    }

    public final int f() {
        int i10 = 0;
        while (!d()) {
            i10++;
        }
        return ((1 << i10) - 1) + (i10 > 0 ? e(i10) : 0);
    }

    public final int g() {
        int iF = f();
        return ((iF + 1) / 2) * (iF % 2 == 0 ? -1 : 1);
    }

    public final boolean h(int i10) {
        if (2 <= i10 && i10 < this.f13440b) {
            byte[] bArr = this.f13439a;
            if (bArr[i10] == 3 && bArr[i10 - 2] == 0 && bArr[i10 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        int i10 = this.d + 1;
        this.d = i10;
        if (i10 == 8) {
            this.d = 0;
            int i11 = this.f13441c;
            this.f13441c = i11 + (h(i11 + 1) ? 2 : 1);
        }
        a();
    }

    public final void j(int i10) {
        int i11 = this.f13441c;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        this.f13441c = i13;
        int i14 = (i10 - (i12 * 8)) + this.d;
        this.d = i14;
        if (i14 > 7) {
            this.f13441c = i13 + 1;
            this.d = i14 - 8;
        }
        while (true) {
            i11++;
            if (i11 > this.f13441c) {
                a();
                return;
            } else if (h(i11)) {
                this.f13441c++;
                i11 += 2;
            }
        }
    }
}
