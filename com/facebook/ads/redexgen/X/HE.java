package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class HE extends OutputStream {
    public static byte[] A02;
    public boolean A00 = false;
    public final FileOutputStream A01;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 56);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{111, Field.LISTNUM, Field.SECTION, Field.INCLUDEPICTURE, Field.FORMCHECKBOX, 77, 104, Field.FORMCHECKBOX, Field.SECTIONPAGES, Field.MERGESEQ, Field.NOTEREF, 111, 103, 98, 107, 106, Field.DDEAUTO, 122, 97, Field.DDEAUTO, 125, 119, 96, 109, Field.DDEAUTO, 104, 103, 98, 107, Field.DDEAUTO, 106, 107, 125, 109, 124, 103, 126, 122, 97, 124, Field.AUTONUMOUT};
    }

    public HE(File file) throws FileNotFoundException {
        this.A01 = new FileOutputStream(file);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.A00) {
            return;
        }
        this.A00 = true;
        flush();
        try {
            this.A01.getFD().sync();
        } catch (IOException e4) {
            Log.w(A00(0, 10, 22), A00(10, 31, 54), e4);
        }
        this.A01.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        this.A01.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i10) throws IOException {
        this.A01.write(i10);
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr) throws IOException {
        this.A01.write(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr, int i10, int i11) throws IOException {
        this.A01.write(bArr, i10, i11);
    }
}
