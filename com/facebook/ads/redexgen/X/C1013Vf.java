package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1013Vf implements BV {
    public static String[] A08 = {"pV6afMZIVEGTOqSkK4PJAxqV3cRTXe0d", "IAHwWl6p9dkO64XBfZ0QYdoG1FARrH3l", "8O8qDLmpQAmlCV9yXa4a4pqjSYQFT4zH", "zdF1gQZIlZar6BQddk1LhfG9pE3e2nBq", "3CFwU8lFm", "v9T9Lg78nTaSAiVLG9Jw7rJGA2UCfL0z", "6lAaLpwrnWkg", "Pzi"};
    public static final BY A09 = new C1014Vg();
    public long A00;
    public BX A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final SparseArray<C0541Ci> A05;
    public final C0655Hc A06;
    public final C0667Ho A07;

    public C1013Vf() {
        this(new C0667Ho(0L));
    }

    public C1013Vf(C0667Ho c0667Ho) {
        this.A07 = c0667Ho;
        this.A06 = new C0655Hc(4096);
        this.A05 = new SparseArray<>();
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void A8V(BX bx) {
        this.A01 = bx;
        bx.AEd(new WU(-9223372036854775807L));
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final int ADp(BW bw, C0518Bc c0518Bc) throws InterruptedException, IOException {
        long j10;
        if (!bw.ADQ(this.A06.A00, 0, 4, true)) {
            return -1;
        }
        this.A06.A0Y(0);
        int systemHeaderLength = this.A06.A08();
        if (systemHeaderLength == 441) {
            return -1;
        }
        if (systemHeaderLength == 442) {
            bw.ADP(this.A06.A00, 0, 10);
            this.A06.A0Y(9);
            int nextStartCode = this.A06.A0E();
            bw.AFJ((nextStartCode & 7) + 14);
            return 0;
        }
        if (systemHeaderLength == 443) {
            bw.ADP(this.A06.A00, 0, 2);
            this.A06.A0Y(0);
            int nextStartCode2 = this.A06.A0I();
            int i10 = nextStartCode2 + 6;
            if (A08[7].length() != 22) {
                String[] strArr = A08;
                strArr[5] = "HKquBkRqV5bg6e7zOk5qC1bF2o25gd0c";
                strArr[0] = "faW9VDigV6ilhrF8PW3drZ4wwMfODA0N";
                bw.AFJ(i10);
                return 0;
            }
        } else {
            int nextStartCode3 = systemHeaderLength & (-256);
            if ((nextStartCode3 >> 8) != 1) {
                bw.AFJ(1);
                return 0;
            }
            int i11 = systemHeaderLength & FunctionEval.FunctionID.EXTERNAL_FUNC;
            C0541Ci c0541Ci = this.A05.get(i11);
            if (!this.A02) {
                if (c0541Ci == null) {
                    InterfaceC0536Cb elementaryStreamReader = null;
                    if (i11 == 189) {
                        elementaryStreamReader = new C1025Vu();
                        this.A03 = true;
                        this.A00 = bw.A7P();
                    } else if ((i11 & 224) == 192) {
                        elementaryStreamReader = new C1016Vi();
                        this.A03 = true;
                        this.A00 = bw.A7P();
                    } else if ((i11 & 240) == 224) {
                        elementaryStreamReader = new Vn();
                        this.A04 = true;
                        this.A00 = bw.A7P();
                    }
                    if (elementaryStreamReader != null) {
                        elementaryStreamReader.A4Y(this.A01, new C0547Cp(i11, 256));
                        c0541Ci = new C0541Ci(elementaryStreamReader, this.A07);
                        this.A05.put(i11, c0541Ci);
                    }
                }
                if (this.A03 && this.A04) {
                    j10 = this.A00 + 8192;
                } else {
                    j10 = 1048576;
                }
                if (bw.A7P() > j10) {
                    this.A02 = true;
                    BX bx = this.A01;
                    if (A08[6].length() != 7) {
                        A08[4] = "xdmI1xGjCkbROfx6HlMFi8Q1HtnAUXbK";
                        bx.A5G();
                    }
                }
            }
            bw.ADP(this.A06.A00, 0, 2);
            this.A06.A0Y(0);
            int nextStartCode4 = this.A06.A0I();
            int payloadLength = nextStartCode4 + 6;
            if (c0541Ci == null) {
                bw.AFJ(payloadLength);
            } else {
                this.A06.A0W(payloadLength);
                bw.readFully(this.A06.A00, 0, payloadLength);
                this.A06.A0Y(6);
                c0541Ci.A03(this.A06);
                C0655Hc c0655Hc = this.A06;
                int nextStartCode5 = c0655Hc.A05();
                c0655Hc.A0X(nextStartCode5);
            }
            return 0;
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void AEc(long j10, long j11) {
        this.A07.A08();
        for (int i10 = 0; i10 < i; i10++) {
            this.A05.valueAt(i10).A02();
        }
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final boolean AFL(BW bw) throws InterruptedException, IOException {
        byte[] bArr = new byte[14];
        bw.ADP(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4) {
            return false;
        }
        int i10 = bArr[8] & 4;
        if (A08[4].length() != 31) {
            A08[6] = "Yb1F33WkxQfWiaSVh137";
            if (i10 != 4) {
                return false;
            }
            String[] strArr = A08;
            if (strArr[5].charAt(30) == strArr[0].charAt(30)) {
                String[] strArr2 = A08;
                strArr2[2] = "0jRSG84WTzZndWahG37MGXBabYk0DmjV";
                strArr2[3] = "QaZZpRdUVGXpS1N3yC2DPVE3W204sMee";
                if ((bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
                    return false;
                }
                int packStuffingLength = bArr[13] & 7;
                bw.A3L(packStuffingLength);
                bw.ADP(bArr, 0, 3);
                int packStuffingLength2 = bArr[0];
                int i11 = (packStuffingLength2 & FunctionEval.FunctionID.EXTERNAL_FUNC) << 16;
                int packStuffingLength3 = bArr[1];
                int i12 = i11 | ((packStuffingLength3 & FunctionEval.FunctionID.EXTERNAL_FUNC) << 8);
                int packStuffingLength4 = bArr[2];
                return 1 == ((packStuffingLength4 & FunctionEval.FunctionID.EXTERNAL_FUNC) | i12);
            }
        }
        throw new RuntimeException();
    }
}
