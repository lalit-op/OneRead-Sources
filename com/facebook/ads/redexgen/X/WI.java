package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WI implements BV {
    public static byte[] A0p;
    public static String[] A0q = {"WhKu7pkuAeXCsVE8uRhv3EZwgBp9riSc", "wrDeNyGLCWUv14ZggE2zPWUzu5gjoOIg", "xUs1VEgTJlmvEesGlKYim2mGX89Mn6Ap", "W8YnXYO8xf4ClNYvDZVYWX", "B88t6KSt5rHqx0X", "mP1RKkMa67OSAD0gBpbGTYhDs7d4UNMk", "rmkWP1gG3PZnRTV6Vu72xnpKfVt", "q3NSDD9bEbAX3BTi5XmjKvgCV917aeoR"};
    public static final BY A0r;
    public static final UUID A0s;
    public static final byte[] A0t;
    public static final byte[] A0u;
    public static final byte[] A0v;
    public static final byte[] A0w;
    public static final byte[] A0x;
    public byte A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public long A0C;
    public long A0D;
    public long A0E;
    public long A0F;
    public long A0G;
    public long A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public long A0L;
    public long A0M;
    public BX A0N;
    public C0529Br A0O;
    public HS A0P;
    public HS A0Q;
    public ByteBuffer A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public int[] A0b;
    public final SparseArray<C0529Br> A0c;
    public final InterfaceC0527Bn A0d;
    public final C0531Bu A0e;
    public final C0655Hc A0f;
    public final C0655Hc A0g;
    public final C0655Hc A0h;
    public final C0655Hc A0i;
    public final C0655Hc A0j;
    public final C0655Hc A0k;
    public final C0655Hc A0l;
    public final C0655Hc A0m;
    public final C0655Hc A0n;
    public final boolean A0o;

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0p, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 12);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A0p = new byte[]{Field.SECTION, -113, -112, -107, Field.SECTION, -108, -106, -111, -111, -112, -109, -107, -122, -123, -98, -87, -86, -35, -77, -98, -87, -85, -35, -77, -98, -87, -85, -35, -77, -98, -87, -85, -35, 56, Field.INCLUDEPICTURE, Field.FILESIZE, 119, 77, 56, Field.INCLUDEPICTURE, Field.FILESIZE, 119, 77, 56, Field.INCLUDEPICTURE, Field.FILESIZE, 119, Field.BARCODE, 56, Field.INCLUDEPICTURE, Field.FORMTEXT, 119, -107, -103, -89, -89, -71, -56, -56, -67, -62, -69, -57, -105, -67, -60, -68, -71, -58, -95, -61, -72, -71, 116, -53, -23, -53, -53, -51, -55, -25, -55, -53, -69, -81, -51, -78, -62, -63, -117, -87, -114, -98, -99, 121, -113, -94, -102, -100, -113, -99, -99, -93, -63, -90, -74, -75, -111, -82, -79, -75, -75, -82, -89, -75, -75, -120, -90, -116, -120, -118, 122, Field.GREETINGLINE, 124, 99, 105, Field.GREETINGLINE, 96, -77, -47, -65, -62, -73, -71, -95, -66, -92, Field.DOCPROPERTY, 115, 97, 100, Field.AUTOTEXTLIST, Field.HTMLCONTROL, Field.INCLUDEPICTURE, 96, Field.FORMCHECKBOX, 116, -110, -128, -122, 98, 116, 118, -128, -77, -47, -63, -62, -57, -59, -100, -70, -85, -98, -88, -118, -92, -87, -81, -118, -89, -92, -81, -117, -87, -98, -100, -97, -113, -110, -114, -92, -62, -71, -78, -75, -91, -84, -74, -109, -79, -66, 119, -60, 112, -61, -77, -79, -68, -75, 112, -60, -71, -67, -75, -77, -65, -76, -75, 112, -64, -62, -71, -65, -62, 112, -60, -65, 112, -60, -71, -67, -75, -77, -65, -76, -75, -93, -77, -79, -68, -75, 112, -78, -75, -71, -66, -73, 112, -61, -75, -60, 126, Field.AUTOTEXTLIST, -123, -125, 120, 127, -124, 127, -124, 125, Field.AUTONUM, 123, -124, 121, -120, -113, -122, -118, 127, -123, -124, Field.AUTONUM, 119, -124, 122, Field.AUTONUM, 121, -123, -125, -122, -120, 123, -119, -119, 127, -123, -124, Field.AUTONUM, 127, -119, Field.AUTONUM, -124, -123, -118, Field.AUTONUM, -119, -117, -122, -122, -123, -120, -118, 123, 122, -69, -25, -26, -20, -35, -26, -20, -69, -25, -27, -24, -71, -28, -33, -25, -104, -111, -67, -68, -62, -77, -68, -62, -109, -68, -79, -113, -70, -75, -67, 110, -89, -45, -46, -40, -55, -46, -40, -87, -46, -57, -45, -56, -51, -46, -53, -77, -42, -56, -55, -42, -124, 120, -92, -93, -87, -102, -93, -87, 122, -93, -104, -92, -103, -98, -93, -100, -120, -104, -92, -91, -102, Field.DOCPROPERTY, -59, -16, -28, -43, -6, -15, -26, -95, Field.GREETINGLINE, -119, 125, 110, -109, -118, 127, 108, 127, 123, 126, 112, 127, -116, -115, -125, -119, -120, 58, -68, -71, -60, -61, -105, -29, -40, -38, -32, -27, -34, -105, -22, -40, -28, -25, -29, -36, -105, -22, -32, -15, -36, -105, -26, -20, -21, -105, -26, -35, -105, -23, -40, -27, -34, -36, -91, -79, -82, -71, -72, -66, -47, -51, -48, -62, -47, -34, -33, -43, -37, -38, -116, -60, -19, -30, -15, -8, -17, -13, -28, -29, -97, -45, -15, -32, -30, -22, -97, -27, -18, -12, -19, -29, -97, -31, -12, -13, -97, -62, -18, -19, -13, -28, -19, -13, -60, -19, -30, -54, -28, -8, -56, -61, -97, -10, -32, -14, -97, -19, -18, -13, -97, -27, -18, -12, -19, -29, 103, -102, -106, -121, -112, -107, -117, -111, -112, Field.SECTIONPAGES, -124, -117, -106, Field.SECTIONPAGES, -117, -107, Field.SECTIONPAGES, -107, -121, -106, Field.SECTIONPAGES, -117, -112, Field.SECTIONPAGES, -107, -117, -119, -112, -125, -114, Field.SECTIONPAGES, -124, -101, -106, -121, -91, -50, -47, -52, -64, -45, -103, 127, -78, -45, -64, -47, -45, -117, 127, -92, -51, -61, -117, 127, -79, -60, -64, -61, -82, -47, -61, -60, -47, -117, 127, -85, -64, -40, -60, -47, -117, 127, -78, -45, -40, -53, -60, -117, 127, -83, -64, -52, -60, -117, 127, -84, -64, -47, -58, -56, -51, -85, -117, 127, -84, -64, -47, -58, -56, -51, -79, -117, 127, -84, -64, -47, -58, -56, -51, -75, -117, 127, -92, -59, -59, -60, -62, -45, -117, 127, -77, -60, -41, -45, -99, -78, -76, -70, -65, -72, 113, -64, -65, -67, -54, 113, -60, -58, -63, -63, -64, -61, -59, -74, -75, 113, -70, -65, 113, -92, -70, -66, -63, -67, -74, -109, -67, -64, -76, -68, -60, 127, 115, -121, -108, -118, -121, -102, -107, -104, -97, Field.FORMTEXT, -117, -110, -117, -109, -117, -108, -102, Field.FORMTEXT, 121, -117, -117, -111, 111, 106, Field.FORMTEXT, -107, -104, Field.FORMTEXT, 121, -117, -117, -111, 118, -107, -103, -113, -102, -113, -107, -108, Field.FORMTEXT, -108, -107, -102, Field.FORMTEXT, -116, -107, -101, -108, -118, -54, -14, -23, -15, -26, -19, -23, -30, -99, -48, -30, -28, -22, -30, -21, -15, -99, -30, -23, -30, -22, -30, -21, -15, -16, -99, -21, -20, -15, -99, -16, -14, -19, -19, -20, -17, -15, -30, -31, -102, -69, 108, -62, -83, -72, -75, -80, 108, -64, -66, -83, -81, -73, -65, 108, -61, -79, -66, -79, 108, -78, -69, -63, -70, -80, 119, -104, Field.TOA, -97, -118, -107, -110, -115, Field.TOA, -97, -118, -101, -110, -105, -99, Field.TOA, -107, -114, -105, -112, -99, -111, Field.TOA, -106, -118, -100, -108, Field.TOA, -113, -104, -98, -105, -115, 112, 124, 97, 115, Field.SHAPE, 112, 114, Field.SHAPE, -44, -32, -55, -59, -50, -41, -80, -47, -56, -44, -104, -92, -103, -118, -99, -103, 116, -122, -104, -104, -72, -60, -71, -86, -67, -71, -108, -70, -71, -85, -99, -42, -30, -39, -46, -59, -42, -40, -59, 104, -127, 120, -117, -125, 120, 118, -121, 120, 119, Field.MACROBUTTON, 124, 119, 77, Field.MACROBUTTON, 127, -104, -113, -94, -102, -113, -115, -98, -113, -114, 74, -106, -117, -115, -109, -104, -111, 74, -96, -117, -106, -97, -113, 100, 74, -86, -77, -95, -92, -103, -101, -122, -38, -29, -47, -44, -55, -53, -72, -77, -51, -41, -45, -77, -59, -44, -72, -63, -81, -78, -89, -87, -106, -111, -85, -75, -79, -111, -93, -75, -78, 122, -125, 113, 116, 105, 107, Field.HYPERLINK, Field.FORMDROPDOWN, 109, 119, 115, Field.FORMDROPDOWN, 101, 122, 103, -53, -44, -62, -59, -70, -68, -87, -92, -66, -56, -60, -92, -56, -59, 116, 125, 107, 110, 99, 101, 102, 77, 103, 113, 109, 77, 102, 99, 116, 97, -47, -38, -56, -50, -86, -47, -63, -46, -86, -63, -54, -48, -51, -66, -66, -67, -58, 
        -69, -81, -84, -74, -71, -88, -100, -91, -100, -106, 126, 118, 127, 118, 112, Field.AUTOTEXTLIST, -13, -25, -6, -8, -11, -7, -15, -25, -63, -76, -81, -80, -70, 122, -62, -80, -83, -72, -12, -30, -33, -22};
    }

    /* JADX WARN: Code duplicated, block: B:106:0x02b5 A[EDGE_INSN: B:106:0x02b5->B:99:0x02b5 BREAK  A[LOOP:1: B:95:0x02a9->B:97:0x02ad], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x0265 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x022f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x0243 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:73:0x0213  */
    /* JADX WARN: Code duplicated, block: B:76:0x0220  */
    /* JADX WARN: Code duplicated, block: B:80:0x0235  */
    /* JADX WARN: Code duplicated, block: B:84:0x026d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0292  */
    /* JADX WARN: Code duplicated, block: B:91:0x0296  */
    /* JADX WARN: Code duplicated, block: B:93:0x029e  */
    /* JADX WARN: Code duplicated, block: B:97:0x02ad A[LOOP:1: B:95:0x02a9->B:97:0x02ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x02b3  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A08(BW bw, C0529Br c0529Br, int i10) throws InterruptedException, IOException {
        byte[] bArr;
        int i11;
        int i12;
        String[] strArr;
        int i13;
        int i14;
        int i15;
        boolean z10;
        int i16;
        if (A03(843, 11, 89).equals(c0529Br.A0Y)) {
            A09(bw, A0w, i10);
            return;
        }
        if (A03(833, 10, 57).equals(c0529Br.A0Y)) {
            A09(bw, A0u, i10);
            return;
        }
        InterfaceC0523Bh interfaceC0523Bh = c0529Br.A0W;
        if (!this.A0S) {
            if (c0529Br.A0c) {
                this.A01 &= -1073741825;
                if (!this.A0X) {
                    bw.readFully(this.A0k.A00, 0, 1);
                    this.A07++;
                    if ((this.A0k.A00[0] & 128) == 128) {
                        throw new C9Y(A03(504, 35, 22));
                    }
                    this.A00 = this.A0k.A00[0];
                    this.A0X = true;
                }
                if ((this.A00 & 1) == 1) {
                    boolean z11 = (this.A00 & 2) == 2;
                    this.A01 |= 1073741824;
                    if (!this.A0T) {
                        bw.readFully(this.A0f.A00, 0, 8);
                        this.A07 += 8;
                        this.A0T = true;
                        this.A0k.A00[0] = (byte) ((z11 ? 128 : 0) | 8);
                        this.A0k.A0Y(0);
                        interfaceC0523Bh.AEX(this.A0k, 1);
                        this.A08++;
                        this.A0f.A0Y(0);
                        interfaceC0523Bh.AEX(this.A0f, 8);
                        this.A08 += 8;
                    }
                    if (z11) {
                        if (!this.A0U) {
                            bw.readFully(this.A0k.A00, 0, 1);
                            this.A07++;
                            this.A0k.A0Y(0);
                            this.A0A = this.A0k.A0E();
                            this.A0U = true;
                        }
                        int i17 = this.A0A * 4;
                        this.A0k.A0W(i17);
                        bw.readFully(this.A0k.A00, 0, i17);
                        this.A07 += i17;
                        short s10 = (short) ((this.A0A / 2) + 1);
                        int i18 = (s10 * 6) + 2;
                        ByteBuffer byteBuffer = this.A0R;
                        if (byteBuffer == null || byteBuffer.capacity() < i18) {
                            this.A0R = ByteBuffer.allocate(i18);
                        }
                        this.A0R.position(0);
                        if (A0q[7].charAt(2) == 'J') {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A0q;
                        strArr2[3] = "THDQpgmvr4cFRBgiNMs8PF";
                        strArr2[4] = "1poAoCQZUv3pf1E";
                        this.A0R.putShort(s10);
                        int iA0H = 0;
                        int i19 = 0;
                        while (true) {
                            i16 = this.A0A;
                            if (i19 >= i16) {
                                break;
                            }
                            int i20 = iA0H;
                            iA0H = this.A0k.A0H();
                            if (i19 % 2 == 0) {
                                this.A0R.putShort((short) (iA0H - i20));
                            } else {
                                this.A0R.putInt(iA0H - i20);
                            }
                            i19++;
                        }
                        int i21 = (i10 - this.A07) - iA0H;
                        if (i16 % 2 == 1) {
                            this.A0R.putInt(i21);
                        } else {
                            this.A0R.putShort((short) i21);
                            this.A0R.putInt(0);
                        }
                        this.A0g.A0b(this.A0R.array(), i18);
                        interfaceC0523Bh.AEX(this.A0g, i18);
                        this.A08 += i18;
                    }
                }
            } else if (c0529Br.A0f != null) {
                this.A0j.A0b(c0529Br.A0f, c0529Br.A0f.length);
            }
            this.A0S = true;
        }
        int iA07 = i10 + this.A0j.A07();
        if (!A03(938, 15, 24).equals(c0529Br.A0Y)) {
            String str = c0529Br.A0Y;
            String[] strArr3 = A0q;
            if (strArr3[3].length() == strArr3[4].length()) {
                A0q[7] = "sy3uFLetKptIKAzZi5TrivHGyzVJlzFz";
                if (!A03(967, 16, 7).equals(str)) {
                    if (c0529Br.A0X != null) {
                        if (this.A0j.A07() == 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        HD.A04(z10);
                        c0529Br.A0X.A01(bw, this.A01, iA07);
                    }
                    while (true) {
                        i15 = this.A07;
                        if (i15 < iA07) {
                            break;
                            break;
                        }
                        A00(bw, interfaceC0523Bh, iA07 - i15);
                    }
                } else {
                    bArr = this.A0h.A00;
                    bArr[0] = 0;
                    bArr[1] = 0;
                    bArr[2] = 0;
                    i11 = c0529Br.A0M;
                    i12 = c0529Br.A0M;
                    strArr = A0q;
                    if (strArr[0].charAt(31) != strArr[2].charAt(31)) {
                        A0q[7] = "0lM7bagkFlLz8FmVBufdz5xCACjDlG3v";
                        i13 = 4 - i12;
                    } else {
                        i13 = 4 - i12;
                    }
                    while (this.A07 < iA07) {
                        i14 = this.A09;
                        if (A0q[6].length() != 27) {
                            throw new RuntimeException();
                        }
                        String[] strArr4 = A0q;
                        strArr4[3] = "6FvEhwXk7W3hxrnwrmoI06";
                        strArr4[4] = "U5KOwDqTToVhTCu";
                        if (i14 == 0) {
                            A0A(bw, bArr, i13, i11);
                            this.A0h.A0Y(0);
                            this.A09 = this.A0h.A0H();
                            this.A0i.A0Y(0);
                            interfaceC0523Bh.AEX(this.A0i, 4);
                            this.A08 += 4;
                        } else {
                            this.A09 = i14 - A00(bw, interfaceC0523Bh, i14);
                        }
                    }
                }
            } else {
                String[] strArr5 = A0q;
                strArr5[1] = "5KvGwKmSVXSgkcPgzRNIJsu4vgaIOK2b";
                strArr5[5] = "zKZ8kTny4n19sCxg6YTLkMgvo4kJK4kI";
                if (!A03(967, 16, 18).equals(str)) {
                    if (c0529Br.A0X != null) {
                        if (this.A0j.A07() == 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        HD.A04(z10);
                        c0529Br.A0X.A01(bw, this.A01, iA07);
                    }
                    while (true) {
                        i15 = this.A07;
                        if (i15 < iA07) {
                            break;
                        } else {
                            A00(bw, interfaceC0523Bh, iA07 - i15);
                        }
                    }
                } else {
                    bArr = this.A0h.A00;
                    bArr[0] = 0;
                    bArr[1] = 0;
                    bArr[2] = 0;
                    i11 = c0529Br.A0M;
                    i12 = c0529Br.A0M;
                    strArr = A0q;
                    if (strArr[0].charAt(31) != strArr[2].charAt(31)) {
                        A0q[7] = "0lM7bagkFlLz8FmVBufdz5xCACjDlG3v";
                        i13 = 4 - i12;
                    } else {
                        i13 = 4 - i12;
                    }
                    while (this.A07 < iA07) {
                        i14 = this.A09;
                        if (A0q[6].length() != 27) {
                            throw new RuntimeException();
                        }
                        String[] strArr6 = A0q;
                        strArr6[3] = "6FvEhwXk7W3hxrnwrmoI06";
                        strArr6[4] = "U5KOwDqTToVhTCu";
                        if (i14 == 0) {
                            A0A(bw, bArr, i13, i11);
                            this.A0h.A0Y(0);
                            this.A09 = this.A0h.A0H();
                            this.A0i.A0Y(0);
                            interfaceC0523Bh.AEX(this.A0i, 4);
                            this.A08 += 4;
                        } else {
                            this.A09 = i14 - A00(bw, interfaceC0523Bh, i14);
                        }
                    }
                }
            }
        } else {
            bArr = this.A0h.A00;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            i11 = c0529Br.A0M;
            i12 = c0529Br.A0M;
            strArr = A0q;
            if (strArr[0].charAt(31) != strArr[2].charAt(31)) {
                A0q[7] = "0lM7bagkFlLz8FmVBufdz5xCACjDlG3v";
                i13 = 4 - i12;
            } else {
                i13 = 4 - i12;
            }
            while (this.A07 < iA07) {
                i14 = this.A09;
                if (A0q[6].length() != 27) {
                    throw new RuntimeException();
                }
                String[] strArr7 = A0q;
                strArr7[3] = "6FvEhwXk7W3hxrnwrmoI06";
                strArr7[4] = "U5KOwDqTToVhTCu";
                if (i14 == 0) {
                    A0A(bw, bArr, i13, i11);
                    this.A0h.A0Y(0);
                    this.A09 = this.A0h.A0H();
                    this.A0i.A0Y(0);
                    interfaceC0523Bh.AEX(this.A0i, 4);
                    this.A08 += 4;
                } else {
                    this.A09 = i14 - A00(bw, interfaceC0523Bh, i14);
                }
            }
        }
        if (A03(ShapeTypes.MATH_NOT_EQUAL, 8, 87).equals(c0529Br.A0Y)) {
            this.A0n.A0Y(0);
            interfaceC0523Bh.AEX(this.A0n, 4);
            this.A08 += 4;
        }
    }

    static {
        A06();
        A0r = new WK();
        A0w = new byte[]{Field.EQ, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, Field.DDE, Field.DDE, Field.USERADDRESS, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
        A0x = new byte[]{32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
        A0t = C0671Hs.A0i(A03(539, 90, 83));
        A0u = new byte[]{Field.INCLUDETEXT, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        A0v = new byte[]{32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
        A0s = new UUID(72057594037932032L, -9223371306706625679L);
    }

    public WI() {
        this(0);
    }

    public WI(int i10) {
        this(new WL(), i10);
    }

    public WI(InterfaceC0527Bn interfaceC0527Bn, int i10) {
        this.A0K = -1L;
        this.A0M = -9223372036854775807L;
        this.A0G = -9223372036854775807L;
        this.A0H = -9223372036854775807L;
        this.A0F = -1L;
        this.A0J = -1L;
        this.A0E = -9223372036854775807L;
        this.A0d = interfaceC0527Bn;
        this.A0d.A8W(new WJ(this, null));
        this.A0o = (i10 & 1) == 0;
        this.A0e = new C0531Bu();
        this.A0c = new SparseArray<>();
        this.A0k = new C0655Hc(4);
        this.A0n = new C0655Hc(ByteBuffer.allocate(4).putInt(-1).array());
        this.A0l = new C0655Hc(4);
        this.A0i = new C0655Hc(HY.A03);
        this.A0h = new C0655Hc(4);
        this.A0j = new C0655Hc();
        this.A0m = new C0655Hc();
        this.A0f = new C0655Hc(8);
        this.A0g = new C0655Hc();
    }

    private int A00(BW bw, InterfaceC0523Bh interfaceC0523Bh, int i10) throws InterruptedException, IOException {
        int bytesRead;
        int strippedBytesLeft = this.A0j.A04();
        if (strippedBytesLeft > 0) {
            bytesRead = Math.min(i10, strippedBytesLeft);
            interfaceC0523Bh.AEX(this.A0j, bytesRead);
        } else {
            bytesRead = interfaceC0523Bh.AEW(bw, i10, false);
        }
        this.A07 += bytesRead;
        this.A08 += bytesRead;
        return bytesRead;
    }

    private long A01(long j10) throws C9Y {
        long j11 = this.A0M;
        if (j11 != -9223372036854775807L) {
            return C0671Hs.A0F(j10, j11, 1000L);
        }
        throw new C9Y(A03(189, 54, 68));
    }

    private InterfaceC0520Be A02() {
        HS hs;
        HS hs2;
        if (this.A0K == -1 || this.A0H == -9223372036854775807L || (hs = this.A0Q) == null || hs.A02() == 0 || (hs2 = this.A0P) == null || hs2.A02() != this.A0Q.A02()) {
            this.A0Q = null;
            this.A0P = null;
            return new WU(this.A0H);
        }
        int iA02 = this.A0Q.A02();
        int[] iArr = new int[iA02];
        long[] jArr = new long[iA02];
        long[] timesUs = new long[iA02];
        long[] durationsUs = new long[iA02];
        for (int i10 = 0; i10 < iA02; i10++) {
            durationsUs[i10] = this.A0Q.A03(i10);
            jArr[i10] = this.A0K + this.A0P.A03(i10);
        }
        for (int i11 = 0; i11 < cuePointsSize; i11++) {
            int cuePointsSize = i11 + 1;
            iArr[i11] = (int) (jArr[cuePointsSize] - jArr[i11]);
            int cuePointsSize2 = i11 + 1;
            timesUs[i11] = durationsUs[cuePointsSize2] - durationsUs[i11];
        }
        int cuePointsSize3 = iA02 - 1;
        iArr[iA02 - 1] = (int) ((this.A0K + this.A0L) - jArr[cuePointsSize3]);
        timesUs[iA02 - 1] = this.A0H - durationsUs[iA02 - 1];
        this.A0Q = null;
        this.A0P = null;
        return new WZ(iArr, jArr, timesUs, durationsUs);
    }

    private void A05() {
        this.A07 = 0;
        this.A08 = 0;
        this.A09 = 0;
        this.A0S = false;
        this.A0X = false;
        this.A0U = false;
        this.A0A = 0;
        this.A00 = (byte) 0;
        this.A0T = false;
        this.A0j.A0V();
    }

    private void A07(BW bw, int i10) throws InterruptedException, IOException {
        if (this.A0k.A07() >= i10) {
            return;
        }
        if (this.A0k.A05() < i10) {
            C0655Hc c0655Hc = this.A0k;
            c0655Hc.A0b(Arrays.copyOf(c0655Hc.A00, Math.max(this.A0k.A00.length * 2, i10)), this.A0k.A07());
        }
        byte[] bArr = this.A0k.A00;
        int iA07 = this.A0k.A07();
        if (A0q[6].length() != 27) {
            throw new RuntimeException();
        }
        String[] strArr = A0q;
        strArr[0] = "ZmQc4cegfKT6TM2j1HdEhTMrEsYvVAK8";
        strArr[2] = "PLs1alOmXmQPSsdSdZUe4T02xUG6CaQT";
        bw.readFully(bArr, iA07, i10 - this.A0k.A07());
        this.A0k.A0X(i10);
    }

    private void A09(BW bw, byte[] bArr, int i10) throws InterruptedException, IOException {
        int length = bArr.length + i10;
        int sizeWithPrefix = this.A0m.A05();
        if (sizeWithPrefix < length) {
            int sizeWithPrefix2 = length + i10;
            this.A0m.A00 = Arrays.copyOf(bArr, sizeWithPrefix2);
        } else {
            System.arraycopy(bArr, 0, this.A0m.A00, 0, bArr.length);
        }
        byte[] bArr2 = this.A0m.A00;
        int sizeWithPrefix3 = bArr.length;
        bw.readFully(bArr2, sizeWithPrefix3, i10);
        this.A0m.A0W(length);
    }

    private void A0A(BW bw, byte[] bArr, int i10, int i11) throws InterruptedException, IOException {
        int iMin = Math.min(i11, this.A0j.A04());
        int pendingStrippedBytes = i11 - iMin;
        bw.readFully(bArr, i10 + iMin, pendingStrippedBytes);
        if (iMin > 0) {
            this.A0j.A0c(bArr, i10, iMin);
        }
        int pendingStrippedBytes2 = this.A07;
        this.A07 = pendingStrippedBytes2 + i11;
    }

    private void A0B(C0529Br c0529Br, long j10) {
        if (c0529Br.A0X != null) {
            C0530Bs c0530Bs = c0529Br.A0X;
            if (A0q[6].length() != 27) {
                throw new RuntimeException();
            }
            A0q[6] = "nKrIVrdQs7NkqXN01cL0onp1lFd";
            c0530Bs.A03(c0529Br, j10);
        } else {
            if (A03(843, 11, 89).equals(c0529Br.A0Y)) {
                A0C(c0529Br, A03(33, 19, 7), 19, 1000L, A0x);
            } else {
                if (A03(833, 10, 57).equals(c0529Br.A0Y)) {
                    A0C(c0529Br, A03(14, 19, 109), 21, 10000L, A0v);
                }
            }
            c0529Br.A0W.AEY(j10, this.A01, this.A08, 0, c0529Br.A0V);
        }
        this.A0V = true;
        A05();
    }

    private void A0C(C0529Br c0529Br, String str, int i10, long j10, byte[] bArr) {
        A0D(this.A0m.A00, this.A0C, str, i10, j10, bArr);
        InterfaceC0523Bh interfaceC0523Bh = c0529Br.A0W;
        C0655Hc c0655Hc = this.A0m;
        interfaceC0523Bh.AEX(c0655Hc, c0655Hc.A07());
        this.A08 += this.A0m.A07();
    }

    public static void A0D(byte[] bArr, long j10, String str, int i10, long j11, byte[] bArr2) {
        byte[] timeCodeData;
        if (j10 == -9223372036854775807L) {
            timeCodeData = bArr2;
        } else {
            int i11 = (int) (j10 / 3600000000L);
            long j12 = j10 - (((long) (i11 * 3600)) * 1000000);
            int i12 = (int) (j12 / 60000000);
            long j13 = j12 - (((long) (i12 * 60)) * 1000000);
            int lastValue = (int) (j13 / 1000000);
            int seconds = (int) ((j13 - (((long) lastValue) * 1000000)) / j11);
            timeCodeData = C0671Hs.A0i(String.format(Locale.US, str, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(lastValue), Integer.valueOf(seconds)));
        }
        System.arraycopy(timeCodeData, 0, bArr, i10, bArr2.length);
    }

    private boolean A0E(C0518Bc c0518Bc, long j10) {
        if (this.A0Y) {
            this.A0J = j10;
            c0518Bc.A00 = this.A0F;
            this.A0Y = false;
            return true;
        }
        boolean z10 = this.A0a;
        String[] strArr = A0q;
        if (strArr[0].charAt(31) == strArr[2].charAt(31)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0q;
        strArr2[1] = "bgcuSmmv9nMD5qNgR1ZnJGCWOsXR4zDF";
        strArr2[5] = "rXrXJdml0w7r8hjghYXvJH5LLiJomjK3";
        if (z10) {
            long j11 = this.A0J;
            if (j11 != -1) {
                c0518Bc.A00 = j11;
                this.A0J = -1L;
                return true;
            }
        }
        return false;
    }

    public static boolean A0F(String str) {
        if (!A03(1006, 5, 58).equals(str) && !A03(1011, 5, 20).equals(str) && !A03(902, 7, 72).equals(str)) {
            String strA03 = A03(953, 14, 105);
            String[] strArr = A0q;
            if (strArr[1].charAt(15) == strArr[5].charAt(15)) {
                A0q[7] = "rYhgwmDh4TKBcj4Uwcvshsmah3Wf4ae0";
                if (!strA03.equals(str) && !A03(923, 15, 86).equals(str) && !A03(909, 14, ShapeTypes.CLOUD_CALLOUT).equals(str) && !A03(938, 15, 24).equals(str) && !A03(967, 16, 18).equals(str) && !A03(983, 15, 111).equals(str)) {
                    String[] strArr2 = A0q;
                    if (strArr2[1].charAt(15) != strArr2[5].charAt(15)) {
                        throw new RuntimeException();
                    }
                    A0q[6] = "rlxG2GXYid9bCHwXApke8Gz33sW";
                    if (!A03(998, 8, 91).equals(str) && !A03(ShapeTypes.FLOW_CHART_MAGNETIC_TAPE, 6, 102).equals(str) && !A03(ShapeTypes.MATH_NOT_EQUAL, 8, 87).equals(str) && !A03(74, 5, ShapeTypes.LEFT_RIGHT_RIBBON).equals(str) && !A03(128, 9, 102).equals(str) && !A03(ShapeTypes.FLOW_CHART_DOCUMENT, 9, 8).equals(str) && !A03(79, 5, ShapeTypes.ELLIPSE_RIBBON).equals(str) && !A03(ShapeTypes.ACCENT_BORDER_CALLOUT_3, 6, 59).equals(str) && !A03(ShapeTypes.GEAR_6, 8, 62).equals(str) && !A03(84, 5, 98).equals(str) && !A03(89, 13, 62).equals(str) && !A03(102, 14, 86).equals(str) && !A03(ShapeTypes.RIBBON, 6, 17).equals(str) && !A03(ShapeTypes.FLOW_CHART_SUMMING_JUNCTION, 8, 39).equals(str) && !A03(160, 13, 79).equals(str)) {
                        boolean zEquals = A03(843, 11, 89).equals(str);
                        String[] strArr3 = A0q;
                        if (strArr3[0].charAt(31) != strArr3[2].charAt(31)) {
                            String[] strArr4 = A0q;
                            strArr4[1] = "DfP1dlVZEdoO22ggDOih4DhJX4h9DttB";
                            strArr4[5] = "iPMsbxRLvFu5COzgJWPWeI2fmUuAHT3S";
                            if (!zEquals && !A03(833, 10, 57).equals(str) && !A03(854, 8, ShapeTypes.WEDGE_ELLIPSE_CALLOUT).equals(str) && !A03(823, 10, ShapeTypes.WEDGE_RECT_CALLOUT).equals(str) && !A03(815, 8, 17).equals(str)) {
                                return false;
                            }
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
        return true;
    }

    public static int[] A0H(int[] iArr, int i10) {
        if (iArr == null) {
            return new int[i10];
        }
        if (iArr.length >= i10) {
            return iArr;
        }
        return new int[Math.max(iArr.length * 2, i10)];
    }

    public final void A0I(int i10) throws C9Y {
        if (i10 == 160) {
            if (this.A04 != 2) {
                return;
            }
            if (!this.A0W) {
                this.A01 |= 1;
            }
            SparseArray<C0529Br> sparseArray = this.A0c;
            int i11 = this.A05;
            String[] strArr = A0q;
            if (strArr[1].charAt(15) != strArr[5].charAt(15)) {
                throw new RuntimeException();
            }
            A0q[6] = "RSkrjtrH0DZIu64VznKeQu280Ie";
            A0B(sparseArray.get(i11), this.A0D);
            this.A04 = 0;
            return;
        }
        if (i10 == 174) {
            if (A0F(this.A0O.A0Y)) {
                C0529Br c0529Br = this.A0O;
                c0529Br.A09(this.A0N, c0529Br.A0N);
                SparseArray<C0529Br> sparseArray2 = this.A0c;
                String[] strArr2 = A0q;
                if (strArr2[1].charAt(15) != strArr2[5].charAt(15)) {
                    throw new RuntimeException();
                }
                String[] strArr3 = A0q;
                strArr3[1] = "74pxEvdQlKznF5jgDPRjEQh8ucb6bJbJ";
                strArr3[5] = "78ui8XRcTlU5cJPgzooakknZ4h2HRrWY";
                sparseArray2.put(this.A0O.A0N, this.A0O);
            }
            this.A0O = null;
            return;
        }
        if (i10 == 19899) {
            int i12 = this.A0B;
            if (i12 != -1) {
                long j10 = this.A0I;
                if (j10 != -1) {
                    if (i12 != 475249515) {
                        return;
                    }
                    this.A0F = j10;
                    return;
                }
            }
            throw new C9Y(A03(667, 50, 26));
        }
        if (i10 == 25152) {
            if (!this.A0O.A0c) {
                return;
            }
            if (this.A0O.A0V != null) {
                this.A0O.A0U = new DrmInitData(new DrmInitData.SchemeData(AnonymousClass99.A04, A03(1024, 10, 63), this.A0O.A0V.A03));
                return;
            }
            throw new C9Y(A03(449, 55, ShapeTypes.ACCENT_BORDER_CALLOUT_2));
        }
        if (i10 == 28032) {
            if (!this.A0O.A0c || this.A0O.A0f == null) {
                return;
            } else {
                throw new C9Y(A03(243, 53, 10));
            }
        }
        if (i10 == 357149030) {
            if (this.A0M == -9223372036854775807L) {
                this.A0M = 1000000L;
            }
            long j11 = this.A0G;
            if (j11 == -9223372036854775807L) {
                return;
            }
            this.A0H = A01(j11);
            return;
        }
        if (i10 != 374648427) {
            if (i10 != 475249515 || this.A0a) {
                return;
            }
            this.A0N.AEd(A02());
            this.A0a = true;
            return;
        }
        if (this.A0c.size() != 0) {
            this.A0N.A5G();
            return;
        }
        throw new C9Y(A03(756, 26, 64));
    }

    public final void A0J(int i10, double d) {
        if (i10 == 181) {
            this.A0O.A0O = (int) d;
            return;
        }
        if (i10 != 17545) {
            switch (i10) {
                case 21969:
                    this.A0O.A06 = (float) d;
                    return;
                case 21970:
                    this.A0O.A07 = (float) d;
                    return;
                case 21971:
                    this.A0O.A04 = (float) d;
                    return;
                case 21972:
                    this.A0O.A05 = (float) d;
                    return;
                case 21973:
                    this.A0O.A02 = (float) d;
                    return;
                case 21974:
                    this.A0O.A03 = (float) d;
                    return;
                case 21975:
                    this.A0O.A08 = (float) d;
                    return;
                case 21976:
                    this.A0O.A09 = (float) d;
                    return;
                case 21977:
                    this.A0O.A00 = (float) d;
                    return;
                case 21978:
                    this.A0O.A01 = (float) d;
                    return;
                default:
                    return;
            }
        }
        long j10 = (long) d;
        if (A0q[6].length() != 27) {
            throw new RuntimeException();
        }
        String[] strArr = A0q;
        strArr[1] = "WDka1mf2CsNw4QigexbDbEebuBmvSt6W";
        strArr[5] = "iBpV8TklpIMmAuqgJkVlWV9x0VAmPj3X";
        this.A0G = j10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x02b2, code lost:
    
        r17.A04 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x02b6, code lost:
    
        r4 = r17.A0b[0];
        r2 = com.facebook.ads.redexgen.X.WI.A0q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02cd, code lost:
    
        if (r2[0].charAt(31) == r2[2].charAt(31)) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x02cf, code lost:
    
        r2 = com.facebook.ads.redexgen.X.WI.A0q;
        r2[3] = "RwuJZhEYbPwrYhgspkpAZU";
        r2[4] = "DTAVHXJ2rXJnopR";
        A08(r20, r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x02df, code lost:
    
        A08(r20, r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0107, code lost:
    
        if (r18 == 163) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0109, code lost:
    
        r1 = r17.A03;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x010d, code lost:
    
        if (r1 >= r17.A02) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010f, code lost:
    
        A08(r20, r5, r17.A0b[r1]);
        A0B(r5, r17.A0D + ((long) ((r17.A03 * r5.A0F) / 1000)));
        r17.A03++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x012b, code lost:
    
        if (r18 == 163) goto L135;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A0K(int r18, int r19, com.facebook.ads.redexgen.X.BW r20) throws java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 830
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.WI.A0K(int, int, com.facebook.ads.redexgen.X.BW):void");
    }

    public final void A0L(int i10, long j10) throws C9Y {
        String strA03 = A03(0, 14, 21);
        if (i10 == 20529) {
            if (j10 == 0) {
                return;
            }
            throw new C9Y(A03(327, 21, 88) + j10 + strA03);
        }
        if (i10 == 20530) {
            if (j10 == 1) {
                return;
            }
            throw new C9Y(A03(348, 21, 41) + j10 + strA03);
        }
        switch (i10) {
            case ShapeTypes.PLUS /* 131 */:
                this.A0O.A0Q = (int) j10;
                return;
            case ShapeTypes.FLOW_CHART_INTERNAL_STORAGE /* 136 */:
                this.A0O.A0Z = j10 == 1;
                return;
            case ShapeTypes.FLOW_CHART_MAGNETIC_DISK /* 155 */:
                this.A0C = A01(j10);
                return;
            case ShapeTypes.FLOW_CHART_ALTERNATE_PROCESS /* 159 */:
                this.A0O.A0B = (int) j10;
                return;
            case ShapeTypes.MATH_PLUS /* 176 */:
                C0529Br c0529Br = this.A0O;
                int i11 = (int) j10;
                if (A0q[6].length() != 27) {
                    c0529Br.A0R = i11;
                    return;
                }
                String[] strArr = A0q;
                strArr[0] = "XVxg7oDCnYjszKvzMZsUUQ807hVNhLoA";
                strArr[2] = "0ue5jS5NLDJS8BF8ykMkIp2Moa1xs6hP";
                c0529Br.A0R = i11;
                return;
            case ShapeTypes.MATH_DIVIDE /* 179 */:
                this.A0Q.A04(A01(j10));
                return;
            case ShapeTypes.CHART_STAR /* 186 */:
                this.A0O.A0J = (int) j10;
                return;
            case 215:
                C0529Br c0529Br2 = this.A0O;
                int i12 = (int) j10;
                if (A0q[6].length() != 27) {
                    c0529Br2.A0N = i12;
                    return;
                }
                String[] strArr2 = A0q;
                strArr2[3] = "l2vw1fgJd0VDbhIrSAi3kG";
                strArr2[4] = "etUjpNfhe8S13q3";
                c0529Br2.A0N = i12;
                return;
            case 231:
                this.A0E = A01(j10);
                return;
            case 241:
                if (this.A0Z) {
                    return;
                }
                this.A0P.A04(j10);
                this.A0Z = true;
                return;
            case 251:
                this.A0W = true;
                return;
            case 16980:
                if (j10 == 3) {
                    return;
                }
                throw new C9Y(A03(296, 16, 108) + j10 + strA03);
            case 17029:
                if (j10 >= 1 && j10 <= 2) {
                    return;
                }
                throw new C9Y(A03(377, 19, 14) + j10 + strA03);
            case 17143:
                if (j10 == 1) {
                    return;
                }
                throw new C9Y(A03(433, 16, 96) + j10 + strA03);
            case 18401:
                if (j10 == 5) {
                    return;
                }
                throw new C9Y(A03(312, 15, 66) + j10 + strA03);
            case 18408:
                if (j10 == 1) {
                    return;
                }
                throw new C9Y(A03(52, 22, 72) + j10 + strA03);
            case 21420:
                this.A0I = this.A0K + j10;
                return;
            case 21432:
                int i13 = (int) j10;
                if (i13 == 0) {
                    this.A0O.A0P = 0;
                    return;
                }
                if (i13 == 1) {
                    this.A0O.A0P = 2;
                    return;
                }
                if (i13 == 3) {
                    this.A0O.A0P = 1;
                    return;
                }
                String[] strArr3 = A0q;
                String str = strArr3[0];
                String str2 = strArr3[2];
                int layout = str.charAt(31);
                if (layout != str2.charAt(31)) {
                    String[] strArr4 = A0q;
                    strArr4[0] = "NNPHYzuIxoVCpcvyGp46FNV8jONBlxcC";
                    strArr4[2] = "dKLj6aoBrKwCeS1TbngdnlPxGSMw9Ifn";
                    if (i13 != 15) {
                        return;
                    }
                    this.A0O.A0P = 3;
                    return;
                }
                break;
            case 21680:
                this.A0O.A0I = (int) j10;
                return;
            case 21682:
                this.A0O.A0H = (int) j10;
                return;
            case 21690:
                this.A0O.A0G = (int) j10;
                return;
            case 21930:
                this.A0O.A0a = j10 == 1;
                return;
            case 22186:
                this.A0O.A0S = j10;
                return;
            case 22203:
                this.A0O.A0T = j10;
                return;
            case 25188:
                this.A0O.A0A = (int) j10;
                return;
            case 2352003:
                this.A0O.A0F = (int) j10;
                return;
            case 2807729:
                this.A0M = j10;
                return;
            default:
                switch (i10) {
                    case 21945:
                        int i14 = (int) j10;
                        if (i14 == 1) {
                            this.A0O.A0C = 2;
                            return;
                        } else {
                            if (i14 != 2) {
                                return;
                            }
                            this.A0O.A0C = 1;
                            return;
                        }
                    case 21946:
                        int i15 = (int) j10;
                        if (i15 != 1) {
                            if (A0q[7].charAt(2) == 'J') {
                                throw new RuntimeException();
                            }
                            String[] strArr5 = A0q;
                            strArr5[1] = "Kj3FE77SqtP8skZgqIoOHsVkhTzxuZMY";
                            strArr5[5] = "lEoYkqiqBcXObqrgLJbRKLzsvFbWD6uL";
                            if (i15 != 16) {
                                String[] strArr6 = A0q;
                                if (strArr6[3].length() != strArr6[4].length()) {
                                    A0q[7] = "mV5wi4RdAtLICzfql5r9CviPSqv5gEzL";
                                    if (i15 == 18) {
                                        this.A0O.A0E = 7;
                                        return;
                                    } else if (i15 != 6 && i15 != 7) {
                                        return;
                                    }
                                }
                            } else {
                                C0529Br c0529Br3 = this.A0O;
                                if (A0q[7].charAt(2) != 'J') {
                                    A0q[7] = "jzNtO6nbghsOK2zNzcbiuAHR0hMudXvD";
                                    c0529Br3.A0E = 6;
                                    return;
                                }
                            }
                        }
                        this.A0O.A0E = 3;
                        return;
                    case 21947:
                        C0529Br c0529Br4 = this.A0O;
                        c0529Br4.A0b = true;
                        int layout2 = A0q[6].length();
                        if (layout2 == 27) {
                            A0q[7] = "cRzVQdX7r3sNL6uNWZqYIbMTncmWUqDN";
                            int layout3 = (int) j10;
                            if (layout3 == 1) {
                                c0529Br4.A0D = 1;
                                return;
                            }
                            if (layout3 == 9) {
                                c0529Br4.A0D = 6;
                                return;
                            } else {
                                if (layout3 != 4 && layout3 != 5 && layout3 != 6 && layout3 != 7) {
                                    return;
                                }
                                this.A0O.A0D = 2;
                                return;
                            }
                        }
                        break;
                    case 21948:
                        this.A0O.A0K = (int) j10;
                        return;
                    case 21949:
                        this.A0O.A0L = (int) j10;
                        return;
                    default:
                        return;
                }
                break;
        }
        throw new RuntimeException();
    }

    public final void A0M(int i10, long j10, long j11) throws C9Y {
        if (i10 == 160) {
            this.A0W = false;
            return;
        }
        if (i10 == 174) {
            this.A0O = new C0529Br(null);
            return;
        }
        if (i10 == 187) {
            this.A0Z = false;
            return;
        }
        if (i10 == 19899) {
            this.A0B = -1;
            if (A0q[7].charAt(2) == 'J') {
                throw new RuntimeException();
            }
            String[] strArr = A0q;
            strArr[1] = "WnX9Xf7tQ76egxzgWKXx7UcXidJkCAmW";
            strArr[5] = "aGO21Sv6KBonhAsgqf6HI5bVGIHydlTh";
            this.A0I = -1L;
            return;
        }
        if (i10 == 20533) {
            this.A0O.A0c = true;
            return;
        }
        if (i10 == 21968) {
            this.A0O.A0b = true;
            return;
        }
        if (i10 != 25152) {
            if (i10 == 408125543) {
                long j12 = this.A0K;
                if (j12 == -1 || j12 == j10) {
                    this.A0K = j10;
                    this.A0L = j11;
                    return;
                }
                throw new C9Y(A03(717, 39, ShapeTypes.BORDER_CALLOUT_3));
            }
            if (i10 != 475249515) {
                if (i10 != 524531317 || this.A0a) {
                    return;
                }
                if (this.A0o && this.A0F != -1) {
                    this.A0Y = true;
                    return;
                } else {
                    this.A0N.AEd(new WU(this.A0H));
                    this.A0a = true;
                    return;
                }
            }
            this.A0Q = new HS();
            this.A0P = new HS();
        }
    }

    public final void A0N(int i10, String str) throws C9Y {
        if (i10 == 134) {
            this.A0O.A0Y = str;
            return;
        }
        if (i10 != 17026) {
            if (i10 == 2274716) {
                this.A0O.A0g = str;
            }
        } else {
            if (A03(1034, 4, ShapeTypes.BORDER_CALLOUT_3).equals(str) || A03(1016, 8, ShapeTypes.RIBBON).equals(str)) {
                return;
            }
            throw new C9Y(A03(369, 8, ShapeTypes.WEDGE_RECT_CALLOUT) + str + A03(0, 14, 21));
        }
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void A8V(BX bx) {
        this.A0N = bx;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final int ADp(BW bw, C0518Bc c0518Bc) throws InterruptedException, IOException {
        this.A0V = false;
        boolean zADr = true;
        while (zADr && !this.A0V) {
            zADr = this.A0d.ADr(bw);
            if (zADr && A0E(c0518Bc, bw.A7P())) {
                return 1;
            }
        }
        if (zADr) {
            return 0;
        }
        int i10 = 0;
        while (true) {
            SparseArray<C0529Br> sparseArray = this.A0c;
            String[] strArr = A0q;
            String str = strArr[0];
            String str2 = strArr[2];
            int iCharAt = str.charAt(31);
            int i11 = str2.charAt(31);
            if (iCharAt == i11) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0q;
            strArr2[3] = "Tajypdz7aNAm7FibYO8x24";
            strArr2[4] = "TBunjD0UUDKaUo7";
            int i12 = sparseArray.size();
            if (i10 < i12) {
                this.A0c.valueAt(i10).A07();
                i10++;
            } else {
                return -1;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void AEc(long j10, long j11) {
        this.A0E = -9223372036854775807L;
        this.A04 = 0;
        this.A0d.reset();
        this.A0e.A06();
        A05();
        for (int i10 = 0; i10 < i; i10++) {
            this.A0c.valueAt(i10).A08();
        }
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final boolean AFL(BW bw) throws InterruptedException, IOException {
        return new Bt().A01(bw);
    }
}
