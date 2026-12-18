package pc;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.floatingactionbutton.d f15359a;

    public e(com.google.android.material.floatingactionbutton.d dVar) {
        this.f15359a = dVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        com.google.android.material.floatingactionbutton.d dVar = this.f15359a;
        float rotation = dVar.x.getRotation();
        if (dVar.f7815q == rotation) {
            return true;
        }
        dVar.f7815q = rotation;
        dVar.o();
        return true;
    }
}
