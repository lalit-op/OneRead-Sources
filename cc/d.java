package cc;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import n4.x;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends e<View> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f5089c;
    public final Rect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5091f;

    public d() {
        this.f5089c = new Rect();
        this.d = new Rect();
        this.f5090e = 0;
    }

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5089c = new Rect();
        this.d = new Rect();
        this.f5090e = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean i(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
        AppBarLayout appBarLayoutU;
        x lastWindowInsets;
        int i13 = view.getLayoutParams().height;
        if ((i13 != -1 && i13 != -2) || (appBarLayoutU = u(coordinatorLayout.i(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i12);
        if (size > 0) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            if (n.c.b(appBarLayoutU) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.a() + lastWindowInsets.d();
            }
        } else {
            size = coordinatorLayout.getHeight();
        }
        coordinatorLayout.w(view, i10, i11, View.MeasureSpec.makeMeasureSpec((w(appBarLayoutU) + size) - appBarLayoutU.getMeasuredHeight(), i13 == -1 ? 1073741824 : Integer.MIN_VALUE));
        return true;
    }

    @Override // cc.e
    public final void t(CoordinatorLayout coordinatorLayout, View view, int i10) {
        AppBarLayout appBarLayoutU = u(coordinatorLayout.i(view));
        int bottom = 0;
        if (appBarLayoutU != null) {
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
            int paddingLeft = coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin;
            int bottom2 = appBarLayoutU.getBottom() + ((ViewGroup.MarginLayoutParams) fVar).topMargin;
            int width = (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin;
            int bottom3 = ((appBarLayoutU.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
            Rect rect = this.f5089c;
            rect.set(paddingLeft, bottom2, width, bottom3);
            x lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null) {
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                if (n.c.b(coordinatorLayout) && !n.c.b(view)) {
                    rect.left = lastWindowInsets.b() + rect.left;
                    rect.right -= lastWindowInsets.c();
                }
            }
            Rect rect2 = this.d;
            int i11 = fVar.f3534c;
            Gravity.apply(i11 == 0 ? 8388659 : i11, view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i10);
            if (this.f5091f != 0) {
                float fV = v(appBarLayoutU);
                int i12 = this.f5091f;
                bottom = a0.a.n((int) (fV * i12), 0, i12);
            }
            view.layout(rect2.left, rect2.top - bottom, rect2.right, rect2.bottom - bottom);
            bottom = rect2.top - appBarLayoutU.getBottom();
        } else {
            coordinatorLayout.v(i10, view);
        }
        this.f5090e = bottom;
    }

    public abstract AppBarLayout u(ArrayList arrayList);

    public float v(View view) {
        return 1.0f;
    }

    public int w(View view) {
        return view.getMeasuredHeight();
    }
}
