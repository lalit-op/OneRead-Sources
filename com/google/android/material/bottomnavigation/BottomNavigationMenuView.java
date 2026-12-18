package com.google.android.material.bottomnavigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.n;
import gc.b;
import java.util.HashSet;
import java.util.WeakHashMap;
import m4.f;
import n4.s;
import qc.h;

/* JADX INFO: loaded from: classes2.dex */
public class BottomNavigationMenuView extends ViewGroup implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j5.a f7507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7509c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f7512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f7513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7515j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public BottomNavigationItemView[] f7516k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7517l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7518m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ColorStateList f7519n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7520o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f7521p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ColorStateList f7522q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7523r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7524s;
    public Drawable t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f7525u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int[] f7526v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public SparseArray<dc.a> f7527w;
    public b x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public g f7528y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f7506z = {R.attr.state_checked};
    public static final int[] A = {-16842910};

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            i itemData = ((BottomNavigationItemView) view).getItemData();
            BottomNavigationMenuView bottomNavigationMenuView = BottomNavigationMenuView.this;
            if (bottomNavigationMenuView.f7528y.q(itemData, bottomNavigationMenuView.x, 0)) {
                return;
            }
            itemData.setChecked(true);
        }
    }

    public BottomNavigationMenuView(Context context) {
        this(context, null);
    }

    public BottomNavigationMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7513h = new f(5);
        this.f7517l = 0;
        this.f7518m = 0;
        this.f7527w = new SparseArray<>(5);
        Resources resources = getResources();
        this.f7508b = resources.getDimensionPixelSize(alldocumentreader.office.viewer.filereader.R.dimen.design_bottom_navigation_item_max_width);
        this.f7509c = resources.getDimensionPixelSize(alldocumentreader.office.viewer.filereader.R.dimen.design_bottom_navigation_item_min_width);
        this.d = resources.getDimensionPixelSize(alldocumentreader.office.viewer.filereader.R.dimen.design_bottom_navigation_active_item_max_width);
        this.f7510e = resources.getDimensionPixelSize(alldocumentreader.office.viewer.filereader.R.dimen.design_bottom_navigation_active_item_min_width);
        this.f7511f = resources.getDimensionPixelSize(alldocumentreader.office.viewer.filereader.R.dimen.design_bottom_navigation_height);
        this.f7522q = c();
        j5.a aVar = new j5.a();
        this.f7507a = aVar;
        aVar.K(0);
        aVar.z(115L);
        aVar.B(new u4.b());
        aVar.H(new h());
        this.f7512g = new a();
        this.f7526v = new int[5];
        WeakHashMap<View, s> weakHashMap = n4.n.f14736a;
        n4.n.c.s(this, 1);
    }

    private BottomNavigationItemView getNewItem() {
        BottomNavigationItemView bottomNavigationItemView = (BottomNavigationItemView) this.f7513h.b();
        return bottomNavigationItemView == null ? new BottomNavigationItemView(getContext()) : bottomNavigationItemView;
    }

    private void setBadgeIfNeeded(BottomNavigationItemView bottomNavigationItemView) {
        dc.a aVar;
        int id2 = bottomNavigationItemView.getId();
        if ((id2 != -1) && (aVar = this.f7527w.get(id2)) != null) {
            bottomNavigationItemView.setBadge(aVar);
        }
    }

    public final void a() {
        removeAllViews();
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f7516k;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                if (bottomNavigationItemView != null) {
                    this.f7513h.a(bottomNavigationItemView);
                    if (bottomNavigationItemView.f7504o != null) {
                        ImageView imageView = bottomNavigationItemView.f7496g;
                        if (imageView != null) {
                            bottomNavigationItemView.setClipChildren(true);
                            bottomNavigationItemView.setClipToPadding(true);
                            dc.a aVar = bottomNavigationItemView.f7504o;
                            if (aVar != null) {
                                imageView.getOverlay().remove(aVar);
                            }
                        }
                        bottomNavigationItemView.f7504o = null;
                    }
                }
            }
        }
        if (this.f7528y.size() == 0) {
            this.f7517l = 0;
            this.f7518m = 0;
            this.f7516k = null;
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < this.f7528y.size(); i10++) {
            hashSet.add(Integer.valueOf(this.f7528y.getItem(i10).getItemId()));
        }
        for (int i11 = 0; i11 < this.f7527w.size(); i11++) {
            int iKeyAt = this.f7527w.keyAt(i11);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                this.f7527w.delete(iKeyAt);
            }
        }
        this.f7516k = new BottomNavigationItemView[this.f7528y.size()];
        int i12 = this.f7515j;
        boolean z10 = i12 != -1 ? i12 == 0 : this.f7528y.l().size() > 3;
        for (int i13 = 0; i13 < this.f7528y.size(); i13++) {
            this.x.f11623b = true;
            this.f7528y.getItem(i13).setCheckable(true);
            this.x.f11623b = false;
            BottomNavigationItemView newItem = getNewItem();
            this.f7516k[i13] = newItem;
            newItem.setIconTintList(this.f7519n);
            newItem.setIconSize(this.f7520o);
            newItem.setTextColor(this.f7522q);
            newItem.setTextAppearanceInactive(this.f7523r);
            newItem.setTextAppearanceActive(this.f7524s);
            newItem.setTextColor(this.f7521p);
            Drawable drawable = this.t;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f7525u);
            }
            newItem.setShifting(z10);
            newItem.setLabelVisibilityMode(this.f7515j);
            newItem.d((i) this.f7528y.getItem(i13));
            newItem.setItemPosition(i13);
            newItem.setOnClickListener(this.f7512g);
            if (this.f7517l != 0 && this.f7528y.getItem(i13).getItemId() == this.f7517l) {
                this.f7518m = i13;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.f7528y.size() - 1, this.f7518m);
        this.f7518m = iMin;
        this.f7528y.getItem(iMin).setChecked(true);
    }

    @Override // androidx.appcompat.view.menu.n
    public final void b(g gVar) {
        this.f7528y = gVar;
    }

    public final ColorStateList c() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListB = s0.a.b(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(alldocumentreader.office.viewer.filereader.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i10 = typedValue.data;
        int defaultColor = colorStateListB.getDefaultColor();
        int[] iArr = A;
        return new ColorStateList(new int[][]{iArr, f7506z, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateListB.getColorForState(iArr, defaultColor), i10, defaultColor});
    }

    public SparseArray<dc.a> getBadgeDrawables() {
        return this.f7527w;
    }

    public ColorStateList getIconTintList() {
        return this.f7519n;
    }

    public Drawable getItemBackground() {
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f7516k;
        return (bottomNavigationItemViewArr == null || bottomNavigationItemViewArr.length <= 0) ? this.t : bottomNavigationItemViewArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f7525u;
    }

    public int getItemIconSize() {
        return this.f7520o;
    }

    public int getItemTextAppearanceActive() {
        return this.f7524s;
    }

    public int getItemTextAppearanceInactive() {
        return this.f7523r;
    }

    public ColorStateList getItemTextColor() {
        return this.f7521p;
    }

    public int getLabelVisibilityMode() {
        return this.f7515j;
    }

    public int getSelectedItemId() {
        return this.f7517l;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) o4.b.C0173b.a(1, this.f7528y.l().size(), 1, false).f14985a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int measuredWidth = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                WeakHashMap<View, s> weakHashMap = n4.n.f14736a;
                if (n4.n.d.d(this) == 1) {
                    int i17 = i14 - measuredWidth;
                    childAt.layout(i17 - childAt.getMeasuredWidth(), 0, i17, i15);
                } else {
                    childAt.layout(measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i15);
                }
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        int size2 = this.f7528y.l().size();
        int childCount = getChildCount();
        int i12 = this.f7511f;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        int i13 = this.f7515j;
        boolean z10 = i13 != -1 ? i13 == 0 : size2 > 3;
        int i14 = this.d;
        int[] iArr = this.f7526v;
        if (z10 && this.f7514i) {
            View childAt = getChildAt(this.f7518m);
            int visibility = childAt.getVisibility();
            int iMax = this.f7510e;
            if (visibility != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE), iMakeMeasureSpec);
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
            }
            int i15 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int iMin = Math.min(size - (this.f7509c * i15), Math.min(iMax, i14));
            int i16 = size - iMin;
            int iMin2 = Math.min(i16 / (i15 != 0 ? i15 : 1), this.f7508b);
            int i17 = i16 - (i15 * iMin2);
            int i18 = 0;
            while (i18 < childCount) {
                if (getChildAt(i18).getVisibility() != 8) {
                    int i19 = i18 == this.f7518m ? iMin : iMin2;
                    iArr[i18] = i19;
                    if (i17 > 0) {
                        iArr[i18] = i19 + 1;
                        i17--;
                    }
                } else {
                    iArr[i18] = 0;
                }
                i18++;
            }
        } else {
            int iMin3 = Math.min(size / (size2 != 0 ? size2 : 1), i14);
            int i20 = size - (size2 * iMin3);
            for (int i21 = 0; i21 < childCount; i21++) {
                if (getChildAt(i21).getVisibility() != 8) {
                    iArr[i21] = iMin3;
                    if (i20 > 0) {
                        iArr[i21] = iMin3 + 1;
                        i20--;
                    }
                } else {
                    iArr[i21] = 0;
                }
            }
        }
        int measuredWidth = 0;
        for (int i22 = 0; i22 < childCount; i22++) {
            View childAt2 = getChildAt(i22);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(iArr[i22], 1073741824), iMakeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                measuredWidth += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(measuredWidth, View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), 0), View.resolveSizeAndState(i12, iMakeMeasureSpec, 0));
    }

    public void setBadgeDrawables(SparseArray<dc.a> sparseArray) {
        this.f7527w = sparseArray;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f7516k;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setBadge(sparseArray.get(bottomNavigationItemView.getId()));
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f7519n = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f7516k;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.t = drawable;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f7516k;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i10) {
        this.f7525u = i10;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f7516k;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setItemBackground(i10);
            }
        }
    }

    public void setItemHorizontalTranslationEnabled(boolean z10) {
        this.f7514i = z10;
    }

    public void setItemIconSize(int i10) {
        this.f7520o = i10;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f7516k;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setIconSize(i10);
            }
        }
    }

    public void setItemTextAppearanceActive(int i10) {
        this.f7524s = i10;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f7516k;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextAppearanceActive(i10);
                ColorStateList colorStateList = this.f7521p;
                if (colorStateList != null) {
                    bottomNavigationItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i10) {
        this.f7523r = i10;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f7516k;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextAppearanceInactive(i10);
                ColorStateList colorStateList = this.f7521p;
                if (colorStateList != null) {
                    bottomNavigationItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f7521p = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f7516k;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i10) {
        this.f7515j = i10;
    }

    public void setPresenter(b bVar) {
        this.x = bVar;
    }
}
