package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class r extends t {
    public r(RecyclerView.o oVar) {
        super(oVar);
    }

    @Override // androidx.recyclerview.widget.t
    public final int b(View view) {
        return this.f4146a.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).rightMargin;
    }

    @Override // androidx.recyclerview.widget.t
    public final int c(View view) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return this.f4146a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
    }

    @Override // androidx.recyclerview.widget.t
    public final int d(View view) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return this.f4146a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.t
    public final int e(View view) {
        return this.f4146a.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).leftMargin;
    }

    @Override // androidx.recyclerview.widget.t
    public final int f() {
        return this.f4146a.getWidth();
    }

    @Override // androidx.recyclerview.widget.t
    public final int g() {
        RecyclerView.o oVar = this.f4146a;
        return oVar.getWidth() - oVar.getPaddingRight();
    }

    @Override // androidx.recyclerview.widget.t
    public final int h() {
        return this.f4146a.getPaddingRight();
    }

    @Override // androidx.recyclerview.widget.t
    public final int i() {
        return this.f4146a.getWidthMode();
    }

    @Override // androidx.recyclerview.widget.t
    public final int j() {
        return this.f4146a.getHeightMode();
    }

    @Override // androidx.recyclerview.widget.t
    public final int k() {
        return this.f4146a.getPaddingLeft();
    }

    @Override // androidx.recyclerview.widget.t
    public final int l() {
        RecyclerView.o oVar = this.f4146a;
        return (oVar.getWidth() - oVar.getPaddingLeft()) - oVar.getPaddingRight();
    }

    @Override // androidx.recyclerview.widget.t
    public final int n(View view) {
        RecyclerView.o oVar = this.f4146a;
        Rect rect = this.f4148c;
        oVar.getTransformedBoundingBox(view, true, rect);
        return rect.right;
    }

    @Override // androidx.recyclerview.widget.t
    public final int o(View view) {
        RecyclerView.o oVar = this.f4146a;
        Rect rect = this.f4148c;
        oVar.getTransformedBoundingBox(view, true, rect);
        return rect.left;
    }

    @Override // androidx.recyclerview.widget.t
    public final void p(int i10) {
        this.f4146a.offsetChildrenHorizontal(i10);
    }
}
