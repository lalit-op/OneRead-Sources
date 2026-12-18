package alldocumentreader.office.viewer.filereader.viewer.pdf;

import lib.zj.pdfeditor.ReaderView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1390b;

    public /* synthetic */ n(Object obj, int i10) {
        this.f1389a = i10;
        this.f1390b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f1389a;
        Object obj = this.f1390b;
        switch (i10) {
            case 0:
                PDFPreviewActivity pDFPreviewActivity = PDFPreviewActivity.this;
                pDFPreviewActivity.I0(pDFPreviewActivity.f1257l0 | pDFPreviewActivity.f1259m0);
                break;
            case 1:
                PDFPreviewActivity pDFPreviewActivity2 = (PDFPreviewActivity) obj;
                int displayedViewIndex = pDFPreviewActivity2.t.getDisplayedViewIndex();
                if ((!ReaderView.f14131b0 || displayedViewIndex <= 0 || displayedViewIndex >= pDFPreviewActivity2.t.getPageCount() - 1) && displayedViewIndex >= pDFPreviewActivity2.t.getPageCount() - 1) {
                    e0 e0Var = pDFPreviewActivity2.t;
                    e0Var.J(e0Var.getPageCount(), true);
                } else {
                    pDFPreviewActivity2.t.J(displayedViewIndex, true);
                }
                pDFPreviewActivity2.t.requestLayout();
                pDFPreviewActivity2.t.post(new c(pDFPreviewActivity2, 1));
                break;
            case 2:
                PDFPreviewActivity.this.f1265p0 = false;
                break;
            default:
                PdfEditActivity pdfEditActivity = (PdfEditActivity) obj;
                int i11 = PdfEditActivity.f1308f2;
                pdfEditActivity.l0();
                pdfEditActivity.F0();
                break;
        }
    }
}
