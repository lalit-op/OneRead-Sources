package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.As, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0510As implements InterfaceC0983Ub {
    public static byte[] A0G;
    public static String[] A0H = {"75NS6XWtOFaqvUAv70pmXpUOnNLqFC62", "xNyAW7YuQe6", "JhVZQGcu6MYhTGFRaY9NVeSWQV9pZEhG", "Kya4laZJ5Yz4z7ubQErhqHVe", "a5xQ9UmIIc2iWER6a0yqQZDBwnw5LxXI", "JNGHth9iM2AZaEQIUYfWNR2mTS", "R", "WvGanvqVoE"};
    public static final AtomicReference<byte[]> A0I;
    public static final Pattern A0J;
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public C0630Gb A04;
    public InputStream A05;
    public HttpURLConnection A06;
    public boolean A07;
    public final int A08;
    public final int A09;

    @Nullable
    public final C0635Gi A0A;
    public final C0635Gi A0B = new C0635Gi();

    @Nullable
    public final InterfaceC0646Gt<? super C0510As> A0C;

    @Nullable
    public final InterfaceC0657He<String> A0D;
    public final String A0E;
    public final boolean A0F;

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0G, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 57);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private HttpURLConnection A04(C0630Gb c0630Gb) throws IOException {
        URL url = new URL(c0630Gb.A04.toString());
        byte[] bArr = c0630Gb.A06;
        long j10 = c0630Gb.A03;
        long j11 = c0630Gb.A02;
        boolean zA02 = c0630Gb.A02(1);
        if (!this.A0F) {
            return A05(url, bArr, j10, j11, zA02, true);
        }
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (i10 > 20) {
                throw new NoRouteToHostException(A03(ShapeTypes.ELLIPSE_RIBBON_2, 20, 38) + i11);
            }
            HttpURLConnection httpURLConnectionA05 = A05(url, bArr, j10, j11, zA02, false);
            int responseCode = httpURLConnectionA05.getResponseCode();
            if (A0H[5].length() != 26) {
                throw new RuntimeException();
            }
            A0H[3] = "FxIBfHo5MrM4KwNe65t8Xtniv5kx6";
            if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && (bArr != null || (responseCode != 307 && responseCode != 308))) {
                return httpURLConnectionA05;
            }
            bArr = null;
            String headerField = httpURLConnectionA05.getHeaderField(A03(86, 8, 11));
            httpURLConnectionA05.disconnect();
            url = A06(url, headerField);
            i10 = i11;
        }
    }

    public static void A09() {
        A0G = new byte[]{3, 18, 48, 48, Field.AUTONUM, Field.QUOTE, Field.FILLIN, 126, 22, 61, 48, 60, Field.IMPORT, 58, 61, Field.AUTONUMOUT, Field.EQ, 29, Field.NUMCHARS, 6, 23, Field.NUMCHARS, 6, Field.SHAPE, Field.USERADDRESS, 23, Field.NUMCHARS, 21, 6, 26, 58, 22, 23, 13, Field.NUMCHARS, 23, 13, Field.ADVANCE, 43, 24, 23, 30, Field.NUMCHARS, Field.USERADDRESS, 31, Field.NUMCHARS, Field.NUMWORDS, 15, 22, 14, Field.GOTOBUTTON, 14, 14, 10, Field.USERADDRESS, Field.NUMWORDS, 14, Field.NUMWORDS, 41, 21, 15, 8, 25, 31, 117, 82, Field.SHAPE, Field.FORMDROPDOWN, 82, Field.AUTOTEXT, Field.DOCPROPERTY, Field.AUTOTEXT, Field.NOTEREF, Field.AUTOTEXTLIST, 82, Field.NOTEREF, Field.NUMCHARS, Field.ADVANCE, Field.AUTOTEXTLIST, Field.ADDRESSBLOCK, Field.HYPERLINK, Field.AUTOTEXTLIST, 78, Field.AUTOTEXT, Field.NUMCHARS, 103, 126, Field.ADDRESSBLOCK, Field.ADDIN, Field.FORMDROPDOWN, Field.FORMTEXT, Field.HTMLCONTROL, Field.ADDRESSBLOCK, Field.BIDIOUTLINE, Field.TOA, 114, 107, 107, Field.FILLIN, 107, 104, 100, 102, 115, 110, 104, 105, Field.FILLIN, 117, 98, 99, 110, 117, 98, 100, 115, 26, 5, 25, 30, 110, Field.ADDRESSBLOCK, 82, Field.HTMLCONTROL, Field.AUTOTEXTLIST, Field.MERGESEQ, 112, 112, Field.BARCODE, 114, 126, 113, 102, Field.BARCODE, 109, 122, 123, 118, 109, 122, 124, 107, 108, Field.PAGEREF, Field.BARCODE, Field.DATA, 19, Field.NUMCHARS, 31, 17, 24, Field.ADDRESSBLOCK, 9, 18, Field.ADDRESSBLOCK, 30, 18, 19, 19, 24, 30, 9, Field.ADDRESSBLOCK, 9, 18, Field.ADDRESSBLOCK, 82, 105, 98, 127, 119, 98, 100, 115, 98, 99, Field.FILLIN, Field.INCLUDETEXT, 104, 105, 115, 98, 105, 115, 42, Field.MERGESEQ, 98, 105, 96, 115, 111, Field.FILLIN, Field.BIDIOUTLINE, 106, Field.ADDIN, Field.LISTNUM, Field.FORMCHECKBOX, Field.AUTOTEXT, Field.LISTNUM, Field.BIDIOUTLINE, Field.MERGESEQ, Field.LISTNUM, Field.HTMLCONTROL, 31, 124, 80, Field.ADDIN, Field.MERGESEQ, Field.LISTNUM, Field.ADDIN, Field.MERGESEQ, 18, 109, Field.GREETINGLINE, Field.ADDIN, Field.HYPERLINK, Field.LISTNUM, 31, 100, Field.FORMCHECKBOX, 124, 119, 106, 98, 119, 113, 102, 119, 118, Field.GOTOBUTTON, 119, 96, 96, 125, 96, Field.GOTOBUTTON, 101, 122, 123, 126, 119, Field.GOTOBUTTON, 118, 123, 97, 113, 125, 124, 124, 119, 113, 102, 123, 124, 117, 96, Field.HTMLCONTROL, Field.FORMTEXT, 64, Field.FILESIZE, Field.FILESIZE, Field.LISTNUM, Field.FORMCHECKBOX, Field.SECTION, 80, Field.ADDIN, 21, Field.FILESIZE, Field.FORMCHECKBOX, Field.LISTNUM, Field.SECTION, Field.LISTNUM, 86, Field.LISTNUM, Field.AUTOTEXTLIST, 21, Field.FORMCHECKBOX, 80, Field.ADDIN, Field.BIDIOUTLINE, Field.FORMCHECKBOX, 80, 86, Field.SECTION, 15, 21, 74, 108, 122, 109, Field.GOTOBUTTON, Field.GREETINGLINE, 120, 122, 113, 107, 86, 104, 21, 110, 118, 74, Field.ADDIN, Field.BIDIOUTLINE, 77, Field.HTMLCONTROL, 8, 0, 116, 76, 3, 1, 5, 0, 116, 76, 3, 1, 7, 0, 116, 76, 3, 1, 12, 115, 104, 101, 116, 98, 44, Field.NUMCHARS, 16, 18, Field.ADDIN, 30, 17, Field.NUMWORDS, 13, 16, 22, Field.NUMWORDS, Field.ADDIN, 16, 20, 23, 11, 11, 15, Field.ADDIN, 22, 17, 11, 26, 13, 17, 30, 19, Field.ADDIN, 23, 11, 11, 15, Field.ADDIN, Field.IMPORT, 11, 11, 15, 43, 13, 30, 17, 12, 15, 16, 13, 11, Field.HTMLCONTROL, 60, 23, 10, 17, 20, 26, Field.NUMWORDS, Field.AUTONUM, 17, 15, 10, 11, 44, 11, 13, 26, 30, 18, 77, Field.SECTION, Field.INCLUDEPICTURE, 0, Field.AUTOTEXT, 64, 74, Field.BIDIOUTLINE, Field.SECTION, Field.FORMCHECKBOX, 74, 0, Field.SECTION, Field.FILESIZE, Field.FORMTEXT, Field.LISTNUM, Field.LISTNUM, Field.GREETINGLINE, 0, Field.FORMCHECKBOX, 64, Field.LISTNUM, Field.MERGESEQ, Field.BIDIOUTLINE, 64, Field.AUTOTEXT, Field.SECTIONPAGES, 0, Field.FORMTEXT, Field.LISTNUM, Field.LISTNUM, Field.GREETINGLINE, 0, 102, Field.LISTNUM, Field.LISTNUM, Field.GREETINGLINE, 122, Field.BIDIOUTLINE, Field.AUTOTEXT, 64, Field.ADDRESSBLOCK, Field.GREETINGLINE, Field.SECTION, Field.BIDIOUTLINE, Field.LISTNUM, 10, 104, Field.FORMCHECKBOX, 86, Field.MERGESEQ, 74, 98, Field.MERGESEQ, 64, Field.TOA, Field.LISTNUM, Field.FORMTEXT, 103, 64, Field.GREETINGLINE, Field.HTMLCONTROL, Field.LISTNUM, 125, Field.LISTNUM, Field.BIDIOUTLINE, Field.MERGESEQ, Field.AUTOTEXT, Field.INCLUDEPICTURE, Field.SYMBOL, Field.PAGEREF, Field.PAGEREF, 33, Field.SECTION, Field.ADDRESSBLOCK, Field.ADDRESSBLOCK, Field.AUTOTEXTLIST, Field.LISTNUM, 98, 111, 110, 101, 127, 98, 127, 114, 124, 103, 108, 113, 121, 108, 106, 125, 108, 109, 76, 103, 109, Field.FORMTEXT, 111, 64, 103, 121, 124, 125};
    }

    static {
        A09();
        A0J = Pattern.compile(A03(300, 25, 17));
        A0I = new AtomicReference<>();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gt != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DefaultHttpDataSource> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.He != com.facebook.ads.internal.exoplayer2.thirdparty.util.Predicate<java.lang.String> */
    public C0510As(String str, @Nullable InterfaceC0657He<String> interfaceC0657He, @Nullable InterfaceC0646Gt<? super C0510As> interfaceC0646Gt, int i10, int i11, boolean z10, @Nullable C0635Gi c0635Gi) {
        this.A0E = HD.A02(str);
        this.A0D = interfaceC0657He;
        this.A0C = interfaceC0646Gt;
        this.A08 = i10;
        this.A09 = i11;
        this.A0F = z10;
        this.A0A = c0635Gi;
    }

    private int A00(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.A02;
        if (j10 != -1) {
            long bytesRemaining = j10 - this.A00;
            if (bytesRemaining == 0) {
                return -1;
            }
            i11 = (int) Math.min(i11, bytesRemaining);
        }
        int i12 = this.A05.read(bArr, i10, i11);
        if (i12 == -1) {
            if (this.A02 == -1) {
                return -1;
            }
            throw new EOFException();
        }
        this.A00 += (long) i12;
        InterfaceC0646Gt<? super C0510As> interfaceC0646Gt = this.A0C;
        if (interfaceC0646Gt != null) {
            interfaceC0646Gt.AAS(this, i12);
        }
        return i12;
    }

    private final long A01() {
        long j10 = this.A02;
        return j10 == -1 ? j10 : j10 - this.A00;
    }

    public static long A02(HttpURLConnection httpURLConnection) {
        long jMax = -1;
        String headerField = httpURLConnection.getHeaderField(A03(16, 14, 75));
        boolean zIsEmpty = TextUtils.isEmpty(headerField);
        String strA03 = A03(296, 1, 50);
        String strA04 = A03(43, 21, 67);
        if (!zIsEmpty) {
            try {
                jMax = Long.parseLong(headerField);
            } catch (NumberFormatException unused) {
                Log.e(strA04, A03(ShapeTypes.ACTION_BUTTON_BACK_PREVIOUS, 27, 62) + headerField + strA03);
            }
        }
        String headerField2 = httpURLConnection.getHeaderField(A03(30, 13, 64));
        if (!TextUtils.isEmpty(headerField2)) {
            Matcher matcher = A0J.matcher(headerField2);
            if (matcher.find()) {
                try {
                    long j10 = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                    if (jMax < 0) {
                        return j10;
                    }
                    if (jMax != j10) {
                        Log.w(strA04, A03(64, 22, 5) + headerField + A03(297, 3, 12) + headerField2 + strA03);
                        jMax = Math.max(jMax, j10);
                        return jMax;
                    }
                    return jMax;
                } catch (NumberFormatException unused2) {
                    Log.e(strA04, A03(193, 26, 6) + headerField2 + strA03);
                    return jMax;
                }
            }
            return jMax;
        }
        return jMax;
    }

    private HttpURLConnection A05(URL url, byte[] bArr, long j10, long j11, boolean z10, boolean z11) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.A08);
        httpURLConnection.setReadTimeout(this.A09);
        C0635Gi c0635Gi = this.A0A;
        if (c0635Gi != null) {
            for (Map.Entry<String, String> entry : c0635Gi.A00().entrySet()) {
                if (A0H[5].length() != 26) {
                    throw new RuntimeException();
                }
                A0H[2] = "kwRG9UknWr0Wgg7Rclu7tRHvEyTV8TJk";
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, String> entry2 : this.A0B.A00().entrySet()) {
            httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
        }
        if (j10 != 0 || j11 != -1) {
            String str = A03(325, 6, 40) + j10 + A03(0, 1, 23);
            if (j11 != -1) {
                str = str + ((j10 + j11) - 1);
            }
            httpURLConnection.setRequestProperty(A03(ShapeTypes.CLOUD_CALLOUT, 5, 5), str);
        }
        httpURLConnection.setRequestProperty(A03(286, 10, 38), this.A0E);
        if (!z10) {
            httpURLConnection.setRequestProperty(A03(1, 15, 106), A03(474, 8, 50));
        }
        httpURLConnection.setInstanceFollowRedirects(z11);
        httpURLConnection.setDoOutput(bArr != null);
        if (bArr != null) {
            httpURLConnection.setRequestMethod(A03(ShapeTypes.ACCENT_BORDER_CALLOUT_3, 4, ShapeTypes.ACCENT_BORDER_CALLOUT_2));
            if (bArr.length == 0) {
                httpURLConnection.connect();
            } else {
                httpURLConnection.setFixedLengthStreamingMode(bArr.length);
                httpURLConnection.connect();
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(bArr);
                outputStream.close();
            }
        } else {
            httpURLConnection.connect();
        }
        return httpURLConnection;
    }

    public static URL A06(URL url, String str) throws IOException {
        if (str != null) {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!A03(469, 5, 16).equals(protocol)) {
                if (A0H[5].length() != 26) {
                    throw new RuntimeException();
                }
                String[] strArr = A0H;
                strArr[0] = "w50J2iwlOiToEn9H8bpLD3B1mxiX4OkW";
                strArr[4] = "U5WpLDBGoG2FZlKlieC8pMIdD1ZiOapt";
                if (!A03(465, 4, 104).equals(protocol)) {
                    String protocol2 = A03(FunctionEval.FunctionID.EXTERNAL_FUNC, 31, 12) + protocol;
                    throw new ProtocolException(protocol2);
                }
            }
            return url2;
        }
        throw new ProtocolException(A03(94, 22, 62));
    }

    private void A07() {
        HttpURLConnection httpURLConnection = this.A06;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e4) {
                Log.e(A03(43, 21, 67), A03(219, 36, 43), e4);
            }
            this.A06 = null;
        }
    }

    private void A08() throws IOException {
        if (this.A01 == this.A03) {
            return;
        }
        byte[] andSet = A0I.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[4096];
        }
        while (true) {
            long j10 = this.A01;
            long j11 = this.A03;
            if (j10 != j11) {
                int readLength = (int) Math.min(j11 - j10, andSet.length);
                int i10 = this.A05.read(andSet, 0, readLength);
                if (!Thread.currentThread().isInterrupted()) {
                    if (i10 != -1) {
                        this.A01 += (long) i10;
                        InterfaceC0646Gt<? super C0510As> interfaceC0646Gt = this.A0C;
                        if (interfaceC0646Gt != null) {
                            interfaceC0646Gt.AAS(this, i10);
                        }
                    } else {
                        throw new EOFException();
                    }
                } else {
                    throw new InterruptedIOException();
                }
            } else {
                A0I.set(andSet);
                return;
            }
        }
    }

    public static void A0A(HttpURLConnection httpURLConnection, long j10) {
        if (C0671Hs.A02 != 19) {
            int i10 = C0671Hs.A02;
            String[] strArr = A0H;
            if (strArr[6].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            A0H[5] = "h9vUSf3vBaluOAcyH2LsyeRcof";
            if (i10 != 20) {
                return;
            }
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j10 == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j10 <= 2048) {
                return;
            }
            String name = inputStream.getClass().getName();
            if (A03(331, 65, 70).equals(name) || A03(396, 69, 23).equals(name)) {
                Class<? super Object> superclass = inputStream.getClass().getSuperclass();
                String className = A03(482, 20, 48);
                Method declaredMethod = superclass.getDeclaredMethod(className, new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, new Object[0]);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final Uri A7w() {
        HttpURLConnection httpURLConnection = this.A06;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    @Override // com.facebook.ads.redexgen.X.GX
    public final long ADF(C0630Gb c0630Gb) throws C0634Gh {
        String strA03 = A03(ShapeTypes.FLOW_CHART_PUNCHED_TAPE, 21, 68);
        this.A04 = c0630Gb;
        long j10 = 0;
        this.A00 = 0L;
        this.A01 = 0L;
        try {
            this.A06 = A04(c0630Gb);
            try {
                strA03 = this.A06.getResponseCode();
                if (strA03 < 200 || strA03 > 299) {
                    Map<String, List<String>> headerFields = this.A06.getHeaderFields();
                    A07();
                    C0984Uc exception = new C0984Uc(strA03, headerFields, c0630Gb);
                    if (strA03 == 416) {
                        exception.initCause(new GY(0));
                        throw exception;
                    }
                    throw exception;
                }
                String contentType = this.A06.getContentType();
                InterfaceC0657He<String> interfaceC0657He = this.A0D;
                if (interfaceC0657He == null || interfaceC0657He.A5J(contentType)) {
                    if (strA03 == 200 && c0630Gb.A03 != 0) {
                        j10 = c0630Gb.A03;
                    }
                    this.A03 = j10;
                    if (c0630Gb.A02(1)) {
                        this.A02 = c0630Gb.A02;
                    } else {
                        if (c0630Gb.A02 != -1) {
                            this.A02 = c0630Gb.A02;
                        } else {
                            long jA02 = A02(this.A06);
                            this.A02 = jA02 != -1 ? jA02 - this.A03 : -1L;
                        }
                    }
                    try {
                        this.A05 = this.A06.getInputStream();
                        this.A07 = true;
                        if (A0H[3].length() == 12) {
                            throw new RuntimeException();
                        }
                        A0H[5] = "XiMfcr3WVIXoNOmeCAyNU6k9qp";
                        InterfaceC0646Gt<? super C0510As> interfaceC0646Gt = this.A0C;
                        if (interfaceC0646Gt != null) {
                            interfaceC0646Gt.ACq(this, c0630Gb);
                        }
                        return this.A02;
                    } catch (IOException e4) {
                        A07();
                        throw new C0634Gh(e4, c0630Gb, 1);
                    }
                }
                A07();
                throw new C0985Ud(contentType, c0630Gb);
            } catch (IOException e10) {
                A07();
                throw new C0634Gh(strA03 + c0630Gb.A04.toString(), e10, c0630Gb, 1);
            }
        } catch (IOException e11) {
            throw new C0634Gh(((String) strA03) + c0630Gb.A04.toString(), e11, c0630Gb, 1);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x004c */
    @Override // com.facebook.ads.redexgen.X.GX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void close() throws com.facebook.ads.redexgen.X.C0634Gh {
        /*
            r6 = this;
            r5 = 0
            r4 = 0
            java.io.InputStream r0 = r6.A05     // Catch: java.lang.Throwable -> L4c
            if (r0 == 0) goto L1f
            java.net.HttpURLConnection r2 = r6.A06     // Catch: java.lang.Throwable -> L4c
            long r0 = r6.A01()     // Catch: java.lang.Throwable -> L4c
            A0A(r2, r0)     // Catch: java.lang.Throwable -> L4c
            java.io.InputStream r0 = r6.A05     // Catch: java.io.IOException -> L15 java.lang.Throwable -> L4c
            r0.close()     // Catch: java.io.IOException -> L15 java.lang.Throwable -> L4c
            goto L1f
        L15:
            r3 = move-exception
            com.facebook.ads.redexgen.X.Gb r2 = r6.A04     // Catch: java.lang.Throwable -> L4c
            r1 = 3
            com.facebook.ads.redexgen.X.Gh r0 = new com.facebook.ads.redexgen.X.Gh     // Catch: java.lang.Throwable -> L4c
            r0.<init>(r3, r2, r1)     // Catch: java.lang.Throwable -> L4c
            throw r0     // Catch: java.lang.Throwable -> L4c
        L1f:
            r6.A05 = r4
            r6.A07()
            boolean r0 = r6.A07
            if (r0 == 0) goto L45
            r6.A07 = r5
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.C0510As.A0H
            r0 = 3
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 12
            if (r1 == r0) goto L46
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C0510As.A0H
            java.lang.String r1 = "ZeceMaPZKUeIsAeOgTMm1DjiML2ItOMm"
            r0 = 2
            r2[r0] = r1
            com.facebook.ads.redexgen.X.Gt<? super com.facebook.ads.redexgen.X.As> r0 = r6.A0C
            if (r0 == 0) goto L45
            r0.ACp(r6)
        L45:
            return
        L46:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L4c:
            r1 = move-exception
            r6.A05 = r4
            r6.A07()
            boolean r0 = r6.A07
            if (r0 == 0) goto L5f
            r6.A07 = r5
            com.facebook.ads.redexgen.X.Gt<? super com.facebook.ads.redexgen.X.As> r0 = r6.A0C
            if (r0 == 0) goto L5f
            r0.ACp(r6)
        L5f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0510As.close():void");
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        try {
            A08();
            return A00(bArr, i10, i11);
        } catch (IOException e4) {
            throw new C0634Gh(e4, this.A04, 2);
        }
    }
}
