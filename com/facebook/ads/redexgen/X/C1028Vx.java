package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1028Vx extends CR {
    public static byte[] A05;
    public static String[] A06 = {"yJHQcBl4f4L", "G0ieIp3rn9VMbRQq", "FaSr", "diNTGhkPk6T4rZ0cbtlCtFUtzgnoDDOW", "ZsfK02RsUHO", "uQbwEIiYvgO", "fIpYaZEOmsgiiOCz2AK4PDqwDhI8GLBw", "t90Xt1PXy7A3GvR50K3KPdbeyD"};
    public int A00;
    public CT A01;
    public CV A02;
    public CX A03;
    public boolean A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final CT A02(C0655Hc c0655Hc) throws IOException {
        if (this.A03 == null) {
            this.A03 = CY.A04(c0655Hc);
            return null;
        }
        if (this.A02 == null) {
            this.A02 = CY.A03(c0655Hc);
            return null;
        }
        byte[] bArr = new byte[c0655Hc.A07()];
        System.arraycopy(c0655Hc.A00, 0, bArr, 0, c0655Hc.A07());
        CW[] cwArrA0C = CY.A0C(c0655Hc, this.A03.A05);
        return new CT(this.A03, this.A02, bArr, cwArrA0C, CY.A00(cwArrA0C.length - 1));
    }

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 45);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A05 = new byte[]{Field.HYPERLINK, 76, Field.ADDRESSBLOCK, 80, 86, 22, Field.AUTOTEXT, 86, Field.MERGESEQ, Field.HTMLCONTROL, 80, 74};
    }

    static {
        A04();
    }

    public static int A00(byte b10, int i10, int i11) {
        return (b10 >> i11) & (FunctionEval.FunctionID.EXTERNAL_FUNC >>> (8 - i10));
    }

    public static int A01(byte b10, CT ct) {
        if (!ct.A04[A00(b10, ct.A00, 1)].A03) {
            int modeNumber = ct.A02.A03;
            return modeNumber;
        }
        int modeNumber2 = ct.A02.A04;
        return modeNumber2;
    }

    public static void A05(C0655Hc c0655Hc, long j10) {
        c0655Hc.A0X(c0655Hc.A07() + 4);
        c0655Hc.A00[c0655Hc.A07() - 4] = (byte) (j10 & 255);
        c0655Hc.A00[c0655Hc.A07() - 3] = (byte) ((j10 >>> 8) & 255);
        c0655Hc.A00[c0655Hc.A07() - 2] = (byte) ((j10 >>> 16) & 255);
        c0655Hc.A00[c0655Hc.A07() - 1] = (byte) (255 & (j10 >>> 24));
    }

    public static boolean A06(C0655Hc c0655Hc) {
        try {
            return CY.A0A(1, c0655Hc, true);
        } catch (C9Y unused) {
            return false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.CR
    public final long A07(C0655Hc c0655Hc) {
        int i10 = 0;
        if ((c0655Hc.A00[0] & 1) == 1) {
            return -1L;
        }
        int iA01 = A01(c0655Hc.A00[0], this.A01);
        if (this.A04) {
            int packetBlockSize = this.A00;
            i10 = (packetBlockSize + iA01) / 4;
        }
        A05(c0655Hc, i10);
        this.A04 = true;
        int samplesInPacket = A06[2].length();
        if (samplesInPacket == 7) {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[6] = "lV1SPFBYbG5lxAnFlWta4jj5erMHhp00";
        strArr[3] = "grWENQhpkSsLY54DCH6OLJaVWIdWM4Dq";
        this.A00 = iA01;
        return i10;
    }

    @Override // com.facebook.ads.redexgen.X.CR
    public final void A08(long j10) {
        super.A08(j10);
        this.A04 = j10 != 0;
        CX cx = this.A03;
        this.A00 = cx != null ? cx.A03 : 0;
    }

    @Override // com.facebook.ads.redexgen.X.CR
    public final void A09(boolean z10) {
        super.A09(z10);
        if (z10) {
            this.A01 = null;
            this.A03 = null;
            this.A02 = null;
        }
        this.A00 = 0;
        this.A04 = false;
    }

    @Override // com.facebook.ads.redexgen.X.CR
    public final boolean A0A(C0655Hc c0655Hc, long j10, CQ cq) throws InterruptedException, IOException {
        if (this.A01 == null) {
            this.A01 = A02(c0655Hc);
            if (this.A01 == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.A01.A02.A09);
            arrayList.add(this.A01.A03);
            cq.A00 = Format.A07(null, A03(0, 12, 20), null, this.A01.A02.A02, -1, this.A01.A02.A05, (int) this.A01.A02.A06, arrayList, null, 0, null);
            return true;
        }
        return false;
    }
}
