package com.bumptech.glide.load.data;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class g extends FilterInputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f5391c = {-1, -31, 0, Field.NUMCHARS, Field.FILESIZE, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
    public static final int d = 31;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f5392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5393b;

    public g(InputStream inputStream, int i10) {
        super(inputStream);
        if (i10 < -1 || i10 > 8) {
            throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.b("Cannot add invalid orientation: ", i10));
        }
        this.f5392a = (byte) i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i10;
        int i11;
        int i12 = this.f5393b;
        if (i12 < 2 || i12 > (i11 = d)) {
            i10 = super.read();
        } else {
            i10 = i12 == i11 ? this.f5392a : f5391c[i12 - 2] & 255;
        }
        if (i10 != -1) {
            this.f5393b++;
        }
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        int i13 = this.f5393b;
        int i14 = d;
        if (i13 > i14) {
            i12 = super.read(bArr, i10, i11);
        } else if (i13 == i14) {
            bArr[i10] = this.f5392a;
            i12 = 1;
        } else if (i13 < 2) {
            i12 = super.read(bArr, i10, 2 - i13);
        } else {
            int iMin = Math.min(i14 - i13, i11);
            System.arraycopy(f5391c, this.f5393b - 2, bArr, i10, iMin);
            i12 = iMin;
        }
        if (i12 > 0) {
            this.f5393b += i12;
        }
        return i12;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j10) throws IOException {
        long jSkip = super.skip(j10);
        if (jSkip > 0) {
            this.f5393b = (int) (((long) this.f5393b) + jSkip);
        }
        return jSkip;
    }
}
