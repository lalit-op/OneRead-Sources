package ci;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import net.lingala.zip4j.model.enums.RandomAccessFileMode;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RandomAccessFile f5162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f5163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5164c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f5165e = new byte[1];

    public h(File file, boolean z10, int i10) {
        this.d = 0;
        this.f5162a = new RandomAccessFile(file, RandomAccessFileMode.READ.getValue());
        this.f5163b = file;
        this.f5164c = z10;
        if (z10) {
            this.d = i10;
        }
    }

    public abstract File a(int i10);

    public final void b(int i10) throws IOException {
        File fileA = a(i10);
        if (fileA.exists()) {
            this.f5162a.close();
            this.f5162a = new RandomAccessFile(fileA, RandomAccessFileMode.READ.getValue());
        } else {
            throw new FileNotFoundException("zip split file does not exist: " + fileA);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        RandomAccessFile randomAccessFile = this.f5162a;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f5165e;
        if (read(bArr) == -1) {
            return -1;
        }
        return bArr[0];
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f5162a.read(bArr, i10, i11);
        if ((i12 == i11 && i12 != -1) || !this.f5164c) {
            return i12;
        }
        b(this.d + 1);
        this.d++;
        if (i12 < 0) {
            i12 = 0;
        }
        int i13 = this.f5162a.read(bArr, i12, i11 - i12);
        return i13 > 0 ? i12 + i13 : i12;
    }
}
