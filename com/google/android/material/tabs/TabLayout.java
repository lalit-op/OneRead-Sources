package com.google.android.material.tabs;

import a.m;
import alldocumentreader.office.viewer.filereader.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.e1;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import n4.l;
import n4.n;
import n4.s;
import qc.k;

/* JADX INFO: loaded from: classes2.dex */
@ViewPager.e
public class TabLayout extends HorizontalScrollView {
    public static final m4.f O = new m4.f(16);
    public boolean A;
    public boolean B;
    public boolean C;
    public c D;
    public final ArrayList<c> E;
    public i F;
    public ValueAnimator G;
    public ViewPager H;
    public m5.a I;
    public e J;
    public h K;
    public b L;
    public boolean M;
    public final m4.e N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<g> f7961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f7962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f7963c;
    public final f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f7968i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f7969j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f7970k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f7971l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f7972m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final PorterDuff.Mode f7973n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f7974o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f7975p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f7976q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7977r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f7978s;
    public final int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f7979u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f7980v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f7981w;
    public final int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f7982y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f7983z;

    public final class TabView extends LinearLayout {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final /* synthetic */ int f7984l = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g f7985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public TextView f7986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ImageView f7987c;
        public View d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public dc.a f7988e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public View f7989f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public TextView f7990g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ImageView f7991h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Drawable f7992i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f7993j;

        public TabView(Context context) {
            super(context);
            this.f7993j = 2;
            g(context);
            int i10 = TabLayout.this.f7964e;
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.d.k(this, i10, TabLayout.this.f7965f, TabLayout.this.f7966g, TabLayout.this.f7967h);
            setGravity(17);
            setOrientation(!TabLayout.this.A ? 1 : 0);
            setClickable(true);
            n.n(this, Build.VERSION.SDK_INT >= 24 ? new l(PointerIcon.getSystemIcon(getContext(), 1002)) : new l(null));
        }

        private dc.a getBadge() {
            return this.f7988e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getContentWidth() {
            View[] viewArr = {this.f7986b, this.f7987c, this.f7989f};
            int iMax = 0;
            int iMin = 0;
            boolean z10 = false;
            for (int i10 = 0; i10 < 3; i10++) {
                View view = viewArr[i10];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z10 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z10 ? Math.max(iMax, view.getRight()) : view.getRight();
                    z10 = true;
                }
            }
            return iMax - iMin;
        }

        private dc.a getOrCreateBadge() {
            int iMax;
            if (this.f7988e == null) {
                Context context = getContext();
                dc.a aVar = new dc.a(context);
                TypedArray typedArrayD = qc.i.d(context, null, a0.a.f48e, R.attr.badgeStyle, R.style.Widget_MaterialComponents_Badge, new int[0]);
                aVar.g(typedArrayD.getInt(4, 4));
                boolean zHasValue = typedArrayD.hasValue(5);
                qc.g gVar = aVar.f10369c;
                dc.a.C0101a c0101a = aVar.f10373h;
                if (zHasValue && c0101a.d != (iMax = Math.max(0, typedArrayD.getInt(5, 0)))) {
                    c0101a.d = iMax;
                    gVar.d = true;
                    aVar.h();
                    aVar.invalidateSelf();
                }
                int defaultColor = sc.c.a(context, typedArrayD, 0).getDefaultColor();
                c0101a.f10382a = defaultColor;
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(defaultColor);
                vc.g gVar2 = aVar.f10368b;
                if (gVar2.f17187a.f17210c != colorStateListValueOf) {
                    gVar2.l(colorStateListValueOf);
                    aVar.invalidateSelf();
                }
                if (typedArrayD.hasValue(2)) {
                    int defaultColor2 = sc.c.a(context, typedArrayD, 2).getDefaultColor();
                    c0101a.f10383b = defaultColor2;
                    if (gVar.f15572a.getColor() != defaultColor2) {
                        gVar.f15572a.setColor(defaultColor2);
                        aVar.invalidateSelf();
                    }
                }
                aVar.f(typedArrayD.getInt(1, 8388661));
                c0101a.f10390j = typedArrayD.getDimensionPixelOffset(3, 0);
                aVar.h();
                c0101a.f10391k = typedArrayD.getDimensionPixelOffset(6, 0);
                aVar.h();
                typedArrayD.recycle();
                this.f7988e = aVar;
            }
            d();
            dc.a aVar2 = this.f7988e;
            if (aVar2 != null) {
                return aVar2;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        public final void b(View view) {
            if ((this.f7988e != null) && view != null) {
                setClipChildren(false);
                setClipToPadding(false);
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    viewGroup.setClipChildren(false);
                    viewGroup.setClipToPadding(false);
                }
                dc.a aVar = this.f7988e;
                Rect rect = new Rect();
                view.getDrawingRect(rect);
                aVar.setBounds(rect);
                aVar.f10380o = new WeakReference<>(view);
                aVar.f10381p = new WeakReference<>(null);
                aVar.h();
                aVar.invalidateSelf();
                view.getOverlay().add(aVar);
                this.d = view;
            }
        }

        public final void c() {
            if (this.f7988e != null) {
                setClipChildren(true);
                setClipToPadding(true);
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    viewGroup.setClipChildren(true);
                    viewGroup.setClipToPadding(true);
                }
                View view = this.d;
                if (view != null) {
                    dc.a aVar = this.f7988e;
                    if (aVar != null) {
                        view.getOverlay().remove(aVar);
                    }
                    this.d = null;
                }
            }
        }

