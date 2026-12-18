package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.adapters.datamodels.AdInfo;
import com.facebook.ads.internal.view.ToolbarActionView$ToolbarActionMode;
import com.facebook.proguard.annotations.DoNotStrip;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7G, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
@SuppressLint({"ViewConstructor"})
public final class C7G extends T9 implements InterfaceC0845Os {
    public static byte[] A0N;
    public static String[] A0O = {"jpfQHsJU1lQWxp7CXlwdVdxcmzkEjD3g", "zEjz0M8mBGIlVid6uM60nN2wm9TWrUGD", "N1PpSZkKdQQSk7AxXPBdtL04F7CB9SRH", "NsCDsqdLjA318x1fHEY8u0Kcg9miAoAi", "WmIcjMDFfLwNDk", "", "Zb94j8IQkKLdVAKFmXIR3eGQpuAhW41l", "pxOHyfKHQ8aixQeNEjeruqZzDXsiYM9P"};
    public static final int A0P;
    public static final int A0Q;
    public static final int A0R;
    public static final int A0S;
    public int A00;
    public int A01;
    public int A02;

    @Nullable
    public RelativeLayout A03;
    public F1 A04;
    public C6M A05;

    @Nullable
    public C2M A06;

    @Nullable
    public ND A07;

    @Nullable
    public NT A08;

    @Nullable
    public C0908Rd A09;

    @Nullable
    @DoNotStrip
    public Q9 A0A;
    public QA A0B;

    @Nullable
    public String A0C;
    public List<C0840On> A0D;
    public final int A0E;
    public final C1L A0F;
    public final C1059Xc A0G;
    public final LD A0H;
    public final InterfaceC0759Lj A0I;
    public final C0814Nm A0J;
    public final C0846Ot A0K;
    public final C0846Ot A0L;
    public final JW A0M;

