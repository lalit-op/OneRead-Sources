package h5;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: loaded from: classes.dex */
public final class g extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SwipeRefreshLayout f11799c;

    public g(SwipeRefreshLayout swipeRefreshLayout, int i10, int i11) {
        this.f11799c = swipeRefreshLayout;
        this.f11797a = i10;
        this.f11798b = i11;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f10, Transformation transformation) {
        d dVar = this.f11799c.f4236z;
        int i10 = this.f11797a;
        dVar.setAlpha((int) (((this.f11798b - i10) * f10) + i10));
    }
}
