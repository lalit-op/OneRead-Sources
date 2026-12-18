package com.my.target;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class c7 extends RecyclerView implements d7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f8895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b7.c f8896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b7 f8897c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g7.a f8898e;

    public class b implements b7.c {
        public b() {
        }

        @Override // com.my.target.b7.c
        public void onCardRender(int i10) {
            if (c7.this.f8898e != null) {
                c7.this.f8898e.a(i10, c7.this.getContext());
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            View viewFindContainingItemView;
            int position;
            if (c7.this.d || !c7.this.isClickable() || (viewFindContainingItemView = c7.this.f8895a.findContainingItemView(view)) == null || c7.this.f8898e == null || (position = c7.this.f8895a.getPosition(viewFindContainingItemView)) < 0) {
                return;
            }
            c7.this.f8898e.a(viewFindContainingItemView, position);
        }
    }

    public static class c extends LinearLayoutManager {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public n0.a f8900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8901b;

        public c(Context context) {
            super(context, 0, false);
        }

        public void a(int i10) {
            this.f8901b = i10;
        }

        public void a(n0.a aVar) {
            this.f8900a = aVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void measureChildWithMargins(View view, int i10, int i11) {
            int i12;
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            int width = getWidth();
            if (getHeight() <= 0 || width <= 0) {
                return;
            }
            if (getItemViewType(view) != 1) {
                if (getItemViewType(view) == 2) {
                    ((ViewGroup.MarginLayoutParams) pVar).leftMargin = this.f8901b;
                } else {
                    i12 = this.f8901b;
                    ((ViewGroup.MarginLayoutParams) pVar).leftMargin = i12;
                }
                super.measureChildWithMargins(view, i10, i11);
            }
            i12 = this.f8901b;
            ((ViewGroup.MarginLayoutParams) pVar).rightMargin = i12;
            super.measureChildWithMargins(view, i10, i11);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
        public void onLayoutCompleted(RecyclerView.a0 a0Var) {
            super.onLayoutCompleted(a0Var);
            n0.a aVar = this.f8900a;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    public c7(Context context) {
        this(context, null);
    }

    public c7(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public c7(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f8896b = new b();
        c cVar = new c(context);
        this.f8895a = cVar;
        cVar.a(d9.a(4, context));
        this.f8897c = new b7(getContext());
        setHasFixedSize(true);
    }

    private void setCardLayoutManager(c cVar) {
        cVar.a(new a5.d(this, 8));
        super.setLayoutManager(cVar);
    }

    public final void a() {
        g7.a aVar = this.f8898e;
        if (aVar != null) {
            aVar.a(getVisibleCardNumbers(), getContext());
        }
    }

    @Override // com.my.target.g7
    public void dispose() {
        this.f8897c.a();
    }

    @Override // com.my.target.g7
    public Parcelable getState() {
        return this.f8895a.onSaveInstanceState();
    }

    @Override // com.my.target.d7
    public View getView() {
        return this;
    }

    @Override // com.my.target.g7
    public int[] getVisibleCardNumbers() {
        int iFindFirstVisibleItemPosition = this.f8895a.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.f8895a.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition < 0 || iFindLastVisibleItemPosition < 0) {
            return new int[0];
        }
        if (n9.a(this.f8895a.findViewByPosition(iFindFirstVisibleItemPosition)) < 50.0d) {
            iFindFirstVisibleItemPosition++;
        }
        if (n9.a(this.f8895a.findViewByPosition(iFindLastVisibleItemPosition)) < 50.0d) {
            iFindLastVisibleItemPosition--;
        }
        if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return new int[0];
        }
        if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
            return new int[]{iFindFirstVisibleItemPosition};
        }
        int i10 = (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 1;
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = iFindFirstVisibleItemPosition;
            iFindFirstVisibleItemPosition++;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i10) {
        super.onScrollStateChanged(i10);
        boolean z10 = i10 != 0;
        this.d = z10;
        if (z10) {
            return;
        }
        a();
    }

    @Override // com.my.target.g7
    public void restoreState(Parcelable parcelable) {
        this.f8895a.onRestoreInstanceState(parcelable);
    }

    @Override // com.my.target.g7
    public void setPromoCardSliderListener(g7.a aVar) {
        this.f8898e = aVar;
    }

    @Override // com.my.target.d7
    public void setupCards(List<p5> list) {
        this.f8897c.a(list);
        if (isClickable()) {
            this.f8897c.a(this.f8896b);
        }
        setCardLayoutManager(this.f8895a);
        swapAdapter(this.f8897c, true);
    }
}
