package g3;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class b extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f11434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11436c = 0;

    public b(FileInputStream fileInputStream) {
        this.f11434a = null;
        this.f11435b = 0;
        try {
            int iAvailable = fileInputStream.available();
            this.f11435b = iAvailable;
            byte[] bArr = new byte[iAvailable];
            this.f11434a = bArr;
            fileInputStream.read(bArr);
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }

    @Override // java.io.InputStream
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int read(byte[] bArr, int i10, int i11) {
        bArr.getClass();
        if (i10 < 0 || i11 < 0 || i11 > bArr.length - i10) {
            throw new IndexOutOfBoundsException();
        }
        if (i11 == 0) {
            return 0;
        }
        e eVar = (e) this;
        int iR = eVar.read();
        if (iR == -1) {
            return -1;
        }
        bArr[i10] = (byte) iR;
        int i12 = 1;
        while (i12 < i11) {
            int iR2 = eVar.read();
            if (iR2 == -1) {
                break;
            }
            bArr[i10 + i12] = (byte) iR2;
            i12++;
        }
        return i12;
    }

    @Override // java.io.InputStream
    public int read() {
        int i10 = this.f11436c;
        if (i10 >= this.f11435b) {
            return -1;
        }
        this.f11436c = i10 + 1;
        return this.f11434a[i10] & 255;
    }

    @Override // java.io.InputStream
    public final long skip(long j10) {
        this.f11436c = (int) (((long) this.f11436c) + j10);
        return j10;
    }
}