    public static String A06(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0N, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            int i14 = (bArrCopyOfRange[i13] - i12) - 14;
            if (A0O[0].charAt(17) == 'P') {
                throw new RuntimeException();
            }
            A0O[5] = "";
            bArrCopyOfRange[i13] = (byte) i14;
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A0A() {
        int iMin;
        int i10;
        int i11;
        int i12 = getResources().getConfiguration().orientation;
        int i13 = Kk.A03.widthPixels;
        int i14 = Kk.A03.heightPixels;
        if (i12 == 1) {
            iMin = Math.min(i13 - (A0Q * 4), i14 / 2);
            i10 = (i13 - iMin) / 8;
            i11 = i10 * 4;
            this.A0K.setVisibility(8);
            this.A0L.setVisibility(8);
        } else {
            iMin = Math.min(i14, i13);
            i10 = (i13 - iMin) / 2;
            i11 = i10;
            A08();
        }
        C2M c2m = this.A06;
        if (c2m == null) {
            Log.e(A06(61, 17, 7), A06(0, 28, 11));
            onDestroy();
            return;
        }
        C0907Rc fullscreenCarouselRecyclerViewAdapter = c2m.getFullscreenCarouselRecyclerViewAdapter();
        if (fullscreenCarouselRecyclerViewAdapter != null) {
            fullscreenCarouselRecyclerViewAdapter.A0F(iMin, i10, i11);
            fullscreenCarouselRecyclerViewAdapter.A06();
        }
    }

    public static void A0B() {
        byte[] bArr = {Field.GREETINGLINE, -117, -117, -120, -117, Field.SYMBOL, 124, -117, 126, 122, -115, -126, -121, -128, Field.SYMBOL, 124, 122, -117, -120, -114, -116, 126, -123, Field.SYMBOL, -113, -126, 126, -112, Field.AUTOTEXTLIST, -122, -122, -125, -122, Field.AUTONUMOUT, -117, 124, 125, -128, 121, Field.AUTONUMOUT, 119, 117, -122, -125, -119, -121, 121, -128, Field.AUTONUMOUT, 119, 117, -122, 120, Field.AUTONUMOUT, 119, 124, 117, -126, 123, 121, Field.SECTIONPAGES, Field.HTMLCONTROL, Field.CONTROL, 86, -118, 121, 126, 122, -125, 120, 122, 99, 122, -119, -116, -124, -121, -128, -97, -94, -99, -94, -97, -78, -97, -99, -96, -77, -84, -94, -86, -93, -33, -21, -23, -86, -30, -35, -33, -31, -34, -21, -21, -25, -86, -35, -32, -17, -86, -27, -22, -16, -31, -18, -17, -16, -27, -16, -27, -35, -24, -86, -33, -24, -27, -33, -25, -31, -32};
        if (A0O[0].charAt(17) == 'P') {
            throw new RuntimeException();
        }
        A0O[0] = "0pXVmbGKHAzIVbBBK7Eyv6Mrdc2f0VIY";
        A0N = bArr;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final void A0D(int i10, @Nullable Bundle bundle) {
        boolean z10 = i10 == 1;
        this.A03 = new RelativeLayout(getContext());
        this.A07 = new SW(this.A0G, 0, this.A0D.get(0).A03().A0E().A00() == C1H.A05, this.A0F, super.A0A.A0h().A0F().A06(), A06(92, 37, 110), getAdEventManager(), this.A0I, this.A0B, this.A0H);
        this.A07.A0C(z10 ? 1 : 0);
        this.A03.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.A0A = new C0906Rb(this);
        this.A0B = new QA(this, 1, new WeakReference(this.A0A), this.A0G);
        this.A0B.A0W(this.A01);
        this.A0B.A0X(this.A02);
        this.A06 = new C2M(this.A0G);
        LL.A0K(this.A06);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        this.A09 = new C0908Rd(this.A06, i10, this.A0D, this.A0B, bundle);
        if (this.A0C != null) {
            this.A06.setAdapter(new C0907Rc(this.A0G, this.A0D, this.A04, super.A0C, this.A05, this.A0B, this.A0H, getAudienceNetworkListener(), this.A0C, this.A09, this.A0M, super.A0E));
            A0A();
        } else {
            if (A0O[0].charAt(17) == 'P') {
                throw new RuntimeException();
            }
            A0O[5] = "";
            Log.e(A06(61, 17, 7), A06(0, 28, 11));
            onDestroy();
        }
        A0F(this.A09);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        if (IK.A1Q(this.A0G)) {
            InterfaceC0689Im interfaceC0689ImA0A = this.A0G.A0A();
            C2M c2m = this.A06;
            String strA0m = super.A0A.A0m();
            if (A0O[4].length() == 17) {
                throw new RuntimeException();
            }
            A0O[5] = "";
            interfaceC0689ImA0A.AFp(c2m, strA0m, false);
        }
        this.A03.addView(this.A06, layoutParams);
        A09();
        this.A03.addView(this.A08);
        this.A07.setTitleMaxLines(3);
        this.A07.A0A();
        this.A07.A09();
        this.A03.addView(this.A07, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        int i11 = A0P;
        layoutParams3.width = i11;
        layoutParams3.height = i11;
        layoutParams3.setMargins(A0Q, 0, 0, 0);
        layoutParams4.addRule(11);
        layoutParams4.addRule(15);
        int i12 = A0P;
        layoutParams4.width = i12;
        layoutParams4.height = i12;
        layoutParams4.setMargins(0, 0, A0Q, 0);
        this.A03.addView(this.A0K, layoutParams3);
        this.A03.addView(this.A0L, layoutParams4);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(12);
        this.A03.addView(this.A0M, layoutParams5);
        A0U(this.A03, true, i10);
        removeView(findViewById(C0806Ne.A00));
        if (IK.A2A(this.A0G)) {
            LL.A0M(this, -1);
        } else {
            C0806Ne.A00(this.A0J.A05(), this, this.A04.A0h().A0D().A07());
        }
        if (this.A0C != null) {
            this.A07.setInfo(this.A04.A0h().A0E(), this.A04.A0h().A0F(), this.A0C, super.A0A.A0k().A01(), null);
        }
    }

    static {
        A0B();
        A0Q = (int) (Kk.A02 * 8.0f);
        A0R = (int) (Kk.A02 * 8.0f);
        A0S = (int) (Kk.A02 * 12.0f);
        A0P = (int) (Kk.A02 * 42.0f);
    }

    public C7G(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, C6M c6m, InterfaceC0759Lj interfaceC0759Lj, F1 f10) {
        super(c1059Xc, interfaceC0677Ia, interfaceC0759Lj, f10);
        this.A0H = new LD();
        this.A00 = -1;
        this.A05 = c6m;
        this.A0G = c1059Xc;
        this.A0I = interfaceC0759Lj;
        this.A0E = super.A0A.A0o().size();
        this.A0M = new JW(this.A0G);
        this.A0L = new C0846Ot(this.A0G, EnumC0844Or.A04, this);
        this.A0K = new C0846Ot(this.A0G, EnumC0844Or.A03, this);
        this.A0J = new C0813Nl(this.A0G, interfaceC0677Ia, getAudienceNetworkListener(), this.A04, null, this.A0B, this.A0H).A0H(super.A0E).A0J();
        this.A0F = f10.A0g().A01();
        if (IK.A1f(this.A0G)) {
            super.A0E.setProgressSpinnerInvisible(true);
        }
    }

    private void A08() {
        if (this.A00 > 0) {
            this.A0K.setVisibility(0);
        } else {
            this.A0K.setVisibility(8);
        }
        if (this.A00 != this.A0E - 1) {
            C0846Ot c0846Ot = this.A0L;
            String[] strArr = A0O;
            if (strArr[7].charAt(14) == strArr[1].charAt(14)) {
                throw new RuntimeException();
            }
            A0O[0] = "6a52QfyEa3IWfhbHGHqjZ8J10HxaoQoC";
            c0846Ot.setVisibility(0);
            return;
        }
        this.A0L.setVisibility(8);
    }

    private void A09() {
        if (this.A08 != null && this.A06 != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            if (getResources().getConfiguration().orientation == 1) {
                layoutParams.addRule(3, this.A06.getId());
                layoutParams.setMargins(0, A0Q, 0, 0);
            } else {
                layoutParams.addRule(12);
                layoutParams.setMargins(0, 0, 0, A0Q);
            }
            layoutParams.addRule(14);
            this.A08.setLayoutParams(layoutParams);
        }
    }

    private final void A0C() {
        C2M c2m = this.A06;
        if (c2m != null) {
            c2m.removeAllViews();
            this.A06 = null;
        }
        NT nt = this.A08;
        if (nt != null) {
            nt.removeAllViews();
            this.A08 = null;
        }
        RelativeLayout relativeLayout = this.A03;
        if (A0O[5].length() != 0) {
            throw new RuntimeException();
        }
        A0O[5] = "";
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }

    private void A0E(F1 f10) {
        this.A04 = f10;
        this.A0C = this.A04.A0m();
        this.A01 = this.A04.A0A();
        this.A02 = this.A04.A0B();
        List<C1C> listA0o = this.A04.A0o();
        List<AdInfo> adInfoList = new ArrayList<>(listA0o.size());
        this.A0D = adInfoList;
        for (int i10 = 0; i10 < listA0o.size(); i10++) {
            C1C c1c = listA0o.get(i10);
            List<C0840On> list = this.A0D;
            int i11 = listA0o.size();
            list.add(new C0840On(i10, i11, c1c));
        }
    }

    private void A0F(C0908Rd c0908Rd) {
        new EA().A0G(this.A06);
        c0908Rd.A0Z(new C0905Ra(this));
        this.A08 = new NT(this.A0G, super.A05.A01(), this.A0D.size());
        LL.A0K(this.A08);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, A0R);
        layoutParams.setMargins(0, A0S, 0, 0);
        this.A08.setLayoutParams(layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.T9
    public final boolean A0a() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void A92(Intent intent, @Nullable Bundle bundle, C5F c5f) {
        F1 dataBundle = (F1) intent.getSerializableExtra(A06(78, 14, 48));
        A0V(c5f);
        if (dataBundle != null) {
            A0E(dataBundle);
        }
        A0D(c5f.A0H().getResources().getConfiguration().orientation, bundle);
        c5f.A0K(new RZ(this, c5f));
        int iA03 = super.A0A.A0h().A0D().A03();
        if (iA03 > 0) {
            A0T(iA03);
        }
    }

    @Override // com.facebook.ads.redexgen.X.T9, com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void ABw(boolean z10) {
        super.ABw(z10);
        C0908Rd c0908Rd = this.A09;
        if (c0908Rd != null) {
            c0908Rd.A0Q();
        }
    }

    @Override // com.facebook.ads.redexgen.X.T9, com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void ACM(boolean z10) {
        super.ACM(z10);
        C0908Rd c0908Rd = this.A09;
        if (c0908Rd != null) {
            c0908Rd.A0R();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0845Os
    public final void ACi(EnumC0844Or enumC0844Or) {
        int i10;
        C2M c2m = this.A06;
        if (c2m != null) {
            C1087Ye layoutManager = c2m.getLayoutManager();
            if (enumC0844Or == EnumC0844Or.A03) {
                int i11 = this.A00;
                i10 = i11 <= 0 ? 0 : i11 - 1;
                layoutManager.A21(this.A06, new C03624o(), i10);
            } else {
                int i12 = this.A00;
                int i13 = this.A0E;
                i10 = i12 >= i13 + (-1) ? i13 - 1 : i12 + 1;
                layoutManager.A21(this.A06, new C03624o(), i10);
            }
            setUpLayoutForCardAtIndex(i10);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void AEZ(Bundle bundle) {
        C0908Rd c0908Rd = this.A09;
        if (c0908Rd != null) {
            c0908Rd.A0X(bundle);
        }
    }

    @Override // com.facebook.ads.redexgen.X.T9
    @ToolbarActionView$ToolbarActionMode
    public int getCloseButtonStyle() {
        return 0;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        Bundle savedInstanceState = new Bundle();
        AEZ(savedInstanceState);
        super.onConfigurationChanged(configuration);
        A0A();
        C2M c2m = this.A06;
        if (c2m != null && this.A09 != null) {
            c2m.getLayoutManager().A1t(Math.max(this.A00, 0));
            this.A09.A0U(Math.max(this.A00, 0));
        }
        A09();
        ND nd2 = this.A07;
        if (nd2 != null) {
            nd2.A0C(configuration.orientation);
        }
    }

    @Override // com.facebook.ads.redexgen.X.T9, com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void onDestroy() {
        super.onDestroy();
        if (IK.A1Q(this.A0G)) {
            InterfaceC0689Im interfaceC0689ImA0A = this.A0G.A0A();
            if (A0O[0].charAt(17) == 'P') {
                throw new RuntimeException();
            }
            A0O[4] = "nCvA44nJ0TVVJ";
            interfaceC0689ImA0A.AFe(this.A06);
        }
        if (!TextUtils.isEmpty(this.A0C)) {
            super.A0C.A99(this.A0C, new NA().A03(this.A0B).A02(this.A0H).A05());
        }
        A0C();
        this.A0B.A0V();
        this.A0B = null;
        this.A0A = null;
        this.A0D = null;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.A0H.A06(this.A0G, motionEvent, this, this);
        return super.onInterceptTouchEvent(motionEvent);
    }

    private void setAdDetailsToolBarClickListener(int i10) {
        InterfaceC0762Lm interfaceC0762Lm;
        if (this.A06 == null || !IK.A0y(this.A0J.A05()) || i10 < 0 || this.A06.getAdapter() == null) {
            return;
        }
        C2M c2m = this.A06;
        String[] strArr = A0O;
        if (strArr[3].charAt(28) == strArr[2].charAt(28)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0O;
        strArr2[7] = "L2Q99TOJcURMOBK7mibMWk3Gkyoj0cp8";
        strArr2[1] = "bh6RAua9XdYQzRZgXDnYUJ30pnvEuGys";
        if (i10 >= c2m.getAdapter().A0D() || (interfaceC0762Lm = (InterfaceC0762Lm) this.A06.A1F(i10)) == null) {
            return;
        }
        interfaceC0762Lm.AEn();
        interfaceC0762Lm.AEl(this.A07);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    public void setUpLayoutForCardAtIndex(int i10) {
        NT nt = this.A08;
        if (nt != null) {
            nt.A00(i10);
        }
        C1C c1cA0i = this.A04.A0i(i10);
        if (c1cA0i != null && this.A00 != i10) {
            this.A00 = i10;
            if (getResources().getConfiguration().orientation == 2) {
                A08();
            }
            removeView(findViewById(C0806Ne.A00));
            if (IK.A2A(this.A0G)) {
                LL.A0M(this, -1);
            } else {
                C0806Ne.A00(this.A0J.A05(), this, c1cA0i.A0D().A07());
            }
            if (this.A0C != null) {
                ND nd2 = this.A07;
                if (A0O[0].charAt(17) == 'P') {
                    throw new RuntimeException();
                }
                A0O[6] = "kFih28rpO37RepskuaJrvvoNb65qRIkh";
                if (nd2 == null) {
                    Log.e(A06(61, 17, 7), A06(28, 33, 6));
                } else {
                    nd2.setInfo(c1cA0i.A0E(), c1cA0i.A0F(), this.A0C, super.A0A.A0k().A01(), null);
                    setAdDetailsToolBarClickListener(i10);
                }
            } else {
                Log.e(A06(61, 17, 7), A06(28, 33, 6));
            }
            if (!TextUtils.isEmpty(c1cA0i.A0D().A08())) {
                this.A0M.setVisibility(0);
            } else {
                this.A0M.setVisibility(8);
            }
        }
    }
}
