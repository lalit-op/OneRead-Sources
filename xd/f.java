package xd;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Logger f18781g = Logger.getLogger(f.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RandomAccessFile f18782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18784c;
    public a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f18785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f18786f;

    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f18787c = new a(0, 0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f18788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f18789b;

        public a(int i10, int i11) {
            this.f18788a = i10;
            this.f18789b = i11;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(a.class.getSimpleName());
            sb2.append("[position = ");
            sb2.append(this.f18788a);
            sb2.append(", length = ");
            return a.j.j(sb2, this.f18789b, "]");
        }
    }

    public f(File file) throws IOException {
        byte[] bArr = new byte[16];
        this.f18786f = bArr;
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096L);
                randomAccessFile.seek(0L);
                byte[] bArr2 = new byte[16];
                int[] iArr = {4096, 0, 0, 0};
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 4; i10 < i12; i12 = 4) {
                    int i13 = iArr[i10];
                    bArr2[i11] = (byte) (i13 >> 24);
                    bArr2[i11 + 1] = (byte) (i13 >> 16);
                    bArr2[i11 + 2] = (byte) (i13 >> 8);
                    bArr2[i11 + 3] = (byte) i13;
                    i11 += 4;
                    i10++;
                }
                randomAccessFile.write(bArr2);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th2) {
                randomAccessFile.close();
                throw th2;
            }
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
        this.f18782a = randomAccessFile2;
        randomAccessFile2.seek(0L);
        randomAccessFile2.readFully(bArr);
        int iR = r(0, bArr);
        this.f18783b = iR;
        if (iR > randomAccessFile2.length()) {
            throw new IOException("File is truncated. Expected length: " + this.f18783b + ", Actual length: " + randomAccessFile2.length());
        }
        this.f18784c = r(4, bArr);
        int iR2 = r(8, bArr);
        int iR3 = r(12, bArr);
        this.d = q(iR2);
        this.f18785e = q(iR3);
    }

    public static int r(int i10, byte[] bArr) {
        return ((bArr[i10] & 255) << 24) + ((bArr[i10 + 1] & 255) << 16) + ((bArr[i10 + 2] & 255) << 8) + (bArr[i10 + 3] & 255);
    }

    public final void D(int i10, int i11, int i12, byte[] bArr) throws IOException {
        int iJ = J(i10);
        int i13 = iJ + i12;
        int i14 = this.f18783b;
        RandomAccessFile randomAccessFile = this.f18782a;
        if (i13 <= i14) {
            randomAccessFile.seek(iJ);
        } else {
            int i15 = i14 - iJ;
            randomAccessFile.seek(iJ);
            randomAccessFile.readFully(bArr, i11, i15);
            randomAccessFile.seek(16L);
            i11 += i15;
            i12 -= i15;
        }
        randomAccessFile.readFully(bArr, i11, i12);
    }

    public final void G(int i10, int i11, byte[] bArr) throws IOException {
        int iJ = J(i10);
        int i12 = iJ + i11;
        int i13 = this.f18783b;
        RandomAccessFile randomAccessFile = this.f18782a;
        int i14 = 0;
        if (i12 <= i13) {
            randomAccessFile.seek(iJ);
        } else {
            int i15 = i13 - iJ;
            randomAccessFile.seek(iJ);
            randomAccessFile.write(bArr, 0, i15);
            randomAccessFile.seek(16L);
            i14 = 0 + i15;
            i11 -= i15;
        }
        randomAccessFile.write(bArr, i14, i11);
    }

    public final int I() {
        if (this.f18784c == 0) {
            return 16;
        }
        a aVar = this.f18785e;
        int i10 = aVar.f18788a;
        int i11 = this.d.f18788a;
        return i10 >= i11 ? (i10 - i11) + 4 + aVar.f18789b + 16 : (((i10 + 4) + aVar.f18789b) + this.f18783b) - i11;
    }

    public final int J(int i10) {
        int i11 = this.f18783b;
        return i10 < i11 ? i10 : (i10 + 16) - i11;
    }

    public final void M(int i10, int i11, int i12, int i13) throws IOException {
        int i14 = 0;
        int[] iArr = {i10, i11, i12, i13};
        int i15 = 0;
        while (true) {
            byte[] bArr = this.f18786f;
            if (i14 >= 4) {
                RandomAccessFile randomAccessFile = this.f18782a;
                randomAccessFile.seek(0L);
                randomAccessFile.write(bArr);
                return;
            } else {
                int i16 = iArr[i14];
                bArr[i15] = (byte) (i16 >> 24);
                bArr[i15 + 1] = (byte) (i16 >> 16);
                bArr[i15 + 2] = (byte) (i16 >> 8);
                bArr[i15 + 3] = (byte) i16;
                i15 += 4;
                i14++;
            }
        }
    }

    public final void a(byte[] bArr) {
        int iJ;
        int length = bArr.length;
        synchronized (this) {
            if ((length | 0) >= 0) {
                if (length <= bArr.length - 0) {
                    h(length);
                    boolean zM = m();
                    if (zM) {
                        iJ = 16;
                    } else {
                        a aVar = this.f18785e;
                        iJ = J(aVar.f18788a + 4 + aVar.f18789b);
                    }
                    a aVar2 = new a(iJ, length);
                    byte[] bArr2 = this.f18786f;
                    bArr2[0] = (byte) (length >> 24);
                    bArr2[1] = (byte) (length >> 16);
                    bArr2[2] = (byte) (length >> 8);
                    bArr2[3] = (byte) length;
                    G(iJ, 4, bArr2);
                    G(iJ + 4, length, bArr);
                    M(this.f18783b, this.f18784c + 1, zM ? iJ : this.d.f18788a, iJ);
                    this.f18785e = aVar2;
                    this.f18784c++;
                    if (zM) {
                        this.d = aVar2;
                    }
                }
            }
            throw new IndexOutOfBoundsException();
        }
    }

    public final synchronized void b() {
        M(4096, 0, 0, 0);
        this.f18784c = 0;
        a aVar = a.f18787c;
        this.d = aVar;
        this.f18785e = aVar;
        if (this.f18783b > 4096) {
            RandomAccessFile randomAccessFile = this.f18782a;
            randomAccessFile.setLength(4096);
            randomAccessFile.getChannel().force(true);
        }
        this.f18783b = 4096;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f18782a.close();
    }

    public final void h(int i10) throws IOException {
        int i11 = i10 + 4;
        int I = this.f18783b - I();
        if (I >= i11) {
            return;
        }
        int i12 = this.f18783b;
        do {
            I += i12;
            i12 <<= 1;
        } while (I < i11);
        RandomAccessFile randomAccessFile = this.f18782a;
        randomAccessFile.setLength(i12);
        randomAccessFile.getChannel().force(true);
        a aVar = this.f18785e;
        int iJ = J(aVar.f18788a + 4 + aVar.f18789b);
        if (iJ < this.d.f18788a) {
            FileChannel channel = randomAccessFile.getChannel();
            channel.position(this.f18783b);
            long j10 = iJ - 4;
            if (channel.transferTo(16L, j10, channel) != j10) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i13 = this.f18785e.f18788a;
        int i14 = this.d.f18788a;
        if (i13 < i14) {
            int i15 = (this.f18783b + i13) - 16;
            M(i12, this.f18784c, i14, i15);
            this.f18785e = new a(i15, this.f18785e.f18789b);
        } else {
            M(i12, this.f18784c, i14, i13);
        }
        this.f18783b = i12;
    }

    public final synchronized boolean m() {
        return this.f18784c == 0;
    }

    public final a q(int i10) throws IOException {
        if (i10 == 0) {
            return a.f18787c;
        }
        RandomAccessFile randomAccessFile = this.f18782a;
        randomAccessFile.seek(i10);
        return new a(i10, randomAccessFile.readInt());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f.class.getSimpleName());
        sb2.append("[fileLength=");
        sb2.append(this.f18783b);
        sb2.append(", size=");
        sb2.append(this.f18784c);
        sb2.append(", first=");
        sb2.append(this.d);
        sb2.append(", last=");
        sb2.append(this.f18785e);
        sb2.append(", element lengths=[");
        try {
            synchronized (this) {
                int iJ = this.d.f18788a;
                boolean z10 = true;
                for (int i10 = 0; i10 < this.f18784c; i10++) {
                    a aVarQ = q(iJ);
                    new b(aVarQ);
                    int i11 = aVarQ.f18789b;
                    if (z10) {
                        z10 = false;
                    } else {
                        sb2.append(", ");
                    }
                    sb2.append(i11);
                    iJ = J(aVarQ.f18788a + 4 + aVarQ.f18789b);
                }
            }
        } catch (IOException e4) {
            f18781g.log(Level.WARNING, "read error", (Throwable) e4);
        }
        sb2.append("]]");
        return sb2.toString();
    }

    public final synchronized void u() {
        if (m()) {
            throw new NoSuchElementException();
        }
        if (this.f18784c == 1) {
            b();
        } else {
            a aVar = this.d;
            int iJ = J(aVar.f18788a + 4 + aVar.f18789b);
            D(iJ, 0, 4, this.f18786f);
            int iR = r(0, this.f18786f);
            M(this.f18783b, this.f18784c - 1, iJ, this.f18785e.f18788a);
            this.f18784c--;
            this.d = new a(iJ, iR);
        }
    }

    public final class b extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f18790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f18791b;

        public b(a aVar) {
            this.f18790a = f.this.J(aVar.f18788a + 4);
            this.f18791b = aVar.f18789b;
        }

        @Override // java.io.InputStream
        public final int read() throws IOException {
            if (this.f18791b == 0) {
                return -1;
            }
            f fVar = f.this;
            fVar.f18782a.seek(this.f18790a);
            int i10 = fVar.f18782a.read();
            this.f18790a = fVar.J(this.f18790a + 1);
            this.f18791b--;
            return i10;
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i10, int i11) throws IOException {
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            if ((i10 | i11) < 0 || i11 > bArr.length - i10) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i12 = this.f18791b;
            if (i12 <= 0) {
                return -1;
            }
            if (i11 > i12) {
                i11 = i12;
            }
            int i13 = this.f18790a;
            f fVar = f.this;
            fVar.D(i13, i10, i11, bArr);
            this.f18790a = fVar.J(this.f18790a + i11);
            this.f18791b -= i11;
            return i11;
        }
    }
}
