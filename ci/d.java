package ci;

import java.io.EOFException;
import java.io.IOException;
import java.io.PushbackInputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Inflater f5154c;
    public final byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f5155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5156f;

    public d(b bVar, int i10) {
        super(bVar);
        this.f5155e = new byte[1];
        this.f5154c = new Inflater(true);
        this.d = new byte[i10];
    }

    @Override // ci.c
    public final void a(PushbackInputStream pushbackInputStream) {
        Inflater inflater = this.f5154c;
        if (inflater != null) {
            inflater.end();
            this.f5154c = null;
        }
        super.a(pushbackInputStream);
    }

    @Override // ci.c
    public final void b(PushbackInputStream pushbackInputStream) throws IOException {
        int remaining = this.f5154c.getRemaining();
        if (remaining > 0) {
            pushbackInputStream.unread(this.f5152a.f5150c, this.f5156f - remaining, remaining);
        }
    }

    @Override // ci.c, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Inflater inflater = this.f5154c;
        if (inflater != null) {
            inflater.end();
        }
        super.close();
    }

    @Override // ci.c, java.io.InputStream
    public final int read() {
        byte[] bArr = this.f5155e;
        if (read(bArr) == -1) {
            return -1;
        }
        return bArr[0];
    }

    @Override // ci.c, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // ci.c, java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        while (true) {
            try {
                int iInflate = this.f5154c.inflate(bArr, i10, i11);
                if (iInflate != 0) {
                    return iInflate;
                }
                if (!this.f5154c.finished() && !this.f5154c.needsDictionary()) {
                    if (this.f5154c.needsInput()) {
                        byte[] bArr2 = this.d;
                        int i12 = super.read(bArr2, 0, bArr2.length);
                        this.f5156f = i12;
                        if (i12 == -1) {
                            throw new EOFException("Unexpected end of input stream");
                        }
                        this.f5154c.setInput(bArr2, 0, i12);
                    }
                }
                return -1;
            } catch (DataFormatException e4) {
                throw new IOException(e4);
            }
        }
    }
}
