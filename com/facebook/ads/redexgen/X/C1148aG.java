package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import org.json.JSONException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1148aG extends K1 {
    public static byte[] A02;
    public static String[] A03 = {"oskFp91e5pmXbfqncEKHUOJlooKh56jY", "lReJ4EGI0ZfzcS4beAfFSCPJefxJWm51", "X9zy5AMUM8AKtatrcfePQZWL0uWUICrn", "wxwSRA3odXIdIsY7f5yZfv3v7", "O6Pxh8VVn00f1EJnP312TgPdEktEk3X8", "2QJh3yF6", "0YwPA87fpumxZ406JTpoKHsZ368w", "aJIZZEX98MAeULDgBorQq277OQTM9IaN"};
    public final /* synthetic */ C02670u A00;
    public final /* synthetic */ String A01;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 67);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        byte[] bArr = {29, 41, Field.NUMCHARS, Field.DATA, 44, Field.NUMCHARS, Field.PAGEREF, 26, 48, 22, 26, 24, Field.FILLIN, Field.FILLIN, 32, Field.PAGEREF, 30};
        String[] strArr = A03;
        if (strArr[2].charAt(10) != strArr[7].charAt(10)) {
            throw new RuntimeException();
        }
        A03[5] = "QkfkB";
        A02 = bArr;
    }

    static {
        A02();
    }

    public C1148aG(C02670u c02670u, String str) {
        this.A00 = c02670u;
        this.A01 = str;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        String strA00 = A00(0, 17, ShapeTypes.ACCENT_BORDER_CALLOUT_3);
        try {
            this.A00.A06.await();
            if (this.A00.A0J(this.A01)) {
                ((C1P) this.A00.A02.A05().get(this.A01)).A04((int) (System.currentTimeMillis() / 1000));
                this.A00.A02.A07(this.A01);
                this.A00.A02.A06();
                this.A00.A08();
            }
        } catch (InterruptedException e4) {
            this.A00.A03.A07().A9C(strA00, C04347s.A1B, new C04357t(e4));
        } catch (JSONException e10) {
            this.A00.A0M();
            this.A00.A03.A07().A9C(strA00, C04347s.A1A, new C04357t(e10));
        }
    }
}
