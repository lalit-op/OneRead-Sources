package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {
    public static final a M = new a();
    public static final int[] N = {R.attr.state_checked};
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public final TextPaint F;
    public ColorStateList G;
    public StaticLayout H;
    public StaticLayout I;
    public v0.a J;
    public ObjectAnimator K;
    public final Rect L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f2156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f2157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f2158c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f2160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f2161g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f2162h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2163i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2164j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2165k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2166l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2167m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2168n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CharSequence f2169o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f2170p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2171q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2172r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f2173s;
    public float t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f2174u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final VelocityTracker f2175v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f2176w;
    public float x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f2177y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f2178z;

    public class a extends Property<SwitchCompat, Float> {
        public a() {
            super(Float.class, "thumbPos");
        }

        @Override // android.util.Property
        public final Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.x);
        }

        @Override // android.util.Property
        public final void set(SwitchCompat switchCompat, Float f10) {
            switchCompat.setThumbPosition(f10.floatValue());
        }
    }

    public SwitchCompat(Context context) {
        this(context, null);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, alldocumentreader.office.viewer.filereader.R.attr.switchStyle);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i10) {
        Typeface typeface;
        int resourceId;
        super(context, attributeSet, i10);
        this.f2157b = null;
        this.f2158c = null;
        this.d = false;
        this.f2159e = false;
        this.f2161g = null;
        this.f2162h = null;
        this.f2163i = false;
        this.f2164j = false;
        this.f2175v = VelocityTracker.obtain();
        this.L = new Rect();
        v0.a(getContext(), this);
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = a0.b.x;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        a1 a1Var = new a1(context, typedArrayObtainStyledAttributes);
        n4.n.l(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i10);
        Drawable drawableE = a1Var.e(2);
        this.f2156a = drawableE;
        if (drawableE != null) {
            drawableE.setCallback(this);
        }
        Drawable drawableE2 = a1Var.e(11);
        this.f2160f = drawableE2;
        if (drawableE2 != null) {
            drawableE2.setCallback(this);
        }
        this.f2169o = a1Var.k(0);
        this.f2170p = a1Var.k(1);
        this.f2171q = a1Var.a(3, true);
        this.f2165k = a1Var.d(8, 0);
        this.f2166l = a1Var.d(5, 0);
        this.f2167m = a1Var.d(6, 0);
        this.f2168n = a1Var.a(4, false);
        ColorStateList colorStateListB = a1Var.b(9);
        if (colorStateListB != null) {
            this.f2157b = colorStateListB;
            this.d = true;
        }
        PorterDuff.Mode modeD = g0.d(a1Var.h(10, -1), null);
        if (this.f2158c != modeD) {
            this.f2158c = modeD;
            this.f2159e = true;
        }
        if (this.d || this.f2159e) {
            a();
        }
        ColorStateList colorStateListB2 = a1Var.b(12);
        if (colorStateListB2 != null) {
            this.f2161g = colorStateListB2;
            this.f2163i = true;
        }
        PorterDuff.Mode modeD2 = g0.d(a1Var.h(13, -1), null);
        if (this.f2162h != modeD2) {
            this.f2162h = modeD2;
            this.f2164j = true;
        }
        if (this.f2163i || this.f2164j) {
            b();
        }
        int i11 = a1Var.i(7, 0);
        if (i11 != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i11, a0.b.f110y);
            ColorStateList colorStateList = (!typedArrayObtainStyledAttributes2.hasValue(3) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(3, 0)) == 0 || (colorStateList = s0.a.b(context, resourceId)) == null) ? typedArrayObtainStyledAttributes2.getColorStateList(3) : colorStateList;
            this.G = colorStateList == null ? getTextColors() : colorStateList;
            int dimensionPixelSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f10 = dimensionPixelSize;
                if (f10 != textPaint.getTextSize()) {
                    textPaint.setTextSize(f10);
                    requestLayout();
                }
            }
            int i12 = typedArrayObtainStyledAttributes2.getInt(1, -1);
            int i13 = typedArrayObtainStyledAttributes2.getInt(2, -1);
            if (i12 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i12 != 2) {
                typeface = i12 != 3 ? null : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            if (i13 > 0) {
                Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i13) : Typeface.create(typeface, i13);
                setSwitchTypeface(typefaceDefaultFromStyle);
                int i14 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i13;
                textPaint.setFakeBoldText((i14 & 1) != 0);
                textPaint.setTextSkewX((i14 & 2) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            this.J = typedArrayObtainStyledAttributes2.getBoolean(14, false) ? new v0.a(getContext()) : null;
            typedArrayObtainStyledAttributes2.recycle();
        }
        new x(this).d(attributeSet, i10);
        a1Var.n();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f2173s = viewConfiguration.getScaledTouchSlop();
        this.f2176w = viewConfiguration.getScaledMinimumFlingVelocity();
        refreshDrawableState();
        setChecked(isChecked());
    }

    private boolean getTargetCheckedState() {
        return this.x > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((i1.a(this) ? 1.0f - this.x : this.x) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f2160f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.L;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f2156a;
        Rect rectC = drawable2 != null ? g0.c(drawable2) : g0.f2302c;
        return ((((this.f2177y - this.A) - rect.left) - rect.right) - rectC.left) - rectC.right;
    }

    public final void a() {
        Drawable drawable = this.f2156a;
        if (drawable != null) {
            if (this.d || this.f2159e) {
                Drawable drawableMutate = h4.a.g(drawable).mutate();
                this.f2156a = drawableMutate;
                if (this.d) {
                    drawableMutate.setTintList(this.f2157b);
                }
                if (this.f2159e) {
                    this.f2156a.setTintMode(this.f2158c);
                }
                if (this.f2156a.isStateful()) {
                    this.f2156a.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f2160f;
        if (drawable != null) {
            if (this.f2163i || this.f2164j) {
                Drawable drawableMutate = h4.a.g(drawable).mutate();
                this.f2160f = drawableMutate;
                if (this.f2163i) {
                    drawableMutate.setTintList(this.f2161g);
                }
                if (this.f2164j) {
                    this.f2160f.setTintMode(this.f2162h);
                }
                if (this.f2160f.isStateful()) {
                    this.f2160f.setState(getDrawableState());
                }
            }
        }
    }

    public final StaticLayout c(CharSequence charSequence) {
        v0.a aVar = this.J;
        if (aVar != null) {
            charSequence = aVar.getTransformation(charSequence, this);
        }
        CharSequence charSequence2 = charSequence;
        TextPaint textPaint = this.F;
        return new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i10;
        int i11;
        int i12 = this.B;
        int i13 = this.C;
        int i14 = this.D;
        int i15 = this.E;
        int thumbOffset = getThumbOffset() + i12;
        Drawable drawable = this.f2156a;
        Rect rectC = drawable != null ? g0.c(drawable) : g0.f2302c;
        Drawable drawable2 = this.f2160f;
        Rect rect = this.L;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i16 = rect.left;
            thumbOffset += i16;
            if (rectC != null) {
                int i17 = rectC.left;
                if (i17 > i16) {
                    i12 += i17 - i16;
                }
                int i18 = rectC.top;
                int i19 = rect.top;
                i10 = i18 > i19 ? (i18 - i19) + i13 : i13;
                int i20 = rectC.right;
                int i21 = rect.right;
                if (i20 > i21) {
                    i14 -= i20 - i21;
                }
                int i22 = rectC.bottom;
                int i23 = rect.bottom;
                if (i22 > i23) {
                    i11 = i15 - (i22 - i23);
                }
                this.f2160f.setBounds(i12, i10, i14, i11);
            } else {
                i10 = i13;
            }
            i11 = i15;
            this.f2160f.setBounds(i12, i10, i14, i11);
        }
        Drawable drawable3 = this.f2156a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i24 = thumbOffset - rect.left;
            int i25 = thumbOffset + this.A + rect.right;
            this.f2156a.setBounds(i24, i13, i25, i15);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i24, i13, i25, i15);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.f2156a;
        if (drawable != null) {
            drawable.setHotspot(f10, f11);
        }
        Drawable drawable2 = this.f2160f;
        if (drawable2 != null) {
            drawable2.setHotspot(f10, f11);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f2156a;
        boolean state = false;
        if (drawable != null && drawable.isStateful()) {
            state = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f2160f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!i1.a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f2177y;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f2167m : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (i1.a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f2177y;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f2167m : compoundPaddingRight;
    }

    public boolean getShowText() {
        return this.f2171q;
    }

    public boolean getSplitTrack() {
        return this.f2168n;
    }

    public int getSwitchMinWidth() {
        return this.f2166l;
    }

    public int getSwitchPadding() {
        return this.f2167m;
    }

    public CharSequence getTextOff() {
        return this.f2170p;
    }

    public CharSequence getTextOn() {
        return this.f2169o;
    }

    public Drawable getThumbDrawable() {
        return this.f2156a;
    }

    public int getThumbTextPadding() {
        return this.f2165k;
    }

    public ColorStateList getThumbTintList() {
        return this.f2157b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f2158c;
    }

    public Drawable getTrackDrawable() {
        return this.f2160f;
    }

    public ColorStateList getTrackTintList() {
        return this.f2161g;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f2162h;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2156a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f2160f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.K;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.K.end();
        this.K = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, N);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f2160f;
        Rect rect = this.L;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i10 = this.C;
        int i11 = this.E;
        int i12 = i10 + rect.top;
        int i13 = i11 - rect.bottom;
        Drawable drawable2 = this.f2156a;
        if (drawable != null) {
            if (!this.f2168n || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectC = g0.c(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectC.left;
                rect.right -= rectC.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.H : this.I;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.G;
            TextPaint textPaint = this.F;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i12 + i13) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        CharSequence charSequence = isChecked() ? this.f2169o : this.f2170p;
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        CharSequence text = accessibilityNodeInfo.getText();
        if (TextUtils.isEmpty(text)) {
            accessibilityNodeInfo.setText(charSequence);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(text);
        sb2.append(' ');
        sb2.append(charSequence);
        accessibilityNodeInfo.setText(sb2);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iMax;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z10, i10, i11, i12, i13);
        int iMax2 = 0;
        if (this.f2156a != null) {
            Drawable drawable = this.f2160f;
            Rect rect = this.L;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectC = g0.c(this.f2156a);
            iMax = Math.max(0, rectC.left - rect.left);
            iMax2 = Math.max(0, rectC.right - rect.right);
        } else {
            iMax = 0;
        }
        if (i1.a(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f2177y + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f2177y) + iMax + iMax2;
        }
        int gravity = getGravity() & ShapeTypes.BORDER_CALLOUT_2;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i14 = this.f2178z;
            int i15 = height2 - (i14 / 2);
            height = i14 + i15;
            paddingTop = i15;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.f2178z + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.f2178z;
        }
        this.B = paddingLeft;
        this.C = paddingTop;
        this.E = height;
        this.D = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        if (this.f2171q) {
            if (this.H == null) {
                this.H = c(this.f2169o);
            }
            if (this.I == null) {
                this.I = c(this.f2170p);
            }
        }
        Drawable drawable = this.f2156a;
        int intrinsicHeight2 = 0;
        Rect rect = this.L;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f2156a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f2156a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.f2171q) {
            iMax = (this.f2165k * 2) + Math.max(this.H.getWidth(), this.I.getWidth());
        } else {
            iMax = 0;
        }
        this.A = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.f2160f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f2160f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        Drawable drawable3 = this.f2156a;
        if (drawable3 != null) {
            Rect rectC = g0.c(drawable3);
            iMax2 = Math.max(iMax2, rectC.left);
            iMax3 = Math.max(iMax3, rectC.right);
        }
        int iMax4 = Math.max(this.f2166l, (this.A * 2) + iMax2 + iMax3);
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f2177y = iMax4;
        this.f2178z = iMax5;
        super.onMeasure(i10, i11);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f2169o : this.f2170p;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0091  */
    /* JADX WARN: Code duplicated, block: B:42:0x0095  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00db  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f2  */
    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean zIsChecked;
        boolean targetCheckedState;
        float xVelocity;
        float f10;
        VelocityTracker velocityTracker = this.f2175v;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i10 = this.f2173s;
        boolean z11 = false;
        if (actionMasked != 0) {
            float f11 = 0.0f;
            if (actionMasked == 1) {
                if (this.f2172r == 2) {
                    this.f2172r = 0;
                    if (motionEvent.getAction() == 1 || !isEnabled()) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    zIsChecked = isChecked();
                    if (z10) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= this.f2176w) {
                            targetCheckedState = i1.a(this) ? xVelocity > 0.0f : xVelocity < 0.0f;
                        } else {
                            targetCheckedState = getTargetCheckedState();
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    super.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f2172r = 0;
                velocityTracker.clear();
            } else if (actionMasked == 2) {
                int i11 = this.f2172r;
                if (i11 == 1) {
                    float x = motionEvent.getX();
                    float y7 = motionEvent.getY();
                    if (Math.abs(x - this.t) > i10 || Math.abs(y7 - this.f2174u) > i10) {
                        this.f2172r = 2;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.t = x;
                        this.f2174u = y7;
                        return true;
                    }
                } else if (i11 == 2) {
                    float x6 = motionEvent.getX();
                    int thumbScrollRange = getThumbScrollRange();
                    float f12 = x6 - this.t;
                    if (thumbScrollRange != 0) {
                        f10 = f12 / thumbScrollRange;
                    } else {
                        f10 = f12 > 0.0f ? 1.0f : -1.0f;
                    }
                    if (i1.a(this)) {
                        f10 = -f10;
                    }
                    float f13 = this.x;
                    float f14 = f10 + f13;
                    if (f14 >= 0.0f) {
                        f11 = f14 > 1.0f ? 1.0f : f14;
                    }
                    if (f11 != f13) {
                        this.t = x6;
                        setThumbPosition(f11);
                    }
                    return true;
                }
            } else if (actionMasked == 3) {
                if (this.f2172r == 2) {
                    this.f2172r = 0;
                    if (motionEvent.getAction() == 1) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    zIsChecked = isChecked();
                    if (z10) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= this.f2176w) {
                            targetCheckedState = getTargetCheckedState();
                        } else if (i1.a(this)) {
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                    motionEventObtain2.setAction(3);
                    super.onTouchEvent(motionEventObtain2);
                    motionEventObtain2.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f2172r = 0;
                velocityTracker.clear();
            }
        } else {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if (isEnabled()) {
                if (this.f2156a != null) {
                    int thumbOffset = getThumbOffset();
                    Drawable drawable = this.f2156a;
                    Rect rect = this.L;
                    drawable.getPadding(rect);
                    int i12 = this.C - i10;
                    int i13 = (this.B + thumbOffset) - i10;
                    int i14 = this.A + i13 + rect.left + rect.right + i10;
                    int i15 = this.E + i10;
                    if (x10 > i13 && x10 < i14 && y10 > i12 && y10 < i15) {
                        z11 = true;
                    }
                }
                if (z11) {
                    this.f2172r = 1;
                    this.t = x10;
                    this.f2174u = y10;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        super.setChecked(z10);
        boolean zIsChecked = isChecked();
        if (getWindowToken() != null) {
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            if (n4.n.f.c(this)) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, M, zIsChecked ? 1.0f : 0.0f);
                this.K = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(250L);
                this.K.setAutoCancel(true);
                this.K.start();
                return;
            }
        }
        ObjectAnimator objectAnimator = this.K;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        setThumbPosition(zIsChecked ? 1.0f : 0.0f);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(p4.g.f(callback, this));
    }

    public void setShowText(boolean z10) {
        if (this.f2171q != z10) {
            this.f2171q = z10;
            requestLayout();
        }
    }

    public void setSplitTrack(boolean z10) {
        this.f2168n = z10;
        invalidate();
    }

    public void setSwitchMinWidth(int i10) {
        this.f2166l = i10;
        requestLayout();
    }

    public void setSwitchPadding(int i10) {
        this.f2167m = i10;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.F;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        this.f2170p = charSequence;
        requestLayout();
    }

    public void setTextOn(CharSequence charSequence) {
        this.f2169o = charSequence;
        requestLayout();
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f2156a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2156a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f10) {
        this.x = f10;
        invalidate();
    }

    public void setThumbResource(int i10) {
        setThumbDrawable(s0.a.c(getContext(), i10));
    }

    public void setThumbTextPadding(int i10) {
        this.f2165k = i10;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f2157b = colorStateList;
        this.d = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f2158c = mode;
        this.f2159e = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f2160f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2160f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i10) {
        setTrackDrawable(s0.a.c(getContext(), i10));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f2161g = colorStateList;
        this.f2163i = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f2162h = mode;
        this.f2164j = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f2156a || drawable == this.f2160f;
    }
}
