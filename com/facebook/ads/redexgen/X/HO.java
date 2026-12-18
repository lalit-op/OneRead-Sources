package com.facebook.ads.redexgen.X;

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hslf.record.RecordTypes;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class HO implements QG {
    public static byte[] A07;
    public static String[] A08 = {"Z3ZBH3trhaxMswGoeO0i3WMhBsCqcWgs", "P814sFImmOC", "INcscN3Z5kcfIuBeknVxelrdNm8ANoXs", "RvJjsajerkLdUat3TDI8NPR3DDSWtO", "ZLSXhw", "wxtWSqUF9a7Aw2d1StIocmcoa4QX", "58xAXbC3p", "Zj1UZNXOzFX"};
    public static final String A09;
    public InterfaceC04337r A00;
    public Executor A01;
    public boolean A02;
    public QL A03;
    public final QQ A04 = new C0669Hq();
    public final QV A05;
    public final QW A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final QF A01(QS qs) throws QT {
        String strA07 = A07(220, 7, 7);
        HttpURLConnection httpURLConnection = null;
        QF qfA05 = null;
        boolean z10 = false;
        try {
            try {
                this.A02 = false;
                HttpURLConnection httpURLConnectionA08 = A08(qs.A05(), KV.A04() ? A09() : null);
                A0H(httpURLConnectionA08, qs);
                A0G(httpURLConnectionA08, qs);
                if (this.A06.A8o()) {
                    this.A06.A9R(httpURLConnectionA08, qs.A06());
                }
                httpURLConnectionA08.connect();
                this.A02 = true;
                Set<String> setA01 = this.A03.A01();
                Set<String> setA02 = this.A03.A02();
                boolean z11 = (setA01 == null || setA01.isEmpty()) ? false : true;
                if (setA02 != null && !setA02.isEmpty()) {
                    z10 = true;
                }
                if ((httpURLConnectionA08 instanceof HttpsURLConnection) && (z11 || z10)) {
                    try {
                        QX.A03((HttpsURLConnection) httpURLConnectionA08, setA01, setA02);
                    } catch (CertificateException e4) {
                        this.A00.A9V(strA07, C04347s.A1y, new C04357t(e4));
                    } catch (Exception e10) {
                        this.A00.A9V(strA07, C04347s.A1x, new C04357t(e10));
                    }
                }
                if (httpURLConnectionA08.getDoOutput() && qs.A06() != null) {
                    A00(httpURLConnectionA08, qs.A06());
                }
                QF qfA06 = httpURLConnectionA08.getDoInput() ? A06(httpURLConnectionA08) : new HR(httpURLConnectionA08, null);
                if (this.A06.A8o()) {
                    this.A06.A9S(qfA06);
                }
                httpURLConnectionA08.disconnect();
                return qfA06;
            } catch (Exception e11) {
                try {
                    try {
                        qfA05 = A05(null);
                        if (qfA05 == null || qfA05.A7m() <= 0) {
                            throw new QT(e11, qfA05);
                        }
                        if (this.A06.A8o()) {
                            this.A06.A9S(qfA05);
                        }
                        if (0 != 0) {
                            httpURLConnection.disconnect();
                        }
                        return qfA05;
                    } catch (Throwable unused) {
                        if (qfA05 == null || qfA05.A7m() <= 0) {
                            throw new QT(e11, qfA05);
                        }
                        if (this.A06.A8o()) {
                            this.A06.A9S(qfA05);
                        }
                        if (0 != 0) {
                            httpURLConnection.disconnect();
                        }
                        return qfA05;
                    }
                } catch (Exception unused2) {
                    Log.e(getClass().getSimpleName(), A07(ShapeTypes.WEDGE_RECT_CALLOUT, 13, 53), e11);
                    if (qfA05 == null || qfA05.A7m() <= 0) {
                        throw new QT(e11, qfA05);
                    }
                    if (this.A06.A8o()) {
                        this.A06.A9S(qfA05);
                    }
                    if (0 != 0) {
                        httpURLConnection.disconnect();
                    }
                    return qfA05;
                }
            }
        } catch (Throwable th2) {
            if (this.A06.A8o()) {
                this.A06.A9S(qfA05);
            }
            if (0 != 0) {
                httpURLConnection.disconnect();
            }
            throw th2;
        }
    }

    public static String A07(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 93);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A07 = new byte[]{16, 18, Field.IMPORT, 58, Field.SHAPE, Field.IMPORT, Field.AUTONUMLGL, 74, Field.FORMCHECKBOX, 14, 74, Field.NOTEREF, 15, 76, Field.LISTNUM, Field.ADDRESSBLOCK, Field.INCLUDEPICTURE, 15, 14, Field.FORMCHECKBOX, Field.ADDRESSBLOCK, 14, 64, Field.SECTION, Field.LISTNUM, 14, Field.AUTOTEXT, 14, Field.HYPERLINK, Field.AUTOTEXT, Field.SECTIONPAGES, Field.FORMCHECKBOX, 74, 14, 123, 124, 98, 14, Field.SECTION, Field.NOTEREF, 14, Field.GREETINGLINE, 102, 106, 9, 30, 106, 119, 106, Field.NUMCHARS, 16, 98, 100, 16, 13, 16, Field.IMPORT, 59, 111, 105, 98, 114, 117, 124, 59, Field.ADDIN, 17, 59, Field.GOTOBUTTON, Field.BARCODE, Field.DDEAUTO, Field.DDE, 59, 58, Field.GREETINGLINE, 42, Field.IMPORT, Field.MACROBUTTON, 59, Field.GREETINGLINE, Field.INCLUDEPICTURE, Field.GREETINGLINE, 1, Field.QUOTE, Field.GOTOBUTTON, Field.GOTOBUTTON, Field.GLOSSARY, Field.DATA, 33, 102, Field.GOTOBUTTON, Field.DDEAUTO, Field.QUOTE, 102, Field.DDEAUTO, Field.GOTOBUTTON, Field.GOTOBUTTON, Field.AUTONUM, 102, Field.AUTONUMOUT, Field.QUOTE, Field.AUTONUMLGL, Field.AUTONUM, 41, Field.DATA, Field.AUTONUMLGL, Field.QUOTE, 102, Field.GOTOBUTTON, Field.GLOSSARY, 43, Field.QUOTE, 34, 102, 41, Field.MACROBUTTON, Field.GOTOBUTTON, Field.ASK, 13, Field.NUMCHARS, 31, 7, 26, 3, Field.NOTEREF, 13, 26, 26, 7, 26, 34, Field.QUOTE, Field.EQ, Field.LISTNUM, Field.AUTOTEXT, 122, 107, 107, 119, 114, 120, 122, 111, 114, 116, 117, Field.AUTONUMOUT, 99, Field.AUTONUM, 108, 108, 108, Field.AUTONUM, 125, 116, 105, 118, Field.AUTONUM, 110, 105, 119, 126, 117, 120, 116, 127, 126, 127, 32, 120, 115, 122, 105, 104, 126, 111, Field.ASK, 78, Field.AUTOTEXT, Field.ADDRESSBLOCK, Field.AUTONUM, Field.QUOTE, Field.GLOSSARY, Field.SYMBOL, Field.USERADDRESS, 32, 108, 97, Field.FILLIN, 108, 97, Field.PAGEREF, 24, 4, 4, 0, Field.GREETINGLINE, 0, 2, 31, 8, 9, 56, 31, 3, 4, 127, 99, 99, 103, Field.SYMBOL, 103, 101, 120, 111, 110, Field.FORMCHECKBOX, 120, 101, 99, Field.AUTONUMOUT, Field.BARCODE, Field.DDEAUTO, Field.DDE, Field.AUTONUMLGL, Field.DATA, Field.EQ};
    }

    /* JADX WARN: Code duplicated, block: B:66:0x017f A[PHI: r16 r18
  0x017f: PHI (r16v4 long) = (r16v1 long), (r16v5 long) binds: [B:70:0x01a8, B:65:0x017d] A[DONT_GENERATE, DONT_INLINE]
  0x017f: PHI (r18v3 long) = (r18v0 long), (r18v4 long) binds: [B:70:0x01a8, B:65:0x017d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x01ab A[PHI: r16 r18
  0x01ab: PHI (r16v2 long) = (r16v1 long), (r16v5 long) binds: [B:70:0x01a8, B:65:0x017d] A[DONT_GENERATE, DONT_INLINE]
  0x01ab: PHI (r18v1 long) = (r18v0 long), (r18v4 long) binds: [B:70:0x01a8, B:65:0x017d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final QF A0J(QS qs) throws QT {
        long j10;
        long j11;
        long length;
        int i10 = 0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iA01 = qs.A02().A01();
        long jA03 = qs.A02().A03();
        long jCurrentTimeMillis2 = System.currentTimeMillis() + ((long) qs.A02().A04());
        while (true) {
            if (i10 < iA01) {
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                if (A08[5].length() != 28) {
                    throw new RuntimeException();
                }
                String[] strArr = A08;
                strArr[1] = "w7CndVwumsN";
                strArr[7] = "Wx3tR5uVNB4";
                if (jCurrentTimeMillis2 > jCurrentTimeMillis3) {
                    try {
                        if (this.A06.A8o()) {
                            String str = (i10 + 1) + A07(37, 4, ShapeTypes.ACCENT_BORDER_CALLOUT_2) + iA01 + A07(56, 9, 70) + qs.A05();
                        }
                        jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            QF qfA01 = A01(qs);
                            if (qfA01 != null) {
                                this.A00.A9M(jCurrentTimeMillis, System.currentTimeMillis() - jCurrentTimeMillis, qfA01.A5r().length, qs.A04 == null ? 0L : qs.A04.length, qfA01.A7m(), null);
                                return qfA01;
                            }
                            continue;
                        } catch (QT e4) {
                            e = e4;
                            if (!A0I(e, jCurrentTimeMillis, qs) || i10 >= iA01 - 1) {
                                if (this.A05.AAy(e)) {
                                    int i11 = iA01 - 1;
                                    if (A08[5].length() != 28) {
                                        throw new RuntimeException();
                                    }
                                    String[] strArr2 = A08;
                                    strArr2[1] = "byRTCgSwX4E";
                                    strArr2[7] = "1qAS9DeUF79";
                                    if (i10 < i11) {
                                        if (jA03 > 0) {
                                            try {
                                                Thread.sleep(jA03);
                                            } catch (InterruptedException e10) {
                                                this.A00.A9M(jCurrentTimeMillis, System.currentTimeMillis() - jCurrentTimeMillis, 0L, qs.A04 != null ? qs.A04.length : 0L, 0, e10);
                                                throw e;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                                QF qfA00 = e.A00();
                                this.A00.A9M(jCurrentTimeMillis, System.currentTimeMillis() - jCurrentTimeMillis, (qfA00 == null || qfA00.A5r() == null) ? 0L : qfA00.A5r().length, qs.A04 == null ? 0L : qs.A04.length, qfA00 == null ? 0 : qfA00.A7m(), e);
                                throw e;
                            }
                            continue;
                        }
                    } catch (QT e11) {
                        e = e11;
                    }
                    i10++;
                }
            }
            InterfaceC04337r interfaceC04337r = this.A00;
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            if (A08[5].length() != 28) {
                String[] strArr3 = A08;
                strArr3[1] = "pK5B8d9XgS0";
                strArr3[7] = "nl0pavHfqIj";
                j10 = jCurrentTimeMillis4 - jCurrentTimeMillis;
                j11 = 0;
                if (qs.A04 == null) {
                    length = 0;
                } else {
                    length = qs.A04.length;
                }
            } else {
                A08[5] = "wbeYbDMXnQaOc49X5RkZCGiI5zGi";
                j10 = jCurrentTimeMillis4 - jCurrentTimeMillis;
                j11 = 0;
                if (qs.A04 == null) {
                    length = 0;
                } else {
                    length = qs.A04.length;
                }
            }
            interfaceC04337r.A9M(jCurrentTimeMillis, j10, j11, length, 0, new TimeoutException(A07(82, 35, 27)));
            return null;
        }
    }

    static {
        A0A();
        A09 = QG.class.getSimpleName();
    }

    public HO(QL ql, InterfaceC04337r interfaceC04337r, Executor executor) {
        A0B();
        this.A03 = ql;
        this.A06 = new HM(ql.A04());
        final QW qw = this.A06;
        this.A05 = new AbstractC0661Hi(qw) { // from class: com.facebook.ads.redexgen.X.4S
        };
        this.A01 = executor;
        this.A00 = interfaceC04337r;
    }

    private final int A00(HttpURLConnection httpURLConnection, byte[] bArr) throws Exception {
        OutputStream outputStreamADK = null;
        try {
            outputStreamADK = this.A05.ADK(httpURLConnection);
            if (outputStreamADK != null) {
                this.A05.AGA(outputStreamADK, bArr);
            }
            return httpURLConnection.getResponseCode();
        } finally {
            if (outputStreamADK != null) {
                try {
                    outputStreamADK.close();
                } catch (Exception unused) {
                }
            }
        }
    }

    @Nullable
    private final QF A02(QS qs) {
        if (this.A03.A04()) {
            A0C(qs);
        }
        QF qfA01 = null;
        try {
            qfA01 = A01(qs);
            return qfA01;
        } catch (QT hre) {
            this.A05.AAy(hre);
            return qfA01;
        } catch (Exception e4) {
            this.A05.AAy(new QT(e4, qfA01));
            return qfA01;
        }
    }

    @Nullable
    private final QF A03(String str, QU qu, QO qo) {
        return A02(new C0653Ha(str, qu, qo));
    }

    @Nullable
    private final QF A04(String str, String str2, byte[] bArr, QO qo) {
        return A02(new HZ(str, null, str2, bArr, qo));
    }

    private final QF A05(HttpURLConnection httpURLConnection) throws Exception {
        InputStream errorStream = null;
        byte[] responseBody = null;
        try {
            errorStream = httpURLConnection.getErrorStream();
            if (errorStream != null) {
                responseBody = this.A05.ADw(errorStream);
            }
            return new HR(httpURLConnection, responseBody);
        } finally {
            if (errorStream != null) {
                try {
                    errorStream.close();
                } catch (Exception unused) {
                }
            }
        }
    }

    private final QF A06(HttpURLConnection httpURLConnection) throws Exception {
        InputStream inputStreamADJ = null;
        byte[] responseBody = null;
        try {
            inputStreamADJ = this.A05.ADJ(httpURLConnection);
            if (inputStreamADJ != null) {
                responseBody = this.A05.ADw(inputStreamADJ);
            }
            return new HR(httpURLConnection, responseBody);
        } finally {
            if (inputStreamADJ != null) {
                try {
                    inputStreamADJ.close();
                } catch (Exception unused) {
                }
            }
        }
    }

    private final HttpURLConnection A08(String str, @Nullable Proxy proxy) throws IOException {
        try {
            new URL(str);
            TrafficStats.setThreadStatsTag(RecordTypes.EscherClientTextbox);
            return this.A05.ADI(str, proxy);
        } catch (MalformedURLException e4) {
            throw new IllegalArgumentException(str + A07(18, 19, ShapeTypes.ACCENT_BORDER_CALLOUT_2), e4);
        }
    }

    public static Proxy A09() {
        Proxy proxy = Proxy.NO_PROXY;
        String property = System.getProperty(A07(192, 14, 45));
        String proxyAddress = System.getProperty(A07(206, 14, 74));
        int i10 = -1;
        if (proxyAddress != null) {
            try {
                i10 = Integer.parseInt(proxyAddress);
            } catch (NumberFormatException unused) {
                return proxy;
            }
        }
        boolean zIsEmpty = TextUtils.isEmpty(property);
        String[] strArr = A08;
        String portStr = strArr[0];
        if (portStr.charAt(28) == strArr[2].charAt(28)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[3] = "UW2PAxLqNCWQ7bdKo0A7Pw4nSyNkIv";
        strArr2[6] = "26yRDH09B";
        if (!zIsEmpty && i10 > 0 && i10 <= 65535) {
            return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(property, i10));
        }
        return proxy;
    }

    public static synchronized void A0B() {
        if (CookieHandler.getDefault() == null) {
            CookieHandler.setDefault(new CookieManager());
        }
    }

    private void A0C(QS qs) {
        StringBuilder sb2 = new StringBuilder(A07(ShapeTypes.CORNER_TABS, 10, 17));
        boolean zEquals = qs.A03().equals(QR.A06);
        String strA07 = A07(41, 1, 33);
        if (zEquals && qs.A06() != null) {
            sb2.append(A07(7, 5, 55));
            sb2.append(new String(qs.A06(), Charset.forName(A07(ShapeTypes.DOUBLE_WAVE, 5, 42))));
            sb2.append(strA07);
        }
        Map<String, String> mapA06 = qs.A02().A06();
        String[] strArr = A08;
        if (strArr[1].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[3] = "s0c02ga9sXqOOqZgqzjFkG4II3gfLx";
        strArr2[6] = "iECV1gT3x";
        for (Map.Entry<String, String> entry : mapA06.entrySet()) {
            sb2.append(A07(2, 5, 74));
            sb2.append(entry.getKey());
            sb2.append(A07(66, 1, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT));
            sb2.append(entry.getValue());
            sb2.append(strA07);
        }
        sb2.append(A07(0, 2, 109));
        sb2.append(qs.A05());
        sb2.append(strA07);
        String string = sb2.toString();
        A0E(string, 1, (string.length() / 4000) + 1);
    }

    private void A0D(QS qs, QH qh2) {
        QP executor = this.A04.A5m(this, qh2, this.A01);
        executor.A5K(qs);
        if (this.A03.A04()) {
            A0C(qs);
        }
    }

    private void A0E(String str, int i10, int i11) {
        String str2 = A09 + A07(12, 6, ShapeTypes.ACCENT_BORDER_CALLOUT_1) + i10 + A07(65, 1, 35) + i11;
        if (str.length() > 4000) {
            str.substring(0, 4000);
            A0E(str.substring(4000), i10 + 1, i11);
        }
    }

    private void A0F(String str, String str2, byte[] bArr, QH qh2, QO qo) {
        HZ req = new HZ(str, null, str2, bArr, qo);
        A0D(req, qh2);
    }

    private void A0G(HttpURLConnection httpURLConnection, QS qs) {
        Map<String, String> mapA06 = qs.A02().A06();
        QE qeA05 = qs.A02().A05();
        for (String str : mapA06.keySet()) {
            httpURLConnection.setRequestProperty(str, mapA06.get(str));
        }
        if (qeA05 != null) {
            Map<String, String> mapA5Y = qeA05.A5Y(this.A03.A03());
            for (String str2 : mapA5Y.keySet()) {
                httpURLConnection.setRequestProperty(str2, mapA5Y.get(str2));
            }
        }
    }

    private final void A0H(HttpURLConnection httpURLConnection, QS qs) throws IOException {
        QO qoA02 = qs.A02();
        httpURLConnection.setConnectTimeout(qoA02.A00());
        httpURLConnection.setReadTimeout(qoA02.A02());
        this.A05.ADa(httpURLConnection, qs.A03(), qs.A04());
    }

    private final boolean A0I(Throwable th2, long j10, QS qs) {
        QO qoA02 = qs.A02();
        long elapsedTime = (System.currentTimeMillis() - j10) + 10;
        if (this.A06.A8o()) {
            String str = A07(67, 15, 35) + elapsedTime + A07(42, 7, 23) + qoA02.A00() + A07(49, 7, 109) + qoA02.A02();
        }
        if (this.A02) {
            return elapsedTime >= ((long) qoA02.A02());
        }
        long jA00 = qoA02.A00();
        if (A08[5].length() != 28) {
            throw new RuntimeException();
        }
        String[] strArr = A08;
        strArr[3] = "UT6xnSlzbr9JaeC9T1uoRQiwoDXC3Y";
        strArr[6] = "g5URFCrsk";
        return elapsedTime >= jA00;
    }

    public final QL A0K() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.QG
    @Nullable
    @Deprecated
    public final QF ADS(String str, Map<String, String> parameters) {
        return A03(str, new QU(parameters), this.A03.A00());
    }

    @Override // com.facebook.ads.redexgen.X.QG
    @Nullable
    @Deprecated
    public final QF ADT(String str, byte[] bArr) {
        return A04(str, A07(ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS, 47, 70), bArr, this.A03.A00());
    }

    @Override // com.facebook.ads.redexgen.X.QG
    public final void ADU(String str, byte[] bArr, QH qh2) {
        A0F(str, A07(ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS, 47, 70), bArr, qh2, this.A03.A00());
    }
}
