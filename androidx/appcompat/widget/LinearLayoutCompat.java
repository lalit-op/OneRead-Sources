package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2034c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f2037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f2039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f2040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f2041k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2042l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2043m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2044n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2045o;

    public static class a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f2046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2047b;

        public a(int i10, int i11) {
            super(i10, i11);
            this.f2047b = -1;
            this.f2046a = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2047b = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.b.f102o);
            this.f2046a = typedArrayObtainStyledAttributes.getFloat(3, 0.0f);
            this.f2047b = typedArrayObtainStyledAttributes.getInt(0, -1);
            typedArrayObtainStyledAttributes.recycle();
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2047b = -1;
        }
    }

    public LinearLayoutCompat(Context context) {
        this(context, null);
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i10) {
        int resourceId;
        super(context, attributeSet, i10);
        this.f2032a = true;
        this.f2033b = -1;
        this.f2034c = 0;
        this.f2035e = 8388659;
        int[] iArr = a0.b.f101n;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        n4.n.l(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i10);
        int i11 = typedArrayObtainStyledAttributes.getInt(1, -1);
        if (i11 >= 0) {
            setOrientation(i11);
        }
        int i12 = typedArrayObtainStyledAttributes.getInt(0, -1);
        if (i12 >= 0) {
            setGravity(i12);
        }
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(2, true);
        if (!z10) {
            setBaselineAligned(z10);
        }
        this.f2037g = typedArrayObtainStyledAttributes.getFloat(4, -1.0f);
        this.f2033b = typedArrayObtainStyledAttributes.getInt(3, -1);
        this.f2038h = typedArrayObtainStyledAttributes.getBoolean(7, false);
        setDividerDrawable((!typedArrayObtainStyledAttributes.hasValue(5) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(5, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(5) : s0.a.c(context, resourceId));
        this.f2044n = typedArrayObtainStyledAttributes.getInt(8, 0);
        this.f2045o = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void c(Canvas canvas, int i10) {
        this.f2041k.setBounds(getPaddingLeft() + this.f2045o, i10, (getWidth() - getPaddingRight()) - this.f2045o, this.f2043m + i10);
        this.f2041k.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public final void e(Canvas canvas, int i10) {
        this.f2041k.setBounds(i10, getPaddingTop() + this.f2045o, this.f2042l + i10, (getHeight() - getPaddingBottom()) - this.f2045o);
        this.f2041k.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        int i10 = this.d;
        if (i10 == 0) {
            return new a(-2, -2);
        }
        if (i10 == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i10;
        if (this.f2033b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i11 = this.f2033b;
        if (childCount <= i11) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i11);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f2033b == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f2034c;
        if (this.d == 1 && (i10 = this.f2035e & ShapeTypes.BORDER_CALLOUT_2) != 48) {
            if (i10 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f2036f) / 2;
            } else if (i10 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f2036f;
            }
        }
        return bottom + ((ViewGroup.MarginLayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f2033b;
    }

    public Drawable getDividerDrawable() {
        return this.f2041k;
    }

    public int getDividerPadding() {
        return this.f2045o;
    }

    public int getDividerWidth() {
        return this.f2042l;
    }

    public int getGravity() {
        return this.f2035e;
    }

    public int getOrientation() {
        return this.d;
    }

    public int getShowDividers() {
        return this.f2044n;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f2037g;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public final boolean i(int i10) {
        if (i10 == 0) {
            return (this.f2044n & 1) != 0;
        }
        if (i10 == getChildCount()) {
            return (this.f2044n & 4) != 0;
        }
        if ((this.f2044n & 2) == 0) {
            return false;
        }
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            if (getChildAt(i11).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int paddingRight;
        int bottom;
        if (this.f2041k == null) {
            return;
        }
        int i10 = 0;
        if (this.d == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i10 < virtualChildCount) {
                View childAt = getChildAt(i10);
                if (childAt != null && childAt.getVisibility() != 8 && i(i10)) {
                    c(canvas, (childAt.getTop() - ((ViewGroup.MarginLayoutParams) ((a) childAt.getLayoutParams())).topMargin) - this.f2043m);
                }
                i10++;
            }
            if (i(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                if (childAt2 == null) {
                    bottom = (getHeight() - getPaddingBottom()) - this.f2043m;
                } else {
                    bottom = childAt2.getBottom() + ((ViewGroup.MarginLayoutParams) ((a) childAt2.getLayoutParams())).bottomMargin;
                }
                c(canvas, bottom);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean zA = i1.a(this);
        while (i10 < virtualChildCount2) {
            View childAt3 = getChildAt(i10);
            if (childAt3 != null && childAt3.getVisibility() != 8 && i(i10)) {
                a aVar = (a) childAt3.getLayoutParams();
                e(canvas, zA ? childAt3.getRight() + ((ViewGroup.MarginLayoutParams) aVar).rightMargin : (childAt3.getLeft() - ((ViewGroup.MarginLayoutParams) aVar).leftMargin) - this.f2042l);
            }
            i10++;
        }
        if (i(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                a aVar2 = (a) childAt4.getLayoutParams();
                if (zA) {
                    left = childAt4.getLeft();
                    paddingRight = ((ViewGroup.MarginLayoutParams) aVar2).leftMargin;
                    right = (left - paddingRight) - this.f2042l;
                } else {
                    right = childAt4.getRight() + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin;
                }
            } else if (zA) {
                right = getPaddingLeft();
            } else {
                left = getWidth();
                paddingRight = getPaddingRight();
                right = (left - paddingRight) - this.f2042l;
            }
            e(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009c  */
    /* JADX WARN: Code duplicated, block: B:60:0x015c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0165  */
    /* JADX WARN: Code duplicated, block: B:65:0x0169  */
    /* JADX WARN: Code duplicated, block: B:67:0x016d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0170  */
    /* JADX WARN: Code duplicated, block: B:70:0x0178  */
    /* JADX WARN: Code duplicated, block: B:71:0x0186  */
    /* JADX WARN: Code duplicated, block: B:73:0x018c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0195  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a7  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int paddingLeft;
        int i14;
        int i15;
        int i16;
        int baseline;
        int i17;
        int i18;
        int measuredHeight;
        int paddingTop;
        int i19;
        int i20;
        int i21 = 8;
        int i22 = 5;
        if (this.d == 1) {
            int paddingLeft2 = getPaddingLeft();
            int i23 = i12 - i10;
            int paddingRight = i23 - getPaddingRight();
            int paddingRight2 = (i23 - paddingLeft2) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i24 = this.f2035e;
            int i25 = i24 & ShapeTypes.BORDER_CALLOUT_2;
            int i26 = 8388615 & i24;
            if (i25 != 16) {
                paddingTop = i25 != 80 ? getPaddingTop() : ((getPaddingTop() + i13) - i11) - this.f2036f;
            } else {
                paddingTop = getPaddingTop() + (((i13 - i11) - this.f2036f) / 2);
            }
            int i27 = 0;
            while (i27 < virtualChildCount) {
                View childAt = getChildAt(i27);
                if (childAt == null) {
                    paddingTop += 0;
                } else if (childAt.getVisibility() != i21) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    a aVar = (a) childAt.getLayoutParams();
                    int i28 = aVar.f2047b;
                    if (i28 < 0) {
                        i28 = i26;
                    }
                    WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
                    int absoluteGravity = Gravity.getAbsoluteGravity(i28, n4.n.d.d(this)) & 7;
                    if (absoluteGravity != 1) {
                        if (absoluteGravity != i22) {
                            i20 = ((ViewGroup.MarginLayoutParams) aVar).leftMargin + paddingLeft2;
                        } else {
                            i19 = paddingRight - measuredWidth;
                        }
                        if (i(i27)) {
                            paddingTop += this.f2043m;
                        }
                        int i29 = paddingTop + ((ViewGroup.MarginLayoutParams) aVar).topMargin;
                        int i30 = i29 + 0;
                        childAt.layout(i20, i30, measuredWidth + i20, measuredHeight2 + i30);
                        i27 += 0;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin + 0 + i29;
                    } else {
                        i19 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft2 + ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
                    }
                    i20 = i19 - ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                    if (i(i27)) {
                        paddingTop += this.f2043m;
                    }
                    int i210 = paddingTop + ((ViewGroup.MarginLayoutParams) aVar).topMargin;
                    int i31 = i210 + 0;
                    childAt.layout(i20, i31, measuredWidth + i20, measuredHeight2 + i31);
                    i27 += 0;
                    paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin + 0 + i210;
                }
                i27++;
                i21 = 8;
                i22 = 5;
            }
            return;
        }
        boolean zA = i1.a(this);
        int paddingTop2 = getPaddingTop();
        int i32 = i13 - i11;
        int paddingBottom = i32 - getPaddingBottom();
        int paddingBottom2 = (i32 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i33 = this.f2035e;
        int i34 = 8388615 & i33;
        int i35 = i33 & ShapeTypes.BORDER_CALLOUT_2;
        boolean z11 = this.f2032a;
        int[] iArr = this.f2039i;
        int[] iArr2 = this.f2040j;
        WeakHashMap<View, n4.s> weakHashMap2 = n4.n.f14736a;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i34, n4.n.d.d(this));
        if (absoluteGravity2 != 1) {
            paddingLeft = absoluteGravity2 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i12) - i10) - this.f2036f;
        } else {
            paddingLeft = getPaddingLeft() + (((i12 - i10) - this.f2036f) / 2);
        }
        if (zA) {
            i14 = virtualChildCount2 - 1;
            i15 = -1;
        } else {
            i14 = 0;
            i15 = 1;
        }
        int i36 = paddingLeft;
        int i37 = 0;
        while (i37 < virtualChildCount2) {
            int i38 = (i15 * i37) + i14;
            View childAt2 = getChildAt(i38);
            if (childAt2 == null) {
                i36 += 0;
            } else {
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight3 = childAt2.getMeasuredHeight();
                    a aVar2 = (a) childAt2.getLayoutParams();
                    if (z11) {
                        i16 = virtualChildCount2;
                        baseline = ((ViewGroup.MarginLayoutParams) aVar2).height != -1 ? childAt2.getBaseline() : -1;
                        i17 = aVar2.f2047b;
                        if (i17 < 0) {
                            i17 = i35;
                        }
                        i18 = i17 & ShapeTypes.BORDER_CALLOUT_2;
                        if (i18 != 16) {
                            measuredHeight = ((((paddingBottom2 - measuredHeight3) / 2) + paddingTop2) + ((ViewGroup.MarginLayoutParams) aVar2).topMargin) - ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin;
                        } else if (i18 != 48) {
                            measuredHeight = ((ViewGroup.MarginLayoutParams) aVar2).topMargin + paddingTop2;
                            if (baseline != -1) {
                                measuredHeight = (iArr[1] - baseline) + measuredHeight;
                            }
                        } else if (i18 != 80) {
                            measuredHeight = paddingTop2;
                        } else {
                            measuredHeight = (paddingBottom - measuredHeight3) - ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight -= iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                            }
                        }
                        if (i(i38)) {
                            i36 += this.f2042l;
                        }
                        int i39 = i36 + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin;
                        int i40 = i39 + 0;
                        childAt2.layout(i40, measuredHeight, measuredWidth2 + i40, measuredHeight3 + measuredHeight);
                        i36 = measuredWidth2 + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin + 0 + i39;
                        i37 += 0;
                    } else {
                        i16 = virtualChildCount2;
                    }
                    i17 = aVar2.f2047b;
                    if (i17 < 0) {
                        i17 = i35;
                    }
                    i18 = i17 & ShapeTypes.BORDER_CALLOUT_2;
                    if (i18 != 16) {
                        measuredHeight = ((((paddingBottom2 - measuredHeight3) / 2) + paddingTop2) + ((ViewGroup.MarginLayoutParams) aVar2).topMargin) - ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin;
                    } else if (i18 != 48) {
                        measuredHeight = ((ViewGroup.MarginLayoutParams) aVar2).topMargin + paddingTop2;
                        if (baseline != -1) {
                            measuredHeight = (iArr[1] - baseline) + measuredHeight;
                        }
                    } else if (i18 != 80) {
                        measuredHeight = paddingTop2;
                    } else {
                        measuredHeight = (paddingBottom - measuredHeight3) - ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin;
                        if (baseline != -1) {
                            measuredHeight -= iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                        }
                    }
                    if (i(i38)) {
                        i36 += this.f2042l;
                    }
                    int i310 = i36 + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin;
                    int i41 = i310 + 0;
                    childAt2.layout(i41, measuredHeight, measuredWidth2 + i41, measuredHeight3 + measuredHeight);
                    i36 = measuredWidth2 + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin + 0 + i310;
                    i37 += 0;
                }
                i37++;
                i14 = i14;
                virtualChildCount2 = i16;
                i35 = i35;
            }
            i16 = virtualChildCount2;
            i37++;
            i14 = i14;
            virtualChildCount2 = i16;
            i35 = i35;
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:147:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:153:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:214:0x048e  */
    /* JADX WARN: Code duplicated, block: B:215:0x0493  */
    /* JADX WARN: Code duplicated, block: B:218:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:219:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:222:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:223:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:225:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:231:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:240:0x0544  */
    /* JADX WARN: Code duplicated, block: B:246:0x0555  */
    /* JADX WARN: Code duplicated, block: B:249:0x055d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:250:0x055f  */
    /* JADX WARN: Code duplicated, block: B:252:0x0568  */
    /* JADX WARN: Code duplicated, block: B:254:0x056c  */
    /* JADX WARN: Code duplicated, block: B:281:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:283:0x0602  */
    /* JADX WARN: Code duplicated, block: B:284:0x0608  */
    /* JADX WARN: Code duplicated, block: B:286:0x0610  */
    /* JADX WARN: Code duplicated, block: B:287:0x0613  */
    /* JADX WARN: Code duplicated, block: B:289:0x061b  */
    /* JADX WARN: Code duplicated, block: B:290:0x0629  */
    /* JADX WARN: Code duplicated, block: B:314:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:316:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:319:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:321:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:365:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:367:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:371:0x0819  */
    /* JADX WARN: Code duplicated, block: B:380:0x082c  */
    /* JADX WARN: Code duplicated, block: B:383:0x085b  */
    /* JADX WARN: Code duplicated, block: B:386:0x0860  */
    /* JADX WARN: Code duplicated, block: B:389:0x0883  */
    /* JADX WARN: Code duplicated, block: B:391:0x088f  */
    /* JADX WARN: Code duplicated, block: B:393:0x089b  */
    /* JADX WARN: Code duplicated, block: B:395:0x08a7  */
    /* JADX WARN: Code duplicated, block: B:396:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:434:0x08bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        char c4;
        int iMax;
        int i12;
        float f10;
        int i13;
        int i14;
        int iCombineMeasuredStates;
        int i15;
        int i16;
        int i17;
        char c10;
        int i18;
        View childAt;
        int i19;
        int i20;
        int i21;
        int i22;
        int baseline;
        int iMakeMeasureSpec;
        View childAt2;
        a aVar;
        int i23;
        int i24;
        View childAt3;
        a aVar2;
        int i25;
        int i26;
        float f11;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        boolean z10;
        boolean z11;
        a aVar3;
        int measuredWidth;
        boolean z12;
        int i33;
        boolean z13;
        int i34;
        int measuredHeight;
        boolean z14;
        int baseline2;
        int i35;
        int i36;
        boolean z15;
        boolean z16;
        int measuredHeight2;
        int i37;
        a aVar4;
        boolean z17;
        int i38;
        boolean z18;
        int iCombineMeasuredStates2;
        int i39 = -2;
        int i40 = Integer.MIN_VALUE;
        int i41 = 8;
        float f12 = 0.0f;
        int i42 = 1073741824;
        int i43 = 0;
        if (this.d == 1) {
            this.f2036f = 0;
            int virtualChildCount = getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int i44 = this.f2033b;
            boolean z19 = this.f2038h;
            int i45 = 0;
            int iMax2 = 0;
            int i46 = 0;
            int iMax3 = 0;
            int iMax4 = 0;
            int i47 = 0;
            float f13 = 0.0f;
            boolean z20 = false;
            boolean z21 = true;
            boolean z22 = false;
            while (i45 < virtualChildCount) {
                View childAt4 = getChildAt(i45);
                if (childAt4 == null) {
                    this.f2036f += i43;
                } else {
                    if (childAt4.getVisibility() == i41) {
                        i45 += 0;
                    } else {
                        if (i(i45)) {
                            this.f2036f += this.f2043m;
                        }
                        a aVar5 = (a) childAt4.getLayoutParams();
                        float f14 = aVar5.f2046a;
                        f13 += f14;
                        if (mode2 == i42 && ((ViewGroup.MarginLayoutParams) aVar5).height == 0 && f14 > f12) {
                            int i48 = this.f2036f;
                            this.f2036f = Math.max(i48, ((ViewGroup.MarginLayoutParams) aVar5).topMargin + i48 + ((ViewGroup.MarginLayoutParams) aVar5).bottomMargin);
                            aVar4 = aVar5;
                            z17 = true;
                        } else {
                            if (((ViewGroup.MarginLayoutParams) aVar5).height != 0 || f14 <= f12) {
                                i37 = Integer.MIN_VALUE;
                            } else {
                                ((ViewGroup.MarginLayoutParams) aVar5).height = i39;
                                i37 = 0;
                            }
                            int i49 = f13 == f12 ? this.f2036f : 0;
                            aVar4 = aVar5;
                            measureChildWithMargins(childAt4, i10, 0, i11, i49);
                            if (i37 != i40) {
                                ((ViewGroup.MarginLayoutParams) aVar4).height = i37;
                            }
                            int measuredHeight3 = childAt4.getMeasuredHeight();
                            int i50 = this.f2036f;
                            this.f2036f = Math.max(i50, i50 + measuredHeight3 + ((ViewGroup.MarginLayoutParams) aVar4).topMargin + ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin + 0);
                            int i51 = iMax3;
                            if (z19) {
                                iMax3 = Math.max(measuredHeight3, i51);
                            }
                            z17 = z20;
                        }
                        if (i44 >= 0 && i44 == i45 + 1) {
                            this.f2034c = this.f2036f;
                        }
                        if (i45 < i44 && aVar4.f2046a > 0.0f) {
                            throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                        }
                        i38 = mode;
                        if (i38 == 1073741824 || ((ViewGroup.MarginLayoutParams) aVar4).width != -1) {
                            z18 = false;
                        } else {
                            z18 = true;
                            z22 = true;
                        }
                        int i52 = ((ViewGroup.MarginLayoutParams) aVar4).leftMargin + ((ViewGroup.MarginLayoutParams) aVar4).rightMargin;
                        int measuredWidth2 = childAt4.getMeasuredWidth() + i52;
                        int iMax5 = Math.max(i47, measuredWidth2);
                        iCombineMeasuredStates2 = View.combineMeasuredStates(i46, childAt4.getMeasuredState());
                        boolean z23 = z21 && ((ViewGroup.MarginLayoutParams) aVar4).width == -1;
                        if (aVar4.f2046a > 0.0f) {
                            if (!z18) {
                                i52 = measuredWidth2;
                            }
                            iMax4 = Math.max(iMax4, i52);
                        } else {
                            int i53 = iMax4;
                            if (!z18) {
                                i52 = measuredWidth2;
                            }
                            iMax2 = Math.max(iMax2, i52);
                            iMax4 = i53;
                        }
                        i45 += 0;
                        i47 = iMax5;
                        z20 = z17;
                        z21 = z23;
                    }
                    i45++;
                    mode = i38;
                    i44 = i44;
                    i46 = iCombineMeasuredStates2;
                    mode2 = mode2;
                    virtualChildCount = virtualChildCount;
                    i43 = 0;
                    i39 = -2;
                    i40 = Integer.MIN_VALUE;
                    i41 = 8;
                    f12 = 0.0f;
                    i42 = 1073741824;
                }
                i44 = i44;
                mode2 = mode2;
                i38 = mode;
                virtualChildCount = virtualChildCount;
                iCombineMeasuredStates2 = i46;
                i45++;
                mode = i38;
                i44 = i44;
                i46 = iCombineMeasuredStates2;
                mode2 = mode2;
                virtualChildCount = virtualChildCount;
                i43 = 0;
                i39 = -2;
                i40 = Integer.MIN_VALUE;
                i41 = 8;
                f12 = 0.0f;
                i42 = 1073741824;
            }
            int i54 = mode2;
            int i55 = mode;
            int i56 = virtualChildCount;
            int iMax6 = iMax2;
            int iCombineMeasuredStates3 = i46;
            int i57 = iMax3;
            int i58 = iMax4;
            int i59 = i47;
            if (this.f2036f > 0 && i(i56)) {
                this.f2036f += this.f2043m;
            }
            int i60 = i54;
            if (z19 && (i60 == Integer.MIN_VALUE || i60 == 0)) {
                int i61 = 0;
                this.f2036f = 0;
                int i62 = 0;
                while (i62 < i56) {
                    View childAt5 = getChildAt(i62);
                    if (childAt5 == null) {
                        this.f2036f += i61;
                    } else if (childAt5.getVisibility() == 8) {
                        i62 += 0;
                    } else {
                        a aVar6 = (a) childAt5.getLayoutParams();
                        int i63 = this.f2036f;
                        this.f2036f = Math.max(i63, i63 + i57 + ((ViewGroup.MarginLayoutParams) aVar6).topMargin + ((ViewGroup.MarginLayoutParams) aVar6).bottomMargin + 0);
                    }
                    i62++;
                    i61 = 0;
                }
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop() + this.f2036f;
            this.f2036f = paddingBottom;
            int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i11, 0);
            int i64 = (16777215 & iResolveSizeAndState) - this.f2036f;
            if (z20 || (i64 != 0 && f13 > 0.0f)) {
                float f15 = this.f2037g;
                if (f15 > 0.0f) {
                    f13 = f15;
                }
                this.f2036f = 0;
                int i65 = 0;
                while (i65 < i56) {
                    View childAt6 = getChildAt(i65);
                    if (childAt6.getVisibility() != 8) {
                        a aVar7 = (a) childAt6.getLayoutParams();
                        float f16 = aVar7.f2046a;
                        if (f16 > 0.0f) {
                            int i66 = (int) ((i64 * f16) / f13);
                            f13 -= f16;
                            int i67 = i64 - i66;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) aVar7).leftMargin + ((ViewGroup.MarginLayoutParams) aVar7).rightMargin, ((ViewGroup.MarginLayoutParams) aVar7).width);
                            if (((ViewGroup.MarginLayoutParams) aVar7).height != 0 || i60 != 1073741824) {
                                measuredHeight2 = childAt6.getMeasuredHeight() + i66;
                                if (measuredHeight2 < 0) {
                                    measuredHeight2 = 0;
                                }
                            } else if (i66 > 0) {
                                measuredHeight2 = i66;
                            } else {
                                measuredHeight2 = 0;
                            }
                            childAt6.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
                            iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, childAt6.getMeasuredState() & (-256));
                            i64 = i67;
                        }
                        int i68 = ((ViewGroup.MarginLayoutParams) aVar7).leftMargin + ((ViewGroup.MarginLayoutParams) aVar7).rightMargin;
                        int measuredWidth3 = childAt6.getMeasuredWidth() + i68;
                        int iMax7 = Math.max(i59, measuredWidth3);
                        if (i55 != 1073741824) {
                            i35 = iMax7;
                            i36 = -1;
                            z15 = ((ViewGroup.MarginLayoutParams) aVar7).width == -1;
                            if (!z15) {
                                i68 = measuredWidth3;
                            }
                            int iMax8 = Math.max(iMax6, i68);
                            if (z21 || ((ViewGroup.MarginLayoutParams) aVar7).width != i36) {
                                z16 = false;
                            } else {
                                z16 = true;
                            }
                            int i69 = this.f2036f;
                            this.f2036f = Math.max(i69, childAt6.getMeasuredHeight() + i69 + ((ViewGroup.MarginLayoutParams) aVar7).topMargin + ((ViewGroup.MarginLayoutParams) aVar7).bottomMargin + 0);
                            z21 = z16;
                            i59 = i35;
                            iMax6 = iMax8;
                        } else {
                            i35 = iMax7;
                            i36 = -1;
                        }
                        if (!z15) {
                            i68 = measuredWidth3;
                        }
                        int iMax9 = Math.max(iMax6, i68);
                        if (z21) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        int i610 = this.f2036f;
                        this.f2036f = Math.max(i610, childAt6.getMeasuredHeight() + i610 + ((ViewGroup.MarginLayoutParams) aVar7).topMargin + ((ViewGroup.MarginLayoutParams) aVar7).bottomMargin + 0);
                        z21 = z16;
                        i59 = i35;
                        iMax6 = iMax9;
                    }
                    i65++;
                    i60 = i60;
                }
                this.f2036f = getPaddingBottom() + getPaddingTop() + this.f2036f;
            } else {
                iMax6 = Math.max(iMax6, i58);
                if (z19 && i60 != 1073741824) {
                    for (int i70 = 0; i70 < i56; i70++) {
                        View childAt7 = getChildAt(i70);
                        if (childAt7 != null && childAt7.getVisibility() != 8 && ((a) childAt7.getLayoutParams()).f2046a > 0.0f) {
                            childAt7.measure(View.MeasureSpec.makeMeasureSpec(childAt7.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i57, 1073741824));
                        }
                    }
                }
            }
            int i71 = i59;
            if (z21 || i55 == 1073741824) {
                iMax6 = i71;
            }
            setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax6, getSuggestedMinimumWidth()), i10, iCombineMeasuredStates3), iResolveSizeAndState);
            if (z22) {
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
                for (int i72 = 0; i72 < i56; i72++) {
                    View childAt8 = getChildAt(i72);
                    if (childAt8.getVisibility() != 8) {
                        a aVar8 = (a) childAt8.getLayoutParams();
                        if (((ViewGroup.MarginLayoutParams) aVar8).width == -1) {
                            int i73 = ((ViewGroup.MarginLayoutParams) aVar8).height;
                            ((ViewGroup.MarginLayoutParams) aVar8).height = childAt8.getMeasuredHeight();
                            measureChildWithMargins(childAt8, iMakeMeasureSpec2, 0, i11, 0);
                            ((ViewGroup.MarginLayoutParams) aVar8).height = i73;
                        }
                    }
                }
                return;
            }
            return;
        }
        this.f2036f = 0;
        int virtualChildCount2 = getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i10);
        int mode4 = View.MeasureSpec.getMode(i11);
        if (this.f2039i == null || this.f2040j == null) {
            this.f2039i = new int[4];
            this.f2040j = new int[4];
        }
        int[] iArr = this.f2039i;
        int[] iArr2 = this.f2040j;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        boolean z24 = this.f2032a;
        boolean z25 = this.f2038h;
        boolean z26 = mode3 == 1073741824;
        int i74 = 0;
        float f17 = 0.0f;
        int iMax10 = 0;
        int i75 = 0;
        int iMax11 = 0;
        int iMax12 = 0;
        boolean z27 = true;
        boolean z28 = false;
        boolean z29 = false;
        int i76 = 0;
        while (i75 < virtualChildCount2) {
            View childAt9 = getChildAt(i75);
            if (childAt9 == null) {
                this.f2036f += 0;
                i25 = i74;
                i26 = iMax10;
            } else {
                i25 = i74;
                i26 = iMax10;
                if (childAt9.getVisibility() == 8) {
                    i75 += 0;
                } else {
                    if (i(i75)) {
                        this.f2036f += this.f2042l;
                    }
                    a aVar9 = (a) childAt9.getLayoutParams();
                    float f18 = aVar9.f2046a;
                    float f19 = f17 + f18;
                    if (mode3 == 1073741824 && ((ViewGroup.MarginLayoutParams) aVar9).width == 0 && f18 > 0.0f) {
                        if (z26) {
                            this.f2036f = ((ViewGroup.MarginLayoutParams) aVar9).leftMargin + ((ViewGroup.MarginLayoutParams) aVar9).rightMargin + this.f2036f;
                        } else {
                            int i77 = this.f2036f;
                            this.f2036f = Math.max(i77, ((ViewGroup.MarginLayoutParams) aVar9).leftMargin + i77 + ((ViewGroup.MarginLayoutParams) aVar9).rightMargin);
                        }
                        if (z24) {
                            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt9.measure(iMakeMeasureSpec3, iMakeMeasureSpec3);
                            aVar3 = aVar9;
                            i29 = i25;
                            i30 = i26;
                            i32 = i75;
                            z10 = z25;
                            z11 = z24;
                        } else {
                            aVar3 = aVar9;
                            i29 = i25;
                            i30 = i26;
                            i32 = i75;
                            i33 = 1073741824;
                            z10 = z25;
                            z11 = z24;
                            z12 = true;
                        }
                        if (mode4 == i33 && ((ViewGroup.MarginLayoutParams) aVar3).height == -1) {
                            z13 = true;
                            z29 = true;
                        } else {
                            z13 = false;
                        }
                        i34 = ((ViewGroup.MarginLayoutParams) aVar3).topMargin + ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin;
                        measuredHeight = childAt9.getMeasuredHeight() + i34;
                        int iCombineMeasuredStates4 = View.combineMeasuredStates(i29, childAt9.getMeasuredState());
                        if (!z11 && (baseline2 = childAt9.getBaseline()) != -1) {
                            int i78 = aVar3.f2047b;
                            if (i78 < 0) {
                                i78 = this.f2035e;
                            }
                            int i79 = (((i78 & ShapeTypes.BORDER_CALLOUT_2) >> 4) & (-2)) >> 1;
                            iArr[i79] = Math.max(iArr[i79], baseline2);
                            iArr2[i79] = Math.max(iArr2[i79], measuredHeight - baseline2);
                        }
                        int iMax13 = Math.max(i76, measuredHeight);
                        if (z27 || ((ViewGroup.MarginLayoutParams) aVar3).height != -1) {
                            z14 = false;
                        } else {
                            z14 = true;
                        }
                        if (aVar3.f2046a > 0.0f) {
                            if (z13) {
                                measuredHeight = i34;
                            }
                            iMax10 = Math.max(i30, measuredHeight);
                        } else {
                            int i80 = i30;
                            if (z13) {
                                measuredHeight = i34;
                            }
                            iMax12 = Math.max(iMax12, measuredHeight);
                            iMax10 = i80;
                        }
                        i76 = iMax13;
                        z27 = z14;
                        z28 = z12;
                        i74 = iCombineMeasuredStates4;
                        i75 = i32 + 0;
                        f17 = f19;
                    } else {
                        int i81 = i75;
                        if (((ViewGroup.MarginLayoutParams) aVar9).width == 0) {
                            f11 = 0.0f;
                            if (f18 > 0.0f) {
                                ((ViewGroup.MarginLayoutParams) aVar9).width = -2;
                                i27 = 0;
                            }
                            if (f19 == f11) {
                                i28 = this.f2036f;
                            } else {
                                i28 = 0;
                            }
                            i29 = i25;
                            i30 = i26;
                            i31 = i27;
                            i32 = i81;
                            z10 = z25;
                            z11 = z24;
                            measureChildWithMargins(childAt9, i10, i28, i11, 0);
                            if (i31 != Integer.MIN_VALUE) {
                                aVar3 = aVar9;
                                ((ViewGroup.MarginLayoutParams) aVar3).width = i31;
                            } else {
                                aVar3 = aVar9;
                            }
                            measuredWidth = childAt9.getMeasuredWidth();
                            if (z26) {
                                this.f2036f = ((ViewGroup.MarginLayoutParams) aVar3).leftMargin + measuredWidth + ((ViewGroup.MarginLayoutParams) aVar3).rightMargin + 0 + this.f2036f;
                            } else {
                                int i82 = this.f2036f;
                                this.f2036f = Math.max(i82, i82 + measuredWidth + ((ViewGroup.MarginLayoutParams) aVar3).leftMargin + ((ViewGroup.MarginLayoutParams) aVar3).rightMargin + 0);
                            }
                            if (z10) {
                                iMax11 = Math.max(measuredWidth, iMax11);
                            }
                        } else {
                            f11 = 0.0f;
                        }
                        i27 = Integer.MIN_VALUE;
                        if (f19 == f11) {
                            i28 = this.f2036f;
                        } else {
                            i28 = 0;
                        }
                        i29 = i25;
                        i30 = i26;
                        i31 = i27;
                        i32 = i81;
                        z10 = z25;
                        z11 = z24;
                        measureChildWithMargins(childAt9, i10, i28, i11, 0);
                        if (i31 != Integer.MIN_VALUE) {
                            aVar3 = aVar9;
                            ((ViewGroup.MarginLayoutParams) aVar3).width = i31;
                        } else {
                            aVar3 = aVar9;
                        }
                        measuredWidth = childAt9.getMeasuredWidth();
                        if (z26) {
                            this.f2036f = ((ViewGroup.MarginLayoutParams) aVar3).leftMargin + measuredWidth + ((ViewGroup.MarginLayoutParams) aVar3).rightMargin + 0 + this.f2036f;
                        } else {
                            int i83 = this.f2036f;
                            this.f2036f = Math.max(i83, i83 + measuredWidth + ((ViewGroup.MarginLayoutParams) aVar3).leftMargin + ((ViewGroup.MarginLayoutParams) aVar3).rightMargin + 0);
                        }
                        if (z10) {
                            iMax11 = Math.max(measuredWidth, iMax11);
                        }
                    }
                    z12 = z28;
                    i33 = 1073741824;
                    if (mode4 == i33) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    i34 = ((ViewGroup.MarginLayoutParams) aVar3).topMargin + ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin;
                    measuredHeight = childAt9.getMeasuredHeight() + i34;
                    int iCombineMeasuredStates5 = View.combineMeasuredStates(i29, childAt9.getMeasuredState());
                    if (!z11) {
                    }
                    int iMax14 = Math.max(i76, measuredHeight);
                    if (z27) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    if (aVar3.f2046a > 0.0f) {
                        if (z13) {
                            measuredHeight = i34;
                        }
                        iMax10 = Math.max(i30, measuredHeight);
                    } else {
                        int i84 = i30;
                        if (z13) {
                            measuredHeight = i34;
                        }
                        iMax12 = Math.max(iMax12, measuredHeight);
                        iMax10 = i84;
                    }
                    i76 = iMax14;
                    z27 = z14;
                    z28 = z12;
                    i74 = iCombineMeasuredStates5;
                    i75 = i32 + 0;
                    f17 = f19;
                }
                i75++;
                z25 = z10;
                z24 = z11;
            }
            z11 = z24;
            i74 = i25;
            iMax10 = i26;
            z10 = z25;
            i75++;
            z25 = z10;
            z24 = z11;
        }
        int i85 = iMax10;
        boolean z30 = z25;
        boolean z31 = z24;
        int i86 = i76;
        if (this.f2036f > 0 && i(virtualChildCount2)) {
            this.f2036f += this.f2042l;
        }
        int i87 = iArr[1];
        int i88 = i74;
        if (i87 == -1 && iArr[0] == -1 && iArr[2] == -1) {
            c4 = 3;
            if (iArr[3] == -1) {
                iMax = i86;
            }
            if (z30 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
                i23 = 0;
                this.f2036f = 0;
                i24 = 0;
                while (i24 < virtualChildCount2) {
                    childAt3 = getChildAt(i24);
                    if (childAt3 == null) {
                        this.f2036f += i23;
                    } else if (childAt3.getVisibility() == 8) {
                        i24 += 0;
                    } else {
                        aVar2 = (a) childAt3.getLayoutParams();
                        if (z26) {
                            this.f2036f = ((ViewGroup.MarginLayoutParams) aVar2).leftMargin + iMax11 + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin + 0 + this.f2036f;
                        } else {
                            int i89 = this.f2036f;
                            this.f2036f = Math.max(i89, i89 + iMax11 + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin + 0);
                        }
                    }
                    i24++;
                    i23 = 0;
                }
            }
            int paddingRight = getPaddingRight() + getPaddingLeft() + this.f2036f;
            this.f2036f = paddingRight;
            int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i10, 0);
            i12 = (16777215 & iResolveSizeAndState2) - this.f2036f;
            if (!z28 || (i12 != 0 && f17 > 0.0f)) {
                f10 = this.f2037g;
                if (f10 > 0.0f) {
                    f17 = f10;
                }
                iArr[3] = -1;
                iArr[2] = -1;
                iArr[1] = -1;
                iArr[0] = -1;
                iArr2[3] = -1;
                iArr2[2] = -1;
                iArr2[1] = -1;
                iArr2[0] = -1;
                this.f2036f = 0;
                i13 = i12;
                int iMax15 = -1;
                i14 = 0;
                float f20 = f17;
                iCombineMeasuredStates = i88;
                while (i14 < virtualChildCount2) {
                    childAt = getChildAt(i14);
                    if (childAt != null || childAt.getVisibility() == 8) {
                        i19 = i13;
                        i20 = mode4;
                    } else {
                        a aVar10 = (a) childAt.getLayoutParams();
                        float f21 = aVar10.f2046a;
                        if (f21 > 0.0f) {
                            int measuredWidth4 = (int) ((i13 * f21) / f20);
                            float f22 = f20 - f21;
                            int i90 = i13 - measuredWidth4;
                            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) aVar10).topMargin + ((ViewGroup.MarginLayoutParams) aVar10).bottomMargin, ((ViewGroup.MarginLayoutParams) aVar10).height);
                            if (((ViewGroup.MarginLayoutParams) aVar10).width != 0 || mode3 != 1073741824 ? (measuredWidth4 = measuredWidth4 + childAt.getMeasuredWidth()) < 0 : measuredWidth4 <= 0) {
                                measuredWidth4 = 0;
                            }
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, 1073741824), childMeasureSpec2);
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState() & (-16777216));
                            f20 = f22;
                            i21 = i90;
                        } else {
                            i21 = i13;
                        }
                        if (z26) {
                            this.f2036f = childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) aVar10).leftMargin + ((ViewGroup.MarginLayoutParams) aVar10).rightMargin + 0 + this.f2036f;
                        } else {
                            int i91 = this.f2036f;
                            this.f2036f = Math.max(i91, childAt.getMeasuredWidth() + i91 + ((ViewGroup.MarginLayoutParams) aVar10).leftMargin + ((ViewGroup.MarginLayoutParams) aVar10).rightMargin + 0);
                        }
                        i20 = mode4;
                        boolean z32 = i20 != 1073741824 && ((ViewGroup.MarginLayoutParams) aVar10).height == -1;
                        int i92 = i21;
                        int i93 = ((ViewGroup.MarginLayoutParams) aVar10).topMargin + ((ViewGroup.MarginLayoutParams) aVar10).bottomMargin;
                        int measuredHeight4 = childAt.getMeasuredHeight() + i93;
                        iMax15 = Math.max(iMax15, measuredHeight4);
                        if (!z32) {
                            i93 = measuredHeight4;
                        }
                        int iMax16 = Math.max(iMax12, i93);
                        if (z27) {
                            i22 = -1;
                            boolean z33 = ((ViewGroup.MarginLayoutParams) aVar10).height == -1;
                            if (!z31 && (baseline = childAt.getBaseline()) != i22) {
                                int i94 = aVar10.f2047b;
                                if (i94 < 0) {
                                    i94 = this.f2035e;
                                }
                                int i95 = (((i94 & ShapeTypes.BORDER_CALLOUT_2) >> 4) & (-2)) >> 1;
                                iArr[i95] = Math.max(iArr[i95], baseline);
                                iArr2[i95] = Math.max(iArr2[i95], measuredHeight4 - baseline);
                            }
                            iMax12 = iMax16;
                            z27 = z33;
                            i19 = i92;
                            iCombineMeasuredStates = iCombineMeasuredStates;
                            f20 = f20;
                        } else {
                            i22 = -1;
                        }
                        if (!z31) {
                        }
                        iMax12 = iMax16;
                        z27 = z33;
                        i19 = i92;
                        iCombineMeasuredStates = iCombineMeasuredStates;
                        f20 = f20;
                    }
                    i14++;
                    i13 = i19;
                    mode4 = i20;
                }
                i15 = i11;
                i16 = mode4;
                this.f2036f = getPaddingRight() + getPaddingLeft() + this.f2036f;
                i17 = iArr[1];
                if (i17 != -1 && iArr[0] == -1 && iArr[2] == -1) {
                    c10 = 3;
                    if (iArr[3] == -1) {
                        iMax = iMax15;
                    }
                    if (z27 || i16 == 1073741824) {
                        iMax12 = iMax;
                    }
                    setMeasuredDimension(iResolveSizeAndState2 | ((-16777216) & iCombineMeasuredStates), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax12, getSuggestedMinimumHeight()), i15, iCombineMeasuredStates << 16));
                    if (z29) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                        while (i18 < virtualChildCount2) {
                            childAt2 = getChildAt(i18);
                            if (childAt2.getVisibility() != 8) {
                                aVar = (a) childAt2.getLayoutParams();
                                if (((ViewGroup.MarginLayoutParams) aVar).height == -1) {
                                    int i96 = ((ViewGroup.MarginLayoutParams) aVar).width;
                                    ((ViewGroup.MarginLayoutParams) aVar).width = childAt2.getMeasuredWidth();
                                    measureChildWithMargins(childAt2, i10, 0, iMakeMeasureSpec, 0);
                                    ((ViewGroup.MarginLayoutParams) aVar).width = i96;
                                }
                            }
                            i18++;
                        }
                    }
                }
                c10 = 3;
                i18 = 0;
                iMax = Math.max(iMax15, Math.max(iArr2[c10], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c10], Math.max(iArr[0], Math.max(i17, iArr[2]))));
                if (z27) {
                    iMax12 = iMax;
                } else {
                    iMax12 = iMax;
                }
                setMeasuredDimension(iResolveSizeAndState2 | ((-16777216) & iCombineMeasuredStates), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax12, getSuggestedMinimumHeight()), i15, iCombineMeasuredStates << 16));
                if (z29) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                    while (i18 < virtualChildCount2) {
                        childAt2 = getChildAt(i18);
                        if (childAt2.getVisibility() != 8) {
                            aVar = (a) childAt2.getLayoutParams();
                            if (((ViewGroup.MarginLayoutParams) aVar).height == -1) {
                                int i97 = ((ViewGroup.MarginLayoutParams) aVar).width;
                                ((ViewGroup.MarginLayoutParams) aVar).width = childAt2.getMeasuredWidth();
                                measureChildWithMargins(childAt2, i10, 0, iMakeMeasureSpec, 0);
                                ((ViewGroup.MarginLayoutParams) aVar).width = i97;
                            }
                        }
                        i18++;
                    }
                }
            }
            int iMax17 = Math.max(iMax12, i85);
            if (z30 && mode3 != 1073741824) {
                for (int i98 = 0; i98 < virtualChildCount2; i98++) {
                    View childAt10 = getChildAt(i98);
                    if (childAt10 != null && childAt10.getVisibility() != 8 && ((a) childAt10.getLayoutParams()).f2046a > 0.0f) {
                        childAt10.measure(View.MeasureSpec.makeMeasureSpec(iMax11, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt10.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i15 = i11;
            iMax12 = iMax17;
            iCombineMeasuredStates = i88;
            i16 = mode4;
            i18 = 0;
            if (z27) {
                iMax12 = iMax;
            } else {
                iMax12 = iMax;
            }
            setMeasuredDimension(iResolveSizeAndState2 | ((-16777216) & iCombineMeasuredStates), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax12, getSuggestedMinimumHeight()), i15, iCombineMeasuredStates << 16));
            if (z29) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                while (i18 < virtualChildCount2) {
                    childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        aVar = (a) childAt2.getLayoutParams();
                        if (((ViewGroup.MarginLayoutParams) aVar).height == -1) {
                            int i99 = ((ViewGroup.MarginLayoutParams) aVar).width;
                            ((ViewGroup.MarginLayoutParams) aVar).width = childAt2.getMeasuredWidth();
                            measureChildWithMargins(childAt2, i10, 0, iMakeMeasureSpec, 0);
                            ((ViewGroup.MarginLayoutParams) aVar).width = i99;
                        }
                    }
                    i18++;
                }
            }
        }
        c4 = 3;
        iMax = Math.max(i86, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c4], Math.max(iArr[0], Math.max(i87, iArr[2]))));
        if (z30) {
            i23 = 0;
            this.f2036f = 0;
            i24 = 0;
            while (i24 < virtualChildCount2) {
                childAt3 = getChildAt(i24);
                if (childAt3 == null) {
                    this.f2036f += i23;
                } else if (childAt3.getVisibility() == 8) {
                    i24 += 0;
                } else {
                    aVar2 = (a) childAt3.getLayoutParams();
                    if (z26) {
                        this.f2036f = ((ViewGroup.MarginLayoutParams) aVar2).leftMargin + iMax11 + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin + 0 + this.f2036f;
                    } else {
                        int i810 = this.f2036f;
                        this.f2036f = Math.max(i810, i810 + iMax11 + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin + 0);
                    }
                }
                i24++;
                i23 = 0;
            }
        }
        int paddingRight2 = getPaddingRight() + getPaddingLeft() + this.f2036f;
        this.f2036f = paddingRight2;
        int iResolveSizeAndState3 = View.resolveSizeAndState(Math.max(paddingRight2, getSuggestedMinimumWidth()), i10, 0);
        i12 = (16777215 & iResolveSizeAndState3) - this.f2036f;
        if (z28) {
            f10 = this.f2037g;
            if (f10 > 0.0f) {
                f17 = f10;
            }
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            this.f2036f = 0;
            i13 = i12;
            int iMax18 = -1;
            i14 = 0;
            float f23 = f17;
            iCombineMeasuredStates = i88;
            while (i14 < virtualChildCount2) {
                childAt = getChildAt(i14);
                if (childAt != null) {
                    i19 = i13;
                    i20 = mode4;
                } else {
                    i19 = i13;
                    i20 = mode4;
                }
                i14++;
                i13 = i19;
                mode4 = i20;
            }
            i15 = i11;
            i16 = mode4;
            this.f2036f = getPaddingRight() + getPaddingLeft() + this.f2036f;
            i17 = iArr[1];
            if (i17 != -1) {
                c10 = 3;
            } else {
                c10 = 3;
            }
            i18 = 0;
            iMax = Math.max(iMax18, Math.max(iArr2[c10], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c10], Math.max(iArr[0], Math.max(i17, iArr[2]))));
        } else {
            f10 = this.f2037g;
            if (f10 > 0.0f) {
                f17 = f10;
            }
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            this.f2036f = 0;
            i13 = i12;
            int iMax19 = -1;
            i14 = 0;
            float f24 = f17;
            iCombineMeasuredStates = i88;
            while (i14 < virtualChildCount2) {
                childAt = getChildAt(i14);
                if (childAt != null) {
                    i19 = i13;
                    i20 = mode4;
                } else {
                    i19 = i13;
                    i20 = mode4;
                }
                i14++;
                i13 = i19;
                mode4 = i20;
            }
            i15 = i11;
            i16 = mode4;
            this.f2036f = getPaddingRight() + getPaddingLeft() + this.f2036f;
            i17 = iArr[1];
            if (i17 != -1) {
                c10 = 3;
            } else {
                c10 = 3;
            }
            i18 = 0;
            iMax = Math.max(iMax19, Math.max(iArr2[c10], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c10], Math.max(iArr[0], Math.max(i17, iArr[2]))));
        }
        if (z27) {
            iMax12 = iMax;
        } else {
            iMax12 = iMax;
        }
        setMeasuredDimension(iResolveSizeAndState3 | ((-16777216) & iCombineMeasuredStates), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax12, getSuggestedMinimumHeight()), i15, iCombineMeasuredStates << 16));
        if (z29) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
            while (i18 < virtualChildCount2) {
                childAt2 = getChildAt(i18);
                if (childAt2.getVisibility() != 8) {
                    aVar = (a) childAt2.getLayoutParams();
                    if (((ViewGroup.MarginLayoutParams) aVar).height == -1) {
                        int i910 = ((ViewGroup.MarginLayoutParams) aVar).width;
                        ((ViewGroup.MarginLayoutParams) aVar).width = childAt2.getMeasuredWidth();
                        measureChildWithMargins(childAt2, i10, 0, iMakeMeasureSpec, 0);
                        ((ViewGroup.MarginLayoutParams) aVar).width = i910;
                    }
                }
                i18++;
            }
        }
    }

    public void setBaselineAligned(boolean z10) {
        this.f2032a = z10;
    }

    public void setBaselineAlignedChildIndex(int i10) {
        if (i10 >= 0 && i10 < getChildCount()) {
            this.f2033b = i10;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f2041k) {
            return;
        }
        this.f2041k = drawable;
        if (drawable != null) {
            this.f2042l = drawable.getIntrinsicWidth();
            this.f2043m = drawable.getIntrinsicHeight();
        } else {
            this.f2042l = 0;
            this.f2043m = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i10) {
        this.f2045o = i10;
    }

    public void setGravity(int i10) {
        if (this.f2035e != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & ShapeTypes.BORDER_CALLOUT_2) == 0) {
                i10 |= 48;
            }
            this.f2035e = i10;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i10) {
        int i11 = i10 & 8388615;
        int i12 = this.f2035e;
        if ((8388615 & i12) != i11) {
            this.f2035e = i11 | ((-8388616) & i12);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z10) {
        this.f2038h = z10;
    }

    public void setOrientation(int i10) {
        if (this.d != i10) {
            this.d = i10;
            requestLayout();
        }
    }

    public void setShowDividers(int i10) {
        if (i10 != this.f2044n) {
            requestLayout();
        }
        this.f2044n = i10;
    }

    public void setVerticalGravity(int i10) {
        int i11 = i10 & ShapeTypes.BORDER_CALLOUT_2;
        int i12 = this.f2035e;
        if ((i12 & ShapeTypes.BORDER_CALLOUT_2) != i11) {
            this.f2035e = i11 | (i12 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f10) {
        this.f2037g = Math.max(0.0f, f10);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
