package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class UU implements GX {
    public static byte[] A0L;
    public static String[] A0M = {"BZiYu5nwNf87X3b9kN", "UgTeeMN2jxyMd9Kylf", "PJ", "CPqLt3pCFfCSwfi", "XN4Dvc1", "tWEaaCCiJhgiXtacO5se5vgeqa", "S002dfR", "J7ycXdK5d"};
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public Uri A05;
    public Uri A06;
    public GX A07;
    public H1 A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public final GX A0D;
    public final GX A0E;
    public final GX A0F;
    public final InterfaceC0650Gx A0G;

    @Nullable
    public final InterfaceC0652Gz A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0L, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 35);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A0L = new byte[]{-92, -93, 120, -106, -104, -99, -102, -103, 119, -82, -87, -102, -88, -121, -102, -106, -103};
    }

    static {
        A06();
    }

    public UU(InterfaceC0650Gx interfaceC0650Gx, GX gx, GX gx2, @Nullable GV gv, int i10, @Nullable InterfaceC0652Gz interfaceC0652Gz) {
        this.A0G = interfaceC0650Gx;
        this.A0D = gx2;
        this.A0I = (i10 & 1) != 0;
        this.A0K = (i10 & 2) != 0;
        this.A0J = (i10 & 4) != 0;
        this.A0F = gx;
        if (gv != null) {
            this.A0E = new UX(gx, gv);
        } else {
            this.A0E = null;
        }
        this.A0H = interfaceC0652Gz;
    }

    private int A00(C0630Gb c0630Gb) {
        if (this.A0K) {
            boolean z10 = this.A0C;
            String[] strArr = A0M;
            if (strArr[3].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[3] = "r97zDVaaptRGknr";
            strArr2[6] = "AimjfMN";
            if (z10) {
                if (A0M[7].length() != 14) {
                    A0M[7] = "lgdHkpCnxjAeRqVRog4eGXXV3TVVS";
                    return 0;
                }
                A0M[4] = "GvTYan8nqvP";
                return 0;
            }
        }
        if (this.A0J && c0630Gb.A02 == -1) {
            return 1;
        }
        return -1;
    }

    public static Uri A01(InterfaceC0650Gx interfaceC0650Gx, String str, Uri uri) {
        H7 contentMetadata = interfaceC0650Gx.A6F(str);
        Uri uriA01 = H8.A01(contentMetadata);
        return uriA01 == null ? uri : uriA01;
    }

    private void A03() throws IOException {
        GX gx = this.A07;
        if (gx == null) {
            return;
        }
        try {
            gx.close();
            this.A07 = null;
            this.A0A = false;
            H1 h10 = this.A08;
            if (A0M[5].length() != 26) {
                throw new RuntimeException();
            }
            String[] strArr = A0M;
            strArr[3] = "f78PdfdQFRIsoy9";
            strArr[6] = "Xl8bArW";
            if (h10 != null) {
                this.A0G.AE8(h10);
                this.A08 = null;
            }
        } catch (Throwable th2) {
            this.A07 = null;
            this.A0A = false;
            H1 h11 = this.A08;
            if (h11 != null) {
                this.A0G.AE8(h11);
                this.A08 = null;
            }
            throw th2;
        }
    }

    private void A04() {
        if (this.A0H != null && this.A04 > 0) {
            this.A0G.A5y();
            throw new NullPointerException(A02(0, 17, 18));
        }
    }

    private void A05() throws IOException {
        this.A01 = 0L;
        if (A0C()) {
            this.A0G.AEs(this.A09, this.A03);
        }
    }

    private void A07(IOException iOException) {
        if (A0A() || (iOException instanceof C0648Gv)) {
            this.A0C = true;
        }
    }

    private void A08(boolean z10) throws IOException {
        H1 h1AFP;
        long jMin;
        C0630Gb c0630Gb;
        GX nextDataSource;
        long j10;
        if (this.A0B) {
            h1AFP = null;
        } else if (this.A0I) {
            try {
                h1AFP = this.A0G.AFP(this.A09, this.A03);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            h1AFP = this.A0G.AFQ(this.A09, this.A03);
        }
        if (h1AFP == null) {
            nextDataSource = this.A0F;
            c0630Gb = new C0630Gb(this.A06, this.A03, this.A01, this.A09, this.A00);
        } else if (h1AFP.A05) {
            Uri uriFromFile = Uri.fromFile(h1AFP.A03);
            long filePosition = this.A03 - h1AFP.A02;
            long length = h1AFP.A01 - filePosition;
            long j11 = this.A01;
            if (j11 != -1) {
                length = Math.min(length, j11);
            }
            c0630Gb = new C0630Gb(uriFromFile, this.A03, filePosition, length, this.A09, this.A00);
            nextDataSource = this.A0D;
        } else {
            if (h1AFP.A02()) {
                jMin = this.A01;
            } else {
                jMin = h1AFP.A01;
                long length2 = this.A01;
                if (length2 != -1) {
                    jMin = Math.min(jMin, length2);
                }
            }
            c0630Gb = new C0630Gb(this.A06, this.A03, jMin, this.A09, this.A00);
            if (this.A0E != null) {
                nextDataSource = this.A0E;
            } else {
                nextDataSource = this.A0F;
                this.A0G.AE8(h1AFP);
                h1AFP = null;
            }
        }
        if (!this.A0B && nextDataSource == this.A0F) {
            j10 = this.A03 + 102400;
        } else {
            j10 = Long.MAX_VALUE;
        }
        this.A02 = j10;
        if (z10) {
            HD.A04(A09());
            if (nextDataSource == this.A0F) {
                return;
            }
            try {
                A03();
            } catch (Throwable th2) {
                if (h1AFP.A01()) {
                    this.A0G.AE8(h1AFP);
                }
                throw th2;
            }
        }
        if (h1AFP != null && h1AFP.A01()) {
            this.A08 = h1AFP;
        }
        this.A07 = nextDataSource;
        this.A0A = c0630Gb.A02 == -1;
        long jADF = nextDataSource.ADF(c0630Gb);
        H9 h10 = new H9();
        if (this.A0A) {
            if (A0M[2].length() != 2) {
                throw new RuntimeException();
            }
            A0M[7] = "GQ8HbidAJ3";
            if (jADF != -1) {
                this.A01 = jADF;
                H8.A05(h10, this.A03 + this.A01);
            }
        }
        if (A0B()) {
            this.A05 = this.A07.A7w();
            if (true ^ this.A06.equals(this.A05)) {
                Uri uri = this.A05;
                if (A0M[5].length() != 26) {
                    H8.A06(h10, uri);
                } else {
                    A0M[4] = "mDcPGOd9V6d2O";
                    H8.A06(h10, uri);
                }
            } else {
                H8.A04(h10);
            }
        }
        if (A0C()) {
            this.A0G.A3Q(this.A09, h10);
        }
    }

    private boolean A09() {
        return this.A07 == this.A0F;
    }

    private boolean A0A() {
        return this.A07 == this.A0D;
    }

    private boolean A0B() {
        return !A0A();
    }

    private boolean A0C() {
        return this.A07 == this.A0E;
    }

    public static boolean A0D(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof GY) && ((GY) cause).A00 == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final Uri A7w() {
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final long ADF(C0630Gb c0630Gb) throws IOException {
        try {
            this.A09 = H3.A02(c0630Gb);
            this.A06 = c0630Gb.A04;
            this.A05 = A01(this.A0G, this.A09, this.A06);
            this.A00 = c0630Gb.A00;
            this.A03 = c0630Gb.A03;
            this.A0B = A00(c0630Gb) != -1;
            boolean z10 = this.A0B;
            long j10 = c0630Gb.A02;
            if (A0M[5].length() != 26) {
                throw new RuntimeException();
            }
            A0M[7] = "dSesbL2WrDww4Bz10U5v5xJMfaPPoRtG";
            if (j10 != -1 || this.A0B) {
                this.A01 = c0630Gb.A02;
            } else {
                this.A01 = this.A0G.A6E(this.A09);
                if (this.A01 != -1) {
                    this.A01 -= c0630Gb.A03;
                    if (this.A01 <= 0) {
                        throw new GY(0);
                    }
                }
            }
            A08(false);
            return this.A01;
        } catch (IOException e4) {
            A07(e4);
            throw e4;
        }
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final void close() throws IOException {
        this.A06 = null;
        this.A05 = null;
        A04();
        try {
            A03();
        } catch (IOException e4) {
            A07(e4);
            throw e4;
        }
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        if (this.A01 == 0) {
            return -1;
        }
        try {
            if (this.A03 >= this.A02) {
                A08(true);
            }
            int i12 = this.A07.read(bArr, i10, i11);
            if (i12 != -1) {
                if (A0A()) {
                    this.A04 += (long) i12;
                }
                this.A03 += (long) i12;
                if (this.A01 != -1) {
                    this.A01 -= (long) i12;
                }
            } else if (this.A0A) {
                A05();
            } else if (this.A01 > 0 || this.A01 == -1) {
                A03();
                A08(false);
                return read(bArr, i10, i11);
            }
            return i12;
        } catch (IOException e4) {
            if (this.A0A && A0D(e4)) {
                A05();
                return -1;
            }
            A07(e4);
            throw e4;
        }
    }
}
