package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class p extends y {
    private static final float INVALID_DISTANCE = 1.0f;
    private t mHorizontalHelper;
    private t mVerticalHelper;

    private float computeDistancePerChild(RecyclerView.o oVar, t tVar) {
        int childCount = oVar.getChildCount();
        if (childCount == 0) {
            return INVALID_DISTANCE;
        }
        View view = null;
        View view2 = null;
        int i10 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        int i11 = Integer.MIN_VALUE;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = oVar.getChildAt(i12);
            int position = oVar.getPosition(childAt);
            if (position != -1) {
                if (position < i10) {
                    view = childAt;
                    i10 = position;
                }
                if (position > i11) {
                    view2 = childAt;
                    i11 = position;
                }
            }
        }
        if (view == null || view2 == null) {
            return INVALID_DISTANCE;
        }
        int iMax = Math.max(tVar.b(view), tVar.b(view2)) - Math.min(tVar.e(view), tVar.e(view2));
        return iMax == 0 ? INVALID_DISTANCE : (iMax * INVALID_DISTANCE) / ((i11 - i10) + 1);
    }

    private int distanceToCenter(RecyclerView.o oVar, View view, t tVar) {
        return ((tVar.c(view) / 2) + tVar.e(view)) - ((tVar.l() / 2) + tVar.k());
    }

    private int estimateNextPositionDiffForFling(RecyclerView.o oVar, t tVar, int i10, int i11) {
        int[] iArrCalculateScrollDistance = calculateScrollDistance(i10, i11);
        float fComputeDistancePerChild = computeDistancePerChild(oVar, tVar);
        if (fComputeDistancePerChild <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArrCalculateScrollDistance[0]) > Math.abs(iArrCalculateScrollDistance[1]) ? iArrCalculateScrollDistance[0] : iArrCalculateScrollDistance[1]) / fComputeDistancePerChild);
    }

    private View findCenterView(RecyclerView.o oVar, t tVar) {
        int childCount = oVar.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int iL = (tVar.l() / 2) + tVar.k();
        int i10 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = oVar.getChildAt(i11);
            int iAbs = Math.abs(((tVar.c(childAt) / 2) + tVar.e(childAt)) - iL);
            if (iAbs < i10) {
                view = childAt;
                i10 = iAbs;
            }
        }
        return view;
    }

    private t getHorizontalHelper(RecyclerView.o oVar) {
        t tVar = this.mHorizontalHelper;
        if (tVar == null || tVar.f4146a != oVar) {
            this.mHorizontalHelper = new r(oVar);
        }
        return this.mHorizontalHelper;
    }

    private t getVerticalHelper(RecyclerView.o oVar) {
        t tVar = this.mVerticalHelper;
        if (tVar == null || tVar.f4146a != oVar) {
            this.mVerticalHelper = new s(oVar);
        }
        return this.mVerticalHelper;
    }

    @Override // androidx.recyclerview.widget.y
    public int[] calculateDistanceToFinalSnap(RecyclerView.o oVar, View view) {
        int[] iArr = new int[2];
        if (oVar.canScrollHorizontally()) {
            iArr[0] = distanceToCenter(oVar, view, getHorizontalHelper(oVar));
        } else {
            iArr[0] = 0;
        }
        if (oVar.canScrollVertically()) {
            iArr[1] = distanceToCenter(oVar, view, getVerticalHelper(oVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.y
    public View findSnapView(RecyclerView.o oVar) {
        t horizontalHelper;
        if (oVar.canScrollVertically()) {
            horizontalHelper = getVerticalHelper(oVar);
        } else {
            if (!oVar.canScrollHorizontally()) {
                return null;
            }
            horizontalHelper = getHorizontalHelper(oVar);
        }
        return findCenterView(oVar, horizontalHelper);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.y
    public int findTargetSnapPosition(RecyclerView.o oVar, int i10, int i11) {
        int itemCount;
        View viewFindSnapView;
        int position;
        int i12;
        PointF pointFComputeScrollVectorForPosition;
        int iEstimateNextPositionDiffForFling;
        int iEstimateNextPositionDiffForFling2;
        if (!(oVar instanceof RecyclerView.z.b) || (itemCount = oVar.getItemCount()) == 0 || (viewFindSnapView = findSnapView(oVar)) == null || (position = oVar.getPosition(viewFindSnapView)) == -1 || (pointFComputeScrollVectorForPosition = ((RecyclerView.z.b) oVar).computeScrollVectorForPosition((i12 = itemCount - 1))) == null) {
            return -1;
        }
        if (oVar.canScrollHorizontally()) {
            iEstimateNextPositionDiffForFling = estimateNextPositionDiffForFling(oVar, getHorizontalHelper(oVar), i10, 0);
            if (pointFComputeScrollVectorForPosition.x < 0.0f) {
                iEstimateNextPositionDiffForFling = -iEstimateNextPositionDiffForFling;
            }
        } else {
            iEstimateNextPositionDiffForFling = 0;
        }
        if (oVar.canScrollVertically()) {
            iEstimateNextPositionDiffForFling2 = estimateNextPositionDiffForFling(oVar, getVerticalHelper(oVar), 0, i11);
            if (pointFComputeScrollVectorForPosition.y < 0.0f) {
                iEstimateNextPositionDiffForFling2 = -iEstimateNextPositionDiffForFling2;
            }
        } else {
            iEstimateNextPositionDiffForFling2 = 0;
        }
        if (oVar.canScrollVertically()) {
            iEstimateNextPositionDiffForFling = iEstimateNextPositionDiffForFling2;
        }
        if (iEstimateNextPositionDiffForFling == 0) {
            return -1;
        }
        int i13 = position + iEstimateNextPositionDiffForFling;
        int i14 = i13 >= 0 ? i13 : 0;
        return i14 >= itemCount ? i12 : i14;
    }
}
