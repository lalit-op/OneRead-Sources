package y2;

import androidx.appcompat.widget.wps.system.beans.CalloutView.CalloutView;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CalloutView f18840a;

    public b(CalloutView calloutView) {
        this.f18840a = calloutView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c cVar = this.f18840a.f2767f;
        if (cVar != null) {
            cVar.e();
        }
    }
}
