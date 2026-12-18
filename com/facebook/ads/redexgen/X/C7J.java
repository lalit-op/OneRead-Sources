package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7J, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7J extends AbstractC0925Ru {
    public static byte[] A0L;
    public static String[] A0M = {"Mriq29lS8vjEPztqvg4mnlhqPa1pf4jw", "J0ebGdEZD5oKohgNzUxMA3JiHaSF4bRJ", "IT9tvlYp44pYwsfxgtsksFS", "El43mrOkb3qqMjbYlNbneDDC3riKbt8u", "SsyQgLhJr8BA6K4Jeu0226NIXlotTSUK", "5pKSfcHcmxRzGJ6MCKbxSHPk9j0pnkgf", "vZ9Xs81YGHnjRjGsoTeSsIOHxP", "Y9Sammkz"};

    @Nullable
    public AbstractC0810Ni A00;
    public P5 A01;

    @Nullable
    public PK A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public final C5D A09;
    public final PB A0A;
    public final RA A0B;
    public final AnonymousClass75 A0C;
    public final PO A0D;
    public final AbstractC0836Oj A0E;
    public final NY A0F;
    public final AbstractC0795Mt A0G;
    public final M9 A0H;
    public final M8 A0I;
    public final C0714Jn A0J;
    public final JW A0K;

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0L, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 88);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A0L = new byte[]{-3, 21, 7, 5, 21, -1};
    }

    static {
        A08();
    }

    public C7J(C1059Xc c1059Xc, MC mc, InterfaceC0677Ia interfaceC0677Ia, AbstractC1124Zs abstractC1124Zs, C6M c6m, InterfaceC0759Lj interfaceC0759Lj) {
        super(c1059Xc, mc, interfaceC0677Ia, abstractC1124Zs, c6m, interfaceC0759Lj);
        this.A09 = new C0914Rj(this);
        this.A0H = new M9() { // from class: com.facebook.ads.redexgen.X.86
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.C8V
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(MK mk) {
                this.A00.A07 = true;
            }
        };
        this.A0G = new AbstractC0795Mt() { // from class: com.facebook.ads.redexgen.X.85
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.C8V
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(NC nc2) {
                this.A00.A08 = true;
                this.A00.A0P();
            }
        };
        this.A0F = new NY() { // from class: com.facebook.ads.redexgen.X.84
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.C8V
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C04186z c04186z) {
            }
        };
        this.A0I = new M8() { // from class: com.facebook.ads.redexgen.X.83
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.C8V
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C04176y c04176y) {
                this.A00.A0F(c04176y);
                this.A00.A0E(c04176y);
                this.A00.A00.A0C(c04176y);
            }
        };
        this.A0D = new PO() { // from class: com.facebook.ads.redexgen.X.7v
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.C8V
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(AnonymousClass72 anonymousClass72) {
                C7J c7j = this.A00;
                c7j.A0D(anonymousClass72, c7j.A0B.getState() != Q7.A06, false);
            }
        };
        this.A0E = new C04307o(this);
        boolean z10 = false;
        this.A07 = false;
        this.A08 = false;
        this.A06 = false;
        this.A05 = false;
        this.A04 = false;
        this.A0B = new RA(super.A03);
        this.A0B.setFunnelLoggingHandler(super.A05);
        this.A0B.getEventBus().A03(this.A0H, this.A0G, this.A0F, this.A0I, this.A0D, this.A0E);
        this.A0C = new AnonymousClass75(super.A03, super.A04, this.A0B, super.A01.A0m());
        if (IK.A1R(super.A03)) {
            this.A0A = new PB(super.A03, super.A04, this.A0B, super.A01.A0m(), null);
        } else {
            this.A0A = null;
        }
        this.A01 = new P5(super.A03, super.A09, super.A01.A0M(), interfaceC0759Lj);
        this.A0J = new C0714Jn(super.A03, super.A05);
        this.A0K = new JW(super.A03);
        A07();
        this.A0B.setVideoURI(super.A02.A0S(super.A01.A0h().A0D().A08()));
        A05();
        int iA03 = super.A01.A0h().A0D().A03();
        if (IK.A1l(super.A03)) {
            this.A05 = iA03 == 0;
        } else {
            this.A05 = iA03 <= 0;
        }
        if (super.A01.A0h().A0M() && super.A01.A0h().A0D().A02() > 0) {
            z10 = true;
        }
        this.A03 = z10;
        LL.A0M(this, super.A01.A0g().A01().A07(true));
        if (IK.A1f(super.A03)) {
            super.A07.setProgressSpinnerInvisible(true);
        }
    }

    private AbstractC0810Ni A00(int i10) {
        return C0811Nj.A00(new C0813Nl(super.A03, super.A04, super.A08, super.A01, this.A0B, super.A0A, super.A06).A0E(super.A07.getToolbarHeight()).A0H(super.A07).A0D(i10).A0F(this.A0J).A0I(this.A0K).A0J(), null, true);
    }

    private void A04() {
        this.A0B.postDelayed(new C0913Ri(this), IK.A0J(super.A03));
    }

    private void A05() {
        this.A0B.postDelayed(new C0912Rh(this), IK.A0K(super.A03));
    }

    private void A06() {
        this.A05 = true;
        AbstractC0810Ni abstractC0810Ni = this.A00;
        if (abstractC0810Ni != null) {
            abstractC0810Ni.A0a();
        }
    }

    private void A07() {
        this.A0B.A0c(this.A0K);
        this.A0B.A0c(this.A0J);
        if (!TextUtils.isEmpty(super.A01.A0h().A0D().A07())) {
            C04036g c04036g = new C04036g(super.A03);
            this.A0B.A0c(c04036g);
            c04036g.setImage(super.A01.A0h().A0D().A07());
        }
        C6G c6g = new C6G(super.A03, true, super.A05);
        this.A0B.A0c(c6g);
        this.A0B.A0c(new C0717Jq(c6g, PX.A03, true));
        this.A0B.A0c(new C6X(super.A03));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0D(AnonymousClass72 anonymousClass72, boolean z10, boolean z11) {
        if (this.A06) {
            return;
        }
        if (A0M[6].length() != 26) {
            throw new RuntimeException();
        }
        String[] strArr = A0M;
        strArr[2] = "N5ZIPH8mvSXK1CHoPTlSEsF";
        strArr[7] = "PVGkj9Ta";
        this.A06 = true;
        if (!this.A05) {
            A06();
        }
        AbstractC0810Ni abstractC0810Ni = this.A00;
        if (abstractC0810Ni != null) {
            abstractC0810Ni.A0B(anonymousClass72);
        }
        super.A07.setToolbarActionMessage(A03(0, 0, 25));
        A0H(z10, z11);
        super.A07.setToolbarActionMode(getCloseButtonStyle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0E(C04176y c04176y) {
        if (this.A0B.getState() == Q7.A02 && IK.A18(super.A03)) {
            this.A0B.postDelayed(new C0915Rk(this, c04176y), 5000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0F(C04176y c04176y) {
        int iA00 = c04176y.A00();
        if (this.A03) {
            int currentPosMs = iA00 / 1000;
            int iA02 = super.A01.A0h().A0D().A02() - currentPosMs;
            if (!ViewOnClickListenerC0931Sa.A08(super.A01)) {
                if (iA02 > 0) {
                    super.A07.setToolbarActionMessage(super.A01.A0l().A02().replace(A03(0, 6, 74), String.valueOf(iA02)));
                } else {
                    super.A07.setToolbarActionMessage(A03(0, 0, 25));
                }
            }
            if (iA02 <= 0) {
                String[] strArr = A0M;
                String str = strArr[2];
                String str2 = strArr[7];
                int totalSecondsForReward = str.length();
                int currentPosMs2 = str2.length();
                if (totalSecondsForReward == currentPosMs2) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0M;
                strArr2[0] = "PXM0w4DTcyhv6xVVxlaJPbpxowOdlGPl";
                strArr2[4] = "ZagmJHoPVKqTZKI94Zh80WtjAbW4VeCE";
                A0H(false, false);
            }
        }
        int currentPosMs3 = super.A01.A0h().A0D().A03();
        float f10 = currentPosMs3 * 1000.0f;
        int currentPosMs4 = this.A0B.getDuration();
        float seenPercentage = iA00 / Math.min(f10, currentPosMs4);
        super.A07.setProgress(100.0f * seenPercentage);
        if (seenPercentage >= 1.0f && !this.A05) {
            A06();
            AbstractC0758Li abstractC0758Li = super.A07;
            int currentPosMs5 = getCloseButtonStyle();
            abstractC0758Li.setToolbarActionMode(currentPosMs5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0G(String str) {
        int currentPositionInMillis = 0;
        int duration = 0;
        RA ra2 = this.A0B;
        if (ra2 != null) {
            currentPositionInMillis = ra2.getCurrentPositionInMillis();
            duration = this.A0B.getDuration();
            this.A0B.A0Z(3);
        }
        super.A03.A0E().A2o(str);
        if (IK.A19(super.A03)) {
            A0D(new AnonymousClass72(currentPositionInMillis, duration), false, true);
            return;
        }
        InterfaceC0759Lj interfaceC0759Lj = super.A08;
        int duration2 = A0M[3].charAt(0);
        if (duration2 == 122) {
            throw new RuntimeException();
        }
        A0M[3] = "uhCmlX27t5rzSWT78KYVdoY12DutI5Be";
        interfaceC0759Lj.A3t(super.A09.A6g());
        super.A08.A3t(super.A09.A6b());
    }

    private synchronized void A0H(boolean z10, boolean z11) {
        if (this.A03 && !z10 && !z11) {
            super.A08.A3t(super.A09.A5c());
            this.A01.A05();
            this.A03 = false;
            if (this.A00 != null) {
                this.A00.A0Y();
            }
            return;
        }
        this.A03 = false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0925Ru
    public final void A0Q() {
        LL.A0L(this.A00);
        LL.A0L(super.A07);
        this.A0B.setVolume(super.A01.A0h().A0D().A09() ? 0.0f : 1.0f);
        this.A0B.A0b(PK.A02, 20);
        AbstractC0810Ni abstractC0810Ni = this.A00;
        if (abstractC0810Ni != null && this.A03) {
            abstractC0810Ni.A0Z();
        }
        AbstractC0810Ni abstractC0810Ni2 = this.A00;
        if (abstractC0810Ni2 != null && !this.A05) {
            abstractC0810Ni2.A0b();
        }
        A04();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0925Ru
    public final void A0S(C5F c5f) {
        c5f.A0K(this.A09);
        int orientation = c5f.A0H().getResources().getConfiguration().orientation;
        this.A00 = A00(orientation);
        addView(this.A00, AbstractC0925Ru.A0D);
        addView(super.A07, new FrameLayout.LayoutParams(-1, super.A07.getToolbarHeight()));
        LL.A0H(this.A00);
        LL.A0H(super.A07);
        AbstractC0810Ni abstractC0810Ni = this.A00;
        setUpFullscreenMode(abstractC0810Ni != null && abstractC0810Ni.A0d());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0925Ru
    public final boolean A0T() {
        AbstractC0810Ni abstractC0810Ni = this.A00;
        return abstractC0810Ni != null && abstractC0810Ni.A0e(this.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void ABw(boolean z10) {
        if (this.A0B.A0i()) {
            return;
        }
        this.A02 = this.A0B.getVideoStartReason();
        this.A04 = z10;
        this.A0B.A0e(false, 13);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void ACM(boolean z10) {
        if (this.A0B.A0j() || this.A06 || this.A0B.getState() == Q7.A06 || this.A02 == null) {
            return;
        }
        if (!this.A04 || z10) {
            RA ra2 = this.A0B;
            PK pk = this.A02;
            String[] strArr = A0M;
            if (strArr[0].charAt(8) == strArr[4].charAt(8)) {
                throw new RuntimeException();
            }
            A0M[1] = "5vrQw9TAnlgebYwA7tbvLzoGHglPMjBr";
            ra2.A0b(pk, 19);
        }
    }

    private int getCloseButtonStyle() {
        AbstractC0810Ni abstractC0810Ni = this.A00;
        if (abstractC0810Ni != null) {
            return abstractC0810Ni.getCloseButtonStyle();
        }
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0925Ru, com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void onDestroy() {
        super.onDestroy();
        if (IK.A1Q(super.A03)) {
            super.A03.A0A().AFe(this.A0B);
        }
        AbstractC0810Ni abstractC0810Ni = this.A00;
        if (abstractC0810Ni != null) {
            abstractC0810Ni.A0X();
        }
        RA ra2 = this.A0B;
        if (ra2 != null) {
            if (!this.A06) {
                ra2.A0a(PF.A05);
            }
            this.A0B.getEventBus().A04(this.A0H, this.A0G, this.A0F, this.A0I, this.A0D, this.A0E);
            this.A0B.A0V();
        }
        PB pb2 = this.A0A;
        if (pb2 != null) {
            pb2.A0A();
        }
        this.A0C.A0g();
    }

    @VisibleForTesting
    public void setServerSideRewardHandler(P5 p10) {
        this.A01 = p10;
    }
}
