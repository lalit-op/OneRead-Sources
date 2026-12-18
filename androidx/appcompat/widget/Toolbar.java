package androidx.appcompat.widget;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public ColorStateList A;
    public boolean B;
    public boolean C;
    public final ArrayList<View> D;
    public final ArrayList<View> E;
    public final int[] F;
    public f G;
    public final a H;
    public c1 I;
    public androidx.appcompat.widget.c J;
    public d K;
    public androidx.appcompat.view.menu.m.a L;
    public androidx.appcompat.view.menu.g.a M;
    public boolean N;
    public final b O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ActionMenuView f2179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AppCompatTextView f2180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AppCompatTextView f2181c;
    public AppCompatImageButton d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AppCompatImageView f2182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f2183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f2184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AppCompatImageButton f2185h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f2186i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Context f2187j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2188k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2189l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2190m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f2191n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f2192o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2193p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2194q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2195r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2196s;
    public o0 t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2197u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2198v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f2199w;
    public CharSequence x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CharSequence f2200y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f2201z;

    public class a implements ActionMenuView.e {
        public a() {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            androidx.appcompat.widget.c cVar;
            ActionMenuView actionMenuView = Toolbar.this.f2179a;
            if (actionMenuView == null || (cVar = actionMenuView.t) == null) {
                return;
            }
            cVar.o();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            d dVar = Toolbar.this.K;
            androidx.appcompat.view.menu.i iVar = dVar == null ? null : dVar.f2206b;
            if (iVar != null) {
                iVar.collapseActionView();
            }
        }
    }

    public class d implements androidx.appcompat.view.menu.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.appcompat.view.menu.g f2205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.appcompat.view.menu.i f2206b;

        public d() {
        }

        @Override // androidx.appcompat.view.menu.m
        public final void b(androidx.appcompat.view.menu.g gVar, boolean z10) {
        }

        @Override // androidx.appcompat.view.menu.m
        public final void c(boolean z10) {
            if (this.f2206b != null) {
                androidx.appcompat.view.menu.g gVar = this.f2205a;
                boolean z11 = false;
                if (gVar != null) {
                    int size = gVar.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f2205a.getItem(i10) == this.f2206b) {
                            z11 = true;
                            break;
                        }
                    }
                }
                if (z11) {
                    return;
                }
                f(this.f2206b);
            }
        }

        @Override // androidx.appcompat.view.menu.m
        public final boolean d() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.m
        public final boolean f(androidx.appcompat.view.menu.i iVar) {
            Toolbar toolbar = Toolbar.this;
            KeyEvent.Callback callback = toolbar.f2186i;
            if (callback instanceof w0.b) {
                ((w0.b) callback).onActionViewCollapsed();
            }
            toolbar.removeView(toolbar.f2186i);
            toolbar.removeView(toolbar.f2185h);
            toolbar.f2186i = null;
            ArrayList<View> arrayList = toolbar.E;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    arrayList.clear();
                    this.f2206b = null;
                    toolbar.requestLayout();
                    iVar.C = false;
                    iVar.f1842n.p(false);
                    return true;
                }
                toolbar.addView(arrayList.get(size));
            }
        }

        @Override // androidx.appcompat.view.menu.m
        public final void g(Context context, androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.i iVar;
            androidx.appcompat.view.menu.g gVar2 = this.f2205a;
            if (gVar2 != null && (iVar = this.f2206b) != null) {
                gVar2.d(iVar);
            }
            this.f2205a = gVar;
        }

        @Override // androidx.appcompat.view.menu.m
        public final int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.m
        public final void h(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.m
        public final boolean j(androidx.appcompat.view.menu.r rVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.m
        public final Parcelable k() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.m
        public final boolean l(androidx.appcompat.view.menu.i iVar) {
            Toolbar toolbar = Toolbar.this;
            toolbar.c();
            ViewParent parent = toolbar.f2185h.getParent();
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f2185h);
                }
                toolbar.addView(toolbar.f2185h);
            }
            View actionView = iVar.getActionView();
            toolbar.f2186i = actionView;
            this.f2206b = iVar;
            ViewParent parent2 = actionView.getParent();
            if (parent2 != toolbar) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar.f2186i);
                }
                e eVar = new e();
                eVar.f4538a = (toolbar.f2191n & ShapeTypes.BORDER_CALLOUT_2) | 8388611;
                eVar.f2208b = 2;
                toolbar.f2186i.setLayoutParams(eVar);
                toolbar.addView(toolbar.f2186i);
            }
            int childCount = toolbar.getChildCount();
            while (true) {
                childCount--;
                if (childCount < 0) {
                    break;
                }
                View childAt = toolbar.getChildAt(childCount);
                if (((e) childAt.getLayoutParams()).f2208b != 2 && childAt != toolbar.f2179a) {
                    toolbar.removeViewAt(childCount);
                    toolbar.E.add(childAt);
                }
            }
            toolbar.requestLayout();
            iVar.C = true;
            iVar.f1842n.p(false);
            KeyEvent.Callback callback = toolbar.f2186i;
            if (callback instanceof w0.b) {
                ((w0.b) callback).onActionViewExpanded();
            }
            return true;
        }
    }

    public static class e extends b0.a.C0036a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2208b;

        public e() {
            this.f2208b = 0;
            this.f4538a = 8388627;
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2208b = 0;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2208b = 0;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2208b = 0;
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public e(e eVar) {
            super((b0.a.C0036a) eVar);
            this.f2208b = 0;
            this.f2208b = eVar.f2208b;
        }

        public e(b0.a.C0036a c0036a) {
            super(c0036a);
            this.f2208b = 0;
        }
    }

    public interface f {
    }

    public static class g extends q4.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2209c;
        public boolean d;

        public class a implements Parcelable.ClassLoaderCreator<g> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new g(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new g[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2209c = parcel.readInt();
            this.d = parcel.readInt() != 0;
        }

        public g(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // q4.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f15396a, i10);
            parcel.writeInt(this.f2209c);
            parcel.writeInt(this.d ? 1 : 0);
        }
    }

    public Toolbar(Context context) {
        this(context, null);
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2199w = 8388627;
        this.D = new ArrayList<>();
        this.E = new ArrayList<>();
        this.F = new int[2];
        this.H = new a();
        this.O = new b();
        Context context2 = getContext();
        int[] iArr = a0.b.f111z;
        a1 a1VarM = a1.m(context2, attributeSet, iArr, i10);
        n4.n.l(this, context, iArr, attributeSet, a1VarM.f2224b, i10);
        this.f2189l = a1VarM.i(28, 0);
        this.f2190m = a1VarM.i(19, 0);
        TypedArray typedArray = a1VarM.f2224b;
        this.f2199w = typedArray.getInteger(0, 8388627);
        this.f2191n = typedArray.getInteger(2, 48);
        int iC = a1VarM.c(22, 0);
        iC = a1VarM.l(27) ? a1VarM.c(27, iC) : iC;
        this.f2196s = iC;
        this.f2195r = iC;
        this.f2194q = iC;
        this.f2193p = iC;
        int iC2 = a1VarM.c(25, -1);
        if (iC2 >= 0) {
            this.f2193p = iC2;
        }
        int iC3 = a1VarM.c(24, -1);
        if (iC3 >= 0) {
            this.f2194q = iC3;
        }
        int iC4 = a1VarM.c(26, -1);
        if (iC4 >= 0) {
            this.f2195r = iC4;
        }
        int iC5 = a1VarM.c(23, -1);
        if (iC5 >= 0) {
            this.f2196s = iC5;
        }
        this.f2192o = a1VarM.d(13, -1);
        int iC6 = a1VarM.c(9, Integer.MIN_VALUE);
        int iC7 = a1VarM.c(5, Integer.MIN_VALUE);
        int iD = a1VarM.d(7, 0);
        int iD2 = a1VarM.d(8, 0);
        if (this.t == null) {
            this.t = new o0();
        }
        o0 o0Var = this.t;
        o0Var.f2469h = false;
        if (iD != Integer.MIN_VALUE) {
            o0Var.f2466e = iD;
            o0Var.f2463a = iD;
        }
        if (iD2 != Integer.MIN_VALUE) {
            o0Var.f2467f = iD2;
            o0Var.f2464b = iD2;
        }
        if (iC6 != Integer.MIN_VALUE || iC7 != Integer.MIN_VALUE) {
            o0Var.a(iC6, iC7);
        }
        this.f2197u = a1VarM.c(10, Integer.MIN_VALUE);
        this.f2198v = a1VarM.c(6, Integer.MIN_VALUE);
        this.f2183f = a1VarM.e(4);
        this.f2184g = a1VarM.k(3);
        CharSequence charSequenceK = a1VarM.k(21);
        if (!TextUtils.isEmpty(charSequenceK)) {
            setTitle(charSequenceK);
        }
        CharSequence charSequenceK2 = a1VarM.k(18);
        if (!TextUtils.isEmpty(charSequenceK2)) {
            setSubtitle(charSequenceK2);
        }
        this.f2187j = getContext();
        setPopupTheme(a1VarM.i(17, 0));
        Drawable drawableE = a1VarM.e(16);
        if (drawableE != null) {
            setNavigationIcon(drawableE);
        }
        CharSequence charSequenceK3 = a1VarM.k(15);
        if (!TextUtils.isEmpty(charSequenceK3)) {
            setNavigationContentDescription(charSequenceK3);
        }
        Drawable drawableE2 = a1VarM.e(11);
        if (drawableE2 != null) {
            setLogo(drawableE2);
        }
        CharSequence charSequenceK4 = a1VarM.k(12);
        if (!TextUtils.isEmpty(charSequenceK4)) {
            setLogoDescription(charSequenceK4);
        }
        if (a1VarM.l(29)) {
            setTitleTextColor(a1VarM.b(29));
        }
        if (a1VarM.l(20)) {
            setSubtitleTextColor(a1VarM.b(20));
        }
        if (a1VarM.l(14)) {
            getMenuInflater().inflate(a1VarM.i(14, 0), getMenu());
        }
        a1VarM.n();
    }

    public static e g(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof e) {
            return new e((e) layoutParams);
        }
        if (layoutParams instanceof b0.a.C0036a) {
            return new e((b0.a.C0036a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    private MenuInflater getMenuInflater() {
        return new w0.f(getContext());
    }

    public static int i(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int j(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i10, ArrayList arrayList) {
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        boolean z10 = n4.n.d.d(this) == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, n4.n.d.d(this));
        arrayList.clear();
        if (!z10) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.f2208b == 0 && p(childAt)) {
                    int i12 = eVar.f4538a;
                    WeakHashMap<View, n4.s> weakHashMap2 = n4.n.f14736a;
                    int iD = n4.n.d.d(this);
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i12, iD) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = iD == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i13 = childCount - 1; i13 >= 0; i13--) {
            View childAt2 = getChildAt(i13);
            e eVar2 = (e) childAt2.getLayoutParams();
            if (eVar2.f2208b == 0 && p(childAt2)) {
                int i14 = eVar2.f4538a;
                WeakHashMap<View, n4.s> weakHashMap3 = n4.n.f14736a;
                int iD2 = n4.n.d.d(this);
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i14, iD2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = iD2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z10) {
        e eVarG;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            eVarG = new e();
        } else {
            eVarG = !checkLayoutParams(layoutParams) ? g(layoutParams) : (e) layoutParams;
        }
        eVarG.f2208b = 1;
        if (!z10 || this.f2186i == null) {
            addView(view, eVarG);
        } else {
            view.setLayoutParams(eVarG);
            this.E.add(view);
        }
    }

    public final void c() {
        if (this.f2185h == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f2185h = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.f2183f);
            this.f2185h.setContentDescription(this.f2184g);
            e eVar = new e();
            eVar.f4538a = (this.f2191n & ShapeTypes.BORDER_CALLOUT_2) | 8388611;
            eVar.f2208b = 2;
            this.f2185h.setLayoutParams(eVar);
            this.f2185h.setOnClickListener(new c());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof e);
    }

    public final void d() {
        e();
        ActionMenuView actionMenuView = this.f2179a;
        if (actionMenuView.f1944p == null) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) actionMenuView.getMenu();
            if (this.K == null) {
                this.K = new d();
            }
            this.f2179a.setExpandedActionViewsExclusive(true);
            gVar.b(this.K, this.f2187j);
        }
    }

    public final void e() {
        if (this.f2179a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f2179a = actionMenuView;
            actionMenuView.setPopupTheme(this.f2188k);
            this.f2179a.setOnMenuItemClickListener(this.H);
            ActionMenuView actionMenuView2 = this.f2179a;
            androidx.appcompat.view.menu.m.a aVar = this.L;
            androidx.appcompat.view.menu.g.a aVar2 = this.M;
            actionMenuView2.f1948u = aVar;
            actionMenuView2.f1949v = aVar2;
            e eVar = new e();
            eVar.f4538a = (this.f2191n & ShapeTypes.BORDER_CALLOUT_2) | 8388613;
            this.f2179a.setLayoutParams(eVar);
            b(this.f2179a, false);
        }
    }

    public final void f() {
        if (this.d == null) {
            this.d = new AppCompatImageButton(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            e eVar = new e();
            eVar.f4538a = (this.f2191n & ShapeTypes.BORDER_CALLOUT_2) | 8388611;
            this.d.setLayoutParams(eVar);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return g(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        AppCompatImageButton appCompatImageButton = this.f2185h;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        AppCompatImageButton appCompatImageButton = this.f2185h;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        o0 o0Var = this.t;
        if (o0Var != null) {
            return o0Var.f2468g ? o0Var.f2463a : o0Var.f2464b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i10 = this.f2198v;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        o0 o0Var = this.t;
        if (o0Var != null) {
            return o0Var.f2463a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        o0 o0Var = this.t;
        if (o0Var != null) {
            return o0Var.f2464b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        o0 o0Var = this.t;
        if (o0Var != null) {
            return o0Var.f2468g ? o0Var.f2464b : o0Var.f2463a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i10 = this.f2197u;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.g gVar;
        ActionMenuView actionMenuView = this.f2179a;
        return actionMenuView != null && (gVar = actionMenuView.f1944p) != null && gVar.hasVisibleItems() ? Math.max(getContentInsetEnd(), Math.max(this.f2198v, 0)) : getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        return n4.n.d.d(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        return n4.n.d.d(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f2197u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        AppCompatImageView appCompatImageView = this.f2182e;
        if (appCompatImageView != null) {
            return appCompatImageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        AppCompatImageView appCompatImageView = this.f2182e;
        if (appCompatImageView != null) {
            return appCompatImageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        d();
        return this.f2179a.getMenu();
    }

    public CharSequence getNavigationContentDescription() {
        AppCompatImageButton appCompatImageButton = this.d;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        AppCompatImageButton appCompatImageButton = this.d;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getDrawable();
        }
        return null;
    }

    public androidx.appcompat.widget.c getOuterActionMenuPresenter() {
        return this.J;
    }

    public Drawable getOverflowIcon() {
        d();
        return this.f2179a.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f2187j;
    }

    public int getPopupTheme() {
        return this.f2188k;
    }

    public CharSequence getSubtitle() {
        return this.f2200y;
    }

    public final TextView getSubtitleTextView() {
        return this.f2181c;
    }

    public CharSequence getTitle() {
        return this.x;
    }

    public int getTitleMarginBottom() {
        return this.f2196s;
    }

    public int getTitleMarginEnd() {
        return this.f2194q;
    }

    public int getTitleMarginStart() {
        return this.f2193p;
    }

    public int getTitleMarginTop() {
        return this.f2195r;
    }

    final TextView getTitleTextView() {
        return this.f2180b;
    }

    public d0 getWrapper() {
        if (this.I == null) {
            this.I = new c1(this, true);
        }
        return this.I;
    }

    public final int h(int i10, View view) {
        e eVar = (e) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = i10 > 0 ? (measuredHeight - i10) / 2 : 0;
        int i12 = eVar.f4538a & ShapeTypes.BORDER_CALLOUT_2;
        if (i12 != 16 && i12 != 48 && i12 != 80) {
            i12 = this.f2199w & ShapeTypes.BORDER_CALLOUT_2;
        }
        if (i12 == 48) {
            return getPaddingTop() - i11;
        }
        if (i12 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - i11;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i13 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        if (iMax < i13) {
            iMax = i13;
        } else {
            int i14 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i15 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            if (i14 < i15) {
                iMax = Math.max(0, iMax - (i15 - i14));
            }
        }
        return paddingTop + iMax;
    }

    public final boolean k(View view) {
        return view.getParent() == this || this.E.contains(view);
    }

    public final int l(View view, int i10, int i11, int[] iArr) {
        e eVar = (e) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin - iArr[0];
        int iMax = Math.max(0, i12) + i10;
        iArr[0] = Math.max(0, -i12);
        int iH = h(i11, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iH, iMax + measuredWidth, view.getMeasuredHeight() + iH);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).rightMargin + iMax;
    }

    public final int m(View view, int i10, int i11, int[] iArr) {
        e eVar = (e) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin - iArr[1];
        int iMax = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int iH = h(i11, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iH, iMax, view.getMeasuredHeight() + iH);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).leftMargin);
    }

    public final int n(View view, int i10, int i11, int i12, int i13, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = marginLayoutParams.leftMargin - iArr[0];
        int i15 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i15) + Math.max(0, i14);
        iArr[0] = Math.max(0, -i14);
        iArr[1] = Math.max(0, -i15);
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + iMax + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void o(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + 0, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i13 >= 0) {
            if (mode != 0) {
                i13 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i13);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.O);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.C = false;
        }
        if (!this.C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.C = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0251  */
    /* JADX WARN: Code duplicated, block: B:103:0x0273  */
    /* JADX WARN: Code duplicated, block: B:105:0x0276  */
    /* JADX WARN: Code duplicated, block: B:108:0x0288 A[LOOP:0: B:107:0x0286->B:108:0x0288, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x02a4 A[LOOP:1: B:110:0x02a2->B:111:0x02a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x02c3 A[LOOP:2: B:113:0x02c1->B:114:0x02c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x0304 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0306  */
    /* JADX WARN: Code duplicated, block: B:120:0x030a  */
    /* JADX WARN: Code duplicated, block: B:123:0x0311 A[LOOP:3: B:122:0x030f->B:123:0x0311, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00af  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00df  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:48:0x0115  */
    /* JADX WARN: Code duplicated, block: B:53:0x0122 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0124  */
    /* JADX WARN: Code duplicated, block: B:55:0x0127  */
    /* JADX WARN: Code duplicated, block: B:57:0x012b  */
    /* JADX WARN: Code duplicated, block: B:58:0x012e  */
    /* JADX WARN: Code duplicated, block: B:61:0x013e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0146 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x015f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0163  */
    /* JADX WARN: Code duplicated, block: B:74:0x0172  */
    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:77:0x017f  */
    /* JADX WARN: Code duplicated, block: B:79:0x018b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0197  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:87:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:91:0x020a  */
    /* JADX WARN: Code duplicated, block: B:93:0x020d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0213 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0215  */
    /* JADX WARN: Code duplicated, block: B:96:0x0218  */
    /* JADX WARN: Code duplicated, block: B:99:0x022b  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iL;
        int iM;
        int iMax;
        int iMin;
        boolean zP;
        boolean zP2;
        int measuredHeight;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        e eVar;
        e eVar2;
        boolean z11;
        int i14;
        int i15;
        int paddingTop;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int iMax2;
        int i22;
        int i23;
        int i24;
        int i25;
        ArrayList<View> arrayList;
        int size;
        int iL2;
        int i26;
        int i27;
        int size2;
        int i28;
        int i29;
        int size3;
        int i30;
        int i31;
        int measuredWidth;
        int i32;
        int i33;
        int i34;
        int size4;
        AppCompatImageView appCompatImageView;
        View view;
        ActionMenuView actionMenuView;
        AppCompatImageButton appCompatImageButton;
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        boolean z12 = n4.n.d.d(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i35 = width - paddingRight;
        int[] iArr = this.F;
        iArr[1] = 0;
        iArr[0] = 0;
        int iD = n4.n.c.d(this);
        int iMin2 = iD >= 0 ? Math.min(iD, i13 - i11) : 0;
        if (p(this.d)) {
            AppCompatImageButton appCompatImageButton2 = this.d;
            if (z12) {
                iM = m(appCompatImageButton2, i35, iMin2, iArr);
                iL = paddingLeft;
            } else {
                iL = l(appCompatImageButton2, paddingLeft, iMin2, iArr);
            }
            if (p(this.f2185h)) {
                appCompatImageButton = this.f2185h;
                if (z12) {
                    iM = m(appCompatImageButton, iM, iMin2, iArr);
                } else {
                    iL = l(appCompatImageButton, iL, iMin2, iArr);
                }
            }
            if (p(this.f2179a)) {
                actionMenuView = this.f2179a;
                if (z12) {
                    iL = l(actionMenuView, iL, iMin2, iArr);
                } else {
                    iM = m(actionMenuView, iM, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iL);
            iArr[1] = Math.max(0, currentContentInsetRight - (i35 - iM));
            iMax = Math.max(iL, currentContentInsetLeft);
            iMin = Math.min(iM, i35 - currentContentInsetRight);
            if (p(this.f2186i)) {
                view = this.f2186i;
                if (z12) {
                    iMin = m(view, iMin, iMin2, iArr);
                } else {
                    iMax = l(view, iMax, iMin2, iArr);
                }
            }
            if (p(this.f2182e)) {
                appCompatImageView = this.f2182e;
                if (z12) {
                    iMin = m(appCompatImageView, iMin, iMin2, iArr);
                } else {
                    iMax = l(appCompatImageView, iMax, iMin2, iArr);
                }
            }
            zP = p(this.f2180b);
            zP2 = p(this.f2181c);
            if (zP) {
                e eVar3 = (e) this.f2180b.getLayoutParams();
                measuredHeight = this.f2180b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar3).topMargin + ((ViewGroup.MarginLayoutParams) eVar3).bottomMargin + 0;
            } else {
                measuredHeight = 0;
            }
            if (zP2) {
                e eVar4 = (e) this.f2181c.getLayoutParams();
                measuredHeight += this.f2181c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar4).topMargin + ((ViewGroup.MarginLayoutParams) eVar4).bottomMargin;
            }
            if (!zP || zP2) {
                if (zP) {
                    appCompatTextView = this.f2180b;
                } else {
                    appCompatTextView = this.f2181c;
                }
                if (zP2) {
                    appCompatTextView2 = this.f2181c;
                } else {
                    appCompatTextView2 = this.f2180b;
                }
                eVar = (e) appCompatTextView.getLayoutParams();
                eVar2 = (e) appCompatTextView2.getLayoutParams();
                z11 = (!zP && this.f2180b.getMeasuredWidth() > 0) || (zP2 && this.f2181c.getMeasuredWidth() > 0);
                i14 = this.f2199w & ShapeTypes.BORDER_CALLOUT_2;
                i15 = paddingLeft;
                if (i14 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.f2195r;
                } else if (i14 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i22 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.f2195r;
                    if (iMax2 < i22) {
                        iMax2 = i22;
                    } else {
                        i23 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                        i24 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                        i25 = this.f2196s;
                        if (i23 < i24 + i25) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) eVar2).bottomMargin + i25) - i23));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin) - this.f2196s) - measuredHeight;
                }
                if (z12) {
                    if (z11) {
                        i19 = this.f2193p;
                    } else {
                        i19 = 0;
                    }
                    int i36 = i19 - iArr[1];
                    iMin -= Math.max(0, i36);
                    iArr[1] = Math.max(0, -i36);
                    if (zP) {
                        e eVar5 = (e) this.f2180b.getLayoutParams();
                        int measuredWidth2 = iMin - this.f2180b.getMeasuredWidth();
                        int measuredHeight2 = this.f2180b.getMeasuredHeight() + paddingTop;
                        this.f2180b.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i20 = measuredWidth2 - this.f2194q;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) eVar5).bottomMargin;
                    } else {
                        i20 = iMin;
                    }
                    if (zP2) {
                        int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f2181c.getLayoutParams())).topMargin;
                        this.f2181c.layout(iMin - this.f2181c.getMeasuredWidth(), i37, iMin, this.f2181c.getMeasuredHeight() + i37);
                        i21 = iMin - this.f2194q;
                    } else {
                        i21 = iMin;
                    }
                    if (z11) {
                        iMin = Math.min(i20, i21);
                    }
                } else {
                    if (z11) {
                        i16 = this.f2193p;
                    } else {
                        i16 = 0;
                    }
                    int i38 = i16 - iArr[0];
                    iMax += Math.max(0, i38);
                    iArr[0] = Math.max(0, -i38);
                    if (zP) {
                        e eVar6 = (e) this.f2180b.getLayoutParams();
                        int measuredWidth3 = this.f2180b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f2180b.getMeasuredHeight() + paddingTop;
                        this.f2180b.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i17 = measuredWidth3 + this.f2194q;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) eVar6).bottomMargin;
                    } else {
                        i17 = iMax;
                    }
                    if (zP2) {
                        int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f2181c.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.f2181c.getMeasuredWidth() + iMax;
                        this.f2181c.layout(iMax, i39, measuredWidth4, this.f2181c.getMeasuredHeight() + i39);
                        i18 = measuredWidth4 + this.f2194q;
                    } else {
                        i18 = iMax;
                    }
                    if (z11) {
                        iMax = Math.max(i17, i18);
                    }
                }
            } else {
                i15 = paddingLeft;
                iMin2 = iMin2;
            }
            arrayList = this.D;
            a(3, arrayList);
            size = arrayList.size();
            iL2 = iMax;
            for (i26 = 0; i26 < size; i26++) {
                iL2 = l(arrayList.get(i26), iL2, iMin2, iArr);
            }
            i27 = iMin2;
            a(5, arrayList);
            size2 = arrayList.size();
            for (i28 = 0; i28 < size2; i28++) {
                iMin = m(arrayList.get(i28), iMin, i27, iArr);
            }
            a(1, arrayList);
            int i40 = iArr[0];
            i29 = iArr[1];
            size3 = arrayList.size();
            i30 = i40;
            i31 = 0;
            measuredWidth = 0;
            while (i31 < size3) {
                View view2 = arrayList.get(i31);
                e eVar7 = (e) view2.getLayoutParams();
                int i41 = ((ViewGroup.MarginLayoutParams) eVar7).leftMargin - i30;
                int i42 = ((ViewGroup.MarginLayoutParams) eVar7).rightMargin - i29;
                int iMax3 = Math.max(0, i41);
                int iMax4 = Math.max(0, i42);
                int iMax5 = Math.max(0, -i41);
                int iMax6 = Math.max(0, -i42);
                measuredWidth += view2.getMeasuredWidth() + iMax3 + iMax4;
                i31++;
                i29 = iMax6;
                i30 = iMax5;
            }
            i33 = ((((width - i15) - paddingRight) / 2) + i15) - (measuredWidth / 2);
            i34 = measuredWidth + i33;
            if (i33 >= iL2) {
                if (i34 > iMin) {
                    iL2 = i33 - (i34 - iMin);
                } else {
                    iL2 = i33;
                }
            }
            size4 = arrayList.size();
            for (i32 = 0; i32 < size4; i32++) {
                iL2 = l(arrayList.get(i32), iL2, i27, iArr);
            }
            arrayList.clear();
        }
        iL = paddingLeft;
        iM = i35;
        if (p(this.f2185h)) {
            appCompatImageButton = this.f2185h;
            if (z12) {
                iM = m(appCompatImageButton, iM, iMin2, iArr);
            } else {
                iL = l(appCompatImageButton, iL, iMin2, iArr);
            }
        }
        if (p(this.f2179a)) {
            actionMenuView = this.f2179a;
            if (z12) {
                iL = l(actionMenuView, iL, iMin2, iArr);
            } else {
                iM = m(actionMenuView, iM, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iL);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i35 - iM));
        iMax = Math.max(iL, currentContentInsetLeft2);
        iMin = Math.min(iM, i35 - currentContentInsetRight2);
        if (p(this.f2186i)) {
            view = this.f2186i;
            if (z12) {
                iMin = m(view, iMin, iMin2, iArr);
            } else {
                iMax = l(view, iMax, iMin2, iArr);
            }
        }
        if (p(this.f2182e)) {
            appCompatImageView = this.f2182e;
            if (z12) {
                iMin = m(appCompatImageView, iMin, iMin2, iArr);
            } else {
                iMax = l(appCompatImageView, iMax, iMin2, iArr);
            }
        }
        zP = p(this.f2180b);
        zP2 = p(this.f2181c);
        if (zP) {
            e eVar8 = (e) this.f2180b.getLayoutParams();
            measuredHeight = this.f2180b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar8).topMargin + ((ViewGroup.MarginLayoutParams) eVar8).bottomMargin + 0;
        } else {
            measuredHeight = 0;
        }
        if (zP2) {
            e eVar9 = (e) this.f2181c.getLayoutParams();
            measuredHeight += this.f2181c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar9).topMargin + ((ViewGroup.MarginLayoutParams) eVar9).bottomMargin;
        }
        if (zP) {
            if (zP) {
                appCompatTextView = this.f2180b;
            } else {
                appCompatTextView = this.f2181c;
            }
            if (zP2) {
                appCompatTextView2 = this.f2181c;
            } else {
                appCompatTextView2 = this.f2180b;
            }
            eVar = (e) appCompatTextView.getLayoutParams();
            eVar2 = (e) appCompatTextView2.getLayoutParams();
            if (zP) {
            }
            i14 = this.f2199w & ShapeTypes.BORDER_CALLOUT_2;
            i15 = paddingLeft;
            if (i14 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.f2195r;
            } else if (i14 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i22 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.f2195r;
                if (iMax2 < i22) {
                    iMax2 = i22;
                } else {
                    i23 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i24 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                    i25 = this.f2196s;
                    if (i23 < i24 + i25) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) eVar2).bottomMargin + i25) - i23));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin) - this.f2196s) - measuredHeight;
            }
            if (z12) {
                if (z11) {
                    i19 = this.f2193p;
                } else {
                    i19 = 0;
                }
                int i310 = i19 - iArr[1];
                iMin -= Math.max(0, i310);
                iArr[1] = Math.max(0, -i310);
                if (zP) {
                    e eVar10 = (e) this.f2180b.getLayoutParams();
                    int measuredWidth5 = iMin - this.f2180b.getMeasuredWidth();
                    int measuredHeight4 = this.f2180b.getMeasuredHeight() + paddingTop;
                    this.f2180b.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i20 = measuredWidth5 - this.f2194q;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) eVar10).bottomMargin;
                } else {
                    i20 = iMin;
                }
                if (zP2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f2181c.getLayoutParams())).topMargin;
                    this.f2181c.layout(iMin - this.f2181c.getMeasuredWidth(), i311, iMin, this.f2181c.getMeasuredHeight() + i311);
                    i21 = iMin - this.f2194q;
                } else {
                    i21 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i20, i21);
                }
            } else {
                if (z11) {
                    i16 = this.f2193p;
                } else {
                    i16 = 0;
                }
                int i312 = i16 - iArr[0];
                iMax += Math.max(0, i312);
                iArr[0] = Math.max(0, -i312);
                if (zP) {
                    e eVar11 = (e) this.f2180b.getLayoutParams();
                    int measuredWidth6 = this.f2180b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f2180b.getMeasuredHeight() + paddingTop;
                    this.f2180b.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i17 = measuredWidth6 + this.f2194q;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) eVar11).bottomMargin;
                } else {
                    i17 = iMax;
                }
                if (zP2) {
                    int i313 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f2181c.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.f2181c.getMeasuredWidth() + iMax;
                    this.f2181c.layout(iMax, i313, measuredWidth7, this.f2181c.getMeasuredHeight() + i313);
                    i18 = measuredWidth7 + this.f2194q;
                } else {
                    i18 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i17, i18);
                }
            }
        } else {
            if (zP) {
                appCompatTextView = this.f2180b;
            } else {
                appCompatTextView = this.f2181c;
            }
            if (zP2) {
                appCompatTextView2 = this.f2181c;
            } else {
                appCompatTextView2 = this.f2180b;
            }
            eVar = (e) appCompatTextView.getLayoutParams();
            eVar2 = (e) appCompatTextView2.getLayoutParams();
            if (zP) {
            }
            i14 = this.f2199w & ShapeTypes.BORDER_CALLOUT_2;
            i15 = paddingLeft;
            if (i14 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.f2195r;
            } else if (i14 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i22 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.f2195r;
                if (iMax2 < i22) {
                    iMax2 = i22;
                } else {
                    i23 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i24 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                    i25 = this.f2196s;
                    if (i23 < i24 + i25) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) eVar2).bottomMargin + i25) - i23));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin) - this.f2196s) - measuredHeight;
            }
            if (z12) {
                if (z11) {
                    i19 = this.f2193p;
                } else {
                    i19 = 0;
                }
                int i314 = i19 - iArr[1];
                iMin -= Math.max(0, i314);
                iArr[1] = Math.max(0, -i314);
                if (zP) {
                    e eVar12 = (e) this.f2180b.getLayoutParams();
                    int measuredWidth8 = iMin - this.f2180b.getMeasuredWidth();
                    int measuredHeight6 = this.f2180b.getMeasuredHeight() + paddingTop;
                    this.f2180b.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i20 = measuredWidth8 - this.f2194q;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) eVar12).bottomMargin;
                } else {
                    i20 = iMin;
                }
                if (zP2) {
                    int i315 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f2181c.getLayoutParams())).topMargin;
                    this.f2181c.layout(iMin - this.f2181c.getMeasuredWidth(), i315, iMin, this.f2181c.getMeasuredHeight() + i315);
                    i21 = iMin - this.f2194q;
                } else {
                    i21 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i20, i21);
                }
            } else {
                if (z11) {
                    i16 = this.f2193p;
                } else {
                    i16 = 0;
                }
                int i316 = i16 - iArr[0];
                iMax += Math.max(0, i316);
                iArr[0] = Math.max(0, -i316);
                if (zP) {
                    e eVar13 = (e) this.f2180b.getLayoutParams();
                    int measuredWidth9 = this.f2180b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f2180b.getMeasuredHeight() + paddingTop;
                    this.f2180b.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i17 = measuredWidth9 + this.f2194q;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) eVar13).bottomMargin;
                } else {
                    i17 = iMax;
                }
                if (zP2) {
                    int i317 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f2181c.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.f2181c.getMeasuredWidth() + iMax;
                    this.f2181c.layout(iMax, i317, measuredWidth10, this.f2181c.getMeasuredHeight() + i317);
                    i18 = measuredWidth10 + this.f2194q;
                } else {
                    i18 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i17, i18);
                }
            }
        }
        arrayList = this.D;
        a(3, arrayList);
        size = arrayList.size();
        iL2 = iMax;
        while (i26 < size) {
            iL2 = l(arrayList.get(i26), iL2, iMin2, iArr);
        }
        i27 = iMin2;
        a(5, arrayList);
        size2 = arrayList.size();
        while (i28 < size2) {
            iMin = m(arrayList.get(i28), iMin, i27, iArr);
        }
        a(1, arrayList);
        int i43 = iArr[0];
        i29 = iArr[1];
        size3 = arrayList.size();
        i30 = i43;
        i31 = 0;
        measuredWidth = 0;
        while (i31 < size3) {
            View view3 = arrayList.get(i31);
            e eVar14 = (e) view3.getLayoutParams();
            int i44 = ((ViewGroup.MarginLayoutParams) eVar14).leftMargin - i30;
            int i45 = ((ViewGroup.MarginLayoutParams) eVar14).rightMargin - i29;
            int iMax7 = Math.max(0, i44);
            int iMax8 = Math.max(0, i45);
            int iMax9 = Math.max(0, -i44);
            int iMax10 = Math.max(0, -i45);
            measuredWidth += view3.getMeasuredWidth() + iMax7 + iMax8;
            i31++;
            i29 = iMax10;
            i30 = iMax9;
        }
        i33 = ((((width - i15) - paddingRight) / 2) + i15) - (measuredWidth / 2);
        i34 = measuredWidth + i33;
        if (i33 >= iL2) {
            if (i34 > iMin) {
                iL2 = i33 - (i34 - iMin);
            } else {
                iL2 = i33;
            }
        }
        size4 = arrayList.size();
        while (i32 < size4) {
            iL2 = l(arrayList.get(i32), iL2, i27, iArr);
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        int iMax;
        int iCombineMeasuredStates;
        int i13;
        int iCombineMeasuredStates2;
        int iMax2;
        int iJ;
        boolean z10;
        boolean zA = i1.a(this);
        int i14 = !zA ? 1 : 0;
        if (p(this.d)) {
            o(this.d, i10, 0, i11, this.f2192o);
            i12 = i(this.d) + this.d.getMeasuredWidth();
            iMax = Math.max(0, j(this.d) + this.d.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.d.getMeasuredState());
        } else {
            i12 = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (p(this.f2185h)) {
            o(this.f2185h, i10, 0, i11, this.f2192o);
            i12 = i(this.f2185h) + this.f2185h.getMeasuredWidth();
            iMax = Math.max(iMax, j(this.f2185h) + this.f2185h.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2185h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, i12) + 0;
        int iMax4 = Math.max(0, currentContentInsetStart - i12);
        int[] iArr = this.F;
        iArr[zA ? 1 : 0] = iMax4;
        if (p(this.f2179a)) {
            o(this.f2179a, i10, iMax3, i11, this.f2192o);
            i13 = i(this.f2179a) + this.f2179a.getMeasuredWidth();
            iMax = Math.max(iMax, j(this.f2179a) + this.f2179a.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2179a.getMeasuredState());
        } else {
            i13 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, i13);
        iArr[i14] = Math.max(0, currentContentInsetEnd - i13);
        if (p(this.f2186i)) {
            iMax5 += n(this.f2186i, i10, iMax5, i11, 0, iArr);
            iMax = Math.max(iMax, j(this.f2186i) + this.f2186i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2186i.getMeasuredState());
        }
        if (p(this.f2182e)) {
            iMax5 += n(this.f2182e, i10, iMax5, i11, 0, iArr);
            iMax = Math.max(iMax, j(this.f2182e) + this.f2182e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2182e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (((e) childAt.getLayoutParams()).f2208b == 0 && p(childAt)) {
                iMax5 += n(childAt, i10, iMax5, i11, 0, iArr);
                iMax = Math.max(iMax, j(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i16 = this.f2195r + this.f2196s;
        int i17 = this.f2193p + this.f2194q;
        if (p(this.f2180b)) {
            n(this.f2180b, i10, iMax5 + i17, i11, i16, iArr);
            int i18 = i(this.f2180b) + this.f2180b.getMeasuredWidth();
            iJ = j(this.f2180b) + this.f2180b.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f2180b.getMeasuredState());
            iMax2 = i18;
        } else {
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
            iJ = 0;
        }
        if (p(this.f2181c)) {
            iMax2 = Math.max(iMax2, n(this.f2181c, i10, iMax5 + i17, i11, iJ + i16, iArr));
            iJ += j(this.f2181c) + this.f2181c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f2181c.getMeasuredState());
        }
        int iMax6 = Math.max(iMax, iJ);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax6;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax5 + iMax2, getSuggestedMinimumWidth()), i10, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16);
        if (!this.N) {
            z10 = false;
            break;
        }
        int childCount2 = getChildCount();
        int i19 = 0;
        while (true) {
            if (i19 >= childCount2) {
                z10 = true;
                break;
            }
            View childAt2 = getChildAt(i19);
            if (p(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                z10 = false;
                break;
            }
            i19++;
        }
        setMeasuredDimension(iResolveSizeAndState, z10 ? 0 : iResolveSizeAndState2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.f15396a);
        ActionMenuView actionMenuView = this.f2179a;
        androidx.appcompat.view.menu.g gVar2 = actionMenuView != null ? actionMenuView.f1944p : null;
        int i10 = gVar.f2209c;
        if (i10 != 0 && this.K != null && gVar2 != null && (menuItemFindItem = gVar2.findItem(i10)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (gVar.d) {
            b bVar = this.O;
            removeCallbacks(bVar);
            post(bVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        int i11;
        super.onRtlPropertiesChanged(i10);
        if (this.t == null) {
            this.t = new o0();
        }
        o0 o0Var = this.t;
        boolean z10 = i10 == 1;
        if (z10 == o0Var.f2468g) {
            return;
        }
        o0Var.f2468g = z10;
        if (o0Var.f2469h) {
            if (z10) {
                int i12 = o0Var.d;
                if (i12 == Integer.MIN_VALUE) {
                    i12 = o0Var.f2466e;
                }
                o0Var.f2463a = i12;
                i11 = o0Var.f2465c;
                if (i11 == Integer.MIN_VALUE) {
                }
            } else {
                int i13 = o0Var.f2465c;
                if (i13 == Integer.MIN_VALUE) {
                    i13 = o0Var.f2466e;
                }
                o0Var.f2463a = i13;
                i11 = o0Var.d;
                if (i11 == Integer.MIN_VALUE) {
                }
            }
            o0Var.f2464b = i11;
        }
        o0Var.f2463a = o0Var.f2466e;
        i11 = o0Var.f2467f;
        o0Var.f2464b = i11;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.i iVar;
        g gVar = new g(super.onSaveInstanceState());
        d dVar = this.K;
        if (dVar != null && (iVar = dVar.f2206b) != null) {
            gVar.f2209c = iVar.f1830a;
        }
        ActionMenuView actionMenuView = this.f2179a;
        boolean z10 = false;
        if (actionMenuView != null) {
            androidx.appcompat.widget.c cVar = actionMenuView.t;
            if (cVar != null && cVar.m()) {
                z10 = true;
            }
        }
        gVar.d = z10;
        return gVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.B = false;
        }
        if (!this.B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.B = false;
        }
        return true;
    }

    public final boolean p(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void setCollapseContentDescription(int i10) {
        setCollapseContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        AppCompatImageButton appCompatImageButton = this.f2185h;
        if (appCompatImageButton != null) {
            appCompatImageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(int i10) {
        setCollapseIcon(s0.a.c(getContext(), i10));
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f2185h.setImageDrawable(drawable);
        } else {
            AppCompatImageButton appCompatImageButton = this.f2185h;
            if (appCompatImageButton != null) {
                appCompatImageButton.setImageDrawable(this.f2183f);
            }
        }
    }

    public void setCollapsible(boolean z10) {
        this.N = z10;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f2198v) {
            this.f2198v = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f2197u) {
            this.f2197u = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i10) {
        setLogo(s0.a.c(getContext(), i10));
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f2182e == null) {
                this.f2182e = new AppCompatImageView(getContext());
            }
            if (!k(this.f2182e)) {
                b(this.f2182e, true);
            }
        } else {
            AppCompatImageView appCompatImageView = this.f2182e;
            if (appCompatImageView != null && k(appCompatImageView)) {
                removeView(this.f2182e);
                this.E.remove(this.f2182e);
            }
        }
        AppCompatImageView appCompatImageView2 = this.f2182e;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(int i10) {
        setLogoDescription(getContext().getText(i10));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f2182e == null) {
            this.f2182e = new AppCompatImageView(getContext());
        }
        AppCompatImageView appCompatImageView = this.f2182e;
        if (appCompatImageView != null) {
            appCompatImageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(int i10) {
        setNavigationContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            f();
        }
        AppCompatImageButton appCompatImageButton = this.d;
        if (appCompatImageButton != null) {
            appCompatImageButton.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(int i10) {
        setNavigationIcon(s0.a.c(getContext(), i10));
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            f();
            if (!k(this.d)) {
                b(this.d, true);
            }
        } else {
            AppCompatImageButton appCompatImageButton = this.d;
            if (appCompatImageButton != null && k(appCompatImageButton)) {
                removeView(this.d);
                this.E.remove(this.d);
            }
        }
        AppCompatImageButton appCompatImageButton2 = this.d;
        if (appCompatImageButton2 != null) {
            appCompatImageButton2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        f();
        this.d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(f fVar) {
        this.G = fVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        d();
        this.f2179a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i10) {
        if (this.f2188k != i10) {
            this.f2188k = i10;
            if (i10 == 0) {
                this.f2187j = getContext();
            } else {
                this.f2187j = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setSubtitle(int i10) {
        setSubtitle(getContext().getText(i10));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            AppCompatTextView appCompatTextView = this.f2181c;
            if (appCompatTextView != null && k(appCompatTextView)) {
                removeView(this.f2181c);
                this.E.remove(this.f2181c);
            }
        } else {
            if (this.f2181c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(context);
                this.f2181c = appCompatTextView2;
                appCompatTextView2.setSingleLine();
                this.f2181c.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f2190m;
                if (i10 != 0) {
                    this.f2181c.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.f2181c.setTextColor(colorStateList);
                }
            }
            if (!k(this.f2181c)) {
                b(this.f2181c, true);
            }
        }
        AppCompatTextView appCompatTextView3 = this.f2181c;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.f2200y = charSequence;
    }

    public void setSubtitleTextColor(int i10) {
        setSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        AppCompatTextView appCompatTextView = this.f2181c;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setTitle(int i10) {
        setTitle(getContext().getText(i10));
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            AppCompatTextView appCompatTextView = this.f2180b;
            if (appCompatTextView != null && k(appCompatTextView)) {
                removeView(this.f2180b);
                this.E.remove(this.f2180b);
            }
        } else {
            if (this.f2180b == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(context);
                this.f2180b = appCompatTextView2;
                appCompatTextView2.setSingleLine();
                this.f2180b.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f2189l;
                if (i10 != 0) {
                    this.f2180b.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f2201z;
                if (colorStateList != null) {
                    this.f2180b.setTextColor(colorStateList);
                }
            }
            if (!k(this.f2180b)) {
                b(this.f2180b, true);
            }
        }
        AppCompatTextView appCompatTextView3 = this.f2180b;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.x = charSequence;
    }

    public void setTitleMarginBottom(int i10) {
        this.f2196s = i10;
        requestLayout();
    }

    public void setTitleMarginEnd(int i10) {
        this.f2194q = i10;
        requestLayout();
    }

    public void setTitleMarginStart(int i10) {
        this.f2193p = i10;
        requestLayout();
    }

    public void setTitleMarginTop(int i10) {
        this.f2195r = i10;
        requestLayout();
    }

    public void setTitleTextColor(int i10) {
        setTitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f2201z = colorStateList;
        AppCompatTextView appCompatTextView = this.f2180b;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }
}
