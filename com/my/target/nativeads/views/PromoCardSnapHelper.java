package com.my.target.nativeads.views;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import androidx.recyclerview.widget.t;
import androidx.recyclerview.widget.y;
import com.google.android.gms.common.api.a;

/* JADX INFO: loaded from: classes2.dex */
public final class PromoCardSnapHelper extends y {
    private final CardRecyclerScrollState cardRecyclerScrollState;
    public final int cardSpacing;
    private t horizontalHelper;

    public interface CardRecyclerScrollState {
        boolean isReachedEnd();

        boolean isReachedStart();
    }

    public PromoCardSnapHelper(int i10, CardRecyclerScrollState cardRecyclerScrollState) {
        this.cardSpacing = i10;
        this.cardRecyclerScrollState = cardRecyclerScrollState;
    }

    private int distanceToCenter(RecyclerView.o oVar, View view, t tVar) {
        int iC = ((tVar.c(view) / 2) + tVar.e(view)) - ((tVar.l() / 2) + tVar.k());
        if (oVar.getPosition(view) == 0) {
            return iC - (this.cardSpacing / 2);
        }
        return oVar.getItemCount() + (-1) == oVar.getPosition(view) ? (this.cardSpacing / 2) + iC : iC;
    }

    private t getHorizontalHelper(RecyclerView.o oVar) {
        t tVar = this.horizontalHelper;
        if (tVar == null || tVar.f4146a != oVar) {
            this.horizontalHelper = new r(oVar);
        }
        return this.horizontalHelper;
    }

    private boolean isForwardFling(RecyclerView.o oVar, int i10, int i11) {
        if (oVar.canScrollHorizontally()) {
            return i10 > 0;
        }
        return i11 > 0;
    }

    @Override // androidx.recyclerview.widget.y
    public int[] calculateDistanceToFinalSnap(RecyclerView.o oVar, View view) {
        int[] iArr = new int[2];
        if (oVar.canScrollHorizontally()) {
            iArr[0] = distanceToCenter(oVar, view, getHorizontalHelper(oVar));
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.y
    public View findSnapView(RecyclerView.o oVar) {
        int childCount = oVar.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        if (this.cardRecyclerScrollState.isReachedStart()) {
            return oVar.getChildAt(0);
        }
        if (this.cardRecyclerScrollState.isReachedEnd()) {
            return oVar.getChildAt(childCount - 1);
        }
        t horizontalHelper = getHorizontalHelper(oVar);
        int iL = (horizontalHelper.l() / 2) + horizontalHelper.k() + 1;
        int i10 = a.d.API_PRIORITY_OTHER;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = oVar.getChildAt(i11);
            int iAbs = Math.abs(((horizontalHelper.c(childAt) / 2) + horizontalHelper.e(childAt)) - iL);
            if (iAbs < i10) {
                view = childAt;
                i10 = iAbs;
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.y
    public int findTargetSnapPosition(RecyclerView.o oVar, int i10, int i11) {
        int itemCount = oVar.getItemCount();
        if (itemCount == 0) {
            return -1;
        }
        t horizontalHelper = getHorizontalHelper(oVar);
        int childCount = oVar.getChildCount();
        View view = null;
        View view2 = null;
        int i12 = Integer.MIN_VALUE;
        int i13 = a.d.API_PRIORITY_OTHER;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = oVar.getChildAt(i14);
            if (childAt != null) {
                int iDistanceToCenter = distanceToCenter(oVar, childAt, horizontalHelper);
                if (iDistanceToCenter <= 0 && iDistanceToCenter > i12) {
                    view2 = childAt;
                    i12 = iDistanceToCenter;
                }
                if (iDistanceToCenter >= 0 && iDistanceToCenter < i13) {
                    view = childAt;
                    i13 = iDistanceToCenter;
                }
            }
        }
        boolean zIsForwardFling = isForwardFling(oVar, i10, i11);
        if (zIsForwardFling && view != null) {
            return oVar.getPosition(view);
        }
        if (!zIsForwardFling && view2 != null) {
            return oVar.getPosition(view2);
        }
        if (zIsForwardFling) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int position = oVar.getPosition(view) + (!zIsForwardFling ? -1 : 1);
        if (position < 0 || position >= itemCount) {
            return -1;
        }
        return position;
    }
}
