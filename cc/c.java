package cc;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.WeakHashMap;
import n4.n;
import n4.s;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c<V extends View> extends e<V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f5080c;
    public OverScroller d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5083g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5084h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public VelocityTracker f5085i;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CoordinatorLayout f5086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final V f5087b;

        public a(CoordinatorLayout coordinatorLayout, V v10) {
            this.f5086a = coordinatorLayout;
            this.f5087b = v10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar;
            OverScroller overScroller;
            V v10 = this.f5087b;
            if (v10 == null || (overScroller = (cVar = c.this).d) == null) {
                return;
            }
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            CoordinatorLayout coordinatorLayout = this.f5086a;
            if (!zComputeScrollOffset) {
                cVar.y(v10, coordinatorLayout);
                return;
            }
            cVar.A(coordinatorLayout, v10, cVar.d.getCurrY());
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.m(v10, this);
        }
    }

    public c() {
        this.f5082f = -1;
        this.f5084h = -1;
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5082f = -1;
        this.f5084h = -1;
    }

    public final void A(CoordinatorLayout coordinatorLayout, View view, int i10) {
        z(coordinatorLayout, view, i10, Integer.MIN_VALUE, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean g(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f5084h < 0) {
            this.f5084h = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f5081e) {
            int i10 = this.f5082f;
            if (i10 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i10)) == -1) {
                return false;
            }
            int y7 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y7 - this.f5083g) > this.f5084h) {
                this.f5083g = y7;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f5082f = -1;
            int x = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            boolean z10 = u(v10) && coordinatorLayout.t(v10, x, y10);
            this.f5081e = z10;
            if (z10) {
                this.f5083g = y10;
                this.f5082f = motionEvent.getPointerId(0);
                if (this.f5085i == null) {
                    this.f5085i = VelocityTracker.obtain();
                }
                OverScroller overScroller = this.d;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.d.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f5085i;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00db A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:47:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean r(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        boolean z10;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f5082f);
                if (iFindPointerIndex == -1) {
                    return false;
                }
                int y7 = (int) motionEvent.getY(iFindPointerIndex);
                int i10 = this.f5083g - y7;
                this.f5083g = y7;
                z(coordinatorLayout, v10, x() - i10, v(v10), 0);
            } else if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i11 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.f5082f = motionEvent.getPointerId(i11);
                    this.f5083g = (int) (motionEvent.getY(i11) + 0.5f);
                }
            }
            z10 = false;
            velocityTracker2 = this.f5085i;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return !this.f5081e || z10;
        }
        VelocityTracker velocityTracker3 = this.f5085i;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.f5085i.computeCurrentVelocity(1000);
            float yVelocity = this.f5085i.getYVelocity(this.f5082f);
            int i12 = -w(v10);
            a aVar = this.f5080c;
            if (aVar != null) {
                v10.removeCallbacks(aVar);
                this.f5080c = null;
            }
            if (this.d == null) {
                this.d = new OverScroller(v10.getContext());
            }
            this.d.fling(0, s(), 0, Math.round(yVelocity), 0, 0, i12, 0);
            if (this.d.computeScrollOffset()) {
                a aVar2 = new a(coordinatorLayout, v10);
                this.f5080c = aVar2;
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                n.c.m(v10, aVar2);
            } else {
                y(v10, coordinatorLayout);
            }
            z10 = true;
        }
        this.f5081e = false;
        this.f5082f = -1;
        velocityTracker = this.f5085i;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f5085i = null;
        }
        velocityTracker2 = this.f5085i;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f5081e) {
            return true;
        }
        z10 = false;
        this.f5081e = false;
        this.f5082f = -1;
        velocityTracker = this.f5085i;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f5085i = null;
        }
        velocityTracker2 = this.f5085i;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f5081e) {
            return true;
        }
    }

    public boolean u(V v10) {
        return false;
    }

    public int v(V v10) {
        return -v10.getHeight();
    }

    public int w(V v10) {
        return v10.getHeight();
    }

    public int x() {
        return s();
    }

    public void y(View view, CoordinatorLayout coordinatorLayout) {
    }

    public int z(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12) {
        int iN;
        int iS = s();
        if (i11 == 0 || iS < i11 || iS > i12 || iS == (iN = a0.a.n(i10, i11, i12))) {
            return 0;
        }
        f fVar = this.f5092a;
        if (fVar != null) {
            fVar.b(iN);
        } else {
            this.f5093b = iN;
        }
        return iS - iN;
    }
}
