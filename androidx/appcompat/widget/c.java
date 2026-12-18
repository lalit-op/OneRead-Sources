package androidx.appcompat.widget;

import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c extends androidx.appcompat.view.menu.b implements n4.b.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f2229j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f2230k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2231l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2232m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2233n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2234o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2235p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2236q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2237r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final SparseBooleanArray f2238s;
    public e t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public a f2239u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public RunnableC0016c f2240v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public b f2241w;
    public final f x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f2242y;

    public class a extends androidx.appcompat.view.menu.l {
        public a(Context context, androidx.appcompat.view.menu.r rVar, View view) {
            super(context, rVar, view, false);
            if (!((rVar.A.x & 32) == 32)) {
                View view2 = c.this.f2229j;
                this.f1867f = view2 == null ? (View) c.this.f1762h : view2;
            }
            f fVar = c.this.x;
            this.f1870i = fVar;
            androidx.appcompat.view.menu.k kVar = this.f1871j;
            if (kVar != null) {
                kVar.e(fVar);
            }
        }

        @Override // androidx.appcompat.view.menu.l
        public final void c() {
            c cVar = c.this;
            cVar.f2239u = null;
            cVar.f2242y = 0;
            super.c();
        }
    }

    public class b extends ActionMenuItemView.b {
        public b() {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    public class RunnableC0016c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f2245a;

        public RunnableC0016c(e eVar) {
            this.f2245a = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            androidx.appcompat.view.menu.g.a aVar;
            c cVar = c.this;
            androidx.appcompat.view.menu.g gVar = cVar.f1758c;
            if (gVar != null && (aVar = gVar.f1809e) != null) {
                aVar.b(gVar);
            }
            View view = (View) cVar.f1762h;
            if (view != null && view.getWindowToken() != null) {
                e eVar = this.f2245a;
                boolean z10 = true;
                if (!eVar.b()) {
                    if (eVar.f1867f == null) {
                        z10 = false;
                    } else {
                        eVar.d(0, 0, false, false);
                    }
                }
                if (z10) {
                    cVar.t = eVar;
                }
            }
            cVar.f2240v = null;
        }
    }

    public class d extends AppCompatImageView implements ActionMenuView.a {

        public class a extends j0 {
            public a(View view) {
                super(view);
            }

            @Override // androidx.appcompat.widget.j0
            public final androidx.appcompat.view.menu.p b() {
                e eVar = c.this.t;
                if (eVar == null) {
                    return null;
                }
                return eVar.a();
            }

            @Override // androidx.appcompat.widget.j0
            public final boolean c() {
                c.this.o();
                return true;
            }

            @Override // androidx.appcompat.widget.j0
            public final boolean d() {
                c cVar = c.this;
                if (cVar.f2240v != null) {
                    return false;
                }
                cVar.i();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            e1.a(this, getContentDescription());
            setOnTouchListener(new a(this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public final boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public final boolean c() {
            return false;
        }

        @Override // android.view.View
        public final boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            c.this.o();
            return true;
        }

        @Override // android.widget.ImageView
        public final boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                background.setHotspotBounds(paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    public class e extends androidx.appcompat.view.menu.l {
        public e(Context context, androidx.appcompat.view.menu.g gVar, d dVar) {
            super(context, gVar, dVar, true);
            this.f1868g = 8388613;
            f fVar = c.this.x;
            this.f1870i = fVar;
            androidx.appcompat.view.menu.k kVar = this.f1871j;
            if (kVar != null) {
                kVar.e(fVar);
            }
        }

        @Override // androidx.appcompat.view.menu.l
        public final void c() {
            c cVar = c.this;
            androidx.appcompat.view.menu.g gVar = cVar.f1758c;
            if (gVar != null) {
                gVar.c(true);
            }
            cVar.t = null;
            super.c();
        }
    }

    public class f implements androidx.appcompat.view.menu.m.a {
        public f() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public final void b(androidx.appcompat.view.menu.g gVar, boolean z10) {
            if (gVar instanceof androidx.appcompat.view.menu.r) {
                gVar.k().c(false);
            }
            androidx.appcompat.view.menu.m.a aVar = c.this.f1759e;
            if (aVar != null) {
                aVar.b(gVar, z10);
            }
        }

        @Override // androidx.appcompat.view.menu.m.a
        public final boolean c(androidx.appcompat.view.menu.g gVar) {
            c cVar = c.this;
            if (gVar == cVar.f1758c) {
                return false;
            }
            cVar.f2242y = ((androidx.appcompat.view.menu.r) gVar).A.f1830a;
            androidx.appcompat.view.menu.m.a aVar = cVar.f1759e;
            if (aVar != null) {
                return aVar.c(gVar);
            }
            return false;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class g implements Parcelable {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2251a;

        public class a implements Parcelable.Creator<g> {
            @Override // android.os.Parcelable.Creator
            public final g createFromParcel(Parcel parcel) {
                return new g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final g[] newArray(int i10) {
                return new g[i10];
            }
        }

        public g() {
        }

        public g(Parcel parcel) {
            this.f2251a = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f2251a);
        }
    }

    public c(Context context) {
        super(context);
        this.f2238s = new SparseBooleanArray();
        this.x = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View a(androidx.appcompat.view.menu.i iVar, View view, ViewGroup viewGroup) {
        androidx.appcompat.view.menu.n.a aVar;
        View actionView = iVar.getActionView();
        if (actionView == null || iVar.e()) {
            if (view instanceof androidx.appcompat.view.menu.n.a) {
                aVar = (androidx.appcompat.view.menu.n.a) view;
            } else {
                aVar = (androidx.appcompat.view.menu.n.a) this.d.inflate(this.f1761g, viewGroup, false);
            }
            aVar.d(iVar);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.f1762h);
            if (this.f2241w == null) {
                this.f2241w = new b();
            }
            actionMenuItemView.setPopupCallback(this.f2241w);
            actionView = (View) aVar;
        }
        actionView.setVisibility(iVar.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!((ActionMenuView) viewGroup).checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.m
    public final void b(androidx.appcompat.view.menu.g gVar, boolean z10) {
        i();
        a aVar = this.f2239u;
        if (aVar != null && aVar.b()) {
            aVar.f1871j.dismiss();
        }
        androidx.appcompat.view.menu.m.a aVar2 = this.f1759e;
        if (aVar2 != null) {
            aVar2.b(gVar, z10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.m
    public final void c(boolean z10) {
        int i10;
        boolean z11;
        ViewGroup viewGroup = (ViewGroup) this.f1762h;
        ArrayList<androidx.appcompat.view.menu.i> arrayList = null;
        boolean z12 = false;
        if (viewGroup != null) {
            androidx.appcompat.view.menu.g gVar = this.f1758c;
            if (gVar != null) {
                gVar.i();
                ArrayList<androidx.appcompat.view.menu.i> arrayListL = this.f1758c.l();
                int size = arrayListL.size();
                i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    androidx.appcompat.view.menu.i iVar = arrayListL.get(i11);
                    if ((iVar.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i10);
                        androidx.appcompat.view.menu.i itemData = childAt instanceof androidx.appcompat.view.menu.n.a ? ((androidx.appcompat.view.menu.n.a) childAt).getItemData() : null;
                        View viewA = a(iVar, childAt, viewGroup);
                        if (iVar != itemData) {
                            viewA.setPressed(false);
                            viewA.jumpDrawablesToCurrentState();
                        }
                        if (viewA != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewA.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewA);
                            }
                            ((ViewGroup) this.f1762h).addView(viewA, i10);
                        }
                        i10++;
                    }
                }
            } else {
                i10 = 0;
            }
            while (i10 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i10) == this.f2229j) {
                    z11 = false;
                } else {
                    viewGroup.removeViewAt(i10);
                    z11 = true;
                }
                if (!z11) {
                    i10++;
                }
            }
        }
        ((View) this.f1762h).requestLayout();
        androidx.appcompat.view.menu.g gVar2 = this.f1758c;
        if (gVar2 != null) {
            gVar2.i();
            ArrayList<androidx.appcompat.view.menu.i> arrayList2 = gVar2.f1813i;
            int size2 = arrayList2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                n4.b bVar = arrayList2.get(i12).A;
                if (bVar != null) {
                    bVar.f14718a = this;
                }
            }
        }
        androidx.appcompat.view.menu.g gVar3 = this.f1758c;
        if (gVar3 != null) {
            gVar3.i();
            arrayList = gVar3.f1814j;
        }
        if (this.f2232m && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z12 = !arrayList.get(0).C;
            } else if (size3 > 0) {
                z12 = true;
            }
        }
        d dVar = this.f2229j;
        if (z12) {
            if (dVar == null) {
                this.f2229j = new d(this.f1756a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f2229j.getParent();
            if (viewGroup3 != this.f1762h) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f2229j);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f1762h;
                d dVar2 = this.f2229j;
                actionMenuView.getClass();
                ActionMenuView.c cVar = new ActionMenuView.c();
                cVar.f2047b = 16;
                cVar.f1953c = true;
                actionMenuView.addView(dVar2, cVar);
            }
        } else if (dVar != null) {
            Object parent = dVar.getParent();
            Object obj = this.f1762h;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.f2229j);
            }
        }
        ((ActionMenuView) this.f1762h).setOverflowReserved(this.f2232m);
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean d() {
        ArrayList<androidx.appcompat.view.menu.i> arrayListL;
        int size;
        int i10;
        boolean z10;
        c cVar = this;
        androidx.appcompat.view.menu.g gVar = cVar.f1758c;
        if (gVar != null) {
            arrayListL = gVar.l();
            size = arrayListL.size();
        } else {
            arrayListL = null;
            size = 0;
        }
        int i11 = cVar.f2236q;
        int i12 = cVar.f2235p;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) cVar.f1762h;
        int i13 = 0;
        boolean z11 = false;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            i10 = 2;
            z10 = true;
            if (i13 >= size) {
                break;
            }
            androidx.appcompat.view.menu.i iVar = arrayListL.get(i13);
            int i16 = iVar.f1851y;
            if ((i16 & 2) == 2) {
                i14++;
            } else if ((i16 & 1) == 1) {
                i15++;
            } else {
                z11 = true;
            }
            if (cVar.f2237r && iVar.C) {
                i11 = 0;
            }
            i13++;
        }
        if (cVar.f2232m && (z11 || i15 + i14 > i11)) {
            i11--;
        }
        int i17 = i11 - i14;
        SparseBooleanArray sparseBooleanArray = cVar.f2238s;
        sparseBooleanArray.clear();
        int i18 = 0;
        int i19 = 0;
        while (i18 < size) {
            androidx.appcompat.view.menu.i iVar2 = arrayListL.get(i18);
            int i20 = iVar2.f1851y;
            boolean z12 = (i20 & 2) == i10;
            int i21 = iVar2.f1831b;
            if (z12) {
                View viewA = cVar.a(iVar2, null, viewGroup);
                viewA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewA.getMeasuredWidth();
                i12 -= measuredWidth;
                if (i19 == 0) {
                    i19 = measuredWidth;
                }
                if (i21 != 0) {
                    sparseBooleanArray.put(i21, z10);
                }
                iVar2.g(z10);
            } else {
                if ((i20 & 1) == z10) {
                    boolean z13 = sparseBooleanArray.get(i21);
                    boolean z14 = (i17 > 0 || z13) && i12 > 0;
                    if (z14) {
                        View viewA2 = cVar.a(iVar2, null, viewGroup);
                        viewA2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewA2.getMeasuredWidth();
                        i12 -= measuredWidth2;
                        if (i19 == 0) {
                            i19 = measuredWidth2;
                        }
                        z14 &= i12 + i19 > 0;
                    }
                    if (z14 && i21 != 0) {
                        sparseBooleanArray.put(i21, true);
                    } else if (z13) {
                        sparseBooleanArray.put(i21, false);
                        for (int i22 = 0; i22 < i18; i22++) {
                            androidx.appcompat.view.menu.i iVar3 = arrayListL.get(i22);
                            if (iVar3.f1831b == i21) {
                                if ((iVar3.x & 32) == 32) {
                                    i17++;
                                }
                                iVar3.g(false);
                            }
                        }
                    }
                    if (z14) {
                        i17--;
                    }
                    iVar2.g(z14);
                } else {
                    iVar2.g(false);
                }
                i18++;
                i10 = 2;
                cVar = this;
                z10 = true;
            }
            i18++;
            i10 = 2;
            cVar = this;
            z10 = true;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public final void g(Context context, androidx.appcompat.view.menu.g gVar) {
        this.f1757b = context;
        LayoutInflater.from(context);
        this.f1758c = gVar;
        Resources resources = context.getResources();
        if (!this.f2233n) {
            this.f2232m = true;
        }
        int i10 = 2;
        this.f2234o = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i11 = configuration.screenWidthDp;
        int i12 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i11 > 600 || ((i11 > 960 && i12 > 720) || (i11 > 720 && i12 > 960))) {
            i10 = 5;
        } else if (i11 >= 500 || ((i11 > 640 && i12 > 480) || (i11 > 480 && i12 > 640))) {
            i10 = 4;
        } else if (i11 >= 360) {
            i10 = 3;
        }
        this.f2236q = i10;
        int measuredWidth = this.f2234o;
        if (this.f2232m) {
            if (this.f2229j == null) {
                d dVar = new d(this.f1756a);
                this.f2229j = dVar;
                if (this.f2231l) {
                    dVar.setImageDrawable(this.f2230k);
                    this.f2230k = null;
                    this.f2231l = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f2229j.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f2229j.getMeasuredWidth();
        } else {
            this.f2229j = null;
        }
        this.f2235p = measuredWidth;
        float f10 = resources.getDisplayMetrics().density;
    }

    @Override // androidx.appcompat.view.menu.m
    public final void h(Parcelable parcelable) {
        int i10;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof g) && (i10 = ((g) parcelable).f2251a) > 0 && (menuItemFindItem = this.f1758c.findItem(i10)) != null) {
            j((androidx.appcompat.view.menu.r) menuItemFindItem.getSubMenu());
        }
    }

    public final boolean i() {
        Object obj;
        RunnableC0016c runnableC0016c = this.f2240v;
        if (runnableC0016c != null && (obj = this.f1762h) != null) {
            ((View) obj).removeCallbacks(runnableC0016c);
            this.f2240v = null;
            return true;
        }
        e eVar = this.t;
        if (eVar == null) {
            return false;
        }
        if (eVar.b()) {
            eVar.f1871j.dismiss();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.m
    public final boolean j(androidx.appcompat.view.menu.r rVar) {
        View childAt;
        boolean z10;
        boolean z11 = false;
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.r rVar2 = rVar;
        while (true) {
            androidx.appcompat.view.menu.g gVar = rVar2.f1895z;
            if (gVar == this.f1758c) {
                break;
            }
            rVar2 = (androidx.appcompat.view.menu.r) gVar;
        }
        ViewGroup viewGroup = (ViewGroup) this.f1762h;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            int i10 = 0;
            while (true) {
                if (i10 >= childCount) {
                    childAt = 0;
                    break;
                }
                childAt = viewGroup.getChildAt(i10);
                if ((childAt instanceof androidx.appcompat.view.menu.n.a) && ((androidx.appcompat.view.menu.n.a) childAt).getItemData() == rVar2.A) {
                    break;
                }
                i10++;
            }
        } else {
            childAt = 0;
            break;
        }
        if (childAt == 0) {
            return false;
        }
        this.f2242y = rVar.A.f1830a;
        int size = rVar.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                z10 = false;
                break;
            }
            MenuItem item = rVar.getItem(i11);
            if (item.isVisible() && item.getIcon() != null) {
                z10 = true;
                break;
            }
            i11++;
        }
        a aVar = new a(this.f1757b, rVar, childAt);
        this.f2239u = aVar;
        aVar.f1869h = z10;
        androidx.appcompat.view.menu.k kVar = aVar.f1871j;
        if (kVar != null) {
            kVar.p(z10);
        }
        a aVar2 = this.f2239u;
        if (aVar2.b()) {
            z11 = true;
        } else if (aVar2.f1867f != null) {
            aVar2.d(0, 0, false, false);
            z11 = true;
        }
        if (!z11) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
        androidx.appcompat.view.menu.m.a aVar3 = this.f1759e;
        if (aVar3 != null) {
            aVar3.c(rVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public final Parcelable k() {
        g gVar = new g();
        gVar.f2251a = this.f2242y;
        return gVar;
    }

    public final boolean m() {
        e eVar = this.t;
        return eVar != null && eVar.b();
    }

    public final void n(boolean z10) {
        if (z10) {
            androidx.appcompat.view.menu.m.a aVar = this.f1759e;
            if (aVar != null) {
                aVar.c(this.f1758c);
                return;
            }
            return;
        }
        androidx.appcompat.view.menu.g gVar = this.f1758c;
        if (gVar != null) {
            gVar.c(false);
        }
    }

    public final boolean o() {
        androidx.appcompat.view.menu.g gVar;
        if (!this.f2232m || m() || (gVar = this.f1758c) == null || this.f1762h == null || this.f2240v != null) {
            return false;
        }
        gVar.i();
        if (gVar.f1814j.isEmpty()) {
            return false;
        }
        RunnableC0016c runnableC0016c = new RunnableC0016c(new e(this.f1757b, this.f1758c, this.f2229j));
        this.f2240v = runnableC0016c;
        ((View) this.f1762h).post(runnableC0016c);
        return true;
    }
}
