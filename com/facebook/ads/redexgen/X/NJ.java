package com.facebook.ads.redexgen.X;

import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import java.util.HashMap;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class NJ {
    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.2L] */
    public static C2L A00(final C0814Nm c0814Nm, final C0971Tp c0971Tp, final String str, final C04739g c04739g) {
        final boolean z10 = true;
        return new C9D(c0814Nm, c0971Tp, z10, str, c04739g) { // from class: com.facebook.ads.redexgen.X.2L

            @Nullable
            public ViewOnClickListenerC0931Sa A00;

            @Nullable
            public C0840On A01;
            public final InterfaceC0677Ia A02 = this.A0I.A05().A01().A09();
            public final C0971Tp A03;
            public final C04739g A04;
            public final String A05;
            public static final int A07 = (int) (Kk.A02 * (-4.0f));
            public static final int A06 = (int) (Kk.A02 * 6.0f);

            {
                this.A03 = c0971Tp;
                this.A05 = str;
                this.A04 = c04739g;
                this.A03.A1K(this);
            }

            @Override // com.facebook.ads.redexgen.X.SF
            public void setupNativeCtaExtension(C0840On c0840On) {
                this.A01 = c0840On;
                int iA0L = IK.A0L(this.A0I.A05());
                C1L c1lA01 = this.A03.A0z().A0g().A01();
                this.A00 = new ViewOnClickListenerC0931Sa(this.A0I.A05(), this.A03.A0z().A0G(), c1lA01, this.A02, C0800My.getDummyListener(), this.A04.A0c(), this.A03.A19());
                this.A00.setCta(c0840On.A03().A0F(), this.A05, new HashMap());
                this.A03.A1K(this.A00);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                if (iA0L == 1) {
                    layoutParams.addRule(12);
                    ViewOnClickListenerC0931Sa viewOnClickListenerC0931Sa = this.A00;
                    int i10 = A06;
                    int extensionVariant = c1lA01.A09(false);
                    LL.A0P(viewOnClickListenerC0931Sa, i10, 5, extensionVariant);
                    ((C9D) this).A06.addView(this.A00, layoutParams);
                    return;
                }
                if (iA0L != 2) {
                    return;
                }
                int extensionVariant2 = ((C9D) this).A06.getId();
                layoutParams.addRule(3, extensionVariant2);
                int extensionVariant3 = A07;
                layoutParams.setMargins(0, extensionVariant3, 0, 0);
                addView(this.A00, 0, layoutParams);
                ((C9D) this).A06.bringToFront();
            }
        };
    }

    public static C9D A01(C0814Nm c0814Nm, String str, C0908Rd c0908Rd) {
        return new C9D(c0814Nm, true, str, c0908Rd);
    }
}
