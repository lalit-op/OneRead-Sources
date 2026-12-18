package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZX extends K1 {
    public static byte[] A05;
    public static String[] A06 = {"Gpv8eHHTEOtePQmo1OD6muRo415gTvmp", "m8VLVbL9uinkegCEMoYL3DBV4Qd", "9DesmfPYImwpHbFMCkN8D4N2A0eEtTnA", "p6qK7niiHhY9MGJ6cPP69YBKuDETC8Y4", "5iURk91XNbuPvrJWt8OL2zSUhjl2Moa0", "44pBDqZwGccZEwpE1ClPCXXxeIB", "3LUdHIp1lrC6CN8jsqyi77AXm4NZ0z", "iLxtTrJV"};
    public final /* synthetic */ long A00;
    public final /* synthetic */ C1139a7 A01;
    public final /* synthetic */ C02891q A02;
    public final /* synthetic */ C0596Er A03;
    public final /* synthetic */ AnonymousClass88 A04;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A06;
            if (strArr[1].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            A06[2] = "zvIoaGxek6NRisBEUIKkM8UdU9N5bmYn";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 50);
            i13++;
        }
    }

    public static void A02() {
        A05 = new byte[]{33, 61, 19, Field.AUTONUM, Field.MACROBUTTON, 34, Field.ASK, Field.IMPORT, 32, 114, Field.ASK, 59, Field.BARCODE, Field.IMPORT, 61, Field.FILLIN, Field.ASK, 124, Field.LISTNUM, 77, 77, 80, 77, 36, 58, Field.DDEAUTO, 119, 106, 110, 102, 108, 118, 119};
        if (A06[4].charAt(21) == 'x') {
            throw new RuntimeException();
        }
        A06[2] = "OuAVUMSSWbttlxL4z5HkeS5T535dgvDy";
    }

    static {
        A02();
    }

    public ZX(C0596Er c0596Er, C02891q c02891q, C1139a7 c1139a7, long j10, AnonymousClass88 anonymousClass88) {
        this.A03 = c0596Er;
        this.A02 = c02891q;
        this.A01 = c1139a7;
        this.A00 = j10;
        this.A04 = anonymousClass88;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        this.A03.A0P(this.A02);
        this.A03.A0M(this.A01);
        Map mapA01 = this.A03.A01(this.A00);
        mapA01.put(A00(18, 5, 13), A00(0, 2, 62));
        mapA01.put(A00(23, 3, ShapeTypes.RIBBON_2), A00(26, 7, 49));
        this.A03.A05(this.A04.A03(C8C.A05), mapA01);
        this.A03.AAv(new JA(AdErrorType.NETWORK_ERROR, A00(2, 16, 96)));
    }
}
