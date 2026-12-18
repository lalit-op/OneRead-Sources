package com.facebook.ads.redexgen.X;

import android.graphics.drawable.ColorDrawable;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class O8 {
    public static AbstractC04648x A00(final C0814Nm c0814Nm, int i10, final String str, final C0908Rd c0908Rd) {
        if (i10 == 1) {
            return new AbstractC04648x(c0814Nm, str, c0908Rd) { // from class: com.facebook.ads.redexgen.X.1i
                public static final int A00 = (int) (Kk.A02 * 20.0f);
                public static final int A01 = (int) (Kk.A02 * 16.0f);

                @Override // com.facebook.ads.redexgen.X.AbstractC0810Ni
                public final boolean A01() {
                    return false;
                }

                @Override // com.facebook.ads.redexgen.X.AbstractC04648x
                public final void A0l(C1059Xc c1059Xc) {
                    C0802Na titleDescContainer = getTitleDescContainer();
                    titleDescContainer.setAlignment(3);
                    titleDescContainer.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
                    titleDescContainer.setPadding(0, 0, 0, A00);
                    getCtaButton().setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
                    LinearLayout linearLayout = new LinearLayout(c1059Xc);
                    LL.A0S(linearLayout, new ColorDrawable(-1));
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                    layoutParams.addRule(3, getMediaContainer().getId());
                    linearLayout.setLayoutParams(layoutParams);
                    linearLayout.setOrientation(1);
                    int i11 = A01;
                    linearLayout.setPadding(i11, i11, i11, i11);
                    linearLayout.addView(titleDescContainer);
                    linearLayout.addView(getCtaButton());
                    addView(getMediaContainer());
                    addView(linearLayout);
                }
            };
        }
        return new AbstractC04648x(c0814Nm, str, c0908Rd) { // from class: com.facebook.ads.redexgen.X.26
            public static final int A00 = (int) (Kk.A02 * 12.0f);

            @Override // com.facebook.ads.redexgen.X.AbstractC0810Ni
            public final boolean A00() {
                return false;
            }

            @Override // com.facebook.ads.redexgen.X.AbstractC04648x, com.facebook.ads.redexgen.X.AbstractC0810Ni
            public final boolean A0D() {
                return false;
            }

            @Override // com.facebook.ads.redexgen.X.AbstractC04648x
            public final void A0l(C1059Xc c1059Xc) {
                C0802Na titleDescContainer = getTitleDescContainer();
                titleDescContainer.setAlignment(3);
                RelativeLayout.LayoutParams adTitleAndDescriptionLayoutParams = new RelativeLayout.LayoutParams(-1, -2);
                adTitleAndDescriptionLayoutParams.addRule(8, getMediaContainer().getId());
                titleDescContainer.setLayoutParams(adTitleAndDescriptionLayoutParams);
                int i11 = A00;
                titleDescContainer.setPadding(i11, i11, i11, i11);
                LL.A0R(titleDescContainer, getAdContextWrapper());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams.addRule(3, getMediaContainer().getId());
                getCtaButton().setLayoutParams(layoutParams);
                addView(getMediaContainer());
                addView(titleDescContainer);
                addView(getCtaButton());
            }
        };
    }
}
