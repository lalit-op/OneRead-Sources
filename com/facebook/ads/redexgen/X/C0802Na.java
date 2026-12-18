package com.facebook.ads.redexgen.X;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Na, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0802Na extends LinearLayout {
    public static byte[] A04;
    public static String[] A05 = {"lF8IVPZcS3mZAefsIaNZ6E9xMmjOqdH7", "idkW2", "HbWJiF6R60B06srsOI5ot4Pv3KsUxfPN", "7f3O1w3Qg3dv0DYXPvEPDd2nNc", "nnNATfNTHr6hSEkqMWy2MP3i9vksRg0T", "pai30RxYeYeDatKriEp6xPPXjxDmZE6E", "MhBAxeK5XElhMNsb", "N4hTYih9SgQSzhMEA04rsaAJRIerHLwS"};
    public static final float A06;
    public static final int A07;
    public static final int A08;
    public final TextView A00;
    public final TextView A01;
    public final TextView A02;
    public final boolean A03;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 69);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        if (A05[4].charAt(18) != 'y') {
            throw new RuntimeException();
        }
        String[] strArr = A05;
        strArr[7] = "1IRXFHeJ8iEaedLhZkECOAxJLr3083z4";
        strArr[2] = "dqFSPFlearJtxV8PFi6iCQhpIdVpxh77";
        A04 = new byte[]{-33, -30, -30, -29, -14, -33, -25, -22, -15};
    }

    static {
        A01();
        A06 = Resources.getSystem().getDisplayMetrics().density;
        float f10 = A06;
        A08 = (int) (6.0f * f10);
        A07 = (int) (f10 * 8.0f);
    }

    public C0802Na(C1059Xc c1059Xc, C1L c1l, boolean z10, int i10, int i11, int i12) {
        super(c1059Xc);
        setOrientation(1);
        this.A02 = new TextView(c1059Xc);
        LL.A0X(this.A02, true, i10);
        this.A02.setEllipsize(TextUtils.TruncateAt.END);
        this.A02.setLineSpacing(A08, 1.0f);
        this.A01 = new TextView(c1059Xc);
        this.A00 = new TextView(c1059Xc);
        LL.A0X(this.A00, false, i11);
        this.A00.setEllipsize(TextUtils.TruncateAt.END);
        this.A00.setLineSpacing(A08, 1.0f);
        this.A03 = IK.A0y(c1059Xc);
        int i13 = this.A03 ? -2 : -1;
        addView(this.A02, new LinearLayout.LayoutParams(i13, -2));
        addView(this.A01, new LinearLayout.LayoutParams(i13, -2));
        this.A01.setVisibility(8);
        A02(c1l, z10);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i13, -2);
        layoutParams.setMargins(0, i12, 0, 0);
        addView(this.A00, layoutParams);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0802Na(C1059Xc c1059Xc, C1L c1l, boolean z10, boolean z11, boolean z12) {
        int i10 = z11 ? 18 : 22;
        int i11 = z11 ? 14 : 16;
        int i12 = A07;
        this(c1059Xc, c1l, z10, i10, i11, z12 ? i12 / 2 : i12);
    }

    public final void A02(C1L c1l, boolean z10) {
        this.A02.setTextColor(c1l.A06(z10));
        this.A01.setTextColor(c1l.A04(z10));
        this.A00.setTextColor(c1l.A05(z10));
    }

    public final void A03(String str, String str2, @Nullable String str3, boolean z10, boolean z11) {
        int i10 = 1;
        boolean z12 = !TextUtils.isEmpty(str);
        boolean z13 = !TextUtils.isEmpty(str2);
        TextView textView = this.A02;
        if (!z12) {
            str = str2;
        }
        textView.setText(str);
        if (str3 != null) {
            this.A01.setText(str3);
        }
        TextView textView2 = this.A00;
        if (!z12) {
            str2 = A00(0, 0, 28);
        }
        textView2.setText(str2);
        if (A05[4].charAt(18) != 'y') {
            throw new RuntimeException();
        }
        A05[4] = "cGsHRNQKRzUTXMDBZCyzngEN4Bg1pclE";
        int i11 = 3;
        if (!z12 || !z13) {
            TextView textView3 = this.A02;
            if (z10) {
                i11 = 2;
            } else if (z11) {
                i11 = 4;
            }
            textView3.setMaxLines(i11);
            return;
        }
        this.A02.setMaxLines(z10 ? 1 : 2);
        TextView textView4 = this.A00;
        if (!z10) {
            i10 = z11 ? 3 : 2;
        }
        textView4.setMaxLines(i10);
    }

    public TextView getDescriptionTextView() {
        return this.A00;
    }

    public TextView getTitleTextView() {
        return this.A02;
    }

    public void setAlignment(int i10) {
        if (this.A03) {
            setGravity(i10);
        }
        this.A02.setGravity(i10);
        this.A00.setGravity(i10);
    }

    public void setCTAClickListener(ViewOnClickListenerC0931Sa viewOnClickListenerC0931Sa) {
        View.OnClickListener onClickListenerA03 = C0808Ng.A03(viewOnClickListenerC0931Sa, A00(0, 9, 57));
        this.A02.setOnClickListener(onClickListenerA03);
        this.A00.setOnClickListener(onClickListenerA03);
        this.A01.setOnClickListener(onClickListenerA03);
    }

    public void setDescriptionVisibility(int i10) {
        this.A00.setVisibility(i10);
    }
}
