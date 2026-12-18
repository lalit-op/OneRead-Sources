package com.facebook.ads.redexgen.X;

import android.view.View;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.AdError;
import com.facebook.ads.InterstitialAdListener;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZK extends AbstractC02610o {
    public static byte[] A01;
    public static String[] A02 = {"", "lR4UvBki6PSdVcLREjEHAbqRd1OmLUQf", "DjKPGQUWmMf7x", "ODfaPUPPzX7KhktdCz15RADFZIjUcUTH", "SOtQhTlfKwNvvZXzwoqU2I3z2iEV30z7", "BHtVd6ktyCMEATMZK8J5wjGrCvXYI9tG", "P8UTzFKpwpJ94", "IxNcf87J3g"};
    public final /* synthetic */ ZI A00;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.LEFT_RIGHT_RIBBON);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{99, 114, 107, 29, 17, 16, 10, 12, 17, 18, 18, Field.NUMWORDS, 12, Field.GREETINGLINE, 23, 13, Field.GREETINGLINE, 16, 11, 18, 18};
    }

    static {
        A01();
    }

    public ZK(ZI zi) {
        this.A00 = zi;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A02() {
        if (this.A00.A01 == null) {
            this.A00.A06 = false;
            this.A00.A09.onInterstitialActivityDestroyed();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A04() {
        if (this.A00.A01 != null) {
            this.A00.A01.show();
            return;
        }
        this.A00.A06 = false;
        if (this.A00.A03 != null) {
            this.A00.A03.A0O(new ZL(this));
            this.A00.A03.A0J();
            this.A00.A03 = null;
        }
        this.A00.A09.onInterstitialDismissed(this.A00.A0A.A01());
        this.A00.A05.A05();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A05() {
        this.A00.A09.onInterstitialDisplayed(this.A00.A0A.A01());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A06() {
        this.A00.A09.onRewardedAdServerFailed();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A07() {
        this.A00.A09.onRewardedAdServerSucceeded();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A08() {
        this.A00.A09.onRewardedAdCompleted();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0C() {
        this.A00.A08.A0E().A2Y();
        this.A00.A09.onAdClicked(this.A00.A0A.A01());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0D() {
        this.A00.A09.onLoggingImpression(this.A00.A0A.A01());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0E(View view) {
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0094  */
    /* JADX WARN: Code duplicated, block: B:18:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:24:0x013f  */
    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0F(InterfaceC02600n interfaceC02600n) {
        KU ku;
        if (this.A00.A03 != null) {
            this.A00.A07 = true;
            ZI zi = this.A00;
            zi.A02 = zi.A03.A0F();
            AbstractC1124Zs abstractC1124Zs = this.A00.A02;
            String[] strArr = A02;
            if (strArr[6].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[1] = "VeASnUkJuhfeOmGjJqk9CbDFf3FFhRFx";
            strArr2[5] = "TZLIDWk0RuIbUDThQePy8NEYvQ7OtG1H";
            if (abstractC1124Zs != null) {
                int iA0f = this.A00.A02.A0f();
                String[] strArr3 = A02;
                if (strArr3[0].length() != strArr3[3].length()) {
                    String[] strArr4 = A02;
                    strArr4[6] = "g2LThTD3HDKTh";
                    strArr4[2] = "DwNNkt8z8VoEk";
                    if (iA0f > 0) {
                        ku = new KU();
                        if (ku.A09(this.A00.A08, this.A00.A0A.A07(), this.A00.A02.A0f())) {
                            ku.A08(this.A00.A08, true);
                            ZI zi2 = this.A00;
                            zi2.A01 = ku.A06(zi2.A08, this.A00.A0A.A09(), this.A00.A0A.A07());
                        } else {
                            ku.A08(this.A00.A08, false);
                        }
                    }
                } else if (iA0f > 0) {
                    ku = new KU();
                    if (ku.A09(this.A00.A08, this.A00.A0A.A07(), this.A00.A02.A0f())) {
                        ku.A08(this.A00.A08, true);
                        ZI zi3 = this.A00;
                        zi3.A01 = ku.A06(zi3.A08, this.A00.A0A.A09(), this.A00.A0A.A07());
                    } else {
                        ku.A08(this.A00.A08, false);
                    }
                }
            }
            if (this.A00.A01 != null) {
                this.A00.A02.A0r(true);
                this.A00.A01.loadAd(this.A00.A01.buildLoadAdConfig().withAdListener(new InterstitialAdListener() { // from class: com.facebook.ads.redexgen.X.1y
                    @Override // com.facebook.ads.AdListener
                    public final void onAdClicked(com.facebook.ads.Ad ad2) {
                    }

                    @Override // com.facebook.ads.AdListener
                    public final void onAdLoaded(com.facebook.ads.Ad ad2) {
                        this.A00.A00.A09.onAdLoaded(this.A00.A00.A0A.A01());
                    }

                    @Override // com.facebook.ads.AdListener
                    public final void onError(com.facebook.ads.Ad ad2, AdError adError) {
                        this.A00.A00.A01 = null;
                        this.A00.A00.A02.A0r(false);
                        this.A00.A00.A09.onAdLoaded(this.A00.A00.A0A.A01());
                    }

                    @Override // com.facebook.ads.InterstitialAdListener
                    public final void onInterstitialDismissed(com.facebook.ads.Ad ad2) {
                        this.A00.A00.A06 = false;
                        if (this.A00.A00.A03 != null) {
                            this.A00.A00.A03.A0O(new ZM(this));
                            this.A00.A00.A03.A0J();
                            this.A00.A00.A03 = null;
                        }
                        this.A00.A00.A09.onInterstitialDismissed(this.A00.A00.A0A.A01());
                        this.A00.A00.A05.A05();
                    }

                    @Override // com.facebook.ads.InterstitialAdListener
                    public final void onInterstitialDisplayed(com.facebook.ads.Ad ad2) {
                    }

                    @Override // com.facebook.ads.AdListener
                    public final void onLoggingImpression(com.facebook.ads.Ad ad2) {
                    }
                }).withCacheFlags(this.A00.A0A.A0A()).withRewardData(this.A00.A0A.A03()).build());
                return;
            }
            this.A00.A09.onAdLoaded(this.A00.A0A.A01());
            return;
        }
        this.A00.A08.A07().A9C(A00(0, 3, ShapeTypes.ELLIPSE_RIBBON), C04347s.A0N, new C04357t(A00(3, 18, 0)));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0G(JA ja2) {
        this.A00.A08.A0E().A2b(LC.A01(this.A00.A00), ja2.A03().getErrorCode(), ja2.A04());
        this.A00.A09.onError(this.A00.A0A.A01(), KW.A00(ja2));
    }
}
