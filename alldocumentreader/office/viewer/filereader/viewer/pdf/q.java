package alldocumentreader.office.viewer.filereader.viewer.pdf;

import android.os.Bundle;
import lib.zj.pdfeditor.ZjPDFCore;

/* JADX INFO: loaded from: classes.dex */
public final class q implements w.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f1392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PDFPreviewActivity f1393b;

    public q(PDFPreviewActivity pDFPreviewActivity, Bundle bundle) {
        this.f1393b = pDFPreviewActivity;
        this.f1392a = bundle;
    }

    @Override // w.b.a
    public final void a() {
        this.f1393b.finish();
    }

    @Override // w.b.a
    public final void b(String str) {
        PDFPreviewActivity pDFPreviewActivity = this.f1393b;
        ZjPDFCore zjPDFCore = pDFPreviewActivity.f1277x0;
        if (zjPDFCore == null || !zjPDFCore.authenticatePassword(str)) {
            pDFPreviewActivity.X0.A0();
        } else {
            pDFPreviewActivity.f1279y0 = str;
            pDFPreviewActivity.X0.r0(false, false);
            pDFPreviewActivity.e0(this.f1392a);
        }
        a.i.n("FmUIYRBsdA==", "dCy0wrdu", v6.a.f17007a, fd.b.t("FHIodg1ldw==", "rkLmBIcw"), fd.b.t("A2kTdwtwJXNDdyVyN19VbzRl", "HIuvTDMJ"));
    }
}
