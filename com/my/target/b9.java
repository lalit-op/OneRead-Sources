package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class b9 extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f8829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h0 f8830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8831c;
    public final int d;

    public b9(Context context) {
        super(context);
        d9 d9VarE = d9.e(context);
        TextView textView = new TextView(context);
        this.f8829a = textView;
        h0 h0Var = new h0(context);
        this.f8830b = h0Var;
        h0Var.setLines(1);
        textView.setTextSize(2, 18.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        textView.setTextColor(-1);
        this.f8831c = d9VarE.b(4);
        this.d = d9VarE.b(2);
        d9.b(textView, "title_text");
        d9.b(h0Var, "age_bordering");
        addView(textView);
        addView(h0Var);
    }

    public TextView getLeftText() {
        return this.f8829a;
    }

    public h0 getRightBorderedView() {
        return this.f8830b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = this.f8829a.getMeasuredWidth();
        int measuredHeight = this.f8829a.getMeasuredHeight();
        int measuredWidth2 = this.f8830b.getMeasuredWidth();
        int measuredHeight2 = this.f8830b.getMeasuredHeight();
        int measuredHeight3 = getMeasuredHeight();
        int i14 = (measuredHeight3 - measuredHeight) / 2;
        int i15 = (measuredHeight3 - measuredHeight2) / 2;
        int i16 = this.f8831c + measuredWidth;
        this.f8829a.layout(0, i14, measuredWidth, measuredHeight + i14);
        this.f8830b.layout(i16, i15, measuredWidth2 + i16, measuredHeight2 + i15);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        this.f8830b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2 - (this.d * 2), Integer.MIN_VALUE));
        int i12 = size / 2;
        if (this.f8830b.getMeasuredWidth() > i12) {
            this.f8830b.measure(View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2 - (this.d * 2), Integer.MIN_VALUE));
        }
        this.f8829a.measure(View.MeasureSpec.makeMeasureSpec((size - this.f8830b.getMeasuredWidth()) - this.f8831c, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2 - (this.d * 2), Integer.MIN_VALUE));
        setMeasuredDimension(this.f8830b.getMeasuredWidth() + this.f8829a.getMeasuredWidth() + this.f8831c, Math.max(this.f8829a.getMeasuredHeight(), this.f8830b.getMeasuredHeight()));
    }
}
