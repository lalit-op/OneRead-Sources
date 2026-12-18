package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.AudienceNetworkAds;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class XN extends K1 {
    public static byte[] A02;
    public final /* synthetic */ AudienceNetworkAds.InitListener A00;
    public final /* synthetic */ AudienceNetworkAds.InitResult A01;

    static {
        A02();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 70);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{22, 20, Field.NUMWORDS, 18, Field.INCLUDETEXT, 26, Field.INCLUDEPICTURE, Field.FORMCHECKBOX, Field.GREETINGLINE, Field.TOA, Field.FORMTEXT, Field.DDE, 100, 99, 100, 121, 100, 108, 97, 100, 119, 108, 121, 100, 98, 99, Field.DDE, 110, 98, 96, 125, 97, 104, 121, 104, Field.FILESIZE, Field.SECTIONPAGES, Field.AUTOTEXTLIST, 100, 86, Field.ADDIN, 82};
    }

    public XN(AudienceNetworkAds.InitListener initListener, AudienceNetworkAds.InitResult initResult) {
        this.A00 = initListener;
        this.A01 = initResult;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        JO.A05(A00(35, 7, ShapeTypes.BORDER_CALLOUT_3), A00(8, 27, 75), A00(0, 8, 100));
        this.A00.onInitialized(this.A01);
    }
}
