package androidx.recyclerview.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3898h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3899i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f3900j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View[] f3901k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final SparseIntArray f3902l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SparseIntArray f3903m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c f3904n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f3905o;

    public static final class a extends c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public final int b(int i10, int i11) {
            return i10 % i11;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public final int c(int i10) {
            return 1;
        }
    }

    public static class b extends RecyclerView.p {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3906e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3907f;

        public b(int i10, int i11) {
            super(i10, i11);
            this.f3906e = -1;
            this.f3907f = 0;
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3906e = -1;
            this.f3907f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3906e = -1;
            this.f3907f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3906e = -1;
            this.f3907f = 0;
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseIntArray f3908a = new SparseIntArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SparseIntArray f3909b = new SparseIntArray();

        public final int a(int i10, int i11) {
            int iC = c(i10);
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < i10; i14++) {
                int iC2 = c(i14);
                i12 += iC2;
                if (i12 == i11) {
                    i13++;
                    i12 = 0;
                } else if (i12 > i11) {
                    i13++;
                    i12 = iC2;
                }
            }
            return i12 + iC > i11 ? i13 + 1 : i13;
        }

        public int b(int i10, int i11) {
            int iC = c(i10);
            if (iC == i11) {
                return 0;
            }
            int i12 = 0;
            for (int i13 = 0; i13 < i10; i13++) {
                int iC2 = c(i13);
                i12 += iC2;
                if (i12 == i11) {
                    i12 = 0;
                } else if (i12 > i11) {
                    i12 = iC2;
                }
            }
            if (iC + i12 <= i11) {
                return i12;
            }
            return 0;
        }

        public abstract int c(int i10);

        public final void d() {
            this.f3908a.clear();
        }
    }

    public GridLayoutManager(Activity activity, int i10) {
        super(activity);
        this.f3898h = false;
        this.f3899i = -1;
        this.f3902l = new SparseIntArray();
        this.f3903m = new SparseIntArray();
        this.f3904n = new a();
        this.f3905o = new Rect();
        q(i10);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f3898h = false;
        this.f3899i = -1;
        this.f3902l = new SparseIntArray();
        this.f3903m = new SparseIntArray();
        this.f3904n = new a();
        this.f3905o = new Rect();
        q(RecyclerView.o.getProperties(context, attributeSet, i10, i11).f3966b);
    }

    public GridLayoutManager(ContextThemeWrapper contextThemeWrapper, int i10) {
        super(contextThemeWrapper, 1, false);
        this.f3898h = false;
        this.f3899i = -1;
        this.f3902l = new SparseIntArray();
        this.f3903m = new SparseIntArray();
        this.f3904n = new a();
        this.f3905o = new Rect();
        q(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final boolean checkLayoutParams(RecyclerView.p pVar) {
        return pVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void collectPrefetchPositionsForLayoutState(RecyclerView.a0 a0Var, LinearLayoutManager.c cVar, RecyclerView.o.c cVar2) {
        int iC = this.f3899i;
        for (int i10 = 0; i10 < this.f3899i; i10++) {
            int i11 = cVar.d;
            if (!(i11 >= 0 && i11 < a0Var.b()) || iC <= 0) {
                return;
            }
            int i12 = cVar.d;
            ((m.b) cVar2).a(i12, Math.max(0, cVar.f3922g));
            iC -= this.f3904n.c(i12);
            cVar.d += cVar.f3920e;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public final int computeHorizontalScrollOffset(RecyclerView.a0 a0Var) {
        return super.computeHorizontalScrollOffset(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public final int computeHorizontalScrollRange(RecyclerView.a0 a0Var) {
        return super.computeHorizontalScrollRange(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public final int computeVerticalScrollOffset(RecyclerView.a0 a0Var) {
        return super.computeVerticalScrollOffset(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public final int computeVerticalScrollRange(RecyclerView.a0 a0Var) {
        return super.computeVerticalScrollRange(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View findReferenceChild(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10, int i11, int i12) {
        ensureLayoutState();
        int iK = this.mOrientationHelper.k();
        int iG = this.mOrientationHelper.g();
        int i13 = i11 > i10 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i10 != i11) {
            View childAt = getChildAt(i10);
            int position = getPosition(childAt);
            if (position >= 0 && position < i12 && n(position, vVar, a0Var) == 0) {
                if (((RecyclerView.p) childAt.getLayoutParams()).t()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.mOrientationHelper.e(childAt) < iG && this.mOrientationHelper.b(childAt) >= iK) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i10 += i13;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public final RecyclerView.p generateDefaultLayoutParams() {
        return this.mOrientation == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final RecyclerView.p generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final RecyclerView.p generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int getColumnCountForAccessibility(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.mOrientation == 1) {
            return this.f3899i;
        }
        if (a0Var.b() < 1) {
            return 0;
        }
        return m(a0Var.b() - 1, vVar, a0Var) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int getRowCountForAccessibility(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.mOrientation == 0) {
            return this.f3899i;
        }
        if (a0Var.b() < 1) {
            return 0;
        }
        return m(a0Var.b() - 1, vVar, a0Var) + 1;
    }

    public final void k(int i10) {
        int i11;
        int[] iArr = this.f3900j;
        int i12 = this.f3899i;
        if (iArr == null || iArr.length != i12 + 1 || iArr[iArr.length - 1] != i10) {
            iArr = new int[i12 + 1];
        }
        int i13 = 0;
        iArr[0] = 0;
        int i14 = i10 / i12;
        int i15 = i10 % i12;
        int i16 = 0;
        for (int i17 = 1; i17 <= i12; i17++) {
            i13 += i15;
            if (i13 <= 0 || i12 - i13 >= i15) {
                i11 = i14;
            } else {
                i11 = i14 + 1;
                i13 -= i12;
            }
            i16 += i11;
            iArr[i17] = i16;
        }
        this.f3900j = iArr;
    }

    public final int l(int i10, int i11) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.f3900j;
            return iArr[i11 + i10] - iArr[i10];
        }
        int[] iArr2 = this.f3900j;
        int i12 = this.f3899i;
        return iArr2[i12 - i10] - iArr2[(i12 - i10) - i11];
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0248  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void layoutChunk(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int iD;
        int paddingLeft;
        int paddingTop;
        int iD2;
        int i14;
        int iD3;
        int i15;
        int i16;
        int childMeasureSpec;
        int childMeasureSpec2;
        boolean z10;
        View viewB;
        int iJ = this.mOrientationHelper.j();
        boolean z11 = iJ != 1073741824;
        int i17 = getChildCount() > 0 ? this.f3900j[this.f3899i] : 0;
        if (z11) {
            r();
        }
        boolean z12 = cVar.f3920e == 1;
        int iN = this.f3899i;
        if (!z12) {
            iN = n(cVar.d, vVar, a0Var) + o(cVar.d, vVar, a0Var);
        }
        int i18 = 0;
        while (i18 < this.f3899i) {
            int i19 = cVar.d;
            if (!(i19 >= 0 && i19 < a0Var.b()) || iN <= 0) {
                break;
            }
            int i20 = cVar.d;
            int iO = o(i20, vVar, a0Var);
            if (iO > this.f3899i) {
                throw new IllegalArgumentException(a.j.j(a.a.j("Item at position ", i20, " requires ", iO, " spans but GridLayoutManager has only "), this.f3899i, " spans."));
            }
            iN -= iO;
            if (iN < 0 || (viewB = cVar.b(vVar)) == null) {
                break;
            }
            this.f3901k[i18] = viewB;
            i18++;
        }
        if (i18 == 0) {
            bVar.f3915b = true;
            return;
        }
        if (z12) {
            i10 = 0;
            i11 = i18;
            i12 = 0;
            i13 = 1;
        } else {
            i10 = i18 - 1;
            i11 = -1;
            i12 = 0;
            i13 = -1;
        }
        while (i10 != i11) {
            View view = this.f3901k[i10];
            b bVar2 = (b) view.getLayoutParams();
            int iO2 = o(getPosition(view), vVar, a0Var);
            bVar2.f3907f = iO2;
            bVar2.f3906e = i12;
            i12 += iO2;
            i10 += i13;
        }
        float f10 = 0.0f;
        int i21 = 0;
        for (int i22 = 0; i22 < i18; i22++) {
            View view2 = this.f3901k[i22];
            if (cVar.f3926k != null) {
                z10 = false;
                if (z12) {
                    addDisappearingView(view2);
                } else {
                    addDisappearingView(view2, 0);
                }
            } else if (z12) {
                addView(view2);
                z10 = false;
            } else {
                z10 = false;
                addView(view2, 0);
            }
            calculateItemDecorationsForChild(view2, this.f3905o);
            p(view2, iJ, z10);
            int iC = this.mOrientationHelper.c(view2);
            if (iC > i21) {
                i21 = iC;
            }
            float fD = (this.mOrientationHelper.d(view2) * 1.0f) / ((b) view2.getLayoutParams()).f3907f;
            if (fD > f10) {
                f10 = fD;
            }
        }
        if (z11) {
            k(Math.max(Math.round(f10 * this.f3899i), i17));
            i21 = 0;
            for (int i23 = 0; i23 < i18; i23++) {
                View view3 = this.f3901k[i23];
                p(view3, 1073741824, true);
                int iC2 = this.mOrientationHelper.c(view3);
                if (iC2 > i21) {
                    i21 = iC2;
                }
            }
        }
        for (int i24 = 0; i24 < i18; i24++) {
            View view4 = this.f3901k[i24];
            if (this.mOrientationHelper.c(view4) != i21) {
                b bVar3 = (b) view4.getLayoutParams();
                Rect rect = bVar3.f3969b;
                int i25 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar3).topMargin + ((ViewGroup.MarginLayoutParams) bVar3).bottomMargin;
                int i26 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar3).leftMargin + ((ViewGroup.MarginLayoutParams) bVar3).rightMargin;
                int iL = l(bVar3.f3906e, bVar3.f3907f);
                if (this.mOrientation == 1) {
                    childMeasureSpec2 = RecyclerView.o.getChildMeasureSpec(iL, 1073741824, i26, ((ViewGroup.MarginLayoutParams) bVar3).width, false);
                    childMeasureSpec = View.MeasureSpec.makeMeasureSpec(i21 - i25, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i21 - i26, 1073741824);
                    childMeasureSpec = RecyclerView.o.getChildMeasureSpec(iL, 1073741824, i25, ((ViewGroup.MarginLayoutParams) bVar3).height, false);
                    childMeasureSpec2 = iMakeMeasureSpec;
                }
                if (shouldReMeasureChild(view4, childMeasureSpec2, childMeasureSpec, (RecyclerView.p) view4.getLayoutParams())) {
                    view4.measure(childMeasureSpec2, childMeasureSpec);
                }
            }
        }
        bVar.f3914a = i21;
        if (this.mOrientation == 1) {
            if (cVar.f3921f == -1) {
                iD2 = cVar.f3918b;
                paddingTop = iD2 - i21;
            } else {
                paddingTop = cVar.f3918b;
                iD2 = paddingTop + i21;
            }
            paddingLeft = 0;
            iD = 0;
        } else {
            if (cVar.f3921f == -1) {
                int i27 = cVar.f3918b;
                paddingLeft = i27;
                iD = i27 - i21;
            } else {
                int i28 = cVar.f3918b;
                iD = i28;
                paddingLeft = i21 + i28;
            }
            paddingTop = 0;
            iD2 = 0;
        }
        int i29 = 0;
        while (i29 < i18) {
            View view5 = this.f3901k[i29];
            b bVar4 = (b) view5.getLayoutParams();
            if (this.mOrientation == 1) {
                if (isLayoutRTL()) {
                    paddingLeft = getPaddingLeft() + this.f3900j[this.f3899i - bVar4.f3906e];
                    iD = paddingLeft - this.mOrientationHelper.d(view5);
                } else {
                    int paddingLeft2 = getPaddingLeft() + this.f3900j[bVar4.f3906e];
                    i16 = iD2;
                    i15 = paddingTop;
                    i14 = paddingLeft2;
                    iD3 = this.mOrientationHelper.d(view5) + paddingLeft2;
                }
                layoutDecoratedWithMargins(view5, i14, i15, iD3, i16);
                if (bVar4.t() || bVar4.s()) {
                    bVar.f3916c = true;
                }
                bVar.d |= view5.hasFocusable();
                i29++;
                iD2 = i16;
                paddingTop = i15;
                paddingLeft = iD3;
                iD = i14;
            } else {
                paddingTop = this.f3900j[bVar4.f3906e] + getPaddingTop();
                iD2 = this.mOrientationHelper.d(view5) + paddingTop;
            }
            i16 = iD2;
            i15 = paddingTop;
            iD3 = paddingLeft;
            i14 = iD;
            layoutDecoratedWithMargins(view5, i14, i15, iD3, i16);
            if (bVar4.t()) {
                bVar.f3916c = true;
            } else {
                bVar.f3916c = true;
            }
            bVar.d |= view5.hasFocusable();
            i29++;
            iD2 = i16;
            paddingTop = i15;
            paddingLeft = iD3;
            iD = i14;
        }
        Arrays.fill(this.f3901k, (Object) null);
    }

    public final int m(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (!a0Var.f3937g) {
            return this.f3904n.a(i10, this.f3899i);
        }
        int iB = vVar.b(i10);
        if (iB != -1) {
            return this.f3904n.a(iB, this.f3899i);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i10);
        return 0;
    }

    public final int n(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (!a0Var.f3937g) {
            return this.f3904n.b(i10, this.f3899i);
        }
        int i11 = this.f3903m.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iB = vVar.b(i10);
        if (iB != -1) {
            return this.f3904n.b(iB, this.f3899i);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 0;
    }

    public final int o(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (!a0Var.f3937g) {
            return this.f3904n.c(i10);
        }
        int i11 = this.f3902l.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iB = vVar.b(i10);
        if (iB != -1) {
            return this.f3904n.c(iB);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void onAnchorReady(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.a aVar, int i10) {
        super.onAnchorReady(vVar, a0Var, aVar, i10);
        r();
        if (a0Var.b() > 0 && !a0Var.f3937g) {
            boolean z10 = i10 == 1;
            int iN = n(aVar.f3911b, vVar, a0Var);
            if (z10) {
                while (iN > 0) {
                    int i11 = aVar.f3911b;
                    if (i11 <= 0) {
                        break;
                    }
                    int i12 = i11 - 1;
                    aVar.f3911b = i12;
                    iN = n(i12, vVar, a0Var);
                }
            } else {
                int iB = a0Var.b() - 1;
                int i13 = aVar.f3911b;
                while (i13 < iB) {
                    int i14 = i13 + 1;
                    int iN2 = n(i14, vVar, a0Var);
                    if (iN2 <= iN) {
                        break;
                    }
                    i13 = i14;
                    iN = iN2;
                }
                aVar.f3911b = i13;
            }
        }
        View[] viewArr = this.f3901k;
        if (viewArr == null || viewArr.length != this.f3899i) {
            this.f3901k = new View[this.f3899i];
        }
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0107  */
    /* JADX WARN: Code duplicated, block: B:81:0x010d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0123  */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d6, code lost:
    
        if (r13 == (r2 > r15)) goto L49;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View onFocusSearchFailed(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.v r26, androidx.recyclerview.widget.RecyclerView.a0 r27) {
        /*
            Method dump skipped, instruction units count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.RecyclerView$v, androidx.recyclerview.widget.RecyclerView$a0):android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onInitializeAccessibilityNodeInfoForItem(RecyclerView.v vVar, RecyclerView.a0 a0Var, View view, o4.b bVar) {
        int i10;
        int i11;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, bVar);
            return;
        }
        b bVar2 = (b) layoutParams;
        int iM = m(bVar2.l(), vVar, a0Var);
        int i12 = 1;
        if (this.mOrientation == 0) {
            int i13 = bVar2.f3906e;
            i12 = bVar2.f3907f;
            i11 = 1;
            i10 = iM;
            iM = i13;
        } else {
            i10 = bVar2.f3906e;
            i11 = bVar2.f3907f;
        }
        bVar.h(o4.b.c.a(iM, i12, i10, i11, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        this.f3904n.d();
        this.f3904n.f3909b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onItemsChanged(RecyclerView recyclerView) {
        this.f3904n.d();
        this.f3904n.f3909b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
        this.f3904n.d();
        this.f3904n.f3909b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        this.f3904n.d();
        this.f3904n.f3909b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
        this.f3904n.d();
        this.f3904n.f3909b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public final void onLayoutChildren(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        boolean z10 = a0Var.f3937g;
        SparseIntArray sparseIntArray = this.f3903m;
        SparseIntArray sparseIntArray2 = this.f3902l;
        if (z10) {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                b bVar = (b) getChildAt(i10).getLayoutParams();
                int iL = bVar.l();
                sparseIntArray2.put(iL, bVar.f3907f);
                sparseIntArray.put(iL, bVar.f3906e);
            }
        }
        super.onLayoutChildren(vVar, a0Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public final void onLayoutCompleted(RecyclerView.a0 a0Var) {
        super.onLayoutCompleted(a0Var);
        this.f3898h = false;
    }

    public final void p(View view, int i10, boolean z10) {
        int childMeasureSpec;
        int childMeasureSpec2;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f3969b;
        int i11 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i12 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int iL = l(bVar.f3906e, bVar.f3907f);
        if (this.mOrientation == 1) {
            childMeasureSpec2 = RecyclerView.o.getChildMeasureSpec(iL, i10, i12, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            childMeasureSpec = RecyclerView.o.getChildMeasureSpec(this.mOrientationHelper.l(), getHeightMode(), i11, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            int childMeasureSpec3 = RecyclerView.o.getChildMeasureSpec(iL, i10, i11, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            int childMeasureSpec4 = RecyclerView.o.getChildMeasureSpec(this.mOrientationHelper.l(), getWidthMode(), i12, ((ViewGroup.MarginLayoutParams) bVar).width, true);
            childMeasureSpec = childMeasureSpec3;
            childMeasureSpec2 = childMeasureSpec4;
        }
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        if (z10 ? shouldReMeasureChild(view, childMeasureSpec2, childMeasureSpec, pVar) : shouldMeasureChild(view, childMeasureSpec2, childMeasureSpec, pVar)) {
            view.measure(childMeasureSpec2, childMeasureSpec);
        }
    }

    public final void q(int i10) {
        if (i10 == this.f3899i) {
            return;
        }
        this.f3898h = true;
        if (i10 < 1) {
            throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.b("Span count should be at least 1. Provided ", i10));
        }
        this.f3899i = i10;
        this.f3904n.d();
        requestLayout();
    }

    public final void r() {
        int height;
        int paddingTop;
        if (getOrientation() == 1) {
            height = getWidth() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        k(height - paddingTop);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public final int scrollHorizontallyBy(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        r();
        View[] viewArr = this.f3901k;
        if (viewArr == null || viewArr.length != this.f3899i) {
            this.f3901k = new View[this.f3899i];
        }
        return super.scrollHorizontallyBy(i10, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public final int scrollVerticallyBy(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        r();
        View[] viewArr = this.f3901k;
        if (viewArr == null || viewArr.length != this.f3899i) {
            this.f3901k = new View[this.f3899i];
        }
        return super.scrollVerticallyBy(i10, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void setMeasuredDimension(Rect rect, int i10, int i11) {
        int iChooseSize;
        int iChooseSize2;
        if (this.f3900j == null) {
            super.setMeasuredDimension(rect, i10, i11);
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.mOrientation == 1) {
            iChooseSize2 = RecyclerView.o.chooseSize(i11, rect.height() + paddingBottom, getMinimumHeight());
            int[] iArr = this.f3900j;
            iChooseSize = RecyclerView.o.chooseSize(i10, iArr[iArr.length - 1] + paddingRight, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.o.chooseSize(i10, rect.width() + paddingRight, getMinimumWidth());
            int[] iArr2 = this.f3900j;
            iChooseSize2 = RecyclerView.o.chooseSize(i11, iArr2[iArr2.length - 1] + paddingBottom, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void setStackFromEnd(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.setStackFromEnd(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public final boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.f3898h;
    }
}
