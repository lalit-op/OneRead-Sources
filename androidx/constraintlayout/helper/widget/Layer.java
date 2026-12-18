package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import wc.a;

/* JADX INFO: loaded from: classes.dex */
public class Layer extends ConstraintHelper {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2977i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f2978j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ConstraintLayout f2979k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f2980l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f2981m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f2982n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f2983o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f2984p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f2985q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f2986r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f2987s;
    public final boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public View[] f2988u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f2989v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f2990w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f2991y;

    public Layer(Context context) {
        super(context);
        this.f2976h = Float.NaN;
        this.f2977i = Float.NaN;
        this.f2978j = Float.NaN;
        this.f2980l = 1.0f;
        this.f2981m = 1.0f;
        this.f2982n = Float.NaN;
        this.f2983o = Float.NaN;
        this.f2984p = Float.NaN;
        this.f2985q = Float.NaN;
        this.f2986r = Float.NaN;
        this.f2987s = Float.NaN;
        this.t = true;
        this.f2988u = null;
        this.f2989v = 0.0f;
        this.f2990w = 0.0f;
    }

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2976h = Float.NaN;
        this.f2977i = Float.NaN;
        this.f2978j = Float.NaN;
        this.f2980l = 1.0f;
        this.f2981m = 1.0f;
        this.f2982n = Float.NaN;
        this.f2983o = Float.NaN;
        this.f2984p = Float.NaN;
        this.f2985q = Float.NaN;
        this.f2986r = Float.NaN;
        this.f2987s = Float.NaN;
        this.t = true;
        this.f2988u = null;
        this.f2989v = 0.0f;
        this.f2990w = 0.0f;
    }

    public Layer(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2976h = Float.NaN;
        this.f2977i = Float.NaN;
        this.f2978j = Float.NaN;
        this.f2980l = 1.0f;
        this.f2981m = 1.0f;
        this.f2982n = Float.NaN;
        this.f2983o = Float.NaN;
        this.f2984p = Float.NaN;
        this.f2985q = Float.NaN;
        this.f2986r = Float.NaN;
        this.f2987s = Float.NaN;
        this.t = true;
        this.f2988u = null;
        this.f2989v = 0.0f;
        this.f2990w = 0.0f;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void k(AttributeSet attributeSet) {
        super.k(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, a.f18506c);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 6) {
                    this.x = true;
                } else if (index == 13) {
                    this.f2991y = true;
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void n() {
        r();
        this.f2982n = Float.NaN;
        this.f2983o = Float.NaN;
        ConstraintWidget constraintWidget = ((ConstraintLayout.b) getLayoutParams()).f3407l0;
        constraintWidget.B(0);
        constraintWidget.y(0);
        q();
        layout(((int) this.f2986r) - getPaddingLeft(), ((int) this.f2987s) - getPaddingTop(), getPaddingRight() + ((int) this.f2984p), getPaddingBottom() + ((int) this.f2985q));
        if (Float.isNaN(this.f2978j)) {
            return;
        }
        s();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void o(ConstraintLayout constraintLayout) {
        this.f2979k = constraintLayout;
        float rotation = getRotation();
        if (rotation == 0.0f && Float.isNaN(this.f2978j)) {
            return;
        }
        this.f2978j = rotation;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f2979k = (ConstraintLayout) getParent();
        if (this.x || this.f2991y) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i10 = 0; i10 < this.f3365b; i10++) {
                View viewB = this.f2979k.b(this.f3364a[i10]);
                if (viewB != null) {
                    if (this.x) {
                        viewB.setVisibility(visibility);
                    }
                    if (this.f2991y && elevation > 0.0f) {
                        viewB.setTranslationZ(viewB.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    public final void q() {
        if (this.f2979k == null) {
            return;
        }
        if (this.t || Float.isNaN(this.f2982n) || Float.isNaN(this.f2983o)) {
            if (!Float.isNaN(this.f2976h) && !Float.isNaN(this.f2977i)) {
                this.f2983o = this.f2977i;
                this.f2982n = this.f2976h;
                return;
            }
            View[] viewArrJ = j(this.f2979k);
            int left = viewArrJ[0].getLeft();
            int top = viewArrJ[0].getTop();
            int right = viewArrJ[0].getRight();
            int bottom = viewArrJ[0].getBottom();
            for (int i10 = 0; i10 < this.f3365b; i10++) {
                View view = viewArrJ[i10];
                left = Math.min(left, view.getLeft());
                top = Math.min(top, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.f2984p = right;
            this.f2985q = bottom;
            this.f2986r = left;
            this.f2987s = top;
            this.f2982n = Float.isNaN(this.f2976h) ? (left + right) / 2 : this.f2976h;
            this.f2983o = Float.isNaN(this.f2977i) ? (top + bottom) / 2 : this.f2977i;
        }
    }

    public final void r() {
        int i10;
        if (this.f2979k == null || (i10 = this.f3365b) == 0) {
            return;
        }
        View[] viewArr = this.f2988u;
        if (viewArr == null || viewArr.length != i10) {
            this.f2988u = new View[i10];
        }
        for (int i11 = 0; i11 < this.f3365b; i11++) {
            this.f2988u[i11] = this.f2979k.b(this.f3364a[i11]);
        }
    }

    public final void s() {
        if (this.f2979k == null) {
            return;
        }
        if (this.f2988u == null) {
            r();
        }
        q();
        double radians = Math.toRadians(this.f2978j);
        float fSin = (float) Math.sin(radians);
        float fCos = (float) Math.cos(radians);
        float f10 = this.f2980l;
        float f11 = f10 * fCos;
        float f12 = this.f2981m;
        float f13 = (-f12) * fSin;
        float f14 = f10 * fSin;
        float f15 = f12 * fCos;
        for (int i10 = 0; i10 < this.f3365b; i10++) {
            View view = this.f2988u[i10];
            int right = (view.getRight() + view.getLeft()) / 2;
            int bottom = (view.getBottom() + view.getTop()) / 2;
            float f16 = right - this.f2982n;
            float f17 = bottom - this.f2983o;
            float f18 = (((f13 * f17) + (f11 * f16)) - f16) + this.f2989v;
            float f19 = (((f15 * f17) + (f16 * f14)) - f17) + this.f2990w;
            view.setTranslationX(f18);
            view.setTranslationY(f19);
            view.setScaleY(this.f2981m);
            view.setScaleX(this.f2980l);
            view.setRotation(this.f2978j);
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        g();
    }

    @Override // android.view.View
    public void setPivotX(float f10) {
        this.f2976h = f10;
        s();
    }

    @Override // android.view.View
    public void setPivotY(float f10) {
        this.f2977i = f10;
        s();
    }

    @Override // android.view.View
    public void setRotation(float f10) {
        this.f2978j = f10;
        s();
    }

    @Override // android.view.View
    public void setScaleX(float f10) {
        this.f2980l = f10;
        s();
    }

    @Override // android.view.View
    public void setScaleY(float f10) {
        this.f2981m = f10;
        s();
    }

    @Override // android.view.View
    public void setTranslationX(float f10) {
        this.f2989v = f10;
        s();
    }

    @Override // android.view.View
    public void setTranslationY(float f10) {
        this.f2990w = f10;
        s();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        g();
    }
}
