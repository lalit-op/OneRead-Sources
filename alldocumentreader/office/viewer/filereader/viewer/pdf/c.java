package alldocumentreader.office.viewer.filereader.viewer.pdf;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PDFPreviewActivity f1353b;

    public /* synthetic */ c(PDFPreviewActivity pDFPreviewActivity, int i10) {
        this.f1352a = i10;
        this.f1353b = pDFPreviewActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f1352a;
        PDFPreviewActivity pDFPreviewActivity = this.f1353b;
        switch (i10) {
            case 0:
                e0 e0Var = pDFPreviewActivity.t;
                if (e0Var != null) {
                    e0Var.setDisplayedViewIndex((int) PDFPreviewActivity.r.f1306a);
                    e0 e0Var2 = pDFPreviewActivity.t;
                    if (e0Var2 != null) {
                        e0Var2.setCurrentSearchBoxIdx(pDFPreviewActivity.f1255k0);
                    }
                    pDFPreviewActivity.x0();
                }
                break;
            default:
                String str = PDFPreviewActivity.f1235q1;
                pDFPreviewActivity.F0();
                break;
        }
    }
}
