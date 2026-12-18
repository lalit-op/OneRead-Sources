package alldocumentreader.office.viewer.filereader.viewer.pdf;

import alldocumentreader.office.viewer.filereader.view.NaviLastPageView;

/* JADX INFO: loaded from: classes.dex */
public final class w extends u6.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PDFPreviewActivity f1442a;

    public w(PDFPreviewActivity pDFPreviewActivity) {
        this.f1442a = pDFPreviewActivity;
    }

    @Override // u6.b, u6.a
    public final void b() {
        PDFPreviewActivity pDFPreviewActivity = this.f1442a;
        NaviLastPageView naviLastPageView = pDFPreviewActivity.f1275w;
        if (naviLastPageView != null) {
            naviLastPageView.a(pDFPreviewActivity.u0);
        }
        pDFPreviewActivity.f16794i = false;
        PDFPreviewActivity.W(pDFPreviewActivity);
    }

    @Override // u6.b, u6.a
    public final void e(boolean z10) {
        if (z10) {
            return;
        }
        String str = PDFPreviewActivity.f1235q1;
        PDFPreviewActivity pDFPreviewActivity = this.f1442a;
        pDFPreviewActivity.f16794i = false;
        NaviLastPageView naviLastPageView = pDFPreviewActivity.f1275w;
        if (naviLastPageView != null) {
            naviLastPageView.a(pDFPreviewActivity.u0);
        }
        PDFPreviewActivity.W(pDFPreviewActivity);
    }
}
