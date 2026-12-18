package com.google.android.material.chip;

import a.m;
import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.ads.ADRequestList;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import l4.e;
import n4.n;
import n4.s;
import qc.g;
import qc.i;
import qc.k;
import sc.c;
import sc.d;
import vc.o;

/* JADX INFO: loaded from: classes2.dex */
public class Chip extends AppCompatCheckBox implements com.google.android.material.chip.a.InterfaceC0076a, o {
    public static final Rect t = new Rect();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f7619u = {R.attr.state_selected};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f7620v = {R.attr.state_checkable};
    public com.google.android.material.chip.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InsetDrawable f7621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RippleDrawable f7622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View.OnClickListener f7623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f7624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7625i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f7626j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7627k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7628l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7629m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7630n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7631o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b f7632p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Rect f7633q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final RectF f7634r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final a f7635s;

    public class a extends androidx.appcompat.widget.wps.system.b {
        public a() {
        }

        @Override // androidx.appcompat.widget.wps.system.b
        public final void B(int i10) {
        }

        @Override // androidx.appcompat.widget.wps.system.b
        public final void C(Typeface typeface, boolean z10) {
            Chip chip = Chip.this;
            com.google.android.material.chip.a aVar = chip.d;
            chip.setText(aVar.K0 ? aVar.E : chip.getText());
            chip.requestLayout();
            chip.invalidate();
        }
    }

    public class b extends r4.a {
        public b(Chip chip) {
            super(chip);
        }

        @Override // r4.a
        public final int n(float f10, float f11) {
            Rect rect = Chip.t;
            Chip chip = Chip.this;
            return (chip.e() && chip.getCloseIconTouchBounds().contains(f10, f11)) ? 1 : 0;
        }

        @Override // r4.a
        public final void o(ArrayList arrayList) {
            boolean z10 = false;
            arrayList.add(0);
            Rect rect = Chip.t;
            Chip chip = Chip.this;
            if (chip.e()) {
                com.google.android.material.chip.a aVar = chip.d;
                if (aVar != null && aVar.K) {
                    z10 = true;
                }
                if (!z10 || chip.f7623g == null) {
                    return;
                }
                arrayList.add(1);
            }
        }

        @Override // r4.a
        public final boolean s(int i10, int i11, Bundle bundle) {
            boolean z10 = false;
            if (i11 == 16) {
                Chip chip = Chip.this;
                if (i10 == 0) {
                    return chip.performClick();
                }
                if (i10 == 1) {
                    chip.playSoundEffect(0);
                    View.OnClickListener onClickListener = chip.f7623g;
                    if (onClickListener != null) {
                        onClickListener.onClick(chip);
                        z10 = true;
                    }
                    chip.f7632p.x(1, 1);
                }
            }
            return z10;
        }

        @Override // r4.a
        public final void t(o4.b bVar) {
            String str;
            Chip chip = Chip.this;
            boolean zF = chip.f();
            AccessibilityNodeInfo accessibilityNodeInfo = bVar.f14968a;
            accessibilityNodeInfo.setCheckable(zF);
            accessibilityNodeInfo.setClickable(chip.isClickable());
            if (chip.f() || chip.isClickable()) {
                str = chip.f() ? "android.widget.CompoundButton" : "android.widget.Button";
            } else {
                str = "android.view.View";
            }
            bVar.g(str);
            CharSequence text = chip.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                accessibilityNodeInfo.setText(text);
            } else {
                accessibilityNodeInfo.setContentDescription(text);
            }
        }

