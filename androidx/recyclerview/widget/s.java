package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class s extends t {
    public s(RecyclerView.o oVar) {
        super(oVar);
    }

    @Override // androidx.recyclerview.widget.t
    public final int b(View view) {
        return this.f4146a.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.t
    public final int c(View view) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return this.f4146a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.t
    public final int d(View view) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return this.f4146a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
    }

    @Override // androidx.recyclerview.widget.t
    public final int e(View view) {
        return this.f4146a.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).topMargin;
    }

    @Override // androidx.recyclerview.widget.t
    public final int f() {
        return this.f4146a.getHeight();
    }

    @Override // androidx.recyclerview.widget.t
    public final int g() {
        RecyclerView.o oVar = this.f4146a;
        return oVar.getHeight() - oVar.getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.t
    public final int h() {
        return this.f4146a.getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.t
    public final int i() {
        return this.f4146a.getHeightMode();
    }

    @Override // androidx.recyclerview.widget.t
    public final int j() {
        return this.f4146a.getWidthMode();
    }

    @Override // androidx.recyclerview.widget.t
    public final int k() {
        return this.f4146a.getPaddingTop();
    }

    @Override // androidx.recyclerview.widget.t
    public final int l() {
        RecyclerView.o oVar = this.f4146a;
        return (oVar.getHeight() - oVar.getPaddingTop()) - oVar.getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.t
    public final int n(View view) {
        RecyclerView.o oVar = this.f4146a;
        Rect rect = this.f4148c;
        oVar.getTransformedBoundingBox(view, true, rect);
        return rect.bottom;
    }

    @Override // androidx.recyclerview.widget.t
    public final int o(View view) {
        RecyclerView.o oVar = this.f4146a;
        Rect rect = this.f4148c;
        oVar.getTransformedBoundingBox(view, true, rect);
        return rect.top;
    }

    @Override // androidx.recyclerview.widget.t
    public final void p(int i10) {
        this.f4146a.offsetChildrenVertical(i10);
    }
}
