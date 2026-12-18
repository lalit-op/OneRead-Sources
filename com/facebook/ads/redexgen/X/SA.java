package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class SA implements OD {
    public static byte[] A01;
    public final /* synthetic */ C04638w A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 23);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-49, -53, -64, -40};
    }

    public SA(C04638w c04638w) {
        this.A00 = c04638w;
    }

    @Override // com.facebook.ads.redexgen.X.OD
    public final void AD0(String str, JSONObject jSONObject) {
        if (str.equals(A00(0, 4, 72))) {
            this.A00.AFS();
            if (IK.A1Q(this.A00.A07)) {
                this.A00.A07.A0A().AAg();
            }
        }
        this.A00.A0F.A0h(str, jSONObject);
    }
}
