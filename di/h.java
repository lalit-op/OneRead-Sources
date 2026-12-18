package di;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.headers.HeaderSignature;
import net.lingala.zip4j.model.enums.RandomAccessFileMode;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends OutputStream implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RandomAccessFile f10421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f10423c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f10424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w2.e f10425f;

    public h(File file) {
        this(file, -1L);
    }

    public h(File file, long j10) throws ZipException {
        this.f10425f = new w2.e();
        if (j10 >= 0 && j10 < 65536) {
            throw new ZipException("split length less than minimum allowed split length of 65536 Bytes");
        }
        this.f10421a = new RandomAccessFile(file, RandomAccessFileMode.WRITE.getValue());
        this.f10422b = j10;
        this.f10423c = file;
        this.d = 0;
        this.f10424e = 0L;
    }

    @Override // di.g
    public final int a() {
        return this.d;
    }

    @Override // di.g
    public final long b() {
        return this.f10421a.getFilePointer();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f10421a.close();
    }

    public final void h() throws IOException {
        String str;
        String strF = gi.b.f(this.f10423c.getName());
        String absolutePath = this.f10423c.getAbsolutePath();
        if (this.f10423c.getParent() == null) {
            str = "";
        } else {
            str = this.f10423c.getParent() + System.getProperty("file.separator");
        }
        String str2 = ".z0" + (this.d + 1);
        if (this.d >= 9) {
            str2 = ".z" + (this.d + 1);
        }
        File file = new File(alldocumentreader.office.viewer.filereader.utils.d.d(str, strF, str2));
        this.f10421a.close();
        if (file.exists()) {
            throw new IOException("split file: " + file.getName() + " already exists in the current directory, cannot rename this file");
        }
        if (!this.f10423c.renameTo(file)) {
            throw new IOException("cannot rename newly created split file");
        }
        this.f10423c = new File(absolutePath);
        this.f10421a = new RandomAccessFile(this.f10423c, RandomAccessFileMode.WRITE.getValue());
        this.d++;
    }

    @Override // java.io.OutputStream
    public final void write(int i10) throws IOException {
        write(new byte[]{(byte) i10}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) throws IOException {
        long j10;
        if (i11 <= 0) {
            return;
        }
        long j11 = this.f10422b;
        if (j11 == -1) {
            this.f10421a.write(bArr, i10, i11);
            this.f10424e += (long) i11;
            return;
        }
        long j12 = this.f10424e;
        if (j12 >= j11) {
            h();
            this.f10421a.write(bArr, i10, i11);
            j10 = i11;
        } else {
            long j13 = i11;
            if (j12 + j13 > j11) {
                this.f10425f.getClass();
                boolean z10 = false;
                int iE = w2.e.e(0, bArr);
                HeaderSignature[] headerSignatureArrValues = HeaderSignature.values();
                int i12 = 0;
                for (int length = headerSignatureArrValues.length; i12 < length; length = length) {
                    HeaderSignature headerSignature = headerSignatureArrValues[i12];
                    if (headerSignature != HeaderSignature.SPLIT_ZIP && headerSignature.getValue() == iE) {
                        z10 = true;
                        break;
                    }
                    i12++;
                    headerSignatureArrValues = headerSignatureArrValues;
                }
                if (z10) {
                    h();
                    this.f10421a.write(bArr, i10, i11);
                } else {
                    this.f10421a.write(bArr, i10, (int) (j11 - this.f10424e));
                    h();
                    RandomAccessFile randomAccessFile = this.f10421a;
                    long j14 = j11 - this.f10424e;
                    randomAccessFile.write(bArr, i10 + ((int) j14), (int) (j13 - j14));
                    j13 -= j11 - this.f10424e;
                }
                this.f10424e = j13;
                return;
            }
            this.f10421a.write(bArr, i10, i11);
            j10 = this.f10424e + j13;
        }
        this.f10424e = j10;
    }
}
