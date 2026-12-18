package ci;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import net.lingala.zip4j.model.enums.RandomAccessFileMode;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends RandomAccessFile {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File[] f5158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RandomAccessFile f5159c;
    public final byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5161f;

    public g(File file, String str, File[] fileArr) throws IOException {
        super(file, str);
        this.d = new byte[1];
        this.f5160e = 0;
        close();
        if (RandomAccessFileMode.WRITE.getValue().equals(str)) {
            throw new IllegalArgumentException("write mode is not allowed for NumberedSplitRandomAccessFile");
        }
        int i10 = 1;
        for (File file2 : fileArr) {
            String name = file2.getName();
            String strSubstring = !name.contains(".") ? "" : name.substring(name.lastIndexOf(".") + 1);
            try {
                if (i10 != Integer.parseInt(strSubstring)) {
                    throw new IOException("Split file number " + i10 + " does not exist");
                }
                i10++;
            } catch (NumberFormatException unused) {
                throw new IOException(androidx.appcompat.widget.wps.fc.codec.a.i("Split file extension not in expected format. Found: ", strSubstring, " expected of format: .001, .002, etc"));
            }
        }
        this.f5159c = new RandomAccessFile(file, str);
        this.f5158b = fileArr;
        this.f5157a = file.length();
        this.f5161f = str;
    }

    public final void a(int i10) throws IOException {
        if (this.f5160e == i10) {
            return;
        }
        File[] fileArr = this.f5158b;
        if (i10 > fileArr.length - 1) {
            throw new IOException("split counter greater than number of split files");
        }
        RandomAccessFile randomAccessFile = this.f5159c;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
        this.f5159c = new RandomAccessFile(fileArr[i10], this.f5161f);
        this.f5160e = i10;
    }

    @Override // java.io.RandomAccessFile
    public final long getFilePointer() {
        return this.f5159c.getFilePointer();
    }

    @Override // java.io.RandomAccessFile
    public final long length() {
        return this.f5159c.length();
    }

    @Override // java.io.RandomAccessFile
    public final int read() {
        byte[] bArr = this.d;
        if (read(bArr) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.RandomAccessFile
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.RandomAccessFile
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f5159c.read(bArr, i10, i11);
        if (i12 != -1) {
            return i12;
        }
        int i13 = this.f5160e;
        if (i13 == this.f5158b.length - 1) {
            return -1;
        }
        a(i13 + 1);
        return read(bArr, i10, i11);
    }

    @Override // java.io.RandomAccessFile
    public final void seek(long j10) throws IOException {
        long j11 = this.f5157a;
        int i10 = (int) (j10 / j11);
        if (i10 != this.f5160e) {
            a(i10);
        }
        this.f5159c.seek(j10 - (((long) i10) * j11));
    }

    @Override // java.io.RandomAccessFile, java.io.DataOutput
    public final void write(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.RandomAccessFile, java.io.DataOutput
    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
        throw null;
    }

    @Override // java.io.RandomAccessFile, java.io.DataOutput
    public final void write(byte[] bArr, int i10, int i11) {
        throw new UnsupportedOperationException();
    }
}
