package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.e1;
import f4.f;
import java.util.WeakHashMap;
import n4.s;
import o4.b;
import p4.g;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements n.a {
    public static final int[] F = {R.attr.state_checked};
    public i A;
    public ColorStateList B;
    public boolean C;
    public Drawable D;
    public final a E;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f7854v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f7855w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final CheckedTextView f7856y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public FrameLayout f7857z;

    public class a extends n4.a {
        public a() {
        }

        @Override // n4.a
        public final void d(View view, b bVar) {
            View.AccessibilityDelegate accessibilityDelegate = this.f14715a;
            AccessibilityNodeInfo accessibilityNodeInfo = bVar.f14968a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setCheckable(NavigationMenuItemView.this.x);
        }
    }

    public NavigationMenuItemView(Context context) {
        this(context, null);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a aVar = new a();
        this.E = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(alldocumentreader.office.viewer.filereader.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(alldocumentreader.office.viewer.filereader.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(alldocumentreader.office.viewer.filereader.R.id.design_menu_item_text);
        this.f7856y = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        n4.n.m(checkedTextView, aVar);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f7857z == null) {
                this.f7857z = (FrameLayout) ((ViewStub) findViewById(alldocumentreader.office.viewer.filereader.R.id.design_menu_item_action_area_stub)).inflate();
            }
            this.f7857z.removeAllViews();
            this.f7857z.addView(view);
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public final void d(i iVar) {
        LinearLayoutCompat.a aVar;
        int i10;
        StateListDrawable stateListDrawable;
        this.A = iVar;
        int i11 = iVar.f1830a;
        if (i11 > 0) {
            setId(i11);
        }
        setVisibility(iVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(alldocumentreader.office.viewer.filereader.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(F, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap<View, s> weakHashMap = n4.n.f14736a;
            n4.n.c.q(this, stateListDrawable);
        }
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setTitle(iVar.f1833e);
        setIcon(iVar.getIcon());
        setActionView(iVar.getActionView());
        setContentDescription(iVar.f1845q);
        e1.a(this, iVar.f1846r);
        i iVar2 = this.A;
        boolean z10 = iVar2.f1833e == null && iVar2.getIcon() == null && this.A.getActionView() != null;
        CheckedTextView checkedTextView = this.f7856y;
        if (z10) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.f7857z;
            if (frameLayout == null) {
                return;
            }
            aVar = (LinearLayoutCompat.a) frameLayout.getLayoutParams();
            i10 = -1;
        } else {
            checkedTextView.setVisibility(0);
            FrameLayout frameLayout2 = this.f7857z;
            if (frameLayout2 == null) {
                return;
            }
            aVar = (LinearLayoutCompat.a) frameLayout2.getLayoutParams();
            i10 = -2;
        }
        ((ViewGroup.MarginLayoutParams) aVar).width = i10;
        this.f7857z.setLayoutParams(aVar);
    }

    @Override // androidx.appcompat.view.menu.n.a
    public i getItemData() {
        return this.A;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        i iVar = this.A;
        if (iVar != null && iVar.isCheckable() && this.A.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, F);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
        if (this.x != z10) {
            this.x = z10;
            this.E.h(this.f7856y, 2048);
        }
    }

    public void setChecked(boolean z10) {
        refreshDrawableState();
        this.f7856y.setChecked(z10);
    }

    public void setHorizontalPadding(int i10) {
        setPadding(i10, 0, i10, 0);
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.C) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = h4.a.g(drawable).mutate();
                drawable.setTintList(this.B);
            }
            int i10 = this.f7854v;
            drawable.setBounds(0, 0, i10, i10);
        } else if (this.f7855w) {
            if (this.D == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal<TypedValue> threadLocal = f.f11028a;
                Drawable drawable2 = resources.getDrawable(alldocumentreader.office.viewer.filereader.R.drawable.navigation_empty_icon, theme);
                this.D = drawable2;
                if (drawable2 != null) {
                    int i11 = this.f7854v;
                    drawable2.setBounds(0, 0, i11, i11);
                }
            }
            drawable = this.D;
        }
        this.f7856y.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i10) {
        this.f7856y.setCompoundDrawablePadding(i10);
    }

    public void setIconSize(int i10) {
        this.f7854v = i10;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.B = colorStateList;
        this.C = colorStateList != null;
        i iVar = this.A;
        if (iVar != null) {
            setIcon(iVar.getIcon());
        }
    }

    public void setMaxLines(int i10) {
        this.f7856y.setMaxLines(i10);
    }

    public void setNeedsEmptyIcon(boolean z10) {
        this.f7855w = z10;
    }

    public void setTextAppearance(int i10) {
        g.e(this.f7856y, i10);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f7856y.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f7856y.setText(charSequence);
    }
}
