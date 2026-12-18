package cc;

import android.view.View;
import n4.n;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f5094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5096c;
    public int d;

    public f(View view) {
        this.f5094a = view;
    }

    public final void a() {
        int i10 = this.d;
        View view = this.f5094a;
        n.i(i10 - (view.getTop() - this.f5095b), view);
        n.h(0 - (view.getLeft() - this.f5096c), view);
    }

    public final boolean b(int i10) {
        if (this.d == i10) {
            return false;
        }
        this.d = i10;
        a();
        return true;
    }
}
