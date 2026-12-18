package cc;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes2.dex */
public class e<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f5092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5093b;

    public e() {
        this.f5093b = 0;
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5093b = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        t(coordinatorLayout, v10, i10);
        if (this.f5092a == null) {
            this.f5092a = new f(v10);
        }
        f fVar = this.f5092a;
        View view = fVar.f5094a;
        fVar.f5095b = view.getTop();
        fVar.f5096c = view.getLeft();
        this.f5092a.a();
        int i11 = this.f5093b;
        if (i11 == 0) {
            return true;
        }
        this.f5092a.b(i11);
        this.f5093b = 0;
        return true;
    }

    public final int s() {
        f fVar = this.f5092a;
        if (fVar != null) {
            return fVar.d;
        }
        return 0;
    }

    public void t(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        coordinatorLayout.v(i10, v10);
    }
}
