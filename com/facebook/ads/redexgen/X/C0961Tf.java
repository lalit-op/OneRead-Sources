package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import org.json.JSONException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0961Tf implements QH {
    public static byte[] A03;
    public final /* synthetic */ long A00;
    public final /* synthetic */ C0703Ja A01;
    public final /* synthetic */ C0705Jd A02;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 10);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{99, 96, 103, 103, 96, Field.GOTOBUTTON, 103, 101, 18, 23, 31, Field.SECTIONPAGES, 21, Field.INCLUDETEXT, 21, 31, 1, 24, 4, 5, 14, Field.MACROBUTTON, Field.DATA, Field.DDEAUTO, 59, Field.BARCODE, 34, 36, Field.PAGEREF, 113, 107, 108, Field.LISTNUM, 77, Field.TOA, Field.LISTNUM, 77, 31, Field.LISTNUM, 77, 77, 80, 77, 31, 80, Field.BIDIOUTLINE, Field.BIDIOUTLINE, 74, 77, 77, Field.LISTNUM, Field.HTMLCONTROL, Field.MERGESEQ, 125, 106, 110, 125, 106, 56, 106, 125, 104, 116, 113, 125, 124, 56, 107, 109, 123, 123, 125, 107, 107, 126, 109, 116, 116, 97, Field.MERGESEQ, 74, 103, Field.MERGESEQ, Field.TOA, Field.ADVANCE, Field.NOTEREF, Field.SECTION, 80, Field.SECTION, Field.SHAPE, Field.GREETINGLINE, 117, Field.SECTIONPAGES, Field.SECTIONPAGES, Field.SHAPE, Field.SECTIONPAGES};
    }

    public C0961Tf(C0705Jd c0705Jd, C0703Ja c0703Ja, long j10) {
        this.A02 = c0705Jd;
        this.A01 = c0703Ja;
        this.A00 = j10;
    }

    private final void A02(QT qt) {
        JZ.A06(this.A01);
        try {
            QF response = qt.A00();
            if (response != null) {
                String strA5s = response.A5s();
                C0708Jg serverResponse = this.A02.A05.A06(this.A02.A04, strA5s, this.A00);
                if (serverResponse.A01() == EnumC0707Jf.A03) {
                    C0958Tb c0958Tb = (C0958Tb) serverResponse;
                    String strA04 = c0958Tb.A04();
                    AdErrorType adErrorTypeAdErrorTypeFromCode = AdErrorType.adErrorTypeFromCode(c0958Tb.A03(), AdErrorType.ERROR_MESSAGE);
                    if (strA04 != null) {
                        strA5s = strA04;
                    }
                    this.A02.A04.A0E().A2k(LC.A01(this.A02.A00), adErrorTypeAdErrorTypeFromCode.getErrorCode(), strA5s, adErrorTypeAdErrorTypeFromCode.isPublicError());
                    this.A02.A0D(JA.A01(adErrorTypeAdErrorTypeFromCode, strA5s));
                    return;
                }
            }
            AdErrorType adErrorType = AdErrorType.NETWORK_ERROR;
            String errorMessage = qt.getMessage();
            this.A02.A04.A0E().A2k(LC.A01(this.A02.A00), adErrorType.getErrorCode(), errorMessage, adErrorType.isPublicError());
            this.A02.A0D(JA.A01(adErrorType, errorMessage));
        } catch (JSONException e4) {
            AdErrorType adErrorType2 = AdErrorType.NETWORK_ERROR;
            String message = qt.getMessage();
            this.A02.A04.A0E().A2k(LC.A01(this.A02.A00), adErrorType2.getErrorCode(), A00(16, 15, 65) + e4.getMessage(), adErrorType2.isPublicError());
            this.A02.A0D(JA.A01(adErrorType2, message));
        }
    }

    @Override // com.facebook.ads.redexgen.X.QH
    public final void AAZ(QF qf2) {
        JO.A05(A00(79, 10, 46), A00(52, 27, 18), A00(0, 8, 90));
        if (qf2 != null) {
            String strA5s = qf2.A5s();
            JZ.A06(this.A01);
            this.A02.A0N(strA5s, this.A00, this.A01);
        }
    }

    @Override // com.facebook.ads.redexgen.X.QH
    public final void AAw(Exception exc) {
        JO.A05(A00(89, 7, 58), A00(31, 21, 53), A00(8, 8, 45));
        if (QT.class.equals(exc.getClass())) {
            A02((QT) exc);
            return;
        }
        AdErrorType adErrorType = AdErrorType.NETWORK_ERROR;
        String errorMessage = exc.getMessage();
        this.A02.A04.A0E().A2k(LC.A01(this.A02.A00), adErrorType.getErrorCode(), errorMessage, adErrorType.isPublicError());
        this.A02.A0D(JA.A01(adErrorType, errorMessage));
    }
}
