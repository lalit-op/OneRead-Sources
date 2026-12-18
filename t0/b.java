package t0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;

/* JADX INFO: loaded from: classes.dex */
public class b extends Drawable implements Drawable.Callback {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f16105m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f16106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f16107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f16108c;
    public Drawable d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16110f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f16112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f16113i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f16114j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f16115k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0198b f16116l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16109e = FunctionEval.FunctionID.EXTERNAL_FUNC;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16111g = -1;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f16117a;

        public a(d dVar) {
            this.f16117a = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = this.f16117a;
            bVar.a(true);
            bVar.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: t0.b$b, reason: collision with other inner class name */
    public static class C0198b implements Drawable.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Drawable.Callback f16118a;

        @Override // android.graphics.drawable.Drawable.Callback
        public final void invalidateDrawable(Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
            Drawable.Callback callback = this.f16118a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j10);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f16118a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    public static abstract class c extends Drawable.ConstantState {
        public boolean A;
        public ColorFilter B;
        public boolean C;
        public ColorStateList D;
        public PorterDuff.Mode E;
        public boolean F;
        public boolean G;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f16119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Resources f16120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f16121c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f16122e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SparseArray<Drawable.ConstantState> f16123f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Drawable[] f16124g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f16125h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f16126i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f16127j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Rect f16128k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f16129l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f16130m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f16131n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f16132o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f16133p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f16134q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f16135r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f16136s;
        public boolean t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f16137u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public boolean f16138v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public boolean f16139w;
        public int x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f16140y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f16141z;

        public c(c cVar, b bVar, Resources resources) {
            this.f16121c = 160;
            this.f16126i = false;
            this.f16129l = false;
            this.f16139w = true;
            this.f16140y = 0;
            this.f16141z = 0;
            this.f16119a = bVar;
            this.f16120b = resources != null ? resources : cVar != null ? cVar.f16120b : null;
            int i10 = cVar != null ? cVar.f16121c : 0;
            int i11 = b.f16105m;
            i10 = resources != null ? resources.getDisplayMetrics().densityDpi : i10;
            int i12 = i10 != 0 ? i10 : 160;
            this.f16121c = i12;
            if (cVar == null) {
                this.f16124g = new Drawable[10];
                this.f16125h = 0;
                return;
            }
            this.d = cVar.d;
            this.f16122e = cVar.f16122e;
            this.f16137u = true;
            this.f16138v = true;
            this.f16126i = cVar.f16126i;
            this.f16129l = cVar.f16129l;
            this.f16139w = cVar.f16139w;
            this.x = cVar.x;
            this.f16140y = cVar.f16140y;
            this.f16141z = cVar.f16141z;
            this.A = cVar.A;
            this.B = cVar.B;
            this.C = cVar.C;
            this.D = cVar.D;
            this.E = cVar.E;
            this.F = cVar.F;
            this.G = cVar.G;
            if (cVar.f16121c == i12) {
                if (cVar.f16127j) {
                    this.f16128k = new Rect(cVar.f16128k);
                    this.f16127j = true;
                }
                if (cVar.f16130m) {
                    this.f16131n = cVar.f16131n;
                    this.f16132o = cVar.f16132o;
                    this.f16133p = cVar.f16133p;
                    this.f16134q = cVar.f16134q;
                    this.f16130m = true;
                }
            }
            if (cVar.f16135r) {
                this.f16136s = cVar.f16136s;
                this.f16135r = true;
            }
            if (cVar.t) {
                this.t = true;
            }
            Drawable[] drawableArr = cVar.f16124g;
            this.f16124g = new Drawable[drawableArr.length];
            this.f16125h = cVar.f16125h;
            SparseArray<Drawable.ConstantState> sparseArray = cVar.f16123f;
            this.f16123f = sparseArray != null ? sparseArray.clone() : new SparseArray<>(this.f16125h);
            int i13 = this.f16125h;
            for (int i14 = 0; i14 < i13; i14++) {
                Drawable drawable = drawableArr[i14];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f16123f.put(i14, constantState);
                    } else {
                        this.f16124g[i14] = drawableArr[i14];
                    }
                }
            }
        }

