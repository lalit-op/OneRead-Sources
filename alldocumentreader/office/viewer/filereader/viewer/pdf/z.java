package alldocumentreader.office.viewer.filereader.viewer.pdf;

/* JADX INFO: loaded from: classes.dex */
public final class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PDFPreviewActivity f1449b;

    public z(PDFPreviewActivity pDFPreviewActivity, int i10) {
        this.f1449b = pDFPreviewActivity;
        this.f1448a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f1448a;
        PDFPreviewActivity.r.f1306a = i10;
        this.f1449b.M0(i10);
    }
}
