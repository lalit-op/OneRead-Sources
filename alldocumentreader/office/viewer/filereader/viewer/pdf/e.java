package alldocumentreader.office.viewer.filereader.viewer.pdf;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PDFPreviewActivity f1360b;

    public /* synthetic */ e(PDFPreviewActivity pDFPreviewActivity, int i10) {
        this.f1359a = i10;
        this.f1360b = pDFPreviewActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f1359a;
        PDFPreviewActivity pDFPreviewActivity = this.f1360b;
        switch (i10) {
            case 0:
                String str = PDFPreviewActivity.f1235q1;
                pDFPreviewActivity.c0();
                break;
            default:
                pDFPreviewActivity.f1265p0 = false;
                break;
        }
    }
}
