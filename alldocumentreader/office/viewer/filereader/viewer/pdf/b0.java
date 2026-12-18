package alldocumentreader.office.viewer.filereader.viewer.pdf;

import android.content.DialogInterface;
import lib.zj.pdfeditor.PDFAlert;
import lib.zj.pdfeditor.ZjPDFCore;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PDFAlert f1350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PDFPreviewActivity.i f1351b;

    public b0(PDFPreviewActivity.i iVar, PDFAlert pDFAlert) {
        this.f1351b = iVar;
        this.f1350a = pDFAlert;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        PDFPreviewActivity.i iVar = this.f1351b;
        PDFPreviewActivity pDFPreviewActivity = PDFPreviewActivity.this;
        pDFPreviewActivity.U0 = null;
        if (pDFPreviewActivity.V0) {
            PDFAlert.ButtonPressed buttonPressed = PDFAlert.ButtonPressed.None;
            PDFAlert pDFAlert = this.f1350a;
            pDFAlert.f14002e = buttonPressed;
            ZjPDFCore zjPDFCore = pDFPreviewActivity.f1277x0;
            if (zjPDFCore != null) {
                zjPDFCore.replyToAlert(pDFAlert);
            }
            PDFPreviewActivity.this.d0();
        }
    }
}
