package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ul, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0993Ul implements GX {
    public static byte[] A0A;
    public static String[] A0B = {"QvoqMDlujHZGkbfh87JugdjLyzIxT7Wh", "ZZchp3HeTsLmxg3WfZ3Y", "qhagKIv", "Y1FNp0MjJJUWN0FCWTznZ2J9LVjCbw0g", "qdDuvYrChXaUr4tN", "YWBrlCwfH1YxEEmdkJFSbaSmAQF4", "KXNImhaNyDm6MeVCqM70", "pGNt1qWL1myUumzYaBIGkqUD2WTNJwvO"};
    public GX A00;
    public GX A01;
    public GX A02;
    public GX A03;
    public GX A04;
    public GX A05;
    public GX A06;
    public final Context A07;
    public final GX A08;
    public final InterfaceC0646Gt<? super GX> A09;

    public static String A06(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 92);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0A = new byte[]{22, Field.HYPERLINK, Field.CONTROL, Field.ADDRESSBLOCK, Field.MERGESEQ, 86, 80, Field.ADDRESSBLOCK, 102, Field.HYPERLINK, 74, 74, Field.BIDIOUTLINE, 77, 22, 11, Field.USERADDRESS, Field.USERADDRESS, Field.GLOSSARY, Field.FILLIN, 58, Field.USERADDRESS, Field.QUOTE, 36, Field.DDE, 106, Field.USERADDRESS, Field.PAGEREF, 106, 58, Field.ASK, 43, Field.MACROBUTTON, 106, 24, 30, 7, 26, 106, Field.SYMBOL, Field.USERADDRESS, 56, Field.GLOSSARY, 43, Field.FILLIN, 106, 61, Field.QUOTE, Field.USERADDRESS, 34, Field.PAGEREF, Field.BARCODE, Field.USERADDRESS, 106, Field.DDEAUTO, Field.GLOSSARY, 58, Field.GLOSSARY, 36, Field.DDEAUTO, Field.QUOTE, 36, Field.DDE, 106, Field.PAGEREF, 36, 106, Field.USERADDRESS, 34, Field.GLOSSARY, 106, 24, 30, 7, 26, 106, Field.GLOSSARY, Field.GOTOBUTTON, Field.USERADDRESS, Field.GLOSSARY, 36, Field.SYMBOL, Field.QUOTE, Field.PAGEREF, 36, 6, Field.FILLIN, 36, Field.QUOTE, Field.IMPORT, Field.DDEAUTO, Field.AUTONUM, 6, Field.QUOTE, Field.AUTONUM, Field.QUOTE, 17, Field.DDE, Field.IMPORT, 48, 33, Field.FILLIN, 15, 56, 56, Field.PAGEREF, 56, 106, Field.QUOTE, 36, Field.SYMBOL, Field.USERADDRESS, 43, 36, Field.USERADDRESS, Field.QUOTE, 43, Field.USERADDRESS, Field.QUOTE, 36, Field.DDE, 106, 24, 30, 7, 26, 106, Field.GLOSSARY, Field.GOTOBUTTON, Field.USERADDRESS, Field.GLOSSARY, 36, Field.SYMBOL, Field.QUOTE, Field.PAGEREF, 36, 60, Field.DDEAUTO, Field.DDEAUTO, 56, 41, Field.ADDIN, Field.ADDRESSBLOCK, Field.SHAPE, Field.NUMCHARS, Field.ADVANCE, Field.FORMDROPDOWN, Field.ADDIN, Field.CONTROL, 80, Field.ADDRESSBLOCK, Field.ADDRESSBLOCK, Field.AUTOTEXTLIST, Field.NUMCHARS, Field.FORMDROPDOWN, 86, Field.SECTION, Field.NUMCHARS, Field.HTMLCONTROL, Field.BIDIOUTLINE, Field.FORMTEXT, Field.CONTROL, 64, Field.BIDIOUTLINE, Field.FORMDROPDOWN, Field.GREETINGLINE, Field.NUMCHARS, Field.CONTROL, 74, Field.ADDRESSBLOCK, Field.SECTIONPAGES, Field.GREETINGLINE, Field.FORMDROPDOWN, Field.MERGESEQ, Field.CONTROL, 64, 0, Field.NUMCHARS, Field.CONTROL, 74, Field.FORMTEXT, Field.NUMCHARS, 64, Field.FORMTEXT, Field.SHAPE, Field.SECTIONPAGES, Field.NUMCHARS, 96, Field.FORMTEXT, Field.SHAPE, Field.SECTIONPAGES, 118, Field.FORMDROPDOWN, Field.FORMTEXT, Field.FORMDROPDOWN, 97, Field.ADDRESSBLOCK, Field.FORMCHECKBOX, 64, Field.ADDIN, Field.CONTROL, 96, 108, 109, 119, 102, 109, 119, 115, 118, 99, 118, Field.AUTOTEXTLIST, 74, Field.BIDIOUTLINE, Field.AUTOTEXTLIST, 78, Field.HYPERLINK, Field.INCLUDETEXT, Field.GREETINGLINE, Field.AUTOTEXTLIST, Field.NOTEREF, 78, Field.CONTROL, Field.ADDIN, Field.NOTEREF, Field.DOCPROPERTY};
    }

    static {
        A07();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gt != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C0993Ul(Context context, InterfaceC0646Gt<? super GX> interfaceC0646Gt, GX gx) {
        this.A07 = context.getApplicationContext();
        this.A09 = interfaceC0646Gt;
        this.A08 = (GX) HD.A01(gx);
    }

    private GX A00() {
        if (this.A00 == null) {
            this.A00 = new C0998Uq(this.A07, this.A09);
        }
        return this.A00;
    }

    private GX A01() {
        if (this.A01 == null) {
            this.A01 = new C0997Up(this.A07, this.A09);
        }
        return this.A01;
    }

    private GX A02() {
        if (this.A02 == null) {
            this.A02 = new C0996Uo();
        }
        return this.A02;
    }

    private GX A03() {
        if (this.A04 == null) {
            this.A04 = new C0989Uh(this.A09);
        }
        return this.A04;
    }

    private GX A04() {
        if (this.A05 == null) {
            this.A05 = new UY(this.A07, this.A09);
        }
        return this.A05;
    }

    private GX A05() throws Exception {
        if (this.A06 == null) {
            try {
                this.A06 = (GX) Class.forName(A06(ShapeTypes.FLOW_CHART_MANUAL_INPUT, 60, 110)).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (ClassNotFoundException unused) {
                Log.w(A06(85, 17, 30), A06(15, 70, 22));
            } catch (Exception e4) {
                throw new RuntimeException(A06(102, 34, 22), e4);
            }
            GX gx = this.A06;
            String[] strArr = A0B;
            if (strArr[1].length() == strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0B;
            strArr2[6] = "M1stUSKIngTBOPXJSAAv";
            strArr2[4] = "pJ0gFaSQQ06jpnK4";
            if (gx == null) {
                this.A06 = this.A08;
            }
        }
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final Uri A7w() {
        GX gx = this.A03;
        if (gx == null) {
            return null;
        }
        return gx.A7w();
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final long ADF(C0630Gb c0630Gb) throws IOException {
        HD.A04(this.A03 == null);
        String scheme = c0630Gb.A04.getScheme();
        if (C0671Hs.A0e(c0630Gb.A04)) {
            String path = c0630Gb.A04.getPath();
            String scheme2 = A06(0, 15, 101);
            if (path.startsWith(scheme2)) {
                GX gxA00 = A00();
                String[] strArr = A0B;
                String str = strArr[1];
                String scheme3 = strArr[2];
                if (str.length() == scheme3.length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0B;
                strArr2[1] = "klcz1c4PkgrD18lWpLHv";
                strArr2[2] = "u5g7BFA";
                this.A03 = gxA00;
            } else {
                this.A03 = A03();
            }
        } else {
            String scheme4 = A06(ShapeTypes.FLOW_CHART_INTERNAL_STORAGE, 5, 1);
            if (scheme4.equals(scheme)) {
                this.A03 = A00();
            } else {
                String scheme5 = A06(201, 7, 95);
                if (scheme5.equals(scheme)) {
                    this.A03 = A01();
                } else {
                    String scheme6 = A06(223, 4, ShapeTypes.CLOUD);
                    if (scheme6.equals(scheme)) {
                        this.A03 = A05();
                    } else {
                        String scheme7 = A06(208, 4, 75);
                        if (scheme7.equals(scheme)) {
                            this.A03 = A02();
                        } else {
                            String scheme8 = A06(212, 11, ShapeTypes.WEDGE_ELLIPSE_CALLOUT);
                            if (scheme8.equals(scheme)) {
                                this.A03 = A04();
                            } else {
                                this.A03 = this.A08;
                            }
                        }
                    }
                }
            }
        }
        return this.A03.ADF(c0630Gb);
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final void close() throws IOException {
        GX gx = this.A03;
        if (gx != null) {
            try {
                gx.close();
            } finally {
                this.A03 = null;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        return this.A03.read(bArr, i10, i11);
    }
}