        public final int a(Drawable drawable) {
            int i10 = this.f16125h;
            if (i10 >= this.f16124g.length) {
                int i11 = i10 + 10;
                d.a aVar = (d.a) this;
                Drawable[] drawableArr = new Drawable[i11];
                System.arraycopy(aVar.f16124g, 0, drawableArr, 0, i10);
                aVar.f16124g = drawableArr;
                int[][] iArr = new int[i11][];
                System.arraycopy(aVar.H, 0, iArr, 0, i10);
                aVar.H = iArr;
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f16119a);
            this.f16124g[i10] = drawable;
            this.f16125h++;
            this.f16122e = drawable.getChangingConfigurations() | this.f16122e;
            this.f16135r = false;
            this.t = false;
            this.f16128k = null;
            this.f16127j = false;
            this.f16130m = false;
            this.f16137u = false;
            return i10;
        }

        public final void b() {
            this.f16130m = true;
            c();
            int i10 = this.f16125h;
            Drawable[] drawableArr = this.f16124g;
            this.f16132o = -1;
            this.f16131n = -1;
            this.f16134q = 0;
            this.f16133p = 0;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f16131n) {
                    this.f16131n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f16132o) {
                    this.f16132o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f16133p) {
                    this.f16133p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f16134q) {
                    this.f16134q = minimumHeight;
                }
            }
        }

        public final void c() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f16123f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i10 = 0; i10 < size; i10++) {
                    int iKeyAt = this.f16123f.keyAt(i10);
                    Drawable.ConstantState constantStateValueAt = this.f16123f.valueAt(i10);
                    Drawable[] drawableArr = this.f16124g;
                    Drawable drawableNewDrawable = constantStateValueAt.newDrawable(this.f16120b);
                    if (Build.VERSION.SDK_INT >= 23) {
                        drawableNewDrawable.setLayoutDirection(this.x);
                    }
                    Drawable drawableMutate = drawableNewDrawable.mutate();
                    drawableMutate.setCallback(this.f16119a);
                    drawableArr[iKeyAt] = drawableMutate;
                }
                this.f16123f = null;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            int i10 = this.f16125h;
            Drawable[] drawableArr = this.f16124g;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f16123f.get(i11);
                    if (constantState != null && constantState.canApplyTheme()) {
                        return true;
                    }
                } else if (drawable.canApplyTheme()) {
                    return true;
                }
            }
            return false;
        }

        public final Drawable d(int i10) {
            int iIndexOfKey;
            Drawable drawable = this.f16124g[i10];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f16123f;
            if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i10)) < 0) {
                return null;
            }
            Drawable drawableNewDrawable = this.f16123f.valueAt(iIndexOfKey).newDrawable(this.f16120b);
            if (Build.VERSION.SDK_INT >= 23) {
                drawableNewDrawable.setLayoutDirection(this.x);
            }
            Drawable drawableMutate = drawableNewDrawable.mutate();
            drawableMutate.setCallback(this.f16119a);
            this.f16124g[i10] = drawableMutate;
            this.f16123f.removeAt(iIndexOfKey);
            if (this.f16123f.size() == 0) {
                this.f16123f = null;
            }
            return drawableMutate;
        }

        public abstract void e();

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return this.d | this.f16122e;
        }
    }

    public final void a(boolean z10) {
        boolean z11;
        boolean z12 = true;
        this.f16110f = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable = this.f16108c;
        if (drawable != null) {
            long j10 = this.f16114j;
            if (j10 == 0) {
                z11 = false;
            } else if (j10 <= jUptimeMillis) {
                drawable.setAlpha(this.f16109e);
                this.f16114j = 0L;
                z11 = false;
            } else {
                drawable.setAlpha(((255 - (((int) ((j10 - jUptimeMillis) * 255)) / this.f16106a.f16140y)) * this.f16109e) / FunctionEval.FunctionID.EXTERNAL_FUNC);
                z11 = true;
            }
        } else {
            this.f16114j = 0L;
            z11 = false;
        }
        Drawable drawable2 = this.d;
        if (drawable2 != null) {
            long j11 = this.f16115k;
            if (j11 == 0) {
                z12 = z11;
            } else if (j11 <= jUptimeMillis) {
                drawable2.setVisible(false, false);
                this.d = null;
                this.f16115k = 0L;
                z12 = z11;
            } else {
                drawable2.setAlpha(((((int) ((j11 - jUptimeMillis) * 255)) / this.f16106a.f16141z) * this.f16109e) / FunctionEval.FunctionID.EXTERNAL_FUNC);
            }
        } else {
            this.f16115k = 0L;
            z12 = z11;
        }
        if (z10 && z12) {
            scheduleSelf(this.f16113i, jUptimeMillis + 16);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        c cVar = this.f16106a;
        if (theme == null) {
            cVar.getClass();
            return;
        }
        cVar.c();
        int i10 = cVar.f16125h;
        Drawable[] drawableArr = cVar.f16124g;
        for (int i11 = 0; i11 < i10; i11++) {
            Drawable drawable = drawableArr[i11];
            if (drawable != null && drawable.canApplyTheme()) {
                drawableArr[i11].applyTheme(theme);
                cVar.f16122e |= drawableArr[i11].getChangingConfigurations();
            }
        }
        Resources resources = theme.getResources();
        if (resources != null) {
            cVar.f16120b = resources;
            int i12 = resources.getDisplayMetrics().densityDpi;
            if (i12 == 0) {
                i12 = 160;
            }
            int i13 = cVar.f16121c;
            cVar.f16121c = i12;
            if (i13 != i12) {
                cVar.f16130m = false;
                cVar.f16127j = false;
            }
        }
    }

    public c b() {
        throw null;
    }

    public final void c(Drawable drawable) {
        if (this.f16116l == null) {
            this.f16116l = new C0198b();
        }
        C0198b c0198b = this.f16116l;
        c0198b.f16118a = drawable.getCallback();
        drawable.setCallback(c0198b);
        try {
            if (this.f16106a.f16140y <= 0 && this.f16110f) {
                drawable.setAlpha(this.f16109e);
            }
            c cVar = this.f16106a;
            if (cVar.C) {
                drawable.setColorFilter(cVar.B);
            } else {
                if (cVar.F) {
                    drawable.setTintList(cVar.D);
                }
                c cVar2 = this.f16106a;
                if (cVar2.G) {
                    drawable.setTintMode(cVar2.E);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f16106a.f16139w);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                drawable.setLayoutDirection(getLayoutDirection());
            }
            drawable.setAutoMirrored(this.f16106a.A);
            Rect rect = this.f16107b;
            if (rect != null) {
                drawable.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            C0198b c0198b2 = this.f16116l;
            Drawable.Callback callback = c0198b2.f16118a;
            c0198b2.f16118a = null;
            drawable.setCallback(callback);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        return this.f16106a.canApplyTheme();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    public final boolean d(int i10) {
        if (i10 == this.f16111g) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f16106a.f16141z > 0) {
            Drawable drawable = this.d;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f16108c;
            if (drawable2 != null) {
                this.d = drawable2;
                this.f16115k = ((long) this.f16106a.f16141z) + jUptimeMillis;
            } else {
                this.d = null;
                this.f16115k = 0L;
            }
        } else {
            Drawable drawable3 = this.f16108c;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i10 >= 0) {
            c cVar = this.f16106a;
            if (i10 < cVar.f16125h) {
                Drawable drawableD = cVar.d(i10);
                this.f16108c = drawableD;
                this.f16111g = i10;
                if (drawableD != null) {
                    int i11 = this.f16106a.f16140y;
                    if (i11 > 0) {
                        this.f16114j = jUptimeMillis + ((long) i11);
                    }
                    c(drawableD);
                }
            } else {
                this.f16108c = null;
                this.f16111g = -1;
            }
        } else {
            this.f16108c = null;
            this.f16111g = -1;
        }
        if (this.f16114j != 0 || this.f16115k != 0) {
            a aVar = this.f16113i;
            if (aVar == null) {
                this.f16113i = new a((d) this);
            } else {
                unscheduleSelf(aVar);
            }
            a(true);
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f16108c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    public void e(c cVar) {
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f16109e;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        c cVar = this.f16106a;
        return changingConfigurations | cVar.f16122e | cVar.d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        boolean z10;
        c cVar = this.f16106a;
        synchronized (cVar) {
            if (cVar.f16137u) {
                z10 = cVar.f16138v;
            } else {
                cVar.c();
                z10 = true;
                cVar.f16137u = true;
                int i10 = cVar.f16125h;
                Drawable[] drawableArr = cVar.f16124g;
                int i11 = 0;
                while (true) {
                    if (i11 >= i10) {
                        cVar.f16138v = true;
                    } else {
                        if (drawableArr[i11].getConstantState() == null) {
                            cVar.f16138v = false;
                            z10 = false;
                            break;
                        }
                        i11++;
                    }
                }
            }
            break;
        }
        if (!z10) {
            return null;
        }
        this.f16106a.d = getChangingConfigurations();
        return this.f16106a;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable getCurrent() {
        return this.f16108c;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f16107b;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        c cVar = this.f16106a;
        if (cVar.f16129l) {
            if (!cVar.f16130m) {
                cVar.b();
            }
            return cVar.f16132o;
        }
        Drawable drawable = this.f16108c;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        c cVar = this.f16106a;
        if (cVar.f16129l) {
            if (!cVar.f16130m) {
                cVar.b();
            }
            return cVar.f16131n;
        }
        Drawable drawable = this.f16108c;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        c cVar = this.f16106a;
        if (cVar.f16129l) {
            if (!cVar.f16130m) {
                cVar.b();
            }
            return cVar.f16134q;
        }
        Drawable drawable = this.f16108c;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        c cVar = this.f16106a;
        if (cVar.f16129l) {
            if (!cVar.f16130m) {
                cVar.b();
            }
            return cVar.f16133p;
        }
        Drawable drawable = this.f16108c;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f16108c;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        c cVar = this.f16106a;
        if (cVar.f16135r) {
            return cVar.f16136s;
        }
        cVar.c();
        int i10 = cVar.f16125h;
        Drawable[] drawableArr = cVar.f16124g;
        int opacity = i10 > 0 ? drawableArr[0].getOpacity() : -2;
        for (int i11 = 1; i11 < i10; i11++) {
            opacity = Drawable.resolveOpacity(opacity, drawableArr[i11].getOpacity());
        }
        cVar.f16136s = opacity;
        cVar.f16135r = true;
        return opacity;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Drawable drawable = this.f16108c;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        boolean padding;
        c cVar = this.f16106a;
        Rect rect2 = null;
        if (!cVar.f16126i) {
            Rect rect3 = cVar.f16128k;
            if (rect3 != null || cVar.f16127j) {
                rect2 = rect3;
            } else {
                cVar.c();
                Rect rect4 = new Rect();
                int i10 = cVar.f16125h;
                Drawable[] drawableArr = cVar.f16124g;
                for (int i11 = 0; i11 < i10; i11++) {
                    if (drawableArr[i11].getPadding(rect4)) {
                        if (rect2 == null) {
                            rect2 = new Rect(0, 0, 0, 0);
                        }
                        int i12 = rect4.left;
                        if (i12 > rect2.left) {
                            rect2.left = i12;
                        }
                        int i13 = rect4.top;
                        if (i13 > rect2.top) {
                            rect2.top = i13;
                        }
                        int i14 = rect4.right;
                        if (i14 > rect2.right) {
                            rect2.right = i14;
                        }
                        int i15 = rect4.bottom;
                        if (i15 > rect2.bottom) {
                            rect2.bottom = i15;
                        }
                    }
                }
                cVar.f16127j = true;
                cVar.f16128k = rect2;
            }
        }
        if (rect2 != null) {
            rect.set(rect2);
            padding = (((rect2.left | rect2.top) | rect2.bottom) | rect2.right) != 0;
        } else {
            Drawable drawable = this.f16108c;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (this.f16106a.A && h4.a.b(this) == 1) {
            int i16 = rect.left;
            rect.left = rect.right;
            rect.right = i16;
        }
        return padding;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        c cVar = this.f16106a;
        if (cVar != null) {
            cVar.f16135r = false;
            cVar.t = false;
        }
        if (drawable != this.f16108c || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        return this.f16106a.A;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z10;
        Drawable drawable = this.d;
        boolean z11 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.d = null;
            z10 = true;
        } else {
            z10 = false;
        }
        Drawable drawable2 = this.f16108c;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f16110f) {
                this.f16108c.setAlpha(this.f16109e);
            }
        }
        if (this.f16115k != 0) {
            this.f16115k = 0L;
            z10 = true;
        }
        if (this.f16114j != 0) {
            this.f16114j = 0L;
        } else {
            z11 = z10;
        }
        if (z11) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f16112h && super.mutate() == this) {
            c cVarB = b();
            cVarB.e();
            e(cVarB);
            this.f16112h = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f16108c;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i10) {
        c cVar = this.f16106a;
        int i11 = this.f16111g;
        int i12 = cVar.f16125h;
        Drawable[] drawableArr = cVar.f16124g;
        boolean z10 = false;
        for (int i13 = 0; i13 < i12; i13++) {
            Drawable drawable = drawableArr[i13];
            if (drawable != null) {
                boolean layoutDirection = Build.VERSION.SDK_INT >= 23 ? drawable.setLayoutDirection(i10) : false;
                if (i13 == i11) {
                    z10 = layoutDirection;
                }
            }
        }
        cVar.x = i10;
        return z10;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i10) {
        Drawable drawable = this.d;
        if (drawable != null) {
            return drawable.setLevel(i10);
        }
        Drawable drawable2 = this.f16108c;
        if (drawable2 != null) {
            return drawable2.setLevel(i10);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.d;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f16108c;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        if (drawable != this.f16108c || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        if (this.f16110f && this.f16109e == i10) {
            return;
        }
        this.f16110f = true;
        this.f16109e = i10;
        Drawable drawable = this.f16108c;
        if (drawable != null) {
            if (this.f16114j == 0) {
                drawable.setAlpha(i10);
            } else {
                a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z10) {
        c cVar = this.f16106a;
        if (cVar.A != z10) {
            cVar.A = z10;
            Drawable drawable = this.f16108c;
            if (drawable != null) {
                drawable.setAutoMirrored(z10);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        c cVar = this.f16106a;
        cVar.C = true;
        if (cVar.B != colorFilter) {
            cVar.B = colorFilter;
            Drawable drawable = this.f16108c;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z10) {
        c cVar = this.f16106a;
        if (cVar.f16139w != z10) {
            cVar.f16139w = z10;
            Drawable drawable = this.f16108c;
            if (drawable != null) {
                drawable.setDither(z10);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f10, float f11) {
        Drawable drawable = this.f16108c;
        if (drawable != null) {
            drawable.setHotspot(f10, f11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspotBounds(int i10, int i11, int i12, int i13) {
        Rect rect = this.f16107b;
        if (rect == null) {
            this.f16107b = new Rect(i10, i11, i12, i13);
        } else {
            rect.set(i10, i11, i12, i13);
        }
        Drawable drawable = this.f16108c;
        if (drawable != null) {
            drawable.setHotspotBounds(i10, i11, i12, i13);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        c cVar = this.f16106a;
        cVar.F = true;
        if (cVar.D != colorStateList) {
            cVar.D = colorStateList;
            h4.a.e(this.f16108c, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f16106a;
        cVar.G = true;
        if (cVar.E != mode) {
            cVar.E = mode;
            h4.a.f(this.f16108c, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        Drawable drawable = this.d;
        if (drawable != null) {
            drawable.setVisible(z10, z11);
        }
        Drawable drawable2 = this.f16108c;
        if (drawable2 != null) {
            drawable2.setVisible(z10, z11);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f16108c || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}
