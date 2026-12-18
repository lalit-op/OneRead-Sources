package com.facebook.ads.redexgen.X;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Up, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0997Up implements GX {
    public static byte[] A07;
    public static String[] A08 = {"LByWpbEPJA", "7zBd1gTQe", "KuygTrv8nulqhNSWOngA1uKtSEuZHgRN", "Njgdt1gsnhQwK4o", "BeNPg2roj36bAWsP0", "RQRmVWofVgKwOSOG8v2k1lAFTXU782LE", "P3wGsXlJvJ2cmEHDxz1oaqJg", "cQN91p4HTGgxD32"};
    public long A00;
    public AssetFileDescriptor A01;
    public Uri A02;
    public FileInputStream A03;
    public boolean A04;
    public final ContentResolver A05;

    @Nullable
    public final InterfaceC0646Gt<? super C0997Up> A06;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 104);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A07 = new byte[]{77, 97, 123, 98, 106, Field.DDEAUTO, 96, 97, 122, Field.DDEAUTO, 97, 126, 107, 96, Field.DDEAUTO, 104, 103, 98, 107, Field.DDEAUTO, 106, 107, 125, 109, 124, 103, 126, 122, 97, 124, Field.DDEAUTO, 104, 97, 124, Field.AUTONUMOUT, Field.DDEAUTO, Field.HYPERLINK};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.GX
    public final long ADF(C0630Gb c0630Gb) throws GT {
        try {
            this.A02 = c0630Gb.A04;
            this.A01 = this.A05.openAssetFileDescriptor(this.A02, A00(36, 1, 66));
            if (this.A01 == null) {
                throw new FileNotFoundException(A00(0, 36, 102) + this.A02);
            }
            this.A03 = new FileInputStream(this.A01.getFileDescriptor());
            long startOffset = this.A01.getStartOffset();
            long jSkip = this.A03.skip(c0630Gb.A03 + startOffset) - startOffset;
            if (jSkip != c0630Gb.A03) {
                throw new EOFException();
            }
            if (c0630Gb.A02 != -1) {
                this.A00 = c0630Gb.A02;
            } else {
                long length = this.A01.getLength();
                if (length == -1) {
                    FileChannel channel = this.A03.getChannel();
                    long size = channel.size();
                    String[] strArr = A08;
                    if (strArr[1].length() == strArr[6].length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A08;
                    strArr2[2] = "ZOfHAmAWJX5pJEi0XoTa1dVVgOd6YLFw";
                    strArr2[5] = "BNJV7CO85XsTSUaaCroG1RkXqOi2MRrB";
                    this.A00 = size != 0 ? size - channel.position() : -1L;
                } else {
                    this.A00 = length - jSkip;
                }
            }
            this.A04 = true;
            InterfaceC0646Gt<? super C0997Up> interfaceC0646Gt = this.A06;
            if (interfaceC0646Gt != null) {
                interfaceC0646Gt.ACq(this, c0630Gb);
            }
            long j10 = this.A00;
            if (A08[0].length() != 5) {
                String[] strArr3 = A08;
                strArr3[3] = "IKalqeLjsOflQFE";
                strArr3[7] = "C5G7QeDxBPO4Ary";
                return j10;
            }
            String[] strArr4 = A08;
            strArr4[2] = "A9FAyXx7k0lAX5DuMe4j1tS27D7mdYx1";
            strArr4[5] = "pxFzzQ5AhelwxeRCwadh1867RUZAq25p";
            return j10;
        } catch (IOException e4) {
            throw new GT(e4);
        }
    }

    static {
        A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gt != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.ContentDataSource> */
    public C0997Up(Context context, @Nullable InterfaceC0646Gt<? super C0997Up> interfaceC0646Gt) {
        this.A05 = context.getContentResolver();
        this.A06 = interfaceC0646Gt;
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final Uri A7w() {
        return this.A02;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x002f */
    /* JADX WARN: Bottom block not found for handler: all -> 0x006b */
    /* JADX WARN: Bottom block not found for handler: all -> 0x008e */
    @Override // com.facebook.ads.redexgen.X.GX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void close() throws com.facebook.ads.redexgen.X.GT {
        /*
            r5 = this;
            r4 = 0
            r5.A02 = r4
            r2 = 0
            java.io.FileInputStream r0 = r5.A03     // Catch: java.io.IOException -> L64 java.lang.Throwable -> L6b
            if (r0 == 0) goto Ld
            java.io.FileInputStream r0 = r5.A03     // Catch: java.io.IOException -> L64 java.lang.Throwable -> L6b
            r0.close()     // Catch: java.io.IOException -> L64 java.lang.Throwable -> L6b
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
            com.facebook.ads.redexgen.X.Gt<? super com.facebook.ads.redexgen.X.Up> r0 = r5.A06
            if (r0 == 0) goto L27
            r0.ACp(r5)
        L27:
            return
        L28:
            r1 = move-exception
            com.facebook.ads.redexgen.X.GT r0 = new com.facebook.ads.redexgen.X.GT     // Catch: java.lang.Throwable -> L2f
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L2f
            throw r0     // Catch: java.lang.Throwable -> L2f
        L2f:
            r3 = move-exception
            r5.A01 = r4
            boolean r0 = r5.A04
            if (r0 == 0) goto L5d
            r5.A04 = r2
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C0997Up.A08
            r0 = 1
            r1 = r2[r0]
            r0 = 6
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L5e
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C0997Up.A08
            java.lang.String r1 = "xSjl0idHJGlCsN8"
            r0 = 3
            r2[r0] = r1
            java.lang.String r1 = "4SXmw99RUzO7uRO"
            r0 = 7
            r2[r0] = r1
            com.facebook.ads.redexgen.X.Gt<? super com.facebook.ads.redexgen.X.Up> r0 = r5.A06
            if (r0 == 0) goto L5d
            r0.ACp(r5)
        L5d:
            throw r3
        L5e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L64:
            r1 = move-exception
            com.facebook.ads.redexgen.X.GT r0 = new com.facebook.ads.redexgen.X.GT     // Catch: java.lang.Throwable -> L6b
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L6b
            throw r0     // Catch: java.lang.Throwable -> L6b
        L6b:
            r1 = move-exception
            r5.A03 = r4
            android.content.res.AssetFileDescriptor r0 = r5.A01     // Catch: java.io.IOException -> L87 java.lang.Throwable -> L8e
            if (r0 == 0) goto L77
            android.content.res.AssetFileDescriptor r0 = r5.A01     // Catch: java.io.IOException -> L87 java.lang.Throwable -> L8e
            r0.close()     // Catch: java.io.IOException -> L87 java.lang.Throwable -> L8e
        L77:
            r5.A01 = r4
            boolean r0 = r5.A04
            if (r0 == 0) goto L86
            r5.A04 = r2
            com.facebook.ads.redexgen.X.Gt<? super com.facebook.ads.redexgen.X.Up> r0 = r5.A06
            if (r0 == 0) goto L86
            r0.ACp(r5)
        L86:
            throw r1
        L87:
            r1 = move-exception
            com.facebook.ads.redexgen.X.GT r0 = new com.facebook.ads.redexgen.X.GT     // Catch: java.lang.Throwable -> L8e
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L8e
            throw r0     // Catch: java.lang.Throwable -> L8e
        L8e:
            r1 = move-exception
            r5.A01 = r4
            boolean r0 = r5.A04
            if (r0 == 0) goto L9e
            r5.A04 = r2
            com.facebook.ads.redexgen.X.Gt<? super com.facebook.ads.redexgen.X.Up> r0 = r5.A06
            if (r0 == 0) goto L9e
            r0.ACp(r5)
        L9e:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0997Up.close():void");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    @Override // com.facebook.ads.redexgen.X.GX
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.A00;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e4) {
                throw new GT(e4);
            }
        }
        int i12 = this.A03.read(bArr, i10, i11);
        if (i12 == -1) {
            long j11 = this.A00;
            String[] strArr = A08;
            String str = strArr[3];
            String str2 = strArr[7];
            int length = str.length();
            int bytesRead = str2.length();
            if (length != bytesRead) {
                throw new RuntimeException();
            }
            A08[0] = "iixlGiSV2y9Sj4FhSzJ8n8KndyylS";
            if (j11 == -1) {
                return -1;
            }
            throw new GT(new EOFException());
        }
        long j12 = this.A00;
        if (A08[0].length() != 5) {
            A08[0] = "YPxf1aEs9O2Lc7g4LGclNCu";
            if (j12 != -1) {
                this.A00 = j12 - ((long) i12);
            }
        } else if (j12 != -1) {
            this.A00 = j12 - ((long) i12);
        }
        InterfaceC0646Gt<? super C0997Up> interfaceC0646Gt = this.A06;
        if (A08[4].length() != 17) {
            A08[0] = "Oz3XLfSc2A979xkKdF0NMgeVRm8";
            if (interfaceC0646Gt != null) {
                interfaceC0646Gt.AAS(this, i12);
            }
        } else {
            String[] strArr2 = A08;
            strArr2[1] = "uqZ1tM2xm";
            strArr2[6] = "4bkl7P4p23vj4jNsoeIfag2n";
            if (interfaceC0646Gt != null) {
                interfaceC0646Gt.AAS(this, i12);
            }
        }
        return i12;
    }
}
