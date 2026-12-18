package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdListener;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZH extends AbstractC02610o {
    public static byte[] A01;
    public static String[] A02 = {"7kSkrPID5YMo1WnvaMIgpKB6WIhQPZTc", "kYnVnFR0h3Yv", "", "4OZGrpocgzJPR2XOpe36kiptmUtlR1IY", "AELVZqmE3v", "ezzX0t3o6v3ClFiCUOYeN27kq8G", "mBbxV2ZqaJcWXY", "eL94qTtIFL"};
    public final /* synthetic */ ZF A00;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 61);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-28, -13, -20, -53, -41, -42, -36, -38, -41, -44, -44, -51, -38, -120, -47, -37, -120, -42, -35, -44, -44};
    }

    static {
        A01();
    }

    public ZH(ZF zf2) {
        this.A00 = zf2;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A06() {
        this.A00.A0A.onRewardServerFailed();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A07() {
        this.A00.A0A.onRewardServerSuccess();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A08() {
        if (this.A00.A03 == null) {
            this.A00.A0A.onRewardedVideoCompleted();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A09() {
        if (this.A00.A03 == null) {
            this.A00.A0A.onRewardedVideoActivityDestroyed();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0A() {
        if (this.A00.A03 != null) {
            C03835j c03835j = (C03835j) this.A00.A03.buildShowAdConfig();
            c03835j.A02(System.currentTimeMillis() - this.A00.A02);
            this.A00.A03.show(c03835j.build());
        } else {
            this.A00.A0A.onRewardedVideoClosed();
            this.A00.A07.A05();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0C() {
        this.A00.A0A.onAdClicked(this.A00.A0B.A00());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0D() {
        this.A00.A0A.onLoggingImpression(this.A00.A0B.A00());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0F(InterfaceC02600n interfaceC02600n) {
        if (this.A00.A05 == null) {
            this.A00.A09.A07().A9C(A00(0, 3, 70), C04347s.A0N, new C04357t(A00(3, 18, 43)));
            return;
        }
        AbstractC1128Zw abstractC1128Zw = (AbstractC1128Zw) interfaceC02600n;
        if (this.A00.A0B.A03 != null) {
            abstractC1128Zw.A02(this.A00.A0B.A03);
        }
        AnonymousClass24 anonymousClass24 = this.A00.A0B;
        int iA0G = abstractC1128Zw.A0G();
        String[] strArr = A02;
        if (strArr[4].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[4] = "61YjDYRNNN";
        strArr2[7] = "vT3ubuaNP5";
        anonymousClass24.A00 = iA0G;
        this.A00.A08 = true;
        ZF zf2 = this.A00;
        zf2.A04 = zf2.A05.A0F();
        if (this.A00.A04 != null) {
            int iA0f = 0;
            if (!this.A00.A04.A0Z()) {
                iA0f = ((AbstractC1124Zs) this.A00.A04).A0f();
            }
            if (iA0f > 0) {
                KU chainer = new KU();
                if (chainer.A09(this.A00.A09, this.A00.A0B.A06, iA0f)) {
                    chainer.A08(this.A00.A09, true);
                    ZF zf3 = this.A00;
                    zf3.A03 = chainer.A07(zf3.A09, this.A00.A0B.A0C, this.A00.A0B.A06);
                } else {
                    ZF zf4 = this.A00;
                    String[] strArr3 = A02;
                    if (strArr3[4].length() != strArr3[7].length()) {
                        String[] strArr4 = A02;
                        strArr4[4] = "df15N9yr5s";
                        strArr4[7] = "rrfEFjVt4q";
                        chainer.A08(zf4.A09, false);
                    } else {
                        String[] strArr5 = A02;
                        strArr5[1] = "7AaEv1vCH3bw";
                        strArr5[5] = "Y1uo0lYkjhkOAjcvNvodbhiOq3C";
                        chainer.A08(zf4.A09, false);
                    }
                }
            }
        }
        if (this.A00.A03 != null) {
            ((AbstractC1124Zs) this.A00.A04).A0r(true);
            RewardedVideoAd.RewardedVideoLoadAdConfig loadAdConfig = this.A00.A03.buildLoadAdConfig().withFailOnCacheFailureEnabled(true).withRewardData(this.A00.A04.A0F()).withAdExperience(this.A00.A0B.A02).withAdListener(new RewardedVideoAdListener() { // from class: com.facebook.ads.redexgen.X.1z
                @Override // com.facebook.ads.AdListener
                public final void onAdClicked(com.facebook.ads.Ad ad2) {
                }

                @Override // com.facebook.ads.AdListener
                public final void onAdLoaded(com.facebook.ads.Ad ad2) {
                    this.A00.A00.A0A.onAdLoaded(this.A00.A00.A0B.A00());
                }

                @Override // com.facebook.ads.AdListener
                public final void onError(com.facebook.ads.Ad ad2, AdError adError) {
                    this.A00.A00.A03 = null;
                    ((AbstractC1124Zs) this.A00.A00.A04).A0r(false);
                    this.A00.A00.A0A.onAdLoaded(this.A00.A00.A0B.A00());
                }

                @Override // com.facebook.ads.AdListener
                public final void onLoggingImpression(com.facebook.ads.Ad ad2) {
                }

                @Override // com.facebook.ads.RewardedVideoAdListener
                public final void onRewardedVideoClosed() {
                    this.A00.A00.A0A.onRewardedVideoClosed();
                    this.A00.A00.A07.A05();
                }

                @Override // com.facebook.ads.RewardedVideoAdListener
                public final void onRewardedVideoCompleted() {
                    this.A00.A00.A0A.onRewardedVideoCompleted();
                }
            }).build();
            this.A00.A03.loadAd(loadAdConfig);
            return;
        }
        this.A00.A0A.onAdLoaded(this.A00.A0B.A00());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0G(JA ja2) {
        this.A00.A0E(true);
        this.A00.A0B.A0B.A0E().A2b(LC.A01(this.A00.A01), ja2.A03().getErrorCode(), ja2.A04());
        this.A00.A0A.onError(this.A00.A0B.A00(), KW.A00(ja2));
    }
}
