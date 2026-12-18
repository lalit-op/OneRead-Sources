package com.bumptech.glide.load.data;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OutputStream f5385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f5386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d7.b f5387c;
    public int d;

    public c(FileOutputStream fileOutputStream, d7.b bVar) {
        this.f5385a = fileOutputStream;
        this.f5387c = bVar;
        this.f5386b = (byte[]) bVar.c(65536, byte[].class);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        OutputStream outputStream = this.f5385a;
        try {
            flush();
            outputStream.close();
            byte[] bArr = this.f5386b;
            if (bArr != null) {
                this.f5387c.put(bArr);
                this.f5386b = null;
            }
        } catch (Throwable th2) {
            outputStream.close();
            throw th2;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        int i10 = this.d;
        OutputStream outputStream = this.f5385a;
        if (i10 > 0) {
            outputStream.write(this.f5386b, 0, i10);
            this.d = 0;
        }
        outputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i10) throws IOException {
        byte[] bArr = this.f5386b;
        int i11 = this.d;
        int i12 = i11 + 1;
        this.d = i12;
        bArr[i11] = (byte) i10;
        if (i12 != bArr.length || i12 <= 0) {
            return;
        }
        this.f5385a.write(bArr, 0, i12);
        this.d = 0;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        do {
            int i13 = i11 - i12;
            int i14 = i10 + i12;
            int i15 = this.d;
            OutputStream outputStream = this.f5385a;
            if (i15 == 0 && i13 >= this.f5386b.length) {
                outputStream.write(bArr, i14, i13);
                return;
            }
            int iMin = Math.min(i13, this.f5386b.length - i15);
            System.arraycopy(bArr, i14, this.f5386b, this.d, iMin);
            int i16 = this.d + iMin;
            this.d = i16;
            i12 += iMin;
            byte[] bArr2 = this.f5386b;
            if (i16 == bArr2.length && i16 > 0) {
                outputStream.write(bArr2, 0, i16);
                this.d = 0;
            }
        } while (i12 < i11);
    }
}
