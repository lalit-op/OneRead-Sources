package com.google.android.material.bottomnavigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.e1;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import n4.l;
import n4.s;
import o4.b;
import p4.g;

/* JADX INFO: loaded from: classes2.dex */
public class BottomNavigationItemView extends FrameLayout implements n.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f7490p = {R.attr.state_checked};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f7492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7493c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f7496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f7497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f7498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public i f7500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f7501l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f7502m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f7503n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public dc.a f7504o;

    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            BottomNavigationItemView bottomNavigationItemView = BottomNavigationItemView.this;
            if (bottomNavigationItemView.f7496g.getVisibility() == 0) {
                dc.a aVar = bottomNavigationItemView.f7504o;
                if (aVar != null) {
                    Rect rect = new Rect();
                    ImageView imageView = bottomNavigationItemView.f7496g;
                    imageView.getDrawingRect(rect);
                    aVar.setBounds(rect);
                    aVar.f10380o = new WeakReference<>(imageView);
                    aVar.f10381p = new WeakReference<>(null);
                    aVar.h();
                    aVar.invalidateSelf();
                }
            }
        }
    }

    public BottomNavigationItemView(Context context) {
        this(context, null);
    }

    public BottomNavigationItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BottomNavigationItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f7499j = -1;
        Resources resources = getResources();
        LayoutInflater.from(context).inflate(alldocumentreader.office.viewer.filereader.R.layout.design_bottom_navigation_item, (ViewGroup) this, true);
        setBackgroundResource(alldocumentreader.office.viewer.filereader.R.drawable.design_bottom_navigation_item_background);
        this.f7491a = resources.getDimensionPixelSize(alldocumentreader.office.viewer.filereader.R.dimen.design_bottom_navigation_margin);
        ImageView imageView = (ImageView) findViewById(alldocumentreader.office.viewer.filereader.R.id.icon);
        this.f7496g = imageView;
        TextView textView = (TextView) findViewById(alldocumentreader.office.viewer.filereader.R.id.smallLabel);
        this.f7497h = textView;
        TextView textView2 = (TextView) findViewById(alldocumentreader.office.viewer.filereader.R.id.largeLabel);
        this.f7498i = textView2;
        WeakHashMap<View, s> weakHashMap = n4.n.f14736a;
        n4.n.c.s(textView, 2);
        n4.n.c.s(textView2, 2);
        setFocusable(true);
        a(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new a());
        }
    }

    public static void b(ImageView imageView, int i10, int i11) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.topMargin = i10;
        layoutParams.gravity = i11;
        imageView.setLayoutParams(layoutParams);
    }

    public static void c(float f10, float f11, int i10, TextView textView) {
        textView.setScaleX(f10);
        textView.setScaleY(f11);
        textView.setVisibility(i10);
    }

    public final void a(float f10, float f11) {
        this.f7492b = f10 - f11;
        this.f7493c = (f11 * 1.0f) / f10;
        this.d = (f10 * 1.0f) / f11;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public final void d(i iVar) {
        this.f7500k = iVar;
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setIcon(iVar.getIcon());
        setTitle(iVar.f1833e);
        setId(iVar.f1830a);
        if (!TextUtils.isEmpty(iVar.f1845q)) {
            setContentDescription(iVar.f1845q);
        }
        e1.a(this, !TextUtils.isEmpty(iVar.f1846r) ? iVar.f1846r : iVar.f1833e);
        setVisibility(iVar.isVisible() ? 0 : 8);
    }

    public dc.a getBadge() {
        return this.f7504o;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public i getItemData() {
        return this.f7500k;
    }

    public int getItemPosition() {
        return this.f7499j;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        i iVar = this.f7500k;
        if (iVar != null && iVar.isCheckable() && this.f7500k.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f7490p);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        dc.a aVar = this.f7504o;
        if (aVar != null && aVar.isVisible()) {
            i iVar = this.f7500k;
            CharSequence charSequence = iVar.f1833e;
            if (!TextUtils.isEmpty(iVar.f1845q)) {
                charSequence = this.f7500k.f1845q;
            }
            accessibilityNodeInfo.setContentDescription(((Object) charSequence) + ", " + ((Object) this.f7504o.c()));
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) b.c.a(0, 1, getItemPosition(), 1, isSelected()).f14986a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) b.a.f14973g.f14982a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(alldocumentreader.office.viewer.filereader.R.string.item_view_role_description));
    }

    public void setBadge(dc.a aVar) {
        this.f7504o = aVar;
        ImageView imageView = this.f7496g;
        if (imageView != null) {
            if (aVar != null) {
                setClipChildren(false);
                setClipToPadding(false);
                dc.a aVar2 = this.f7504o;
                Rect rect = new Rect();
                imageView.getDrawingRect(rect);
                aVar2.setBounds(rect);
                aVar2.f10380o = new WeakReference<>(imageView);
                aVar2.f10381p = new WeakReference<>(null);
                aVar2.h();
                aVar2.invalidateSelf();
                imageView.getOverlay().add(aVar2);
            }
        }
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0058  */
    /* JADX WARN: Code duplicated, block: B:18:0x005f  */
    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    /* JADX WARN: Code duplicated, block: B:22:0x007e  */
    public void setChecked(boolean z10) {
        TextView textView = this.f7498i;
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
        TextView textView2 = this.f7497h;
        textView2.setPivotX(textView2.getWidth() / 2);
        textView2.setPivotY(textView2.getBaseline());
        int i10 = this.f7494e;
        int i11 = this.f7491a;
        ImageView imageView = this.f7496g;
        if (i10 != -1) {
            if (i10 == 0) {
                if (z10) {
                    b(imageView, i11, 49);
                    c(1.0f, 1.0f, 0, textView);
                } else {
                    b(imageView, i11, 17);
                    c(0.5f, 0.5f, 4, textView);
                }
                textView2.setVisibility(4);
            } else if (i10 != 1) {
                if (i10 == 2) {
                    b(imageView, i11, 17);
                    textView.setVisibility(8);
                    textView2.setVisibility(8);
                }
            } else if (z10) {
                b(imageView, (int) (i11 + this.f7492b), 49);
                c(1.0f, 1.0f, 0, textView);
                float f10 = this.f7493c;
                c(f10, f10, 4, textView2);
            } else {
                b(imageView, i11, 49);
                float f11 = this.d;
                c(f11, f11, 4, textView);
                c(1.0f, 1.0f, 0, textView2);
            }
        } else if (this.f7495f) {
            if (z10) {
                b(imageView, i11, 49);
                c(1.0f, 1.0f, 0, textView);
            } else {
                b(imageView, i11, 17);
                c(0.5f, 0.5f, 4, textView);
            }
            textView2.setVisibility(4);
        } else if (z10) {
            b(imageView, (int) (i11 + this.f7492b), 49);
            c(1.0f, 1.0f, 0, textView);
            float f12 = this.f7493c;
            c(f12, f12, 4, textView2);
        } else {
            b(imageView, i11, 49);
            float f13 = this.d;
            c(f13, f13, 4, textView);
            c(1.0f, 1.0f, 0, textView2);
        }
        refreshDrawableState();
        setSelected(z10);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f7497h.setEnabled(z10);
        this.f7498i.setEnabled(z10);
        this.f7496g.setEnabled(z10);
        l lVar = null;
        if (z10) {
            lVar = Build.VERSION.SDK_INT >= 24 ? new l(PointerIcon.getSystemIcon(getContext(), 1002)) : new l(null);
        }
        n4.n.n(this, lVar);
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f7502m) {
            return;
        }
        this.f7502m = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = h4.a.g(drawable).mutate();
            this.f7503n = drawable;
            ColorStateList colorStateList = this.f7501l;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }
        this.f7496g.setImageDrawable(drawable);
    }

    public void setIconSize(int i10) {
        ImageView imageView = this.f7496g;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = i10;
        imageView.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f7501l = colorStateList;
        if (this.f7500k == null || (drawable = this.f7503n) == null) {
            return;
        }
        drawable.setTintList(colorStateList);
        this.f7503n.invalidateSelf();
    }

    public void setItemBackground(int i10) {
        Drawable drawableB;
        if (i10 == 0) {
            drawableB = null;
        } else {
            Context context = getContext();
            Object obj = androidx.core.content.a.f3557a;
            drawableB = androidx.core.content.a.c.b(context, i10);
        }
        setItemBackground(drawableB);
    }

    public void setItemPosition(int i10) {
        this.f7499j = i10;
    }

    public void setLabelVisibilityMode(int i10) {
        if (this.f7494e != i10) {
            this.f7494e = i10;
            i iVar = this.f7500k;
            if (iVar != null) {
                setChecked(iVar.isChecked());
            }
        }
    }

    public void setShifting(boolean z10) {
        if (this.f7495f != z10) {
            this.f7495f = z10;
            i iVar = this.f7500k;
            if (iVar != null) {
                setChecked(iVar.isChecked());
            }
        }
    }

    public void setTextAppearanceActive(int i10) {
        TextView textView = this.f7498i;
        g.e(textView, i10);
        a(this.f7497h.getTextSize(), textView.getTextSize());
    }

    public void setTextAppearanceInactive(int i10) {
        TextView textView = this.f7497h;
        g.e(textView, i10);
        a(textView.getTextSize(), this.f7498i.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f7497h.setTextColor(colorStateList);
            this.f7498i.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f7497h.setText(charSequence);
        this.f7498i.setText(charSequence);
        i iVar = this.f7500k;
        if (iVar == null || TextUtils.isEmpty(iVar.f1845q)) {
            setContentDescription(charSequence);
        }
        i iVar2 = this.f7500k;
        if (iVar2 != null && !TextUtils.isEmpty(iVar2.f1846r)) {
            charSequence = this.f7500k.f1846r;
        }
        e1.a(this, charSequence);
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        WeakHashMap<View, s> weakHashMap = n4.n.f14736a;
        n4.n.c.q(this, drawable);
    }
}
