package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class l extends RecyclerView.n implements RecyclerView.s {
    public static final int[] C = {R.attr.state_pressed};
    public static final int[] D = new int[0];
    public int A;
    public final a B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StateListDrawable f4099c;
    public final Drawable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final StateListDrawable f4102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f4103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4105j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4106k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4107l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4108m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4109n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4110o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f4111p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RecyclerView f4114s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ValueAnimator f4119z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4112q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4113r = 0;
    public boolean t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4115u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4116v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4117w = 0;
    public final int[] x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int[] f4118y = new int[2];

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            l lVar = l.this;
            int i10 = lVar.A;
            ValueAnimator valueAnimator = lVar.f4119z;
            if (i10 == 1) {
                valueAnimator.cancel();
            } else if (i10 != 2) {
                return;
            }
            lVar.A = 3;
            valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
            valueAnimator.setDuration(500);
            valueAnimator.start();
        }
    }

    public class b extends RecyclerView.t {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public final void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            l lVar = l.this;
            int iComputeVerticalScrollRange = lVar.f4114s.computeVerticalScrollRange();
            int i12 = lVar.f4113r;
            int i13 = iComputeVerticalScrollRange - i12;
            int i14 = lVar.f4097a;
            lVar.t = i13 > 0 && i12 >= i14;
            int iComputeHorizontalScrollRange = lVar.f4114s.computeHorizontalScrollRange();
            int i15 = lVar.f4112q;
            boolean z10 = iComputeHorizontalScrollRange - i15 > 0 && i15 >= i14;
            lVar.f4115u = z10;
            boolean z11 = lVar.t;
            if (!z11 && !z10) {
                if (lVar.f4116v != 0) {
                    lVar.f(0);
                    return;
                }
                return;
            }
            if (z11) {
                float f10 = i12;
                lVar.f4107l = (int) ((((f10 / 2.0f) + iComputeVerticalScrollOffset) * f10) / iComputeVerticalScrollRange);
                lVar.f4106k = Math.min(i12, (i12 * i12) / iComputeVerticalScrollRange);
            }
            if (lVar.f4115u) {
                float f11 = iComputeHorizontalScrollOffset;
                float f12 = i15;
                lVar.f4110o = (int) ((((f12 / 2.0f) + f11) * f12) / iComputeHorizontalScrollRange);
                lVar.f4109n = Math.min(i15, (i15 * i15) / iComputeHorizontalScrollRange);
            }
            int i16 = lVar.f4116v;
            if (i16 == 0 || i16 == 1) {
                lVar.f(1);
            }
        }
    }

    public class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4122a = false;

        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f4122a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f4122a) {
                this.f4122a = false;
                return;
            }
            l lVar = l.this;
            if (((Float) lVar.f4119z.getAnimatedValue()).floatValue() == 0.0f) {
                lVar.A = 0;
                lVar.f(0);
            } else {
                lVar.A = 2;
                lVar.f4114s.invalidate();
            }
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            l lVar = l.this;
            lVar.f4099c.setAlpha(iFloatValue);
            lVar.d.setAlpha(iFloatValue);
            lVar.f4114s.invalidate();
        }
    }

    public l(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f4119z = valueAnimatorOfFloat;
        this.A = 0;
        a aVar = new a();
        this.B = aVar;
        b bVar = new b();
        this.f4099c = stateListDrawable;
        this.d = drawable;
        this.f4102g = stateListDrawable2;
        this.f4103h = drawable2;
        this.f4100e = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f4101f = Math.max(i10, drawable.getIntrinsicWidth());
        this.f4104i = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f4105j = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f4097a = i11;
        this.f4098b = i12;
        stateListDrawable.setAlpha(FunctionEval.FunctionID.EXTERNAL_FUNC);
        drawable.setAlpha(FunctionEval.FunctionID.EXTERNAL_FUNC);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new d());
        RecyclerView recyclerView2 = this.f4114s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            recyclerView2.removeItemDecoration(this);
            this.f4114s.removeOnItemTouchListener(this);
            this.f4114s.removeOnScrollListener(bVar);
            this.f4114s.removeCallbacks(aVar);
        }
        this.f4114s = recyclerView;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(this);
            this.f4114s.addOnItemTouchListener(this);
            this.f4114s.addOnScrollListener(bVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void a() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final boolean b(MotionEvent motionEvent) {
        int i10 = this.f4116v;
        if (i10 == 1) {
            boolean zD = d(motionEvent.getX(), motionEvent.getY());
            boolean zC = c(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0 && (zD || zC)) {
                if (zC) {
                    this.f4117w = 1;
                    this.f4111p = (int) motionEvent.getX();
                } else if (zD) {
                    this.f4117w = 2;
                    this.f4108m = (int) motionEvent.getY();
                }
                f(2);
                return true;
            }
        } else if (i10 == 2) {
            return true;
        }
        return false;
    }

    public final boolean c(float f10, float f11) {
        if (f11 >= this.f4113r - this.f4104i) {
            int i10 = this.f4110o;
            int i11 = this.f4109n;
            if (f10 >= i10 - (i11 / 2) && f10 <= (i11 / 2) + i10) {
                return true;
            }
        }
        return false;
    }

    public final boolean d(float f10, float f11) {
        RecyclerView recyclerView = this.f4114s;
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        boolean z10 = n4.n.d.d(recyclerView) == 1;
        int i10 = this.f4100e;
        if (z10) {
            if (f10 > i10 / 2) {
                return false;
            }
        } else if (f10 < this.f4112q - i10) {
            return false;
        }
        int i11 = this.f4107l;
        int i12 = this.f4106k / 2;
        return f11 >= ((float) (i11 - i12)) && f11 <= ((float) (i12 + i11));
    }

    public final void e(int i10) {
        RecyclerView recyclerView = this.f4114s;
        a aVar = this.B;
        recyclerView.removeCallbacks(aVar);
        this.f4114s.postDelayed(aVar, i10);
    }

    public final void f(int i10) {
        int i11;
        StateListDrawable stateListDrawable = this.f4099c;
        if (i10 == 2 && this.f4116v != 2) {
            stateListDrawable.setState(C);
            this.f4114s.removeCallbacks(this.B);
        }
        if (i10 == 0) {
            this.f4114s.invalidate();
        } else {
            g();
        }
        if (this.f4116v != 2 || i10 == 2) {
            i11 = i10 == 1 ? 1500 : 1200;
            this.f4116v = i10;
        }
        stateListDrawable.setState(D);
        e(i11);
        this.f4116v = i10;
    }

    public final void g() {
        int i10 = this.A;
        ValueAnimator valueAnimator = this.f4119z;
        if (i10 != 0) {
            if (i10 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        int i10;
        if (this.f4112q != this.f4114s.getWidth() || this.f4113r != this.f4114s.getHeight()) {
            this.f4112q = this.f4114s.getWidth();
            this.f4113r = this.f4114s.getHeight();
            f(0);
            return;
        }
        if (this.A != 0) {
            if (this.t) {
                int i11 = this.f4112q;
                int i12 = this.f4100e;
                int i13 = i11 - i12;
                int i14 = this.f4107l;
                int i15 = this.f4106k;
                int i16 = i14 - (i15 / 2);
                StateListDrawable stateListDrawable = this.f4099c;
                stateListDrawable.setBounds(0, 0, i12, i15);
                int i17 = this.f4113r;
                int i18 = this.f4101f;
                Drawable drawable = this.d;
                drawable.setBounds(0, 0, i18, i17);
                RecyclerView recyclerView2 = this.f4114s;
                WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
                if (n4.n.d.d(recyclerView2) == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i12, i16);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(1.0f, 1.0f);
                    i10 = -i12;
                } else {
                    canvas.translate(i13, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, i16);
                    stateListDrawable.draw(canvas);
                    i10 = -i13;
                }
                canvas.translate(i10, -i16);
            }
            if (this.f4115u) {
                int i19 = this.f4113r;
                int i20 = this.f4104i;
                int i21 = i19 - i20;
                int i22 = this.f4110o;
                int i23 = this.f4109n;
                int i24 = i22 - (i23 / 2);
                StateListDrawable stateListDrawable2 = this.f4102g;
                stateListDrawable2.setBounds(0, 0, i23, i20);
                int i25 = this.f4112q;
                int i26 = this.f4105j;
                Drawable drawable2 = this.f4103h;
                drawable2.setBounds(0, 0, i25, i26);
                canvas.translate(0.0f, i21);
                drawable2.draw(canvas);
                canvas.translate(i24, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i24, -i21);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:45:0x0106  */
    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void onTouchEvent(MotionEvent motionEvent) {
        int i10;
        int i11;
        if (this.f4116v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zD = d(motionEvent.getX(), motionEvent.getY());
            boolean zC = c(motionEvent.getX(), motionEvent.getY());
            if (zD || zC) {
                if (zC) {
                    this.f4117w = 1;
                    this.f4111p = (int) motionEvent.getX();
                } else if (zD) {
                    this.f4117w = 2;
                    this.f4108m = (int) motionEvent.getY();
                }
                f(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f4116v == 2) {
            this.f4108m = 0.0f;
            this.f4111p = 0.0f;
            f(1);
            this.f4117w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f4116v == 2) {
            g();
            int i12 = this.f4117w;
            int i13 = this.f4098b;
            if (i12 == 1) {
                float x = motionEvent.getX();
                int[] iArr = this.f4118y;
                iArr[0] = i13;
                int i14 = this.f4112q - i13;
                iArr[1] = i14;
                float fMax = Math.max(i13, Math.min(i14, x));
                if (Math.abs(this.f4110o - fMax) >= 2.0f) {
                    float f10 = this.f4111p;
                    int iComputeHorizontalScrollRange = this.f4114s.computeHorizontalScrollRange();
                    int iComputeHorizontalScrollOffset = this.f4114s.computeHorizontalScrollOffset();
                    int i15 = this.f4112q;
                    int i16 = iArr[1] - iArr[0];
                    if (i16 == 0) {
                        i11 = 0;
                    } else {
                        int i17 = iComputeHorizontalScrollRange - i15;
                        i11 = (int) (((fMax - f10) / i16) * i17);
                        int i18 = iComputeHorizontalScrollOffset + i11;
                        if (i18 >= i17 || i18 < 0) {
                            i11 = 0;
                        }
                    }
                    if (i11 != 0) {
                        this.f4114s.scrollBy(i11, 0);
                    }
                    this.f4111p = fMax;
                }
            }
            if (this.f4117w == 2) {
                float y7 = motionEvent.getY();
                int[] iArr2 = this.x;
                iArr2[0] = i13;
                int i19 = this.f4113r - i13;
                iArr2[1] = i19;
                float fMax2 = Math.max(i13, Math.min(i19, y7));
                if (Math.abs(this.f4107l - fMax2) < 2.0f) {
                    return;
                }
                float f11 = this.f4108m;
                int iComputeVerticalScrollRange = this.f4114s.computeVerticalScrollRange();
                int iComputeVerticalScrollOffset = this.f4114s.computeVerticalScrollOffset();
                int i20 = this.f4113r;
                int i21 = iArr2[1] - iArr2[0];
                if (i21 == 0) {
                    i10 = 0;
                } else {
                    int i22 = iComputeVerticalScrollRange - i20;
                    i10 = (int) (((fMax2 - f11) / i21) * i22);
                    int i23 = iComputeVerticalScrollOffset + i10;
                    if (i23 >= i22 || i23 < 0) {
                        i10 = 0;
                    }
                }
                if (i10 != 0) {
                    this.f4114s.scrollBy(0, i10);
                }
                this.f4108m = fMax2;
            }
        }
    }
}
