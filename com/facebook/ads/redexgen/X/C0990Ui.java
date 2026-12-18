package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ui, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0990Ui implements GX {
    public static byte[] A00;
    public static final GW A01;
    public static final C0990Ui A02;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 107);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Field.MACROBUTTON, 2, 26, 26, 14, Field.CONTROL, 4, 24, 2, 5, 20, 18};
    }

    static {
        A01();
        A02 = new C0990Ui();
        A01 = new C0991Uj();
    }

    public C0990Ui() {
    }

    public /* synthetic */ C0990Ui(C0991Uj c0991Uj) {
        this();
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final Uri A7w() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final long ADF(C0630Gb c0630Gb) throws IOException {
        throw new IOException(A00(0, 12, 28));
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final void close() throws IOException {
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        throw new UnsupportedOperationException();
    }
}
