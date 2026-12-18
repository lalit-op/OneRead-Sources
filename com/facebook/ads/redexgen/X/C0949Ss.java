package com.facebook.ads.redexgen.X;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ss, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0949Ss extends MH {
    public static byte[] A05;
    public static final int A06;
    public static final int A07;
    public static final int A08;
    public final ImageView A00;
    public final LinearLayout A01;
    public final ScrollView A02;
    public final C2D A03;
    public final C1059Xc A04;

    public static String A0B(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 55);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0C() {
        A05 = new byte[]{Field.AUTONUMLGL, 22, 20, Field.NUMCHARS, 105, Field.FORMTEXT, Field.FILESIZE, Field.AUTOTEXTLIST, Field.AUTOTEXT, 10, 107, 78, 10, 120, Field.AUTOTEXT, Field.LISTNUM, Field.FILESIZE, Field.HYPERLINK, Field.GREETINGLINE, Field.INCLUDEPICTURE, Field.INCLUDETEXT, 77};
    }

    static {
        A0C();
        A08 = (int) (Kk.A02 * 8.0f);
        A07 = (int) (Kk.A02 * 10.0f);
        A06 = (int) (Kk.A02 * 44.0f);
    }

    public C0949Ss(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, String str) {
        super(c1059Xc, interfaceC0677Ia, str);
        this.A04 = c1059Xc;
        this.A03 = C2E.A00(this.A04.A01());
        this.A00 = new ImageView(getContext());
        ImageView imageView = this.A00;
        int i10 = A07;
        imageView.setPadding(i10, i10, i10, i10);
        this.A00.setColorFilter(-10459280);
        int i11 = A06;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i11, i11);
        layoutParams.gravity = 3;
        this.A00.setLayoutParams(layoutParams);
        this.A02 = new ScrollView(getContext());
        this.A02.setFillViewport(true);
        LL.A0M(this.A02, -218103809);
        this.A01 = new LinearLayout(getContext());
        this.A01.setOrientation(1);
        LinearLayout linearLayout = this.A01;
        int i12 = A08;
        linearLayout.setPadding(i12, i12, i12, i12);
        this.A02.addView(this.A01, new FrameLayout.LayoutParams(-1, -2));
        addView(this.A02, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.facebook.ads.redexgen.X.MH
    public final void A0L() {
        this.A00.setImageBitmap(LU.A01(LT.CROSS));
        this.A00.setOnClickListener(new ViewOnClickListenerC0776Ma(this));
        this.A00.setContentDescription(A0B(4, 18, 29));
        ML ml = new ML(this.A04);
        ml.setData(this.A03.A0H(), LT.HIDE_AD);
        ml.setOnClickListener(new ViewOnClickListenerC0777Mb(this, ml));
        ML ml2 = new ML(this.A04);
        ml2.setData(this.A03.A0L(), LT.REPORT_AD);
        ml2.setOnClickListener(new ViewOnClickListenerC0778Mc(this, ml2));
        ML ml3 = new ML(this.A04);
        ml3.setData(this.A03.A0M(), LT.AD_CHOICES_ICON);
        ml3.setOnClickListener(new ViewOnClickListenerC0779Md(this, ml3));
        LinearLayout.LayoutParams menuParams = new LinearLayout.LayoutParams(-2, -2);
        int i10 = A08;
        menuParams.setMargins(i10, i10, i10, i10);
        menuParams.gravity = 17;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        LL.A0T(this.A01);
        this.A01.removeAllViews();
        this.A01.addView(this.A00);
        this.A01.addView(linearLayout, layoutParams);
        linearLayout.addView(ml, menuParams);
        linearLayout.addView(ml2, menuParams);
        linearLayout.addView(ml3, menuParams);
    }

    @Override // com.facebook.ads.redexgen.X.MH
    public final void A0M() {
        LL.A0I(this);
        LL.A0J(this);
    }

    @Override // com.facebook.ads.redexgen.X.MH
    public final void A0N(C2H c2h, C2F c2f) {
        String strA0H;
        LT lt;
        int i10;
        this.A00.setOnClickListener(null);
        if (c2f == C2F.A05) {
            strA0H = this.A03.A0F();
            lt = LT.REPORT_AD;
            i10 = -552389;
        } else {
            strA0H = this.A03.A0H();
            lt = LT.HIDE_AD;
            i10 = -13272859;
        }
        MF mfA0I = new MF(this.A04, this.A0B).A0I(strA0H);
        String title = this.A03.A0D();
        MF mfA0H = mfA0I.A0H(title);
        String title2 = c2h.A04();
        MG adHiddenView = mfA0H.A0F(title2).A0K(false).A0E(lt).A0D(i10).A0L(false).A0J(false).A0M();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        LL.A0T(this.A01);
        this.A02.fullScroll(33);
        this.A01.removeAllViews();
        this.A01.addView(adHiddenView, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.MH
    public final void A0O(C2H c2h, C2F c2f) {
        boolean isReportFlow = c2f == C2F.A05;
        MZ mz = new MZ(this.A04, c2h, this.A0B, isReportFlow ? LT.REPORT_AD : LT.HIDE_AD);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        this.A00.setImageBitmap(LU.A01(LT.BACK_ARROW));
        this.A00.setOnClickListener(new ViewOnClickListenerC0780Me(this));
        this.A00.setContentDescription(A0B(0, 4, 64));
        LL.A0T(this.A01);
        this.A02.fullScroll(33);
        this.A01.removeAllViews();
        this.A01.addView(this.A00);
        this.A01.addView(mz, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.MH
    public final boolean A0P() {
        return true;
    }
}
