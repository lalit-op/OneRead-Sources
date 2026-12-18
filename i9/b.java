package i9;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f12455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12456c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12457e;

    public /* synthetic */ b() {
        this.f12454a = 1;
        this.f12455b = z.f13460f;
    }

    public /* synthetic */ b(int i10, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f12454a = i11;
        this.f12456c = i12;
        this.d = i13;
        this.f12457e = i14;
        this.f12455b = bArr;
    }

    public void a() {
        int i10;
        int i11;
        boolean z10 = false;
        switch (this.f12454a) {
            case 0:
                int i12 = this.d;
                if (i12 >= 0 && (i12 < (i11 = this.f12456c) || (i12 == i11 && this.f12457e == 0))) {
                    z10 = true;
                }
                ka.a.e(z10);
                break;
            default:
                int i13 = this.f12456c;
                if (i13 >= 0 && (i13 < (i10 = this.f12457e) || (i13 == i10 && this.d == 0))) {
                    z10 = true;
                }
                ka.a.e(z10);
                break;
        }
    }

    public int b() {
        return ((this.f12457e - this.f12456c) * 8) - this.d;
    }

    public void c() {
        if (this.d == 0) {
            return;
        }
        this.d = 0;
        this.f12456c++;
        a();
    }

    public int d() {
        ka.a.e(this.d == 0);
        return this.f12456c;
    }

    public int e() {
        int i10;
        int i11;
        switch (this.f12454a) {
            case 0:
                i10 = this.d * 8;
                i11 = this.f12457e;
                break;
            default:
                i10 = this.f12456c * 8;
                i11 = this.d;
                break;
        }
        return i10 + i11;
    }

    public boolean f() {
        boolean z10;
        switch (this.f12454a) {
            case 0:
                z10 = (((this.f12455b[this.d] & 255) >> this.f12457e) & 1) == 1;
                m(1);
                break;
            default:
                z10 = (this.f12455b[this.f12456c] & (128 >> this.d)) != 0;
                l();
                break;
        }
        return z10;
    }

    public int g(int i10) {
        switch (this.f12454a) {
            case 0:
                int i11 = this.d;
                int iMin = Math.min(i10, 8 - this.f12457e);
                int i12 = i11 + 1;
                int i13 = ((this.f12455b[i11] & 255) >> this.f12457e) & (FunctionEval.FunctionID.EXTERNAL_FUNC >> (8 - iMin));
                while (iMin < i10) {
                    i13 |= (this.f12455b[i12] & 255) << iMin;
                    iMin += 8;
                    i12++;
                }
                int i14 = i13 & ((-1) >>> (32 - i10));
                m(i10);
                return i14;
            default:
                if (i10 == 0) {
                    return 0;
                }
                this.d += i10;
                int i15 = 0;
                while (true) {
                    int i16 = this.d;
                    if (i16 <= 8) {
                        byte[] bArr = this.f12455b;
                        int i17 = this.f12456c;
                        int i18 = ((-1) >>> (32 - i10)) & (((255 & bArr[i17]) >> (8 - i16)) | i15);
                        if (i16 == 8) {
                            this.d = 0;
                            this.f12456c = i17 + 1;
                        }
                        a();
                        return i18;
                    }
                    int i19 = i16 - 8;
                    this.d = i19;
                    byte[] bArr2 = this.f12455b;
                    int i20 = this.f12456c;
                    this.f12456c = i20 + 1;
                    i15 |= (bArr2[i20] & 255) << i19;
                }
                break;
        }
    }

    public void h(int i10, byte[] bArr) {
        int i11 = (i10 >> 3) + 0;
        for (int i12 = 0; i12 < i11; i12++) {
            byte[] bArr2 = this.f12455b;
            int i13 = this.f12456c;
            int i14 = i13 + 1;
            this.f12456c = i14;
            byte b10 = bArr2[i13];
            int i15 = this.d;
            byte b11 = (byte) (b10 << i15);
            bArr[i12] = b11;
            bArr[i12] = (byte) (((255 & bArr2[i14]) >> (8 - i15)) | b11);
        }
        int i16 = i10 & 7;
        if (i16 == 0) {
            return;
        }
        byte b12 = (byte) (bArr[i11] & (FunctionEval.FunctionID.EXTERNAL_FUNC >> i16));
        bArr[i11] = b12;
        int i17 = this.d;
        if (i17 + i16 > 8) {
            byte[] bArr3 = this.f12455b;
            int i18 = this.f12456c;
            this.f12456c = i18 + 1;
            bArr[i11] = (byte) (b12 | ((bArr3[i18] & 255) << i17));
            this.d = i17 - 8;
        }
        int i19 = this.d + i16;
        this.d = i19;
        byte[] bArr4 = this.f12455b;
        int i20 = this.f12456c;
        bArr[i11] = (byte) (((byte) (((255 & bArr4[i20]) >> (8 - i19)) << (8 - i16))) | bArr[i11]);
        if (i19 == 8) {
            this.d = 0;
            this.f12456c = i20 + 1;
        }
        a();
    }

    public void i(int i10, byte[] bArr) {
        ka.a.e(this.d == 0);
        System.arraycopy(this.f12455b, this.f12456c, bArr, 0, i10);
        this.f12456c += i10;
        a();
    }

    public void j(int i10, byte[] bArr) {
        this.f12455b = bArr;
        this.f12456c = 0;
        this.d = 0;
        this.f12457e = i10;
    }

    public void k(int i10) {
        int i11 = i10 / 8;
        this.f12456c = i11;
        this.d = i10 - (i11 * 8);
        a();
    }

    public void l() {
        int i10 = this.d + 1;
        this.d = i10;
        if (i10 == 8) {
            this.d = 0;
            this.f12456c++;
        }
        a();
    }

    public void m(int i10) {
        switch (this.f12454a) {
            case 0:
                int i11 = i10 / 8;
                int i12 = this.d + i11;
                this.d = i12;
                int i13 = (i10 - (i11 * 8)) + this.f12457e;
                this.f12457e = i13;
                if (i13 > 7) {
                    this.d = i12 + 1;
                    this.f12457e = i13 - 8;
                }
                a();
                break;
            default:
                int i14 = i10 / 8;
                int i15 = this.f12456c + i14;
                this.f12456c = i15;
                int i16 = (i10 - (i14 * 8)) + this.d;
                this.d = i16;
                if (i16 > 7) {
                    this.f12456c = i15 + 1;
                    this.d = i16 - 8;
                }
                a();
                break;
        }
    }

    public void n(int i10) {
        ka.a.e(this.d == 0);
        this.f12456c += i10;
        a();
    }

    public /* synthetic */ b(byte[] bArr, int i10) {
        this.f12454a = 1;
        this.f12455b = bArr;
        this.f12457e = i10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(byte[] bArr, int i10, int i11) {
        this(bArr, bArr.length);
        this.f12454a = i10;
        if (i10 == 1) {
        } else {
            this.f12455b = bArr;
            this.f12456c = bArr.length;
        }
    }
}
