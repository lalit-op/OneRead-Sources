package n4;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x f14752b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f14753a;

    @SuppressLint({"SoonBlockedPrivateApi"})
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Field f14754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Field f14755b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Field f14756c;
        public static final boolean d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f14754a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f14755b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f14756c = declaredField3;
                declaredField3.setAccessible(true);
                d = true;
            } catch (ReflectiveOperationException e4) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e4.getMessage(), e4);
            }
        }
    }

    public static class b extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static Field f14757c = null;
        public static boolean d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static Constructor<WindowInsets> f14758e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static boolean f14759f = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WindowInsets f14760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g4.b f14761b;

        public b() {
            this.f14760a = e();
        }

        public b(x xVar) {
            super(xVar);
            this.f14760a = xVar.g();
        }

        private static WindowInsets e() {
            if (!d) {
                try {
                    f14757c = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e4);
                }
                d = true;
            }
            Field field = f14757c;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e10) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e10);
                }
            }
            if (!f14759f) {
                try {
                    f14758e = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e11) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e11);
                }
                f14759f = true;
            }
            Constructor<WindowInsets> constructor = f14758e;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e12) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e12);
                }
            }
            return null;
        }

        @Override // n4.x.e
        public x b() {
            a();
            x xVarH = x.h(this.f14760a, null);
            k kVar = xVarH.f14753a;
            kVar.l(null);
            kVar.n(this.f14761b);
            return xVarH;
        }

        @Override // n4.x.e
        public void c(g4.b bVar) {
            this.f14761b = bVar;
        }

        @Override // n4.x.e
        public void d(g4.b bVar) {
            WindowInsets windowInsets = this.f14760a;
            if (windowInsets != null) {
                this.f14760a = windowInsets.replaceSystemWindowInsets(bVar.f11447a, bVar.f11448b, bVar.f11449c, bVar.d);
            }
        }
    }

    public static class c extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WindowInsets.Builder f14762a;

        public c() {
            this.f14762a = new WindowInsets.Builder();
        }

        public c(x xVar) {
            super(xVar);
            WindowInsets windowInsetsG = xVar.g();
            this.f14762a = windowInsetsG != null ? new WindowInsets.Builder(windowInsetsG) : new WindowInsets.Builder();
        }

        @Override // n4.x.e
        public x b() {
            a();
            x xVarH = x.h(this.f14762a.build(), null);
            xVarH.f14753a.l(null);
            return xVarH;
        }

        @Override // n4.x.e
        public void c(g4.b bVar) {
            this.f14762a.setStableInsets(bVar.c());
        }

        @Override // n4.x.e
        public void d(g4.b bVar) {
            this.f14762a.setSystemWindowInsets(bVar.c());
        }
    }

    public static class d extends c {
        public d() {
        }

        public d(x xVar) {
            super(xVar);
        }
    }

    public static class e {
        public e() {
            this(new x());
        }

        public e(x xVar) {
        }

        public final void a() {
        }

        public x b() {
            throw null;
        }

        public void c(g4.b bVar) {
            throw null;
        }

        public void d(g4.b bVar) {
            throw null;
        }
    }

    public static class f extends k {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static boolean f14763f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static Method f14764g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static Class<?> f14765h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static Field f14766i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static Field f14767j;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WindowInsets f14768c;
        public g4.b d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public g4.b f14769e;

        public f(x xVar, WindowInsets windowInsets) {
            super(xVar);
            this.d = null;
            this.f14768c = windowInsets;
        }

        private g4.b o(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f14763f) {
                p();
            }
            Method method = f14764g;
            if (method != null && f14765h != null && f14766i != null) {
                try {
                    Object objInvoke = method.invoke(view, new Object[0]);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f14766i.get(f14767j.get(objInvoke));
                    if (rect != null) {
                        return g4.b.a(rect.left, rect.top, rect.right, rect.bottom);
                    }
                    return null;
                } catch (ReflectiveOperationException e4) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e4.getMessage(), e4);
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        private static void p() {
            try {
                f14764g = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f14765h = cls;
                f14766i = cls.getDeclaredField("mVisibleInsets");
                f14767j = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f14766i.setAccessible(true);
                f14767j.setAccessible(true);
            } catch (ReflectiveOperationException e4) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e4.getMessage(), e4);
            }
            f14763f = true;
        }

        @Override // n4.x.k
        public void d(View view) {
            g4.b bVarO = o(view);
            if (bVarO == null) {
                bVarO = g4.b.f11446e;
            }
            q(bVarO);
        }

        @Override // n4.x.k
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f14769e, ((f) obj).f14769e);
            }
            return false;
        }

        @Override // n4.x.k
        public final g4.b h() {
            if (this.d == null) {
                WindowInsets windowInsets = this.f14768c;
                this.d = g4.b.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            }
            return this.d;
        }

        @Override // n4.x.k
        public x i(int i10, int i11, int i12, int i13) {
            e cVar;
            x xVarH = x.h(this.f14768c, null);
            int i14 = Build.VERSION.SDK_INT;
            if (i14 >= 30) {
                cVar = new d(xVarH);
            } else {
                cVar = i14 >= 29 ? new c(xVarH) : new b(xVarH);
            }
            cVar.d(x.e(h(), i10, i11, i12, i13));
            cVar.c(x.e(g(), i10, i11, i12, i13));
            return cVar.b();
        }

        @Override // n4.x.k
        public boolean k() {
            return this.f14768c.isRound();
        }

        @Override // n4.x.k
        public void l(g4.b[] bVarArr) {
        }

        @Override // n4.x.k
        public void m(x xVar) {
        }

        public void q(g4.b bVar) {
            this.f14769e = bVar;
        }
    }

    public static class g extends f {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public g4.b f14770k;

        public g(x xVar, WindowInsets windowInsets) {
            super(xVar, windowInsets);
            this.f14770k = null;
        }

        @Override // n4.x.k
        public x b() {
            return x.h(this.f14768c.consumeStableInsets(), null);
        }

        @Override // n4.x.k
        public x c() {
            return x.h(this.f14768c.consumeSystemWindowInsets(), null);
        }

        @Override // n4.x.k
        public final g4.b g() {
            if (this.f14770k == null) {
                WindowInsets windowInsets = this.f14768c;
                this.f14770k = g4.b.a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            }
            return this.f14770k;
        }

        @Override // n4.x.k
        public boolean j() {
            return this.f14768c.isConsumed();
        }

        @Override // n4.x.k
        public void n(g4.b bVar) {
            this.f14770k = bVar;
        }
    }

    public static class h extends g {
        public h(x xVar, WindowInsets windowInsets) {
            super(xVar, windowInsets);
        }

        @Override // n4.x.k
        public x a() {
            return x.h(this.f14768c.consumeDisplayCutout(), null);
        }

        @Override // n4.x.k
        public n4.c e() {
            DisplayCutout displayCutout = this.f14768c.getDisplayCutout();
            if (displayCutout == null) {
                return null;
            }
            return new n4.c(displayCutout);
        }

        @Override // n4.x.f, n4.x.k
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Objects.equals(this.f14768c, hVar.f14768c) && Objects.equals(this.f14769e, hVar.f14769e);
        }

        @Override // n4.x.k
        public int hashCode() {
            return this.f14768c.hashCode();
        }
    }

    public static class i extends h {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public g4.b f14771l;

        public i(x xVar, WindowInsets windowInsets) {
            super(xVar, windowInsets);
            this.f14771l = null;
        }

        @Override // n4.x.k
        public g4.b f() {
            if (this.f14771l == null) {
                this.f14771l = g4.b.b(this.f14768c.getMandatorySystemGestureInsets());
            }
            return this.f14771l;
        }

        @Override // n4.x.f, n4.x.k
        public x i(int i10, int i11, int i12, int i13) {
            return x.h(this.f14768c.inset(i10, i11, i12, i13), null);
        }

        @Override // n4.x.g, n4.x.k
        public void n(g4.b bVar) {
        }
    }

    public static class j extends i {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final x f14772m = x.h(WindowInsets.CONSUMED, null);

        public j(x xVar, WindowInsets windowInsets) {
            super(xVar, windowInsets);
        }

        @Override // n4.x.f, n4.x.k
        public final void d(View view) {
        }
    }

    public static class k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final x f14773b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x f14774a;

        static {
            e cVar;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                cVar = new d();
            } else {
                cVar = i10 >= 29 ? new c() : new b();
            }
            f14773b = cVar.b().f14753a.a().f14753a.b().f14753a.c();
        }

        public k(x xVar) {
            this.f14774a = xVar;
        }

        public x a() {
            return this.f14774a;
        }

        public x b() {
            return this.f14774a;
        }

        public x c() {
            return this.f14774a;
        }

        public void d(View view) {
        }

        public n4.c e() {
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return k() == kVar.k() && j() == kVar.j() && Objects.equals(h(), kVar.h()) && Objects.equals(g(), kVar.g()) && Objects.equals(e(), kVar.e());
        }

        public g4.b f() {
            return h();
        }

        public g4.b g() {
            return g4.b.f11446e;
        }

        public g4.b h() {
            return g4.b.f11446e;
        }

        public int hashCode() {
            return Objects.hash(Boolean.valueOf(k()), Boolean.valueOf(j()), h(), g(), e());
        }

        public x i(int i10, int i11, int i12, int i13) {
            return f14773b;
        }

        public boolean j() {
            return false;
        }

        public boolean k() {
            return false;
        }

        public void l(g4.b[] bVarArr) {
        }

        public void m(x xVar) {
        }

        public void n(g4.b bVar) {
        }
    }

    static {
        f14752b = Build.VERSION.SDK_INT >= 30 ? j.f14772m : k.f14773b;
    }

    public x() {
        this.f14753a = new k(this);
    }

    public x(WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        this.f14753a = i10 >= 30 ? new j(this, windowInsets) : i10 >= 29 ? new i(this, windowInsets) : i10 >= 28 ? new h(this, windowInsets) : new g(this, windowInsets);
    }

    public static g4.b e(g4.b bVar, int i10, int i11, int i12, int i13) {
        int iMax = Math.max(0, bVar.f11447a - i10);
        int iMax2 = Math.max(0, bVar.f11448b - i11);
        int iMax3 = Math.max(0, bVar.f11449c - i12);
        int iMax4 = Math.max(0, bVar.d - i13);
        return (iMax == i10 && iMax2 == i11 && iMax3 == i12 && iMax4 == i13) ? bVar : g4.b.a(iMax, iMax2, iMax3, iMax4);
    }

    public static x h(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        x xVar = new x(windowInsets);
        if (view != null) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            if (n.f.b(view)) {
                x xVarA = Build.VERSION.SDK_INT >= 23 ? n.i.a(view) : n.h.j(view);
                k kVar = xVar.f14753a;
                kVar.m(xVarA);
                kVar.d(view.getRootView());
            }
        }
        return xVar;
    }

    @Deprecated
    public final int a() {
        return this.f14753a.h().d;
    }

    @Deprecated
    public final int b() {
        return this.f14753a.h().f11447a;
    }

    @Deprecated
    public final int c() {
        return this.f14753a.h().f11449c;
    }

    @Deprecated
    public final int d() {
        return this.f14753a.h().f11448b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        return Objects.equals(this.f14753a, ((x) obj).f14753a);
    }

    @Deprecated
    public final x f(int i10, int i11, int i12, int i13) {
        e cVar;
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 30) {
            cVar = new d(this);
        } else {
            cVar = i14 >= 29 ? new c(this) : new b(this);
        }
        cVar.d(g4.b.a(i10, i11, i12, i13));
        return cVar.b();
    }

    public final WindowInsets g() {
        k kVar = this.f14753a;
        if (kVar instanceof f) {
            return ((f) kVar).f14768c;
        }
        return null;
    }

    public final int hashCode() {
        k kVar = this.f14753a;
        if (kVar == null) {
            return 0;
        }
        return kVar.hashCode();
    }
}
