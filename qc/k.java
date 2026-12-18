package qc;

import android.R;
import android.content.Context;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import n4.x;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    public static class a implements n4.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f15584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f15585b;

        public a(b bVar, c cVar) {
            this.f15584a = bVar;
            this.f15585b = cVar;
        }

        @Override // n4.j
        public final x a(View view, x xVar) {
            return this.f15584a.a(view, xVar, new c(this.f15585b));
        }
    }

    public interface b {
        x a(View view, x xVar, c cVar);
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f15587b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15588c;
        public int d;

        public c(int i10, int i11, int i12, int i13) {
            this.f15586a = i10;
            this.f15587b = i11;
            this.f15588c = i12;
            this.d = i13;
        }

        public c(c cVar) {
            this.f15586a = cVar.f15586a;
            this.f15587b = cVar.f15587b;
            this.f15588c = cVar.f15588c;
            this.d = cVar.d;
        }
    }

    public static void a(View view, b bVar) {
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        n.h.u(view, new a(bVar, new c(n.d.f(view), view.getPaddingTop(), n.d.e(view), view.getPaddingBottom())));
        if (n.f.b(view)) {
            n.g.c(view);
        } else {
            view.addOnAttachStateChangeListener(new l());
        }
    }

    public static float b(Context context, int i10) {
        return TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    public static ViewGroup c(View view) {
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.content);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    public static k2.c d(View view) {
        ViewGroup viewGroupC = c(view);
        if (viewGroupC == null) {
            return null;
        }
        return new k2.c(viewGroupC);
    }

    public static boolean e(View view) {
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        return n.d.d(view) == 1;
    }

    public static PorterDuff.Mode f(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
