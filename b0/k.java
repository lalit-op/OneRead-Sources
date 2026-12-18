package b0;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.i1;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import n4.x;

/* JADX INFO: loaded from: classes.dex */
public final class k implements n4.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f4610a;

    public k(j jVar) {
        this.f4610a = jVar;
    }

    @Override // n4.j
    public final x a(View view, x xVar) {
        boolean z10;
        boolean z11;
        int iD = xVar.d();
        j jVar = this.f4610a;
        jVar.getClass();
        int iD2 = xVar.d();
        ActionBarContextView actionBarContextView = jVar.f4573p;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z10 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jVar.f4573p.getLayoutParams();
            boolean z12 = true;
            if (jVar.f4573p.isShown()) {
                if (jVar.f4560e0 == null) {
                    jVar.f4560e0 = new Rect();
                    jVar.f4562f0 = new Rect();
                }
                Rect rect = jVar.f4560e0;
                Rect rect2 = jVar.f4562f0;
                rect.set(xVar.b(), xVar.d(), xVar.c(), xVar.a());
                ViewGroup viewGroup = jVar.f4578v;
                Method method = i1.f2327a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e4) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e4);
                    }
                }
                int i10 = rect.top;
                int i11 = rect.left;
                int i12 = rect.right;
                ViewGroup viewGroup2 = jVar.f4578v;
                WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
                x xVarA = Build.VERSION.SDK_INT >= 23 ? n4.n.i.a(viewGroup2) : n4.n.h.j(viewGroup2);
                int iB = xVarA == null ? 0 : xVarA.b();
                int iC = xVarA == null ? 0 : xVarA.c();
                if (marginLayoutParams.topMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i10;
                    marginLayoutParams.leftMargin = i11;
                    marginLayoutParams.rightMargin = i12;
                    z11 = true;
                }
                Context context = jVar.f4559e;
                if (i10 <= 0 || jVar.x != null) {
                    View view2 = jVar.x;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i13 = marginLayoutParams2.height;
                        int i14 = marginLayoutParams.topMargin;
                        if (i13 != i14 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i14;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            jVar.x.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    jVar.x = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    jVar.f4578v.addView(jVar.x, -1, layoutParams);
                }
                View view4 = jVar.x;
                z10 = view4 != null;
                if (z10 && view4.getVisibility() != 0) {
                    View view5 = jVar.x;
                    view5.setBackgroundColor(androidx.core.content.a.b(context, (n4.n.c.g(view5) & 8192) != 0 ? R.color.abc_decor_view_status_guard_light : R.color.abc_decor_view_status_guard));
                }
                if (!jVar.C && z10) {
                    iD2 = 0;
                }
            } else {
                if (marginLayoutParams.topMargin != 0) {
                    marginLayoutParams.topMargin = 0;
                } else {
                    z12 = false;
                }
                z11 = z12;
                z10 = false;
            }
            if (z11) {
                jVar.f4573p.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = jVar.x;
        if (view6 != null) {
            view6.setVisibility(z10 ? 0 : 8);
        }
        x xVarF = iD != iD2 ? xVar.f(xVar.b(), iD2, xVar.c(), xVar.a()) : xVar;
        WeakHashMap<View, n4.s> weakHashMap2 = n4.n.f14736a;
        WindowInsets windowInsetsG = xVarF.g();
        if (windowInsetsG == null) {
            return xVarF;
        }
        WindowInsets windowInsetsB = n4.n.g.b(view, windowInsetsG);
        return !windowInsetsB.equals(windowInsetsG) ? x.h(windowInsetsB, view) : xVarF;
    }
}
