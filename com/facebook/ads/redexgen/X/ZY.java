package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.AdError;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZY implements InterfaceC02700x {
    public static byte[] A02;
    public static String[] A03 = {"CodBKn6Rx4Nd2NCJ9VlYeJoUvBmT0K9p", "5Rf8WjvcJZOUdeEvkpnEyeT6h0OK8cqO", "9H9umRBAwWbsUQsHVAjP1GvoefoGWKiv", "nqryT6E7", "BkgpBj4q", "vUmBCwuwnOwC6wDkIlhiKnb32h6Srhe1", "47HB5bdSxtP74yDXUEGozfNjn4WOkRGN", "xids5JFtyjlo4uGEh5DI8Wwgi7h0jVQM"};
    public final /* synthetic */ C0597Es A00;
    public final /* synthetic */ Runnable A01;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            int i14 = (bArrCopyOfRange[i13] ^ i12) ^ 34;
            String[] strArr = A03;
            if (strArr[5].charAt(5) == strArr[1].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[5] = "sVZQ6Ml9fBzEITS5ybXWTtwXQoWqWbAN";
            strArr2[1] = "MwEMOJFXQFuJpU8zWQ85tYeWswvxAO3B";
            bArrCopyOfRange[i13] = (byte) i14;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{109, 107, 104, 106, 104, 61, 56, 15, 42, Field.GLOSSARY, Field.USERADDRESS, 58, 43, 60, 110, Field.FILLIN, 61, 110, 32, 59, 34, 34, 110, 33, 32, 110, 34, 33, Field.GLOSSARY, 42, 7, 32, 58, 43, 60, 61, 58, Field.FILLIN, 58, Field.FILLIN, Field.GLOSSARY, 34, 15, 42, Field.ADDRESSBLOCK, 122, 96, 113, 102, 103, 96, 125, 96, 125, 117, 120, Field.AUTONUMOUT, 125, 121, 100, 102, 113, 103, 103, 125, 123, 122, Field.AUTONUMOUT, 114, 125, 102, 113, 112, 106, 101, Field.ADVANCE, 106, 104, 127, 98, 125, 98, 127, 114, Field.GLOSSARY, 32, 42, 60, 33, Field.FILLIN, 42, 96, Field.FILLIN, 32, 58, 43, 32, 58, 96, Field.GLOSSARY, Field.DDE, 58, Field.FILLIN, 33, 32, 96, 24, 7, 11, 25, 110, 127, 102, 11, 10, Field.DDE, 10, 16, 1, 22, 23, 16, 13, 16, 13, 5, 8, Field.DATA, 11, 3, 3, 13, 10, 3, Field.DDE, 9, 20, 22, 1, 23, 23, 13, 11, 10};
    }

    static {
        A01();
    }

    public ZY(C0597Es c0597Es, Runnable runnable) {
        this.A00 = c0597Es;
        this.A01 = runnable;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02700x
    public final void ABE(C1141a9 c1141a9, String str, boolean z10) {
        this.A00.A06.A0C();
        boolean z11 = !TextUtils.isEmpty(str);
        if (z10 && z11) {
            try {
                Intent intent = new Intent(A00(84, 26, 108));
                intent.setData(KT.A00(str));
                KG.A0B(this.A00.A0B, intent);
            } catch (KE e4) {
                Throwable cause = e4.getCause();
                KE cause2 = e4;
                if (cause != null) {
                    cause2 = e4.getCause();
                }
                this.A00.A0B.A07().A9C(A00(73, 11, 41), C04347s.A04, new C04357t(cause2));
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02700x
    public final void ABF(C1141a9 c1141a9) {
        this.A00.A06.A04();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02700x
    public final void ABG(C1141a9 c1141a9) {
        this.A00.A06.A05();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02700x
    public final void ABH(C1141a9 c1141a9) {
        if (c1141a9 != this.A00.A00) {
            return;
        }
        if (c1141a9 == null) {
            this.A00.A0B.A07().A9C(A00(110, 3, 45), C04347s.A0X, new C04357t(A00(7, 37, 108)));
            ABI(c1141a9, AdError.internalError(2004));
            return;
        }
        this.A00.A0E().removeCallbacks(this.A01);
        C0597Es c0597Es = this.A00;
        c0597Es.A01 = c1141a9;
        c0597Es.A0H();
        this.A00.A06.A0F(c1141a9);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02700x
    public final void ABI(C1141a9 c1141a9, AdError adError) {
        if (c1141a9 != this.A00.A00) {
            return;
        }
        this.A00.A0E().removeCallbacks(this.A01);
        this.A00.A0M(c1141a9);
        this.A00.A0B.A0E().A4c(adError.getErrorCode(), adError.getErrorMessage());
        this.A00.A06.A0G(new JA(adError.getErrorCode(), adError.getErrorMessage()));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02700x
    public final void ABJ(C1141a9 c1141a9) {
        JO.A05(A00(ShapeTypes.BORDER_CALLOUT_3, 31, 70), A00(44, 29, 54), A00(0, 7, ShapeTypes.CLOUD));
        this.A00.A06.A0D();
        this.A00.A0K();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02700x
    public final void ABK() {
        this.A00.A06.A08();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02700x
    public final void ABL() {
        this.A00.A06.A06();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02700x
    public final void ABM() {
        this.A00.A06.A07();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02700x
    public final void onInterstitialActivityDestroyed() {
        this.A00.A06.A02();
    }
}
