package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class UY implements GX {
    public static byte[] A07;
    public static String[] A08 = {"CpiOlZ", "ukFexlYSIMwQqH0UvFPWGqG0YthdqpHq", "2yw2Gs2GC2jxZI0Hgcr1UjVZgWf7BNvx", "7SwPVGS0jIrCQlvIcpAA6U9bhm4jPR5r", "7pQ8HXcSNS6Xqd33VYljkiTEbCcLAkDq", "kKrkJSZnynA87WgMdnYScFfJH7qszUrQ", "lo5", "kH5jcAc5XMYXCXQVRoC"};
    public long A00;
    public AssetFileDescriptor A01;
    public Uri A02;
    public InputStream A03;
    public boolean A04;
    public final Resources A05;

    @Nullable
    public final InterfaceC0646Gt<? super UY> A06;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 71);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A07 = new byte[]{-9, 10, 24, 20, 26, 23, 8, 10, -59, 14, 9, 10, 19, 25, 14, 11, 14, 10, 23, -59, 18, 26, 24, 25, -59, 7, 10, -59, 6, 19, -59, 14, 19, 25, 10, 12, 10, 23, -45, 5, 2, -7, -48, 29, Field.PAGEREF, Field.QUOTE, 36, -48, Field.PAGEREF, Field.QUOTE, 21, -48, Field.QUOTE, 19, 24, 21, 29, 21, -48, 34, 17, Field.FILLIN, 34, 21, Field.QUOTE, 31, Field.PAGEREF, 34, 19, 21, 36, 19, 41, 36, 23, Field.PAGEREF, 33, Field.FILLIN, 36, 21, 23};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.GX
    public final long ADF(C0630Gb c0630Gb) throws C0645Gs {
        try {
            this.A02 = c0630Gb.A04;
            if (!TextUtils.equals(A00(70, 11, 107), this.A02.getScheme())) {
                throw new C0645Gs(A00(39, 31, 105));
            }
            try {
                this.A01 = this.A05.openRawResourceFd(Integer.parseInt(this.A02.getLastPathSegment()));
                this.A03 = new FileInputStream(this.A01.getFileDescriptor());
                this.A03.skip(this.A01.getStartOffset());
                if (this.A03.skip(c0630Gb.A03) < c0630Gb.A03) {
                    throw new EOFException();
                }
                if (c0630Gb.A02 != -1) {
                    this.A00 = c0630Gb.A02;
                } else {
                    long length = this.A01.getLength();
                    this.A00 = length != -1 ? length - c0630Gb.A03 : -1L;
                }
                this.A04 = true;
                InterfaceC0646Gt<? super UY> interfaceC0646Gt = this.A06;
                if (interfaceC0646Gt != null) {
                    interfaceC0646Gt.ACq(this, c0630Gb);
                }
                return this.A00;
            } catch (NumberFormatException unused) {
                throw new C0645Gs(A00(0, 39, 94));
            }
        } catch (IOException e4) {
            throw new C0645Gs(e4);
        }
    }

    static {
        A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gt != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.RawResourceDataSource> */
    public UY(Context context, @Nullable InterfaceC0646Gt<? super UY> interfaceC0646Gt) {
        this.A05 = context.getResources();
        this.A06 = interfaceC0646Gt;
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final Uri A7w() {
        return this.A02;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x002f */
    /* JADX WARN: Bottom block not found for handler: all -> 0x006a */
    @Override // com.facebook.ads.redexgen.X.GX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void close() throws com.facebook.ads.redexgen.X.C0645Gs {
        /*
            r5 = this;
            r4 = 0
            r5.A02 = r4
            r2 = 0
            java.io.InputStream r0 = r5.A03     // Catch: java.io.IOException -> L40 java.lang.Throwable -> L47
            if (r0 == 0) goto Ld
            java.io.InputStream r0 = r5.A03     // Catch: java.io.IOException -> L40 java.lang.Throwable -> L47
            r0.close()     // Catch: java.io.IOException -> L40 java.lang.Throwable -> L47
        Ld:
            r5.A03 = r4
            android.content.res.AssetFileDescriptor r0 = r5.A01     // Catch: java.io.IOException -> L28 java.lang.Throwable -> L2f
            if (r0 == 0) goto L18
            android.content.res.AssetFileDescriptor r0 = r5.A01     // Catch: java.io.IOException -> L28 java.lang.Throwable -> L2f
            r0.close()     // Catch: java.io.IOException -> L28 java.lang.Throwable -> L2f
        L18:
            r5.A01 = r4
            boolean r0 = r5.A04
            if (r0 == 0) goto L27
            r5.A04 = r2
            com.facebook.ads.redexgen.X.Gt<? super com.facebook.ads.redexgen.X.UY> r0 = r5.A06
            if (r0 == 0) goto L27
            r0.ACp(r5)
        L27:
            return
        L28:
            r1 = move-exception
            com.facebook.ads.redexgen.X.Gs r0 = new com.facebook.ads.redexgen.X.Gs     // Catch: java.lang.Throwable -> L2f
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L2f
            throw r0     // Catch: java.lang.Throwable -> L2f
        L2f:
            r1 = move-exception
            r5.A01 = r4
            boolean r0 = r5.A04
            if (r0 == 0) goto L3f
            r5.A04 = r2
            com.facebook.ads.redexgen.X.Gt<? super com.facebook.ads.redexgen.X.UY> r0 = r5.A06
            if (r0 == 0) goto L3f
            r0.ACp(r5)
        L3f:
            throw r1
        L40:
            r1 = move-exception
            com.facebook.ads.redexgen.X.Gs r0 = new com.facebook.ads.redexgen.X.Gs     // Catch: java.lang.Throwable -> L47
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L47
            throw r0     // Catch: java.lang.Throwable -> L47
        L47:
            r1 = move-exception
            r5.A03 = r4
            android.content.res.AssetFileDescriptor r0 = r5.A01     // Catch: java.io.IOException -> L63 java.lang.Throwable -> L6a
            if (r0 == 0) goto L53
            android.content.res.AssetFileDescriptor r0 = r5.A01     // Catch: java.io.IOException -> L63 java.lang.Throwable -> L6a
            r0.close()     // Catch: java.io.IOException -> L63 java.lang.Throwable -> L6a
        L53:
            r5.A01 = r4
            boolean r0 = r5.A04
            if (r0 == 0) goto L62
            r5.A04 = r2
            com.facebook.ads.redexgen.X.Gt<? super com.facebook.ads.redexgen.X.UY> r0 = r5.A06
            if (r0 == 0) goto L62
            r0.ACp(r5)
        L62:
            throw r1
        L63:
            r1 = move-exception
            com.facebook.ads.redexgen.X.Gs r0 = new com.facebook.ads.redexgen.X.Gs     // Catch: java.lang.Throwable -> L6a
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L6a
            throw r0     // Catch: java.lang.Throwable -> L6a
        L6a:
            r3 = move-exception
            r5.A01 = r4
            boolean r0 = r5.A04
            if (r0 == 0) goto L90
            r5.A04 = r2
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.UY.A08
            r0 = 2
            r1 = r1[r0]
            r0 = 29
            char r1 = r1.charAt(r0)
            r0 = 97
            if (r1 == r0) goto L91
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.UY.A08
            java.lang.String r1 = "1dLzNM8YJghYPUE3el087nYOwU1DEDce"
            r0 = 2
            r2[r0] = r1
            com.facebook.ads.redexgen.X.Gt<? super com.facebook.ads.redexgen.X.UY> r0 = r5.A06
            if (r0 == 0) goto L90
            r0.ACp(r5)
        L90:
            throw r3
        L91:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.UY.close():void");
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.A00;
        if (A08[3].charAt(24) == 'w') {
            throw new RuntimeException();
        }
        A08[0] = "oumASG";
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e4) {
                throw new C0645Gs(e4);
            }
        }
        int i12 = this.A03.read(bArr, i10, i11);
        if (i12 == -1) {
            if (this.A00 == -1) {
                return -1;
            }
            throw new C0645Gs(new EOFException());
        }
        long j11 = this.A00;
        if (j11 != -1) {
            this.A00 = j11 - ((long) i12);
        }
        InterfaceC0646Gt<? super UY> interfaceC0646Gt = this.A06;
        if (interfaceC0646Gt != null) {
            interfaceC0646Gt.AAS(this, i12);
        }
        return i12;
    }
}
