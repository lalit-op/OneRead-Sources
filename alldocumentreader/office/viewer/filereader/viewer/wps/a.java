package alldocumentreader.office.viewer.filereader.viewer.wps;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WPSViewerActivity f1472b;

    public /* synthetic */ a(WPSViewerActivity wPSViewerActivity, int i10) {
        this.f1471a = i10;
        this.f1472b = wPSViewerActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f1471a;
        WPSViewerActivity wPSViewerActivity = this.f1472b;
        switch (i10) {
            case 0:
                int i11 = WPSViewerActivity.O0;
                kotlin.jvm.internal.f.f(wPSViewerActivity, fd.b.t("BGhec2cw", "8Zp7CUz1"));
                ViewGroup viewGroup = wPSViewerActivity.f1454l0;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                    break;
                }
                break;
            default:
                kotlin.jvm.internal.f.f(wPSViewerActivity, fd.b.t("BmgHc0Ew", "gl4Lan3L"));
                wPSViewerActivity.H0 = false;
                break;
        }
    }
}
