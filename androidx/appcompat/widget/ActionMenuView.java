package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements androidx.appcompat.view.menu.g.b, androidx.appcompat.view.menu.n {
    public e A;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public androidx.appcompat.view.menu.g f1944p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Context f1945q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1946r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1947s;
    public androidx.appcompat.widget.c t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public androidx.appcompat.view.menu.m.a f1948u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public androidx.appcompat.view.menu.g.a f1949v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1950w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f1951y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f1952z;

    public interface a {
        boolean a();

        boolean c();
    }

    public static class b implements androidx.appcompat.view.menu.m.a {
        @Override // androidx.appcompat.view.menu.m.a
        public final void b(androidx.appcompat.view.menu.g gVar, boolean z10) {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public final boolean c(androidx.appcompat.view.menu.g gVar) {
            return false;
        }
    }

    public static class c extends LinearLayoutCompat.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f1953c;

        @ViewDebug.ExportedProperty
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f1954e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f1955f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f1956g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f1957h;

        public c() {
            super(-2, -2);
            this.f1953c = false;
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(c cVar) {
            super(cVar);
            this.f1953c = cVar.f1953c;
        }
    }

    public class d implements androidx.appcompat.view.menu.g.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public final boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            e eVar = ActionMenuView.this.A;
            if (eVar == null) {
                return false;
            }
            Toolbar.f fVar = Toolbar.this.G;
            return fVar != null ? b0.s.this.f4634c.onMenuItemSelected(0, menuItem) : false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public final void b(androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.g.a aVar = ActionMenuView.this.f1949v;
            if (aVar != null) {
                aVar.b(gVar);
            }
        }
    }

    public interface e {
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f1951y = (int) (56.0f * f10);
        this.f1952z = (int) (f10 * 4.0f);
        this.f1945q = context;
        this.f1946r = 0;
    }

    public static c j(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            c cVar = new c();
            cVar.f2047b = 16;
            return cVar;
        }
        c cVar2 = layoutParams instanceof c ? new c((c) layoutParams) : new c(layoutParams);
        if (cVar2.f2047b <= 0) {
            cVar2.f2047b = 16;
        }
        return cVar2;
    }

    @Override // androidx.appcompat.view.menu.g.b
    public final boolean a(androidx.appcompat.view.menu.i iVar) {
        return this.f1944p.q(iVar, null, 0);
    }

    @Override // androidx.appcompat.view.menu.n
    public final void b(androidx.appcompat.view.menu.g gVar) {
        this.f1944p = gVar;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: f */
    public final LinearLayoutCompat.a generateDefaultLayoutParams() {
        c cVar = new c();
        cVar.f2047b = 16;
        return cVar;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: g */
    public final LinearLayoutCompat.a generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        c cVar = new c();
        cVar.f2047b = 16;
        return cVar;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return j(layoutParams);
    }

    public Menu getMenu() {
        if (this.f1944p == null) {
            Context context = getContext();
            androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(context);
            this.f1944p = gVar;
            gVar.f1809e = new d();
            androidx.appcompat.widget.c cVar = new androidx.appcompat.widget.c(context);
            this.t = cVar;
            cVar.f2232m = true;
            cVar.f2233n = true;
            androidx.appcompat.view.menu.m.a bVar = this.f1948u;
            if (bVar == null) {
                bVar = new b();
            }
            cVar.f1759e = bVar;
            this.f1944p.b(cVar, this.f1945q);
            androidx.appcompat.widget.c cVar2 = this.t;
            cVar2.f1762h = this;
            this.f1944p = cVar2.f1758c;
        }
        return this.f1944p;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        androidx.appcompat.widget.c cVar = this.t;
        androidx.appcompat.widget.c.d dVar = cVar.f2229j;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (cVar.f2231l) {
            return cVar.f2230k;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f1946r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: h */
    public final /* bridge */ /* synthetic */ LinearLayoutCompat.a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return j(layoutParams);
    }

    public final boolean k(int i10) {
        boolean zA = false;
        if (i10 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i10 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i10);
        if (i10 < getChildCount() && (childAt instanceof a)) {
            zA = false | ((a) childAt).a();
        }
        return (i10 <= 0 || !(childAt2 instanceof a)) ? zA : zA | ((a) childAt2).c();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.widget.c cVar = this.t;
        if (cVar != null) {
            cVar.c(false);
            if (this.t.m()) {
                this.t.i();
                this.t.o();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        androidx.appcompat.widget.c cVar = this.t;
        if (cVar != null) {
            cVar.i();
            androidx.appcompat.widget.c.a aVar = cVar.f2239u;
            if (aVar == null || !aVar.b()) {
                return;
            }
            aVar.f1871j.dismiss();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int width;
        int paddingLeft;
        if (!this.f1950w) {
            super.onLayout(z10, i10, i11, i12, i13);
            return;
        }
        int childCount = getChildCount();
        int i14 = (i13 - i11) / 2;
        int dividerWidth = getDividerWidth();
        int i15 = i12 - i10;
        int paddingRight = (i15 - getPaddingRight()) - getPaddingLeft();
        boolean zA = i1.a(this);
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f1953c) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (k(i18)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zA) {
                        paddingLeft = getPaddingLeft() + ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) cVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i19 = i14 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i19, width, measuredHeight + i19);
                    paddingRight -= measuredWidth;
                    i16 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) cVar).leftMargin) + ((ViewGroup.MarginLayoutParams) cVar).rightMargin;
                    k(i18);
                    i17++;
                }
            }
        }
        if (childCount == 1 && i16 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i20 = (i15 / 2) - (measuredWidth2 / 2);
            int i21 = i14 - (measuredHeight2 / 2);
            childAt2.layout(i20, i21, measuredWidth2 + i20, measuredHeight2 + i21);
            return;
        }
        int i22 = i17 - (i16 ^ 1);
        int iMax = Math.max(0, i22 > 0 ? paddingRight / i22 : 0);
        if (zA) {
            int width2 = getWidth() - getPaddingRight();
            for (int i23 = 0; i23 < childCount; i23++) {
                View childAt3 = getChildAt(i23);
                c cVar2 = (c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.f1953c) {
                    int i24 = width2 - ((ViewGroup.MarginLayoutParams) cVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i25 = i14 - (measuredHeight3 / 2);
                    childAt3.layout(i24 - measuredWidth3, i25, i24, measuredHeight3 + i25);
                    width2 = i24 - ((measuredWidth3 + ((ViewGroup.MarginLayoutParams) cVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt4 = getChildAt(i26);
            c cVar3 = (c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.f1953c) {
                int i27 = paddingLeft2 + ((ViewGroup.MarginLayoutParams) cVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i28 = i14 - (measuredHeight4 / 2);
                childAt4.layout(i27, i28, i27 + measuredWidth4, measuredHeight4 + i28);
                paddingLeft2 = measuredWidth4 + ((ViewGroup.MarginLayoutParams) cVar3).rightMargin + iMax + i27;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v31 */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        boolean z10;
        int i13;
        boolean z11;
        int i14;
        ?? r10;
        int i15;
        androidx.appcompat.view.menu.g gVar;
        boolean z12 = this.f1950w;
        boolean z13 = View.MeasureSpec.getMode(i10) == 1073741824;
        this.f1950w = z13;
        if (z12 != z13) {
            this.x = 0;
        }
        int size = View.MeasureSpec.getSize(i10);
        if (this.f1950w && (gVar = this.f1944p) != null && size != this.x) {
            this.x = size;
            gVar.p(true);
        }
        int childCount = getChildCount();
        if (!this.f1950w || childCount <= 0) {
            for (int i16 = 0; i16 < childCount; i16++) {
                c cVar = (c) getChildAt(i16).getLayoutParams();
                ((ViewGroup.MarginLayoutParams) cVar).rightMargin = 0;
                ((ViewGroup.MarginLayoutParams) cVar).leftMargin = 0;
            }
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i10);
        int size3 = View.MeasureSpec.getSize(i11);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, paddingBottom, -2);
        int i17 = size2 - paddingRight;
        int i18 = this.f1951y;
        int i19 = i17 / i18;
        int i20 = i17 % i18;
        if (i19 == 0) {
            setMeasuredDimension(i17, 0);
            return;
        }
        int i21 = (i20 / i19) + i18;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i22 = 0;
        int iMax2 = 0;
        int i23 = 0;
        boolean z14 = false;
        long j10 = 0;
        int i24 = 0;
        while (true) {
            i12 = this.f1952z;
            if (i23 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i23);
            int i25 = size3;
            int i26 = i17;
            if (childAt.getVisibility() != 8) {
                boolean z15 = childAt instanceof ActionMenuItemView;
                int i27 = i22 + 1;
                if (z15) {
                    childAt.setPadding(i12, 0, i12, 0);
                }
                c cVar2 = (c) childAt.getLayoutParams();
                cVar2.f1957h = false;
                cVar2.f1954e = 0;
                cVar2.d = 0;
                cVar2.f1955f = false;
                ((ViewGroup.MarginLayoutParams) cVar2).leftMargin = 0;
                ((ViewGroup.MarginLayoutParams) cVar2).rightMargin = 0;
                cVar2.f1956g = z15 && ((ActionMenuItemView) childAt).e();
                int i28 = cVar2.f1953c ? 1 : i19;
                c cVar3 = (c) childAt.getLayoutParams();
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingBottom, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z15 ? (ActionMenuItemView) childAt : null;
                boolean z16 = actionMenuItemView != null && actionMenuItemView.e();
                if (i28 <= 0 || (z16 && i28 < 2)) {
                    i15 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i28 * i21, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i15 = measuredWidth / i21;
                    if (measuredWidth % i21 != 0) {
                        i15++;
                    }
                    if (z16 && i15 < 2) {
                        i15 = 2;
                    }
                }
                cVar3.f1955f = !cVar3.f1953c && z16;
                cVar3.d = i15;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i21 * i15, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i15);
                if (cVar2.f1955f) {
                    i24++;
                }
                if (cVar2.f1953c) {
                    z14 = true;
                }
                i19 -= i15;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i15 == 1) {
                    j10 |= (long) (1 << i23);
                }
                i22 = i27;
            }
            i23++;
            size3 = i25;
            i17 = i26;
            paddingBottom = paddingBottom;
            mode = mode;
        }
        int i29 = mode;
        int i30 = i17;
        int i31 = size3;
        boolean z17 = z14 && i22 == 2;
        boolean z18 = false;
        while (true) {
            if (i24 <= 0 || i19 <= 0) {
                z10 = z18;
                break;
            }
            int i32 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
            int i33 = 0;
            int i34 = 0;
            long j11 = 0;
            while (i34 < childCount2) {
                c cVar4 = (c) getChildAt(i34).getLayoutParams();
                boolean z19 = z18;
                if (cVar4.f1955f) {
                    int i35 = cVar4.d;
                    if (i35 < i32) {
                        j11 = 1 << i34;
                        i32 = i35;
                        i33 = 1;
                    } else if (i35 == i32) {
                        j11 |= 1 << i34;
                        i33++;
                    }
                }
                i34++;
                z18 = z19;
            }
            z10 = z18;
            j10 |= j11;
            if (i33 > i19) {
                break;
            }
            int i36 = i32 + 1;
            int i37 = 0;
            while (i37 < childCount2) {
                View childAt2 = getChildAt(i37);
                c cVar5 = (c) childAt2.getLayoutParams();
                int i38 = iMax;
                int i39 = childMeasureSpec;
                int i40 = childCount2;
                long j12 = 1 << i37;
                if ((j11 & j12) != 0) {
                    if (z17 && cVar5.f1956g) {
                        r10 = 1;
                        r10 = 1;
                        if (i19 == 1) {
                            childAt2.setPadding(i12 + i21, 0, i12, 0);
                        }
                    } else {
                        r10 = 1;
                    }
                    cVar5.d += r10;
                    cVar5.f1957h = r10;
                    i19--;
                } else if (cVar5.d == i36) {
                    j10 |= j12;
                }
                i37++;
                childMeasureSpec = i39;
                iMax = i38;
                childCount2 = i40;
            }
            z18 = true;
        }
        int i41 = iMax;
        int i42 = childMeasureSpec;
        int i43 = childCount2;
        boolean z20 = !z14 && i22 == 1;
        if (i19 <= 0 || j10 == 0 || (i19 >= i22 - 1 && !z20 && iMax2 <= 1)) {
            i13 = i43;
            z11 = z10;
        } else {
            float fBitCount = Long.bitCount(j10);
            if (!z20) {
                if ((j10 & 1) != 0 && !((c) getChildAt(0).getLayoutParams()).f1956g) {
                    fBitCount -= 0.5f;
                }
                int i44 = i43 - 1;
                if ((j10 & ((long) (1 << i44))) != 0 && !((c) getChildAt(i44).getLayoutParams()).f1956g) {
                    fBitCount -= 0.5f;
                }
            }
            int i45 = fBitCount > 0.0f ? (int) ((i19 * i21) / fBitCount) : 0;
            boolean z21 = z10;
            i13 = i43;
            for (int i46 = 0; i46 < i13; i46++) {
                if ((j10 & ((long) (1 << i46))) != 0) {
                    View childAt3 = getChildAt(i46);
                    c cVar6 = (c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        cVar6.f1954e = i45;
                        cVar6.f1957h = true;
                        if (i46 == 0 && !cVar6.f1956g) {
                            ((ViewGroup.MarginLayoutParams) cVar6).leftMargin = (-i45) / 2;
                        }
                    } else if (cVar6.f1953c) {
                        cVar6.f1954e = i45;
                        cVar6.f1957h = true;
                        ((ViewGroup.MarginLayoutParams) cVar6).rightMargin = (-i45) / 2;
                    } else {
                        if (i46 != 0) {
                            ((ViewGroup.MarginLayoutParams) cVar6).leftMargin = i45 / 2;
                        }
                        if (i46 != i13 - 1) {
                            ((ViewGroup.MarginLayoutParams) cVar6).rightMargin = i45 / 2;
                        }
                    }
                    z21 = true;
                }
            }
            z11 = z21;
        }
        if (z11) {
            int i47 = 0;
            while (i47 < i13) {
                View childAt4 = getChildAt(i47);
                c cVar7 = (c) childAt4.getLayoutParams();
                if (cVar7.f1957h) {
                    i14 = i42;
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((cVar7.d * i21) + cVar7.f1954e, 1073741824), i14);
                } else {
                    i14 = i42;
                }
                i47++;
                i42 = i14;
            }
        }
        setMeasuredDimension(i30, i29 != 1073741824 ? i41 : i31);
    }

    public void setExpandedActionViewsExclusive(boolean z10) {
        this.t.f2237r = z10;
    }

    public void setOnMenuItemClickListener(e eVar) {
        this.A = eVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        androidx.appcompat.widget.c cVar = this.t;
        androidx.appcompat.widget.c.d dVar = cVar.f2229j;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            cVar.f2231l = true;
            cVar.f2230k = drawable;
        }
    }

    public void setOverflowReserved(boolean z10) {
        this.f1947s = z10;
    }

    public void setPopupTheme(int i10) {
        if (this.f1946r != i10) {
            this.f1946r = i10;
            if (i10 == 0) {
                this.f1945q = getContext();
            } else {
                this.f1945q = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setPresenter(androidx.appcompat.widget.c cVar) {
        this.t = cVar;
        cVar.f1762h = this;
        this.f1944p = cVar.f1758c;
    }
}
