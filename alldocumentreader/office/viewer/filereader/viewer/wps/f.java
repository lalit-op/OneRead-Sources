package alldocumentreader.office.viewer.filereader.viewer.wps;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WPSViewerActivity f1481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1482b;

    public f(WPSViewerActivity wPSViewerActivity, int i10) {
        this.f1481a = wPSViewerActivity;
        this.f1482b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WPSViewerActivity wPSViewerActivity = this.f1481a;
        int iA0 = wPSViewerActivity.a0();
        int i10 = this.f1482b;
        if (i10 <= iA0) {
            wPSViewerActivity.A.postDelayed(new e(i10, 0, wPSViewerActivity), 1400L);
        } else {
            wPSViewerActivity.A.postDelayed(this, 100L);
        }
    }
}
