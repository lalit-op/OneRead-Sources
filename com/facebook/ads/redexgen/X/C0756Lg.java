package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0756Lg extends LinearLayout {
    public static byte[] A04;
    public static final int A05;
    public static final int A06;
    public static final int A07;
    public static final int A08;
    public static final int A09;
    public final ImageView A00;
    public final ImageView A01;
    public final C2D A02;
    public final C1059Xc A03;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 91);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A04 = new byte[]{118, Field.FORMDROPDOWN};
    }

    static {
        A03();
        A08 = (int) (Kk.A02 * 50.0f);
        A05 = (int) (Kk.A02 * 10.0f);
        A06 = (int) (Kk.A02 * 20.0f);
        A09 = (int) (Kk.A02 * 4.0f);
        A07 = (int) (Kk.A02 * 12.0f);
    }

    public C0756Lg(C1059Xc c1059Xc, int i10) {
        super(c1059Xc);
        this.A03 = c1059Xc;
        this.A02 = C2E.A00(c1059Xc.A01());
        setOrientation(0);
        this.A00 = new ImageView(c1059Xc);
        this.A01 = new ImageView(c1059Xc);
        A04(i10);
    }

    private void A04(int i10) {
        LT lt;
        A05(this.A00, LT.AD_CHOICES_ICON);
        if (i10 == 2) {
            int i11 = A05;
            setPadding(i11, i11 / 3, i11, i11 / 3);
            TextView textView = new TextView(this.A03);
            textView.setText(A02(0, 2, 108));
            textView.setTextColor(-1);
            int i12 = A05;
            textView.setPadding(0, i12 / 2, i12 / 2, i12 / 2);
            LL.A0X(textView, true, 13);
            LinearLayout.LayoutParams textViewParams = new LinearLayout.LayoutParams(-2, -2);
            textViewParams.gravity = 16;
            addView(textView, textViewParams);
            int i13 = A07;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i13, i13);
            layoutParams.gravity = 16;
            addView(this.A00, layoutParams);
            return;
        }
        int i14 = A05;
        setPadding(i14, i14, i14, i14);
        if (i10 == 1) {
            lt = LT.AN_INFO_ICON;
        } else {
            lt = LT.DEFAULT_INFO_ICON;
        }
        A05(this.A01, lt);
        int i15 = A06;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i15, i15);
        layoutParams2.gravity = 17;
        addView(this.A01, layoutParams2);
        int i16 = A06;
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(i16, i16);
        layoutParams3.setMargins(A09, 0, 0, 0);
        layoutParams3.gravity = 17;
        addView(this.A00, layoutParams3);
    }

    public static void A05(ImageView imageView, LT lt) {
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageBitmap(LU.A01(lt));
        imageView.setColorFilter(-1);
    }

    public void setAdDetails(C1V c1v, String str, C0685Ii c0685Ii, InterfaceC0759Lj interfaceC0759Lj) {
        setOnClickListener(new ViewOnClickListenerC0755Lf(this, c0685Ii, interfaceC0759Lj, str, c1v));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(A08);
        gradientDrawable.setColor(i10);
        LL.A0S(this, gradientDrawable);
    }

    public void setIconColors(int i10) {
        this.A00.setColorFilter(i10);
        this.A01.setColorFilter(i10);
    }
}
