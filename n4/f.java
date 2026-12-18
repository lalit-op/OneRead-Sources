package n4;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewParent f14724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewParent f14725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f14726c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f14727e;

    public f(View view) {
        this.f14726c = view;
    }

    public final boolean a(float f10, float f11, boolean z10) {
        ViewParent viewParentG;
        if (!this.d || (viewParentG = g(0)) == null) {
            return false;
        }
        try {
            return viewParentG.onNestedFling(this.f14726c, f10, f11, z10);
        } catch (AbstractMethodError e4) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentG + " does not implement interface method onNestedFling", e4);
            return false;
        }
    }

    public final boolean b(float f10, float f11) {
        ViewParent viewParentG;
        if (!this.d || (viewParentG = g(0)) == null) {
            return false;
        }
        try {
            return viewParentG.onNestedPreFling(this.f14726c, f10, f11);
        } catch (AbstractMethodError e4) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentG + " does not implement interface method onNestedPreFling", e4);
            return false;
        }
    }

    public final boolean c(int i10, int i11, int[] iArr, int[] iArr2) {
        return d(i10, i11, iArr, iArr2, 0);
    }

    public final boolean d(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        ViewParent viewParentG;
        int i13;
        int i14;
        int[] iArr3;
        if (!this.d || (viewParentG = g(i12)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        View view = this.f14726c;
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            i13 = iArr2[0];
            i14 = iArr2[1];
        } else {
            i13 = 0;
            i14 = 0;
        }
        if (iArr == null) {
            if (this.f14727e == null) {
                this.f14727e = new int[2];
            }
            iArr3 = this.f14727e;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        View view2 = this.f14726c;
        if (viewParentG instanceof g) {
            ((g) viewParentG).o(view2, i10, i11, iArr3, i12);
        } else if (i12 == 0) {
            try {
                viewParentG.onNestedPreScroll(view2, i10, i11, iArr3);
            } catch (AbstractMethodError e4) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentG + " does not implement interface method onNestedPreScroll", e4);
            }
        }
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i13;
            iArr2[1] = iArr2[1] - i14;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    public final void e(int i10, int i11, int i12, int[] iArr) {
        f(0, i10, 0, i11, null, i12, iArr);
    }

    public final boolean f(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        ViewParent viewParentG;
        int i15;
        int i16;
        int[] iArr3;
        if (!this.d || (viewParentG = g(i14)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        View view = this.f14726c;
        if (iArr != null) {
            view.getLocationInWindow(iArr);
            i15 = iArr[0];
            i16 = iArr[1];
        } else {
            i15 = 0;
            i16 = 0;
        }
        if (iArr2 == null) {
            if (this.f14727e == null) {
                this.f14727e = new int[2];
            }
            int[] iArr4 = this.f14727e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        View view2 = this.f14726c;
        if (viewParentG instanceof h) {
            ((h) viewParentG).k(view2, i10, i11, i12, i13, i14, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i12;
            iArr3[1] = iArr3[1] + i13;
            if (viewParentG instanceof g) {
                ((g) viewParentG).l(view2, i10, i11, i12, i13, i14);
            } else if (i14 == 0) {
                try {
                    viewParentG.onNestedScroll(view2, i10, i11, i12, i13);
                } catch (AbstractMethodError e4) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentG + " does not implement interface method onNestedScroll", e4);
                }
            }
        }
        if (iArr != null) {
            view.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i15;
            iArr[1] = iArr[1] - i16;
        }
        return true;
    }

    public final ViewParent g(int i10) {
        if (i10 == 0) {
            return this.f14724a;
        }
        if (i10 != 1) {
            return null;
        }
        return this.f14725b;
    }

    public final boolean h(int i10) {
        return g(i10) != null;
    }

    public final boolean i(int i10, int i11) {
        boolean zOnStartNestedScroll;
        if (h(i11)) {
            return true;
        }
        if (this.d) {
            View view = this.f14726c;
            View view2 = view;
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                boolean z10 = parent instanceof g;
                if (z10) {
                    zOnStartNestedScroll = ((g) parent).m(view2, view, i10, i11);
                } else if (i11 == 0) {
                    try {
                        zOnStartNestedScroll = parent.onStartNestedScroll(view2, view, i10);
                    } catch (AbstractMethodError e4) {
                        Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e4);
                        zOnStartNestedScroll = false;
                    }
                } else {
                    zOnStartNestedScroll = false;
                }
                if (zOnStartNestedScroll) {
                    if (i11 == 0) {
                        this.f14724a = parent;
                    } else if (i11 == 1) {
                        this.f14725b = parent;
                    }
                    if (z10) {
                        ((g) parent).n(view2, view, i10, i11);
                    } else if (i11 == 0) {
                        try {
                            parent.onNestedScrollAccepted(view2, view, i10);
                        } catch (AbstractMethodError e10) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e10);
                        }
                    }
                    return true;
                }
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
            }
        }
        return false;
    }

    public final void j(int i10) {
        ViewParent viewParentG = g(i10);
        if (viewParentG != null) {
            boolean z10 = viewParentG instanceof g;
            View view = this.f14726c;
            if (z10) {
                ((g) viewParentG).j(i10, view);
            } else if (i10 == 0) {
                try {
                    viewParentG.onStopNestedScroll(view);
                } catch (AbstractMethodError e4) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentG + " does not implement interface method onStopNestedScroll", e4);
                }
            }
            if (i10 == 0) {
                this.f14724a = null;
            } else {
                if (i10 != 1) {
                    return;
                }
                this.f14725b = null;
            }
        }
    }
}
