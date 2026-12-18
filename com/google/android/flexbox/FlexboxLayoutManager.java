package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.o;
import androidx.recyclerview.widget.r;
import androidx.recyclerview.widget.s;
import androidx.recyclerview.widget.t;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FlexboxLayoutManager extends RecyclerView.o implements na.a, RecyclerView.z.b {
    public static final Rect G = new Rect();
    public int A;
    public final SparseArray<View> B;
    public final Context C;
    public View D;
    public int E;
    public final com.google.android.flexbox.a.C0068a F;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6965h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6966i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6967j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6968k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f6970m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f6971n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public RecyclerView.v f6974q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public RecyclerView.a0 f6975r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c f6976s;
    public final a t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public t f6977u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public t f6978v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public d f6979w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f6980y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f6981z;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f6969l = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List<na.c> f6972o = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final com.google.android.flexbox.a f6973p = new com.google.android.flexbox.a(this);

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6982a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6983b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6984c;
        public int d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f6985e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f6986f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f6987g;

        public a() {
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0021  */
        public static void a(a aVar) {
            int iK;
            FlexboxLayoutManager flexboxLayoutManager = FlexboxLayoutManager.this;
            if (flexboxLayoutManager.h() || !flexboxLayoutManager.f6970m) {
                if (aVar.f6985e) {
                    iK = flexboxLayoutManager.f6977u.g();
                } else {
                    iK = flexboxLayoutManager.f6977u.k();
                }
            } else if (aVar.f6985e) {
                iK = flexboxLayoutManager.f6977u.g();
            } else {
                iK = flexboxLayoutManager.getWidth() - flexboxLayoutManager.f6977u.k();
            }
            aVar.f6984c = iK;
        }

        public static void b(a aVar) {
            int i10;
            int i11;
            aVar.f6982a = -1;
            aVar.f6983b = -1;
            aVar.f6984c = Integer.MIN_VALUE;
            boolean z10 = false;
            aVar.f6986f = false;
            aVar.f6987g = false;
            FlexboxLayoutManager flexboxLayoutManager = FlexboxLayoutManager.this;
            if (!flexboxLayoutManager.h() ? !((i10 = flexboxLayoutManager.f6966i) != 0 ? i10 != 2 : flexboxLayoutManager.f6965h != 3) : !((i11 = flexboxLayoutManager.f6966i) != 0 ? i11 != 2 : flexboxLayoutManager.f6965h != 1)) {
                z10 = true;
            }
            aVar.f6985e = z10;
        }

        public final String toString() {
            return "AnchorInfo{mPosition=" + this.f6982a + ", mFlexLinePosition=" + this.f6983b + ", mCoordinate=" + this.f6984c + ", mPerpendicularCoordinate=" + this.d + ", mLayoutFromEnd=" + this.f6985e + ", mValid=" + this.f6986f + ", mAssignedFromSavedState=" + this.f6987g + '}';
        }
    }

    public static class b extends RecyclerView.p implements na.b {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f6989e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f6990f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f6991g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f6992h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f6993i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f6994j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f6995k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f6996l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f6997m;

        public static class a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            public final b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b() {
            super(-2, -2);
            this.f6989e = 0.0f;
            this.f6990f = 1.0f;
            this.f6991g = -1;
            this.f6992h = -1.0f;
            this.f6995k = 16777215;
            this.f6996l = 16777215;
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f6989e = 0.0f;
            this.f6990f = 1.0f;
            this.f6991g = -1;
            this.f6992h = -1.0f;
            this.f6995k = 16777215;
            this.f6996l = 16777215;
        }

        public b(Parcel parcel) {
            super(-2, -2);
            this.f6989e = 0.0f;
            this.f6990f = 1.0f;
            this.f6991g = -1;
            this.f6992h = -1.0f;
            this.f6995k = 16777215;
            this.f6996l = 16777215;
            this.f6989e = parcel.readFloat();
            this.f6990f = parcel.readFloat();
            this.f6991g = parcel.readInt();
            this.f6992h = parcel.readFloat();
            this.f6993i = parcel.readInt();
            this.f6994j = parcel.readInt();
            this.f6995k = parcel.readInt();
            this.f6996l = parcel.readInt();
            this.f6997m = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }

        @Override // na.b
        public final int d() {
            return this.f6991g;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // na.b
        public final float e() {
            return this.f6990f;
        }

        @Override // na.b
        public final int g() {
            return this.f6993i;
        }

        @Override // na.b
        public final int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // na.b
        public final int getMarginBottom() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // na.b
        public final int getMarginLeft() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // na.b
        public final int getMarginRight() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // na.b
        public final int getMarginTop() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // na.b
        public final int getOrder() {
            return 1;
        }

        @Override // na.b
        public final int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // na.b
        public final void h(int i10) {
            this.f6994j = i10;
        }

        @Override // na.b
        public final float i() {
            return this.f6989e;
        }

        @Override // na.b
        public final float j() {
            return this.f6992h;
        }

        @Override // na.b
        public final int n() {
            return this.f6994j;
        }

        @Override // na.b
        public final boolean o() {
            return this.f6997m;
        }

        @Override // na.b
        public final int p() {
            return this.f6996l;
        }

        @Override // na.b
        public final int r() {
            return this.f6995k;
        }

        @Override // na.b
        public final void setMinWidth(int i10) {
            this.f6993i = i10;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeFloat(this.f6989e);
            parcel.writeFloat(this.f6990f);
            parcel.writeInt(this.f6991g);
            parcel.writeFloat(this.f6992h);
            parcel.writeInt(this.f6993i);
            parcel.writeInt(this.f6994j);
            parcel.writeInt(this.f6995k);
            parcel.writeInt(this.f6996l);
            parcel.writeByte(this.f6997m ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f6999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7000c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f7001e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f7002f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f7003g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f7004h = 1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f7005i = 1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f7006j;

        public final String toString() {
            return "LayoutState{mAvailable=" + this.f6998a + ", mFlexLinePosition=" + this.f7000c + ", mPosition=" + this.d + ", mOffset=" + this.f7001e + ", mScrollingOffset=" + this.f7002f + ", mLastScrollDelta=" + this.f7003g + ", mItemDirection=" + this.f7004h + ", mLayoutDirection=" + this.f7005i + '}';
        }
    }

    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7008b;

        public static class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public final d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d() {
        }

        public d(Parcel parcel) {
            this.f7007a = parcel.readInt();
            this.f7008b = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "SavedState{mAnchorPosition=" + this.f7007a + ", mAnchorOffset=" + this.f7008b + '}';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f7007a);
            parcel.writeInt(this.f7008b);
        }

        public d(d dVar) {
            this.f7007a = dVar.f7007a;
            this.f7008b = dVar.f7008b;
        }
    }

    public FlexboxLayoutManager(Context context) {
        a aVar = new a();
        this.t = aVar;
        this.x = -1;
        this.f6980y = Integer.MIN_VALUE;
        this.f6981z = Integer.MIN_VALUE;
        this.A = Integer.MIN_VALUE;
        this.B = new SparseArray<>();
        this.E = -1;
        this.F = new com.google.android.flexbox.a.C0068a();
        w(0);
        x(1);
        if (this.f6968k != 4) {
            removeAllViews();
            this.f6972o.clear();
            a.b(aVar);
            aVar.d = 0;
            this.f6968k = 4;
            requestLayout();
        }
        setAutoMeasureEnabled(true);
        this.C = context;
    }

    public static boolean isMeasurementUpToDate(int i10, int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (i12 > 0 && i10 != i12) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i10;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i10;
        }
        return true;
    }

    private boolean shouldMeasureChild(View view, int i10, int i11, RecyclerView.p pVar) {
        return (!view.isLayoutRequested() && isMeasurementCacheEnabled() && isMeasurementUpToDate(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) pVar).width) && isMeasurementUpToDate(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) pVar).height)) ? false : true;
    }

    public final void A(a aVar, boolean z10, boolean z11) {
        c cVar;
        int width;
        if (z11) {
            v();
        } else {
            this.f6976s.f6999b = false;
        }
        if (h() || !this.f6970m) {
            cVar = this.f6976s;
            width = aVar.f6984c;
        } else {
            cVar = this.f6976s;
            width = this.D.getWidth() - aVar.f6984c;
        }
        cVar.f6998a = width - this.f6977u.k();
        c cVar2 = this.f6976s;
        cVar2.d = aVar.f6982a;
        cVar2.f7004h = 1;
        cVar2.f7005i = -1;
        cVar2.f7001e = aVar.f6984c;
        cVar2.f7002f = Integer.MIN_VALUE;
        int i10 = aVar.f6983b;
        cVar2.f7000c = i10;
        if (!z10 || i10 <= 0) {
            return;
        }
        int size = this.f6972o.size();
        int i11 = aVar.f6983b;
        if (size > i11) {
            na.c cVar3 = this.f6972o.get(i11);
            c cVar4 = this.f6976s;
            cVar4.f7000c--;
            cVar4.d -= cVar3.f14861h;
        }
    }

    @Override // na.a
    public final void a(View view, int i10, int i11, na.c cVar) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        calculateItemDecorationsForChild(view, G);
        if (h()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        int i12 = bottomDecorationHeight + topDecorationHeight;
        cVar.f14858e += i12;
        cVar.f14859f += i12;
    }

    @Override // na.a
    public final View b(int i10) {
        return e(i10);
    }

    @Override // na.a
    public final int c(int i10, int i11, int i12) {
        return RecyclerView.o.getChildMeasureSpec(getWidth(), getWidthMode(), i11, i12, canScrollHorizontally());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final boolean canScrollHorizontally() {
        if (this.f6966i == 0) {
            return h();
        }
        if (h()) {
            int width = getWidth();
            View view = this.D;
            if (width <= (view != null ? view.getWidth() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final boolean canScrollVertically() {
        if (this.f6966i == 0) {
            return !h();
        }
        if (h()) {
            return true;
        }
        int height = getHeight();
        View view = this.D;
        return height > (view != null ? view.getHeight() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final boolean checkLayoutParams(RecyclerView.p pVar) {
        return pVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int computeHorizontalScrollExtent(RecyclerView.a0 a0Var) {
        return computeScrollExtent(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int computeHorizontalScrollOffset(RecyclerView.a0 a0Var) {
        return computeScrollOffset(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int computeHorizontalScrollRange(RecyclerView.a0 a0Var) {
        return computeScrollRange(a0Var);
    }

    public final int computeScrollExtent(RecyclerView.a0 a0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iB = a0Var.b();
        k();
        View viewM = m(iB);
        View viewO = o(iB);
        if (a0Var.b() == 0 || viewM == null || viewO == null) {
            return 0;
        }
        return Math.min(this.f6977u.l(), this.f6977u.b(viewO) - this.f6977u.e(viewM));
    }

    public final int computeScrollOffset(RecyclerView.a0 a0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iB = a0Var.b();
        View viewM = m(iB);
        View viewO = o(iB);
        if (a0Var.b() != 0 && viewM != null && viewO != null) {
            int position = getPosition(viewM);
            int position2 = getPosition(viewO);
            int iAbs = Math.abs(this.f6977u.b(viewO) - this.f6977u.e(viewM));
            int[] iArr = this.f6973p.f7011c;
            int i10 = iArr[position];
            if (i10 != 0 && i10 != -1) {
                return Math.round((i10 * (iAbs / ((iArr[position2] - i10) + 1))) + (this.f6977u.k() - this.f6977u.e(viewM)));
            }
        }
        return 0;
    }

    public final int computeScrollRange(RecyclerView.a0 a0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iB = a0Var.b();
        View viewM = m(iB);
        View viewO = o(iB);
        if (a0Var.b() == 0 || viewM == null || viewO == null) {
            return 0;
        }
        View viewQ = q(0, getChildCount());
        int position = viewQ == null ? -1 : getPosition(viewQ);
        View viewQ2 = q(getChildCount() - 1, -1);
        return (int) ((Math.abs(this.f6977u.b(viewO) - this.f6977u.e(viewM)) / (((viewQ2 != null ? getPosition(viewQ2) : -1) - position) + 1)) * a0Var.b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public final PointF computeScrollVectorForPosition(int i10) {
        if (getChildCount() == 0) {
            return null;
        }
        int i11 = i10 < getPosition(getChildAt(0)) ? -1 : 1;
        return h() ? new PointF(0.0f, i11) : new PointF(i11, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int computeVerticalScrollExtent(RecyclerView.a0 a0Var) {
        return computeScrollExtent(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int computeVerticalScrollOffset(RecyclerView.a0 a0Var) {
        return computeScrollOffset(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int computeVerticalScrollRange(RecyclerView.a0 a0Var) {
        return computeScrollRange(a0Var);
    }

    @Override // na.a
    public final void d(int i10, View view) {
        this.B.put(i10, view);
    }

    @Override // na.a
    public final View e(int i10) {
        View view = this.B.get(i10);
        return view != null ? view : this.f6974q.j(Long.MAX_VALUE, i10).itemView;
    }

    @Override // na.a
    public final int f(View view, int i10, int i11) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (h()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return bottomDecorationHeight + topDecorationHeight;
    }

    public final int fixLayoutEndGap(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10) {
        int iS;
        int iG;
        if (!h() && this.f6970m) {
            int iK = i10 - this.f6977u.k();
            if (iK <= 0) {
                return 0;
            }
            iS = s(iK, vVar, a0Var);
        } else {
            int iG2 = this.f6977u.g() - i10;
            if (iG2 <= 0) {
                return 0;
            }
            iS = -s(-iG2, vVar, a0Var);
        }
        int i11 = i10 + iS;
        if (!z10 || (iG = this.f6977u.g() - i11) <= 0) {
            return iS;
        }
        this.f6977u.p(iG);
        return iG + iS;
    }

    public final int fixLayoutStartGap(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10) {
        int iS;
        int iK;
        if (h() || !this.f6970m) {
            int iK2 = i10 - this.f6977u.k();
            if (iK2 <= 0) {
                return 0;
            }
            iS = -s(iK2, vVar, a0Var);
        } else {
            int iG = this.f6977u.g() - i10;
            if (iG <= 0) {
                return 0;
            }
            iS = s(-iG, vVar, a0Var);
        }
        int i11 = i10 + iS;
        if (!z10 || (iK = i11 - this.f6977u.k()) <= 0) {
            return iS;
        }
        this.f6977u.p(-iK);
        return iS - iK;
    }

    @Override // na.a
    public final int g(int i10, int i11, int i12) {
        return RecyclerView.o.getChildMeasureSpec(getHeight(), getHeightMode(), i11, i12, canScrollVertically());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final RecyclerView.p generateDefaultLayoutParams() {
        return new b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final RecyclerView.p generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // na.a
    public final int getAlignContent() {
        return 5;
    }

    @Override // na.a
    public final int getAlignItems() {
        return this.f6968k;
    }

    @Override // na.a
    public final int getFlexDirection() {
        return this.f6965h;
    }

    @Override // na.a
    public final int getFlexItemCount() {
        return this.f6975r.b();
    }

    @Override // na.a
    public final List<na.c> getFlexLinesInternal() {
        return this.f6972o;
    }

    @Override // na.a
    public final int getFlexWrap() {
        return this.f6966i;
    }

    @Override // na.a
    public final int getLargestMainSize() {
        if (this.f6972o.size() == 0) {
            return 0;
        }
        int size = this.f6972o.size();
        int iMax = Integer.MIN_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            iMax = Math.max(iMax, this.f6972o.get(i10).f14858e);
        }
        return iMax;
    }

    @Override // na.a
    public final int getMaxLine() {
        return this.f6969l;
    }

    @Override // na.a
    public final int getSumOfCrossSize() {
        int size = this.f6972o.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += this.f6972o.get(i11).f14860g;
        }
        return i10;
    }

    @Override // na.a
    public final boolean h() {
        int i10 = this.f6965h;
        return i10 == 0 || i10 == 1;
    }

    @Override // na.a
    public final void i(na.c cVar) {
    }

    @Override // na.a
    public final int j(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (h()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return rightDecorationWidth + leftDecorationWidth;
    }

    public final void k() {
        t sVar;
        if (this.f6977u != null) {
            return;
        }
        if (h()) {
            if (this.f6966i == 0) {
                this.f6977u = new r(this);
                sVar = new s(this);
            } else {
                this.f6977u = new s(this);
                sVar = new r(this);
            }
        } else if (this.f6966i == 0) {
            this.f6977u = new s(this);
            sVar = new r(this);
        } else {
            this.f6977u = new r(this);
            sVar = new s(this);
        }
        this.f6978v = sVar;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:123:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:126:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:129:0x0305  */
    /* JADX WARN: Code duplicated, block: B:130:0x0309  */
    /* JADX WARN: Code duplicated, block: B:133:0x031e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0322  */
    /* JADX WARN: Code duplicated, block: B:136:0x0339  */
    /* JADX WARN: Code duplicated, block: B:138:0x0354  */
    /* JADX WARN: Code duplicated, block: B:140:0x035a  */
    /* JADX WARN: Code duplicated, block: B:141:0x0371  */
    /* JADX WARN: Code duplicated, block: B:64:0x011f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0125  */
    /* JADX WARN: Code duplicated, block: B:67:0x012f  */
    /* JADX WARN: Code duplicated, block: B:69:0x013b  */
    /* JADX WARN: Code duplicated, block: B:70:0x013f  */
    /* JADX WARN: Code duplicated, block: B:73:0x015a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0179  */
    /* JADX WARN: Code duplicated, block: B:77:0x0191  */
    public final int l(RecyclerView.v vVar, RecyclerView.a0 a0Var, c cVar) {
        int i10;
        float f10;
        float f11;
        float f12;
        float f13;
        float topDecorationHeight;
        float fMax;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        View viewE;
        float f14;
        int i16;
        int i17;
        b bVar;
        float topDecorationHeight2;
        float bottomDecorationHeight;
        int i18;
        int leftDecorationWidth;
        int rightDecorationWidth;
        boolean z10;
        int iRound;
        int measuredHeight;
        int iRound2;
        int measuredHeight2;
        float f15;
        float f16;
        float f17;
        float f18;
        float leftDecorationWidth2;
        float fMax2;
        int i19;
        int i20;
        int i21;
        View viewE2;
        int i22;
        int i23;
        int i24;
        b bVar2;
        float leftDecorationWidth3;
        float rightDecorationWidth2;
        int topDecorationHeight3;
        int iRound3;
        int measuredWidth;
        int measuredHeight3;
        int i25;
        int i26;
        int i27;
        int i28 = cVar.f7002f;
        if (i28 != Integer.MIN_VALUE) {
            int i29 = cVar.f6998a;
            if (i29 < 0) {
                cVar.f7002f = i28 + i29;
            }
            u(vVar, cVar);
        }
        int i30 = cVar.f6998a;
        boolean zH = h();
        int i31 = i30;
        int i32 = 0;
        while (true) {
            if (i31 <= 0 && !this.f6976s.f6999b) {
                break;
            }
            List<na.c> list = this.f6972o;
            int i33 = cVar.d;
            if (!(i33 >= 0 && i33 < a0Var.b() && (i27 = cVar.f7000c) >= 0 && i27 < list.size())) {
                break;
            }
            na.c cVar2 = this.f6972o.get(cVar.f7000c);
            cVar.d = cVar2.f14868o;
            boolean zH2 = h();
            com.google.android.flexbox.a aVar = this.f6973p;
            Rect rect = G;
            a aVar2 = this.t;
            if (zH2) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int width = getWidth();
                int i34 = cVar.f7001e;
                if (cVar.f7005i == -1) {
                    i34 -= cVar2.f14860g;
                }
                int i35 = i34;
                int i36 = cVar.d;
                int i37 = this.f6967j;
                if (i37 == 0) {
                    f15 = paddingLeft;
                    f16 = width - paddingRight;
                } else if (i37 != 1) {
                    if (i37 == 2) {
                        float f19 = paddingLeft;
                        float f20 = (width - cVar2.f14858e) / 2.0f;
                        f15 = f19 + f20;
                        f16 = (width - paddingRight) - f20;
                    } else if (i37 == 3) {
                        f15 = paddingLeft;
                        int i38 = cVar2.f14861h;
                        f17 = (width - cVar2.f14858e) / (i38 != 1 ? i38 - 1 : 1.0f);
                        f16 = width - paddingRight;
                    } else if (i37 == 4) {
                        int i39 = cVar2.f14861h;
                        f17 = i39 != 0 ? (width - cVar2.f14858e) / i39 : 0.0f;
                        float f21 = paddingLeft;
                        float f22 = f17 / 2.0f;
                        f15 = f21 + f22;
                        f16 = (width - paddingRight) - f22;
                    } else {
                        if (i37 != 5) {
                            throw new IllegalStateException("Invalid justifyContent is set: " + this.f6967j);
                        }
                        int i40 = cVar2.f14861h;
                        f17 = i40 != 0 ? (width - cVar2.f14858e) / (i40 + 1) : 0.0f;
                        f15 = paddingLeft + f17;
                        f16 = (width - paddingRight) - f17;
                    }
                    float f23 = aVar2.d;
                    f18 = f15 - f23;
                    leftDecorationWidth2 = f16 - f23;
                    fMax2 = Math.max(f17, 0.0f);
                    i19 = cVar2.f14861h;
                    i20 = i36;
                    i21 = 0;
                    while (i20 < i36 + i19) {
                        viewE2 = e(i20);
                        if (viewE2 == null) {
                            i25 = i19;
                            i26 = i36;
                        } else {
                            int i41 = i19;
                            i22 = cVar.f7005i;
                            calculateItemDecorationsForChild(viewE2, rect);
                            int i42 = i36;
                            if (i22 == 1) {
                                addView(viewE2);
                            } else {
                                addView(viewE2, i21);
                                i21++;
                            }
                            int i43 = i21;
                            long j10 = aVar.d[i20];
                            i23 = (int) j10;
                            i24 = (int) (j10 >> 32);
                            bVar2 = (b) viewE2.getLayoutParams();
                            if (shouldMeasureChild(viewE2, i23, i24, bVar2)) {
                                viewE2.measure(i23, i24);
                            }
                            leftDecorationWidth3 = f18 + getLeftDecorationWidth(viewE2) + ((ViewGroup.MarginLayoutParams) bVar2).leftMargin;
                            rightDecorationWidth2 = leftDecorationWidth2 - (getRightDecorationWidth(viewE2) + ((ViewGroup.MarginLayoutParams) bVar2).rightMargin);
                            topDecorationHeight3 = getTopDecorationHeight(viewE2) + i35;
                            if (this.f6970m) {
                                iRound3 = Math.round(rightDecorationWidth2) - viewE2.getMeasuredWidth();
                                int iRound4 = Math.round(rightDecorationWidth2);
                                measuredHeight3 = viewE2.getMeasuredHeight() + topDecorationHeight3;
                                measuredWidth = iRound4;
                            } else {
                                iRound3 = Math.round(leftDecorationWidth3);
                                measuredWidth = viewE2.getMeasuredWidth() + Math.round(leftDecorationWidth3);
                                measuredHeight3 = viewE2.getMeasuredHeight() + topDecorationHeight3;
                            }
                            i25 = i41;
                            i26 = i42;
                            aVar.o(viewE2, cVar2, iRound3, topDecorationHeight3, measuredWidth, measuredHeight3);
                            float rightDecorationWidth3 = getRightDecorationWidth(viewE2) + viewE2.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) bVar2).rightMargin + fMax2 + leftDecorationWidth3;
                            leftDecorationWidth2 = rightDecorationWidth2 - ((getLeftDecorationWidth(viewE2) + (viewE2.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) bVar2).leftMargin)) + fMax2);
                            f18 = rightDecorationWidth3;
                            i21 = i43;
                        }
                        i20++;
                        i19 = i25;
                        i35 = i35;
                        i36 = i26;
                    }
                    cVar.f7000c += this.f6976s.f7005i;
                    i15 = cVar2.f14860g;
                    i14 = i32;
                } else {
                    int i44 = cVar2.f14858e;
                    f16 = i44 - paddingLeft;
                    f15 = (width - i44) + paddingRight;
                }
                f17 = 0.0f;
                float f24 = aVar2.d;
                f18 = f15 - f24;
                leftDecorationWidth2 = f16 - f24;
                fMax2 = Math.max(f17, 0.0f);
                i19 = cVar2.f14861h;
                i20 = i36;
                i21 = 0;
                while (i20 < i36 + i19) {
                    viewE2 = e(i20);
                    if (viewE2 == null) {
                        i25 = i19;
                        i26 = i36;
                    } else {
                        int i45 = i19;
                        i22 = cVar.f7005i;
                        calculateItemDecorationsForChild(viewE2, rect);
                        int i46 = i36;
                        if (i22 == 1) {
                            addView(viewE2);
                        } else {
                            addView(viewE2, i21);
                            i21++;
                        }
                        int i47 = i21;
                        long j11 = aVar.d[i20];
                        i23 = (int) j11;
                        i24 = (int) (j11 >> 32);
                        bVar2 = (b) viewE2.getLayoutParams();
                        if (shouldMeasureChild(viewE2, i23, i24, bVar2)) {
                            viewE2.measure(i23, i24);
                        }
                        leftDecorationWidth3 = f18 + getLeftDecorationWidth(viewE2) + ((ViewGroup.MarginLayoutParams) bVar2).leftMargin;
                        rightDecorationWidth2 = leftDecorationWidth2 - (getRightDecorationWidth(viewE2) + ((ViewGroup.MarginLayoutParams) bVar2).rightMargin);
                        topDecorationHeight3 = getTopDecorationHeight(viewE2) + i35;
                        if (this.f6970m) {
                            iRound3 = Math.round(rightDecorationWidth2) - viewE2.getMeasuredWidth();
                            int iRound5 = Math.round(rightDecorationWidth2);
                            measuredHeight3 = viewE2.getMeasuredHeight() + topDecorationHeight3;
                            measuredWidth = iRound5;
                        } else {
                            iRound3 = Math.round(leftDecorationWidth3);
                            measuredWidth = viewE2.getMeasuredWidth() + Math.round(leftDecorationWidth3);
                            measuredHeight3 = viewE2.getMeasuredHeight() + topDecorationHeight3;
                        }
                        i25 = i45;
                        i26 = i46;
                        aVar.o(viewE2, cVar2, iRound3, topDecorationHeight3, measuredWidth, measuredHeight3);
                        float rightDecorationWidth4 = getRightDecorationWidth(viewE2) + viewE2.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) bVar2).rightMargin + fMax2 + leftDecorationWidth3;
                        leftDecorationWidth2 = rightDecorationWidth2 - ((getLeftDecorationWidth(viewE2) + (viewE2.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) bVar2).leftMargin)) + fMax2);
                        f18 = rightDecorationWidth4;
                        i21 = i47;
                    }
                    i20++;
                    i19 = i25;
                    i35 = i35;
                    i36 = i26;
                }
                cVar.f7000c += this.f6976s.f7005i;
                i15 = cVar2.f14860g;
                i14 = i32;
            } else {
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int height = getHeight();
                int i48 = cVar.f7001e;
                if (cVar.f7005i == -1) {
                    int i49 = cVar2.f14860g;
                    i10 = i48 + i49;
                    i48 -= i49;
                } else {
                    i10 = i48;
                }
                int i50 = cVar.d;
                int i51 = this.f6967j;
                if (i51 == 0) {
                    f10 = paddingTop;
                    f11 = height - paddingBottom;
                } else if (i51 != 1) {
                    if (i51 == 2) {
                        float f25 = (height - cVar2.f14858e) / 2.0f;
                        f10 = paddingTop + f25;
                        f11 = (height - paddingBottom) - f25;
                    } else if (i51 == 3) {
                        f10 = paddingTop;
                        int i52 = cVar2.f14861h;
                        f12 = (height - cVar2.f14858e) / (i52 != 1 ? i52 - 1 : 1.0f);
                        f11 = height - paddingBottom;
                    } else if (i51 == 4) {
                        int i53 = cVar2.f14861h;
                        f12 = i53 != 0 ? (height - cVar2.f14858e) / i53 : 0.0f;
                        float f26 = f12 / 2.0f;
                        f10 = paddingTop + f26;
                        f11 = (height - paddingBottom) - f26;
                    } else {
                        if (i51 != 5) {
                            throw new IllegalStateException("Invalid justifyContent is set: " + this.f6967j);
                        }
                        int i54 = cVar2.f14861h;
                        f12 = i54 != 0 ? (height - cVar2.f14858e) / (i54 + 1) : 0.0f;
                        f10 = paddingTop + f12;
                        f11 = (height - paddingBottom) - f12;
                    }
                    float f27 = aVar2.d;
                    f13 = f10 - f27;
                    topDecorationHeight = f11 - f27;
                    fMax = Math.max(f12, 0.0f);
                    i11 = cVar2.f14861h;
                    i12 = i50;
                    i13 = 0;
                    while (i12 < i50 + i11) {
                        viewE = e(i12);
                        if (viewE == null) {
                            rect = rect;
                            f14 = fMax;
                        } else {
                            f14 = fMax;
                            long j12 = aVar.d[i12];
                            i16 = (int) j12;
                            i17 = (int) (j12 >> 32);
                            bVar = (b) viewE.getLayoutParams();
                            if (shouldMeasureChild(viewE, i16, i17, bVar)) {
                                viewE.measure(i16, i17);
                            }
                            topDecorationHeight2 = f13 + getTopDecorationHeight(viewE) + ((ViewGroup.MarginLayoutParams) bVar).topMargin;
                            bottomDecorationHeight = topDecorationHeight - (getBottomDecorationHeight(viewE) + ((ViewGroup.MarginLayoutParams) bVar).rightMargin);
                            i18 = cVar.f7005i;
                            calculateItemDecorationsForChild(viewE, rect);
                            if (i18 == 1) {
                                addView(viewE);
                            } else {
                                addView(viewE, i13);
                                i13++;
                            }
                            int i55 = i13;
                            leftDecorationWidth = getLeftDecorationWidth(viewE) + i48;
                            rightDecorationWidth = i10 - getRightDecorationWidth(viewE);
                            z10 = this.f6970m;
                            if (z10) {
                                if (this.f6971n) {
                                    leftDecorationWidth = rightDecorationWidth - viewE.getMeasuredWidth();
                                    iRound2 = Math.round(bottomDecorationHeight) - viewE.getMeasuredHeight();
                                    measuredHeight = Math.round(bottomDecorationHeight);
                                } else {
                                    leftDecorationWidth = rightDecorationWidth - viewE.getMeasuredWidth();
                                    iRound2 = Math.round(topDecorationHeight2);
                                    measuredHeight2 = viewE.getMeasuredHeight() + Math.round(topDecorationHeight2);
                                    rect = rect;
                                }
                                aVar.p(viewE, cVar2, z10, leftDecorationWidth, iRound2, rightDecorationWidth, measuredHeight2);
                                float bottomDecorationHeight2 = getBottomDecorationHeight(viewE) + viewE.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) bVar).topMargin + f14 + topDecorationHeight2;
                                topDecorationHeight = bottomDecorationHeight - ((getTopDecorationHeight(viewE) + (viewE.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin)) + f14);
                                i13 = i55;
                                f13 = bottomDecorationHeight2;
                            } else {
                                if (this.f6971n) {
                                    iRound = Math.round(bottomDecorationHeight) - viewE.getMeasuredHeight();
                                    rightDecorationWidth = viewE.getMeasuredWidth() + leftDecorationWidth;
                                    measuredHeight = Math.round(bottomDecorationHeight);
                                } else {
                                    iRound = Math.round(topDecorationHeight2);
                                    rightDecorationWidth = viewE.getMeasuredWidth() + leftDecorationWidth;
                                    measuredHeight = viewE.getMeasuredHeight() + Math.round(topDecorationHeight2);
                                }
                                iRound2 = iRound;
                            }
                            measuredHeight2 = measuredHeight;
                            aVar.p(viewE, cVar2, z10, leftDecorationWidth, iRound2, rightDecorationWidth, measuredHeight2);
                            float bottomDecorationHeight3 = getBottomDecorationHeight(viewE) + viewE.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) bVar).topMargin + f14 + topDecorationHeight2;
                            topDecorationHeight = bottomDecorationHeight - ((getTopDecorationHeight(viewE) + (viewE.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin)) + f14);
                            i13 = i55;
                            f13 = bottomDecorationHeight3;
                        }
                        i12++;
                        i11 = i11;
                        i32 = i32;
                        fMax = f14;
                        rect = rect;
                        i50 = i50;
                    }
                    i14 = i32;
                    cVar.f7000c += this.f6976s.f7005i;
                    i15 = cVar2.f14860g;
                } else {
                    int i56 = cVar2.f14858e;
                    float f28 = (height - i56) + paddingBottom;
                    f11 = i56 - paddingTop;
                    f10 = f28;
                }
                f12 = 0.0f;
                float f29 = aVar2.d;
                f13 = f10 - f29;
                topDecorationHeight = f11 - f29;
                fMax = Math.max(f12, 0.0f);
                i11 = cVar2.f14861h;
                i12 = i50;
                i13 = 0;
                while (i12 < i50 + i11) {
                    viewE = e(i12);
                    if (viewE == null) {
                        rect = rect;
                        f14 = fMax;
                    } else {
                        f14 = fMax;
                        long j13 = aVar.d[i12];
                        i16 = (int) j13;
                        i17 = (int) (j13 >> 32);
                        bVar = (b) viewE.getLayoutParams();
                        if (shouldMeasureChild(viewE, i16, i17, bVar)) {
                            viewE.measure(i16, i17);
                        }
                        topDecorationHeight2 = f13 + getTopDecorationHeight(viewE) + ((ViewGroup.MarginLayoutParams) bVar).topMargin;
                        bottomDecorationHeight = topDecorationHeight - (getBottomDecorationHeight(viewE) + ((ViewGroup.MarginLayoutParams) bVar).rightMargin);
                        i18 = cVar.f7005i;
                        calculateItemDecorationsForChild(viewE, rect);
                        if (i18 == 1) {
                            addView(viewE);
                        } else {
                            addView(viewE, i13);
                            i13++;
                        }
                        int i57 = i13;
                        leftDecorationWidth = getLeftDecorationWidth(viewE) + i48;
                        rightDecorationWidth = i10 - getRightDecorationWidth(viewE);
                        z10 = this.f6970m;
                        if (z10) {
                            if (this.f6971n) {
                                leftDecorationWidth = rightDecorationWidth - viewE.getMeasuredWidth();
                                iRound2 = Math.round(bottomDecorationHeight) - viewE.getMeasuredHeight();
                                measuredHeight = Math.round(bottomDecorationHeight);
                            } else {
                                leftDecorationWidth = rightDecorationWidth - viewE.getMeasuredWidth();
                                iRound2 = Math.round(topDecorationHeight2);
                                measuredHeight2 = viewE.getMeasuredHeight() + Math.round(topDecorationHeight2);
                                rect = rect;
                            }
                            aVar.p(viewE, cVar2, z10, leftDecorationWidth, iRound2, rightDecorationWidth, measuredHeight2);
                            float bottomDecorationHeight4 = getBottomDecorationHeight(viewE) + viewE.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) bVar).topMargin + f14 + topDecorationHeight2;
                            topDecorationHeight = bottomDecorationHeight - ((getTopDecorationHeight(viewE) + (viewE.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin)) + f14);
                            i13 = i57;
                            f13 = bottomDecorationHeight4;
                        } else {
                            if (this.f6971n) {
                                iRound = Math.round(bottomDecorationHeight) - viewE.getMeasuredHeight();
                                rightDecorationWidth = viewE.getMeasuredWidth() + leftDecorationWidth;
                                measuredHeight = Math.round(bottomDecorationHeight);
                            } else {
                                iRound = Math.round(topDecorationHeight2);
                                rightDecorationWidth = viewE.getMeasuredWidth() + leftDecorationWidth;
                                measuredHeight = viewE.getMeasuredHeight() + Math.round(topDecorationHeight2);
                            }
                            iRound2 = iRound;
                        }
                        measuredHeight2 = measuredHeight;
                        aVar.p(viewE, cVar2, z10, leftDecorationWidth, iRound2, rightDecorationWidth, measuredHeight2);
                        float bottomDecorationHeight5 = getBottomDecorationHeight(viewE) + viewE.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) bVar).topMargin + f14 + topDecorationHeight2;
                        topDecorationHeight = bottomDecorationHeight - ((getTopDecorationHeight(viewE) + (viewE.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin)) + f14);
                        i13 = i57;
                        f13 = bottomDecorationHeight5;
                    }
                    i12++;
                    i11 = i11;
                    i32 = i32;
                    fMax = f14;
                    rect = rect;
                    i50 = i50;
                }
                i14 = i32;
                cVar.f7000c += this.f6976s.f7005i;
                i15 = cVar2.f14860g;
            }
            i32 = i14 + i15;
            if (zH || !this.f6970m) {
                cVar.f7001e = (cVar2.f14860g * cVar.f7005i) + cVar.f7001e;
            } else {
                cVar.f7001e -= cVar2.f14860g * cVar.f7005i;
            }
            i31 -= cVar2.f14860g;
            i30 = i30;
        }
        int i58 = i30;
        int i59 = i32;
        int i60 = cVar.f6998a - i59;
        cVar.f6998a = i60;
        int i61 = cVar.f7002f;
        if (i61 != Integer.MIN_VALUE) {
            int i62 = i61 + i59;
            cVar.f7002f = i62;
            if (i60 < 0) {
                cVar.f7002f = i62 + i60;
            }
            u(vVar, cVar);
        }
        return i58 - cVar.f6998a;
    }

    public final View m(int i10) {
        View viewR = r(0, getChildCount(), i10);
        if (viewR == null) {
            return null;
        }
        int i11 = this.f6973p.f7011c[getPosition(viewR)];
        if (i11 == -1) {
            return null;
        }
        return n(viewR, this.f6972o.get(i11));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    public final View n(View view, na.c cVar) {
        boolean zH = h();
        int i10 = cVar.f14861h;
        for (int i11 = 1; i11 < i10; i11++) {
            View childAt = getChildAt(i11);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (!this.f6970m || zH) {
                    if (this.f6977u.e(view) > this.f6977u.e(childAt)) {
                        view = childAt;
                    }
                } else if (this.f6977u.b(view) < this.f6977u.b(childAt)) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final View o(int i10) {
        View viewR = r(getChildCount() - 1, -1, i10);
        if (viewR == null) {
            return null;
        }
        return p(viewR, this.f6972o.get(this.f6973p.f7011c[getPosition(viewR)]));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onAdapterChanged(RecyclerView.g gVar, RecyclerView.g gVar2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.D = (View) recyclerView.getParent();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.onDetachedFromWindow(recyclerView, vVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        super.onItemsAdded(recyclerView, i10, i11);
        y(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
        super.onItemsMoved(recyclerView, i10, i11, i12);
        y(Math.min(i10, i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        super.onItemsRemoved(recyclerView, i10, i11);
        y(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onItemsUpdated(RecyclerView recyclerView, int i10, int i11) {
        super.onItemsUpdated(recyclerView, i10, i11);
        y(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
        super.onItemsUpdated(recyclerView, i10, i11, obj);
        y(i10);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0170  */
    /* JADX WARN: Code duplicated, block: B:107:0x0184  */
    /* JADX WARN: Code duplicated, block: B:168:0x025f  */
    /* JADX WARN: Code duplicated, block: B:195:0x02d6 A[PHI: r9 r12
  0x02d6: PHI (r9v4 boolean) = (r9v2 boolean), (r9v13 boolean) binds: [B:193:0x02c9, B:185:0x02af] A[DONT_GENERATE, DONT_INLINE]
  0x02d6: PHI (r12v12 com.google.android.flexbox.FlexboxLayoutManager$c) = (r12v11 com.google.android.flexbox.FlexboxLayoutManager$c), (r12v15 com.google.android.flexbox.FlexboxLayoutManager$c) binds: [B:193:0x02c9, B:185:0x02af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x0061  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:83:0x0105  */
    /* JADX WARN: Code duplicated, block: B:85:0x0114  */
    /* JADX WARN: Code duplicated, block: B:86:0x0120  */
    /* JADX WARN: Code duplicated, block: B:88:0x012f  */
    /* JADX WARN: Code duplicated, block: B:89:0x013a  */
    /* JADX WARN: Code duplicated, block: B:91:0x013e  */
    /* JADX WARN: Code duplicated, block: B:92:0x014c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0155  */
    /* JADX WARN: Code duplicated, block: B:96:0x015b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0167  */
    /* JADX WARN: Code duplicated, block: B:99:0x0169  */
    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onLayoutChildren(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        boolean z10;
        boolean z11;
        int iE;
        int iB;
        int i10;
        int iK;
        View viewFindViewByPosition;
        boolean z12;
        int iE2;
        boolean z13;
        c cVar;
        int i11;
        int i12;
        a aVar;
        int i13;
        int i14;
        List<na.c> list;
        int i15;
        boolean z14;
        int i16;
        int i17;
        this.f6974q = vVar;
        this.f6975r = a0Var;
        int iB2 = a0Var.b();
        if (iB2 == 0 && a0Var.f3937g) {
            return;
        }
        int layoutDirection = getLayoutDirection();
        int i18 = this.f6965h;
        if (i18 != 0) {
            if (i18 == 1) {
                this.f6970m = layoutDirection != 1;
                boolean z15 = this.f6966i == 2;
                this.f6971n = z15;
            } else if (i18 == 2) {
                boolean z16 = layoutDirection == 1;
                this.f6970m = z16;
                if (this.f6966i == 2) {
                    this.f6970m = !z16;
                }
            } else if (i18 != 3) {
                this.f6970m = false;
            } else {
                boolean z17 = layoutDirection == 1;
                this.f6970m = z17;
                if (this.f6966i == 2) {
                    this.f6970m = !z17;
                }
                this.f6971n = true;
            }
            this.f6971n = z15;
        } else {
            this.f6970m = layoutDirection == 1;
            if (this.f6966i == 2) {
            }
            this.f6971n = z15;
        }
        k();
        if (this.f6976s == null) {
            this.f6976s = new c();
        }
        com.google.android.flexbox.a aVar2 = this.f6973p;
        aVar2.j(iB2);
        aVar2.k(iB2);
        aVar2.i(iB2);
        this.f6976s.f7006j = false;
        d dVar = this.f6979w;
        if (dVar != null) {
            int i19 = dVar.f7007a;
            if (i19 >= 0 && i19 < iB2) {
                this.x = i19;
            }
        }
        a aVar3 = this.t;
        if (!aVar3.f6986f || this.x != -1 || dVar != null) {
            a.b(aVar3);
            d dVar2 = this.f6979w;
            if (a0Var.f3937g || (i10 = this.x) == -1) {
                z10 = false;
            } else if (i10 < 0 || i10 >= a0Var.b()) {
                this.x = -1;
                this.f6980y = Integer.MIN_VALUE;
                z10 = false;
            } else {
                int i20 = this.x;
                aVar3.f6982a = i20;
                aVar3.f6983b = aVar2.f7011c[i20];
                d dVar3 = this.f6979w;
                if (dVar3 != null) {
                    int iB3 = a0Var.b();
                    int i21 = dVar3.f7007a;
                    if (i21 >= 0 && i21 < iB3) {
                        aVar3.f6984c = this.f6977u.k() + dVar2.f7008b;
                        aVar3.f6987g = true;
                        aVar3.f6983b = -1;
                    } else if (this.f6980y == Integer.MIN_VALUE) {
                        viewFindViewByPosition = findViewByPosition(this.x);
                        if (viewFindViewByPosition != null) {
                            if (this.f6977u.c(viewFindViewByPosition) > this.f6977u.l()) {
                                if (this.f6977u.e(viewFindViewByPosition) - this.f6977u.k() < 0) {
                                    aVar3.f6984c = this.f6977u.k();
                                    aVar3.f6985e = false;
                                } else if (this.f6977u.g() - this.f6977u.b(viewFindViewByPosition) < 0) {
                                    aVar3.f6984c = this.f6977u.g();
                                    aVar3.f6985e = true;
                                } else {
                                    if (aVar3.f6985e) {
                                        iE2 = this.f6977u.m() + this.f6977u.b(viewFindViewByPosition);
                                    } else {
                                        iE2 = this.f6977u.e(viewFindViewByPosition);
                                    }
                                    aVar3.f6984c = iE2;
                                }
                            }
                        } else if (getChildCount() > 0) {
                            if (this.x < getPosition(getChildAt(0))) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            aVar3.f6985e = z12;
                        }
                        a.a(aVar3);
                    } else {
                        if (h() && this.f6970m) {
                            iK = this.f6980y - this.f6977u.h();
                        } else {
                            iK = this.f6977u.k() + this.f6980y;
                        }
                        aVar3.f6984c = iK;
                    }
                } else if (this.f6980y == Integer.MIN_VALUE) {
                    viewFindViewByPosition = findViewByPosition(this.x);
                    if (viewFindViewByPosition != null) {
                        if (this.f6977u.c(viewFindViewByPosition) > this.f6977u.l()) {
                            if (this.f6977u.e(viewFindViewByPosition) - this.f6977u.k() < 0) {
                                aVar3.f6984c = this.f6977u.k();
                                aVar3.f6985e = false;
                            } else if (this.f6977u.g() - this.f6977u.b(viewFindViewByPosition) < 0) {
                                aVar3.f6984c = this.f6977u.g();
                                aVar3.f6985e = true;
                            } else {
                                if (aVar3.f6985e) {
                                    iE2 = this.f6977u.m() + this.f6977u.b(viewFindViewByPosition);
                                } else {
                                    iE2 = this.f6977u.e(viewFindViewByPosition);
                                }
                                aVar3.f6984c = iE2;
                            }
                        }
                    } else if (getChildCount() > 0) {
                        if (this.x < getPosition(getChildAt(0))) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        aVar3.f6985e = z12;
                    }
                    a.a(aVar3);
                } else {
                    if (h()) {
                        iK = this.f6977u.k() + this.f6980y;
                    } else {
                        iK = this.f6977u.k() + this.f6980y;
                    }
                    aVar3.f6984c = iK;
                }
                z10 = true;
            }
            if (!z10) {
                if (getChildCount() != 0) {
                    View viewO = aVar3.f6985e ? o(a0Var.b()) : m(a0Var.b());
                    if (viewO != null) {
                        FlexboxLayoutManager flexboxLayoutManager = FlexboxLayoutManager.this;
                        t tVar = flexboxLayoutManager.f6966i == 0 ? flexboxLayoutManager.f6978v : flexboxLayoutManager.f6977u;
                        if (flexboxLayoutManager.h() || !flexboxLayoutManager.f6970m) {
                            if (aVar3.f6985e) {
                                iB = tVar.b(viewO);
                                iE = tVar.m() + iB;
                            } else {
                                iE = tVar.e(viewO);
                            }
                        } else if (aVar3.f6985e) {
                            iB = tVar.e(viewO);
                            iE = tVar.m() + iB;
                        } else {
                            iE = tVar.b(viewO);
                        }
                        aVar3.f6984c = iE;
                        int position = flexboxLayoutManager.getPosition(viewO);
                        aVar3.f6982a = position;
                        aVar3.f6987g = false;
                        int[] iArr = flexboxLayoutManager.f6973p.f7011c;
                        if (position == -1) {
                            position = 0;
                        }
                        int i22 = iArr[position];
                        if (i22 == -1) {
                            i22 = 0;
                        }
                        aVar3.f6983b = i22;
                        int size = flexboxLayoutManager.f6972o.size();
                        int i23 = aVar3.f6983b;
                        if (size > i23) {
                            aVar3.f6982a = flexboxLayoutManager.f6972o.get(i23).f14868o;
                        }
                        if (!a0Var.f3937g && supportsPredictiveItemAnimations()) {
                            if (this.f6977u.e(viewO) >= this.f6977u.g() || this.f6977u.b(viewO) < this.f6977u.k()) {
                                aVar3.f6984c = aVar3.f6985e ? this.f6977u.g() : this.f6977u.k();
                            }
                        }
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                } else {
                    z11 = false;
                }
                if (!z11) {
                    a.a(aVar3);
                    aVar3.f6982a = 0;
                    aVar3.f6983b = 0;
                }
            }
            aVar3.f6986f = true;
        }
        detachAndScrapAttachedViews(vVar);
        if (aVar3.f6985e) {
            A(aVar3, false, true);
        } else {
            z(aVar3, false, true);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        boolean zH = h();
        Context context = this.C;
        if (zH) {
            int i24 = this.f6981z;
            z13 = (i24 == Integer.MIN_VALUE || i24 == width) ? false : true;
            cVar = this.f6976s;
            if (cVar.f6999b) {
                i11 = context.getResources().getDisplayMetrics().heightPixels;
            } else {
                i11 = cVar.f6998a;
            }
        } else {
            int i25 = this.A;
            z13 = (i25 == Integer.MIN_VALUE || i25 == height) ? false : true;
            cVar = this.f6976s;
            if (cVar.f6999b) {
                i11 = context.getResources().getDisplayMetrics().widthPixels;
            } else {
                i11 = cVar.f6998a;
            }
        }
        int i26 = i11;
        this.f6981z = width;
        this.A = height;
        int i27 = this.E;
        com.google.android.flexbox.a.C0068a c0068a = this.F;
        if (i27 != -1 || (this.x == -1 && !z13)) {
            int iMin = i27 != -1 ? Math.min(i27, aVar3.f6982a) : aVar3.f6982a;
            c0068a.f7013a = null;
            c0068a.f7014b = 0;
            if (h()) {
                if (this.f6972o.size() > 0) {
                    aVar2.d(iMin, this.f6972o);
                    i13 = aVar3.f6982a;
                    i15 = iMakeMeasureSpec;
                    list = this.f6972o;
                    i14 = iMakeMeasureSpec2;
                    i12 = iMakeMeasureSpec2;
                    aVar2.b(c0068a, i15, i14, i26, iMin, i13, list);
                    aVar = aVar3;
                } else {
                    aVar2.i(iB2);
                    this.f6973p.b(this.F, iMakeMeasureSpec, iMakeMeasureSpec2, i26, 0, -1, this.f6972o);
                    i12 = iMakeMeasureSpec2;
                    aVar = aVar3;
                }
            } else if (this.f6972o.size() > 0) {
                aVar2.d(iMin, this.f6972o);
                i13 = aVar3.f6982a;
                i14 = iMakeMeasureSpec;
                list = this.f6972o;
                i15 = iMakeMeasureSpec2;
                i12 = iMakeMeasureSpec2;
                aVar2.b(c0068a, i15, i14, i26, iMin, i13, list);
                aVar = aVar3;
            } else {
                i12 = iMakeMeasureSpec2;
                aVar = aVar3;
                aVar2.i(iB2);
                this.f6973p.b(this.F, i12, iMakeMeasureSpec, i26, 0, -1, this.f6972o);
            }
            this.f6972o = c0068a.f7013a;
            aVar2.h(iMakeMeasureSpec, i12, iMin);
            aVar2.u(iMin);
        } else {
            if (!aVar3.f6985e) {
                this.f6972o.clear();
                c0068a.f7013a = null;
                c0068a.f7014b = 0;
                boolean zH2 = h();
                com.google.android.flexbox.a aVar4 = this.f6973p;
                com.google.android.flexbox.a.C0068a c0068a2 = this.F;
                if (zH2) {
                    aVar4.b(c0068a2, iMakeMeasureSpec, iMakeMeasureSpec2, i26, 0, aVar3.f6982a, this.f6972o);
                } else {
                    aVar4.b(c0068a2, iMakeMeasureSpec2, iMakeMeasureSpec, i26, 0, aVar3.f6982a, this.f6972o);
                }
                this.f6972o = c0068a.f7013a;
                aVar2.h(iMakeMeasureSpec, iMakeMeasureSpec2, 0);
                aVar2.u(0);
                int i28 = aVar2.f7011c[aVar3.f6982a];
                aVar3.f6983b = i28;
                this.f6976s.f7000c = i28;
            }
            aVar = aVar3;
        }
        if (aVar.f6985e) {
            l(vVar, a0Var, this.f6976s);
            i17 = this.f6976s.f7001e;
            z14 = true;
            z(aVar, true, false);
            l(vVar, a0Var, this.f6976s);
            i16 = this.f6976s.f7001e;
        } else {
            z14 = true;
            l(vVar, a0Var, this.f6976s);
            i16 = this.f6976s.f7001e;
            A(aVar, true, false);
            l(vVar, a0Var, this.f6976s);
            i17 = this.f6976s.f7001e;
        }
        if (getChildCount() > 0) {
            if (aVar.f6985e) {
                fixLayoutStartGap(fixLayoutEndGap(i16, vVar, a0Var, z14) + i17, vVar, a0Var, false);
            } else {
                fixLayoutEndGap(fixLayoutStartGap(i17, vVar, a0Var, z14) + i16, vVar, a0Var, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onLayoutCompleted(RecyclerView.a0 a0Var) {
        super.onLayoutCompleted(a0Var);
        this.f6979w = null;
        this.x = -1;
        this.f6980y = Integer.MIN_VALUE;
        this.E = -1;
        a.b(this.t);
        this.B.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof d) {
            this.f6979w = (d) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final Parcelable onSaveInstanceState() {
        d dVar = this.f6979w;
        if (dVar != null) {
            return new d(dVar);
        }
        d dVar2 = new d();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            dVar2.f7007a = getPosition(childAt);
            dVar2.f7008b = this.f6977u.e(childAt) - this.f6977u.k();
        } else {
            dVar2.f7007a = -1;
        }
        return dVar2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    public final View p(View view, na.c cVar) {
        boolean zH = h();
        int childCount = (getChildCount() - cVar.f14861h) - 1;
        for (int childCount2 = getChildCount() - 2; childCount2 > childCount; childCount2--) {
            View childAt = getChildAt(childCount2);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (!this.f6970m || zH) {
                    if (this.f6977u.b(view) < this.f6977u.b(childAt)) {
                        view = childAt;
                    }
                } else if (this.f6977u.e(view) > this.f6977u.e(childAt)) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final View q(int i10, int i11) {
        int i12 = i11 > i10 ? 1 : -1;
        while (i10 != i11) {
            View childAt = getChildAt(i10);
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            int decoratedLeft = getDecoratedLeft(childAt) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) childAt.getLayoutParams())).leftMargin;
            int decoratedTop = getDecoratedTop(childAt) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) childAt.getLayoutParams())).topMargin;
            int decoratedRight = getDecoratedRight(childAt) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) childAt.getLayoutParams())).rightMargin;
            int decoratedBottom = getDecoratedBottom(childAt) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) childAt.getLayoutParams())).bottomMargin;
            boolean z10 = false;
            boolean z11 = decoratedLeft >= width || decoratedRight >= paddingLeft;
            boolean z12 = decoratedTop >= height || decoratedBottom >= paddingTop;
            if (z11 && z12) {
                z10 = true;
            }
            if (z10) {
                return childAt;
            }
            i10 += i12;
        }
        return null;
    }

    public final View r(int i10, int i11, int i12) {
        k();
        if (this.f6976s == null) {
            this.f6976s = new c();
        }
        int iK = this.f6977u.k();
        int iG = this.f6977u.g();
        int i13 = i11 > i10 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i10 != i11) {
            View childAt = getChildAt(i10);
            int position = getPosition(childAt);
            if (position >= 0 && position < i12) {
                if (((RecyclerView.p) childAt.getLayoutParams()).t()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.f6977u.e(childAt) >= iK && this.f6977u.b(childAt) <= iG) {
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

    /* JADX WARN: Code duplicated, block: B:77:0x01de  */
    public final int s(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int i11;
        c cVar;
        int iB;
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        k();
        this.f6976s.f7006j = true;
        boolean z10 = !h() && this.f6970m;
        int i12 = (!z10 ? i10 > 0 : i10 < 0) ? -1 : 1;
        int iAbs = Math.abs(i10);
        this.f6976s.f7005i = i12;
        boolean zH = h();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        boolean z11 = !zH && this.f6970m;
        com.google.android.flexbox.a aVar = this.f6973p;
        if (i12 == 1) {
            View childAt = getChildAt(getChildCount() - 1);
            this.f6976s.f7001e = this.f6977u.b(childAt);
            int position = getPosition(childAt);
            View viewP = p(childAt, this.f6972o.get(aVar.f7011c[position]));
            c cVar2 = this.f6976s;
            cVar2.f7004h = 1;
            int i13 = position + 1;
            cVar2.d = i13;
            int[] iArr = aVar.f7011c;
            if (iArr.length <= i13) {
                cVar2.f7000c = -1;
            } else {
                cVar2.f7000c = iArr[i13];
            }
            if (z11) {
                cVar2.f7001e = this.f6977u.e(viewP);
                this.f6976s.f7002f = this.f6977u.k() + (-this.f6977u.e(viewP));
                cVar = this.f6976s;
                iB = cVar.f7002f;
                if (iB < 0) {
                    iB = 0;
                }
            } else {
                cVar2.f7001e = this.f6977u.b(viewP);
                cVar = this.f6976s;
                iB = this.f6977u.b(viewP) - this.f6977u.g();
            }
            cVar.f7002f = iB;
            int i14 = this.f6976s.f7000c;
            if ((i14 == -1 || i14 > this.f6972o.size() - 1) && this.f6976s.d <= getFlexItemCount()) {
                c cVar3 = this.f6976s;
                int i15 = iAbs - cVar3.f7002f;
                com.google.android.flexbox.a.C0068a c0068a = this.F;
                c0068a.f7013a = null;
                c0068a.f7014b = 0;
                if (i15 > 0) {
                    com.google.android.flexbox.a aVar2 = this.f6973p;
                    if (zH) {
                        aVar2.b(c0068a, iMakeMeasureSpec, iMakeMeasureSpec2, i15, cVar3.d, -1, this.f6972o);
                    } else {
                        aVar2.b(c0068a, iMakeMeasureSpec2, iMakeMeasureSpec, i15, cVar3.d, -1, this.f6972o);
                    }
                    aVar.h(iMakeMeasureSpec, iMakeMeasureSpec2, this.f6976s.d);
                    aVar.u(this.f6976s.d);
                }
            }
        } else {
            View childAt2 = getChildAt(0);
            this.f6976s.f7001e = this.f6977u.e(childAt2);
            int position2 = getPosition(childAt2);
            View viewN = n(childAt2, this.f6972o.get(aVar.f7011c[position2]));
            c cVar4 = this.f6976s;
            cVar4.f7004h = 1;
            int i16 = aVar.f7011c[position2];
            if (i16 == -1) {
                i16 = 0;
            }
            if (i16 > 0) {
                this.f6976s.d = position2 - this.f6972o.get(i16 - 1).f14861h;
            } else {
                cVar4.d = -1;
            }
            c cVar5 = this.f6976s;
            cVar5.f7000c = i16 > 0 ? i16 - 1 : 0;
            t tVar = this.f6977u;
            if (z11) {
                cVar5.f7001e = tVar.b(viewN);
                this.f6976s.f7002f = this.f6977u.b(viewN) - this.f6977u.g();
                c cVar6 = this.f6976s;
                int i17 = cVar6.f7002f;
                if (i17 < 0) {
                    i17 = 0;
                }
                cVar6.f7002f = i17;
            } else {
                cVar5.f7001e = tVar.e(viewN);
                this.f6976s.f7002f = this.f6977u.k() + (-this.f6977u.e(viewN));
            }
        }
        c cVar7 = this.f6976s;
        int i18 = cVar7.f7002f;
        cVar7.f6998a = iAbs - i18;
        int iL = l(vVar, a0Var, cVar7) + i18;
        if (iL < 0) {
            return 0;
        }
        if (z10) {
            if (iAbs > iL) {
                i11 = (-i12) * iL;
            } else {
                i11 = i10;
            }
        } else if (iAbs > iL) {
            i11 = i12 * iL;
        } else {
            i11 = i10;
        }
        this.f6977u.p(-i11);
        this.f6976s.f7003g = i11;
        return i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int scrollHorizontallyBy(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (!h() || (this.f6966i == 0 && h())) {
            int iS = s(i10, vVar, a0Var);
            this.B.clear();
            return iS;
        }
        int iT = t(i10);
        this.t.d += iT;
        this.f6978v.p(-iT);
        return iT;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void scrollToPosition(int i10) {
        this.x = i10;
        this.f6980y = Integer.MIN_VALUE;
        d dVar = this.f6979w;
        if (dVar != null) {
            dVar.f7007a = -1;
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int scrollVerticallyBy(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (h() || (this.f6966i == 0 && !h())) {
            int iS = s(i10, vVar, a0Var);
            this.B.clear();
            return iS;
        }
        int iT = t(i10);
        this.t.d += iT;
        this.f6978v.p(-iT);
        return iT;
    }

    @Override // na.a
    public final void setFlexLines(List<na.c> list) {
        this.f6972o = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i10) {
        o oVar = new o(recyclerView.getContext());
        oVar.setTargetPosition(i10);
        startSmoothScroll(oVar);
    }

    public final int t(int i10) {
        int i11;
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        k();
        boolean zH = h();
        View view = this.D;
        int width = zH ? view.getWidth() : view.getHeight();
        int width2 = zH ? getWidth() : getHeight();
        boolean z10 = getLayoutDirection() == 1;
        a aVar = this.t;
        if (z10) {
            int iAbs = Math.abs(i10);
            if (i10 < 0) {
                return -Math.min((width2 + aVar.d) - width, iAbs);
            }
            i11 = aVar.d;
            if (i11 + i10 <= 0) {
                return i10;
            }
        } else {
            if (i10 > 0) {
                return Math.min((width2 - aVar.d) - width, i10);
            }
            i11 = aVar.d;
            if (i11 + i10 >= 0) {
                return i10;
            }
        }
        return -i11;
    }

    public final void u(RecyclerView.v vVar, c cVar) {
        int childCount;
        if (cVar.f7006j) {
            int i10 = cVar.f7005i;
            int i11 = -1;
            com.google.android.flexbox.a aVar = this.f6973p;
            if (i10 != -1) {
                if (cVar.f7002f >= 0 && (childCount = getChildCount()) != 0) {
                    int i12 = aVar.f7011c[getPosition(getChildAt(0))];
                    if (i12 == -1) {
                        return;
                    }
                    na.c cVar2 = this.f6972o.get(i12);
                    for (int i13 = 0; i13 < childCount; i13++) {
                        View childAt = getChildAt(i13);
                        int i14 = cVar.f7002f;
                        if (!(h() || !this.f6970m ? this.f6977u.b(childAt) <= i14 : this.f6977u.f() - this.f6977u.e(childAt) <= i14)) {
                            break;
                        }
                        if (cVar2.f14869p == getPosition(childAt)) {
                            if (i12 >= this.f6972o.size() - 1) {
                                i11 = i13;
                                break;
                            } else {
                                i12 += cVar.f7005i;
                                cVar2 = this.f6972o.get(i12);
                                i11 = i13;
                            }
                        }
                    }
                    while (i11 >= 0) {
                        removeAndRecycleViewAt(i11, vVar);
                        i11--;
                    }
                    return;
                }
                return;
            }
            if (cVar.f7002f < 0) {
                return;
            }
            this.f6977u.f();
            int childCount2 = getChildCount();
            if (childCount2 == 0) {
                return;
            }
            int i15 = childCount2 - 1;
            int i16 = aVar.f7011c[getPosition(getChildAt(i15))];
            if (i16 == -1) {
                return;
            }
            na.c cVar3 = this.f6972o.get(i16);
            for (int i17 = i15; i17 >= 0; i17--) {
                View childAt2 = getChildAt(i17);
                int i18 = cVar.f7002f;
                if (!(h() || !this.f6970m ? this.f6977u.e(childAt2) >= this.f6977u.f() - i18 : this.f6977u.b(childAt2) <= i18)) {
                    break;
                }
                if (cVar3.f14868o == getPosition(childAt2)) {
                    if (i16 <= 0) {
                        childCount2 = i17;
                        break;
                    } else {
                        i16 += cVar.f7005i;
                        cVar3 = this.f6972o.get(i16);
                        childCount2 = i17;
                    }
                }
            }
            while (i15 >= childCount2) {
                removeAndRecycleViewAt(i15, vVar);
                i15--;
            }
        }
    }

    public final void v() {
        int heightMode = h() ? getHeightMode() : getWidthMode();
        this.f6976s.f6999b = heightMode == 0 || heightMode == Integer.MIN_VALUE;
    }

    public final void w(int i10) {
        if (this.f6965h != i10) {
            removeAllViews();
            this.f6965h = i10;
            this.f6977u = null;
            this.f6978v = null;
            this.f6972o.clear();
            a aVar = this.t;
            a.b(aVar);
            aVar.d = 0;
            requestLayout();
        }
    }

    public final void x(int i10) {
        int i11 = this.f6966i;
        if (i11 != 1) {
            if (i11 == 0) {
                removeAllViews();
                this.f6972o.clear();
                a aVar = this.t;
                a.b(aVar);
                aVar.d = 0;
            }
            this.f6966i = 1;
            this.f6977u = null;
            this.f6978v = null;
            requestLayout();
        }
    }

    public final void y(int i10) {
        View viewQ = q(getChildCount() - 1, -1);
        if (i10 >= (viewQ != null ? getPosition(viewQ) : -1)) {
            return;
        }
        int childCount = getChildCount();
        com.google.android.flexbox.a aVar = this.f6973p;
        aVar.j(childCount);
        aVar.k(childCount);
        aVar.i(childCount);
        if (i10 >= aVar.f7011c.length) {
            return;
        }
        this.E = i10;
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        this.x = getPosition(childAt);
        if (h() || !this.f6970m) {
            this.f6980y = this.f6977u.e(childAt) - this.f6977u.k();
        } else {
            this.f6980y = this.f6977u.h() + this.f6977u.b(childAt);
        }
    }

    public final void z(a aVar, boolean z10, boolean z11) {
        c cVar;
        int iG;
        int paddingRight;
        int i10;
        if (z11) {
            v();
        } else {
            this.f6976s.f6999b = false;
        }
        if (h() || !this.f6970m) {
            cVar = this.f6976s;
            iG = this.f6977u.g();
            paddingRight = aVar.f6984c;
        } else {
            cVar = this.f6976s;
            iG = aVar.f6984c;
            paddingRight = getPaddingRight();
        }
        cVar.f6998a = iG - paddingRight;
        c cVar2 = this.f6976s;
        cVar2.d = aVar.f6982a;
        cVar2.f7004h = 1;
        cVar2.f7005i = 1;
        cVar2.f7001e = aVar.f6984c;
        cVar2.f7002f = Integer.MIN_VALUE;
        cVar2.f7000c = aVar.f6983b;
        if (!z10 || this.f6972o.size() <= 1 || (i10 = aVar.f6983b) < 0 || i10 >= this.f6972o.size() - 1) {
            return;
        }
        na.c cVar3 = this.f6972o.get(aVar.f6983b);
        c cVar4 = this.f6976s;
        cVar4.f7000c++;
        cVar4.d += cVar3.f14861h;
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        int i12;
        a aVar = new a();
        this.t = aVar;
        this.x = -1;
        this.f6980y = Integer.MIN_VALUE;
        this.f6981z = Integer.MIN_VALUE;
        this.A = Integer.MIN_VALUE;
        this.B = new SparseArray<>();
        this.E = -1;
        this.F = new com.google.android.flexbox.a.C0068a();
        RecyclerView.o.d properties = RecyclerView.o.getProperties(context, attributeSet, i10, i11);
        int i13 = properties.f3965a;
        if (i13 != 0) {
            if (i13 == 1) {
                i12 = properties.f3967c ? 3 : 2;
                w(i12);
            }
        } else if (properties.f3967c) {
            w(1);
        } else {
            i12 = 0;
            w(i12);
        }
        x(1);
        if (this.f6968k != 4) {
            removeAllViews();
            this.f6972o.clear();
            a.b(aVar);
            aVar.d = 0;
            this.f6968k = 4;
            requestLayout();
        }
        setAutoMeasureEnabled(true);
        this.C = context;
    }
}
