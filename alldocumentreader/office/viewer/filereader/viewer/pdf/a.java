package alldocumentreader.office.viewer.filereader.viewer.pdf;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PDFPreviewActivity f1344b;

    public /* synthetic */ a(PDFPreviewActivity pDFPreviewActivity, int i10) {
        this.f1343a = i10;
        this.f1344b = pDFPreviewActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f1343a;
        PDFPreviewActivity pDFPreviewActivity = this.f1344b;
        switch (i10) {
            case 0:
                String str = PDFPreviewActivity.f1235q1;
                pDFPreviewActivity.l0();
                pDFPreviewActivity.N0(null);
                pDFPreviewActivity.F0();
                if (pDFPreviewActivity.B0) {
                    Handler handler = pDFPreviewActivity.f1267q;
                    PDFPreviewActivity.f fVar = pDFPreviewActivity.f1254j1;
                    handler.removeCallbacks(fVar);
                    handler.postDelayed(fVar, 2000L);
                }
                break;
            case 1:
                String str2 = PDFPreviewActivity.f1235q1;
                pDFPreviewActivity.f0();
                break;
            default:
                pDFPreviewActivity.F0();
                break;
        }
    }
}
