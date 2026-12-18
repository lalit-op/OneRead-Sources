package com.bumptech.glide.load.resource.bitmap;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class RecyclableBufferedInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile byte[] f5558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5560c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d7.b f5562f;

    public static class InvalidMarkException extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        public InvalidMarkException(String str) {
            super(str);
        }
    }

    public RecyclableBufferedInputStream(InputStream inputStream, d7.b bVar) {
        super(inputStream);
        this.d = -1;
        this.f5562f = bVar;
        this.f5558a = (byte[]) bVar.c(65536, byte[].class);
    }

    public static void h() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    public final int a(InputStream inputStream, byte[] bArr) throws IOException {
        int i10 = this.d;
        if (i10 != -1) {
            int i11 = this.f5561e - i10;
            int i12 = this.f5560c;
            if (i11 < i12) {
                if (i10 == 0 && i12 > bArr.length && this.f5559b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i12) {
                        i12 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f5562f.c(i12, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f5558a = bArr2;
                    this.f5562f.put(bArr);
                    bArr = bArr2;
                } else if (i10 > 0) {
                    System.arraycopy(bArr, i10, bArr, 0, bArr.length - i10);
                }
                int i13 = this.f5561e - this.d;
                this.f5561e = i13;
                this.d = 0;
                this.f5559b = 0;
                int i14 = inputStream.read(bArr, i13, bArr.length - i13);
                int i15 = this.f5561e;
                if (i14 > 0) {
                    i15 += i14;
                }
                this.f5559b = i15;
                return i14;
            }
        }
        int i16 = inputStream.read(bArr);
        if (i16 > 0) {
            this.d = -1;
            this.f5561e = 0;
            this.f5559b = i16;
        }
        return i16;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f5558a == null || inputStream == null) {
            h();
            throw null;
        }
        return (this.f5559b - this.f5561e) + inputStream.available();
    }

    public final synchronized void b() {
        if (this.f5558a != null) {
            this.f5562f.put(this.f5558a);
            this.f5558a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f5558a != null) {
            this.f5562f.put(this.f5558a);
            this.f5558a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i10) {
        this.f5560c = Math.max(this.f5560c, i10);
        this.d = this.f5561e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        byte[] bArr = this.f5558a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            h();
            throw null;
        }
        if (this.f5561e >= this.f5559b && a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f5558a && (bArr = this.f5558a) == null) {
            h();
            throw null;
        }
        int i10 = this.f5559b;
        int i11 = this.f5561e;
        if (i10 - i11 <= 0) {
            return -1;
        }
        this.f5561e = i11 + 1;
        return bArr[i11] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        byte[] bArr2 = this.f5558a;
        if (bArr2 == null) {
            h();
            throw null;
        }
        if (i11 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            h();
            throw null;
        }
        int i14 = this.f5561e;
        int i15 = this.f5559b;
        if (i14 < i15) {
            int i16 = i15 - i14;
            if (i16 >= i11) {
                i16 = i11;
            }
            System.arraycopy(bArr2, i14, bArr, i10, i16);
            this.f5561e += i16;
            if (i16 == i11 || inputStream.available() == 0) {
                return i16;
            }
            i10 += i16;
            i12 = i11 - i16;
        } else {
            i12 = i11;
        }
        while (true) {
            if (this.d == -1 && i12 >= bArr2.length) {
                i13 = inputStream.read(bArr, i10, i12);
                if (i13 == -1) {
                    return i12 != i11 ? i11 - i12 : -1;
                }
            } else {
                if (a(inputStream, bArr2) == -1) {
                    return i12 != i11 ? i11 - i12 : -1;
                }
                if (bArr2 != this.f5558a && (bArr2 = this.f5558a) == null) {
                    h();
                    throw null;
                }
                int i17 = this.f5559b;
                int i18 = this.f5561e;
                i13 = i17 - i18;
                if (i13 >= i12) {
                    i13 = i12;
                }
                System.arraycopy(bArr2, i18, bArr, i10, i13);
                this.f5561e += i13;
            }
            i12 -= i13;
            if (i12 == 0) {
                return i11;
            }
            if (inputStream.available() == 0) {
                return i11 - i12;
            }
            i10 += i13;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (this.f5558a == null) {
            throw new IOException("Stream is closed");
        }
        int i10 = this.d;
        if (-1 == i10) {
            throw new InvalidMarkException("Mark has been invalidated, pos: " + this.f5561e + " markLimit: " + this.f5560c);
        }
        this.f5561e = i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j10) {
        if (j10 < 1) {
            return 0L;
        }
        byte[] bArr = this.f5558a;
        if (bArr == null) {
            h();
            throw null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            h();
            throw null;
        }
        int i10 = this.f5559b;
        int i11 = this.f5561e;
        if (i10 - i11 >= j10) {
            this.f5561e = (int) (((long) i11) + j10);
            return j10;
        }
        long j11 = ((long) i10) - ((long) i11);
        this.f5561e = i10;
        if (this.d == -1 || j10 > this.f5560c) {
            long jSkip = inputStream.skip(j10 - j11);
            if (jSkip > 0) {
                this.d = -1;
            }
            return j11 + jSkip;
        }
        if (a(inputStream, bArr) == -1) {
            return j11;
        }
        int i12 = this.f5559b;
        int i13 = this.f5561e;
        if (i12 - i13 >= j10 - j11) {
            this.f5561e = (int) ((((long) i13) + j10) - j11);
            return j10;
        }
        long j12 = (j11 + ((long) i12)) - ((long) i13);
        this.f5561e = i12;
        return j12;
    }
}
