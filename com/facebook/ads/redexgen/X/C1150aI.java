package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1150aI extends K1 {
    public static byte[] A02;
    public final /* synthetic */ C02670u A00;
    public final /* synthetic */ JSONObject A01;

    static {
        A02();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 21);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{7, 19, 4, 16, 20, 4, 15, 2, 24, Field.USERADDRESS, 2, 0, 17, 17, 8, 15, 6};
    }

    public C1150aI(C02670u c02670u, JSONObject jSONObject) {
        this.A00 = c02670u;
        this.A01 = jSONObject;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        try {
            this.A00.A05.await();
            synchronized (this.A00.A02) {
                try {
                    this.A00.A02.A0B(this.A01);
                    this.A00.A06.countDown();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (InterruptedException e4) {
            this.A00.A03.A07().A9C(A00(0, 17, ShapeTypes.ACCENT_BORDER_CALLOUT_3), C04347s.A1B, new C04357t(e4));
        } catch (JSONException e10) {
            this.A00.A0M();
            this.A00.A03.A07().A9C(A00(0, 17, ShapeTypes.ACCENT_BORDER_CALLOUT_3), C04347s.A1A, new C04357t(e10));
        }
    }
}
