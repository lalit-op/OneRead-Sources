package ka;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f13436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13438c;

    public q() {
        this.f13436a = z.f13460f;
    }

    public q(int i10) {
        this.f13436a = new byte[i10];
        this.f13438c = i10;
    }

    public q(byte[] bArr) {
        this.f13436a = bArr;
        this.f13438c = bArr.length;
    }

    public q(byte[] bArr, int i10) {
        this.f13436a = bArr;
        this.f13438c = i10;
    }

    public final void A(int i10) {
        a.c(i10 >= 0 && i10 <= this.f13436a.length);
        this.f13438c = i10;
    }

    public final void B(int i10) {
        a.c(i10 >= 0 && i10 <= this.f13438c);
        this.f13437b = i10;
    }

    public final void C(int i10) {
        B(this.f13437b + i10);
    }

    public final void a(int i10) {
        byte[] bArr = this.f13436a;
        if (i10 > bArr.length) {
            this.f13436a = Arrays.copyOf(bArr, i10);
        }
    }

    public final void b(int i10, int i11, byte[] bArr) {
        System.arraycopy(this.f13436a, this.f13437b, bArr, i10, i11);
        this.f13437b += i11;
    }

    public final int c() {
        byte[] bArr = this.f13436a;
        int i10 = this.f13437b;
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        int i13 = ((bArr[i10] & 255) << 24) | ((bArr[i11] & 255) << 16);
        int i14 = i12 + 1;
        int i15 = i13 | ((bArr[i12] & 255) << 8);
        this.f13437b = i14 + 1;
        return (bArr[i14] & 255) | i15;
    }

    public final String d() {
        int i10 = this.f13438c;
        int i11 = this.f13437b;
        if (i10 - i11 == 0) {
            return null;
        }
        while (i11 < this.f13438c) {
            byte b10 = this.f13436a[i11];
            int i12 = z.f13456a;
            if (b10 == 10 || b10 == 13) {
                break;
            }
            i11++;
        }
        int i13 = this.f13437b;
        if (i11 - i13 >= 3) {
            byte[] bArr = this.f13436a;
            if (bArr[i13] == -17 && bArr[i13 + 1] == -69 && bArr[i13 + 2] == -65) {
                this.f13437b = i13 + 3;
            }
        }
        byte[] bArr2 = this.f13436a;
        int i14 = this.f13437b;
        String strM = z.m(i14, i11 - i14, bArr2);
        this.f13437b = i11;
        int i15 = this.f13438c;
        if (i11 == i15) {
            return strM;
        }
        byte[] bArr3 = this.f13436a;
        if (bArr3[i11] == 13) {
            int i16 = i11 + 1;
            this.f13437b = i16;
            if (i16 == i15) {
                return strM;
            }
        }
        int i17 = this.f13437b;
        if (bArr3[i17] == 10) {
            this.f13437b = i17 + 1;
        }
        return strM;
    }

    public final int e() {
        byte[] bArr = this.f13436a;
        int i10 = this.f13437b;
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        int i13 = (bArr[i10] & 255) | ((bArr[i11] & 255) << 8);
        int i14 = i12 + 1;
        int i15 = i13 | ((bArr[i12] & 255) << 16);
        this.f13437b = i14 + 1;
        return ((bArr[i14] & 255) << 24) | i15;
    }

    public final long f() {
        byte[] bArr = this.f13436a;
        int i10 = this.f13437b;
        int i11 = i10 + 1;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i11 + 1;
        int i13 = i12 + 1;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8) | ((((long) bArr[i12]) & 255) << 16);
        int i14 = i13 + 1;
        long j12 = j11 | ((((long) bArr[i13]) & 255) << 24);
        int i15 = i14 + 1;
        long j13 = j12 | ((((long) bArr[i14]) & 255) << 32);
        int i16 = i15 + 1;
        long j14 = j13 | ((((long) bArr[i15]) & 255) << 40);
        int i17 = i16 + 1;
        long j15 = j14 | ((((long) bArr[i16]) & 255) << 48);
        this.f13437b = i17 + 1;
        return j15 | ((((long) bArr[i17]) & 255) << 56);
    }

    public final short g() {
        byte[] bArr = this.f13436a;
        int i10 = this.f13437b;
        int i11 = i10 + 1;
        int i12 = bArr[i10] & 255;
        this.f13437b = i11 + 1;
        return (short) (((bArr[i11] & 255) << 8) | i12);
    }

    public final long h() {
        byte[] bArr = this.f13436a;
        int i10 = this.f13437b;
        int i11 = i10 + 1;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i11 + 1;
        int i13 = i12 + 1;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8) | ((((long) bArr[i12]) & 255) << 16);
        this.f13437b = i13 + 1;
        return j11 | ((((long) bArr[i13]) & 255) << 24);
    }

    public final int i() {
        int iE = e();
        if (iE >= 0) {
            return iE;
        }
        throw new IllegalStateException(alldocumentreader.office.viewer.filereader.utils.d.a(29, "Top bit not zero: ", iE));
    }

    public final int j() {
        byte[] bArr = this.f13436a;
        int i10 = this.f13437b;
        int i11 = i10 + 1;
        int i12 = bArr[i10] & 255;
        this.f13437b = i11 + 1;
        return ((bArr[i11] & 255) << 8) | i12;
    }

    public final long k() {
        byte[] bArr = this.f13436a;
        int i10 = this.f13437b;
        int i11 = i10 + 1;
        long j10 = (((long) bArr[i10]) & 255) << 56;
        int i12 = i11 + 1;
        int i13 = i12 + 1;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 48) | ((((long) bArr[i12]) & 255) << 40);
        int i14 = i13 + 1;
        long j12 = j11 | ((((long) bArr[i13]) & 255) << 32);
        int i15 = i14 + 1;
        long j13 = j12 | ((((long) bArr[i14]) & 255) << 24);
        int i16 = i15 + 1;
        long j14 = j13 | ((((long) bArr[i15]) & 255) << 16);
        int i17 = i16 + 1;
        long j15 = j14 | ((((long) bArr[i16]) & 255) << 8);
        this.f13437b = i17 + 1;
        return j15 | (((long) bArr[i17]) & 255);
    }

    public final String l() {
        int i10 = this.f13438c;
        int i11 = this.f13437b;
        if (i10 - i11 == 0) {
            return null;
        }
        while (i11 < this.f13438c && this.f13436a[i11] != 0) {
            i11++;
        }
        byte[] bArr = this.f13436a;
        int i12 = this.f13437b;
        String strM = z.m(i12, i11 - i12, bArr);
        this.f13437b = i11;
        if (i11 >= this.f13438c) {
            return strM;
        }
        this.f13437b = i11 + 1;
        return strM;
    }

    public final String m(int i10) {
        if (i10 == 0) {
            return "";
        }
        int i11 = this.f13437b;
        int i12 = (i11 + i10) - 1;
        String strM = z.m(i11, (i12 >= this.f13438c || this.f13436a[i12] != 0) ? i10 : i10 - 1, this.f13436a);
        this.f13437b += i10;
        return strM;
    }

    public final short n() {
        byte[] bArr = this.f13436a;
        int i10 = this.f13437b;
        int i11 = i10 + 1;
        int i12 = (bArr[i10] & 255) << 8;
        this.f13437b = i11 + 1;
        return (short) ((bArr[i11] & 255) | i12);
    }

    public final String o(int i10) {
        return p(i10, com.google.common.base.b.f8160c);
    }

    public final String p(int i10, Charset charset) {
        String str = new String(this.f13436a, this.f13437b, i10, charset);
        this.f13437b += i10;
        return str;
    }

    public final int q() {
        return (r() << 21) | (r() << 14) | (r() << 7) | r();
    }

    public final int r() {
        byte[] bArr = this.f13436a;
        int i10 = this.f13437b;
        this.f13437b = i10 + 1;
        return bArr[i10] & 255;
    }

    public final long s() {
        byte[] bArr = this.f13436a;
        int i10 = this.f13437b;
        int i11 = i10 + 1;
        long j10 = (((long) bArr[i10]) & 255) << 24;
        int i12 = i11 + 1;
        int i13 = i12 + 1;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 16) | ((((long) bArr[i12]) & 255) << 8);
        this.f13437b = i13 + 1;
        return j11 | (((long) bArr[i13]) & 255);
    }

    public final int t() {
        byte[] bArr = this.f13436a;
        int i10 = this.f13437b;
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        int i13 = ((bArr[i10] & 255) << 16) | ((bArr[i11] & 255) << 8);
        this.f13437b = i12 + 1;
        return (bArr[i12] & 255) | i13;
    }

    public final int u() {
        int iC = c();
        if (iC >= 0) {
            return iC;
        }
        throw new IllegalStateException(alldocumentreader.office.viewer.filereader.utils.d.a(29, "Top bit not zero: ", iC));
    }

    public final long v() {
        long jK = k();
        if (jK >= 0) {
            return jK;
        }
        StringBuilder sb2 = new StringBuilder(38);
        sb2.append("Top bit not zero: ");
        sb2.append(jK);
        throw new IllegalStateException(sb2.toString());
    }

    public final int w() {
        byte[] bArr = this.f13436a;
        int i10 = this.f13437b;
        int i11 = i10 + 1;
        int i12 = (bArr[i10] & 255) << 8;
        this.f13437b = i11 + 1;
        return (bArr[i11] & 255) | i12;
    }

    public final long x() {
        int i10;
        int i11;
        long j10 = this.f13436a[this.f13437b];
        int i12 = 7;
        while (true) {
            if (i12 >= 0) {
                int i13 = 1 << i12;
                if ((((long) i13) & j10) == 0) {
                    if (i12 < 6) {
                        j10 &= (long) (i13 - 1);
                        i11 = 7 - i12;
                        break;
                    }
                    if (i12 == 7) {
                        i11 = 1;
                        break;
                    }
                } else {
                    i12--;
                }
            }
            i11 = 0;
            break;
        }
        if (i11 == 0) {
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("Invalid UTF-8 sequence first byte: ");
            sb2.append(j10);
            throw new NumberFormatException(sb2.toString());
        }
        for (i10 = 1; i10 < i11; i10++) {
            byte b10 = this.f13436a[this.f13437b + i10];
            if ((b10 & 192) != 128) {
                StringBuilder sb3 = new StringBuilder(62);
                sb3.append("Invalid UTF-8 sequence continuation byte: ");
                sb3.append(j10);
                throw new NumberFormatException(sb3.toString());
            }
            j10 = (j10 << 6) | ((long) (b10 & Field.BARCODE));
        }
        this.f13437b += i11;
        return j10;
    }

    public final void y(int i10) {
        byte[] bArr = this.f13436a;
        if (bArr.length < i10) {
            bArr = new byte[i10];
        }
        z(i10, bArr);
    }

    public final void z(int i10, byte[] bArr) {
        this.f13436a = bArr;
        this.f13438c = i10;
        this.f13437b = 0;
    }
}
