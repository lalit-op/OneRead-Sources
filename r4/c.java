package r4;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;
import n4.n;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f15715w = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15717b;
    public float[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f15719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f15720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f15721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f15722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f15723i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f15724j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f15725k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f15726l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f15727m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f15728n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f15729o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f15730p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final OverScroller f15731q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AbstractC0185c f15732r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public View f15733s;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ViewGroup f15734u;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15718c = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b f15735v = new b();

    public static class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.this.p(0);
        }
    }

    /* JADX INFO: renamed from: r4.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0185c {
        public abstract int a(View view, int i10);

        public abstract int b(View view, int i10);

        public int c(View view) {
            return 0;
        }

        public int d() {
            return 0;
        }

        public void e(int i10, int i11) {
        }

        public void f() {
        }

        public void g(int i10, View view) {
        }

        public abstract void h(int i10);

        public abstract void i(View view, int i10, int i11);

        public abstract void j(View view, float f10, float f11);

        public abstract boolean k(int i10, View view);
    }

    public c(Context context, ViewGroup viewGroup, AbstractC0185c abstractC0185c) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0185c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f15734u = viewGroup;
        this.f15732r = abstractC0185c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f15729o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f15717b = viewConfiguration.getScaledTouchSlop();
        this.f15727m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f15728n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f15731q = new OverScroller(context, f15715w);
    }

    public final void a() {
        this.f15718c = -1;
        float[] fArr = this.d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f15719e, 0.0f);
            Arrays.fill(this.f15720f, 0.0f);
            Arrays.fill(this.f15721g, 0.0f);
            Arrays.fill(this.f15722h, 0);
            Arrays.fill(this.f15723i, 0);
            Arrays.fill(this.f15724j, 0);
            this.f15725k = 0;
        }
        VelocityTracker velocityTracker = this.f15726l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f15726l = null;
        }
    }

    public final void b(int i10, View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f15734u;
        if (parent != viewGroup) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
        }
        this.f15733s = view;
        this.f15718c = i10;
        this.f15732r.g(i10, view);
        p(1);
    }

    public final boolean c(float f10, float f11, int i10, int i11) {
        float fAbs = Math.abs(f10);
        float fAbs2 = Math.abs(f11);
        if ((this.f15722h[i10] & i11) != i11 || (this.f15730p & i11) == 0 || (this.f15724j[i10] & i11) == i11 || (this.f15723i[i10] & i11) == i11) {
            return false;
        }
        int i12 = this.f15717b;
        if (fAbs <= i12 && fAbs2 <= i12) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            this.f15732r.getClass();
        }
        return (this.f15723i[i10] & i11) == 0 && fAbs > ((float) this.f15717b);
    }

    public final boolean d(View view, float f10, float f11) {
        if (view == null) {
            return false;
        }
        AbstractC0185c abstractC0185c = this.f15732r;
        boolean z10 = abstractC0185c.c(view) > 0;
        boolean z11 = abstractC0185c.d() > 0;
        if (z10 && z11) {
            float f12 = (f11 * f11) + (f10 * f10);
            int i10 = this.f15717b;
            return f12 > ((float) (i10 * i10));
        }
        if (z10) {
            return Math.abs(f10) > ((float) this.f15717b);
        }
        return z11 && Math.abs(f11) > ((float) this.f15717b);
    }

    public final void e(int i10) {
        float[] fArr = this.d;
        if (fArr != null) {
            int i11 = this.f15725k;
            int i12 = 1 << i10;
            if ((i12 & i11) != 0) {
                fArr[i10] = 0.0f;
                this.f15719e[i10] = 0.0f;
                this.f15720f[i10] = 0.0f;
                this.f15721g[i10] = 0.0f;
                this.f15722h[i10] = 0;
                this.f15723i[i10] = 0;
                this.f15724j[i10] = 0;
                this.f15725k = (~i12) & i11;
            }
        }
    }

    public final int f(int i10, int i11, int i12) {
        if (i10 == 0) {
            return 0;
        }
        int width = this.f15734u.getWidth();
        float f10 = width / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i10) / width) - 0.5f) * 0.47123894f)) * f10) + f10;
        int iAbs = Math.abs(i11);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / i12) + 1.0f) * 256.0f), 600);
    }

    public final boolean g() {
        if (this.f15716a == 2) {
            OverScroller overScroller = this.f15731q;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f15733s.getLeft();
            int top = currY - this.f15733s.getTop();
            if (left != 0) {
                n.h(left, this.f15733s);
            }
            if (top != 0) {
                n.i(top, this.f15733s);
            }
            if (left != 0 || top != 0) {
                this.f15732r.i(this.f15733s, currX, currY);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                this.f15734u.post(this.f15735v);
            }
        }
        return this.f15716a == 2;
    }

    public final View h(int i10, int i11) {
        ViewGroup viewGroup = this.f15734u;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f15732r.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean i(int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int left = this.f15733s.getLeft();
        int top = this.f15733s.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        OverScroller overScroller = this.f15731q;
        if (i14 == 0 && i15 == 0) {
            overScroller.abortAnimation();
            p(0);
            return false;
        }
        View view = this.f15733s;
        int i16 = (int) this.f15728n;
        int i17 = (int) this.f15727m;
        int iAbs = Math.abs(i12);
        if (iAbs < i16) {
            i12 = 0;
        } else if (iAbs > i17) {
            i12 = i12 > 0 ? i17 : -i17;
        }
        int i18 = (int) this.f15728n;
        int iAbs2 = Math.abs(i13);
        if (iAbs2 < i18) {
            i13 = 0;
        } else if (iAbs2 > i17) {
            i13 = i13 > 0 ? i17 : -i17;
        }
        int iAbs3 = Math.abs(i14);
        int iAbs4 = Math.abs(i15);
        int iAbs5 = Math.abs(i12);
        int iAbs6 = Math.abs(i13);
        int i19 = iAbs5 + iAbs6;
        int i20 = iAbs3 + iAbs4;
        if (i12 != 0) {
            f10 = iAbs5;
            f11 = i19;
        } else {
            f10 = iAbs3;
            f11 = i20;
        }
        float f14 = f10 / f11;
        if (i13 != 0) {
            f12 = iAbs6;
            f13 = i19;
        } else {
            f12 = iAbs4;
            f13 = i20;
        }
        float f15 = f12 / f13;
        AbstractC0185c abstractC0185c = this.f15732r;
        overScroller.startScroll(left, top, i14, i15, (int) ((f(i15, i13, abstractC0185c.d()) * f15) + (f(i14, i12, abstractC0185c.c(view)) * f14)));
        p(2);
        return true;
    }

    public final boolean j(int i10) {
        if ((this.f15725k & (1 << i10)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i10 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public final void k(MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f15726l == null) {
            this.f15726l = VelocityTracker.obtain();
        }
        this.f15726l.addMovement(motionEvent);
        int i11 = 0;
        AbstractC0185c abstractC0185c = this.f15732r;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y7 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewH = h((int) x, (int) y7);
            n(pointerId, x, y7);
            t(pointerId, viewH);
            if ((this.f15722h[pointerId] & this.f15730p) != 0) {
                abstractC0185c.f();
                return;
            }
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.f15716a != 1) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (i11 < pointerCount) {
                        int pointerId2 = motionEvent.getPointerId(i11);
                        if (j(pointerId2)) {
                            float x6 = motionEvent.getX(i11);
                            float y10 = motionEvent.getY(i11);
                            float f10 = x6 - this.d[pointerId2];
                            float f11 = y10 - this.f15719e[pointerId2];
                            m(pointerId2, f10, f11);
                            if (this.f15716a != 1) {
                                View viewH2 = h((int) x6, (int) y10);
                                if (d(viewH2, f10, f11) && t(pointerId2, viewH2)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        i11++;
                    }
                } else {
                    if (!j(this.f15718c)) {
                        return;
                    }
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f15718c);
                    float x10 = motionEvent.getX(iFindPointerIndex);
                    float y11 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f15720f;
                    int i12 = this.f15718c;
                    int i13 = (int) (x10 - fArr[i12]);
                    int i14 = (int) (y11 - this.f15721g[i12]);
                    int left = this.f15733s.getLeft() + i13;
                    int top = this.f15733s.getTop() + i14;
                    int left2 = this.f15733s.getLeft();
                    int top2 = this.f15733s.getTop();
                    if (i13 != 0) {
                        left = abstractC0185c.a(this.f15733s, left);
                        n.h(left - left2, this.f15733s);
                    }
                    if (i14 != 0) {
                        top = abstractC0185c.b(this.f15733s, top);
                        n.i(top - top2, this.f15733s);
                    }
                    if (i13 != 0 || i14 != 0) {
                        abstractC0185c.i(this.f15733s, left, top);
                    }
                }
                o(motionEvent);
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked != 5) {
                    if (actionMasked != 6) {
                        return;
                    }
                    int pointerId3 = motionEvent.getPointerId(actionIndex);
                    if (this.f15716a == 1 && pointerId3 == this.f15718c) {
                        int pointerCount2 = motionEvent.getPointerCount();
                        while (true) {
                            if (i11 >= pointerCount2) {
                                i10 = -1;
                                break;
                            }
                            int pointerId4 = motionEvent.getPointerId(i11);
                            if (pointerId4 != this.f15718c) {
                                View viewH3 = h((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                                View view = this.f15733s;
                                if (viewH3 == view && t(pointerId4, view)) {
                                    i10 = this.f15718c;
                                    break;
                                }
                            }
                            i11++;
                        }
                        if (i10 == -1) {
                            l();
                        }
                    }
                    e(pointerId3);
                    return;
                }
                int pointerId5 = motionEvent.getPointerId(actionIndex);
                float x11 = motionEvent.getX(actionIndex);
                float y12 = motionEvent.getY(actionIndex);
                n(pointerId5, x11, y12);
                if (this.f15716a == 0) {
                    t(pointerId5, h((int) x11, (int) y12));
                    if ((this.f15722h[pointerId5] & this.f15730p) != 0) {
                        abstractC0185c.f();
                        return;
                    }
                    return;
                }
                int i15 = (int) x11;
                int i16 = (int) y12;
                View view2 = this.f15733s;
                if (view2 != null && i15 >= view2.getLeft() && i15 < view2.getRight() && i16 >= view2.getTop() && i16 < view2.getBottom()) {
                    i11 = 1;
                }
                if (i11 != 0) {
                    t(pointerId5, this.f15733s);
                    return;
                }
                return;
            }
            if (this.f15716a == 1) {
                this.t = true;
                abstractC0185c.j(this.f15733s, 0.0f, 0.0f);
                this.t = false;
                if (this.f15716a == 1) {
                    p(0);
                }
            }
        } else if (this.f15716a == 1) {
            l();
        }
        a();
    }

    public final void l() {
        VelocityTracker velocityTracker = this.f15726l;
        float f10 = this.f15727m;
        velocityTracker.computeCurrentVelocity(1000, f10);
        float xVelocity = this.f15726l.getXVelocity(this.f15718c);
        float f11 = this.f15728n;
        float fAbs = Math.abs(xVelocity);
        float f12 = 0.0f;
        if (fAbs < f11) {
            xVelocity = 0.0f;
        } else if (fAbs > f10) {
            xVelocity = xVelocity > 0.0f ? f10 : -f10;
        }
        float yVelocity = this.f15726l.getYVelocity(this.f15718c);
        float f13 = this.f15728n;
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 >= f13) {
            if (fAbs2 > f10) {
                if (yVelocity <= 0.0f) {
                    f10 = -f10;
                }
                f12 = f10;
            } else {
                f12 = yVelocity;
            }
        }
        this.t = true;
        this.f15732r.j(this.f15733s, xVelocity, f12);
        this.t = false;
        if (this.f15716a == 1) {
            p(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3, types: [r4.c$c] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void m(int i10, float f10, float f11) {
        boolean zC = c(f10, f11, i10, 1);
        ?? r0 = zC;
        if (c(f11, f10, i10, 4)) {
            r0 = (zC ? 1 : 0) | 4;
        }
        ?? r3 = r0;
        if (c(f10, f11, i10, 2)) {
            r3 = (r0 == true ? 1 : 0) | 2;
        }
        ?? r10 = r3;
        if (c(f11, f10, i10, 8)) {
            r10 = (r3 == true ? 1 : 0) | 8;
        }
        if (r10 != 0) {
            int[] iArr = this.f15723i;
            iArr[i10] = (iArr[i10] | r10) == true ? 1 : 0;
            this.f15732r.e(r10, i10);
        }
    }

    public final void n(int i10, float f10, float f11) {
        float[] fArr = this.d;
        if (fArr == null || fArr.length <= i10) {
            int i11 = i10 + 1;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f15719e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f15720f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f15721g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f15722h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f15723i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f15724j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.d = fArr2;
            this.f15719e = fArr3;
            this.f15720f = fArr4;
            this.f15721g = fArr5;
            this.f15722h = iArr;
            this.f15723i = iArr2;
            this.f15724j = iArr3;
        }
        float[] fArr9 = this.d;
        this.f15720f[i10] = f10;
        fArr9[i10] = f10;
        float[] fArr10 = this.f15719e;
        this.f15721g[i10] = f11;
        fArr10[i10] = f11;
        int[] iArr7 = this.f15722h;
        int i12 = (int) f10;
        int i13 = (int) f11;
        ViewGroup viewGroup = this.f15734u;
        int left = viewGroup.getLeft();
        int i14 = this.f15729o;
        int i15 = i12 < left + i14 ? 1 : 0;
        if (i13 < viewGroup.getTop() + i14) {
            i15 |= 4;
        }
        if (i12 > viewGroup.getRight() - i14) {
            i15 |= 2;
        }
        if (i13 > viewGroup.getBottom() - i14) {
            i15 |= 8;
        }
        iArr7[i10] = i15;
        this.f15725k = (1 << i10) | this.f15725k;
    }

    public final void o(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if (j(pointerId)) {
                float x = motionEvent.getX(i10);
                float y7 = motionEvent.getY(i10);
                this.f15720f[pointerId] = x;
                this.f15721g[pointerId] = y7;
            }
        }
    }

    public final void p(int i10) {
        this.f15734u.removeCallbacks(this.f15735v);
        if (this.f15716a != i10) {
            this.f15716a = i10;
            this.f15732r.h(i10);
            if (this.f15716a == 0) {
                this.f15733s = null;
            }
        }
    }

    public final boolean q(int i10, int i11) {
        if (this.t) {
            return i(i10, i11, (int) this.f15726l.getXVelocity(this.f15718c), (int) this.f15726l.getYVelocity(this.f15718c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    public final boolean r(MotionEvent motionEvent) {
        View viewH;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f15726l == null) {
            this.f15726l = VelocityTracker.obtain();
        }
        this.f15726l.addMovement(motionEvent);
        AbstractC0185c abstractC0185c = this.f15732r;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y7 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            n(pointerId, x, y7);
            View viewH2 = h((int) x, (int) y7);
            if (viewH2 == this.f15733s && this.f15716a == 2) {
                t(pointerId, viewH2);
            }
            if ((this.f15722h[pointerId] & this.f15730p) != 0) {
                abstractC0185c.f();
            }
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x6 = motionEvent.getX(actionIndex);
                float y10 = motionEvent.getY(actionIndex);
                n(pointerId2, x6, y10);
                int i10 = this.f15716a;
                if (i10 == 0) {
                    if ((this.f15722h[pointerId2] & this.f15730p) != 0) {
                        abstractC0185c.f();
                    }
                } else if (i10 == 2 && (viewH = h((int) x6, (int) y10)) == this.f15733s) {
                    t(pointerId2, viewH);
                }
            } else if (actionMasked == 6) {
                e(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.d != null && this.f15719e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i11 = 0; i11 < pointerCount; i11++) {
                int pointerId3 = motionEvent.getPointerId(i11);
                if (j(pointerId3)) {
                    float x10 = motionEvent.getX(i11);
                    float y11 = motionEvent.getY(i11);
                    float f10 = x10 - this.d[pointerId3];
                    float f11 = y11 - this.f15719e[pointerId3];
                    View viewH3 = h((int) x10, (int) y11);
                    boolean z10 = viewH3 != null && d(viewH3, f10, f11);
                    if (!z10) {
                        m(pointerId3, f10, f11);
                        if (this.f15716a != 1) {
                            break;
                        }
                    } else {
                        int left = viewH3.getLeft();
                        int iA = abstractC0185c.a(viewH3, ((int) f10) + left);
                        int top = viewH3.getTop();
                        int iB = abstractC0185c.b(viewH3, ((int) f11) + top);
                        int iC = abstractC0185c.c(viewH3);
                        int iD = abstractC0185c.d();
                        if ((iC == 0 || (iC > 0 && iA == left)) && (iD == 0 || (iD > 0 && iB == top))) {
                            break;
                        }
                        m(pointerId3, f10, f11);
                        if (this.f15716a != 1 || (z10 && t(pointerId3, viewH3))) {
                            break;
                        }
                    }
                }
            }
            o(motionEvent);
        }
        return this.f15716a == 1;
    }

    public final boolean s(View view, int i10, int i11) {
        this.f15733s = view;
        this.f15718c = -1;
        boolean zI = i(i10, i11, 0, 0);
        if (!zI && this.f15716a == 0 && this.f15733s != null) {
            this.f15733s = null;
        }
        return zI;
    }

    public final boolean t(int i10, View view) {
        if (view == this.f15733s && this.f15718c == i10) {
            return true;
        }
        if (view == null || !this.f15732r.k(i10, view)) {
            return false;
        }
        this.f15718c = i10;
        b(i10, view);
        return true;
    }
}
