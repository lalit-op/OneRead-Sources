package com.facebook.ads.redexgen.X;

import android.graphics.drawable.ColorDrawable;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.api.AdCompanionView;
import com.facebook.ads.internal.api.AdCompanionViewApi;
import com.facebook.ads.internal.api.AdComponentViewApi;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class YN extends C5K implements AdCompanionViewApi {
    public static byte[] A05;

    @Nullable
    public AbstractC1124Zs A00;

    @Nullable
    public AdCompanionView A01;

    @Nullable
    public C1059Xc A02;

    @Nullable
    public InterfaceC0677Ia A03;

    @Nullable
    public C04628v A04;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 21);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{-120, -108, -110, Field.FORMDROPDOWN, -117, -122, -120, -118, -121, -108, -108, -112, Field.FORMDROPDOWN, -122, -119, -104, Field.FORMDROPDOWN, -114, -109, -103, -118, -105, -104, -103, -114, -103, -114, -122, -111, Field.FORMDROPDOWN, -120, -111, -114, -120, -112, -118, -119};
    }

    public final void A02() {
        this.A04 = null;
    }

    public final void A03(C1059Xc c1059Xc, AbstractC1124Zs abstractC1124Zs) {
        AdCompanionView adCompanionView = this.A01;
        if (adCompanionView == null) {
            return;
        }
        this.A02 = c1059Xc;
        this.A00 = abstractC1124Zs;
        C3E.A0A(adCompanionView, new ColorDrawable(0));
        this.A03 = this.A02.A09();
        this.A04 = new C04628v(this.A02, this.A03, this.A00, A00(0, 37, 16), 3);
        this.A01.addView(this.A04);
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewApiProvider
    public final AdComponentViewApi getAdComponentViewApi() {
        return this;
    }

    @Override // com.facebook.ads.internal.api.AdCompanionViewApi
    public final void initialize(AdCompanionView adCompanionView) {
        this.A01 = adCompanionView;
    }
}
