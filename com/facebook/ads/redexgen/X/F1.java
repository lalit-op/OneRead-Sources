package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class F1 extends AbstractC1124Zs implements Serializable {
    public static byte[] A00 = null;
    public static final long serialVersionUID = 5751287062553772011L;

    static {
        A04();
    }

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 98);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{Field.NOTEREF, Field.AUTOTEXT, Field.DOCPROPERTY, Field.INCLUDETEXT, Field.FORMDROPDOWN, 82, Field.DOCPROPERTY, Field.NOTEREF, Field.DOCPROPERTY, Field.NOTEREF, 64, 77};
    }

    public F1(List<C1C> list) {
        super(list);
    }

    public static F1 A02(JSONObject jSONObject, C1059Xc c1059Xc) {
        F1 f10 = new F1(AbstractC1124Zs.A07(jSONObject, c1059Xc, new C1121Zp()));
        f10.A0q(jSONObject);
        f10.A0S(A03(0, 12, 67));
        return f10;
    }

    @Override // com.facebook.ads.redexgen.X.C1B
    public final int A0C() {
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.C1B
    public final int A0D() {
        return 0;
    }
}
