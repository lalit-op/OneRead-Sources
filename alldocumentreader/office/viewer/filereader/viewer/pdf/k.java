package alldocumentreader.office.viewer.filereader.viewer.pdf;

import alldocumentreader.office.viewer.filereader.view.NaviLastPageView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements lh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1386b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f1385a = i10;
        this.f1386b = obj;
    }

    @Override // lh.a
    public final Object invoke() {
        int i10 = this.f1385a;
        Object obj = this.f1386b;
        switch (i10) {
            case 0:
                PDFPreviewActivity pDFPreviewActivity = (PDFPreviewActivity) obj;
                NaviLastPageView naviLastPageView = pDFPreviewActivity.f1275w;
                if (naviLastPageView != null) {
                    naviLastPageView.e(pDFPreviewActivity.u0, pDFPreviewActivity.f1274v0, pDFPreviewActivity.f1267q);
                }
                break;
            case 1:
                e0 e0Var = ((PDFPreviewActivity) obj).t;
                if (e0Var != null) {
                    e0Var.setSkipLoad(true);
                }
                break;
            default:
                e0 e0Var2 = PDFPreviewActivity.this.t;
                if (e0Var2 != null) {
                    e0Var2.setSkipLoad(true);
                }
                break;
        }
        return null;
    }
}
