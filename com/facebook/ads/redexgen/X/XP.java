package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.AudienceNetworkAds;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class XP extends K1 {
    public static byte[] A02;
    public final /* synthetic */ AudienceNetworkAds.InitListener A00;
    public final /* synthetic */ C1058Xb A01;

    static {
        A02();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{Field.HTMLCONTROL, 108, 99, Field.DATA, 123, 125, 107, 107, 109, 123, 123, 110, 125, 100, 100, 113, Field.DATA, 97, 102, 97, 124, 97, 105, 100, 97, 114, 109, 108, 41};
    }

    public XP(C1058Xb c1058Xb, AudienceNetworkAds.InitListener initListener) {
        this.A01 = c1058Xb;
        this.A00 = initListener;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        try {
            XA.A02().A0C(this.A01);
        } catch (Throwable th2) {
            this.A01.A07().A3S(th2);
        }
        C8G.A0C(this.A01);
        AudienceNetworkAds.InitListener initListener = this.A00;
        if (initListener != null) {
            C8G.A04(initListener, new C8F(true, A00(0, 29, 0)));
        }
    }
}
