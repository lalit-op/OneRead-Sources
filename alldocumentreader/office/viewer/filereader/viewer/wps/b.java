package alldocumentreader.office.viewer.filereader.viewer.wps;

import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSViewerScrollHandleInter;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;
import h.j;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WPSViewerActivity f1474b;

    public /* synthetic */ b(WPSViewerActivity wPSViewerActivity, int i10) {
        this.f1473a = i10;
        this.f1474b = wPSViewerActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        APageListView listView;
        APageListView aPageListView;
        int i10 = this.f1473a;
        WPSViewerActivity wPSViewerActivity = this.f1474b;
        switch (i10) {
            case 0:
                int i11 = WPSViewerActivity.O0;
                kotlin.jvm.internal.f.f(wPSViewerActivity, fd.b.t("EGgkc0Aw", "2R3dWxn2"));
                WPSViewerScrollHandleInter wPSViewerScrollHandleInter = wPSViewerActivity.f1452j0;
                if (wPSViewerScrollHandleInter != null && (aPageListView = wPSViewerScrollHandleInter.f1531a) != null) {
                    aPageListView.requestLayout();
                }
                WPSViewerScrollHandleInter wPSViewerScrollHandleInter2 = wPSViewerActivity.f1452j0;
                if (wPSViewerScrollHandleInter2 != null && (listView = wPSViewerScrollHandleInter2.getListView()) != null) {
                    listView.post(new j(wPSViewerActivity, 7));
                    break;
                }
                break;
            default:
                kotlin.jvm.internal.f.f(wPSViewerActivity, fd.b.t("BmgHc0Ew", "cqwdepaS"));
                wPSViewerActivity.H0 = false;
                break;
        }
    }
}