        @Override // r4.a
        public final void u(int i10, o4.b bVar) {
            AccessibilityNodeInfo accessibilityNodeInfo = bVar.f14968a;
            if (i10 != 1) {
                accessibilityNodeInfo.setContentDescription("");
                accessibilityNodeInfo.setBoundsInParent(Chip.t);
                return;
            }
            Chip chip = Chip.this;
            CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                accessibilityNodeInfo.setContentDescription(closeIconContentDescription);
            } else {
                CharSequence text = chip.getText();
                Context context = chip.getContext();
                Object[] objArr = new Object[1];
                objArr[0] = TextUtils.isEmpty(text) ? "" : text;
                accessibilityNodeInfo.setContentDescription(context.getString(alldocumentreader.office.viewer.filereader.R.string.mtrl_chip_close_icon_content_description, objArr).trim());
            }
            accessibilityNodeInfo.setBoundsInParent(chip.getCloseIconTouchBoundsInt());
            bVar.b(o4.b.a.f14973g);
            accessibilityNodeInfo.setEnabled(chip.isEnabled());
        }

        @Override // r4.a
        public final void v(int i10, boolean z10) {
            if (i10 == 1) {
                Chip chip = Chip.this;
                chip.f7628l = z10;
                chip.refreshDrawableState();
            }
        }
    }

    public Chip(Context context) {
        this(context, null);
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, alldocumentreader.office.viewer.filereader.R.attr.chipStyle);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x030f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0329  */
    /* JADX WARN: Code duplicated, block: B:107:0x0349  */
    /* JADX WARN: Code duplicated, block: B:110:0x035c  */
    /* JADX WARN: Code duplicated, block: B:69:0x019a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0224  */
    /* JADX WARN: Code duplicated, block: B:89:0x0247  */
    /* JADX WARN: Code duplicated, block: B:92:0x026d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0281  */
    /* JADX WARN: Code duplicated, block: B:98:0x02a7  */
    public Chip(Context context, AttributeSet attributeSet, int i10) {
        TextUtils.TruncateAt truncateAt;
        float dimension;
        float dimension2;
        float dimension3;
        float dimension4;
        TypedArray typedArrayD;
        boolean zHasValue;
        int resourceId;
        super(zc.a.a(context, attributeSet, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, i10);
        this.f7633q = new Rect();
        this.f7634r = new RectF();
        this.f7635s = new a();
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        com.google.android.material.chip.a aVar = new com.google.android.material.chip.a(context2, attributeSet, i10);
        Context context3 = aVar.f7659l0;
        int[] iArr = a0.a.f58j;
        TypedArray typedArrayD2 = i.d(context3, attributeSet, iArr, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        aVar.M0 = typedArrayD2.hasValue(36);
        Context context4 = aVar.f7659l0;
        ColorStateList colorStateListA = c.a(context4, typedArrayD2, 23);
        if (aVar.x != colorStateListA) {
            aVar.x = colorStateListA;
            aVar.onStateChange(aVar.getState());
        }
        ColorStateList colorStateListA2 = c.a(context4, typedArrayD2, 10);
        if (aVar.f7669y != colorStateListA2) {
            aVar.f7669y = colorStateListA2;
            aVar.onStateChange(aVar.getState());
        }
        float dimension5 = typedArrayD2.getDimension(18, 0.0f);
        if (aVar.f7671z != dimension5) {
            aVar.f7671z = dimension5;
            aVar.invalidateSelf();
            aVar.B();
        }
        if (typedArrayD2.hasValue(11)) {
            aVar.H(typedArrayD2.getDimension(11, 0.0f));
        }
        aVar.M(c.a(context4, typedArrayD2, 21));
        aVar.N(typedArrayD2.getDimension(22, 0.0f));
        aVar.W(c.a(context4, typedArrayD2, 35));
        String text = typedArrayD2.getText(4);
        text = text == null ? "" : text;
        boolean zEquals = TextUtils.equals(aVar.E, text);
        g gVar = aVar.r0;
        if (!zEquals) {
            aVar.E = text;
            gVar.d = true;
            aVar.invalidateSelf();
            aVar.B();
        }
        gVar.b((!typedArrayD2.hasValue(0) || (resourceId = typedArrayD2.getResourceId(0, 0)) == 0) ? null : new d(context4, resourceId), context4);
        int i11 = typedArrayD2.getInt(2, 0);
        if (i11 == 1) {
            truncateAt = TextUtils.TruncateAt.START;
        } else {
            if (i11 != 2) {
                if (i11 == 3) {
                    truncateAt = TextUtils.TruncateAt.END;
                }
                aVar.L(typedArrayD2.getBoolean(17, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
                    aVar.L(typedArrayD2.getBoolean(14, false));
                }
                aVar.I(c.c(context4, typedArrayD2, 13));
                if (typedArrayD2.hasValue(16)) {
                    aVar.K(c.a(context4, typedArrayD2, 16));
                }
                aVar.J(typedArrayD2.getDimension(15, 0.0f));
                aVar.T(typedArrayD2.getBoolean(30, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
                    aVar.T(typedArrayD2.getBoolean(25, false));
                }
                aVar.O(c.c(context4, typedArrayD2, 24));
                aVar.S(c.a(context4, typedArrayD2, 29));
                aVar.Q(typedArrayD2.getDimension(27, 0.0f));
                aVar.D(typedArrayD2.getBoolean(5, false));
                aVar.G(typedArrayD2.getBoolean(9, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
                    aVar.G(typedArrayD2.getBoolean(7, false));
                }
                aVar.E(c.c(context4, typedArrayD2, 6));
                if (typedArrayD2.hasValue(8)) {
                    aVar.F(c.a(context4, typedArrayD2, 8));
                }
                aVar.f7650b0 = bc.g.a(context4, typedArrayD2, 38);
                aVar.c0 = bc.g.a(context4, typedArrayD2, 32);
                dimension = typedArrayD2.getDimension(20, 0.0f);
                if (aVar.f7651d0 != dimension) {
                    aVar.f7651d0 = dimension;
                    aVar.invalidateSelf();
                    aVar.B();
                }
                aVar.V(typedArrayD2.getDimension(34, 0.0f));
                aVar.U(typedArrayD2.getDimension(33, 0.0f));
                dimension2 = typedArrayD2.getDimension(40, 0.0f);
                if (aVar.f7654g0 != dimension2) {
                    aVar.f7654g0 = dimension2;
                    aVar.invalidateSelf();
                    aVar.B();
                }
                dimension3 = typedArrayD2.getDimension(39, 0.0f);
                if (aVar.f7655h0 != dimension3) {
                    aVar.f7655h0 = dimension3;
                    aVar.invalidateSelf();
                    aVar.B();
                }
                aVar.R(typedArrayD2.getDimension(28, 0.0f));
                aVar.P(typedArrayD2.getDimension(26, 0.0f));
                dimension4 = typedArrayD2.getDimension(12, 0.0f);
                if (aVar.f7658k0 != dimension4) {
                    aVar.f7658k0 = dimension4;
                    aVar.invalidateSelf();
                    aVar.B();
                }
                aVar.L0 = typedArrayD2.getDimensionPixelSize(3, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER);
                typedArrayD2.recycle();
                TypedArray typedArrayD3 = i.d(context2, attributeSet, iArr, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
                this.f7629m = typedArrayD3.getBoolean(31, false);
                this.f7631o = (int) Math.ceil(typedArrayD3.getDimension(19, (float) Math.ceil(k.b(getContext(), 48))));
                typedArrayD3.recycle();
                setChipDrawable(aVar);
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                aVar.k(n.h.i(this));
                typedArrayD = i.d(context2, attributeSet, iArr, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
                if (Build.VERSION.SDK_INT < 23) {
                    setTextColor(c.a(context2, typedArrayD, 1));
                }
                zHasValue = typedArrayD.hasValue(36);
                typedArrayD.recycle();
                this.f7632p = new b(this);
                g();
                if (!zHasValue) {
                    setOutlineProvider(new kc.a(this));
                }
                setChecked(this.f7625i);
                setText(aVar.E);
                setEllipsize(aVar.J0);
                j();
                if (!this.d.K0) {
                    setLines(1);
                    setHorizontallyScrolling(true);
                }
                setGravity(8388627);
                i();
                if (this.f7629m) {
                    setMinHeight(this.f7631o);
                }
                this.f7630n = n.d.d(this);
            }
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        }
        aVar.J0 = truncateAt;
        aVar.L(typedArrayD2.getBoolean(17, false));
        if (attributeSet != null) {
            aVar.L(typedArrayD2.getBoolean(14, false));
        }
        aVar.I(c.c(context4, typedArrayD2, 13));
        if (typedArrayD2.hasValue(16)) {
            aVar.K(c.a(context4, typedArrayD2, 16));
        }
        aVar.J(typedArrayD2.getDimension(15, 0.0f));
        aVar.T(typedArrayD2.getBoolean(30, false));
        if (attributeSet != null) {
            aVar.T(typedArrayD2.getBoolean(25, false));
        }
        aVar.O(c.c(context4, typedArrayD2, 24));
        aVar.S(c.a(context4, typedArrayD2, 29));
        aVar.Q(typedArrayD2.getDimension(27, 0.0f));
        aVar.D(typedArrayD2.getBoolean(5, false));
        aVar.G(typedArrayD2.getBoolean(9, false));
        if (attributeSet != null) {
            aVar.G(typedArrayD2.getBoolean(7, false));
        }
        aVar.E(c.c(context4, typedArrayD2, 6));
        if (typedArrayD2.hasValue(8)) {
            aVar.F(c.a(context4, typedArrayD2, 8));
        }
        aVar.f7650b0 = bc.g.a(context4, typedArrayD2, 38);
        aVar.c0 = bc.g.a(context4, typedArrayD2, 32);
        dimension = typedArrayD2.getDimension(20, 0.0f);
        if (aVar.f7651d0 != dimension) {
            aVar.f7651d0 = dimension;
            aVar.invalidateSelf();
            aVar.B();
        }
        aVar.V(typedArrayD2.getDimension(34, 0.0f));
        aVar.U(typedArrayD2.getDimension(33, 0.0f));
        dimension2 = typedArrayD2.getDimension(40, 0.0f);
        if (aVar.f7654g0 != dimension2) {
            aVar.f7654g0 = dimension2;
            aVar.invalidateSelf();
            aVar.B();
        }
        dimension3 = typedArrayD2.getDimension(39, 0.0f);
        if (aVar.f7655h0 != dimension3) {
            aVar.f7655h0 = dimension3;
            aVar.invalidateSelf();
            aVar.B();
        }
        aVar.R(typedArrayD2.getDimension(28, 0.0f));
        aVar.P(typedArrayD2.getDimension(26, 0.0f));
        dimension4 = typedArrayD2.getDimension(12, 0.0f);
        if (aVar.f7658k0 != dimension4) {
            aVar.f7658k0 = dimension4;
            aVar.invalidateSelf();
            aVar.B();
        }
        aVar.L0 = typedArrayD2.getDimensionPixelSize(3, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER);
        typedArrayD2.recycle();
        TypedArray typedArrayD4 = i.d(context2, attributeSet, iArr, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        this.f7629m = typedArrayD4.getBoolean(31, false);
        this.f7631o = (int) Math.ceil(typedArrayD4.getDimension(19, (float) Math.ceil(k.b(getContext(), 48))));
        typedArrayD4.recycle();
        setChipDrawable(aVar);
        WeakHashMap<View, s> weakHashMap2 = n.f14736a;
        aVar.k(n.h.i(this));
        typedArrayD = i.d(context2, attributeSet, iArr, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        if (Build.VERSION.SDK_INT < 23) {
            setTextColor(c.a(context2, typedArrayD, 1));
        }
        zHasValue = typedArrayD.hasValue(36);
        typedArrayD.recycle();
        this.f7632p = new b(this);
        g();
        if (!zHasValue) {
            setOutlineProvider(new kc.a(this));
        }
        setChecked(this.f7625i);
        setText(aVar.E);
        setEllipsize(aVar.J0);
        j();
        if (!this.d.K0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        i();
        if (this.f7629m) {
            setMinHeight(this.f7631o);
        }
        this.f7630n = n.d.d(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.f7634r;
        rectF.setEmpty();
        if (e()) {
            com.google.android.material.chip.a aVar = this.d;
            Rect bounds = aVar.getBounds();
            rectF.setEmpty();
            if (aVar.Z()) {
                float f10 = aVar.f7658k0 + aVar.f7657j0 + aVar.O + aVar.f7656i0 + aVar.f7655h0;
                if (h4.a.b(aVar) == 0) {
                    float f11 = bounds.right;
                    rectF.right = f11;
                    rectF.left = f11 - f10;
                } else {
                    float f12 = bounds.left;
                    rectF.left = f12;
                    rectF.right = f12 + f10;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i10 = (int) closeIconTouchBounds.left;
        int i11 = (int) closeIconTouchBounds.top;
        int i12 = (int) closeIconTouchBounds.right;
        int i13 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f7633q;
        rect.set(i10, i11, i12, i13);
        return rect;
    }

    private d getTextAppearance() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.r0.f15576f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z10) {
        if (this.f7627k != z10) {
            this.f7627k = z10;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z10) {
        if (this.f7626j != z10) {
            this.f7626j = z10;
            refreshDrawableState();
        }
    }

    @Override // com.google.android.material.chip.a.InterfaceC0076a
    public final void a() {
        d(this.f7631o);
        requestLayout();
        invalidateOutline();
    }

    public final void d(int i10) {
        this.f7631o = i10;
        if (!this.f7629m) {
            InsetDrawable insetDrawable = this.f7621e;
            if (insetDrawable == null) {
                int[] iArr = tc.a.f16296a;
                h();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f7621e = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr2 = tc.a.f16296a;
                    h();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i10 - ((int) this.d.f7671z));
        int iMax2 = Math.max(0, i10 - this.d.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.f7621e;
            if (insetDrawable2 == null) {
                int[] iArr3 = tc.a.f16296a;
                h();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f7621e = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr4 = tc.a.f16296a;
                    h();
                    return;
                }
                return;
            }
        }
        int i11 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i12 = iMax > 0 ? iMax / 2 : 0;
        if (this.f7621e != null) {
            Rect rect = new Rect();
            this.f7621e.getPadding(rect);
            if (rect.top == i12 && rect.bottom == i12 && rect.left == i11 && rect.right == i11) {
                int[] iArr5 = tc.a.f16296a;
                h();
                return;
            }
        }
        if (getMinHeight() != i10) {
            setMinHeight(i10);
        }
        if (getMinWidth() != i10) {
            setMinWidth(i10);
        }
        this.f7621e = new InsetDrawable((Drawable) this.d, i11, i12, i11, i12);
        int[] iArr6 = tc.a.f16296a;
        h();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004f  */
    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        boolean z10;
        int action = motionEvent.getAction();
        b bVar = this.f7632p;
        if (action == 10) {
            try {
                Field declaredField = r4.a.class.getDeclaredField(ADRequestList.ORDER_M);
                declaredField.setAccessible(true);
                if (((Integer) declaredField.get(bVar)).intValue() != Integer.MIN_VALUE) {
                    Method declaredMethod = r4.a.class.getDeclaredMethod("y", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(bVar, Integer.MIN_VALUE);
                    z10 = true;
                } else {
                    z10 = false;
                }
            } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e4) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e4);
            }
        } else {
            z10 = false;
        }
        return z10 || bVar.m(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i10;
        b bVar = this.f7632p;
        bVar.getClass();
        boolean zQ = false;
        int i11 = 0;
        zQ = false;
        zQ = false;
        zQ = false;
        zQ = false;
        zQ = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i12 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i12 = 33;
                                } else if (keyCode == 21) {
                                    i12 = 17;
                                } else if (keyCode != 22) {
                                    i12 = ShapeTypes.DOUBLE_WAVE;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z10 = false;
                                while (i11 < repeatCount && bVar.q(i12, null)) {
                                    i11++;
                                    z10 = true;
                                }
                                zQ = z10;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i10 = bVar.f15709l;
                                if (i10 != Integer.MIN_VALUE) {
                                    bVar.s(i10, 16, null);
                                }
                                zQ = true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i10 = bVar.f15709l;
                    if (i10 != Integer.MIN_VALUE) {
                        bVar.s(i10, 16, null);
                    }
                    zQ = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                zQ = bVar.q(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                zQ = bVar.q(1, null);
            }
        }
        if (!zQ || bVar.f15709l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i10;
        super.drawableStateChanged();
        com.google.android.material.chip.a aVar = this.d;
        boolean zC = false;
        if (aVar != null && com.google.android.material.chip.a.A(aVar.L)) {
            com.google.android.material.chip.a aVar2 = this.d;
            ?? IsEnabled = isEnabled();
            int i11 = IsEnabled;
            if (this.f7628l) {
                i11 = IsEnabled + 1;
            }
            int i12 = i11;
            if (this.f7627k) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (this.f7626j) {
                i13 = i12 + 1;
            }
            int i14 = i13;
            if (isChecked()) {
                i14 = i13 + 1;
            }
            int[] iArr = new int[i14];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if (this.f7628l) {
                iArr[i10] = 16842908;
                i10++;
            }
            if (this.f7627k) {
                iArr[i10] = 16843623;
                i10++;
            }
            if (this.f7626j) {
                iArr[i10] = 16842919;
                i10++;
            }
            if (isChecked()) {
                iArr[i10] = 16842913;
            }
            if (!Arrays.equals(aVar2.F0, iArr)) {
                aVar2.F0 = iArr;
                if (aVar2.Z()) {
                    zC = aVar2.C(aVar2.getState(), iArr);
                }
            }
        }
        if (zC) {
            invalidate();
        }
    }

    public final boolean e() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            Object objB = aVar.L;
            if (objB == null) {
                objB = null;
            } else if (objB instanceof h4.d) {
                objB = ((h4.d) objB).b();
            }
            if (objB != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        com.google.android.material.chip.a aVar = this.d;
        return aVar != null && aVar.X;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001a  */
    public final void g() {
        b bVar;
        if (e()) {
            com.google.android.material.chip.a aVar = this.d;
            if (!(aVar != null && aVar.K) || this.f7623g == null) {
                bVar = null;
            } else {
                bVar = this.f7632p;
            }
        } else {
            bVar = null;
        }
        n.m(this, bVar);
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f7621e;
        return insetDrawable == null ? this.d : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.Z;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.f7649a0;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.f7669y;
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return Math.max(0.0f, aVar.y());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.d;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.f7658k0;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.graphics.drawable.Drawable] */
    public Drawable getChipIcon() {
        Object objB;
        com.google.android.material.chip.a aVar = this.d;
        if (aVar == null || (objB = aVar.G) == null) {
            return null;
        }
        if (objB instanceof h4.d) {
            objB = ((h4.d) objB).b();
        }
        return objB;
    }

    public float getChipIconSize() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.I;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.H;
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.f7671z;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.f7651d0;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.B;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.C;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.graphics.drawable.Drawable] */
    public Drawable getCloseIcon() {
        Object objB;
        com.google.android.material.chip.a aVar = this.d;
        if (aVar == null || (objB = aVar.L) == null) {
            return null;
        }
        if (objB instanceof h4.d) {
            objB = ((h4.d) objB).b();
        }
        return objB;
    }

    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.P;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.f7657j0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.O;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.f7656i0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.N;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.J0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        b bVar = this.f7632p;
        if (bVar.f15709l == 1 || bVar.f15708k == 1) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public bc.g getHideMotionSpec() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.c0;
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.f7653f0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.f7652e0;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.D;
        }
        return null;
    }

    public vc.k getShapeAppearanceModel() {
        return this.d.f17187a.f17208a;
    }

    public bc.g getShowMotionSpec() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.f7650b0;
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.f7655h0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            return aVar.f7654g0;
        }
        return 0.0f;
    }

    public final void h() {
        this.f7622f = new RippleDrawable(tc.a.c(this.d.D), getBackgroundDrawable(), null);
        com.google.android.material.chip.a aVar = this.d;
        if (aVar.G0) {
            aVar.G0 = false;
            aVar.H0 = null;
            aVar.onStateChange(aVar.getState());
        }
        RippleDrawable rippleDrawable = this.f7622f;
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        n.c.q(this, rippleDrawable);
        i();
    }

    public final void i() {
        com.google.android.material.chip.a aVar;
        if (TextUtils.isEmpty(getText()) || (aVar = this.d) == null) {
            return;
        }
        int iX = (int) (aVar.x() + aVar.f7658k0 + aVar.f7655h0);
        com.google.android.material.chip.a aVar2 = this.d;
        int iW = (int) (aVar2.w() + aVar2.f7651d0 + aVar2.f7654g0);
        if (this.f7621e != null) {
            Rect rect = new Rect();
            this.f7621e.getPadding(rect);
            iW += rect.left;
            iX += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        n.d.k(this, iW, paddingTop, iX, paddingBottom);
    }

    public final void j() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            paint.drawableState = aVar.getState();
        }
        d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.c(getContext(), paint, this.f7635s);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m.y0(this, this.d);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f7619u);
        }
        if (f()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f7620v);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        b bVar = this.f7632p;
        int i11 = bVar.f15709l;
        if (i11 != Integer.MIN_VALUE) {
            bVar.j(i11);
        }
        if (z10) {
            bVar.q(i10, rect);
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean zContains;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10) {
                zContains = false;
            }
            return super.onHoverEvent(motionEvent);
        }
        zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        setCloseIconHovered(zContains);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        int i10;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (f() || isClickable()) {
            str = f() ? "android.widget.CompoundButton" : "android.widget.Button";
        } else {
            str = "android.view.View";
        }
        accessibilityNodeInfo.setClassName(str);
        accessibilityNodeInfo.setCheckable(f());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            if (!chipGroup.f7848c) {
                i10 = -1;
                break;
            }
            int i11 = 0;
            i10 = 0;
            while (true) {
                if (i11 >= chipGroup.getChildCount()) {
                    i10 = -1;
                    break;
                }
                if (chipGroup.getChildAt(i11) instanceof Chip) {
                    if (((Chip) chipGroup.getChildAt(i11)) == this) {
                        break;
                    } else {
                        i10++;
                    }
                }
                i11++;
            }
            Object tag = getTag(alldocumentreader.office.viewer.filereader.R.id.row_index_key);
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) o4.b.c.a(tag instanceof Integer ? ((Integer) tag).intValue() : -1, 1, i10, 1, isChecked()).f14986a);
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i10) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public final void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        if (this.f7630n != i10) {
            this.f7630n = i10;
            i();
        }
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.f7626j) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z10 = true;
                }
                z10 = false;
            } else {
                if (this.f7626j) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.f7623g;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    this.f7632p.x(1, 1);
                    z10 = true;
                }
                setCloseIconPressed(false);
            }
            z10 = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z10 = true;
        } else {
            z10 = false;
        }
        return z10 || super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f7622f) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f7622f) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i10) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.D(z10);
        }
    }

    public void setCheckableResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.D(aVar.f7659l0.getResources().getBoolean(i10));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        com.google.android.material.chip.a aVar = this.d;
        if (aVar == null) {
            this.f7625i = z10;
            return;
        }
        if (aVar.X) {
            boolean zIsChecked = isChecked();
            super.setChecked(z10);
            if (zIsChecked == z10 || (onCheckedChangeListener = this.f7624h) == null) {
                return;
            }
            onCheckedChangeListener.onCheckedChanged(this, z10);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.E(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z10) {
        setCheckedIconVisible(z10);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i10) {
        setCheckedIconVisible(i10);
    }

    public void setCheckedIconResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.E(s0.a.c(aVar.f7659l0, i10));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.F(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.F(s0.a.b(aVar.f7659l0, i10));
        }
    }

    public void setCheckedIconVisible(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.G(aVar.f7659l0.getResources().getBoolean(i10));
        }
    }

    public void setCheckedIconVisible(boolean z10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.G(z10);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar == null || aVar.f7669y == colorStateList) {
            return;
        }
        aVar.f7669y = colorStateList;
        aVar.onStateChange(aVar.getState());
    }

    public void setChipBackgroundColorResource(int i10) {
        ColorStateList colorStateListB;
        com.google.android.material.chip.a aVar = this.d;
        if (aVar == null || aVar.f7669y == (colorStateListB = s0.a.b(aVar.f7659l0, i10))) {
            return;
        }
        aVar.f7669y = colorStateListB;
        aVar.onStateChange(aVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.H(f10);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.H(aVar.f7659l0.getResources().getDimension(i10));
        }
    }

    public void setChipDrawable(com.google.android.material.chip.a aVar) {
        com.google.android.material.chip.a aVar2 = this.d;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.I0 = new WeakReference<>(null);
            }
            this.d = aVar;
            aVar.K0 = false;
            aVar.I0 = new WeakReference<>(this);
            d(this.f7631o);
        }
    }

    public void setChipEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar == null || aVar.f7658k0 == f10) {
            return;
        }
        aVar.f7658k0 = f10;
        aVar.invalidateSelf();
        aVar.B();
    }

    public void setChipEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            float dimension = aVar.f7659l0.getResources().getDimension(i10);
            if (aVar.f7658k0 != dimension) {
                aVar.f7658k0 = dimension;
                aVar.invalidateSelf();
                aVar.B();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.I(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z10) {
        setChipIconVisible(z10);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i10) {
        setChipIconVisible(i10);
    }

    public void setChipIconResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.I(s0.a.c(aVar.f7659l0, i10));
        }
    }

    public void setChipIconSize(float f10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.J(f10);
        }
    }

    public void setChipIconSizeResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.J(aVar.f7659l0.getResources().getDimension(i10));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.K(colorStateList);
        }
    }

    public void setChipIconTintResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.K(s0.a.b(aVar.f7659l0, i10));
        }
    }

    public void setChipIconVisible(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.L(aVar.f7659l0.getResources().getBoolean(i10));
        }
    }

    public void setChipIconVisible(boolean z10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.L(z10);
        }
    }

    public void setChipMinHeight(float f10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar == null || aVar.f7671z == f10) {
            return;
        }
        aVar.f7671z = f10;
        aVar.invalidateSelf();
        aVar.B();
    }

    public void setChipMinHeightResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            float dimension = aVar.f7659l0.getResources().getDimension(i10);
            if (aVar.f7671z != dimension) {
                aVar.f7671z = dimension;
                aVar.invalidateSelf();
                aVar.B();
            }
        }
    }

    public void setChipStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar == null || aVar.f7651d0 == f10) {
            return;
        }
        aVar.f7651d0 = f10;
        aVar.invalidateSelf();
        aVar.B();
    }

    public void setChipStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            float dimension = aVar.f7659l0.getResources().getDimension(i10);
            if (aVar.f7651d0 != dimension) {
                aVar.f7651d0 = dimension;
                aVar.invalidateSelf();
                aVar.B();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.M(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.M(s0.a.b(aVar.f7659l0, i10));
        }
    }

    public void setChipStrokeWidth(float f10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.N(f10);
        }
    }

    public void setChipStrokeWidthResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.N(aVar.f7659l0.getResources().getDimension(i10));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i10) {
        setText(getResources().getString(i10));
    }

    public void setCloseIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.O(drawable);
        }
        g();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar == null || aVar.P == charSequence) {
            return;
        }
        String str = l4.a.d;
        Locale locale = Locale.getDefault();
        int i10 = e.f13735a;
        l4.a aVar2 = TextUtils.getLayoutDirectionFromLocale(locale) == 1 ? l4.a.f13718g : l4.a.f13717f;
        aVar.P = aVar2.c(charSequence, aVar2.f13721c);
        aVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z10) {
        setCloseIconVisible(z10);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i10) {
        setCloseIconVisible(i10);
    }

    public void setCloseIconEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.P(f10);
        }
    }

    public void setCloseIconEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.P(aVar.f7659l0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.O(s0.a.c(aVar.f7659l0, i10));
        }
        g();
    }

    public void setCloseIconSize(float f10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.Q(f10);
        }
    }

    public void setCloseIconSizeResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.Q(aVar.f7659l0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.R(f10);
        }
    }

    public void setCloseIconStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.R(aVar.f7659l0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.S(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.S(s0.a.b(aVar.f7659l0, i10));
        }
    }

    public void setCloseIconVisible(int i10) {
        setCloseIconVisible(getResources().getBoolean(i10));
    }

    public void setCloseIconVisible(boolean z10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.T(z10);
        }
        g();
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.k(f10);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.d == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.J0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        this.f7629m = z10;
        d(this.f7631o);
    }

    @Override // android.widget.TextView
    public void setGravity(int i10) {
        if (i10 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i10);
        }
    }

    public void setHideMotionSpec(bc.g gVar) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.c0 = gVar;
        }
    }

    public void setHideMotionSpecResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.c0 = bc.g.b(aVar.f7659l0, i10);
        }
    }

    public void setIconEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.U(f10);
        }
    }

    public void setIconEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.U(aVar.f7659l0.getResources().getDimension(i10));
        }
    }

    public void setIconStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.V(f10);
        }
    }

    public void setIconStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.V(aVar.f7659l0.getResources().getDimension(i10));
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        if (this.d == null) {
            return;
        }
        super.setLayoutDirection(i10);
    }

    @Override // android.widget.TextView
    public void setLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i10) {
        super.setMaxWidth(i10);
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.L0 = i10;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i10);
    }

    public void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f7624h = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f7623g = onClickListener;
        g();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.W(colorStateList);
        }
        if (this.d.G0) {
            return;
        }
        h();
    }

    public void setRippleColorResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.W(s0.a.b(aVar.f7659l0, i10));
            if (this.d.G0) {
                return;
            }
            h();
        }
    }

    @Override // vc.o
    public void setShapeAppearanceModel(vc.k kVar) {
        this.d.setShapeAppearanceModel(kVar);
    }

    public void setShowMotionSpec(bc.g gVar) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.f7650b0 = gVar;
        }
    }

    public void setShowMotionSpecResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.f7650b0 = bc.g.b(aVar.f7659l0, i10);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z10) {
        if (!z10) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z10);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(aVar.K0 ? null : charSequence, bufferType);
        com.google.android.material.chip.a aVar2 = this.d;
        if (aVar2 == null || TextUtils.equals(aVar2.E, charSequence)) {
            return;
        }
        aVar2.E = charSequence;
        aVar2.r0.d = true;
        aVar2.invalidateSelf();
        aVar2.B();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i10) {
        super.setTextAppearance(i10);
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            Context context = aVar.f7659l0;
            aVar.r0.b(new d(context, i10), context);
        }
        j();
    }

    public void setTextAppearanceResource(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar == null || aVar.f7655h0 == f10) {
            return;
        }
        aVar.f7655h0 = f10;
        aVar.invalidateSelf();
        aVar.B();
    }

    public void setTextEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            float dimension = aVar.f7659l0.getResources().getDimension(i10);
            if (aVar.f7655h0 != dimension) {
                aVar.f7655h0 = dimension;
                aVar.invalidateSelf();
                aVar.B();
            }
        }
    }

    public void setTextStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar == null || aVar.f7654g0 == f10) {
            return;
        }
        aVar.f7654g0 = f10;
        aVar.invalidateSelf();
        aVar.B();
    }

    public void setTextStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            float dimension = aVar.f7659l0.getResources().getDimension(i10);
            if (aVar.f7654g0 != dimension) {
                aVar.f7654g0 = dimension;
                aVar.invalidateSelf();
                aVar.B();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            Context context2 = aVar.f7659l0;
            aVar.r0.b(new d(context2, i10), context2);
        }
        j();
    }

    public void setTextAppearance(d dVar) {
        com.google.android.material.chip.a aVar = this.d;
        if (aVar != null) {
            aVar.r0.b(dVar, aVar.f7659l0);
        }
        j();
    }
}
