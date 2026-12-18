package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class W6 implements BV, InterfaceC0520Be {
    public static byte[] A0J;
    public static String[] A0K = {"NMENm2VVY4CjFU7qkzTmTxviYk7AnS7Z", "JBVFfjWytxpjUnZZ6lInsU7tzfFzOPaX", "YaevPinMBRqhVFzNm59vwI8bFO4cI8AD", "52TqclTutshaaFkrwJ4nyJTeA2xWvRpu", "JGseDZtum4mqdbq3nSxMUnsGXrSMUYmk", "xuKwDkc3QqvJvTm3i1k9vAbPWWVSjov2", "2GdyUNwnHd6eSNq3THJOdF5Wjs3u7UdX", "VVA8bJ0ju0kVaqoWpNH4VPWsYewebzZE"};
    public static final BY A0L;
    public static final int A0M;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public BX A09;
    public C0655Hc A0A;
    public boolean A0B;
    public CB[] A0C;
    public long[][] A0D;
    public final int A0E;
    public final C0655Hc A0F;
    public final C0655Hc A0G;
    public final C0655Hc A0H;
    public final ArrayDeque<WE> A0I;

    public static String A04(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0J, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 32);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0J = new byte[]{107, Field.GREETINGLINE, Field.FILESIZE, Field.FORMCHECKBOX, 10, Field.AUTOTEXTLIST, Field.INCLUDEPICTURE, 80, Field.AUTOTEXT, 10, Field.FORMTEXT, Field.AUTOTEXT, Field.AUTOTEXTLIST, Field.AUTOTEXTLIST, 10, Field.GREETINGLINE, Field.SECTIONPAGES, Field.MERGESEQ, Field.INCLUDETEXT, 10, Field.SECTIONPAGES, Field.AUTOTEXT, Field.MERGESEQ, 78, Field.AUTOTEXT, Field.HYPERLINK, 10, Field.FORMTEXT, Field.AUTOTEXT, Field.INCLUDETEXT, 77, Field.GREETINGLINE, Field.SECTIONPAGES, 10, 2, Field.SHAPE, Field.INCLUDETEXT, Field.AUTOTEXTLIST, Field.SHAPE, Field.LISTNUM, Field.LISTNUM, Field.FILESIZE, Field.HYPERLINK, Field.GREETINGLINE, Field.AUTOTEXT, 78, 3, 4, 104, 109, Field.SYMBOL, Field.SYMBOL};
    }

    static {
        A07();
        A0L = new W7();
        A0M = C0671Hs.A08(A04(48, 4, 57));
    }

    public W6() {
        this(0);
    }

    public W6(int i10) {
        this.A0E = i10;
        this.A0F = new C0655Hc(16);
        this.A0I = new ArrayDeque<>();
        this.A0H = new C0655Hc(HY.A03);
        this.A0G = new C0655Hc(4);
        this.A06 = -1;
    }

    private int A00(long j10) {
        long sampleAccumulatedBytes = Long.MAX_VALUE;
        int i10 = 1;
        int i11 = -1;
        long j11 = Long.MAX_VALUE;
        long j12 = Long.MAX_VALUE;
        int trackIndex = 1;
        int minAccumulatedBytesTrackIndex = -1;
        int i12 = 0;
        while (true) {
            CB[] cbArr = this.A0C;
            if (i12 >= cbArr.length) {
                if (j12 == Long.MAX_VALUE || trackIndex == 0) {
                    return i11;
                }
                long preferredSkipAmount = 10485760 + j12;
                if (j11 < preferredSkipAmount) {
                    return i11;
                }
                return minAccumulatedBytesTrackIndex;
            }
            CB cb2 = cbArr[i12];
            int i13 = cb2.A00;
            if (i13 != cb2.A03.A01) {
                long j13 = cb2.A03.A06[i13];
                String[] strArr = A0K;
                if (strArr[2].charAt(0) == strArr[4].charAt(0)) {
                    throw new RuntimeException();
                }
                A0K[7] = "SNUxNBsUQVazn7VwiZNUPsjETt3vlrb9";
                long j14 = this.A0D[i12][i13];
                long j15 = j13 - j10;
                int i14 = (j15 < 0 || j15 >= 262144) ? 1 : 0;
                if ((i14 == 0 && i10 != 0) || (i14 == i10 && j15 < sampleAccumulatedBytes)) {
                    i10 = i14;
                    sampleAccumulatedBytes = j15;
                    i11 = i12;
                    j11 = j14;
                }
                if (j14 < j12) {
                    j12 = j14;
                    trackIndex = i14;
                    minAccumulatedBytesTrackIndex = i12;
                }
            }
            i12++;
        }
    }

    private int A01(BW bw, C0518Bc c0518Bc) throws InterruptedException, IOException {
        int i10;
        long jA7P = bw.A7P();
        if (this.A06 == -1) {
            this.A06 = A00(jA7P);
            if (this.A06 == -1) {
                return -1;
            }
        }
        CB cb2 = this.A0C[this.A06];
        InterfaceC0523Bh trackOutput = cb2.A01;
        int i11 = cb2.A00;
        long j10 = cb2.A03.A06[i11];
        int i12 = cb2.A03.A05[i11];
        long j11 = (j10 - jA7P) + ((long) this.A04);
        if (j11 < 0 || j11 >= 262144) {
            c0518Bc.A00 = j10;
            return 1;
        }
        if (cb2.A02.A02 == 1) {
            j11 += 8;
            i12 -= 8;
        }
        bw.AFJ((int) j11);
        int sampleSize = cb2.A02.A01;
        String[] strArr = A0K;
        if (strArr[5].charAt(6) == strArr[3].charAt(6)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0K;
        strArr2[2] = "Kr0RNkXRcq3MKFcdyeDViEL730qvS1Or";
        strArr2[4] = "dsHpYadjIesMKkl8nKWo5Xy2zI1EHMvq";
        if (sampleSize != 0) {
            byte[] bArr = this.A0G.A00;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int nalUnitLengthFieldLength = cb2.A02.A01;
            int i13 = 4 - cb2.A02.A01;
            while (this.A04 < i12) {
                int i14 = this.A05;
                if (i14 == 0) {
                    bw.readFully(this.A0G.A00, i13, nalUnitLengthFieldLength);
                    this.A0G.A0Y(0);
                    this.A05 = this.A0G.A0H();
                    this.A0H.A0Y(0);
                    trackOutput.AEX(this.A0H, 4);
                    this.A04 += 4;
                    i12 += i13;
                } else {
                    int iAEW = trackOutput.AEW(bw, i14, false);
                    this.A04 += iAEW;
                    this.A05 -= iAEW;
                }
            }
            i10 = 0;
        } else {
            while (true) {
                int i15 = this.A04;
                if (i15 >= i12) {
                    break;
                }
                int iAEW2 = trackOutput.AEW(bw, i12 - i15, false);
                this.A04 += iAEW2;
                this.A05 -= iAEW2;
            }
            i10 = 0;
        }
        long[] jArr = cb2.A03.A07;
        String[] strArr3 = A0K;
        if (strArr3[0].charAt(11) != strArr3[1].charAt(11)) {
            A0K[6] = "rOKgrdqhHdXOkXubOIefZGVtdh7cvyNY";
            trackOutput.AEY(jArr[i11], cb2.A03.A04[i11], i12, 0, null);
            cb2.A00 += 0;
            this.A06 = -1;
            this.A04 = i10;
            this.A05 = i10;
            return i10;
        }
        A0K[6] = "wHchi0wLq1ErSeSpKTFcZRDvkUCQV0RS";
        trackOutput.AEY(jArr[i11], cb2.A03.A04[i11], i12, 0, null);
        cb2.A00++;
        this.A06 = -1;
        this.A04 = i10;
        this.A05 = i10;
        return i10;
    }

    public static int A02(CK ck, long j10) {
        int iA00 = ck.A00(j10);
        if (iA00 == -1) {
            return ck.A01(j10);
        }
        return iA00;
    }

    public static long A03(CK ck, long j10, long j11) {
        int iA02 = A02(ck, j10);
        if (iA02 == -1) {
            return j11;
        }
        long jMin = Math.min(ck.A06[iA02], j11);
        if (A0K[6].charAt(20) == 'b') {
            throw new RuntimeException();
        }
        String[] strArr = A0K;
        strArr[5] = "p3vbyKglgBhvg6ga7RihuDYjPakbSwaT";
        strArr[3] = "aiiDKqFmbgCXZZv8uVJN0mXFbRvDRlE6";
        return jMin;
    }

    private ArrayList<CK> A05(WE we2, BZ bz, boolean z10) throws C9Y {
        CH chA0C;
        ArrayList<CK> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < we2.A01.size(); i10++) {
            WE we3 = we2.A01.get(i10);
            int i11 = ((AbstractC0532Bw) we3).A00;
            if (i11 == AbstractC0532Bw.A1M && (chA0C = C1.A0C(we3, we2.A07(AbstractC0532Bw.A0o), -9223372036854775807L, null, z10, this.A0B)) != null) {
                CK ckA0E = C1.A0E(chA0C, we3.A06(AbstractC0532Bw.A0e).A06(AbstractC0532Bw.A0i).A06(AbstractC0532Bw.A17), bz);
                if (ckA0E.A01 != 0) {
                    arrayList.add(ckA0E);
                }
            }
        }
        return arrayList;
    }

    private void A06() {
        this.A03 = 0;
        this.A00 = 0;
    }

    private void A08(long j10) throws C9Y {
        while (true) {
            boolean zIsEmpty = this.A0I.isEmpty();
            if (A0K[7].charAt(14) == 'r') {
                throw new RuntimeException();
            }
            String[] strArr = A0K;
            strArr[0] = "xKK31fned0mjTVppOAxzoNj9viNrlryO";
            strArr[1] = "3HkC7zoZl6jjTlZPcBHC3lXiUTtQlSXh";
            if (!zIsEmpty && this.A0I.peek().A00 == j10) {
                WE wePop = this.A0I.pop();
                if (((AbstractC0532Bw) wePop).A00 == AbstractC0532Bw.A0k) {
                    A0A(wePop);
                    this.A0I.clear();
                    this.A03 = 2;
                } else if (!this.A0I.isEmpty()) {
                    WE containerAtom = this.A0I.peek();
                    containerAtom.A08(wePop);
                }
            } else {
                if (this.A03 != 2) {
                    A06();
                    return;
                }
                return;
            }
        }
    }

    private void A09(long j10) {
        for (CB cb2 : this.A0C) {
            CK ck = cb2.A03;
            int iA00 = ck.A00(j10);
            if (iA00 == -1) {
                iA00 = ck.A01(j10);
            }
            cb2.A00 = iA00;
            if (A0K[6].charAt(20) == 'b') {
                throw new RuntimeException();
            }
            String[] strArr = A0K;
            strArr[5] = "MNnvCsSYuz9FkO9KQczdYnABN7zTLwyu";
            strArr[3] = "oflUn1lXrJVPIzwz3GYNJmaWxDOTuoWv";
        }
    }

    private void A0A(WE we2) throws C9Y {
        ArrayList<CK> arrayListA05;
        int trackCount = -1;
        long jMax = -9223372036854775807L;
        ArrayList arrayList = new ArrayList();
        Metadata metadataA0F = null;
        BZ bz = new BZ();
        WD wdA07 = we2.A07(AbstractC0532Bw.A1Q);
        if (wdA07 != null && (metadataA0F = C1.A0F(wdA07, this.A0B)) != null) {
            bz.A05(metadataA0F);
        }
        try {
            arrayListA05 = A05(we2, bz, (this.A0E & 1) != 0);
        } catch (WA unused) {
            bz = new BZ();
            arrayListA05 = A05(we2, bz, true);
        }
        int size = arrayListA05.size();
        for (int i10 = 0; i10 < size; i10++) {
            CK ck = arrayListA05.get(i10);
            CH ch2 = ck.A03;
            CB cb2 = new CB(ch2, ck, this.A09.AFc(i10, ch2.A03));
            Format formatA0F = ch2.A07.A0F(ck.A00 + 30);
            if (ch2.A03 == 1) {
                if (bz.A03()) {
                    formatA0F = formatA0F.A0G(bz.A00, bz.A01);
                }
                if (metadataA0F != null) {
                    formatA0F = formatA0F.A0J(metadataA0F);
                }
            }
            cb2.A01.A5X(formatA0F);
            jMax = Math.max(jMax, ch2.A04 != -9223372036854775807L ? ch2.A04 : ck.A02);
            if (ch2.A03 == 2 && trackCount == -1) {
                trackCount = arrayList.size();
            }
            arrayList.add(cb2);
        }
        this.A02 = trackCount;
        this.A08 = jMax;
        this.A0C = (CB[]) arrayList.toArray(new CB[arrayList.size()]);
        this.A0D = A0G(this.A0C);
        this.A09.A5G();
        this.A09.AEd(this);
    }

    public static boolean A0B(int i10) {
        return i10 == AbstractC0532Bw.A0k || i10 == AbstractC0532Bw.A1M || i10 == AbstractC0532Bw.A0e || i10 == AbstractC0532Bw.A0i || i10 == AbstractC0532Bw.A17 || i10 == AbstractC0532Bw.A0O;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    public static boolean A0C(int i10) {
        if (i10 != AbstractC0532Bw.A0d && i10 != AbstractC0532Bw.A0o) {
            int i11 = AbstractC0532Bw.A0W;
            String[] strArr = A0K;
            if (strArr[2].charAt(0) == strArr[4].charAt(0)) {
                throw new RuntimeException();
            }
            A0K[7] = "Lbfp0NvNFR61AEm901fhAiQEZdUAojSN";
            if (i10 != i11 && i10 != AbstractC0532Bw.A1B && i10 != AbstractC0532Bw.A1E && i10 != AbstractC0532Bw.A1C) {
                int i12 = AbstractC0532Bw.A0D;
                String[] strArr2 = A0K;
                if (strArr2[0].charAt(11) != strArr2[1].charAt(11)) {
                    String[] strArr3 = A0K;
                    strArr3[2] = "AcWpjtb96ZMDu8ZbPmw7y3S9ldwHNTMG";
                    strArr3[4] = "liNDCAzQcSMqwn5YpITrjlM20opaDBZf";
                    if (i10 != i12) {
                        if (i10 == AbstractC0532Bw.A0P && i10 != AbstractC0532Bw.A1A && i10 != AbstractC0532Bw.A1D && i10 != AbstractC0532Bw.A1F && i10 != AbstractC0532Bw.A18 && i10 != AbstractC0532Bw.A0C && i10 != AbstractC0532Bw.A1K && i10 != AbstractC0532Bw.A0V && i10 != AbstractC0532Bw.A1Q) {
                            return false;
                        }
                    }
                } else {
                    A0K[6] = "Et4fiiNPrE1ktHaAFcacRxoSMiMckR7G";
                    if (i10 != i12) {
                        if (i10 == AbstractC0532Bw.A0P) {
                        }
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x012c  */
    private boolean A0D(BW bw) throws InterruptedException, IOException {
        if (this.A00 == 0) {
            if (!bw.ADu(this.A0F.A00, 0, 8, true)) {
                return false;
            }
            this.A00 = 8;
            this.A0F.A0Y(0);
            this.A07 = this.A0F.A0M();
            this.A01 = this.A0F.A08();
        }
        long endPosition = this.A07;
        if (endPosition == 1) {
            bw.readFully(this.A0F.A00, 8, 8);
            int headerBytesRemaining = this.A00;
            this.A00 = headerBytesRemaining + 8;
            this.A07 = this.A0F.A0N();
        } else if (endPosition == 0) {
            long jA70 = bw.A70();
            if (jA70 == -1 && !this.A0I.isEmpty()) {
                WE wePeek = this.A0I.peek();
                String[] strArr = A0K;
                if (strArr[0].charAt(11) != strArr[1].charAt(11)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0K;
                strArr2[2] = "Y6YGZv93ZuaTG8VKRMqoKTcHxa4CyU5s";
                strArr2[4] = "FFKbnBThmWx8ffVkKuWdFuDu950VBi9q";
                jA70 = wePeek.A00;
            }
            String[] strArr3 = A0K;
            if (strArr3[0].charAt(11) != strArr3[1].charAt(11)) {
                String[] strArr4 = A0K;
                strArr4[2] = "ugTmpqu3zmSn1kJoBPr5aOxqvcpaMzJE";
                strArr4[4] = "H3dhpZSJ1Chdl4exfdGGuKA1AJd0x5s1";
                if (jA70 != -1) {
                    this.A07 = (jA70 - bw.A7P()) + ((long) this.A00);
                }
            } else {
                String[] strArr5 = A0K;
                strArr5[5] = "kSEId9swLLOilCfe7rS6ohoMdmP2xe9n";
                strArr5[3] = "aRADAydnlpBl2XluL5U3tUuHw5s08YEm";
                if (jA70 != -1) {
                    this.A07 = (jA70 - bw.A7P()) + ((long) this.A00);
                }
            }
        }
        if (this.A07 >= this.A00) {
            if (A0B(this.A01)) {
                long jA7P = (bw.A7P() + this.A07) - ((long) this.A00);
                this.A0I.push(new WE(this.A01, jA7P));
                if (this.A07 == this.A00) {
                    A08(jA7P);
                } else {
                    A06();
                }
            } else if (A0C(this.A01)) {
                HD.A04(this.A00 == 8);
                HD.A04(this.A07 <= 2147483647L);
                this.A0A = new C0655Hc((int) this.A07);
                System.arraycopy(this.A0F.A00, 0, this.A0A.A00, 0, 8);
                this.A03 = 1;
            } else {
                this.A0A = null;
                this.A03 = 1;
            }
            return true;
        }
        throw new C9Y(A04(0, 48, 10));
    }

    private boolean A0E(BW bw, C0518Bc c0518Bc) throws InterruptedException, IOException {
        long j10 = this.A07 - ((long) this.A00);
        long atomEndPosition = bw.A7P() + j10;
        boolean z10 = false;
        C0655Hc c0655Hc = this.A0A;
        if (c0655Hc != null) {
            bw.readFully(c0655Hc.A00, this.A00, (int) j10);
            if (this.A01 == AbstractC0532Bw.A0V) {
                this.A0B = A0F(this.A0A);
            } else if (!this.A0I.isEmpty()) {
                this.A0I.peek().A09(new WD(this.A01, this.A0A));
            }
        } else if (j10 < 262144) {
            bw.AFJ((int) j10);
        } else {
            long atomPayloadSize = bw.A7P();
            c0518Bc.A00 = atomPayloadSize + j10;
            z10 = true;
        }
        A08(atomEndPosition);
        return z10 && this.A03 != 2;
    }

    public static boolean A0F(C0655Hc c0655Hc) {
        int iA08;
        int majorBrand;
        c0655Hc.A0Y(8);
        int iA09 = c0655Hc.A08();
        int majorBrand2 = A0M;
        if (iA09 == majorBrand2) {
            return true;
        }
        c0655Hc.A0Z(4);
        do {
            int iA04 = c0655Hc.A04();
            String[] strArr = A0K;
            String str = strArr[0];
            String str2 = strArr[1];
            int iCharAt = str.charAt(11);
            int majorBrand3 = str2.charAt(11);
            if (iCharAt != majorBrand3) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0K;
            strArr2[5] = "HZNBHqeXKlwJLRyY4R1ZazClo3jLxgS8";
            strArr2[3] = "ULnGw1bPzwMM6OF7GcjqoSbIBNnkFp5Y";
            if (iA04 > 0) {
                iA08 = c0655Hc.A08();
                majorBrand = A0M;
            } else {
                return false;
            }
        } while (iA08 != majorBrand);
        return true;
    }

    public static long[][] A0G(CB[] cbArr) {
        long[][] jArr = new long[cbArr.length][];
        int[] iArr = new int[cbArr.length];
        long[] jArr2 = new long[cbArr.length];
        boolean[] tracksFinished = new boolean[cbArr.length];
        for (int i10 = 0; i10 < cbArr.length; i10++) {
            jArr[i10] = new long[cbArr[i10].A03.A01];
            jArr2[i10] = cbArr[i10].A03.A07[0];
        }
        long j10 = 0;
        int i11 = 0;
        while (true) {
            int length = cbArr.length;
            String[] strArr = A0K;
            if (strArr[0].charAt(11) != strArr[1].charAt(11)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0K;
            strArr2[5] = "yJ2jD62HfH2jQTY3DSfm8DixkPqWTM6R";
            strArr2[3] = "ERCQlGdy7dAXpXma9fK0CLCiAFSx2az3";
            if (i11 < length) {
                long j11 = Long.MAX_VALUE;
                int minTimeTrackIndex = -1;
                for (int i12 = 0; i12 < cbArr.length; i12++) {
                    if (!tracksFinished[i12]) {
                        long minTimeUs = jArr2[i12];
                        if (minTimeUs <= j11) {
                            minTimeTrackIndex = i12;
                            j11 = jArr2[i12];
                        }
                    }
                }
                int i13 = iArr[minTimeTrackIndex];
                jArr[minTimeTrackIndex][i13] = j10;
                j10 += (long) cbArr[minTimeTrackIndex].A03.A05[i13];
                int i14 = i13 + 1;
                iArr[minTimeTrackIndex] = i14;
                if (i14 < jArr[minTimeTrackIndex].length) {
                    jArr2[minTimeTrackIndex] = cbArr[minTimeTrackIndex].A03.A07[i14];
                } else {
                    tracksFinished[minTimeTrackIndex] = true;
                    i11++;
                }
            } else {
                return jArr;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0520Be
    public final long A6Y() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0520Be
    public final C0519Bd A7a(long j10) {
        long j11;
        long jA03;
        int iA01;
        CB[] cbArr = this.A0C;
        if (cbArr.length == 0) {
            return new C0519Bd(C0521Bf.A03);
        }
        long j12 = -9223372036854775807L;
        long jA04 = -1;
        int i10 = this.A02;
        if (i10 != -1) {
            CK ck = cbArr[i10].A03;
            int iA02 = A02(ck, j10);
            if (iA02 == -1) {
                return new C0519Bd(C0521Bf.A03);
            }
            j11 = ck.A07[iA02];
            jA03 = ck.A06[iA02];
            if (j11 < j10 && iA02 < ck.A01 - 1 && (iA01 = ck.A01(j10)) != -1 && iA01 != iA02) {
                j12 = ck.A07[iA01];
                jA04 = ck.A06[iA01];
            }
        } else {
            j11 = j10;
            jA03 = Long.MAX_VALUE;
        }
        int secondSampleIndex = 0;
        while (true) {
            CB[] cbArr2 = this.A0C;
            if (secondSampleIndex >= cbArr2.length) {
                break;
            }
            if (secondSampleIndex != this.A02) {
                CK ck2 = cbArr2[secondSampleIndex].A03;
                jA03 = A03(ck2, j11, jA03);
                if (j12 != -9223372036854775807L) {
                    jA04 = A03(ck2, j12, jA04);
                }
            }
            secondSampleIndex++;
        }
        C0521Bf c0521Bf = new C0521Bf(j11, jA03);
        if (j12 == -9223372036854775807L) {
            return new C0519Bd(c0521Bf);
        }
        return new C0519Bd(c0521Bf, new C0521Bf(j12, jA04));
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void A8V(BX bx) {
        this.A09 = bx;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0520Be
    public final boolean A8v() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final int ADp(BW bw, C0518Bc c0518Bc) throws InterruptedException, IOException {
        while (true) {
            int i10 = this.A03;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        return A01(bw, c0518Bc);
                    }
                    throw new IllegalStateException();
                }
                if (A0E(bw, c0518Bc)) {
                    return 1;
                }
            } else if (!A0D(bw)) {
                return -1;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void AEc(long j10, long j11) {
        this.A0I.clear();
        this.A00 = 0;
        this.A06 = -1;
        this.A04 = 0;
        this.A05 = 0;
        if (j10 == 0) {
            A06();
        } else {
            if (this.A0C == null) {
                return;
            }
            A09(j11);
        }
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final boolean AFL(BW bw) throws InterruptedException, IOException {
        return CF.A04(bw);
    }
}
