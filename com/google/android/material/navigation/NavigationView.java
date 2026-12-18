package com.google.android.material.navigation;

import a.m;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.widget.a1;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import n4.x;
import qc.c.C0182c;
import qc.c.h;
import qc.i;
import vc.k;
import w0.f;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationView extends ScrimInsetsFrameLayout {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f7900l = {R.attr.state_checked};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f7901m = {-16842910};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qc.b f7902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final qc.c f7903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f7905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f f7906j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public rc.a f7907k;

    public class a implements g.a {
        public a() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public final boolean a(g gVar, MenuItem menuItem) {
            NavigationView.this.getClass();
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public final void b(g gVar) {
        }
    }

    public interface b {
    }

    public static class c extends q4.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Bundle f7909c;

        public static class a implements Parcelable.ClassLoaderCreator<c> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new c[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f7909c = parcel.readBundle(classLoader);
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // q4.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f15396a, i10);
            parcel.writeBundle(this.f7909c);
        }
    }

    public NavigationView(Context context) {
        this(context, null);
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, alldocumentreader.office.viewer.filereader.R.attr.navigationViewStyle);
    }

    public NavigationView(Context context, AttributeSet attributeSet, int i10) {
        int i11;
        boolean z10;
        super(zc.a.a(context, attributeSet, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_Design_NavigationView), attributeSet, i10);
        qc.c cVar = new qc.c();
        this.f7903g = cVar;
        this.f7905i = new int[2];
        Context context2 = getContext();
        qc.b bVar = new qc.b(context2);
        this.f7902f = bVar;
        int[] iArr = a0.a.F;
        i.a(context2, attributeSet, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_Design_NavigationView);
        i.b(context2, attributeSet, iArr, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_Design_NavigationView, new int[0]);
        a1 a1Var = new a1(context2, context2.obtainStyledAttributes(attributeSet, iArr, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_Design_NavigationView));
        if (a1Var.l(0)) {
            Drawable drawableE = a1Var.e(0);
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.q(this, drawableE);
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            Drawable background = getBackground();
            vc.g gVar = new vc.g();
            if (background instanceof ColorDrawable) {
                gVar.l(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            gVar.i(context2);
            WeakHashMap<View, s> weakHashMap2 = n.f14736a;
            n.c.q(this, gVar);
        }
        if (a1Var.l(3)) {
            setElevation(a1Var.d(3, 0));
        }
        setFitsSystemWindows(a1Var.a(1, false));
        this.f7904h = a1Var.d(2, 0);
        ColorStateList colorStateListB = a1Var.l(9) ? a1Var.b(9) : b(R.attr.textColorSecondary);
        if (a1Var.l(18)) {
            i11 = a1Var.i(18, 0);
            z10 = true;
        } else {
            i11 = 0;
            z10 = false;
        }
        if (a1Var.l(8)) {
            setItemIconSize(a1Var.d(8, 0));
        }
        ColorStateList colorStateListB2 = a1Var.l(19) ? a1Var.b(19) : null;
        if (!z10 && colorStateListB2 == null) {
            colorStateListB2 = b(R.attr.textColorPrimary);
        }
        Drawable drawableE2 = a1Var.e(5);
        if (drawableE2 == null) {
            if (a1Var.l(11) || a1Var.l(12)) {
                vc.g gVar2 = new vc.g(new k(k.a(getContext(), a1Var.i(11, 0), a1Var.i(12, 0), new vc.a(0))));
                gVar2.l(sc.c.b(getContext(), a1Var, 13));
                drawableE2 = new InsetDrawable((Drawable) gVar2, a1Var.d(16, 0), a1Var.d(17, 0), a1Var.d(15, 0), a1Var.d(14, 0));
            }
        }
        if (a1Var.l(6)) {
            cVar.f15549l = a1Var.d(6, 0);
            cVar.c(false);
        }
        int iD = a1Var.d(7, 0);
        setItemMaxLines(a1Var.h(10, 1));
        bVar.f1809e = new a();
        cVar.d = 1;
        cVar.g(context2, bVar);
        cVar.f15547j = colorStateListB;
        cVar.c(false);
        int overScrollMode = getOverScrollMode();
        cVar.t = overScrollMode;
        NavigationMenuView navigationMenuView = cVar.f15539a;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(overScrollMode);
        }
        if (z10) {
            cVar.f15544g = i11;
            cVar.f15545h = true;
            cVar.c(false);
        }
        cVar.f15546i = colorStateListB2;
        cVar.c(false);
        cVar.f15548k = drawableE2;
        cVar.c(false);
        cVar.f15550m = iD;
        cVar.c(false);
        bVar.b(cVar, bVar.f1806a);
        if (cVar.f15539a == null) {
            NavigationMenuView navigationMenuView2 = (NavigationMenuView) cVar.f15543f.inflate(alldocumentreader.office.viewer.filereader.R.layout.design_navigation_menu, (ViewGroup) this, false);
            cVar.f15539a = navigationMenuView2;
            navigationMenuView2.setAccessibilityDelegateCompat(cVar.new h(cVar.f15539a));
            if (cVar.f15542e == null) {
                cVar.f15542e = cVar.new C0182c();
            }
            int i12 = cVar.t;
            if (i12 != -1) {
                cVar.f15539a.setOverScrollMode(i12);
            }
            cVar.f15540b = (LinearLayout) cVar.f15543f.inflate(alldocumentreader.office.viewer.filereader.R.layout.design_navigation_item_header, (ViewGroup) cVar.f15539a, false);
            cVar.f15539a.setAdapter(cVar.f15542e);
        }
        addView(cVar.f15539a);
        if (a1Var.l(20)) {
            int i13 = a1Var.i(20, 0);
            qc.c.C0182c c0182c = cVar.f15542e;
            if (c0182c != null) {
                c0182c.f15561i = true;
            }
            getMenuInflater().inflate(i13, bVar);
            qc.c.C0182c c0182c2 = cVar.f15542e;
            if (c0182c2 != null) {
                c0182c2.f15561i = false;
            }
            cVar.c(false);
        }
        if (a1Var.l(4)) {
            cVar.f15540b.addView(cVar.f15543f.inflate(a1Var.i(4, 0), (ViewGroup) cVar.f15540b, false));
            NavigationMenuView navigationMenuView3 = cVar.f15539a;
            navigationMenuView3.setPadding(0, 0, 0, navigationMenuView3.getPaddingBottom());
        }
        a1Var.n();
        this.f7907k = new rc.a(this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f7907k);
    }

    private MenuInflater getMenuInflater() {
        if (this.f7906j == null) {
            this.f7906j = new f(getContext());
        }
        return this.f7906j;
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    public final void a(x xVar) {
        qc.c cVar = this.f7903g;
        cVar.getClass();
        int iD = xVar.d();
        if (cVar.f15555r != iD) {
            cVar.f15555r = iD;
            int i10 = (cVar.f15540b.getChildCount() == 0 && cVar.f15553p) ? cVar.f15555r : 0;
            NavigationMenuView navigationMenuView = cVar.f15539a;
            navigationMenuView.setPadding(0, i10, 0, navigationMenuView.getPaddingBottom());
        }
        NavigationMenuView navigationMenuView2 = cVar.f15539a;
        navigationMenuView2.setPadding(0, navigationMenuView2.getPaddingTop(), 0, xVar.a());
        n.b(cVar.f15540b, xVar);
    }

    public final ColorStateList b(int i10) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i10, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListB = s0.a.b(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(alldocumentreader.office.viewer.filereader.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i11 = typedValue.data;
        int defaultColor = colorStateListB.getDefaultColor();
        int[] iArr = f7901m;
        return new ColorStateList(new int[][]{iArr, f7900l, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateListB.getColorForState(iArr, defaultColor), i11, defaultColor});
    }

    public MenuItem getCheckedItem() {
        return this.f7903g.f15542e.f15560h;
    }

    public int getHeaderCount() {
        return this.f7903g.f15540b.getChildCount();
    }

    public Drawable getItemBackground() {
        return this.f7903g.f15548k;
    }

    public int getItemHorizontalPadding() {
        return this.f7903g.f15549l;
    }

    public int getItemIconPadding() {
        return this.f7903g.f15550m;
    }

    public ColorStateList getItemIconTintList() {
        return this.f7903g.f15547j;
    }

    public int getItemMaxLines() {
        return this.f7903g.f15554q;
    }

    public ColorStateList getItemTextColor() {
        return this.f7903g.f15546i;
    }

    public Menu getMenu() {
        return this.f7902f;
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m.x0(this);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f7907k);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int i12 = this.f7904h;
        if (mode == Integer.MIN_VALUE) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), i12), 1073741824);
        } else if (mode == 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.f15396a);
        this.f7902f.t(cVar.f7909c);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        cVar.f7909c = bundle;
        this.f7902f.v(bundle);
        return cVar;
    }

    public void setCheckedItem(int i10) {
        MenuItem menuItemFindItem = this.f7902f.findItem(i10);
        if (menuItemFindItem != null) {
            this.f7903g.f15542e.c((androidx.appcompat.view.menu.i) menuItemFindItem);
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        m.q0(this, f10);
    }

    public void setItemBackground(Drawable drawable) {
        qc.c cVar = this.f7903g;
        cVar.f15548k = drawable;
        cVar.c(false);
    }

    public void setItemBackgroundResource(int i10) {
        Context context = getContext();
        Object obj = androidx.core.content.a.f3557a;
        setItemBackground(androidx.core.content.a.c.b(context, i10));
    }

    public void setItemHorizontalPadding(int i10) {
        qc.c cVar = this.f7903g;
        cVar.f15549l = i10;
        cVar.c(false);
    }

    public void setItemHorizontalPaddingResource(int i10) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i10);
        qc.c cVar = this.f7903g;
        cVar.f15549l = dimensionPixelSize;
        cVar.c(false);
    }

    public void setItemIconPadding(int i10) {
        qc.c cVar = this.f7903g;
        cVar.f15550m = i10;
        cVar.c(false);
    }

    public void setItemIconPaddingResource(int i10) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i10);
        qc.c cVar = this.f7903g;
        cVar.f15550m = dimensionPixelSize;
        cVar.c(false);
    }

    public void setItemIconSize(int i10) {
        qc.c cVar = this.f7903g;
        if (cVar.f15551n != i10) {
            cVar.f15551n = i10;
            cVar.f15552o = true;
            cVar.c(false);
        }
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        qc.c cVar = this.f7903g;
        cVar.f15547j = colorStateList;
        cVar.c(false);
    }

    public void setItemMaxLines(int i10) {
        qc.c cVar = this.f7903g;
        cVar.f15554q = i10;
        cVar.c(false);
    }

    public void setItemTextAppearance(int i10) {
        qc.c cVar = this.f7903g;
        cVar.f15544g = i10;
        cVar.f15545h = true;
        cVar.c(false);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        qc.c cVar = this.f7903g;
        cVar.f15546i = colorStateList;
        cVar.c(false);
    }

    public void setNavigationItemSelectedListener(b bVar) {
    }

    @Override // android.view.View
    public void setOverScrollMode(int i10) {
        super.setOverScrollMode(i10);
        qc.c cVar = this.f7903g;
        if (cVar != null) {
            cVar.t = i10;
            NavigationMenuView navigationMenuView = cVar.f15539a;
            if (navigationMenuView != null) {
                navigationMenuView.setOverScrollMode(i10);
            }
        }
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem menuItemFindItem = this.f7902f.findItem(menuItem.getItemId());
        if (menuItemFindItem != null) {
            this.f7903g.f15542e.c((androidx.appcompat.view.menu.i) menuItemFindItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
