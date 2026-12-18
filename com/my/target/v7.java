package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class v7 extends s7 {
    public v7(View view, View view2, r7.a aVar, View view3, c8 c8Var, Context context) {
        super(view, view2, aVar, view3, c8Var, context);
        addView(this.f9819a);
        addView(this.f9824g);
        addView(this.f9825h);
        addView(this.f9829l);
        addView(view2);
    }

    public final void a(int i10, int i11) {
        this.f9834q.setVisibility(8);
        this.f9835r.setVisibility(8);
        this.f9831n.setVisibility(8);
        this.d.setVisibility(0);
        if (a(i10)) {
            this.f9836s.setVisibility(0);
            this.f9832o.setVisibility(8);
            d9.a(this.f9836s, i10, i11, Integer.MIN_VALUE);
            int[] iArr = new int[2];
            View view = this.K;
            iArr[0] = view != null ? view.getMeasuredWidth() : 0;
            iArr[1] = this.f9826i.getMeasuredWidth();
            int iA = i10 - d9.a(iArr);
            d9.a(this.d, iA, iA, Integer.MIN_VALUE);
        } else {
            this.f9836s.setVisibility(8);
            this.f9832o.setVisibility(0);
            d9.a(this.d, i10, i11, Integer.MIN_VALUE);
        }
        d9.a(this.f9832o, this.d.getMeasuredWidth(), this.d.getMeasuredHeight(), 1073741824);
    }

    public final void a(int i10, int i11, int i12, int i13) {
        View view;
        int i14;
        int left;
        if (this.f9821c.getVisibility() == 0) {
            view = this.f9821c;
            i14 = this.H - this.D;
        } else {
            view = this.t;
            i14 = this.H;
        }
        d9.b(view, i11 + i14, (i12 - i10) - i14);
        if (!a(i12 - i10)) {
            k8 k8Var = this.f9827j;
            int i15 = this.H;
            d9.c(k8Var, i15, i15);
            d9.e(this.d, i13 - i11, i10);
            d9.a(this.f9826i, i10, i11, i12, i13);
            d9.a(this.K, i10, i11, i12, i13);
            this.f9830m.layout(this.f9826i.getLeft(), this.f9826i.getTop(), this.f9826i.getRight(), this.f9826i.getBottom());
            this.f9831n.layout(0, 0, 0, 0);
            d9.c(this.f9832o, this.d.getTop(), this.d.getLeft());
            int top = this.d.getTop();
            int i16 = this.f9841z;
            int i17 = this.D;
            d9.d(this.f9819a, top - (i16 - i17), i12 - (this.H - i17));
            d9.d(this.f9828k, this.f9819a.getTop() - (this.f9841z - this.D), i12 - this.H);
            this.f9823f.a(true);
            return;
        }
        k8 k8Var2 = this.f9826i;
        d9.a(k8Var2, i10, i11, k8Var2.getMeasuredWidth() + i10, i13);
        View view2 = this.K;
        d9.a(view2, i10, i11, (view2 != null ? view2.getMeasuredWidth() : 0) + i10, i13);
        View view3 = this.K;
        if (view3 == null) {
            view3 = this.f9826i;
        }
        int left2 = view3.getLeft();
        View view4 = this.K;
        if (view4 == null) {
            view4 = this.f9826i;
        }
        int right = view4.getRight();
        View view5 = this.K;
        if (view5 == null) {
            view5 = this.f9826i;
        }
        int bottom = view5.getBottom();
        View view6 = this.K;
        if (view6 == null) {
            view6 = this.f9826i;
        }
        int top2 = view6.getTop();
        int i18 = this.H;
        int iA = d9.a(right, this.f9826i.getRight()) + this.H;
        int iA2 = d9.a(this.f9827j.getMeasuredHeight(), this.f9836s.getMeasuredHeight());
        int i19 = this.D;
        d9.a(i18, iA, iA2 + i19, i19, this.f9827j, this.f9836s);
        this.f9830m.layout(left2, top2, right, bottom);
        this.d.layout(d9.a(right, this.f9826i.getRight()), i11, i12, i13);
        this.f9831n.layout(0, 0, 0, 0);
        int iMax = Math.max(this.f9826i.getRight(), right);
        int i20 = this.H - this.D;
        d9.d(this.f9819a, i13 - i20, iMax - i20);
        this.f9823f.a(false);
        d9.c(this.f9832o, i13, this.d.getLeft());
        if (this.f9821c.getVisibility() == 0) {
            left = (this.f9821c.getLeft() - this.f9841z) + this.D;
        } else {
            left = this.t.getVisibility() == 0 ? this.t.getLeft() - this.f9841z : i12 - this.H;
        }
        d9.b(this.f9828k, this.H, left);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x008d  */
    public final void b(int i10, int i11) {
        this.d.setVisibility(0);
        this.f9831n.setVisibility(0);
        this.f9832o.setVisibility(0);
        this.f9836s.setVisibility(8);
        d9.a(this.d, i10 - this.C, i11, Integer.MIN_VALUE);
        d9.a(this.f9831n, i10, this.d.getMeasuredHeight(), 1073741824);
        int[] iArr = new int[2];
        View view = this.K;
        iArr[0] = view != null ? view.getMeasuredHeight() : 0;
        iArr[1] = this.f9826i.getMeasuredHeight();
        if (((double) d9.a(iArr)) * 1.6d > i11) {
            this.f9834q.setVisibility(8);
            if (!TextUtils.isEmpty(this.f9835r.getText())) {
                this.f9835r.setVisibility(0);
            }
        } else {
            if (TextUtils.isEmpty(this.f9834q.getText())) {
                this.f9834q.setVisibility(8);
            } else {
                this.f9834q.setVisibility(0);
            }
            if (TextUtils.isEmpty(this.f9835r.getText())) {
                this.f9835r.setVisibility(8);
            } else {
                this.f9835r.setVisibility(0);
            }
        }
        int i12 = this.f9841z;
        int i13 = i12 * 2;
        this.f9833p.measure(View.MeasureSpec.makeMeasureSpec(((i10 - (i12 * 4)) - this.f9828k.getMeasuredWidth()) - this.f9827j.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.G, 1073741824));
        int i14 = i10 - i13;
        int i15 = i11 - i13;
        d9.a(this.f9834q, i14, i15, Integer.MIN_VALUE);
        d9.a(this.f9835r, i14, i15, Integer.MIN_VALUE);
        d9.a(this.f9832o, i10, i11, 1073741824);
    }

    public final void b(int i10, int i11, int i12, int i13) {
        View view;
        int i14;
        View view2;
        if (this.f9821c.getVisibility() == 0) {
            view = this.f9821c;
            i14 = this.f9841z - this.D;
        } else {
            view = this.t;
            i14 = this.f9841z;
        }
        d9.b(view, i11 + i14, (i12 - i10) - i14);
        d9.c(this.d, i11, i10);
        Button button = this.f9833p;
        d9.a(button, 0, (i13 - this.E) - button.getMeasuredHeight(), i12, i13 - this.E);
        d9.a(this.K, i10, i11, i12, i13);
        if (this.f9826i.getMeasuredWidth() > 0 && this.f9826i.getMeasuredHeight() > 0) {
            d9.a(this.f9826i, i10, i11, i12, i13);
        }
        View view3 = this.K;
        int left = view3 != null ? view3.getLeft() : 0;
        View view4 = this.K;
        int top = view4 != null ? view4.getTop() : 0;
        int[] iArr = new int[2];
        View view5 = this.K;
        iArr[0] = view5 != null ? view5.getRight() : 0;
        iArr[1] = this.f9826i.getRight();
        int iA = d9.a(iArr);
        int[] iArr2 = new int[2];
        View view6 = this.K;
        iArr2[0] = view6 != null ? view6.getBottom() : 0;
        iArr2[1] = this.f9826i.getBottom();
        int iA2 = d9.a(iArr2);
        this.f9830m.layout(left, top, iA, iA2);
        int measuredHeight = (this.f9841z / 2) + this.f9835r.getMeasuredHeight();
        if (this.f9834q.getVisibility() == 0) {
            measuredHeight += this.f9834q.getMeasuredHeight() + this.f9841z;
        }
        int i15 = this.f9841z;
        int i16 = i12 - i10;
        int measuredWidth = (((i16 - (i15 * 2)) - this.f9834q.getMeasuredWidth()) / 2) + i15;
        int i17 = this.f9841z;
        int measuredWidth2 = (((i16 - (i17 * 2)) - this.f9835r.getMeasuredWidth()) / 2) + i17;
        int iA3 = d9.a(this.f9826i.getBottom(), iA2);
        if (measuredHeight < this.f9833p.getTop() - iA3) {
            int top2 = (((this.f9833p.getTop() - iA3) - measuredHeight) / 2) + iA3;
            d9.c(this.f9834q, top2, measuredWidth);
            d9.c(this.f9835r, d9.a(top2, this.f9834q.getBottom() + this.I), measuredWidth2);
        } else {
            d9.e(this.f9835r, this.f9833p.getTop() - this.f9841z, measuredWidth2);
            this.f9834q.layout(0, 0, 0, 0);
        }
        if (this.f9834q.getTop() > 0) {
            view2 = this.f9834q;
        } else {
            view2 = this.f9835r.getTop() > 0 ? this.f9835r : this.f9833p;
        }
        int top3 = view2.getTop() - this.f9841z;
        d9.c(this.f9831n, this.d.getTop(), this.d.getLeft());
        d9.c(this.f9832o, top3, i10);
        int iMin = Math.min(this.f9832o.getTop(), Math.max(iA2, this.f9826i.getBottom()));
        int i18 = this.f9841z - this.D;
        d9.d(this.f9819a, iMin - i18, i12 - i18);
        this.f9823f.a(((double) (this.f9826i.getBottom() - this.f9832o.getTop())) > ((double) this.f9826i.getMeasuredHeight()) * 0.1d);
        if (this.f9822e.getVisibility() == 0) {
            i13 = this.f9822e.getTop();
        }
        i iVar = this.f9828k;
        int i19 = this.f9841z;
        d9.d(iVar, i13 - i19, i12 - i19);
        k8 k8Var = this.f9827j;
        int i20 = this.f9841z;
        d9.e(k8Var, i13 - i20, i20);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (this.f9822e.getVisibility() == 0) {
            d9.e(this.f9822e, i13 - i11, i10);
        }
        if (i12 - i10 < i13 - i11) {
            b(i10, i11, i12, i13);
        } else {
            a(i10, i11, i12, i13);
        }
        View view = this.K;
        if (view == null) {
            view = this.f9826i;
        }
        int left = view.getLeft();
        View view2 = this.K;
        if (view2 == null) {
            view2 = this.f9826i;
        }
        int top = view2.getTop();
        int[] iArr = new int[2];
        View view3 = this.K;
        iArr[0] = view3 != null ? view3.getRight() : 0;
        iArr[1] = this.f9826i.getRight();
        int iA = d9.a(iArr);
        int[] iArr2 = new int[2];
        View view4 = this.K;
        iArr2[0] = view4 != null ? view4.getBottom() : 0;
        iArr2[1] = this.f9826i.getBottom();
        int iA2 = d9.a(iArr2);
        if (this.f9829l.getVisibility() == 0) {
            d9.a(this.f9829l, left, top, iA, iA2);
        }
        if (this.f9824g.getVisibility() != 0) {
            return;
        }
        if (this.f9825h.getVisibility() != 0) {
            d9.a(this.f9824g, left, top, iA, iA2);
            return;
        }
        int measuredWidth = (((iA - left) - (this.f9825h.getMeasuredWidth() + (this.f9824g.getMeasuredWidth() + this.f9841z))) / 2) + left;
        int measuredHeight = (((iA2 - top) - this.f9824g.getMeasuredHeight()) / 2) + top;
        d9.c(this.f9824g, measuredHeight, measuredWidth);
        d9.c(this.f9825h, measuredHeight, this.f9824g.getRight() + this.f9841z);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0079  */
    /* JADX WARN: Code duplicated, block: B:17:0x007d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0088  */
    /* JADX WARN: Code duplicated, block: B:22:0x0097  */
    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int i15 = this.L;
        if (i15 > 0 && (i14 = this.M) > 0) {
            float f10 = i15;
            float f11 = i14;
            float f12 = f10 / f11;
            float f13 = size;
            float f14 = f13 / f10;
            float f15 = size2;
            if (Math.min(f14, f15 / f11) != f14 || f12 <= 0.0f) {
                i12 = (int) (f15 * f12);
            } else {
                i13 = (int) (f13 / f12);
                i12 = size;
            }
            d9.a(this.K, i12, i13, Integer.MIN_VALUE);
            d9.a(this.f9826i, i12, i13, Integer.MIN_VALUE);
            d9.a(this.f9830m, i12, i13, 1073741824);
            k8 k8Var = this.f9827j;
            int i16 = this.F;
            d9.a(k8Var, i16, i16, Integer.MIN_VALUE);
            b2 b2Var = this.f9819a;
            int i17 = (this.D * 2) + this.C;
            d9.a(b2Var, i17, i17, 1073741824);
            b2 b2Var2 = this.f9821c;
            int i18 = (this.D * 2) + this.C;
            d9.a(b2Var2, i18, i18, 1073741824);
            j9 j9Var = this.t;
            int i19 = this.C;
            d9.a(j9Var, i19, i19, 1073741824);
            i iVar = this.f9828k;
            int i20 = (this.D * 2) + this.C;
            d9.a(iVar, i20, i20, 1073741824);
            if (size < size2) {
                b(size, size2);
            } else {
                a(size, size2);
            }
            if (this.f9824g.getVisibility() == 0) {
                m1 m1Var = this.f9824g;
                int i21 = this.A;
                d9.a(m1Var, i21, i21, 1073741824);
                if (this.f9825h.getVisibility() == 0) {
                    this.f9825h.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.f9824g.getMeasuredHeight(), 1073741824));
                }
            }
            ProgressBar progressBar = this.f9829l;
            int i22 = this.A;
            d9.a(progressBar, i22, i22, 1073741824);
            d9.a(this.f9822e, size, this.B, 1073741824);
            setMeasuredDimension(size, size2);
        }
        i12 = size;
        i13 = size2;
        d9.a(this.K, i12, i13, Integer.MIN_VALUE);
        d9.a(this.f9826i, i12, i13, Integer.MIN_VALUE);
        d9.a(this.f9830m, i12, i13, 1073741824);
        k8 k8Var2 = this.f9827j;
        int i110 = this.F;
        d9.a(k8Var2, i110, i110, Integer.MIN_VALUE);
        b2 b2Var3 = this.f9819a;
        int i111 = (this.D * 2) + this.C;
        d9.a(b2Var3, i111, i111, 1073741824);
        b2 b2Var4 = this.f9821c;
        int i112 = (this.D * 2) + this.C;
        d9.a(b2Var4, i112, i112, 1073741824);
        j9 j9Var2 = this.t;
        int i113 = this.C;
        d9.a(j9Var2, i113, i113, 1073741824);
        i iVar2 = this.f9828k;
        int i23 = (this.D * 2) + this.C;
        d9.a(iVar2, i23, i23, 1073741824);
        if (size < size2) {
            b(size, size2);
        } else {
            a(size, size2);
        }
        if (this.f9824g.getVisibility() == 0) {
            m1 m1Var2 = this.f9824g;
            int i24 = this.A;
            d9.a(m1Var2, i24, i24, 1073741824);
            if (this.f9825h.getVisibility() == 0) {
                this.f9825h.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.f9824g.getMeasuredHeight(), 1073741824));
            }
        }
        ProgressBar progressBar2 = this.f9829l;
        int i25 = this.A;
        d9.a(progressBar2, i25, i25, 1073741824);
        d9.a(this.f9822e, size, this.B, 1073741824);
        setMeasuredDimension(size, size2);
    }

    @Override // com.my.target.s7, com.my.target.r7
    public void setBanner(j3 j3Var) {
        b2 b2Var;
        String str;
        ImageData image;
        Bitmap bitmap;
        super.setBanner(j3Var);
        k4<VideoData> videoBanner = j3Var.getVideoBanner();
        if (videoBanner == null) {
            return;
        }
        this.f9822e.setVisibility(0);
        this.f9819a.setVisibility(0);
        this.f9819a.setOnClickListener(this);
        if (videoBanner.isAutoMute()) {
            this.f9819a.a(this.f9838v, false);
            b2Var = this.f9819a;
            str = "sound_off";
        } else {
            this.f9819a.a(this.f9837u, false);
            b2Var = this.f9819a;
            str = "sound_on";
        }
        b2Var.setContentDescription(str);
        this.f9824g.setImageBitmap(this.f9839w);
        this.O = 0;
        View view = this.K;
        if (view != null) {
            view.setOnClickListener(this);
        }
        this.f9830m.setOnClickListener(this);
        VideoData videoData = (VideoData) videoBanner.getMediaData();
        ImageData preview = videoBanner.getPreview();
        if (videoData != null) {
            this.L = videoData.getWidth();
            this.M = videoData.getHeight();
        }
        if ((this.L <= 0 || this.M <= 0) && preview != null) {
            this.L = preview.getWidth();
            this.M = preview.getHeight();
        }
        if ((this.L <= 0 || this.M <= 0) && (image = j3Var.getImage()) != null) {
            this.L = image.getWidth();
            int height = image.getHeight();
            this.M = height;
            if ((this.L <= 0 || height <= 0) && (bitmap = image.getBitmap()) != null) {
                this.L = bitmap.getWidth();
                this.M = bitmap.getHeight();
            }
        }
    }
}
