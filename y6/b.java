package y6;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f18952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Charset f18953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f18954c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18955e;

    public class a extends ByteArrayOutputStream {
        public a(int i10) {
            super(i10);
        }

        @Override // java.io.ByteArrayOutputStream
        public final String toString() {
            int i10 = ((ByteArrayOutputStream) this).count;
            if (i10 > 0 && ((ByteArrayOutputStream) this).buf[i10 - 1] == 13) {
                i10--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i10, b.this.f18953b.name());
            } catch (UnsupportedEncodingException e4) {
                throw new AssertionError(e4);
            }
        }
    }

    public b(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(c.f18957a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f18952a = fileInputStream;
        this.f18953b = charset;
        this.f18954c = new byte[8192];
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    public final String a() {
        int i10;
        synchronized (this.f18952a) {
            byte[] bArr = this.f18954c;
            if (bArr == null) {
                throw new IOException("LineReader is closed");
            }
            if (this.d >= this.f18955e) {
                int i11 = this.f18952a.read(bArr, 0, bArr.length);
                if (i11 == -1) {
                    throw new EOFException();
                }
                this.d = 0;
                this.f18955e = i11;
            }
            for (int i12 = this.d; i12 != this.f18955e; i12++) {
                byte[] bArr2 = this.f18954c;
                if (bArr2[i12] == 10) {
                    int i13 = this.d;
                    if (i12 != i13) {
                        i10 = i12 - 1;
                        if (bArr2[i10] != 13) {
                            i10 = i12;
                        }
                    } else {
                        i10 = i12;
                    }
                    String str = new String(bArr2, i13, i10 - i13, this.f18953b.name());
                    this.d = i12 + 1;
                    return str;
                }
            }
            a aVar = new a((this.f18955e - this.d) + 80);
            while (true) {
                byte[] bArr3 = this.f18954c;
                int i14 = this.d;
                aVar.write(bArr3, i14, this.f18955e - i14);
                this.f18955e = -1;
                byte[] bArr4 = this.f18954c;
                int i15 = this.f18952a.read(bArr4, 0, bArr4.length);
                if (i15 == -1) {
                    throw new EOFException();
                }
                this.d = 0;
                this.f18955e = i15;
                for (int i16 = 0; i16 != this.f18955e; i16++) {
                    byte[] bArr5 = this.f18954c;
                    if (bArr5[i16] == 10) {
                        int i17 = this.d;
                        if (i16 != i17) {
                            aVar.write(bArr5, i17, i16 - i17);
                        }
                        this.d = i16 + 1;
                        return aVar.toString();
                    }
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f18952a) {
            if (this.f18954c != null) {
                this.f18954c = null;
                this.f18952a.close();
            }
        }
    }
}
