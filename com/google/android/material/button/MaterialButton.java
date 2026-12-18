package com.google.android.material.button;

import a.m;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import qc.i;
import qc.k;
import vc.g;
import vc.o;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialButton extends AppCompatButton implements Checkable, o {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f7579o = {R.attr.state_checkable};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f7580p = {R.attr.state_checked};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ic.a f7581c;
    public final LinkedHashSet<a> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f7582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f7583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f7584g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f7585h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7586i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7587j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7588k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7589l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7590m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7591n;

    public interface a {
        void a(MaterialButton materialButton, boolean z10);
    }

    public interface b {
    }

    public static class c extends q4.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f7592c;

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
            if (classLoader == null) {
                c.class.getClassLoader();
            }
            this.f7592c = parcel.readInt() == 1;
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // q4.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f15396a, i10);
            parcel.writeInt(this.f7592c ? 1 : 0);
        }
    }

    public MaterialButton(Context context) {
        this(context, null);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, alldocumentreader.office.viewer.filereader.R.attr.materialButtonStyle);
    }

    public MaterialButton(Context context, AttributeSet attributeSet, int i10) {
        super(zc.a.a(context, attributeSet, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_MaterialComponents_Button), attributeSet, i10);
        this.d = new LinkedHashSet<>();
        this.f7589l = false;
        this.f7590m = false;
        Context context2 = getContext();
        TypedArray typedArrayD = i.d(context2, attributeSet, a0.a.f78v, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.f7588k = typedArrayD.getDimensionPixelSize(12, 0);
        this.f7583f = k.f(typedArrayD.getInt(15, -1), PorterDuff.Mode.SRC_IN);
        this.f7584g = sc.c.a(getContext(), typedArrayD, 14);
        this.f7585h = sc.c.c(getContext(), typedArrayD, 10);
        this.f7591n = typedArrayD.getInteger(11, 1);
        this.f7586i = typedArrayD.getDimensionPixelSize(13, 0);
        ic.a aVar = new ic.a(this, new vc.k(vc.k.b(context2, attributeSet, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_MaterialComponents_Button)));
        this.f7581c = aVar;
        aVar.f12606c = typedArrayD.getDimensionPixelOffset(1, 0);
        aVar.d = typedArrayD.getDimensionPixelOffset(2, 0);
        aVar.f12607e = typedArrayD.getDimensionPixelOffset(3, 0);
        aVar.f12608f = typedArrayD.getDimensionPixelOffset(4, 0);
        if (typedArrayD.hasValue(8)) {
            int dimensionPixelSize = typedArrayD.getDimensionPixelSize(8, -1);
            aVar.f12609g = dimensionPixelSize;
            aVar.c(aVar.f12605b.f(dimensionPixelSize));
            aVar.f12618p = true;
        }
        aVar.f12610h = typedArrayD.getDimensionPixelSize(20, 0);
        aVar.f12611i = k.f(typedArrayD.getInt(7, -1), PorterDuff.Mode.SRC_IN);
        aVar.f12612j = sc.c.a(getContext(), typedArrayD, 6);
        aVar.f12613k = sc.c.a(getContext(), typedArrayD, 19);
        aVar.f12614l = sc.c.a(getContext(), typedArrayD, 16);
        aVar.f12619q = typedArrayD.getBoolean(5, false);
        int dimensionPixelSize2 = typedArrayD.getDimensionPixelSize(9, 0);
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        int iF = n.d.f(this);
        int paddingTop = getPaddingTop();
        int iE = n.d.e(this);
        int paddingBottom = getPaddingBottom();
        if (typedArrayD.hasValue(0)) {
            aVar.f12617o = true;
            setSupportBackgroundTintList(aVar.f12612j);
            setSupportBackgroundTintMode(aVar.f12611i);
        } else {
            g gVar = new g(aVar.f12605b);
            gVar.i(getContext());
            gVar.setTintList(aVar.f12612j);
            PorterDuff.Mode mode = aVar.f12611i;
            if (mode != null) {
                gVar.setTintMode(mode);
            }
            float f10 = aVar.f12610h;
            ColorStateList colorStateList = aVar.f12613k;
            gVar.f17187a.f17217k = f10;
            gVar.invalidateSelf();
            gVar.q(colorStateList);
            g gVar2 = new g(aVar.f12605b);
            gVar2.setTint(0);
            float f11 = aVar.f12610h;
            int iA = aVar.f12616n ? rb.a.A(alldocumentreader.office.viewer.filereader.R.attr.colorSurface, this) : 0;
            gVar2.f17187a.f17217k = f11;
            gVar2.invalidateSelf();
            gVar2.q(ColorStateList.valueOf(iA));
            g gVar3 = new g(aVar.f12605b);
            aVar.f12615m = gVar3;
            gVar3.setTint(-1);
            RippleDrawable rippleDrawable = new RippleDrawable(tc.a.c(aVar.f12614l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{gVar2, gVar}), aVar.f12606c, aVar.f12607e, aVar.d, aVar.f12608f), aVar.f12615m);
            aVar.f12620r = rippleDrawable;
            setInternalBackground(rippleDrawable);
            g gVarB = aVar.b(false);
            if (gVarB != null) {
                gVarB.k(dimensionPixelSize2);
            }
        }
        n.d.k(this, iF + aVar.f12606c, paddingTop + aVar.f12607e, iE + aVar.d, paddingBottom + aVar.f12608f);
        typedArrayD.recycle();
        setCompoundDrawablePadding(this.f7588k);
        b(this.f7585h != null);
    }

    private String getA11yClassName() {
        ic.a aVar = this.f7581c;
        return (aVar != null && aVar.f12619q ? CompoundButton.class : Button.class).getName();
    }

    public final boolean a() {
        ic.a aVar = this.f7581c;
        return (aVar == null || aVar.f12617o) ? false : true;
    }

    public final void b(boolean z10) {
        Drawable drawable = this.f7585h;
        boolean z11 = false;
        if (drawable != null) {
            Drawable drawableMutate = h4.a.g(drawable).mutate();
            this.f7585h = drawableMutate;
            drawableMutate.setTintList(this.f7584g);
            PorterDuff.Mode mode = this.f7583f;
            if (mode != null) {
                this.f7585h.setTintMode(mode);
            }
            int intrinsicWidth = this.f7586i;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f7585h.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f7586i;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f7585h.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f7585h;
            int i10 = this.f7587j;
            drawable2.setBounds(i10, 0, intrinsicWidth + i10, intrinsicHeight);
        }
        int i11 = this.f7591n;
        boolean z12 = i11 == 1 || i11 == 2;
        if (z10) {
            Drawable drawable3 = this.f7585h;
            if (z12) {
                setCompoundDrawablesRelative(drawable3, null, null, null);
                return;
            } else {
                setCompoundDrawablesRelative(null, null, drawable3, null);
                return;
            }
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable4 = compoundDrawablesRelative[0];
        Drawable drawable5 = compoundDrawablesRelative[2];
        if ((z12 && drawable4 != this.f7585h) || (!z12 && drawable5 != this.f7585h)) {
            z11 = true;
        }
        if (z11) {
            Drawable drawable6 = this.f7585h;
            if (z12) {
                setCompoundDrawablesRelative(drawable6, null, null, null);
            } else {
                setCompoundDrawablesRelative(null, null, drawable6, null);
            }
        }
    }

    public final void c() {
        if (this.f7585h == null || getLayout() == null) {
            return;
        }
        int i10 = this.f7591n;
        if (i10 == 1 || i10 == 3) {
            this.f7587j = 0;
            b(false);
            return;
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        int iMin = Math.min((int) paint.measureText(string), getLayout().getEllipsizedWidth());
        int intrinsicWidth = this.f7586i;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f7585h.getIntrinsicWidth();
        }
        int measuredWidth = getMeasuredWidth() - iMin;
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        int iE = ((((measuredWidth - n.d.e(this)) - intrinsicWidth) - this.f7588k) - n.d.f(this)) / 2;
        if ((n.d.d(this) == 1) != (this.f7591n == 4)) {
            iE = -iE;
        }
        if (this.f7587j != iE) {
            this.f7587j = iE;
            b(false);
        }
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (a()) {
            return this.f7581c.f12609g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f7585h;
    }

    public int getIconGravity() {
        return this.f7591n;
    }

    public int getIconPadding() {
        return this.f7588k;
    }

    public int getIconSize() {
        return this.f7586i;
    }

    public ColorStateList getIconTint() {
        return this.f7584g;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f7583f;
    }

    public ColorStateList getRippleColor() {
        if (a()) {
            return this.f7581c.f12614l;
        }
        return null;
    }

    public vc.k getShapeAppearanceModel() {
        if (a()) {
            return this.f7581c.f12605b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (a()) {
            return this.f7581c.f12613k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (a()) {
            return this.f7581c.f12610h;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return a() ? this.f7581c.f12612j : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return a() ? this.f7581c.f12611i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f7589l;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (a()) {
            m.y0(this, this.f7581c.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        ic.a aVar = this.f7581c;
        if (aVar != null && aVar.f12619q) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f7579o);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f7580p);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        ic.a aVar = this.f7581c;
        accessibilityNodeInfo.setCheckable(aVar != null && aVar.f12619q);
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ic.a aVar;
        super.onLayout(z10, i10, i11, i12, i13);
        if (Build.VERSION.SDK_INT != 21 || (aVar = this.f7581c) == null) {
            return;
        }
        int i14 = i13 - i11;
        int i15 = i12 - i10;
        g gVar = aVar.f12615m;
        if (gVar != null) {
            gVar.setBounds(aVar.f12606c, aVar.f12607e, i15 - aVar.d, i14 - aVar.f12608f);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        c();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.f15396a);
        setChecked(cVar.f7592c);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f7592c = this.f7589l;
        return cVar;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        c();
    }

    @Override // android.view.View
    public final boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (!a()) {
            super.setBackgroundColor(i10);
            return;
        }
        ic.a aVar = this.f7581c;
        if (aVar.b(false) != null) {
            aVar.b(false).setTint(i10);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (a()) {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "Do not set the background; MaterialButton manages its own background drawable.");
            ic.a aVar = this.f7581c;
            aVar.f12617o = true;
            ColorStateList colorStateList = aVar.f12612j;
            MaterialButton materialButton = aVar.f12604a;
            materialButton.setSupportBackgroundTintList(colorStateList);
            materialButton.setSupportBackgroundTintMode(aVar.f12611i);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i10) {
        setBackgroundDrawable(i10 != 0 ? s0.a.c(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z10) {
        if (a()) {
            this.f7581c.f12619q = z10;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        ic.a aVar = this.f7581c;
        if ((aVar != null && aVar.f12619q) && isEnabled() && this.f7589l != z10) {
            this.f7589l = z10;
            refreshDrawableState();
            if (this.f7590m) {
                return;
            }
            this.f7590m = true;
            Iterator<a> it = this.d.iterator();
            while (it.hasNext()) {
                it.next().a(this, this.f7589l);
            }
            this.f7590m = false;
        }
    }

    public void setCornerRadius(int i10) {
        if (a()) {
            ic.a aVar = this.f7581c;
            if (aVar.f12618p && aVar.f12609g == i10) {
                return;
            }
            aVar.f12609g = i10;
            aVar.f12618p = true;
            aVar.c(aVar.f12605b.f(i10));
        }
    }

    public void setCornerRadiusResource(int i10) {
        if (a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        if (a()) {
            this.f7581c.b(false).k(f10);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f7585h != drawable) {
            this.f7585h = drawable;
            b(true);
        }
    }

    public void setIconGravity(int i10) {
        if (this.f7591n != i10) {
            this.f7591n = i10;
            c();
        }
    }

    public void setIconPadding(int i10) {
        if (this.f7588k != i10) {
            this.f7588k = i10;
            setCompoundDrawablePadding(i10);
        }
    }

    public void setIconResource(int i10) {
        setIcon(i10 != 0 ? s0.a.c(getContext(), i10) : null);
    }

    public void setIconSize(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f7586i != i10) {
            this.f7586i = i10;
            b(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f7584g != colorStateList) {
            this.f7584g = colorStateList;
            b(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f7583f != mode) {
            this.f7583f = mode;
            b(false);
        }
    }

    public void setIconTintResource(int i10) {
        setIconTint(s0.a.b(getContext(), i10));
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(b bVar) {
        this.f7582e = bVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        b bVar = this.f7582e;
        if (bVar != null) {
            MaterialButtonToggleGroup.this.invalidate();
        }
        super.setPressed(z10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (a()) {
            ic.a aVar = this.f7581c;
            if (aVar.f12614l != colorStateList) {
                aVar.f12614l = colorStateList;
                MaterialButton materialButton = aVar.f12604a;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(tc.a.c(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i10) {
        if (a()) {
            setRippleColor(s0.a.b(getContext(), i10));
        }
    }

    @Override // vc.o
    public void setShapeAppearanceModel(vc.k kVar) {
        if (!a()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f7581c.c(kVar);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z10) {
        if (a()) {
            ic.a aVar = this.f7581c;
            aVar.f12616n = z10;
            aVar.d();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (a()) {
            ic.a aVar = this.f7581c;
            if (aVar.f12613k != colorStateList) {
                aVar.f12613k = colorStateList;
                aVar.d();
            }
        }
    }

    public void setStrokeColorResource(int i10) {
        if (a()) {
            setStrokeColor(s0.a.b(getContext(), i10));
        }
    }

    public void setStrokeWidth(int i10) {
        if (a()) {
            ic.a aVar = this.f7581c;
            if (aVar.f12610h != i10) {
                aVar.f12610h = i10;
                aVar.d();
            }
        }
    }

    public void setStrokeWidthResource(int i10) {
        if (a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!a()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        ic.a aVar = this.f7581c;
        if (aVar.f12612j != colorStateList) {
            aVar.f12612j = colorStateList;
            if (aVar.b(false) != null) {
                aVar.b(false).setTintList(aVar.f12612j);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!a()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        ic.a aVar = this.f7581c;
        if (aVar.f12611i != mode) {
            aVar.f12611i = mode;
            if (aVar.b(false) == null || aVar.f12611i == null) {
                return;
            }
            aVar.b(false).setTintMode(aVar.f12611i);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f7589l);
    }
}
