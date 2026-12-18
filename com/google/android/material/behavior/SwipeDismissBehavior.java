package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import r4.c;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f7454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7456c = 2;
    public final float d = 0.5f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f7457e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f7458f = 0.5f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f7459g = new a();

    public class a extends c.AbstractC0185c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7461b = -1;

        public a() {
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0019  */
        /* JADX WARN: Code duplicated, block: B:13:0x0021  */
        @Override // r4.c.AbstractC0185c
        public final int a(View view, int i10) {
            int width;
            int width2;
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            boolean z10 = n.d.d(view) == 1;
            int i11 = SwipeDismissBehavior.this.f7456c;
            if (i11 == 0) {
                if (z10) {
                    width = this.f7460a - view.getWidth();
                    width2 = this.f7460a;
                } else {
                    width = this.f7460a;
                    width2 = view.getWidth() + width;
                }
            } else if (i11 != 1) {
                width = this.f7460a - view.getWidth();
                width2 = view.getWidth() + this.f7460a;
            } else if (z10) {
                width = this.f7460a;
                width2 = view.getWidth() + width;
            } else {
                width = this.f7460a - view.getWidth();
                width2 = this.f7460a;
            }
            return Math.min(Math.max(width, i10), width2);
        }

        @Override // r4.c.AbstractC0185c
        public final int b(View view, int i10) {
            return view.getTop();
        }

        @Override // r4.c.AbstractC0185c
        public final int c(View view) {
            return view.getWidth();
        }

        @Override // r4.c.AbstractC0185c
        public final void g(int i10, View view) {
            this.f7461b = i10;
            this.f7460a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // r4.c.AbstractC0185c
        public final void h(int i10) {
            SwipeDismissBehavior.this.getClass();
        }

        @Override // r4.c.AbstractC0185c
        public final void i(View view, int i10, int i11) {
            float f10 = this.f7460a;
            float width = view.getWidth();
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            float f11 = (width * swipeDismissBehavior.f7457e) + f10;
            float width2 = (view.getWidth() * swipeDismissBehavior.f7458f) + this.f7460a;
            float f12 = i10;
            if (f12 <= f11) {
                view.setAlpha(1.0f);
            } else if (f12 >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((f12 - f11) / (width2 - f11))), 1.0f));
            }
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0053  */
        /* JADX WARN: Code duplicated, block: B:28:0x0055  */
        @Override // r4.c.AbstractC0185c
        public final void j(View view, float f10, float f11) {
            boolean z10;
            int i10;
            this.f7461b = -1;
            int width = view.getWidth();
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            boolean z11 = true;
            if (f10 != 0.0f) {
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                boolean z12 = n.d.d(view) == 1;
                int i11 = swipeDismissBehavior.f7456c;
                if (i11 != 2 && (i11 != 0 ? i11 != 1 || (!z12 ? f10 < 0.0f : f10 > 0.0f) : !z12 ? f10 > 0.0f : f10 < 0.0f)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                if (Math.abs(view.getLeft() - this.f7460a) >= Math.round(view.getWidth() * swipeDismissBehavior.d)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                int left = view.getLeft();
                int i12 = this.f7460a;
                i10 = left < i12 ? i12 - width : i12 + width;
            } else {
                i10 = this.f7460a;
                z11 = false;
            }
            if (swipeDismissBehavior.f7454a.q(i10, view.getTop())) {
                b bVar = new b(view, z11);
                WeakHashMap<View, s> weakHashMap2 = n.f14736a;
                n.c.m(view, bVar);
            }
        }

        @Override // r4.c.AbstractC0185c
        public final boolean k(int i10, View view) {
            int i11 = this.f7461b;
            return (i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.s(view);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f7463a;

        public b(View view, boolean z10) {
            this.f7463a = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = SwipeDismissBehavior.this.f7454a;
            if (cVar == null || !cVar.g()) {
                return;
            }
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.m(this.f7463a, this);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean g(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        boolean zT = this.f7455b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zT = coordinatorLayout.t(v10, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f7455b = zT;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f7455b = false;
        }
        if (!zT) {
            return false;
        }
        if (this.f7454a == null) {
            this.f7454a = new c(coordinatorLayout.getContext(), coordinatorLayout, this.f7459g);
        }
        return this.f7454a.r(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean h(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        if (n.c.c(v10) == 0) {
            n.c.s(v10, 1);
            n.j(1048576, v10);
            n.g(0, v10);
            if (s(v10)) {
                n.k(v10, o4.b.a.f14978l, new ec.b(this));
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean r(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        c cVar = this.f7454a;
        if (cVar == null) {
            return false;
        }
        cVar.k(motionEvent);
        return true;
    }

    public boolean s(View view) {
        return true;
    }
}
