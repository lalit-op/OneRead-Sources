package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class N7 extends FrameLayout {
    public int A00;
    public int A01;
    public final ImageView A02;
    public final ImageView A03;

    public N7(C1059Xc c1059Xc) {
        super(c1059Xc);
        this.A03 = new ImageView(c1059Xc);
        this.A02 = new ImageView(c1059Xc);
        A00();
    }

    public N7(C1059Xc c1059Xc, AttributeSet attributeSet) {
        super(c1059Xc, attributeSet);
        this.A03 = new ImageView(c1059Xc, attributeSet);
        this.A02 = new ImageView(c1059Xc, attributeSet);
        A00();
    }

    public N7(C1059Xc c1059Xc, AttributeSet attributeSet, int i10) {
        super(c1059Xc, attributeSet, i10);
        this.A03 = new ImageView(c1059Xc, attributeSet, i10);
        this.A02 = new ImageView(c1059Xc, attributeSet, i10);
        A00();
    }

    @TargetApi(21)
    public N7(C1059Xc c1059Xc, AttributeSet attributeSet, int i10, int i11) {
        super(c1059Xc, attributeSet, i10, i11);
        this.A03 = new ImageView(c1059Xc, attributeSet, i10, i11);
        this.A02 = new ImageView(c1059Xc, attributeSet, i10, i11);
        A00();
    }

    private void A00() {
        addView(this.A02, new FrameLayout.LayoutParams(-1, -1));
        addView(this.A03, new FrameLayout.LayoutParams(-2, -2));
        EnumC0739Kp.A04(this.A03, EnumC0739Kp.A0A);
        setId(LL.A00());
    }

    public ImageView getBodyImageView() {
        return this.A03;
    }

    public int getImageHeight() {
        return this.A00;
    }

    public int getImageWidth() {
        return this.A01;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15 = this.A01;
        if (i15 <= 0 || (i14 = this.A00) <= 0) {
            super.onLayout(z10, i10, i11, i12, i13);
            return;
        }
        int i16 = i12 - i10;
        int i17 = i13 - i11;
        float fMin = Math.min(i16 / i15, i17 / i14);
        int i18 = (int) (this.A01 * fMin);
        int blurBorderViewWidth = (int) (this.A00 * fMin);
        this.A02.layout(i10, i11, i12, i13);
        int expectedImageWidth = (i16 / 2) + i10;
        int i19 = (i17 / 2) + i11;
        this.A03.layout(expectedImageWidth - (i18 / 2), i19 - (blurBorderViewWidth / 2), (i18 / 2) + expectedImageWidth, i19 + (blurBorderViewWidth / 2));
        this.A02.setVisibility(0);
    }

    public void setImage(@Nullable Bitmap bitmap, @Nullable Bitmap bitmap2) {
        if (bitmap2 != null) {
            LL.A0S(this.A02, new BitmapDrawable(getContext().getResources(), bitmap2));
        } else {
            LL.A0M(this.A02, 0);
        }
        if (bitmap != null) {
            this.A01 = bitmap.getWidth();
            this.A00 = bitmap.getHeight();
            this.A03.setImageBitmap(Bitmap.createBitmap(bitmap));
            return;
        }
        this.A03.setImageDrawable(null);
    }
}
