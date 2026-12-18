package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.util.WeakHashMap;
import n4.h;
import n4.i;
import n4.n;
import n4.s;

/* JADX INFO: loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements h, n4.g, n4.e {
    public static final int[] K = {R.attr.enabled};
    public h5.e A;
    public h5.f B;
    public h5.g C;
    public h5.g D;
    public boolean E;
    public int F;
    public boolean G;
    public final a H;
    public final c I;
    public final d J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f4214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f4215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4216c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f4219g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n4.f f4220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f4221i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f4222j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f4223k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4224l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f4225m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4226n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f4227o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f4228p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4229q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4230r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final DecelerateInterpolator f4231s;
    public h5.a t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4232u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4233v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f4234w;
    public final int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4235y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public h5.d f4236z;

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            f fVar;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f4216c) {
                swipeRefreshLayout.f();
                return;
            }
            swipeRefreshLayout.f4236z.setAlpha(FunctionEval.FunctionID.EXTERNAL_FUNC);
            swipeRefreshLayout.f4236z.start();
            if (swipeRefreshLayout.E && (fVar = swipeRefreshLayout.f4215b) != null) {
                fVar.x();
            }
            swipeRefreshLayout.f4226n = swipeRefreshLayout.t.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            swipeRefreshLayout.getClass();
            h5.f fVar = new h5.f(swipeRefreshLayout);
            swipeRefreshLayout.B = fVar;
            fVar.setDuration(150L);
            h5.a aVar = swipeRefreshLayout.t;
            aVar.f11762a = null;
            aVar.clearAnimation();
            swipeRefreshLayout.t.startAnimation(swipeRefreshLayout.B);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public class c extends Animation {
        public c() {
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            swipeRefreshLayout.getClass();
            int iAbs = swipeRefreshLayout.x - Math.abs(swipeRefreshLayout.f4234w);
            int i10 = swipeRefreshLayout.f4233v;
            swipeRefreshLayout.setTargetOffsetTopAndBottom((i10 + ((int) ((iAbs - i10) * f10))) - swipeRefreshLayout.t.getTop());
            h5.d dVar = swipeRefreshLayout.f4236z;
            float f11 = 1.0f - f10;
            h5.d.a aVar = dVar.f11771a;
            if (f11 != aVar.f11790p) {
                aVar.f11790p = f11;
            }
            dVar.invalidateSelf();
        }
    }

    public class d extends Animation {
        public d() {
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.e(f10);
        }
    }

    public interface e {
    }

    public interface f {
        void x();
    }

    public static class g extends View.BaseSavedState {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f4241a;

        public class a implements Parcelable.Creator<g> {
            @Override // android.os.Parcelable.Creator
            public final g createFromParcel(Parcel parcel) {
                return new g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final g[] newArray(int i10) {
                return new g[i10];
            }
        }

        public g(Parcel parcel) {
            super(parcel);
            this.f4241a = parcel.readByte() != 0;
        }

        public g(Parcelable parcelable, boolean z10) {
            super(parcelable);
            this.f4241a = z10;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f4241a ? (byte) 1 : (byte) 0);
        }
    }

    public SwipeRefreshLayout(Context context) {
        this(context, null);
    }

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4216c = false;
        this.f4217e = -1.0f;
        this.f4221i = new int[2];
        this.f4222j = new int[2];
        this.f4223k = new int[2];
        this.f4230r = -1;
        this.f4232u = -1;
        this.H = new a();
        this.I = new c();
        this.J = new d();
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f4225m = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f4231s = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.F = (int) (displayMetrics.density * 40.0f);
        this.t = new h5.a(getContext());
        h5.d dVar = new h5.d(getContext());
        this.f4236z = dVar;
        dVar.b(7.5f, 2.5f, 10.0f, 5.0f);
        dVar.invalidateSelf();
        this.t.setImageDrawable(this.f4236z);
        this.t.setVisibility(8);
        addView(this.t);
        setChildrenDrawingOrderEnabled(true);
        int i10 = (int) (displayMetrics.density * 64.0f);
        this.x = i10;
        this.f4217e = i10;
        this.f4219g = new i(0);
        this.f4220h = new n4.f(this);
        setNestedScrollingEnabled(true);
        int i11 = -this.F;
        this.f4226n = i11;
        this.f4234w = i11;
        e(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, K);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setColorViewAlpha(int i10) {
        this.t.getBackground().setAlpha(i10);
        this.f4236z.setAlpha(i10);
    }

    public final boolean a() {
        View view = this.f4214a;
        return view instanceof ListView ? ((ListView) view).canScrollList(-1) : view.canScrollVertically(-1);
    }

    public final void b() {
        if (this.f4214a == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (!childAt.equals(this.t)) {
                    this.f4214a = childAt;
                    return;
                }
            }
        }
    }

    public final void c(float f10) {
        if (f10 > this.f4217e) {
            g(true, true);
            return;
        }
        this.f4216c = false;
        h5.d dVar = this.f4236z;
        h5.d.a aVar = dVar.f11771a;
        aVar.f11779e = 0.0f;
        aVar.f11780f = 0.0f;
        dVar.invalidateSelf();
        b bVar = new b();
        this.f4233v = this.f4226n;
        d dVar2 = this.J;
        dVar2.reset();
        dVar2.setDuration(200L);
        dVar2.setInterpolator(this.f4231s);
        h5.a aVar2 = this.t;
        aVar2.f11762a = bVar;
        aVar2.clearAnimation();
        this.t.startAnimation(dVar2);
        h5.d dVar3 = this.f4236z;
        h5.d.a aVar3 = dVar3.f11771a;
        if (aVar3.f11788n) {
            aVar3.f11788n = false;
        }
        dVar3.invalidateSelf();
    }

    public final void d(float f10) {
        h5.d dVar = this.f4236z;
        h5.d.a aVar = dVar.f11771a;
        if (!aVar.f11788n) {
            aVar.f11788n = true;
        }
        dVar.invalidateSelf();
        float fMin = Math.min(1.0f, Math.abs(f10 / this.f4217e));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f10) - this.f4217e;
        int i10 = this.f4235y;
        if (i10 <= 0) {
            i10 = this.x;
        }
        float f11 = i10;
        double dMax = Math.max(0.0f, Math.min(fAbs, f11 * 2.0f) / f11) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i11 = this.f4234w + ((int) ((f11 * fMin) + (f11 * fPow * 2.0f)));
        if (this.t.getVisibility() != 0) {
            this.t.setVisibility(0);
        }
        this.t.setScaleX(1.0f);
        this.t.setScaleY(1.0f);
        if (f10 < this.f4217e) {
            if (this.f4236z.f11771a.t > 76) {
                h5.g gVar = this.C;
                if (!((gVar == null || !gVar.hasStarted() || gVar.hasEnded()) ? false : true)) {
                    h5.g gVar2 = new h5.g(this, this.f4236z.f11771a.t, 76);
                    gVar2.setDuration(300L);
                    h5.a aVar2 = this.t;
                    aVar2.f11762a = null;
                    aVar2.clearAnimation();
                    this.t.startAnimation(gVar2);
                    this.C = gVar2;
                }
            }
        } else if (this.f4236z.f11771a.t < 255) {
            h5.g gVar3 = this.D;
            if (!((gVar3 == null || !gVar3.hasStarted() || gVar3.hasEnded()) ? false : true)) {
                h5.g gVar4 = new h5.g(this, this.f4236z.f11771a.t, FunctionEval.FunctionID.EXTERNAL_FUNC);
                gVar4.setDuration(300L);
                h5.a aVar3 = this.t;
                aVar3.f11762a = null;
                aVar3.clearAnimation();
                this.t.startAnimation(gVar4);
                this.D = gVar4;
            }
        }
        h5.d dVar2 = this.f4236z;
        float fMin2 = Math.min(0.8f, fMax * 0.8f);
        h5.d.a aVar4 = dVar2.f11771a;
        aVar4.f11779e = 0.0f;
        aVar4.f11780f = fMin2;
        dVar2.invalidateSelf();
        h5.d dVar3 = this.f4236z;
        float fMin3 = Math.min(1.0f, fMax);
        h5.d.a aVar5 = dVar3.f11771a;
        if (fMin3 != aVar5.f11790p) {
            aVar5.f11790p = fMin3;
        }
        dVar3.invalidateSelf();
        h5.d dVar4 = this.f4236z;
        dVar4.f11771a.f11781g = ((fPow * 2.0f) + ((fMax * 0.4f) - 0.25f)) * 0.5f;
        dVar4.invalidateSelf();
        setTargetOffsetTopAndBottom(i11 - this.f4226n);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f4220h.a(f10, f11, z10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f4220h.b(f10, f11);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f4220h.c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f4220h.f(i10, i11, i12, i13, iArr, 0, null);
    }

    public final void e(float f10) {
        int i10 = this.f4233v;
        setTargetOffsetTopAndBottom((i10 + ((int) ((this.f4234w - i10) * f10))) - this.t.getTop());
    }

    public final void f() {
        this.t.clearAnimation();
        this.f4236z.stop();
        this.t.setVisibility(8);
        setColorViewAlpha(FunctionEval.FunctionID.EXTERNAL_FUNC);
        setTargetOffsetTopAndBottom(this.f4234w - this.f4226n);
        this.f4226n = this.t.getTop();
    }

    public final void g(boolean z10, boolean z11) {
        if (this.f4216c != z10) {
            this.E = z11;
            b();
            this.f4216c = z10;
            a aVar = this.H;
            if (!z10) {
                h5.f fVar = new h5.f(this);
                this.B = fVar;
                fVar.setDuration(150L);
                h5.a aVar2 = this.t;
                aVar2.f11762a = aVar;
                aVar2.clearAnimation();
                this.t.startAnimation(this.B);
                return;
            }
            this.f4233v = this.f4226n;
            c cVar = this.I;
            cVar.reset();
            cVar.setDuration(200L);
            cVar.setInterpolator(this.f4231s);
            if (aVar != null) {
                this.t.f11762a = aVar;
            }
            this.t.clearAnimation();
            this.t.startAnimation(cVar);
        }
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i10, int i11) {
        int i12 = this.f4232u;
        if (i12 < 0) {
            return i11;
        }
        if (i11 == i10 - 1) {
            return i12;
        }
        return i11 >= i12 ? i11 + 1 : i11;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        i iVar = this.f4219g;
        return iVar.f14730c | iVar.f14729b;
    }

    public int getProgressCircleDiameter() {
        return this.F;
    }

    public int getProgressViewEndOffset() {
        return this.x;
    }

    public int getProgressViewStartOffset() {
        return this.f4234w;
    }

    public final void h(float f10) {
        float f11 = this.f4228p;
        float f12 = f10 - f11;
        int i10 = this.d;
        if (f12 <= i10 || this.f4229q) {
            return;
        }
        this.f4227o = f11 + i10;
        this.f4229q = true;
        this.f4236z.setAlpha(76);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f4220h.h(0);
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f4220h.d;
    }

    @Override // n4.g
    public final void j(int i10, View view) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    public void k(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i14 != 0) {
            return;
        }
        int i15 = iArr[1];
        int[] iArr2 = this.f4222j;
        if (i14 == 0) {
            this.f4220h.f(i10, i11, i12, i13, iArr2, i14, iArr);
        }
        int i16 = i13 - (iArr[1] - i15);
        int i17 = i16 == 0 ? i13 + this.f4222j[1] : i16;
        if (i17 >= 0 || a()) {
            return;
        }
        float fAbs = this.f4218f + Math.abs(i17);
        this.f4218f = fAbs;
        d(fAbs);
        iArr[1] = iArr[1] + i16;
    }

    @Override // n4.g
    public final void l(View view, int i10, int i11, int i12, int i13, int i14) {
        k(view, i10, i11, i12, i13, i14, this.f4223k);
    }

    @Override // n4.g
    public final boolean m(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            return onStartNestedScroll(view, view2, i10);
        }
        return false;
    }

    @Override // n4.g
    public final void n(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // n4.g
    public final void o(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        b();
        int actionMasked = motionEvent.getActionMasked();
        if (!isEnabled() || a() || this.f4216c || this.f4224l) {
            return false;
        }
        if (actionMasked == 0) {
            setTargetOffsetTopAndBottom(this.f4234w - this.t.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f4230r = pointerId;
            this.f4229q = false;
            int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex < 0) {
                return false;
            }
            this.f4228p = motionEvent.getY(iFindPointerIndex);
        } else if (actionMasked == 1) {
            this.f4229q = false;
            this.f4230r = -1;
        } else if (actionMasked == 2) {
            int i10 = this.f4230r;
            if (i10 == -1) {
                Log.e("SwipeRefreshLayout", "Got ACTION_MOVE event but don't have an active pointer id.");
                return false;
            }
            int iFindPointerIndex2 = motionEvent.findPointerIndex(i10);
            if (iFindPointerIndex2 < 0) {
                return false;
            }
            h(motionEvent.getY(iFindPointerIndex2));
        } else if (actionMasked == 3) {
            this.f4229q = false;
            this.f4230r = -1;
        } else if (actionMasked == 6) {
            int actionIndex = motionEvent.getActionIndex();
            if (motionEvent.getPointerId(actionIndex) == this.f4230r) {
                this.f4230r = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
            }
        }
        return this.f4229q;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f4214a == null) {
            b();
        }
        View view = this.f4214a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.t.getMeasuredWidth();
        int measuredHeight2 = this.t.getMeasuredHeight();
        int i14 = measuredWidth / 2;
        int i15 = measuredWidth2 / 2;
        int i16 = this.f4226n;
        this.t.layout(i14 - i15, i16, i14 + i15, measuredHeight2 + i16);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f4214a == null) {
            b();
        }
        View view = this.f4214a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.t.measure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), View.MeasureSpec.makeMeasureSpec(this.F, 1073741824));
        this.f4232u = -1;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (getChildAt(i12) == this.t) {
                this.f4232u = i12;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return dispatchNestedFling(f10, f11, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if (i11 > 0) {
            float f10 = this.f4218f;
            if (f10 > 0.0f) {
                float f11 = i11;
                if (f11 > f10) {
                    iArr[1] = (int) f10;
                    this.f4218f = 0.0f;
                } else {
                    this.f4218f = f10 - f11;
                    iArr[1] = i11;
                }
                d(this.f4218f);
            }
        }
        int i12 = i10 - iArr[0];
        int i13 = i11 - iArr[1];
        int[] iArr2 = this.f4221i;
        if (dispatchNestedPreScroll(i12, i13, iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        k(view, i10, i11, i12, i13, 0, this.f4223k);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f4219g.f14729b = i10;
        startNestedScroll(i10 & 2);
        this.f4218f = 0.0f;
        this.f4224l = true;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.getSuperState());
        setRefreshing(gVar.f4241a);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        return new g(super.onSaveInstanceState(), this.f4216c);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i10) {
        return (!isEnabled() || this.f4216c || (i10 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.f4219g.f14729b = 0;
        this.f4224l = false;
        float f10 = this.f4218f;
        if (f10 > 0.0f) {
            c(f10);
            this.f4218f = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (!isEnabled() || a() || this.f4216c || this.f4224l) {
            return false;
        }
        if (actionMasked == 0) {
            this.f4230r = motionEvent.getPointerId(0);
            this.f4229q = false;
        } else {
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f4230r);
                if (iFindPointerIndex < 0) {
                    Log.e("SwipeRefreshLayout", "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f4229q) {
                    float y7 = (motionEvent.getY(iFindPointerIndex) - this.f4227o) * 0.5f;
                    this.f4229q = false;
                    c(y7);
                }
                this.f4230r = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f4230r);
                if (iFindPointerIndex2 < 0) {
                    Log.e("SwipeRefreshLayout", "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y10 = motionEvent.getY(iFindPointerIndex2);
                h(y10);
                if (this.f4229q) {
                    float f10 = (y10 - this.f4227o) * 0.5f;
                    if (f10 <= 0.0f) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    d(f10);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        Log.e("SwipeRefreshLayout", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.f4230r = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    int actionIndex2 = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex2) == this.f4230r) {
                        this.f4230r = motionEvent.getPointerId(actionIndex2 == 0 ? 1 : 0);
                    }
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        ViewParent parent;
        View view = this.f4214a;
        if (view != null) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            if (!n.h.p(view)) {
                if (this.G || (parent = getParent()) == null) {
                    return;
                }
                parent.requestDisallowInterceptTouchEvent(z10);
                return;
            }
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    public void setAnimationProgress(float f10) {
        this.t.setScaleX(f10);
        this.t.setScaleY(f10);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        b();
        h5.d dVar = this.f4236z;
        h5.d.a aVar = dVar.f11771a;
        aVar.f11783i = iArr;
        aVar.a(0);
        aVar.a(0);
        dVar.invalidateSelf();
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr2[i10] = androidx.core.content.a.b(context, iArr[i10]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i10) {
        this.f4217e = i10;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (z10) {
            return;
        }
        f();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z10) {
        this.G = z10;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        n4.f fVar = this.f4220h;
        if (fVar.d) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.h.z(fVar.f14726c);
        }
        fVar.d = z10;
    }

    public void setOnChildScrollUpCallback(e eVar) {
    }

    public void setOnRefreshListener(f fVar) {
        this.f4215b = fVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i10) {
        setProgressBackgroundColorSchemeResource(i10);
    }

    public void setProgressBackgroundColorSchemeColor(int i10) {
        this.t.setBackgroundColor(i10);
    }

    public void setProgressBackgroundColorSchemeResource(int i10) {
        setProgressBackgroundColorSchemeColor(androidx.core.content.a.b(getContext(), i10));
    }

    public void setRefreshing(boolean z10) {
        if (!z10 || this.f4216c == z10) {
            g(z10, false);
            return;
        }
        this.f4216c = z10;
        setTargetOffsetTopAndBottom((this.x + this.f4234w) - this.f4226n);
        this.E = false;
        this.t.setVisibility(0);
        this.f4236z.setAlpha(FunctionEval.FunctionID.EXTERNAL_FUNC);
        h5.e eVar = new h5.e(this);
        this.A = eVar;
        eVar.setDuration(this.f4225m);
        a aVar = this.H;
        if (aVar != null) {
            this.t.f11762a = aVar;
        }
        this.t.clearAnimation();
        this.t.startAnimation(this.A);
    }

    public void setSize(int i10) {
        float f10;
        float f11;
        float f12;
        float f13;
        if (i10 == 0 || i10 == 1) {
            this.F = (int) (getResources().getDisplayMetrics().density * (i10 == 0 ? 56.0f : 40.0f));
            this.t.setImageDrawable(null);
            h5.d dVar = this.f4236z;
            dVar.getClass();
            if (i10 == 0) {
                f10 = 12.0f;
                f11 = 6.0f;
                f12 = 11.0f;
                f13 = 3.0f;
            } else {
                f10 = 10.0f;
                f11 = 5.0f;
                f12 = 7.5f;
                f13 = 2.5f;
            }
            dVar.b(f12, f13, f10, f11);
            dVar.invalidateSelf();
            this.t.setImageDrawable(this.f4236z);
        }
    }

    public void setSlingshotDistance(int i10) {
        this.f4235y = i10;
    }

    public void setTargetOffsetTopAndBottom(int i10) {
        this.t.bringToFront();
        n.i(i10, this.t);
        this.f4226n = this.t.getTop();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i10) {
        return this.f4220h.i(i10, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        this.f4220h.j(0);
    }
}
