package com.my.target;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class q0 extends LinearLayoutManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f9668c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9671g;

    public interface a {
        void a();
    }

    public q0(Context context) {
        super(context, 0, false);
        this.f9666a = d9.e(context).b(4);
    }

    public void a(int i10) {
        this.f9667b = i10;
    }

    public void a(a aVar) {
        this.f9668c = aVar;
    }

    public boolean a(View view) {
        int iFindFirstCompletelyVisibleItemPosition = findFirstCompletelyVisibleItemPosition();
        int position = getPosition(view);
        return iFindFirstCompletelyVisibleItemPosition <= position && position <= findLastCompletelyVisibleItemPosition();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void measureChildWithMargins(View view, int i10, int i11) {
        int height = getHeight();
        int width = getWidth();
        if (height != this.f9671g || width != this.f9670f || this.d <= 0 || this.f9669e <= 0) {
            view.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getHeight(), Integer.MIN_VALUE));
            float width2 = getWidth() / view.getMeasuredWidth();
            this.d = width2 > 1.0f ? (int) (((double) width) / (Math.floor(width2) + 0.5d)) : (int) (width / 1.5f);
            this.f9669e = height;
            this.f9670f = width;
            this.f9671g = height;
        }
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        if (view != getChildAt(0)) {
            ((ViewGroup.MarginLayoutParams) pVar).leftMargin = d9.a(this.f9667b / 2, view.getContext());
        }
        if (view != getChildAt(getChildCount())) {
            ((ViewGroup.MarginLayoutParams) pVar).rightMargin = d9.a(this.f9667b / 2, view.getContext());
        }
        int childMeasureSpec = RecyclerView.o.getChildMeasureSpec(width, getWidthMode(), 0, this.d, canScrollHorizontally());
        int heightMode = getHeightMode();
        int i12 = this.f9666a;
        view.measure(childMeasureSpec, RecyclerView.o.getChildMeasureSpec(height, heightMode, i12, height - (i12 * 2), canScrollVertically()));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void onLayoutCompleted(RecyclerView.a0 a0Var) {
        super.onLayoutCompleted(a0Var);
        a aVar = this.f9668c;
        if (aVar != null) {
            aVar.a();
        }
    }
}
