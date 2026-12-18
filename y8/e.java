package y8;

import com.google.android.exoplayer2.i0;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class e implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ja.f f18989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18990c;
    public long d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18993g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f18991e = new byte[65536];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f18988a = new byte[4096];

    static {
        i0.a("goog.exo.extractor");
    }

    public e(ja.f fVar, long j10, long j11) {
        this.f18989b = fVar;
        this.d = j10;
        this.f18990c = j11;
    }

    @Override // y8.i
    public final void a(int i10, int i11, byte[] bArr) {
        e(bArr, i10, i11, false);
    }

    @Override // y8.i
    public final boolean c(byte[] bArr, int i10, int i11, boolean z10) throws EOFException, InterruptedIOException {
        int iMin;
        int i12 = this.f18993g;
        if (i12 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i12, i11);
            System.arraycopy(this.f18991e, 0, bArr, i10, iMin);
            q(iMin);
        }
        int iP = iMin;
        while (iP < i11 && iP != -1) {
            iP = p(bArr, i10, i11, iP, z10);
        }
        if (iP != -1) {
            this.d += (long) iP;
        }
        return iP != -1;
    }

    @Override // y8.i
    public final int d(int i10, int i11, byte[] bArr) throws EOFException, InterruptedIOException {
        int iMin;
        o(i11);
        int i12 = this.f18993g;
        int i13 = this.f18992f;
        int i14 = i12 - i13;
        if (i14 == 0) {
            iMin = p(this.f18991e, i13, i11, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.f18993g += iMin;
        } else {
            iMin = Math.min(i11, i14);
        }
        System.arraycopy(this.f18991e, this.f18992f, bArr, i10, iMin);
        this.f18992f += iMin;
        return iMin;
    }

    @Override // y8.i
    public final boolean e(byte[] bArr, int i10, int i11, boolean z10) {
        if (!k(i11, z10)) {
            return false;
        }
        System.arraycopy(this.f18991e, this.f18992f - i11, bArr, i10, i11);
        return true;
    }

    @Override // y8.i
    public final long f() {
        return this.d + ((long) this.f18992f);
    }

    @Override // y8.i
    public final void g(int i10) throws EOFException, InterruptedIOException {
        k(i10, false);
    }

    @Override // y8.i
    public final long getLength() {
        return this.f18990c;
    }

    @Override // y8.i
    public final long getPosition() {
        return this.d;
    }

    @Override // y8.i
    public final void i() {
        this.f18992f = 0;
    }

    @Override // y8.i
    public final void j(int i10) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.f18993g, i10);
        q(iMin);
        int iP = iMin;
        while (iP < i10 && iP != -1) {
            iP = p(this.f18988a, -iP, Math.min(i10, this.f18988a.length + iP), iP, false);
        }
        if (iP != -1) {
            this.d += (long) iP;
        }
    }

    @Override // y8.i
    public final boolean k(int i10, boolean z10) throws EOFException, InterruptedIOException {
        o(i10);
        int iP = this.f18993g - this.f18992f;
        while (iP < i10) {
            iP = p(this.f18991e, this.f18992f, i10, iP, z10);
            if (iP == -1) {
                return false;
            }
            this.f18993g = this.f18992f + iP;
        }
        this.f18992f += i10;
        return true;
    }

    @Override // y8.i
    public final int n() throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.f18993g, 1);
        q(iMin);
        if (iMin == 0) {
            byte[] bArr = this.f18988a;
            iMin = p(bArr, 0, Math.min(1, bArr.length), 0, true);
        }
        if (iMin != -1) {
            this.d += (long) iMin;
        }
        return iMin;
    }

    public final void o(int i10) {
        int i11 = this.f18992f + i10;
        byte[] bArr = this.f18991e;
        if (i11 > bArr.length) {
            this.f18991e = Arrays.copyOf(this.f18991e, z.h(bArr.length * 2, 65536 + i11, i11 + 524288));
        }
    }

    public final int p(byte[] bArr, int i10, int i11, int i12, boolean z10) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i13 = this.f18989b.read(bArr, i10 + i12, i11 - i12);
        if (i13 != -1) {
            return i12 + i13;
        }
        if (i12 == 0 && z10) {
            return -1;
        }
        throw new EOFException();
    }

    public final void q(int i10) {
        int i11 = this.f18993g - i10;
        this.f18993g = i11;
        this.f18992f = 0;
        byte[] bArr = this.f18991e;
        byte[] bArr2 = i11 < bArr.length - 524288 ? new byte[65536 + i11] : bArr;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this.f18991e = bArr2;
    }

    @Override // y8.i, ja.f
    public final int read(byte[] bArr, int i10, int i11) throws EOFException, InterruptedIOException {
        int i12 = this.f18993g;
        int iP = 0;
        if (i12 != 0) {
            int iMin = Math.min(i12, i11);
            System.arraycopy(this.f18991e, 0, bArr, i10, iMin);
            q(iMin);
            iP = iMin;
        }
        if (iP == 0) {
            iP = p(bArr, i10, i11, 0, true);
        }
        if (iP != -1) {
            this.d += (long) iP;
        }
        return iP;
    }

    @Override // y8.i
    public final void readFully(byte[] bArr, int i10, int i11) throws EOFException, InterruptedIOException {
        c(bArr, i10, i11, false);
    }
}