        public final void d() {
            g gVar;
            View view;
            g gVar2;
            if (this.f7988e != null) {
                if (this.f7989f == null) {
                    View view2 = this.f7987c;
                    if (view2 != null && (gVar2 = this.f7985a) != null && gVar2.f8010a != null) {
                        if (this.d != view2) {
                            c();
                            view = this.f7987c;
                            b(view);
                            return;
                        }
                        e(view2);
                        return;
                    }
                    view2 = this.f7986b;
                    if (view2 != null && (gVar = this.f7985a) != null && gVar.f8014f == 1) {
                        if (this.d != view2) {
                            c();
                            view = this.f7986b;
                            b(view);
                            return;
                        }
                        e(view2);
                        return;
                    }
                }
                c();
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f7992i;
            boolean state = false;
            if (drawable != null && drawable.isStateful()) {
                state = false | this.f7992i.setState(drawableState);
            }
            if (state) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        public final void e(View view) {
            dc.a aVar = this.f7988e;
            if ((aVar != null) && view == this.d) {
                Rect rect = new Rect();
                view.getDrawingRect(rect);
                aVar.setBounds(rect);
                aVar.f10380o = new WeakReference<>(view);
                aVar.f10381p = new WeakReference<>(null);
                aVar.h();
                aVar.invalidateSelf();
            }
        }

        public final void f() {
            Drawable drawable;
            g gVar = this.f7985a;
            Drawable drawableMutate = null;
            View view = gVar != null ? gVar.f8013e : null;
            if (view != null) {
                ViewParent parent = view.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(view);
                    }
                    addView(view);
                }
                this.f7989f = view;
                TextView textView = this.f7986b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f7987c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f7987c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) view.findViewById(android.R.id.text1);
                this.f7990g = textView2;
                if (textView2 != null) {
                    this.f7993j = textView2.getMaxLines();
                }
                this.f7991h = (ImageView) view.findViewById(android.R.id.icon);
            } else {
                View view2 = this.f7989f;
                if (view2 != null) {
                    removeView(view2);
                    this.f7989f = null;
                }
                this.f7990g = null;
                this.f7991h = null;
            }
            boolean z10 = false;
            if (this.f7989f == null) {
                if (this.f7987c == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_icon, (ViewGroup) this, false);
                    this.f7987c = imageView2;
                    addView(imageView2, 0);
                }
                if (gVar != null && (drawable = gVar.f8010a) != null) {
                    drawableMutate = h4.a.g(drawable).mutate();
                }
                TabLayout tabLayout = TabLayout.this;
                if (drawableMutate != null) {
                    drawableMutate.setTintList(tabLayout.f7970k);
                    PorterDuff.Mode mode = tabLayout.f7973n;
                    if (mode != null) {
                        drawableMutate.setTintMode(mode);
                    }
                }
                if (this.f7986b == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_text, (ViewGroup) this, false);
                    this.f7986b = textView3;
                    addView(textView3);
                    this.f7993j = this.f7986b.getMaxLines();
                }
                p4.g.e(this.f7986b, tabLayout.f7968i);
                ColorStateList colorStateList = tabLayout.f7969j;
                if (colorStateList != null) {
                    this.f7986b.setTextColor(colorStateList);
                }
                h(this.f7986b, this.f7987c);
                d();
                ImageView imageView3 = this.f7987c;
                if (imageView3 != null) {
                    imageView3.addOnLayoutChangeListener(new com.google.android.material.tabs.c(this, imageView3));
                }
                TextView textView4 = this.f7986b;
                if (textView4 != null) {
                    textView4.addOnLayoutChangeListener(new com.google.android.material.tabs.c(this, textView4));
                }
            } else {
                TextView textView5 = this.f7990g;
                if (textView5 != null || this.f7991h != null) {
                    h(textView5, this.f7991h);
                }
            }
            if (gVar != null && !TextUtils.isEmpty(gVar.f8012c)) {
                setContentDescription(gVar.f8012c);
            }
            if (gVar != null) {
                TabLayout tabLayout2 = gVar.f8015g;
                if (tabLayout2 == null) {
                    throw new IllegalArgumentException("Tab not attached to a TabLayout");
                }
                if (tabLayout2.getSelectedTabPosition() == gVar.d) {
                    z10 = true;
                }
            }
            setSelected(z10);
        }

        public final void g(Context context) {
            TabLayout tabLayout = TabLayout.this;
            int i10 = tabLayout.f7976q;
            if (i10 != 0) {
                Drawable drawableC = s0.a.c(context, i10);
                this.f7992i = drawableC;
                if (drawableC != null && drawableC.isStateful()) {
                    this.f7992i.setState(getDrawableState());
                }
            } else {
                this.f7992i = null;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            Drawable rippleDrawable = gradientDrawable;
            if (tabLayout.f7971l != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList colorStateListA = tc.a.a(tabLayout.f7971l);
                boolean z10 = tabLayout.C;
                GradientDrawable gradientDrawable3 = gradientDrawable;
                if (z10) {
                    gradientDrawable3 = null;
                }
                rippleDrawable = new RippleDrawable(colorStateListA, gradientDrawable3, z10 ? null : gradientDrawable2);
            }
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.q(this, rippleDrawable);
            tabLayout.invalidate();
        }

        public g getTab() {
            return this.f7985a;
        }

        public final void h(TextView textView, ImageView imageView) {
            Drawable drawable;
            g gVar = this.f7985a;
            Drawable drawableMutate = (gVar == null || (drawable = gVar.f8010a) == null) ? null : h4.a.g(drawable).mutate();
            g gVar2 = this.f7985a;
            CharSequence charSequence = gVar2 != null ? gVar2.f8011b : null;
            if (imageView != null) {
                if (drawableMutate != null) {
                    imageView.setImageDrawable(drawableMutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean z10 = !TextUtils.isEmpty(charSequence);
            if (textView != null) {
                if (z10) {
                    textView.setText(charSequence);
                    if (this.f7985a.f8014f == 1) {
                        textView.setVisibility(0);
                    } else {
                        textView.setVisibility(8);
                    }
                    setVisibility(0);
                } else {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                }
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iB = (z10 && imageView.getVisibility() == 0) ? (int) k.b(getContext(), 8) : 0;
                if (TabLayout.this.A) {
                    if (iB != marginLayoutParams.getMarginEnd()) {
                        marginLayoutParams.setMarginEnd(iB);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iB != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iB;
                    marginLayoutParams.setMarginEnd(0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            g gVar3 = this.f7985a;
            e1.a(this, z10 ? null : gVar3 != null ? gVar3.f8012c : null);
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            dc.a aVar = this.f7988e;
            if (aVar != null && aVar.isVisible()) {
                accessibilityNodeInfo.setContentDescription(((Object) getContentDescription()) + ", " + ((Object) this.f7988e.c()));
            }
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) o4.b.c.a(0, 1, this.f7985a.d, 1, isSelected()).f14986a);
            if (isSelected()) {
                accessibilityNodeInfo.setClickable(false);
                accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) o4.b.a.f14973g.f14982a);
            }
            accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", "Tab");
        }

        /* JADX WARN: Code duplicated, block: B:31:0x008e  */
        @Override // android.widget.LinearLayout, android.view.View
        public final void onMeasure(int i10, int i11) {
            int size = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            TabLayout tabLayout = TabLayout.this;
            int tabMaxWidth = tabLayout.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i10 = View.MeasureSpec.makeMeasureSpec(tabLayout.f7977r, Integer.MIN_VALUE);
            }
            super.onMeasure(i10, i11);
            if (this.f7986b != null) {
                float f10 = tabLayout.f7974o;
                int i12 = this.f7993j;
                ImageView imageView = this.f7987c;
                boolean z10 = true;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f7986b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f10 = tabLayout.f7975p;
                    }
                } else {
                    i12 = 1;
                }
                float textSize = this.f7986b.getTextSize();
                int lineCount = this.f7986b.getLineCount();
                int maxLines = this.f7986b.getMaxLines();
                if (f10 != textSize || (maxLines >= 0 && i12 != maxLines)) {
                    if (tabLayout.f7983z == 1 && f10 > textSize && lineCount == 1) {
                        Layout layout = this.f7986b.getLayout();
                        if (layout != null) {
                            if ((f10 / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                                z10 = false;
                            }
                        } else {
                            z10 = false;
                        }
                    }
                    if (z10) {
                        this.f7986b.setTextSize(0, f10);
                        this.f7986b.setMaxLines(i12);
                        super.onMeasure(i10, i11);
                    }
                }
            }
        }

        @Override // android.view.View
        public final boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.f7985a == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            g gVar = this.f7985a;
            TabLayout tabLayout = gVar.f8015g;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.l(gVar, true);
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z10) {
            if (isSelected() != z10) {
            }
            super.setSelected(z10);
            TextView textView = this.f7986b;
            if (textView != null) {
                textView.setSelected(z10);
            }
            ImageView imageView = this.f7987c;
            if (imageView != null) {
                imageView.setSelected(z10);
            }
            View view = this.f7989f;
            if (view != null) {
                view.setSelected(z10);
            }
        }

        public void setTab(g gVar) {
            if (gVar != this.f7985a) {
                this.f7985a = gVar;
                f();
            }
        }
    }

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    public class b implements ViewPager.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f7996a;

        public b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void b(ViewPager viewPager, m5.a aVar, m5.a aVar2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.H == viewPager) {
                tabLayout.m(aVar2, this.f7996a);
            }
        }
    }

    @Deprecated
    public interface c<T extends g> {
        void a();

        void b(T t);

        void c();
    }

    public interface d extends c<g> {
    }

    public class e extends DataSetObserver {
        public e() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            TabLayout.this.j();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            TabLayout.this.j();
        }
    }

    public class f extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Paint f8000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final GradientDrawable f8001c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f8002e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f8003f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f8004g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f8005h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public ValueAnimator f8006i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f8007j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f8008k;

        public f(Context context) {
            super(context);
            this.d = -1;
            this.f8003f = -1;
            this.f8004g = -1;
            this.f8005h = -1;
            this.f8007j = -1;
            this.f8008k = -1;
            setWillNotDraw(false);
            this.f8000b = new Paint();
            this.f8001c = new GradientDrawable();
        }

        public final void a(TabView tabView, RectF rectF) {
            int contentWidth = tabView.getContentWidth();
            int iB = (int) k.b(getContext(), 24);
            if (contentWidth < iB) {
                contentWidth = iB;
            }
            int right = (tabView.getRight() + tabView.getLeft()) / 2;
            int i10 = contentWidth / 2;
            rectF.set(right - i10, 0.0f, right + i10, 0.0f);
        }

        public final void b() {
            int i10;
            View childAt = getChildAt(this.d);
            int i11 = -1;
            if (childAt == null || childAt.getWidth() <= 0) {
                i10 = -1;
            } else {
                int left = childAt.getLeft();
                int right = childAt.getRight();
                TabLayout tabLayout = TabLayout.this;
                boolean z10 = tabLayout.B;
                RectF rectF = tabLayout.f7963c;
                if (!z10 && (childAt instanceof TabView)) {
                    a((TabView) childAt, rectF);
                    left = (int) rectF.left;
                    right = (int) rectF.right;
                }
                if (this.f8002e <= 0.0f || this.d >= getChildCount() - 1) {
                    i11 = left;
                    i10 = right;
                } else {
                    View childAt2 = getChildAt(this.d + 1);
                    int left2 = childAt2.getLeft();
                    int right2 = childAt2.getRight();
                    if (!tabLayout.B && (childAt2 instanceof TabView)) {
                        a((TabView) childAt2, rectF);
                        left2 = (int) rectF.left;
                        right2 = (int) rectF.right;
                    }
                    float f10 = this.f8002e;
                    float f11 = 1.0f - f10;
                    i11 = (int) ((left * f11) + (left2 * f10));
                    i10 = (int) ((f11 * right) + (right2 * f10));
                }
            }
            if (i11 == this.f8004g && i10 == this.f8005h) {
                return;
            }
            this.f8004g = i11;
            this.f8005h = i10;
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.k(this);
        }

        public final void c(int i10, int i11, boolean z10) {
            View childAt = getChildAt(i10);
            if (childAt == null) {
                b();
                return;
            }
            int left = childAt.getLeft();
            int right = childAt.getRight();
            TabLayout tabLayout = TabLayout.this;
            if (!tabLayout.B && (childAt instanceof TabView)) {
                RectF rectF = tabLayout.f7963c;
                a((TabView) childAt, rectF);
                int i12 = (int) rectF.left;
                right = (int) rectF.right;
                left = i12;
            }
            int i13 = this.f8004g;
            int i14 = this.f8005h;
            if (i13 == left && i14 == right) {
                return;
            }
            if (z10) {
                this.f8007j = i13;
                this.f8008k = i14;
            }
            com.google.android.material.tabs.a aVar = new com.google.android.material.tabs.a(this, left, right);
            if (!z10) {
                this.f8006i.removeAllUpdateListeners();
                this.f8006i.addUpdateListener(aVar);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f8006i = valueAnimator;
            valueAnimator.setInterpolator(bc.a.f4760b);
            valueAnimator.setDuration(i11);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(aVar);
            valueAnimator.addListener(new com.google.android.material.tabs.b(this, i10));
            valueAnimator.start();
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0045  */
        /* JADX WARN: Code duplicated, block: B:30:0x005a  */
        /* JADX WARN: Code duplicated, block: B:32:0x0064  */
        /* JADX WARN: Code duplicated, block: B:33:0x006a  */
        @Override // android.view.View
        public final void draw(Canvas canvas) {
            int i10;
            Drawable drawable;
            Drawable drawableMutate;
            Paint paint;
            int i11;
            int color;
            TabLayout tabLayout = TabLayout.this;
            Drawable drawable2 = tabLayout.f7972m;
            int height = 0;
            int intrinsicHeight = drawable2 != null ? drawable2.getIntrinsicHeight() : 0;
            int i12 = this.f7999a;
            if (i12 >= 0) {
                intrinsicHeight = i12;
            }
            int i13 = tabLayout.f7982y;
            if (i13 != 0) {
                if (i13 == 1) {
                    height = (getHeight() - intrinsicHeight) / 2;
                    intrinsicHeight = (getHeight() + intrinsicHeight) / 2;
                } else if (i13 != 2) {
                    if (i13 != 3) {
                        intrinsicHeight = 0;
                    }
                }
                i10 = this.f8004g;
                if (i10 >= 0 && this.f8005h > i10) {
                    drawable = tabLayout.f7972m;
                    if (drawable == null) {
                        drawable = this.f8001c;
                    }
                    drawableMutate = h4.a.g(drawable).mutate();
                    drawableMutate.setBounds(this.f8004g, height, this.f8005h, intrinsicHeight);
                    paint = this.f8000b;
                    if (paint != null) {
                        i11 = Build.VERSION.SDK_INT;
                        color = paint.getColor();
                        if (i11 == 21) {
                            drawableMutate.setColorFilter(color, PorterDuff.Mode.SRC_IN);
                        } else {
                            drawableMutate.setTint(color);
                        }
                    }
                    drawableMutate.draw(canvas);
                }
                super.draw(canvas);
            }
            height = getHeight() - intrinsicHeight;
            intrinsicHeight = getHeight();
            i10 = this.f8004g;
            if (i10 >= 0) {
                drawable = tabLayout.f7972m;
                if (drawable == null) {
                    drawable = this.f8001c;
                }
                drawableMutate = h4.a.g(drawable).mutate();
                drawableMutate.setBounds(this.f8004g, height, this.f8005h, intrinsicHeight);
                paint = this.f8000b;
                if (paint != null) {
                    i11 = Build.VERSION.SDK_INT;
                    color = paint.getColor();
                    if (i11 == 21) {
                        drawableMutate.setColorFilter(color, PorterDuff.Mode.SRC_IN);
                    } else {
                        drawableMutate.setTint(color);
                    }
                }
                drawableMutate.draw(canvas);
            }
            super.draw(canvas);
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            ValueAnimator valueAnimator = this.f8006i;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                b();
            } else {
                c(this.d, -1, false);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public final void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (View.MeasureSpec.getMode(i10) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            boolean z10 = true;
            if (tabLayout.f7981w == 1 || tabLayout.f7983z == 2) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = getChildAt(i12);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (((int) k.b(getContext(), 16)) * 2)) {
                    boolean z11 = false;
                    for (int i13 = 0; i13 < childCount; i13++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i13).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                            layoutParams.width = iMax;
                            layoutParams.weight = 0.0f;
                            z11 = true;
                        }
                    }
                    z10 = z11;
                } else {
                    tabLayout.f7981w = 0;
                    tabLayout.p(false);
                }
                if (z10) {
                    super.onMeasure(i10, i11);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public final void onRtlPropertiesChanged(int i10) {
            super.onRtlPropertiesChanged(i10);
            if (Build.VERSION.SDK_INT >= 23 || this.f8003f == i10) {
                return;
            }
            requestLayout();
            this.f8003f = i10;
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Drawable f8010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public CharSequence f8011b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f8012c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public View f8013e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public TabLayout f8015g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public TabView f8016h;
        public int d = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f8014f = 1;

        public final void a(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f8012c) && !TextUtils.isEmpty(charSequence)) {
                this.f8016h.setContentDescription(charSequence);
            }
            this.f8011b = charSequence;
            TabView tabView = this.f8016h;
            if (tabView != null) {
                tabView.f();
            }
        }
    }

    public static class h implements ViewPager.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<TabLayout> f8017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8018b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8019c;

        public h(TabLayout tabLayout) {
            this.f8017a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void a(int i10) {
            this.f8018b = this.f8019c;
            this.f8019c = i10;
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void c(int i10) {
            TabLayout tabLayout = this.f8017a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i10 || i10 >= tabLayout.getTabCount()) {
                return;
            }
            int i11 = this.f8019c;
            tabLayout.l(tabLayout.h(i10), i11 == 0 || (i11 == 2 && this.f8018b == 0));
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void d(int i10, float f10) {
            TabLayout tabLayout = this.f8017a.get();
            if (tabLayout != null) {
                int i11 = this.f8019c;
                tabLayout.n(i10, f10, i11 != 2 || this.f8018b == 1, (i11 == 2 && this.f8018b == 0) ? false : true);
            }
        }
    }

    public static class i implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ViewPager f8020a;

        public i(ViewPager viewPager) {
            this.f8020a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void a() {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void b(g gVar) {
            this.f8020a.setCurrentItem(gVar.d);
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void c() {
        }
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.tabStyle);
    }

    public TabLayout(Context context, AttributeSet attributeSet, int i10) {
        super(zc.a.a(context, attributeSet, i10, R.style.Widget_Design_TabLayout), attributeSet, i10);
        this.f7961a = new ArrayList<>();
        this.f7963c = new RectF();
        this.f7977r = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        this.E = new ArrayList<>();
        this.N = new m4.e(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        f fVar = new f(context2);
        this.d = fVar;
        super.addView(fVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayD = qc.i.d(context2, attributeSet, a0.a.O, i10, R.style.Widget_Design_TabLayout, 22);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            vc.g gVar = new vc.g();
            gVar.l(ColorStateList.valueOf(colorDrawable.getColor()));
            gVar.i(context2);
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            gVar.k(n.h.i(this));
            n.c.q(this, gVar);
        }
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(10, -1);
        if (fVar.f7999a != dimensionPixelSize) {
            fVar.f7999a = dimensionPixelSize;
            WeakHashMap<View, s> weakHashMap2 = n.f14736a;
            n.c.k(fVar);
        }
        int color = typedArrayD.getColor(7, 0);
        Paint paint = fVar.f8000b;
        if (paint.getColor() != color) {
            paint.setColor(color);
            WeakHashMap<View, s> weakHashMap3 = n.f14736a;
            n.c.k(fVar);
        }
        setSelectedTabIndicator(sc.c.c(context2, typedArrayD, 5));
        setSelectedTabIndicatorGravity(typedArrayD.getInt(9, 0));
        setTabIndicatorFullWidth(typedArrayD.getBoolean(8, true));
        int dimensionPixelSize2 = typedArrayD.getDimensionPixelSize(15, 0);
        this.f7967h = dimensionPixelSize2;
        this.f7966g = dimensionPixelSize2;
        this.f7965f = dimensionPixelSize2;
        this.f7964e = dimensionPixelSize2;
        this.f7964e = typedArrayD.getDimensionPixelSize(18, dimensionPixelSize2);
        this.f7965f = typedArrayD.getDimensionPixelSize(19, dimensionPixelSize2);
        this.f7966g = typedArrayD.getDimensionPixelSize(17, dimensionPixelSize2);
        this.f7967h = typedArrayD.getDimensionPixelSize(16, dimensionPixelSize2);
        int resourceId = typedArrayD.getResourceId(22, R.style.TextAppearance_Design_Tab);
        this.f7968i = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, a0.b.f110y);
        try {
            this.f7974o = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.f7969j = sc.c.a(context2, typedArrayObtainStyledAttributes, 3);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayD.hasValue(23)) {
                this.f7969j = sc.c.a(context2, typedArrayD, 23);
            }
            if (typedArrayD.hasValue(21)) {
                this.f7969j = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{typedArrayD.getColor(21, 0), this.f7969j.getDefaultColor()});
            }
            this.f7970k = sc.c.a(context2, typedArrayD, 3);
            this.f7973n = k.f(typedArrayD.getInt(4, -1), null);
            this.f7971l = sc.c.a(context2, typedArrayD, 20);
            this.x = typedArrayD.getInt(6, 300);
            this.f7978s = typedArrayD.getDimensionPixelSize(13, -1);
            this.t = typedArrayD.getDimensionPixelSize(12, -1);
            this.f7976q = typedArrayD.getResourceId(0, 0);
            this.f7980v = typedArrayD.getDimensionPixelSize(1, 0);
            this.f7983z = typedArrayD.getInt(14, 1);
            this.f7981w = typedArrayD.getInt(2, 0);
            this.A = typedArrayD.getBoolean(11, false);
            this.C = typedArrayD.getBoolean(24, false);
            typedArrayD.recycle();
            Resources resources = getResources();
            this.f7975p = resources.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
            this.f7979u = resources.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
            e();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    private int getDefaultHeight() {
        ArrayList<g> arrayList = this.f7961a;
        int size = arrayList.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            g gVar = arrayList.get(i10);
            if (gVar != null && gVar.f8010a != null && !TextUtils.isEmpty(gVar.f8011b)) {
                z10 = true;
                break;
            }
        }
        return (!z10 || this.A) ? 48 : 72;
    }

    private int getTabMinWidth() {
        int i10 = this.f7978s;
        if (i10 != -1) {
            return i10;
        }
        int i11 = this.f7983z;
        if (i11 == 0 || i11 == 2) {
            return this.f7979u;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i10) {
        f fVar = this.d;
        int childCount = fVar.getChildCount();
        if (i10 < childCount) {
            int i11 = 0;
            while (i11 < childCount) {
                View childAt = fVar.getChildAt(i11);
                boolean z10 = true;
                childAt.setSelected(i11 == i10);
                if (i11 != i10) {
                    z10 = false;
                }
                childAt.setActivated(z10);
                i11++;
            }
        }
    }

    @Deprecated
    public final void a(c cVar) {
        ArrayList<c> arrayList = this.E;
        if (arrayList.contains(cVar)) {
            return;
        }
        arrayList.add(cVar);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        c(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i10) {
        c(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        c(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        c(view);
    }

    public final void b(g gVar, boolean z10) {
        float f10;
        ArrayList<g> arrayList = this.f7961a;
        int size = arrayList.size();
        if (gVar.f8015g != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        gVar.d = size;
        arrayList.add(size, gVar);
        int size2 = arrayList.size();
        while (true) {
            size++;
            if (size >= size2) {
                break;
            } else {
                arrayList.get(size).d = size;
            }
        }
        TabView tabView = gVar.f8016h;
        tabView.setSelected(false);
        tabView.setActivated(false);
        int i10 = gVar.d;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        if (this.f7983z == 1 && this.f7981w == 0) {
            layoutParams.width = 0;
            f10 = 1.0f;
        } else {
            layoutParams.width = -2;
            f10 = 0.0f;
        }
        layoutParams.weight = f10;
        this.d.addView(tabView, i10, layoutParams);
        if (z10) {
            TabLayout tabLayout = gVar.f8015g;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.l(gVar, true);
        }
    }

    public final void c(View view) {
        if (!(view instanceof TabItem)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        TabItem tabItem = (TabItem) view;
        g gVarI = i();
        CharSequence charSequence = tabItem.f7958a;
        if (charSequence != null) {
            gVarI.a(charSequence);
        }
        Drawable drawable = tabItem.f7959b;
        if (drawable != null) {
            gVarI.f8010a = drawable;
            TabLayout tabLayout = gVarI.f8015g;
            if (tabLayout.f7981w == 1 || tabLayout.f7983z == 2) {
                tabLayout.p(true);
            }
            TabView tabView = gVarI.f8016h;
            if (tabView != null) {
                tabView.f();
            }
        }
        int i10 = tabItem.f7960c;
        if (i10 != 0) {
            gVarI.f8013e = LayoutInflater.from(gVarI.f8016h.getContext()).inflate(i10, (ViewGroup) gVarI.f8016h, false);
            TabView tabView2 = gVarI.f8016h;
            if (tabView2 != null) {
                tabView2.f();
            }
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            gVarI.f8012c = tabItem.getContentDescription();
            TabView tabView3 = gVarI.f8016h;
            if (tabView3 != null) {
                tabView3.f();
            }
        }
        b(gVarI, this.f7961a.isEmpty());
    }

    public final void d(int i10) {
        boolean z10;
        if (i10 == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            if (n.f.c(this)) {
                f fVar = this.d;
                int childCount = fVar.getChildCount();
                int i11 = 0;
                while (true) {
                    if (i11 >= childCount) {
                        z10 = false;
                        break;
                    } else {
                        if (fVar.getChildAt(i11).getWidth() <= 0) {
                            z10 = true;
                            break;
                        }
                        i11++;
                    }
                }
                if (!z10) {
                    int scrollX = getScrollX();
                    int iF = f(0.0f, i10);
                    if (scrollX != iF) {
                        g();
                        this.G.setIntValues(scrollX, iF);
                        this.G.start();
                    }
                    ValueAnimator valueAnimator = fVar.f8006i;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        fVar.f8006i.cancel();
                    }
                    fVar.c(i10, this.x, true);
                    return;
                }
            }
        }
        n(i10, 0.0f, true, true);
    }

    public final void e() {
        int i10 = this.f7983z;
        int iMax = (i10 == 0 || i10 == 2) ? Math.max(0, this.f7980v - this.f7964e) : 0;
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        f fVar = this.d;
        n.d.k(fVar, iMax, 0, 0, 0);
        int i11 = this.f7983z;
        if (i11 == 0) {
            int i12 = this.f7981w;
            if (i12 == 0) {
                Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
            } else if (i12 == 1) {
                fVar.setGravity(1);
            } else if (i12 == 2) {
            }
            fVar.setGravity(8388611);
        } else if (i11 == 1 || i11 == 2) {
            if (this.f7981w == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            fVar.setGravity(1);
        }
        p(true);
    }

    public final int f(float f10, int i10) {
        int i11 = this.f7983z;
        if (i11 != 0 && i11 != 2) {
            return 0;
        }
        f fVar = this.d;
        View childAt = fVar.getChildAt(i10);
        int i12 = i10 + 1;
        View childAt2 = i12 < fVar.getChildCount() ? fVar.getChildAt(i12) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i13 = (int) ((width + width2) * 0.5f * f10);
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        return n.d.d(this) == 0 ? left + i13 : left - i13;
    }

    public final void g() {
        if (this.G == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.G = valueAnimator;
            valueAnimator.setInterpolator(bc.a.f4760b);
            this.G.setDuration(this.x);
            this.G.addUpdateListener(new a());
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        g gVar = this.f7962b;
        if (gVar != null) {
            return gVar.d;
        }
        return -1;
    }

    public int getTabCount() {
        return this.f7961a.size();
    }

    public int getTabGravity() {
        return this.f7981w;
    }

    public ColorStateList getTabIconTint() {
        return this.f7970k;
    }

    public int getTabIndicatorGravity() {
        return this.f7982y;
    }

    public int getTabMaxWidth() {
        return this.f7977r;
    }

    public int getTabMode() {
        return this.f7983z;
    }

    public ColorStateList getTabRippleColor() {
        return this.f7971l;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f7972m;
    }

    public ColorStateList getTabTextColors() {
        return this.f7969j;
    }

    public final g h(int i10) {
        if (i10 < 0 || i10 >= getTabCount()) {
            return null;
        }
        return this.f7961a.get(i10);
    }

    public final g i() {
        g gVar = (g) O.b();
        if (gVar == null) {
            gVar = new g();
        }
        gVar.f8015g = this;
        m4.e eVar = this.N;
        TabView tabView = eVar != null ? (TabView) eVar.b() : null;
        if (tabView == null) {
            tabView = new TabView(getContext());
        }
        tabView.setTab(gVar);
        tabView.setFocusable(true);
        tabView.setMinimumWidth(getTabMinWidth());
        tabView.setContentDescription(TextUtils.isEmpty(gVar.f8012c) ? gVar.f8011b : gVar.f8012c);
        gVar.f8016h = tabView;
        return gVar;
    }

    public final void j() {
        int currentItem;
        k();
        m5.a aVar = this.I;
        if (aVar != null) {
            int iA = aVar.a();
            for (int i10 = 0; i10 < iA; i10++) {
                g gVarI = i();
                this.I.getClass();
                gVarI.a(null);
                b(gVarI, false);
            }
            ViewPager viewPager = this.H;
            if (viewPager == null || iA <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            l(h(currentItem), true);
        }
    }

    public final void k() {
        f fVar = this.d;
        for (int childCount = fVar.getChildCount() - 1; childCount >= 0; childCount--) {
            TabView tabView = (TabView) fVar.getChildAt(childCount);
            fVar.removeViewAt(childCount);
            if (tabView != null) {
                tabView.setTab(null);
                tabView.setSelected(false);
                this.N.a(tabView);
            }
            requestLayout();
        }
        Iterator<g> it = this.f7961a.iterator();
        while (it.hasNext()) {
            g next = it.next();
            it.remove();
            next.f8015g = null;
            next.f8016h = null;
            next.f8010a = null;
            next.f8011b = null;
            next.f8012c = null;
            next.d = -1;
            next.f8013e = null;
            O.a(next);
        }
        this.f7962b = null;
    }

    public final void l(g gVar, boolean z10) {
        g gVar2 = this.f7962b;
        ArrayList<c> arrayList = this.E;
        if (gVar2 == gVar) {
            if (gVar2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    arrayList.get(size).a();
                }
                d(gVar.d);
                return;
            }
            return;
        }
        int i10 = gVar != null ? gVar.d : -1;
        if (z10) {
            if ((gVar2 == null || gVar2.d == -1) && i10 != -1) {
                n(i10, 0.0f, true, true);
            } else {
                d(i10);
            }
            if (i10 != -1) {
                setSelectedTabView(i10);
            }
        }
        this.f7962b = gVar;
        if (gVar2 != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                arrayList.get(size2).c();
            }
        }
        if (gVar != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                arrayList.get(size3).b(gVar);
            }
        }
    }

    public final void m(m5.a aVar, boolean z10) {
        e eVar;
        m5.a aVar2 = this.I;
        if (aVar2 != null && (eVar = this.J) != null) {
            aVar2.f14368a.unregisterObserver(eVar);
        }
        this.I = aVar;
        if (z10 && aVar != null) {
            if (this.J == null) {
                this.J = new e();
            }
            aVar.f14368a.registerObserver(this.J);
        }
        j();
    }

    public final void n(int i10, float f10, boolean z10, boolean z11) {
        int iRound = Math.round(i10 + f10);
        if (iRound >= 0) {
            f fVar = this.d;
            if (iRound >= fVar.getChildCount()) {
                return;
            }
            if (z11) {
                ValueAnimator valueAnimator = fVar.f8006i;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    fVar.f8006i.cancel();
                }
                fVar.d = i10;
                fVar.f8002e = f10;
                fVar.b();
            }
            ValueAnimator valueAnimator2 = this.G;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.G.cancel();
            }
            scrollTo(f(f10, i10), 0);
            if (z10) {
                setSelectedTabView(iRound);
            }
        }
    }

    public final void o(ViewPager viewPager, boolean z10) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ViewPager viewPager2 = this.H;
        if (viewPager2 != null) {
            h hVar = this.K;
            if (hVar != null && (arrayList2 = viewPager2.f4275a0) != null) {
                arrayList2.remove(hVar);
            }
            b bVar = this.L;
            if (bVar != null && (arrayList = this.H.f4279d0) != null) {
                arrayList.remove(bVar);
            }
        }
        i iVar = this.F;
        if (iVar != null) {
            this.E.remove(iVar);
            this.F = null;
        }
        if (viewPager != null) {
            this.H = viewPager;
            if (this.K == null) {
                this.K = new h(this);
            }
            h hVar2 = this.K;
            hVar2.f8019c = 0;
            hVar2.f8018b = 0;
            if (viewPager.f4275a0 == null) {
                viewPager.f4275a0 = new ArrayList();
            }
            viewPager.f4275a0.add(hVar2);
            i iVar2 = new i(viewPager);
            this.F = iVar2;
            a(iVar2);
            m5.a adapter = viewPager.getAdapter();
            if (adapter != null) {
                m(adapter, true);
            }
            if (this.L == null) {
                this.L = new b();
            }
            b bVar2 = this.L;
            bVar2.f7996a = true;
            if (viewPager.f4279d0 == null) {
                viewPager.f4279d0 = new ArrayList();
            }
            viewPager.f4279d0.add(bVar2);
            n(viewPager.getCurrentItem(), 0.0f, true, true);
        } else {
            this.H = null;
            m(null, false);
        }
        this.M = z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m.x0(this);
        if (this.H == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                o((ViewPager) parent, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.M) {
            setupWithViewPager(null);
            this.M = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        TabView tabView;
        Drawable drawable;
        int i10 = 0;
        while (true) {
            f fVar = this.d;
            if (i10 >= fVar.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = fVar.getChildAt(i10);
            if ((childAt instanceof TabView) && (drawable = (tabView = (TabView) childAt).f7992i) != null) {
                drawable.setBounds(tabView.getLeft(), tabView.getTop(), tabView.getRight(), tabView.getBottom());
                tabView.f7992i.draw(canvas);
            }
            i10++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) o4.b.C0173b.a(1, getTabCount(), 1, false).f14985a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0080  */
    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int iRound = Math.round(k.b(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i11);
        boolean z10 = false;
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i11 = View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + iRound, 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i11) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i10);
        if (View.MeasureSpec.getMode(i10) != 0) {
            int iB = this.t;
            if (iB <= 0) {
                iB = (int) (size - k.b(getContext(), 56));
            }
            this.f7977r = iB;
        }
        super.onMeasure(i10, i11);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i12 = this.f7983z;
            if (i12 == 0) {
                if (childAt.getMeasuredWidth() < getMeasuredWidth()) {
                    z10 = true;
                }
            } else if (i12 != 1) {
                if (i12 == 2) {
                    if (childAt.getMeasuredWidth() < getMeasuredWidth()) {
                        z10 = true;
                    }
                }
            } else if (childAt.getMeasuredWidth() != getMeasuredWidth()) {
                z10 = true;
            }
            if (z10) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
            }
        }
    }

    public final void p(boolean z10) {
        float f10;
        int i10 = 0;
        while (true) {
            f fVar = this.d;
            if (i10 >= fVar.getChildCount()) {
                return;
            }
            View childAt = fVar.getChildAt(i10);
            childAt.setMinimumWidth(getTabMinWidth());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (this.f7983z == 1 && this.f7981w == 0) {
                layoutParams.width = 0;
                f10 = 1.0f;
            } else {
                layoutParams.width = -2;
                f10 = 0.0f;
            }
            layoutParams.weight = f10;
            if (z10) {
                childAt.requestLayout();
            }
            i10++;
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        m.q0(this, f10);
    }

    public void setInlineLabel(boolean z10) {
        ImageView imageView;
        if (this.A == z10) {
            return;
        }
        this.A = z10;
        int i10 = 0;
        while (true) {
            f fVar = this.d;
            if (i10 >= fVar.getChildCount()) {
                e();
                return;
            }
            View childAt = fVar.getChildAt(i10);
            if (childAt instanceof TabView) {
                TabView tabView = (TabView) childAt;
                tabView.setOrientation(!TabLayout.this.A ? 1 : 0);
                TextView textView = tabView.f7990g;
                if (textView == null && tabView.f7991h == null) {
                    textView = tabView.f7986b;
                    imageView = tabView.f7987c;
                } else {
                    imageView = tabView.f7991h;
                }
                tabView.h(textView, imageView);
            }
            i10++;
        }
    }

    public void setInlineLabelResource(int i10) {
        setInlineLabel(getResources().getBoolean(i10));
    }

    @Deprecated
    public void setOnTabSelectedListener(c cVar) {
        c cVar2 = this.D;
        if (cVar2 != null) {
            this.E.remove(cVar2);
        }
        this.D = cVar;
        if (cVar != null) {
            a(cVar);
        }
    }

    @Deprecated
    public void setOnTabSelectedListener(d dVar) {
        setOnTabSelectedListener((c) dVar);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        g();
        this.G.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(int i10) {
        setSelectedTabIndicator(i10 != 0 ? s0.a.c(getContext(), i10) : null);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (this.f7972m != drawable) {
            this.f7972m = drawable;
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.k(this.d);
        }
    }

    public void setSelectedTabIndicatorColor(int i10) {
        f fVar = this.d;
        Paint paint = fVar.f8000b;
        if (paint.getColor() != i10) {
            paint.setColor(i10);
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.k(fVar);
        }
    }

    public void setSelectedTabIndicatorGravity(int i10) {
        if (this.f7982y != i10) {
            this.f7982y = i10;
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.k(this.d);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i10) {
        f fVar = this.d;
        if (fVar.f7999a != i10) {
            fVar.f7999a = i10;
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.k(fVar);
        }
    }

    public void setTabGravity(int i10) {
        if (this.f7981w != i10) {
            this.f7981w = i10;
            e();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f7970k != colorStateList) {
            this.f7970k = colorStateList;
            ArrayList<g> arrayList = this.f7961a;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                TabView tabView = arrayList.get(i10).f8016h;
                if (tabView != null) {
                    tabView.f();
                }
            }
        }
    }

    public void setTabIconTintResource(int i10) {
        setTabIconTint(s0.a.b(getContext(), i10));
    }

    public void setTabIndicatorFullWidth(boolean z10) {
        this.B = z10;
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        n.c.k(this.d);
    }

    public void setTabMode(int i10) {
        if (i10 != this.f7983z) {
            this.f7983z = i10;
            e();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f7971l == colorStateList) {
            return;
        }
        this.f7971l = colorStateList;
        int i10 = 0;
        while (true) {
            f fVar = this.d;
            if (i10 >= fVar.getChildCount()) {
                return;
            }
            View childAt = fVar.getChildAt(i10);
            if (childAt instanceof TabView) {
                Context context = getContext();
                int i11 = TabView.f7984l;
                ((TabView) childAt).g(context);
            }
            i10++;
        }
    }

    public void setTabRippleColorResource(int i10) {
        setTabRippleColor(s0.a.b(getContext(), i10));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f7969j != colorStateList) {
            this.f7969j = colorStateList;
            ArrayList<g> arrayList = this.f7961a;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                TabView tabView = arrayList.get(i10).f8016h;
                if (tabView != null) {
                    tabView.f();
                }
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(m5.a aVar) {
        m(aVar, false);
    }

    public void setUnboundedRipple(boolean z10) {
        if (this.C == z10) {
            return;
        }
        this.C = z10;
        int i10 = 0;
        while (true) {
            f fVar = this.d;
            if (i10 >= fVar.getChildCount()) {
                return;
            }
            View childAt = fVar.getChildAt(i10);
            if (childAt instanceof TabView) {
                Context context = getContext();
                int i11 = TabView.f7984l;
                ((TabView) childAt).g(context);
            }
            i10++;
        }
    }

    public void setUnboundedRippleResource(int i10) {
        setUnboundedRipple(getResources().getBoolean(i10));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        o(viewPager, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }
}
