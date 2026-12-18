package com.my.target;

import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class z4 extends RecyclerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f10068a;

    public interface a {
        void b();
    }

    public z4(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i10) {
        a aVar;
        super.onScrollStateChanged(i10);
        if ((i10 != 0) || (aVar = this.f10068a) == null) {
            return;
        }
        aVar.b();
    }

    public void setMoveStopListener(a aVar) {
        this.f10068a = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollBy(int i10, int i11) {
        super.smoothScrollBy(i10, i11, new AccelerateDecelerateInterpolator());
    }
}
