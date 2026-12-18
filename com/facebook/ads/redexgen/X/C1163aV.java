package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1163aV implements C0K {
    public static String A07;
    public static byte[] A08;
    public static String[] A09 = {"0sQYFfkZHHeVMKUBSEw8nV", "OMjsYZjecgzBPFsO2qu9DXSbxh5JXpo7", "UT2rHb55ERwVxNOqpRWPVvfe1UkWVyPP", "dnZnJ0uYb7k8tLcQy7f3QyFDUQrwjEiR", "oxpcdWRNT0kUjhHWpmvIkR5l", "M5dLDfrAE2TxcxVuZGCd0hZ7u7RiqVG3", "YVmAwTI", "30bRwIya64cDsyZ9K4ZP4bQrXzvqCneG"};
    public int A00;
    public InputStream A01;
    public HttpURLConnection A02;
    public final String A03;
    public volatile int A04;
    public volatile int A05;

    @Nullable
    public volatile String A06;

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            byte b10 = (byte) ((bArrCopyOfRange[i13] - i12) - 93);
            if (A09[7].charAt(10) == 'N') {
                throw new RuntimeException();
            }
            A09[3] = "xmylGJpTyqy6yVXTtCE3KaogQJsBWdto";
            bArrCopyOfRange[i13] = b10;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A08 = new byte[]{-65, 8, 18, -65, 8, 13, 19, 4, 17, 17, 20, 15, 19, 4, 3, -65, 19, 14, -65, -45, 42, Field.NUMCHARS, Field.FILLIN, Field.NUMWORDS, -45, 34, 25, 25, Field.ASK, 24, Field.FILLIN, -45, -19, -31, 36, 48, Field.GLOSSARY, Field.AUTONUMLGL, Field.ASK, Field.GLOSSARY, Field.AUTONUMLGL, -18, Field.DDE, Field.ASK, Field.GLOSSARY, Field.DATA, Field.AUTONUMLGL, 41, -5, -31, -100, -84, -110, -43, -31, -32, -32, -41, -43, -26, -37, -31, -32, -110, -37, -27, -110, -45, -44, -27, -41, -32, -26, -109, 8, Field.AUTONUMOUT, Field.MACROBUTTON, Field.SYMBOL, 42, Field.MACROBUTTON, Field.SYMBOL, -27, Field.DDEAUTO, Field.MACROBUTTON, 43, Field.AUTONUMOUT, -27, 43, Field.AUTONUMOUT, Field.IMPORT, -27, Field.PAGEREF, -1, 44, 44, 41, 44, -38, 30, Field.QUOTE, Field.DDE, 29, 41, Field.DATA, Field.DATA, 31, 29, Field.DDEAUTO, Field.QUOTE, Field.DATA, 33, -38, 2, Field.DDEAUTO, Field.DDEAUTO, 42, 15, 44, Field.ASK, -3, 41, Field.DATA, Field.DATA, 31, 29, Field.DDEAUTO, Field.QUOTE, 41, Field.DATA, -17, Field.NUMCHARS, Field.NUMCHARS, 25, Field.NUMCHARS, -54, 16, 15, 30, 13, 18, 19, 24, 17, -54, 19, 24, 16, 25, -54, 16, Field.NUMCHARS, 25, 23, -54, -31, 14, 14, 11, 14, -68, 11, 12, 1, 10, 5, 10, 3, -68, -1, 11, 10, 10, 1, -1, 16, 5, 11, 10, -68, 2, 11, 14, -68, 10, Field.IMPORT, Field.IMPORT, Field.AUTONUMOUT, Field.IMPORT, -27, Field.IMPORT, 42, Field.ASK, 41, Field.DDEAUTO, Field.MACROBUTTON, 44, -27, 41, Field.ASK, Field.SYMBOL, Field.ASK, -27, 43, Field.IMPORT, Field.AUTONUMOUT, Field.GOTOBUTTON, -27, -50, -6, -6, -10, -37, -8, -14, -39, -11, -5, -8, -23, -21, 1, -5, -8, -14, -61, -83, -38, -3, -15, -17, 2, -9, -3, -4, 18, Field.MACROBUTTON, Field.DATA, Field.EQ, -29, Field.ASK, Field.GOTOBUTTON, Field.EQ, Field.EQ, Field.DATA, Field.ASK, Field.IMPORT, 44, Field.GOTOBUTTON, Field.EQ, -29, -21, -6, 7, 0, -2, -53, -34, -38, -35, -103, -36, -24, -25, -19, -34, -25, -19, -103, -30, -25, -33, -24, -103, -33, -21, -24, -26, -103, 15, 34, 30, 33, Field.ASK, 43, 36, -35, 48, 44, Field.GOTOBUTTON, Field.GLOSSARY, 32, 34, -35, Field.NUMWORDS, Field.AUTONUM, Field.AUTONUM, -25, Field.AUTONUMOUT, Field.DATA, Field.AUTONUMLGL, 64, -25, Field.SYMBOL, 44, 43, 48, Field.SYMBOL, 44, 42, 59, 58, 1, -25, -9, -47, -73, 4, 0, 4, -4, -47, -73, Field.USERADDRESS, Field.DOCPROPERTY, 80, Field.SECTION, Field.AUTOTEXT, 25, Field.EQ};
    }

    static {
        A04();
        A07 = C1163aV.class.getSimpleName();
    }

    public C1163aV(String str) {
        this(str, C0I.A01(str));
    }

    public C1163aV(String str, int i10) {
        this(str);
        this.A00 = i10;
    }

    public C1163aV(String str, @Nullable String str2) {
        this.A05 = Integer.MIN_VALUE;
        this.A00 = -1;
        this.A03 = (String) C0J.A00(str);
        this.A06 = str2;
    }

    private int A00(HttpURLConnection httpURLConnection, int i10, int i11) throws IOException {
        int contentLength = httpURLConnection.getContentLength();
        if (i11 == 200) {
            return contentLength;
        }
        return i11 == 206 ? contentLength + i10 : this.A05;
    }

    private HttpURLConnection A02(int i10, int i11) throws C1165aX, IOException {
        String strA01;
        HttpURLConnection httpURLConnection;
        int code;
        int i12 = 0;
        String headerField = this.A03;
        do {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(A01(234, 16, 102));
            if (i10 > 0) {
                strA01 = A01(19, 13, 86) + i10;
            } else {
                strA01 = A01(0, 0, 78);
            }
            sb2.append(strA01);
            sb2.append(A01(15, 4, 66));
            sb2.append(headerField);
            sb2.toString();
            httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
            if (i10 > 0) {
                httpURLConnection.setRequestProperty(A01(250, 5, 60), A01(322, 6, ShapeTypes.VERTICAL_SCROLL) + i10 + A01(50, 1, 18));
            }
            if (i11 > 0) {
                httpURLConnection.setConnectTimeout(i11);
                httpURLConnection.setReadTimeout(i11);
            }
            int code2 = httpURLConnection.getResponseCode();
            this.A04 = code2;
            String[] strArr = A09;
            String url = strArr[1];
            String str = strArr[5];
            int iCharAt = url.charAt(4);
            int redirectCount = str.charAt(4);
            if (iCharAt == redirectCount) {
                throw new RuntimeException();
            }
            String[] strArr2 = A09;
            strArr2[2] = "PLgwygtF0FJvu0SiSas8utQP577qcxnM";
            strArr2[0] = "YPLv6eSsZkmOoYsRk43xhT";
            code = (code2 == 301 || code2 == 302 || code2 == 303) ? 1 : 0;
            if (code != 0) {
                headerField = httpURLConnection.getHeaderField(A01(226, 8, 49));
                i12++;
                httpURLConnection.disconnect();
            }
            if (i12 > 5) {
                String url2 = A01(293, 20, 106) + i12;
                throw new C1165aX(url2);
            }
        } while (code != 0);
        return httpURLConnection;
    }

    private void A03() throws C1165aX {
        String str = A01(FunctionEval.FunctionID.EXTERNAL_FUNC, 23, 28) + this.A03;
        HttpURLConnection httpURLConnectionA02 = null;
        InputStream inputStream = null;
        try {
            try {
                httpURLConnectionA02 = A02(0, Constants.CP_MAC_ROMAN);
                this.A05 = httpURLConnectionA02.getContentLength();
                this.A06 = httpURLConnectionA02.getContentType();
                inputStream = httpURLConnectionA02.getInputStream();
                Log.i(A07, A01(74, 18, 104) + this.A03 + A01(313, 9, 58) + this.A06 + A01(32, 18, 100) + this.A05);
                C0I.A05(inputStream);
            } catch (IOException e4) {
                Log.e(A07, A01(129, 25, 77) + this.A03, e4);
                C0I.A05(inputStream);
                if (httpURLConnectionA02 == null) {
                    return;
                }
            }
            httpURLConnectionA02.disconnect();
        } catch (Throwable th2) {
            C0I.A05(inputStream);
            if (httpURLConnectionA02 != null) {
                httpURLConnectionA02.disconnect();
            }
            throw th2;
        }
    }

    private final void A05(int i10, int i11) throws C1165aX {
        try {
            this.A02 = A02(i10, i11);
            this.A06 = this.A02.getContentType();
            this.A01 = new BufferedInputStream(this.A02.getInputStream(), 8192);
            this.A05 = A00(this.A02, i10, this.A02.getResponseCode());
        } catch (IOException e4) {
            throw new C1165aX(A01(ShapeTypes.FLOW_CHART_MAGNETIC_TAPE, 29, 63) + this.A03 + A01(19, 13, 86) + i10, e4);
        }
    }

    public final int A06() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.C0K
    public final void ADG(int i10) throws C1165aX {
        A05(i10, this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.C0K
    public final void close() throws C1165aX {
        HttpURLConnection httpURLConnection = this.A02;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (NullPointerException e4) {
                throw new C1165aX(A01(92, 37, 93), e4);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.C0K
    public final synchronized int length() throws C1165aX {
        if (this.A05 == Integer.MIN_VALUE) {
            A03();
        }
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.C0K
    public final int read(byte[] bArr) throws C1165aX {
        InputStream inputStream = this.A01;
        String strA01 = A01(ShapeTypes.SQUARE_TABS, 24, 104);
        if (inputStream != null) {
            try {
                return inputStream.read(bArr, 0, bArr.length);
            } catch (InterruptedIOException e4) {
                throw new FP(A01(278, 15, 96) + this.A03 + A01(0, 15, 66), e4);
            } catch (IOException e10) {
                throw new C1165aX(strA01 + this.A03, e10);
            }
        }
        throw new C1165aX(strA01 + this.A03 + A01(51, 23, 21));
    }

    public final String toString() {
        return A01(207, 19, 41) + this.A03 + A01(328, 1, 87);
    }
}
