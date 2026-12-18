package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class UL implements InterfaceC0886Qh {
    public static byte[] A02;
    public final /* synthetic */ C1058Xb A00;
    public final /* synthetic */ InterfaceC0884Qf A01;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 32);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-120, -121, -125, -106, -105, -108, -121, -127, -123, -111, -112, -120, -117, -119};
    }

    public UL(InterfaceC0884Qf interfaceC0884Qf, C1058Xb c1058Xb) {
        this.A01 = interfaceC0884Qf;
        this.A00 = c1058Xb;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0886Qh
    public final void A3v() {
        try {
            IK.A0P(this.A00).A2M(this.A01.A6P().optJSONObject(A00(0, 14, 2)));
        } catch (JSONException e4) {
            this.A00.A07().A3S(e4);
        }
    }
}
