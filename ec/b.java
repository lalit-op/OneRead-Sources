package ec;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import o4.d;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f10767a;

    public b(SwipeDismissBehavior swipeDismissBehavior) {
        this.f10767a = swipeDismissBehavior;
    }

    @Override // o4.d
    public final boolean a(View view) {
        SwipeDismissBehavior swipeDismissBehavior = this.f10767a;
        boolean z10 = false;
        if (!swipeDismissBehavior.s(view)) {
            return false;
        }
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        boolean z11 = n.d.d(view) == 1;
        int i10 = swipeDismissBehavior.f7456c;
        if ((i10 == 0 && z11) || (i10 == 1 && !z11)) {
            z10 = true;
        }
        int width = view.getWidth();
        if (z10) {
            width = -width;
        }
        n.h(width, view);
        view.setAlpha(0.0f);
        return true;
    }
}
