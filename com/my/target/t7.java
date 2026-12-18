package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class t7 extends s7 {
    public final int P;

    public t7(boolean z10, View view, View view2, r7.a aVar, View view3, c8 c8Var, Context context) {
        super(view, view2, aVar, view3, c8Var, context);
        this.P = z10 ? 0 : 1;
    }

    public final void a(int i10, int i11) {
        this.f9834q.setVisibility(8);
        this.f9835r.setVisibility(8);
        this.f9831n.setVisibility(8);
        this.d.setVisibility(0);
        this.f9832o.setVisibility(0);
        d9.a(this.d, i10, i11, Integer.MIN_VALUE);
        d9.a(this.f9832o, this.d.getMeasuredWidth(), this.d.getMeasuredHeight(), 1073741824);
    }

    public final void a(int i10, int i11, int i12, int i13) {
        View view;
        int i14;
        if (this.f9821c.getVisibility() == 0) {
            view = this.f9821c;
            i14 = this.H - this.D;
        } else {
            view = this.t;
            i14 = this.H;
        }
        d9.b(view, i11 + i14, (i12 - i10) - i14);
        d9.e(this.d, i13, i10);
        d9.e(this.K, this.d.getTop(), 0);
        this.f9831n.layout(0, 0, 0, 0);
        View view2 = this.f9832o;
        View view3 = this.K;
        if (view3 != null) {
            i13 = view3.getBottom();
        }
        d9.c(view2, i13, 0);
        d9.d(this.f9828k, this.d.getTop() - this.f9841z, i12 - this.H);
    }

    public final void b(int i10, int i11) {
        this.d.setVisibility(0);
        this.f9831n.setVisibility(0);
        d9.a(this.d, i10 - this.C, i11, Integer.MIN_VALUE);
        d9.a(this.f9831n, i10, this.d.getMeasuredHeight(), 1073741824);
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
        if (this.P != 0) {
            this.f9832o.setVisibility(8);
            return;
        }
        int i12 = this.f9841z;
        int i13 = i12 * 2;
        this.f9833p.measure(View.MeasureSpec.makeMeasureSpec(((i10 - (i12 * 4)) - this.f9828k.getMeasuredWidth()) - this.f9827j.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.G, 1073741824));
        int i14 = i10 - i13;
        int i15 = i11 - i13;
        d9.a(this.f9834q, i14, i15, Integer.MIN_VALUE);
        d9.a(this.f9835r, i14, i15, Integer.MIN_VALUE);
        this.f9832o.setVisibility(0);
        d9.a(this.f9832o, i10, i11, 1073741824);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x009e  */
    public final void b(int i10, int i11, int i12, int i13) {
        View view;
        int i14;
        int bottom;
        if (this.f9821c.getVisibility() == 0) {
            view = this.f9821c;
            i14 = this.f9841z - this.D;
        } else {
            view = this.t;
            i14 = this.f9841z;
        }
        d9.b(view, i11 + i14, (i12 - i10) - i14);
        d9.c(this.d, i11, i10);
        int measuredHeight = (i13 - this.f9827j.getMeasuredHeight()) - this.f9841z;
        Button button = this.f9833p;
        d9.a(button, 0, measuredHeight - button.getMeasuredHeight(), i12, measuredHeight);
        if (this.P == 1) {
            d9.a(this.K, i10, this.d.getBottom(), i12, i13);
        }
        int top = this.f9833p.getTop() - this.f9841z;
        TextView textView = this.f9835r;
        d9.a(textView, 0, top - textView.getMeasuredHeight(), i12, top);
        int top2 = (this.f9835r.getVisibility() == 0 ? this.f9835r.getTop() : top + this.f9835r.getMeasuredHeight()) - this.f9841z;
        TextView textView2 = this.f9834q;
        d9.a(textView2, 0, top2 - textView2.getMeasuredHeight(), i12, top2);
        if (this.P == 0) {
            d9.a(this.K, i10, this.d.getBottom(), i12, this.f9835r.getTop());
            View view2 = this.K;
            if (view2 != null) {
                bottom = view2.getBottom();
            } else {
                bottom = i13;
            }
        } else {
            bottom = i13;
        }
        d9.c(this.f9831n, this.d.getTop(), this.d.getLeft());
        d9.c(this.f9832o, bottom, i10);
        i iVar = this.f9828k;
        int i15 = this.f9841z;
        d9.d(iVar, i13 - i15, i12 - i15);
        k8 k8Var = this.f9827j;
        int i16 = this.H;
        d9.e(k8Var, i13 - i16, i16);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (i12 - i10 < i13 - i11) {
            b(i10, i11, i12, i13);
        } else {
            a(i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        View view;
        int measuredHeight;
        int i12;
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (size < size2) {
            b(size, size2);
            int i13 = this.P;
            if (i13 == 1) {
                view = this.K;
                measuredHeight = size2 - this.f9831n.getMeasuredHeight();
                i12 = this.f9841z * 2;
            } else if (i13 == 0) {
                view = this.K;
                measuredHeight = (((size2 - this.d.getMeasuredHeight()) - this.f9834q.getMeasuredHeight()) - this.f9833p.getMeasuredHeight()) - this.f9835r.getMeasuredHeight();
                i12 = this.f9841z * 8;
            }
            d9.a(view, size, measuredHeight - i12, Integer.MIN_VALUE);
        } else {
            a(size, size2);
            d9.a(this.K, size, (size2 - this.d.getMeasuredHeight()) - (this.f9841z * 2), 1073741824);
        }
        j9 j9Var = this.t;
        int i14 = this.C;
        d9.a(j9Var, i14, i14, 1073741824);
        b2 b2Var = this.f9821c;
        int i15 = (this.D * 2) + this.C;
        d9.a(b2Var, i15, i15, 1073741824);
        i iVar = this.f9828k;
        int i16 = (this.D * 2) + this.C;
        d9.a(iVar, i16, i16, 1073741824);
        setMeasuredDimension(size, size2);
    }

    @Override // com.my.target.s7, com.my.target.r7
    public void setBanner(j3 j3Var) {
        super.setBanner(j3Var);
        this.f9823f.a(true);
        View view = this.K;
        if (view != null) {
            view.setVisibility(0);
        }
    }
}
