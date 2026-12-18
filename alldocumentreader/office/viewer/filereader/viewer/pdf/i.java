package alldocumentreader.office.viewer.filereader.viewer.pdf;

import android.view.View;
import lib.zj.pdfeditor.SearchTask;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PDFPreviewActivity f1381b;

    public /* synthetic */ i(PDFPreviewActivity pDFPreviewActivity, int i10) {
        this.f1380a = i10;
        this.f1381b = pDFPreviewActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = this.f1380a;
        PDFPreviewActivity pDFPreviewActivity = this.f1381b;
        switch (i10) {
            case 0:
                String str = PDFPreviewActivity.f1235q1;
                pDFPreviewActivity.a0();
                break;
            default:
                SearchTask searchTask = pDFPreviewActivity.f1251i0;
                if (searchTask != null) {
                    searchTask.h();
                }
                pDFPreviewActivity.c0();
                Runnable runnable = pDFPreviewActivity.f1266p1;
                if (runnable != null) {
                    pDFPreviewActivity.f1267q.removeCallbacks(runnable);
                    pDFPreviewActivity.f1266p1 = null;
                }
                a.i.n("FmUIYRBsdA==", "Rwu5yz0q", v6.a.f17007a, fd.b.t("FHIodg1ldw==", "hsy1tAYp"), fd.b.t("BGkLdzpzP2EiYxBsPGEMX1BsXXNl", "VT2cNKYS"));
                break;
        }
    }
}
