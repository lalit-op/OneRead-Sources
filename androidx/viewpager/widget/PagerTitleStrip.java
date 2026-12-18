package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.SingleLineTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Locale;
import p4.g;

/* JADX INFO: loaded from: classes.dex */
@ViewPager.e
public class PagerTitleStrip extends ViewGroup {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f4253o = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f4254p = {R.attr.textAllCaps};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewPager f4255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f4256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f4257c;
    public final TextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4262i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4263j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f4264k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WeakReference<m5.a> f4265l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4266m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4267n;

    public class a extends DataSetObserver implements ViewPager.j, ViewPager.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4268a;

        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void a(int i10) {
            this.f4268a = i10;
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void b(ViewPager viewPager, m5.a aVar, m5.a aVar2) {
            PagerTitleStrip.this.a(aVar, aVar2);
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void c(int i10) {
            if (this.f4268a == 0) {
                PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
                pagerTitleStrip.b(pagerTitleStrip.f4255a.getCurrentItem(), pagerTitleStrip.f4255a.getAdapter());
                float f10 = pagerTitleStrip.f4259f;
                if (f10 < 0.0f) {
                    f10 = 0.0f;
                }
                pagerTitleStrip.c(f10, pagerTitleStrip.f4255a.getCurrentItem(), true);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void d(int i10, float f10) {
            if (f10 > 0.5f) {
                i10++;
            }
            PagerTitleStrip.this.c(f10, i10, false);
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
            pagerTitleStrip.b(pagerTitleStrip.f4255a.getCurrentItem(), pagerTitleStrip.f4255a.getAdapter());
            float f10 = pagerTitleStrip.f4259f;
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            pagerTitleStrip.c(f10, pagerTitleStrip.f4255a.getCurrentItem(), true);
        }
    }

    public static class b extends SingleLineTransformationMethod {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Locale f4270a;

        public b(Context context) {
            this.f4270a = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public final CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.f4270a);
            }
            return null;
        }
    }

    public PagerTitleStrip(Context context) {
        this(context, null);
    }

    public PagerTitleStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4258e = -1;
        this.f4259f = -1.0f;
        this.f4264k = new a();
        TextView textView = new TextView(context);
        this.f4256b = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.f4257c = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.d = textView3;
        addView(textView3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f4253o);
        boolean z10 = false;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            g.e(textView, resourceId);
            g.e(textView2, resourceId);
            g.e(textView3, resourceId);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            float f10 = dimensionPixelSize;
            textView.setTextSize(0, f10);
            textView2.setTextSize(0, f10);
            textView3.setTextSize(0, f10);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            int color = typedArrayObtainStyledAttributes.getColor(2, 0);
            textView.setTextColor(color);
            textView2.setTextColor(color);
            textView3.setTextColor(color);
        }
        this.f4261h = typedArrayObtainStyledAttributes.getInteger(3, 80);
        typedArrayObtainStyledAttributes.recycle();
        this.f4267n = textView2.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, f4254p);
            z10 = typedArrayObtainStyledAttributes2.getBoolean(0, false);
            typedArrayObtainStyledAttributes2.recycle();
        }
        if (z10) {
            setSingleLineAllCaps(textView);
            setSingleLineAllCaps(textView2);
            setSingleLineAllCaps(textView3);
        } else {
            textView.setSingleLine();
            textView2.setSingleLine();
            textView3.setSingleLine();
        }
        this.f4260g = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }

    private static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new b(textView.getContext()));
    }

    public final void a(m5.a aVar, m5.a aVar2) {
        a aVar3 = this.f4264k;
        if (aVar != null) {
            aVar.f14368a.unregisterObserver(aVar3);
            this.f4265l = null;
        }
        if (aVar2 != null) {
            aVar2.f14368a.registerObserver(aVar3);
            this.f4265l = new WeakReference<>(aVar2);
        }
        ViewPager viewPager = this.f4255a;
        if (viewPager != null) {
            this.f4258e = -1;
            this.f4259f = -1.0f;
            b(viewPager.getCurrentItem(), aVar2);
            requestLayout();
        }
    }

    public final void b(int i10, m5.a aVar) {
        if (aVar != null) {
            aVar.a();
        }
        this.f4262i = true;
        TextView textView = this.f4256b;
        textView.setText((CharSequence) null);
        TextView textView2 = this.f4257c;
        textView2.setText((CharSequence) null);
        int i11 = i10 + 1;
        TextView textView3 = this.d;
        textView3.setText((CharSequence) null);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        textView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        textView2.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        textView3.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f4258e = i10;
        if (!this.f4263j) {
            c(this.f4259f, i10, false);
        }
        this.f4262i = false;
    }

    public void c(float f10, int i10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int i14;
        if (i10 != this.f4258e) {
            b(i10, this.f4255a.getAdapter());
        } else if (!z10 && f10 == this.f4259f) {
            return;
        }
        this.f4263j = true;
        TextView textView = this.f4256b;
        int measuredWidth = textView.getMeasuredWidth();
        TextView textView2 = this.f4257c;
        int measuredWidth2 = textView2.getMeasuredWidth();
        TextView textView3 = this.d;
        int measuredWidth3 = textView3.getMeasuredWidth();
        int i15 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i16 = paddingRight + i15;
        int i17 = (width - (paddingLeft + i15)) - i16;
        float f11 = f10 + 0.5f;
        if (f11 > 1.0f) {
            f11 -= 1.0f;
        }
        int i18 = ((width - i16) - ((int) (i17 * f11))) - i15;
        int i19 = measuredWidth2 + i18;
        int baseline = textView.getBaseline();
        int baseline2 = textView2.getBaseline();
        int baseline3 = textView3.getBaseline();
        int iMax = Math.max(Math.max(baseline, baseline2), baseline3);
        int i20 = iMax - baseline;
        int i21 = iMax - baseline2;
        int i22 = iMax - baseline3;
        int iMax2 = Math.max(Math.max(textView.getMeasuredHeight() + i20, textView2.getMeasuredHeight() + i21), textView3.getMeasuredHeight() + i22);
        int i23 = this.f4261h & ShapeTypes.BORDER_CALLOUT_2;
        if (i23 != 16) {
            if (i23 != 80) {
                i12 = i20 + paddingTop;
                i13 = i21 + paddingTop;
                i14 = paddingTop + i22;
            } else {
                i11 = (height - paddingBottom) - iMax2;
            }
            textView2.layout(i18, i13, i19, textView2.getMeasuredHeight() + i13);
            int iMin = Math.min(paddingLeft, (i18 - this.f4260g) - measuredWidth);
            textView.layout(iMin, i12, measuredWidth + iMin, textView.getMeasuredHeight() + i12);
            int iMax3 = Math.max((width - paddingRight) - measuredWidth3, i19 + this.f4260g);
            textView3.layout(iMax3, i14, iMax3 + measuredWidth3, textView3.getMeasuredHeight() + i14);
            this.f4259f = f10;
            this.f4263j = false;
        }
        i11 = (((height - paddingTop) - paddingBottom) - iMax2) / 2;
        i12 = i20 + i11;
        i13 = i21 + i11;
        i14 = i11 + i22;
        textView2.layout(i18, i13, i19, textView2.getMeasuredHeight() + i13);
        int iMin2 = Math.min(paddingLeft, (i18 - this.f4260g) - measuredWidth);
        textView.layout(iMin2, i12, measuredWidth + iMin2, textView.getMeasuredHeight() + i12);
        int iMax4 = Math.max((width - paddingRight) - measuredWidth3, i19 + this.f4260g);
        textView3.layout(iMax4, i14, iMax4 + measuredWidth3, textView3.getMeasuredHeight() + i14);
        this.f4259f = f10;
        this.f4263j = false;
    }

    public int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.f4260g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
        }
        ViewPager viewPager = (ViewPager) parent;
        m5.a adapter = viewPager.getAdapter();
        a aVar = this.f4264k;
        viewPager.c0 = aVar;
        if (viewPager.f4279d0 == null) {
            viewPager.f4279d0 = new ArrayList();
        }
        viewPager.f4279d0.add(aVar);
        this.f4255a = viewPager;
        WeakReference<m5.a> weakReference = this.f4265l;
        a(weakReference != null ? weakReference.get() : null, adapter);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f4255a;
        if (viewPager != null) {
            a(viewPager.getAdapter(), null);
            ViewPager viewPager2 = this.f4255a;
            ViewPager.j jVar = viewPager2.c0;
            viewPager2.c0 = null;
            ArrayList arrayList = viewPager2.f4279d0;
            if (arrayList != null) {
                arrayList.remove(this.f4264k);
            }
            this.f4255a = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (this.f4255a != null) {
            float f10 = this.f4259f;
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            c(f10, this.f4258e, true);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int iMax;
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            throw new IllegalStateException("Must measure with an exact width");
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, paddingBottom, -2);
        int size = View.MeasureSpec.getSize(i10);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i10, (int) (size * 0.2f), -2);
        this.f4256b.measure(childMeasureSpec2, childMeasureSpec);
        TextView textView = this.f4257c;
        textView.measure(childMeasureSpec2, childMeasureSpec);
        this.d.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i11) == 1073741824) {
            iMax = View.MeasureSpec.getSize(i11);
        } else {
            iMax = Math.max(getMinHeight(), textView.getMeasuredHeight() + paddingBottom);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(iMax, i11, textView.getMeasuredState() << 16));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f4262i) {
            return;
        }
        super.requestLayout();
    }

    public void setGravity(int i10) {
        this.f4261h = i10;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f10) {
        int i10 = ((int) (f10 * 255.0f)) & FunctionEval.FunctionID.EXTERNAL_FUNC;
        this.f4266m = i10;
        int i11 = (i10 << 24) | (this.f4267n & 16777215);
        this.f4256b.setTextColor(i11);
        this.d.setTextColor(i11);
    }

    public void setTextColor(int i10) {
        this.f4267n = i10;
        this.f4257c.setTextColor(i10);
        int i11 = (this.f4266m << 24) | (this.f4267n & 16777215);
        this.f4256b.setTextColor(i11);
        this.d.setTextColor(i11);
    }

    public void setTextSpacing(int i10) {
        this.f4260g = i10;
        requestLayout();
    }
}
