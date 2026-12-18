package com.google.android.material.card;

import a.m;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;
import java.util.WeakHashMap;
import jc.b;
import n4.n;
import n4.s;
import qc.i;
import sc.c;
import vc.g;
import vc.k;
import vc.o;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialCardView extends CardView implements Checkable, o {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f7610l = {R.attr.state_checkable};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f7611m = {R.attr.state_checked};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f7612n = {alldocumentreader.office.viewer.filereader.R.attr.state_dragged};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f7613h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f7614i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f7615j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7616k;

    public interface a {
    }

    public MaterialCardView(Context context) {
        this(context, null);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, alldocumentreader.office.viewer.filereader.R.attr.materialCardViewStyle);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet, int i10) {
        super(zc.a.a(context, attributeSet, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_MaterialComponents_CardView), attributeSet, i10);
        this.f7615j = false;
        this.f7616k = false;
        this.f7614i = true;
        TypedArray typedArrayD = i.d(getContext(), attributeSet, a0.a.f85z, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_MaterialComponents_CardView, new int[0]);
        b bVar = new b(this, attributeSet, i10);
        this.f7613h = bVar;
        ColorStateList cardBackgroundColor = super.getCardBackgroundColor();
        g gVar = bVar.f13137c;
        gVar.l(cardBackgroundColor);
        bVar.f13136b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        bVar.h();
        MaterialCardView materialCardView = bVar.f13135a;
        ColorStateList colorStateListA = c.a(materialCardView.getContext(), typedArrayD, 8);
        bVar.f13146m = colorStateListA;
        if (colorStateListA == null) {
            bVar.f13146m = ColorStateList.valueOf(-1);
        }
        bVar.f13140g = typedArrayD.getDimensionPixelSize(9, 0);
        boolean z10 = typedArrayD.getBoolean(0, false);
        bVar.f13151r = z10;
        materialCardView.setLongClickable(z10);
        bVar.f13144k = c.a(materialCardView.getContext(), typedArrayD, 3);
        bVar.e(c.c(materialCardView.getContext(), typedArrayD, 2));
        ColorStateList colorStateListA2 = c.a(materialCardView.getContext(), typedArrayD, 4);
        bVar.f13143j = colorStateListA2;
        if (colorStateListA2 == null) {
            bVar.f13143j = ColorStateList.valueOf(rb.a.A(alldocumentreader.office.viewer.filereader.R.attr.colorControlHighlight, materialCardView));
        }
        ColorStateList colorStateListA3 = c.a(materialCardView.getContext(), typedArrayD, 1);
        g gVar2 = bVar.d;
        gVar2.l(colorStateListA3 == null ? ColorStateList.valueOf(0) : colorStateListA3);
        int[] iArr = tc.a.f16296a;
        RippleDrawable rippleDrawable = bVar.f13147n;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(bVar.f13143j);
        }
        gVar.k(materialCardView.getCardElevation());
        float f10 = bVar.f13140g;
        ColorStateList colorStateList = bVar.f13146m;
        gVar2.f17187a.f17217k = f10;
        gVar2.invalidateSelf();
        gVar2.q(colorStateList);
        materialCardView.setBackgroundInternal(bVar.d(gVar));
        Drawable drawableC = materialCardView.isClickable() ? bVar.c() : gVar2;
        bVar.f13141h = drawableC;
        materialCardView.setForeground(bVar.d(drawableC));
        typedArrayD.recycle();
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f7613h.f13137c.getBounds());
        return rectF;
    }

    public final void f() {
        b bVar;
        RippleDrawable rippleDrawable;
        if (Build.VERSION.SDK_INT <= 26 || (rippleDrawable = (bVar = this.f7613h).f13147n) == null) {
            return;
        }
        Rect bounds = rippleDrawable.getBounds();
        int i10 = bounds.bottom;
        bVar.f13147n.setBounds(bounds.left, bounds.top, bounds.right, i10 - 1);
        bVar.f13147n.setBounds(bounds.left, bounds.top, bounds.right, i10);
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.f7613h.f13137c.f17187a.f17210c;
    }

    public ColorStateList getCardForegroundColor() {
        return this.f7613h.d.f17187a.f17210c;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f7613h.f13142i;
    }

    public ColorStateList getCheckedIconTint() {
        return this.f7613h.f13144k;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f7613h.f13136b.bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f7613h.f13136b.left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f7613h.f13136b.right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f7613h.f13136b.top;
    }

    public float getProgress() {
        return this.f7613h.f13137c.f17187a.f17216j;
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f7613h.f13137c.h();
    }

    public ColorStateList getRippleColor() {
        return this.f7613h.f13143j;
    }

    public k getShapeAppearanceModel() {
        return this.f7613h.f13145l;
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.f7613h.f13146m;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f7613h.f13146m;
    }

    public int getStrokeWidth() {
        return this.f7613h.f13140g;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f7615j;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m.y0(this, this.f7613h.f13137c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 3);
        b bVar = this.f7613h;
        if (bVar != null && bVar.f13151r) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f7610l);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f7611m);
        }
        if (this.f7616k) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f7612n);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        b bVar = this.f7613h;
        accessibilityNodeInfo.setCheckable(bVar != null && bVar.f13151r);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        super.onMeasure(i10, i11);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        b bVar = this.f7613h;
        if (bVar.f13148o != null) {
            int i14 = bVar.f13138e;
            int i15 = bVar.f13139f;
            int iCeil = (measuredWidth - i14) - i15;
            int iCeil2 = (measuredHeight - i14) - i15;
            MaterialCardView materialCardView = bVar.f13135a;
            if (materialCardView.getUseCompatPadding()) {
                iCeil2 -= (int) Math.ceil(((materialCardView.getMaxCardElevation() * 1.5f) + (bVar.g() ? bVar.a() : 0.0f)) * 2.0f);
                iCeil -= (int) Math.ceil((materialCardView.getMaxCardElevation() + (bVar.g() ? bVar.a() : 0.0f)) * 2.0f);
            }
            int i16 = iCeil2;
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            if (n.d.d(materialCardView) == 1) {
                i13 = iCeil;
                i12 = i14;
            } else {
                i12 = iCeil;
                i13 = i14;
            }
            bVar.f13148o.setLayerInset(2, i12, bVar.f13138e, i13, i16);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f7614i) {
            b bVar = this.f7613h;
            if (!bVar.f13150q) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                bVar.f13150q = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i10) {
        this.f7613h.f13137c.l(ColorStateList.valueOf(i10));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f10) {
        super.setCardElevation(f10);
        b bVar = this.f7613h;
        bVar.f13137c.k(bVar.f13135a.getCardElevation());
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        g gVar = this.f7613h.d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        gVar.l(colorStateList);
    }

    public void setCheckable(boolean z10) {
        this.f7613h.f13151r = z10;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (this.f7615j != z10) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f7613h.e(drawable);
    }

    public void setCheckedIconResource(int i10) {
        this.f7613h.e(s0.a.c(getContext(), i10));
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        b bVar = this.f7613h;
        bVar.f13144k = colorStateList;
        Drawable drawable = bVar.f13142i;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
        super.setClickable(z10);
        b bVar = this.f7613h;
        if (bVar != null) {
            Drawable drawable = bVar.f13141h;
            MaterialCardView materialCardView = bVar.f13135a;
            Drawable drawableC = materialCardView.isClickable() ? bVar.c() : bVar.d;
            bVar.f13141h = drawableC;
            if (drawable != drawableC) {
                if (Build.VERSION.SDK_INT < 23 || !(materialCardView.getForeground() instanceof InsetDrawable)) {
                    materialCardView.setForeground(bVar.d(drawableC));
                } else {
                    ((InsetDrawable) materialCardView.getForeground()).setDrawable(drawableC);
                }
            }
        }
    }

    public void setDragged(boolean z10) {
        if (this.f7616k != z10) {
            this.f7616k = z10;
            refreshDrawableState();
            f();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f10) {
        super.setMaxCardElevation(f10);
        this.f7613h.i();
    }

    public void setOnCheckedChangeListener(a aVar) {
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z10) {
        super.setPreventCornerOverlap(z10);
        b bVar = this.f7613h;
        bVar.i();
        bVar.h();
    }

    public void setProgress(float f10) {
        b bVar = this.f7613h;
        bVar.f13137c.m(f10);
        g gVar = bVar.d;
        if (gVar != null) {
            gVar.m(f10);
        }
        g gVar2 = bVar.f13149p;
        if (gVar2 != null) {
            gVar2.m(f10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f10) {
        super.setRadius(f10);
        b bVar = this.f7613h;
        bVar.f(bVar.f13145l.f(f10));
        bVar.f13141h.invalidateSelf();
        if (bVar.g()) {
            bVar.h();
        } else {
            if (bVar.f13135a.getPreventCornerOverlap() && !bVar.f13137c.j()) {
                bVar.h();
            }
        }
        if (bVar.g()) {
            bVar.i();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        b bVar = this.f7613h;
        bVar.f13143j = colorStateList;
        int[] iArr = tc.a.f16296a;
        RippleDrawable rippleDrawable = bVar.f13147n;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    public void setRippleColorResource(int i10) {
        ColorStateList colorStateListB = s0.a.b(getContext(), i10);
        b bVar = this.f7613h;
        bVar.f13143j = colorStateListB;
        int[] iArr = tc.a.f16296a;
        RippleDrawable rippleDrawable = bVar.f13147n;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateListB);
        }
    }

    @Override // vc.o
    public void setShapeAppearanceModel(k kVar) {
        setClipToOutline(kVar.e(getBoundsAsRectF()));
        this.f7613h.f(kVar);
    }

    public void setStrokeColor(int i10) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i10);
        b bVar = this.f7613h;
        if (bVar.f13146m == colorStateListValueOf) {
            return;
        }
        bVar.f13146m = colorStateListValueOf;
        g gVar = bVar.d;
        gVar.f17187a.f17217k = bVar.f13140g;
        gVar.invalidateSelf();
        gVar.q(colorStateListValueOf);
    }

    public void setStrokeWidth(int i10) {
        b bVar = this.f7613h;
        if (i10 == bVar.f13140g) {
            return;
        }
        bVar.f13140g = i10;
        g gVar = bVar.d;
        ColorStateList colorStateList = bVar.f13146m;
        gVar.f17187a.f17217k = i10;
        gVar.invalidateSelf();
        gVar.q(colorStateList);
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z10) {
        super.setUseCompatPadding(z10);
        b bVar = this.f7613h;
        bVar.i();
        bVar.h();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        b bVar = this.f7613h;
        if ((bVar != null && bVar.f13151r) && isEnabled()) {
            this.f7615j = true ^ this.f7615j;
            refreshDrawableState();
            f();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f7613h.f13137c.l(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        b bVar = this.f7613h;
        if (bVar.f13146m == colorStateList) {
            return;
        }
        bVar.f13146m = colorStateList;
        g gVar = bVar.d;
        gVar.f17187a.f17217k = bVar.f13140g;
        gVar.invalidateSelf();
        gVar.q(colorStateList);
    }
}
