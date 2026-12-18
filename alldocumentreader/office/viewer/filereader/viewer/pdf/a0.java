package alldocumentreader.office.viewer.filereader.viewer.pdf;

import android.content.DialogInterface;
import lib.zj.pdfeditor.PDFAlert;
import lib.zj.pdfeditor.ZjPDFCore;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PDFAlert f1345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PDFAlert.ButtonPressed[] f1346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PDFPreviewActivity.i f1347c;

    public a0(PDFPreviewActivity.i iVar, PDFAlert pDFAlert, PDFAlert.ButtonPressed[] buttonPressedArr) {
        this.f1347c = iVar;
        this.f1345a = pDFAlert;
        this.f1346b = buttonPressedArr;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        char c4;
        PDFPreviewActivity.i iVar = this.f1347c;
        PDFPreviewActivity pDFPreviewActivity = PDFPreviewActivity.this;
        pDFPreviewActivity.U0 = null;
        if (pDFPreviewActivity.V0) {
            if (i10 != -3) {
                c4 = i10 != -2 ? (char) 0 : (char) 1;
            } else {
                c4 = 2;
            }
            PDFAlert.ButtonPressed buttonPressed = this.f1346b[c4];
            PDFAlert pDFAlert = this.f1345a;
            pDFAlert.f14002e = buttonPressed;
            ZjPDFCore zjPDFCore = pDFPreviewActivity.f1277x0;
            if (zjPDFCore != null) {
                zjPDFCore.replyToAlert(pDFAlert);
            }
            PDFPreviewActivity.this.d0();
        }
    }
}
