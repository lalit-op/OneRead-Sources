package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class u7 extends s7 {
    public u7(View view, View view2, r7.a aVar, View view3, c8 c8Var, Context context) {
        super(view, view2, aVar, view3, c8Var, context);
    }

    public final void a(int i10, int i11) {
        this.f9834q.setVisibility(8);
        this.f9835r.setVisibility(8);
        this.f9831n.setVisibility(8);
        this.d.setVisibility(0);
        if (a(i10)) {
            this.f9836s.setVisibility(0);
            d9.a(this.f9836s, i10, i11, Integer.MIN_VALUE);
            this.f9832o.setVisibility(8);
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
            this.f9823f.a(true);
            d9.d(this.f9828k, this.d.getTop() - this.f9841z, i12 - this.H);
            return;
        }
        k8 k8Var2 = this.f9826i;
        d9.a(k8Var2, i10, i11, k8Var2.getMeasuredWidth() + i10, i13);
        int i16 = this.H;
        int right = this.f9826i.getRight() + this.H;
        int iA = d9.a(this.f9827j.getMeasuredHeight(), this.f9836s.getMeasuredHeight());
        int i17 = this.D;
        d9.a(i16, right, iA + i17, i17, this.f9827j, this.f9836s);
        View view2 = this.K;
        d9.a(view2, i10, i11, (view2 != null ? view2.getMeasuredWidth() : 0) + i10, i13);
        this.d.layout(this.f9826i.getRight(), i11, i12, i13);
        this.f9831n.layout(0, 0, 0, 0);
        this.f9823f.a(false);
        if (this.f9821c.getVisibility() == 0) {
            left = (this.f9821c.getLeft() - this.f9841z) + this.D;
        } else {
            left = this.t.getVisibility() == 0 ? this.t.getLeft() - this.f9841z : i12 - this.H;
        }
        d9.b(this.f9828k, this.H, left);
        d9.b(this.f9828k, this.H, left);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0077  */
    public final void b(int i10, int i11) {
        this.d.setVisibility(0);
        this.f9831n.setVisibility(0);
        this.f9832o.setVisibility(0);
        this.f9836s.setVisibility(8);
        d9.a(this.d, i10 - this.C, i11, Integer.MIN_VALUE);
        d9.a(this.f9831n, i10, this.d.getMeasuredHeight(), 1073741824);
        if (((double) this.f9826i.getMeasuredHeight()) * 1.6d > i11) {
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
        j9 j9Var = this.t;
        int i16 = this.C;
        d9.a(j9Var, i16, i16, 1073741824);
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
        d9.a(this.f9826i, i10, i11, i12, i13);
        int measuredHeight = (this.f9841z / 2) + this.f9835r.getMeasuredHeight();
        if (this.f9834q.getVisibility() == 0) {
            measuredHeight += this.f9834q.getMeasuredHeight() + this.f9841z;
        }
        int i15 = this.f9841z;
        int i16 = i12 - i10;
        int measuredWidth = (((i16 - (i15 * 2)) - this.f9834q.getMeasuredWidth()) / 2) + i15;
        int i17 = this.f9841z;
        int measuredWidth2 = (((i16 - (i17 * 2)) - this.f9835r.getMeasuredWidth()) / 2) + i17;
        int bottom = this.f9826i.getBottom();
        if (measuredHeight < this.f9833p.getTop() - bottom) {
            int top = (((this.f9833p.getTop() - bottom) - measuredHeight) / 2) + bottom;
            d9.c(this.f9834q, top, measuredWidth);
            d9.c(this.f9835r, d9.a(top, this.f9834q.getBottom() + this.I), measuredWidth2);
        } else {
            d9.e(this.f9835r, this.f9833p.getTop() - this.f9841z, measuredWidth2);
            this.f9834q.layout(0, 0, 0, 0);
        }
        if (this.f9834q.getTop() > 0) {
            view2 = this.f9834q;
        } else {
            view2 = this.f9835r.getTop() > 0 ? this.f9835r : this.f9833p;
        }
        int top2 = view2.getTop() - this.f9841z;
        d9.c(this.f9831n, this.d.getTop(), this.d.getLeft());
        d9.c(this.f9832o, top2, i10);
        this.f9823f.a(((double) (this.f9826i.getBottom() - this.f9832o.getTop())) > ((double) this.f9826i.getMeasuredHeight()) * 0.1d);
        i iVar = this.f9828k;
        int i18 = this.f9841z;
        d9.d(iVar, i13 - i18, i12 - i18);
        k8 k8Var = this.f9827j;
        int i19 = this.f9841z;
        d9.e(k8Var, i13 - i19, i19);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (i12 - i10 < i13 - i11) {
            b(i10, i11, i12, i13);
        } else {
            a(i10, i11, i12, i13);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0063  */
    /* JADX WARN: Code duplicated, block: B:17:0x0067  */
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
            d9.a(this.f9826i, i12, i13, Integer.MIN_VALUE);
            k8 k8Var = this.f9827j;
            int i16 = this.F;
            d9.a(k8Var, i16, i16, Integer.MIN_VALUE);
            b2 b2Var = this.f9821c;
            int i17 = (this.D * 2) + this.C;
            d9.a(b2Var, i17, i17, 1073741824);
            j9 j9Var = this.t;
            int i18 = this.C;
            d9.a(j9Var, i18, i18, 1073741824);
            i iVar = this.f9828k;
            int i19 = (this.D * 2) + this.C;
            d9.a(iVar, i19, i19, 1073741824);
            if (size < size2) {
                b(size, size2);
            } else {
                a(size, size2);
            }
            setMeasuredDimension(size, size2);
        }
        i12 = size;
        i13 = size2;
        d9.a(this.f9826i, i12, i13, Integer.MIN_VALUE);
        k8 k8Var2 = this.f9827j;
        int i110 = this.F;
        d9.a(k8Var2, i110, i110, Integer.MIN_VALUE);
        b2 b2Var2 = this.f9821c;
        int i111 = (this.D * 2) + this.C;
        d9.a(b2Var2, i111, i111, 1073741824);
        j9 j9Var2 = this.t;
        int i112 = this.C;
        d9.a(j9Var2, i112, i112, 1073741824);
        i iVar2 = this.f9828k;
        int i113 = (this.D * 2) + this.C;
        d9.a(iVar2, i113, i113, 1073741824);
        if (size < size2) {
            b(size, size2);
        } else {
            a(size, size2);
        }
        setMeasuredDimension(size, size2);
    }

    @Override // com.my.target.s7, com.my.target.r7
    public void setBanner(j3 j3Var) {
        super.setBanner(j3Var);
        View view = this.K;
        if (view != null) {
            view.setVisibility(8);
        }
        this.f9830m.setVisibility(8);
    }
}
