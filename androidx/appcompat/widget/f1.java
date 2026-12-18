package androidx.appcompat.widget;

import alldocumentreader.office.viewer.filereader.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f1 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static f1 f2280j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static f1 f2281k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f2282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f2283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2284c;
    public final a d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f2285e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g1 f2288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2289i;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            f1.this.c(false);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            f1.this.a();
        }
    }

    public f1(View view, CharSequence charSequence) {
        this.f2282a = view;
        this.f2283b = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = n4.p.f14746a;
        this.f2284c = Build.VERSION.SDK_INT >= 28 ? viewConfiguration.getScaledHoverSlop() : viewConfiguration.getScaledTouchSlop() / 2;
        this.f2286f = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        this.f2287g = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(f1 f1Var) {
        f1 f1Var2 = f2280j;
        if (f1Var2 != null) {
            f1Var2.f2282a.removeCallbacks(f1Var2.d);
        }
        f2280j = f1Var;
        if (f1Var != null) {
            f1Var.f2282a.postDelayed(f1Var.d, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        f1 f1Var = f2281k;
        View view = this.f2282a;
        if (f1Var == this) {
            f2281k = null;
            g1 g1Var = this.f2288h;
            if (g1Var != null) {
                View view2 = g1Var.f2304b;
                if (view2.getParent() != null) {
                    ((WindowManager) g1Var.f2303a.getSystemService("window")).removeView(view2);
                }
                this.f2288h = null;
                this.f2286f = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                this.f2287g = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f2280j == this) {
            b(null);
        }
        view.removeCallbacks(this.f2285e);
    }

    public final void c(boolean z10) {
        int height;
        int i10;
        int i11;
        long longPressTimeout;
        long j10;
        long j11;
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        View view = this.f2282a;
        if (n4.n.f.b(view)) {
            b(null);
            f1 f1Var = f2281k;
            if (f1Var != null) {
                f1Var.a();
            }
            f2281k = this;
            this.f2289i = z10;
            g1 g1Var = new g1(view.getContext());
            this.f2288h = g1Var;
            int width = this.f2286f;
            int i12 = this.f2287g;
            boolean z11 = this.f2289i;
            View view2 = g1Var.f2304b;
            boolean z12 = view2.getParent() != null;
            Context context = g1Var.f2303a;
            if (z12) {
                if (view2.getParent() != null) {
                    ((WindowManager) context.getSystemService("window")).removeView(view2);
                }
            }
            g1Var.f2305c.setText(this.f2283b);
            WindowManager.LayoutParams layoutParams = g1Var.d;
            layoutParams.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i12 + dimensionPixelOffset2;
                i10 = i12 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i10 = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(z11 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                for (Context context2 = view.getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    }
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
            } else {
                Rect rect = g1Var.f2306e;
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i11 = 0;
                } else {
                    Resources resources = context.getResources();
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i11 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                int[] iArr = g1Var.f2308g;
                rootView.getLocationOnScreen(iArr);
                int[] iArr2 = g1Var.f2307f;
                view.getLocationOnScreen(iArr2);
                int i13 = iArr2[i11] - iArr[i11];
                iArr2[i11] = i13;
                iArr2[1] = iArr2[1] - iArr[1];
                layoutParams.x = (i13 + width) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, i11);
                view2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i14 = iArr2[1];
                int i15 = ((i10 + i14) - dimensionPixelOffset3) - measuredHeight;
                int i16 = i14 + height + dimensionPixelOffset3;
                if (!z11 ? measuredHeight + i16 > rect.height() : i15 >= 0) {
                    layoutParams.y = i15;
                } else {
                    layoutParams.y = i16;
                }
            }
            ((WindowManager) context.getSystemService("window")).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.f2289i) {
                j11 = 2500;
            } else {
                if ((n4.n.c.g(view) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j10 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j10 = 15000;
                }
                j11 = j10 - longPressTimeout;
            }
            b bVar = this.f2285e;
            view.removeCallbacks(bVar);
            view.postDelayed(bVar, j11);
        }
    }

    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        boolean z10;
        if (this.f2288h != null && this.f2289i) {
            return false;
        }
        View view2 = this.f2282a;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                this.f2286f = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                this.f2287g = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                a();
            }
        } else if (view2.isEnabled() && this.f2288h == null) {
            int x = (int) motionEvent.getX();
            int y7 = (int) motionEvent.getY();
            int iAbs = Math.abs(x - this.f2286f);
            int i10 = this.f2284c;
            if (iAbs > i10 || Math.abs(y7 - this.f2287g) > i10) {
                this.f2286f = x;
                this.f2287g = y7;
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                b(this);
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f2286f = view.getWidth() / 2;
        this.f2287g = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }
}
