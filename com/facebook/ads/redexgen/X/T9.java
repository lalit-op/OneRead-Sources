package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import com.facebook.ads.internal.view.ToolbarActionView$ToolbarActionMode;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class T9 extends RelativeLayout implements InterfaceC0760Lk {
    public static byte[] A0F;
    public static String[] A0G = {"fqT9snXDZkE2N6bIU2twhbCcrvrF5wQR", "W8MK3buqarkLhDixdfnbfGeXuw3i87xB", "M5iWaw3OwwKxChS5bTa9KUrj63pwu1Od", "QKu8TlGQ3D7NsDDaY", "OUnrWL6BanKvWJF", "644mHU9zQQHAcSiNB", "MqQzuM0GD0HqxOL2854PPJvoiao7nama", "mSpdOD621tCilusEUOf234Jx9LR3KzyX"};
    public View A00;

    @Nullable
    public C0730Ke A01;

    @Nullable
    public C0832Oe A02;
    public boolean A03;
    public boolean A04;
    public AnonymousClass18 A05;

    @Nullable
    public P5 A06;
    public boolean A07;
    public final L8 A08;
    public final InterfaceC0759Lj A09;
    public final AbstractC1124Zs A0A;
    public final C1059Xc A0B;
    public final InterfaceC0677Ia A0C;
    public final C0685Ii A0D;
    public final AbstractC0758Li A0E;

    public static String A0L(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 81);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0O() {
        A0F = new byte[]{Field.HYPERLINK, Field.ADVANCE, 86, 21, Field.ADDRESSBLOCK, Field.LISTNUM, Field.HYPERLINK, Field.GREETINGLINE, Field.AUTOTEXTLIST, Field.ADVANCE, Field.ADVANCE, 80, 21, Field.LISTNUM, Field.SHAPE, Field.NOTEREF, 21, 82, Field.DOCPROPERTY, Field.AUTOTEXT, Field.GREETINGLINE, Field.TOA, Field.NOTEREF, Field.AUTOTEXT, 82, Field.AUTOTEXT, 82, Field.LISTNUM, Field.CONTROL, 21, 82, 86, Field.MERGESEQ, Field.TOA, Field.GREETINGLINE, Field.NOTEREF, Field.NOTEREF, 82, Field.ADVANCE, Field.DOCPROPERTY, 21, Field.CONTROL, Field.ADVANCE, Field.BIDIOUTLINE, Field.BIDIOUTLINE, Field.GREETINGLINE, Field.SHAPE};
    }

    public abstract boolean A0a();

    @ToolbarActionView$ToolbarActionMode
    public abstract int getCloseButtonStyle();

    static {
        A0O();
    }

    public T9(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, InterfaceC0759Lj interfaceC0759Lj, AbstractC1124Zs abstractC1124Zs) {
        super(c1059Xc);
        this.A07 = false;
        this.A04 = false;
        this.A03 = false;
        this.A0B = c1059Xc;
        this.A0C = interfaceC0677Ia;
        this.A09 = interfaceC0759Lj;
        this.A08 = new L8(this);
        this.A0A = abstractC1124Zs;
        this.A0D = new C0685Ii(this.A0A.A0m(), this.A0C);
        this.A0E = new FullScreenAdToolbar(this.A0B, getAudienceNetworkListener(), this.A0D, 0, this.A0A.A0b());
    }

    private C1L A0K(int i10) {
        if (i10 == 1) {
            return this.A05.A01();
        }
        AnonymousClass18 anonymousClass18 = this.A05;
        if (A0G[2].charAt(7) != 'O') {
            throw new RuntimeException();
        }
        A0G[0] = "MYlveE6g4wScBr3MsnlZwbj0w3RA4Q0m";
        return anonymousClass18.A00();
    }

    private void A0M() {
        removeAllViews();
        LL.A0J(this);
    }

    private void A0N() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (A0X() && this.A02 == null) {
            this.A04 = true;
            this.A02 = new C0830Oc(this.A0B, this.A0A.A0h().A0E(), this.A0A.A0k()).A08(this.A0A.A0g().A01()).A0B();
            C0687Ik.A04(this.A02, this.A0D, EnumC0684Ih.A0U);
            this.A09.A3I(this, 0, layoutParams);
            this.A09.A3I(this.A02, 1, layoutParams);
            this.A02.A04(new TB(this));
            return;
        }
        this.A09.A3I(this, 0, layoutParams);
    }

    private void A0P(C1L c1l, boolean z10) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.A0E.getToolbarHeight());
        layoutParams.addRule(10);
        this.A0E.A04(c1l, ViewOnClickListenerC0931Sa.A08(this.A0A));
        addView(this.A0E, layoutParams);
    }

    public final void A0S() {
        View view = this.A00;
        if (view == null || !(view instanceof AbstractC0810Ni)) {
            return;
        }
        if (A0Y()) {
            ((AbstractC0810Ni) this.A00).A0b();
        } else {
            ((AbstractC0810Ni) this.A00).A0a();
        }
    }

    public final void A0T(int i10) {
        this.A01 = new C0730Ke(i10, new TA(this, i10));
        this.A03 = true;
        A0S();
        this.A01.A08();
    }

    public final void A0U(View view, boolean z10, int i10) {
        this.A0E.setFullscreen(z10);
        this.A00 = view;
        this.A08.A05(L7.A03);
        A0M();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(0, z10 ? 0 : this.A0E.getToolbarHeight(), 0, 0);
        layoutParams.addRule(12);
        addView(view, layoutParams);
        C1L c1lA0K = A0K(i10);
        A0P(c1lA0K, z10);
        LL.A0M(this, c1lA0K.A07(false));
        if (this.A09 != null) {
            A0N();
            String[] strArr = A0G;
            if (strArr[3].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            A0G[0] = "NsWlVTe7e8AxmZfep9MsD1WsEVvEb3lR";
            if (z10 && Build.VERSION.SDK_INT >= 19) {
                L8 l10 = this.A08;
                if (A0G[0].charAt(10) == 'o') {
                    throw new RuntimeException();
                }
                A0G[2] = "LlUUcmlOaTawHlOzciUSj9DhXPbTXBAe";
                l10.A05(L7.A04);
            }
        }
    }

    public final void A0V(C5F c5f) {
        this.A08.A04(c5f.A0H().getWindow());
        this.A05 = this.A0A.A0g();
        C1C c1cA0h = null;
        C1C adInfo = this.A0A.A0h();
        if (adInfo != null) {
            C1C adInfo2 = this.A0A.A0h();
            if (adInfo2 != null) {
                c1cA0h = this.A0A.A0h();
            }
        }
        this.A0E.setPageDetails(this.A0A.A0k(), this.A0A.A0m(), c1cA0h != null ? c1cA0h.A0D().A03() : 0, this.A0A.A0l());
        this.A0E.setToolbarListener(new TD(this, c5f));
    }

    public final void A0W(C5F c5f) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(200L);
        alphaAnimation.setAnimationListener(new AnimationAnimationListenerC0767Lr(this, this, c5f));
        startAnimation(alphaAnimation);
    }

    public final boolean A0X() {
        if (!this.A0A.A0o().isEmpty()) {
            boolean zA0P = this.A0A.A0h().A0P();
            if (A0G[6].charAt(3) != 'z') {
                throw new RuntimeException();
            }
            A0G[2] = "rwsNokIOLx9Fj0KMvDMbhHWjcozH5rOe";
            if (zA0P) {
                return true;
            }
        }
        return false;
    }

    public final boolean A0Y() {
        return this.A03;
    }

    public final boolean A0Z() {
        return this.A04;
    }

    public void ABw(boolean z10) {
        C0730Ke c0730Ke = this.A01;
        if (c0730Ke != null && c0730Ke.A06()) {
            this.A01.A07();
        }
    }

    public void ACM(boolean z10) {
        C0730Ke c0730Ke = this.A01;
        if (c0730Ke != null && !c0730Ke.A05()) {
            this.A01.A08();
        }
    }

    public InterfaceC0677Ia getAdEventManager() {
        return this.A0C;
    }

    public InterfaceC0759Lj getAudienceNetworkListener() {
        return this.A09;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public String getCurrentClientToken() {
        return this.A0A.A0m();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final boolean onActivityResult(int i10, int i11, Intent intent) {
        return false;
    }

    public void onDestroy() {
        this.A08.A03();
        this.A0E.setToolbarListener(null);
        A0M();
    }

    public void setImpressionRecordingFlag(LD ld2) {
        ld2.A05();
        if (getAudienceNetworkListener() != null) {
            if (this.A07) {
                getAudienceNetworkListener().A3t(new C0953Sw().A6t());
            } else {
                getAudienceNetworkListener().A3t(A0L(0, 47, 106));
            }
        }
    }

    public void setListener(InterfaceC0759Lj interfaceC0759Lj) {
    }

    @VisibleForTesting
    public void setServerSideRewardHandler(P5 p10) {
        this.A06 = p10;
    }
}
