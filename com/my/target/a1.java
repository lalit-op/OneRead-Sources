package com.my.target;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class a1 extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f8750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8752c;

    public a1(Context context) {
        this(context, null);
    }

    public a1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a1(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        i iVar = new i(context);
        this.f8750a = iVar;
        int iA = d9.a(2, context);
        iVar.setPadding(iA, iA, iA, iA);
        iVar.setFixedHeight(d9.a(17, context));
        addView(iVar);
    }

    public void a(int i10, int i11) {
        this.f8751b = i10;
        this.f8752c = i11;
    }

    public i getAdChoicesView() {
        return this.f8750a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int i12 = this.f8751b;
        if (i12 > 0 && this.f8752c > 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
            i11 = View.MeasureSpec.makeMeasureSpec(this.f8752c, 1073741824);
        }
        super.onMeasure(i10, i11);
    }
}
