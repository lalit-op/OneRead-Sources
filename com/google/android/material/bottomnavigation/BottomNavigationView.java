package com.google.android.material.bottomnavigation;

import a.m;
import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.widget.a1;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import qc.i;
import qc.k;
import w0.f;

/* JADX INFO: loaded from: classes2.dex */
public class BottomNavigationView extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f7530f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gc.a f7531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BottomNavigationMenuView f7532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gc.b f7533c;
    public ColorStateList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f7534e;

    public class a implements g.a {
        public a() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public final boolean a(g gVar, MenuItem menuItem) {
            int i10 = BottomNavigationView.f7530f;
            BottomNavigationView bottomNavigationView = BottomNavigationView.this;
            bottomNavigationView.getClass();
            bottomNavigationView.getClass();
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public final void b(g gVar) {
        }
    }

    public interface b {
    }

    public interface c {
    }

    public static class d extends q4.a {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Bundle f7536c;

        public static class a implements Parcelable.ClassLoaderCreator<d> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new d(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new d[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new d(parcel, classLoader);
            }
        }

        public d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f7536c = parcel.readBundle(classLoader == null ? d.class.getClassLoader() : classLoader);
        }

        public d(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // q4.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f15396a, i10);
            parcel.writeBundle(this.f7536c);
        }
    }

    public BottomNavigationView(Context context) {
        this(context, null);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomNavigationStyle);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i10) {
        super(zc.a.a(context, attributeSet, i10, R.style.Widget_Design_BottomNavigationView), attributeSet, i10);
        gc.b bVar = new gc.b();
        this.f7533c = bVar;
        Context context2 = getContext();
        gc.a aVar = new gc.a(context2);
        this.f7531a = aVar;
        BottomNavigationMenuView bottomNavigationMenuView = new BottomNavigationMenuView(context2);
        this.f7532b = bottomNavigationMenuView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        bottomNavigationMenuView.setLayoutParams(layoutParams);
        bVar.f11622a = bottomNavigationMenuView;
        bVar.f11624c = 1;
        bottomNavigationMenuView.setPresenter(bVar);
        aVar.b(bVar, aVar.f1806a);
        getContext();
        bVar.f11622a.f7528y = aVar;
        int[] iArr = a0.a.f52g;
        i.a(context2, attributeSet, i10, R.style.Widget_Design_BottomNavigationView);
        i.b(context2, attributeSet, iArr, i10, R.style.Widget_Design_BottomNavigationView, 8, 7);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i10, R.style.Widget_Design_BottomNavigationView);
        a1 a1Var = new a1(context2, typedArrayObtainStyledAttributes);
        bottomNavigationMenuView.setIconTintList(a1Var.l(5) ? a1Var.b(5) : bottomNavigationMenuView.c());
        setItemIconSize(a1Var.d(4, getResources().getDimensionPixelSize(R.dimen.design_bottom_navigation_icon_size)));
        if (a1Var.l(8)) {
            setItemTextAppearanceInactive(a1Var.i(8, 0));
        }
        if (a1Var.l(7)) {
            setItemTextAppearanceActive(a1Var.i(7, 0));
        }
        if (a1Var.l(9)) {
            setItemTextColor(a1Var.b(9));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            vc.g gVar = new vc.g();
            Drawable background = getBackground();
            if (background instanceof ColorDrawable) {
                gVar.l(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            gVar.i(context2);
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.q(this, gVar);
        }
        if (a1Var.l(1)) {
            float fD = a1Var.d(1, 0);
            WeakHashMap<View, s> weakHashMap2 = n.f14736a;
            n.h.s(this, fD);
        }
        getBackground().mutate().setTintList(sc.c.b(context2, a1Var, 0));
        setLabelVisibilityMode(typedArrayObtainStyledAttributes.getInteger(10, -1));
        setItemHorizontalTranslationEnabled(a1Var.a(3, true));
        int i11 = a1Var.i(2, 0);
        if (i11 != 0) {
            bottomNavigationMenuView.setItemBackgroundRes(i11);
        } else {
            setItemRippleColor(sc.c.b(context2, a1Var, 6));
        }
        if (a1Var.l(11)) {
            int i12 = a1Var.i(11, 0);
            bVar.f11623b = true;
            getMenuInflater().inflate(i12, aVar);
            bVar.f11623b = false;
            bVar.c(true);
        }
        a1Var.n();
        addView(bottomNavigationMenuView, layoutParams);
        aVar.f1809e = new a();
        k.a(this, new gc.c());
    }

    private MenuInflater getMenuInflater() {
        if (this.f7534e == null) {
            this.f7534e = new f(getContext());
        }
        return this.f7534e;
    }

    public Drawable getItemBackground() {
        return this.f7532b.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f7532b.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f7532b.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f7532b.getIconTintList();
    }

    public ColorStateList getItemRippleColor() {
        return this.d;
    }

    public int getItemTextAppearanceActive() {
        return this.f7532b.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f7532b.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f7532b.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f7532b.getLabelVisibilityMode();
    }

    public int getMaxItemCount() {
        return 5;
    }

    public Menu getMenu() {
        return this.f7531a;
    }

    public int getSelectedItemId() {
        return this.f7532b.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m.x0(this);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.f15396a);
        this.f7531a.t(dVar.f7536c);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        dVar.f7536c = bundle;
        this.f7531a.v(bundle);
        return dVar;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        m.q0(this, f10);
    }

    public void setItemBackground(Drawable drawable) {
        this.f7532b.setItemBackground(drawable);
        this.d = null;
    }

    public void setItemBackgroundResource(int i10) {
        this.f7532b.setItemBackgroundRes(i10);
        this.d = null;
    }

    public void setItemHorizontalTranslationEnabled(boolean z10) {
        BottomNavigationMenuView bottomNavigationMenuView = this.f7532b;
        if (bottomNavigationMenuView.f7514i != z10) {
            bottomNavigationMenuView.setItemHorizontalTranslationEnabled(z10);
            this.f7533c.c(false);
        }
    }

    public void setItemIconSize(int i10) {
        this.f7532b.setItemIconSize(i10);
    }

    public void setItemIconSizeRes(int i10) {
        setItemIconSize(getResources().getDimensionPixelSize(i10));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f7532b.setIconTintList(colorStateList);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        ColorStateList colorStateList2 = this.d;
        BottomNavigationMenuView bottomNavigationMenuView = this.f7532b;
        if (colorStateList2 == colorStateList) {
            if (colorStateList != null || bottomNavigationMenuView.getItemBackground() == null) {
                return;
            }
            bottomNavigationMenuView.setItemBackground(null);
            return;
        }
        this.d = colorStateList;
        if (colorStateList == null) {
            bottomNavigationMenuView.setItemBackground(null);
        } else {
            bottomNavigationMenuView.setItemBackground(new RippleDrawable(tc.a.a(colorStateList), null, null));
        }
    }

    public void setItemTextAppearanceActive(int i10) {
        this.f7532b.setItemTextAppearanceActive(i10);
    }

    public void setItemTextAppearanceInactive(int i10) {
        this.f7532b.setItemTextAppearanceInactive(i10);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f7532b.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i10) {
        BottomNavigationMenuView bottomNavigationMenuView = this.f7532b;
        if (bottomNavigationMenuView.getLabelVisibilityMode() != i10) {
            bottomNavigationMenuView.setLabelVisibilityMode(i10);
            this.f7533c.c(false);
        }
    }

    public void setOnNavigationItemReselectedListener(b bVar) {
    }

    public void setOnNavigationItemSelectedListener(c cVar) {
    }

    public void setSelectedItemId(int i10) {
        gc.a aVar = this.f7531a;
        MenuItem menuItemFindItem = aVar.findItem(i10);
        if (menuItemFindItem == null || aVar.q(menuItemFindItem, this.f7533c, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }
}
