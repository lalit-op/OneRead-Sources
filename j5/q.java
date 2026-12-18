package j5;

import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f12828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f12829b;

    public static class a extends Property<View, Float> {
        public a() {
            super(Float.class, "translationAlpha");
        }

        @Override // android.util.Property
        public final Float get(View view) {
            return Float.valueOf(q.f12828a.w0(view));
        }

        @Override // android.util.Property
        public final void set(View view, Float f10) {
            float fFloatValue = f10.floatValue();
            q.f12828a.x0(view, fFloatValue);
        }
    }

    public static class b extends Property<View, Rect> {
        public b() {
            super(Rect.class, "clipBounds");
        }

        @Override // android.util.Property
        public final Rect get(View view) {
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            return n4.n.e.a(view);
        }

        @Override // android.util.Property
        public final void set(View view, Rect rect) {
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            n4.n.e.c(view, rect);
        }
    }

    static {
        s tVar;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            tVar = new v();
        } else if (i10 >= 23) {
            tVar = new u();
        } else {
            tVar = i10 >= 22 ? new t() : new s();
        }
        f12828a = tVar;
        f12829b = new a();
        new b();
    }

    public static void a(View view, int i10, int i11, int i12, int i13) {
        f12828a.g0(view, i10, i11, i12, i13);
    }
}
