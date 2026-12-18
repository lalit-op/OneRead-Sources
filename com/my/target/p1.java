package com.my.target;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;

/* JADX INFO: loaded from: classes2.dex */
public class p1 extends androidx.recyclerview.widget.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9588b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.recyclerview.widget.t f9592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.recyclerview.widget.t f9593h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecyclerView f9594i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9589c = false;
    public float d = 60.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9590e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9591f = -1.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DecelerateInterpolator f9587a = new DecelerateInterpolator(1.7f);

    public class a extends androidx.recyclerview.widget.o {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.o
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return p1.this.d / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.o
        public int calculateTimeForDeceleration(int i10) {
            return (int) Math.ceil(((double) calculateTimeForScrolling(i10)) / 0.3d);
        }

        @Override // androidx.recyclerview.widget.o, androidx.recyclerview.widget.RecyclerView.z
        public void onTargetFound(View view, RecyclerView.a0 a0Var, RecyclerView.z.a aVar) {
            if (p1.this.f9594i == null || p1.this.f9594i.getLayoutManager() == null) {
                return;
            }
            p1 p1Var = p1.this;
            int[] iArrCalculateDistanceToFinalSnap = p1Var.calculateDistanceToFinalSnap(p1Var.f9594i.getLayoutManager(), view);
            int i10 = iArrCalculateDistanceToFinalSnap[0];
            int i11 = iArrCalculateDistanceToFinalSnap[1];
            int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i10), Math.abs(i11)));
            if (iCalculateTimeForDeceleration > 0) {
                aVar.b(i10, i11, p1.this.f9587a, iCalculateTimeForDeceleration);
            }
        }
    }

    public p1(int i10) {
        this.f9588b = i10;
    }

    public final int a() {
        int width;
        RecyclerView recyclerView = this.f9594i;
        if (recyclerView == null) {
            return com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        }
        if (this.f9591f == -1.0f) {
            int i10 = this.f9590e;
            return i10 != -1 ? i10 : com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        }
        if (this.f9592g != null) {
            width = recyclerView.getHeight();
        } else {
            if (this.f9593h == null) {
                return com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
            }
            width = recyclerView.getWidth();
        }
        return (int) (width * this.f9591f);
    }

    public final int a(View view, androidx.recyclerview.widget.t tVar) {
        int iB;
        int iG;
        if (this.f9589c) {
            iB = tVar.b(view);
            iG = tVar.g();
        } else {
            int iB2 = tVar.b(view);
            if (iB2 < tVar.f() - ((tVar.f() - tVar.g()) / 2)) {
                return iB2 - tVar.g();
            }
            iB = tVar.b(view);
            iG = tVar.f();
        }
        return iB - iG;
    }

    public final View a(RecyclerView.o oVar, androidx.recyclerview.widget.t tVar, int i10, boolean z10) {
        View view = null;
        if (oVar.getChildCount() != 0 && (oVar instanceof LinearLayoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) oVar;
            if (z10 && a(linearLayoutManager)) {
                return null;
            }
            int iL = oVar.getClipToPadding() ? (tVar.l() / 2) + tVar.k() : tVar.f() / 2;
            boolean z11 = i10 == 8388611;
            int i11 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
            for (int i12 = 0; i12 < linearLayoutManager.getChildCount(); i12++) {
                View childAt = linearLayoutManager.getChildAt(i12);
                int iAbs = z11 ? Math.abs(!this.f9589c ? tVar.e(childAt) : tVar.k() - tVar.e(childAt)) : Math.abs(((tVar.c(childAt) / 2) + tVar.e(childAt)) - iL);
                if (iAbs < i11) {
                    view = childAt;
                    i11 = iAbs;
                }
            }
        }
        return view;
    }

    public final View a(RecyclerView.o oVar, boolean z10) {
        androidx.recyclerview.widget.t verticalHelper;
        androidx.recyclerview.widget.t verticalHelper2;
        int i10 = this.f9588b;
        if (i10 == 17) {
            return a(oVar, getHorizontalHelper(oVar), 17, z10);
        }
        if (i10 != 48) {
            if (i10 == 80) {
                verticalHelper2 = getVerticalHelper(oVar);
            } else if (i10 == 8388611) {
                verticalHelper = getHorizontalHelper(oVar);
            } else {
                if (i10 != 8388613) {
                    return null;
                }
                verticalHelper2 = getHorizontalHelper(oVar);
            }
            return a(oVar, verticalHelper2, 8388613, z10);
        }
        verticalHelper = getVerticalHelper(oVar);
        return a(oVar, verticalHelper, 8388611, z10);
    }

    public void a(int i10) {
        a(i10, Boolean.TRUE);
    }

    public void a(int i10, Boolean bool) {
        if (this.f9588b != i10) {
            this.f9588b = i10;
            a(bool);
        }
    }

    public final void a(Boolean bool) {
        RecyclerView.o layoutManager;
        View viewA;
        RecyclerView recyclerView = this.f9594i;
        if (recyclerView == null || recyclerView.getLayoutManager() == null || (viewA = a((layoutManager = this.f9594i.getLayoutManager()), false)) == null) {
            return;
        }
        int[] iArrCalculateDistanceToFinalSnap = calculateDistanceToFinalSnap(layoutManager, viewA);
        if (bool.booleanValue()) {
            this.f9594i.smoothScrollBy(iArrCalculateDistanceToFinalSnap[0], iArrCalculateDistanceToFinalSnap[1]);
        } else {
            this.f9594i.scrollBy(iArrCalculateDistanceToFinalSnap[0], iArrCalculateDistanceToFinalSnap[1]);
        }
    }

    public final boolean a(LinearLayoutManager linearLayoutManager) {
        if ((!linearLayoutManager.getReverseLayout() && this.f9588b == 8388611) || ((linearLayoutManager.getReverseLayout() && this.f9588b == 8388613) || ((!linearLayoutManager.getReverseLayout() && this.f9588b == 48) || (linearLayoutManager.getReverseLayout() && this.f9588b == 80)))) {
            return linearLayoutManager.findLastCompletelyVisibleItemPosition() == linearLayoutManager.getItemCount() - 1;
        }
        if (this.f9588b == 17) {
            return linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0 || linearLayoutManager.findLastCompletelyVisibleItemPosition() == linearLayoutManager.getItemCount() - 1;
        }
        return linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0;
    }

    @Override // androidx.recyclerview.widget.y
    public void attachToRecyclerView(RecyclerView recyclerView) {
        if (recyclerView != null) {
            recyclerView.setOnFlingListener(null);
            this.f9594i = recyclerView;
        } else {
            this.f9594i = null;
        }
        try {
            super.attachToRecyclerView(recyclerView);
        } catch (Throwable unused) {
        }
    }

    public final int b(View view, androidx.recyclerview.widget.t tVar) {
        boolean z10 = this.f9589c;
        int iE = tVar.e(view);
        return (z10 || iE >= tVar.k() / 2) ? iE - tVar.k() : iE;
    }

    public void b(int i10) {
        RecyclerView recyclerView;
        RecyclerView.z zVarCreateScroller;
        if (i10 == -1 || (recyclerView = this.f9594i) == null || recyclerView.getLayoutManager() == null || (zVarCreateScroller = createScroller(this.f9594i.getLayoutManager())) == null) {
            return;
        }
        zVarCreateScroller.setTargetPosition(i10);
        this.f9594i.getLayoutManager().startSmoothScroll(zVarCreateScroller);
    }

    @Override // androidx.recyclerview.widget.p, androidx.recyclerview.widget.y
    public int[] calculateDistanceToFinalSnap(RecyclerView.o oVar, View view) {
        int i10 = this.f9588b;
        if (i10 == 17) {
            return super.calculateDistanceToFinalSnap(oVar, view);
        }
        int[] iArr = new int[2];
        if (!(oVar instanceof LinearLayoutManager)) {
            return iArr;
        }
        androidx.recyclerview.widget.t horizontalHelper = getHorizontalHelper((LinearLayoutManager) oVar);
        if (i10 == 8388611) {
            iArr[0] = b(view, horizontalHelper);
        } else {
            iArr[0] = a(view, horizontalHelper);
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.y
    public int[] calculateScrollDistance(int i10, int i11) {
        if (this.f9594i == null || ((this.f9592g == null && this.f9593h == null) || (this.f9590e == -1 && this.f9591f == -1.0f))) {
            return super.calculateScrollDistance(i10, i11);
        }
        Scroller scroller = new Scroller(this.f9594i.getContext(), new DecelerateInterpolator());
        int iA = a();
        int i12 = -iA;
        scroller.fling(0, 0, i10, i11, i12, iA, i12, iA);
        return new int[]{scroller.getFinalX(), scroller.getFinalY()};
    }

    @Override // androidx.recyclerview.widget.y
    public RecyclerView.z createScroller(RecyclerView.o oVar) {
        RecyclerView recyclerView;
        if (!(oVar instanceof RecyclerView.z.b) || (recyclerView = this.f9594i) == null) {
            return null;
        }
        return new a(recyclerView.getContext());
    }

    @Override // androidx.recyclerview.widget.p, androidx.recyclerview.widget.y
    public View findSnapView(RecyclerView.o oVar) {
        return a(oVar, true);
    }

    public final androidx.recyclerview.widget.t getHorizontalHelper(RecyclerView.o oVar) {
        androidx.recyclerview.widget.t tVar = this.f9593h;
        if (tVar == null || tVar.f4146a != oVar) {
            this.f9593h = new r(oVar);
        }
        return this.f9593h;
    }

    public final androidx.recyclerview.widget.t getVerticalHelper(RecyclerView.o oVar) {
        androidx.recyclerview.widget.t tVar = this.f9592g;
        if (tVar == null || tVar.f4146a != oVar) {
            this.f9592g = new androidx.recyclerview.widget.s(oVar);
        }
        return this.f9592g;
    }
}
