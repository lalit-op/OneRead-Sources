package th;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lib.zj.pdfeditor.j f16378a;

    public v(lib.zj.pdfeditor.j jVar) {
        this.f16378a = jVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        lib.zj.pdfeditor.j jVar = this.f16378a;
        jVar.f14243l = x;
        jVar.f14244m = motionEvent.getY();
        jVar.f14245n = 1;
        return true;
    }
}
