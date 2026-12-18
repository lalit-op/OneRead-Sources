package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WF implements BV {
    public static byte[] A0E;
    public static String[] A0F = {"FKupPKXcsIkycQ3l5ptAH5wluEqc6YoI", "RW", "ogqWAOna8QODFLIqijT7vOYnhApvYyU7", "UAOUtvFDqNmRNLgZ1GU6DrNnbPesxUgh", "z4WGtVpeHmr0jWMfeyoB2cmDzFByDj9w", "gdGWUcFUabEj8aTRXEAi5amp", "tmhvTid", "WDNv6R6VbALBmvSk6DCmHF7NFi0i9puO"};
    public static final BY A0G;
    public static final int A0H;
    public static final int A0I;
    public static final int A0J;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public BX A04;
    public InterfaceC0523Bh A05;
    public WG A06;
    public Metadata A07;
    public final int A08;
    public final long A09;
    public final BZ A0A;
    public final Ba A0B;
    public final Bb A0C;
    public final C0655Hc A0D;

    public static String A04(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 31);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A0E = new byte[]{-94, -57, -65, -56, -110, -92, -96, -79, -94, -89, -92, -93, Field.SHAPE, -77, -82, -82, Field.SHAPE, -84, -96, -83, -72, Field.SHAPE, -95, -72, -77, -92, -78, 109, -115, 121, -119, -128, -100, -83, -78, -85};
    }

    static {
        A05();
        A0G = new WH();
        A0J = C0671Hs.A08(A04(32, 4, 37));
        A0H = C0671Hs.A08(A04(0, 4, 58));
        A0I = C0671Hs.A08(A04(28, 4, 24));
    }

    public WF() {
        this(0);
    }

    public WF(int i10) {
        this(i10, -9223372036854775807L);
    }

    public WF(int i10, long j10) {
        this.A08 = i10;
        this.A09 = j10;
        this.A0D = new C0655Hc(10);
        this.A0C = new Bb();
        this.A0A = new BZ();
        this.A02 = -9223372036854775807L;
        this.A0B = new Ba();
    }

    private int A00(BW bw) throws InterruptedException, IOException {
        if (this.A00 == 0) {
            bw.AES();
            if (!bw.ADQ(this.A0D.A00, 0, 4, true)) {
                return -1;
            }
            this.A0D.A0Y(0);
            int iA08 = this.A0D.A08();
            int sampleHeaderData = this.A01;
            if (A06(iA08, sampleHeaderData)) {
                int sampleHeaderData2 = Bb.A00(iA08);
                if (sampleHeaderData2 != -1) {
                    Bb.A04(iA08, this.A0C);
                    if (this.A02 == -9223372036854775807L) {
                        WG wg2 = this.A06;
                        long jA7P = bw.A7P();
                        if (A0F[0].charAt(7) == '2') {
                            throw new RuntimeException();
                        }
                        A0F[5] = "uwsYCHPiCgNXlhDD9rc7dT19";
                        this.A02 = wg2.A7q(jA7P);
                        if (this.A09 != -9223372036854775807L) {
                            this.A02 += this.A09 - this.A06.A7q(0L);
                        }
                    }
                    int sampleHeaderData3 = this.A0C.A02;
                    this.A00 = sampleHeaderData3;
                }
            }
            bw.AFJ(1);
            this.A01 = 0;
            return 0;
        }
        int iAEW = this.A05.AEW(bw, this.A00, true);
        if (iAEW == -1) {
            return -1;
        }
        int bytesAppended = this.A00;
        this.A00 = bytesAppended - iAEW;
        int bytesAppended2 = this.A00;
        if (bytesAppended2 > 0) {
            return 0;
        }
        long j10 = this.A02;
        long j11 = this.A03 * 1000000;
        int bytesAppended3 = this.A0C.A03;
        this.A05.AEY(j10 + (j11 / ((long) bytesAppended3)), 1, this.A0C.A02, 0, null);
        long j12 = this.A03;
        int bytesAppended4 = this.A0C.A04;
        this.A03 = j12 + ((long) bytesAppended4);
        this.A00 = 0;
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0035, code lost:
    
        if (r3 == r0) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int A01(com.facebook.ads.redexgen.X.C0655Hc r4, int r5) {
        /*
            int r1 = r4.A07()
            int r0 = r5 + 4
            if (r1 < r0) goto L3e
            r4.A0Y(r5)
            int r3 = r4.A08()
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.WF.A0F
            r0 = 4
            r1 = r2[r0]
            r0 = 3
            r2 = r2[r0]
            r0 = 21
            char r1 = r1.charAt(r0)
            char r0 = r2.charAt(r0)
            if (r1 == r0) goto L38
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.WF.A0F
            java.lang.String r1 = "RZ9mFeyNnV0sPgPCsPCuasZg37Uzdp17"
            r0 = 4
            r2[r0] = r1
            java.lang.String r1 = "fK9CAyTZYj28knSP6u8xHPIK1qnXYcxa"
            r0 = 3
            r2[r0] = r1
            int r0 = com.facebook.ads.redexgen.X.WF.A0J
            if (r3 == r0) goto L37
            int r0 = com.facebook.ads.redexgen.X.WF.A0H
            if (r3 != r0) goto L3e
        L37:
            return r3
        L38:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L3e:
            int r1 = r4.A07()
            r0 = 40
            if (r1 < r0) goto L54
            r0 = 36
            r4.A0Y(r0)
            int r1 = r4.A08()
            int r0 = com.facebook.ads.redexgen.X.WF.A0I
            if (r1 != r0) goto L54
            return r0
        L54:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.WF.A01(com.facebook.ads.redexgen.X.Hc, int):int");
    }

    private WG A02(BW bw) throws InterruptedException, IOException {
        bw.ADP(this.A0D.A00, 0, 4);
        this.A0D.A0Y(0);
        Bb.A04(this.A0D.A08(), this.A0C);
        return new C0556Dd(bw.A70(), bw.A7P(), this.A0C);
    }

    private WG A03(BW bw) throws InterruptedException, IOException {
        C0655Hc c0655Hc = new C0655Hc(this.A0C.A02);
        bw.ADP(c0655Hc.A00, 0, this.A0C.A02);
        int i10 = 21;
        if ((this.A0C.A05 & 1) != 0) {
            int i11 = this.A0C.A01;
            if (A0F[5].length() != 24) {
                throw new RuntimeException();
            }
            String[] strArr = A0F;
            strArr[6] = "1a7oiXE";
            strArr[1] = "rh";
            if (i11 != 1) {
                i10 = 36;
            }
        } else if (this.A0C.A01 == 1) {
            i10 = 13;
        }
        int xingBase = A01(c0655Hc, i10);
        if (xingBase == A0J || xingBase == A0H) {
            C0554Cy c0554CyA01 = C0554Cy.A01(bw.A70(), bw.A7P(), this.A0C, c0655Hc);
            if (c0554CyA01 != null && !this.A0A.A03()) {
                bw.AES();
                bw.A3L(i10 + ShapeTypes.FLOW_CHART_MANUAL_INPUT);
                C0655Hc frame = this.A0D;
                bw.ADP(frame.A00, 0, 3);
                C0655Hc frame2 = this.A0D;
                frame2.A0Y(0);
                BZ bz = this.A0A;
                C0655Hc frame3 = this.A0D;
                bz.A04(frame3.A0G());
            }
            bw.AFJ(this.A0C.A02);
            if (c0554CyA01 != null && !c0554CyA01.A8v() && xingBase == A0H) {
                return A02(bw);
            }
            return c0554CyA01;
        }
        if (xingBase == A0I) {
            DE deA00 = DE.A00(bw.A70(), bw.A7P(), this.A0C, c0655Hc);
            bw.AFJ(this.A0C.A02);
            return deA00;
        }
        bw.AES();
        return null;
    }

    public static boolean A06(int i10, long j10) {
        return ((long) ((-128000) & i10)) == ((-128000) & j10);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0092  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x00db  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:56:0x0107  */
    /* JADX WARN: Code duplicated, block: B:58:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0117  */
    /* JADX WARN: Code duplicated, block: B:69:0x009f A[EDGE_INSN: B:69:0x009f->B:29:0x009f BREAK  A[LOOP:0: B:22:0x0076->B:76:0x0076], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x009f A[EDGE_INSN: B:72:0x009f->B:29:0x009f BREAK  A[LOOP:0: B:22:0x0076->B:76:0x0076], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x009f A[EDGE_INSN: B:75:0x009f->B:29:0x009f BREAK  A[LOOP:0: B:22:0x0076->B:76:0x0076], SYNTHETIC] */
    private boolean A07(BW bw, boolean z10) throws InterruptedException, IOException {
        byte[] bArr;
        boolean z11;
        int candidateSynchronizedHeaderData;
        int validFrameCount;
        int candidateSynchronizedHeaderData2;
        int validFrameCount2;
        int iA08;
        int candidateSynchronizedHeaderData3;
        int frameSize = 0;
        int i10 = 0;
        int peekedId3Bytes = 0;
        int searchedBytes = 0;
        int headerData = z10 ? 16384 : 131072;
        bw.AES();
        if (bw.A7P() == 0) {
            int i11 = this.A08;
            String[] strArr = A0F;
            String str = strArr[4];
            String str2 = strArr[3];
            int candidateSynchronizedHeaderData4 = str.charAt(21);
            int validFrameCount3 = str2.charAt(21);
            if (candidateSynchronizedHeaderData4 != validFrameCount3) {
                String[] strArr2 = A0F;
                strArr2[6] = "aodgJ9F";
                strArr2[1] = "Mh";
                int validFrameCount4 = i11 & 2;
                int validFrameCount5 = validFrameCount4 != 0 ? 1 : 0;
                this.A07 = this.A0B.A00(bw, validFrameCount5 != 0 ? BZ.A04 : null);
                Metadata metadata = this.A07;
                if (metadata != null) {
                    BZ bz = this.A0A;
                    int candidateSynchronizedHeaderData5 = A0F[5].length();
                    if (candidateSynchronizedHeaderData5 != 24) {
                        String[] strArr3 = A0F;
                        strArr3[2] = "kwUpXSrSJ0NLH72x1DIQc8Fq054MCj03";
                        strArr3[7] = "uritoxjB27zl8eiC6KQaQvgdEg1vP6Ps";
                        bz.A05(metadata);
                    } else {
                        A0F[0] = "W2SW3glva3ohlkheP4GgDHO6E3mNlxjo";
                        bz.A05(metadata);
                    }
                }
                peekedId3Bytes = (int) bw.A7K();
                if (!z10) {
                    bw.AFJ(peekedId3Bytes);
                }
                while (true) {
                    bArr = this.A0D.A00;
                    if (frameSize > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    String[] strArr4 = A0F;
                    String str3 = strArr4[4];
                    String str4 = strArr4[3];
                    candidateSynchronizedHeaderData = str3.charAt(21);
                    validFrameCount = str4.charAt(21);
                    if (candidateSynchronizedHeaderData != validFrameCount) {
                        A0F[0] = "F41ajW8QxYjYysO7QQhMOwz5jLXMzQYc";
                        if (!bw.ADQ(bArr, 0, 4, z11)) {
                            break;
                        }
                        this.A0D.A0Y(0);
                        iA08 = this.A0D.A08();
                        if ((i10 == 0 && !A06(iA08, i10)) || (candidateSynchronizedHeaderData3 = Bb.A00(iA08)) == -1) {
                            int candidateSynchronizedHeaderData6 = searchedBytes + 1;
                            if (searchedBytes == headerData) {
                                if (z10) {
                                    return false;
                                }
                                throw new C9Y(A04(4, 24, 32));
                            }
                            frameSize = 0;
                            i10 = 0;
                            if (z10) {
                                bw.AES();
                                int validFrameCount6 = peekedId3Bytes + candidateSynchronizedHeaderData6;
                                bw.A3L(validFrameCount6);
                            } else {
                                bw.AFJ(1);
                            }
                            searchedBytes = candidateSynchronizedHeaderData6;
                        } else {
                            frameSize++;
                            if (frameSize == 1) {
                                Bb.A04(iA08, this.A0C);
                                i10 = iA08;
                            } else if (frameSize == 4) {
                                break;
                            }
                            int validFrameCount7 = candidateSynchronizedHeaderData3 - 4;
                            bw.A3L(validFrameCount7);
                        }
                    } else {
                        if (!bw.ADQ(bArr, 0, 4, z11)) {
                            break;
                        }
                        this.A0D.A0Y(0);
                        iA08 = this.A0D.A08();
                        if (i10 == 0) {
                            frameSize++;
                            if (frameSize == 1) {
                                Bb.A04(iA08, this.A0C);
                                i10 = iA08;
                            } else if (frameSize == 4) {
                                break;
                                break;
                            }
                            int validFrameCount8 = candidateSynchronizedHeaderData3 - 4;
                            bw.A3L(validFrameCount8);
                        } else {
                            frameSize++;
                            if (frameSize == 1) {
                                Bb.A04(iA08, this.A0C);
                                i10 = iA08;
                            } else if (frameSize == 4) {
                                break;
                                break;
                            }
                            int validFrameCount9 = candidateSynchronizedHeaderData3 - 4;
                            bw.A3L(validFrameCount9);
                        }
                    }
                }
                if (z10) {
                    bw.AFJ(peekedId3Bytes + searchedBytes);
                } else {
                    bw.AES();
                }
                this.A01 = i10;
                String[] strArr5 = A0F;
                String str5 = strArr5[2];
                String str6 = strArr5[7];
                candidateSynchronizedHeaderData2 = str5.charAt(28);
                validFrameCount2 = str6.charAt(28);
                if (candidateSynchronizedHeaderData2 != validFrameCount2) {
                    A0F[0] = "JRrUIGwZBJczcB1fqhgNVGoVSbza2n0c";
                    return true;
                }
            }
        } else {
            while (true) {
                bArr = this.A0D.A00;
                if (frameSize > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                String[] strArr6 = A0F;
                String str7 = strArr6[4];
                String str8 = strArr6[3];
                candidateSynchronizedHeaderData = str7.charAt(21);
                validFrameCount = str8.charAt(21);
                if (candidateSynchronizedHeaderData != validFrameCount) {
                    A0F[0] = "F41ajW8QxYjYysO7QQhMOwz5jLXMzQYc";
                    if (!bw.ADQ(bArr, 0, 4, z11)) {
                        break;
                        break;
                    }
                    this.A0D.A0Y(0);
                    iA08 = this.A0D.A08();
                    if (i10 == 0) {
                        frameSize++;
                        if (frameSize == 1) {
                            Bb.A04(iA08, this.A0C);
                            i10 = iA08;
                        } else if (frameSize == 4) {
                            break;
                            break;
                        }
                        int validFrameCount10 = candidateSynchronizedHeaderData3 - 4;
                        bw.A3L(validFrameCount10);
                    } else {
                        frameSize++;
                        if (frameSize == 1) {
                            Bb.A04(iA08, this.A0C);
                            i10 = iA08;
                        } else if (frameSize == 4) {
                            break;
                            break;
                        }
                        int validFrameCount11 = candidateSynchronizedHeaderData3 - 4;
                        bw.A3L(validFrameCount11);
                    }
                } else {
                    if (!bw.ADQ(bArr, 0, 4, z11)) {
                        break;
                        break;
                    }
                    this.A0D.A0Y(0);
                    iA08 = this.A0D.A08();
                    if (i10 == 0) {
                        frameSize++;
                        if (frameSize == 1) {
                            Bb.A04(iA08, this.A0C);
                            i10 = iA08;
                        } else if (frameSize == 4) {
                            break;
                            break;
                        }
                        int validFrameCount12 = candidateSynchronizedHeaderData3 - 4;
                        bw.A3L(validFrameCount12);
                    } else {
                        frameSize++;
                        if (frameSize == 1) {
                            Bb.A04(iA08, this.A0C);
                            i10 = iA08;
                        } else if (frameSize == 4) {
                            break;
                            break;
                        }
                        int validFrameCount13 = candidateSynchronizedHeaderData3 - 4;
                        bw.A3L(validFrameCount13);
                    }
                }
            }
            if (z10) {
                bw.AFJ(peekedId3Bytes + searchedBytes);
            } else {
                bw.AES();
            }
            this.A01 = i10;
            String[] strArr7 = A0F;
            String str9 = strArr7[2];
            String str10 = strArr7[7];
            candidateSynchronizedHeaderData2 = str9.charAt(28);
            validFrameCount2 = str10.charAt(28);
            if (candidateSynchronizedHeaderData2 != validFrameCount2) {
                A0F[0] = "JRrUIGwZBJczcB1fqhgNVGoVSbza2n0c";
                return true;
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void A8V(BX bx) {
        this.A04 = bx;
        this.A05 = this.A04.AFc(0, 1);
        this.A04.A5G();
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final int ADp(BW bw, C0518Bc c0518Bc) throws InterruptedException, IOException {
        if (this.A01 == 0) {
            try {
                A07(bw, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.A06 == null) {
            this.A06 = A03(bw);
            WG wg2 = this.A06;
            if (wg2 == null || (!wg2.A8v() && (this.A08 & 1) != 0)) {
                this.A06 = A02(bw);
            }
            this.A04.AEd(this.A06);
            this.A05.A5X(Format.A05(null, this.A0C.A06, null, -1, 4096, this.A0C.A01, this.A0C.A03, -1, this.A0A.A00, this.A0A.A01, null, null, 0, null, (this.A08 & 2) != 0 ? null : this.A07));
        }
        return A00(bw);
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void AEc(long j10, long j11) {
        this.A01 = 0;
        this.A02 = -9223372036854775807L;
        this.A03 = 0L;
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final boolean AFL(BW bw) throws InterruptedException, IOException {
        return A07(bw, true);
    }
}
