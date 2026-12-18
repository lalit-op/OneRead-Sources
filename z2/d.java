package z2;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public final class d extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f19670a;

    public d(e eVar) {
        this.f19670a = eVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        e eVar = this.f19670a;
        eVar.f19681l = x;
        eVar.f19682m = motionEvent.getY();
        eVar.f19683n = 1;
        return true;
    }
}
