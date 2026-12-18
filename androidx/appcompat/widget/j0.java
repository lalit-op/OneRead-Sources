package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public abstract class j0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2438c;
    public final View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f2439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f2440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f2443i = new int[2];

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewParent parent = j0.this.d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            j0 j0Var = j0.this;
            j0Var.a();
            View view = j0Var.d;
            if (view.isEnabled() && !view.isLongClickable() && j0Var.c()) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                j0Var.f2441g = true;
            }
        }
    }

    public j0(View view) {
        this.d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f2436a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f2437b = tapTimeout;
        this.f2438c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        b bVar = this.f2440f;
        View view = this.d;
        if (bVar != null) {
            view.removeCallbacks(bVar);
        }
        a aVar = this.f2439e;
        if (aVar != null) {
            view.removeCallbacks(aVar);
        }
    }

    public abstract androidx.appcompat.view.menu.p b();

    public abstract boolean c();

    public boolean d() {
        androidx.appcompat.view.menu.p pVarB = b();
        if (pVarB == null || !pVarB.a()) {
            return true;
        }
        pVarB.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ce  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        h0 h0VarI;
        boolean z13 = this.f2441g;
        View view2 = this.d;
        if (z13) {
            androidx.appcompat.view.menu.p pVarB = b();
            if (pVarB == null || !pVarB.a() || (h0VarI = pVarB.i()) == null || !h0VarI.isShown()) {
                z12 = false;
            } else {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f2443i;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                h0VarI.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = h0VarI.b(motionEventObtainNoHistory, this.f2442h);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z14 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z14) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            z11 = z12 || !d();
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.f2442h = motionEvent.getPointerId(0);
                    if (this.f2439e == null) {
                        this.f2439e = new a();
                    }
                    view2.postDelayed(this.f2439e, this.f2437b);
                    if (this.f2440f == null) {
                        this.f2440f = new b();
                    }
                    view2.postDelayed(this.f2440f, this.f2438c);
                } else if (actionMasked2 == 1) {
                    a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f2442h);
                    if (iFindPointerIndex >= 0) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y7 = motionEvent.getY(iFindPointerIndex);
                        float f10 = this.f2436a;
                        float f11 = -f10;
                        if (!(x >= f11 && y7 >= f11 && x < ((float) (view2.getRight() - view2.getLeft())) + f10 && y7 < ((float) (view2.getBottom() - view2.getTop())) + f10)) {
                            a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            z10 = true;
                        }
                    }
                } else if (actionMasked2 == 3) {
                    a();
                }
                z10 = false;
            } else {
                z10 = false;
            }
            z11 = z10 && c();
            if (z11) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f2441g = z11;
        return z11 || z13;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f2441g = false;
        this.f2442h = -1;
        a aVar = this.f2439e;
        if (aVar != null) {
            this.d.removeCallbacks(aVar);
        }
    }
}
