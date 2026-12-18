package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import com.facebook.ads.internal.view.ToolbarActionView$ToolbarActionMode;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class M4 extends LinearLayout {
    public static String[] A06 = {"RdKbZKE5ShqjtspsYuId0BpVT", "jFs6Ox2yxsj", "", "O0DGVMIkWcl", "ZjYxtVw01iwSMNXN0b17Jtyc9gHU9Z2d", "b1LSaO6GQJOSELIr8C99", "", "wukZGaaSm"};
    public static final int A07 = (int) (Kk.A02 * 15.0f);
    public static final int A08 = (int) (Kk.A02 * 10.0f);
    public static final int A09 = (int) (Kk.A02 * 44.0f);
    public int A00;
    public boolean A01;
    public final ImageView A02;
    public final LinearLayout A03;
    public final TextView A04;
    public final NK A05;

    public M4(C1059Xc c1059Xc, int i10) {
        super(c1059Xc);
        this.A01 = false;
        this.A02 = new ImageView(c1059Xc);
        ImageView imageView = this.A02;
        int i11 = A08;
        imageView.setPadding(i11, i11, i11, i11);
        this.A05 = new NK(c1059Xc);
        this.A05.setProgress(0.0f);
        NK nk = this.A05;
        int i12 = A08;
        nk.setPadding(i12, i12, i12, i12);
        this.A04 = new TextView(c1059Xc);
        setOrientation(0);
        this.A03 = new LinearLayout(c1059Xc);
        this.A00 = i10;
        A00();
    }

    private void A00() {
        setToolbarActionMode(this.A00);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        setGravity(17);
        int i10 = A09;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i10, i10);
        LL.A0X(this.A04, true, 16);
        this.A04.setTextColor(-1);
        this.A04.setVisibility(8);
        this.A03.addView(this.A02, layoutParams2);
        this.A03.addView(this.A05, layoutParams2);
        addView(this.A03, layoutParams);
        LinearLayout.LayoutParams actionTextLayoutParams = new LinearLayout.LayoutParams(-2, -2);
        actionTextLayoutParams.gravity = 17;
        addView(this.A04, actionTextLayoutParams);
    }

    private void A01() {
        int i10;
        NK nk = this.A05;
        int i11 = this.A00;
        int i12 = 8;
        if (i11 == 2 || i11 == 6) {
            i10 = this.A01 ? 4 : 0;
        } else {
            i10 = 8;
        }
        nk.setVisibility(i10);
        ImageView imageView = this.A02;
        int i13 = this.A00;
        if (i13 == 5) {
            i12 = 4;
        } else if (i13 != 2 && i13 != 6) {
            i12 = 0;
        }
        imageView.setVisibility(i12);
    }

    public final void A02(C1L c1l, boolean z10, boolean z11) {
        int iA04 = c1l.A04(z10);
        NK nk = this.A05;
        int accentColor = C02992a.A01(iA04, 77);
        nk.A02(accentColor, iA04, 110);
        this.A02.setColorFilter(iA04);
        if (!z11) {
            this.A04.setTextColor(-1);
            return;
        }
        TextView textView = this.A04;
        int accentColor2 = C02992a.A01(-1, 110);
        textView.setTextColor(accentColor2);
    }

    public final boolean A03() {
        return !this.A04.getText().toString().isEmpty();
    }

    public final boolean A04() {
        int i10 = this.A00;
        return (i10 == 2 || i10 == 4) ? false : true;
    }

    @ToolbarActionView$ToolbarActionMode
    public int getToolbarActionMode() {
        return this.A00;
    }

    public void setActionClickListener(View.OnClickListener onClickListener) {
        setOnClickListener(onClickListener);
    }

    public void setInitialUnskippableSeconds(int i10) {
        if (i10 > 0) {
            setToolbarActionMode(2);
        }
    }

    public void setProgress(float f10) {
        this.A05.setProgressWithAnimation(f10);
    }

    public void setProgressClickListener(@Nullable View.OnClickListener onClickListener) {
        this.A05.setOnClickListener(onClickListener);
    }

    public void setProgressImage(@Nullable LT lt) {
        this.A05.setImage(lt);
    }

    public void setProgressImmediate(float f10) {
        this.A05.clearAnimation();
        this.A05.setProgress(f10);
    }

    public void setProgressSpinnerInvisible(boolean z10) {
        this.A01 = z10;
        A01();
    }

    public void setToolbarActionMode(int i10) {
        LT lt;
        this.A00 = i10;
        A01();
        setVisibility(0);
        if (Build.VERSION.SDK_INT >= 16) {
            this.A02.setImageAlpha(FunctionEval.FunctionID.EXTERNAL_FUNC);
        }
        ImageView imageView = this.A02;
        int i11 = A08;
        imageView.setPadding(i11, i11, i11, i11);
        if (i10 == 0) {
            lt = LT.CROSS;
        } else if (i10 == 1) {
            lt = LT.SKIP_ARROW;
        } else if (i10 == 3) {
            lt = LT.MINIMIZE_ARROW;
        } else if (i10 == 4) {
            lt = LT.CROSS;
            this.A02.setVisibility(8);
            setVisibility(8);
        } else if (i10 == 5 || i10 == 6 || i10 != 7) {
            lt = LT.CROSS;
        } else {
            lt = LT.CROSS;
            if (Build.VERSION.SDK_INT >= 16) {
                this.A02.setImageAlpha(110);
            }
            ImageView imageView2 = this.A02;
            int i12 = A07;
            imageView2.setPadding(i12, i12, i12, i12);
        }
        ImageView imageView3 = this.A02;
        Bitmap bitmapA01 = LU.A01(lt);
        if (A06[4].charAt(13) == 'C') {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[6] = "";
        strArr[2] = "";
        imageView3.setImageBitmap(bitmapA01);
        LL.A0G(1002, this.A02);
    }

    public void setToolbarMessage(String str) {
        this.A04.setText(str);
        this.A04.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
    }

    public void setToolbarMessageEnabled(boolean z10) {
        this.A04.setVisibility(z10 ? 0 : 4);
    }
}
