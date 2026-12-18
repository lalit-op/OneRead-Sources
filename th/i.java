package th;

import alldocumentreader.office.viewer.filereader.R;
import android.app.AlertDialog;
import lib.zj.pdfeditor.AsyncTask;
import lib.zj.pdfeditor.PDFPageView;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends AsyncTask<Void, Void, String> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ PDFPageView f16358i;

    public i(PDFPageView pDFPageView) {
        this.f16358i = pDFPageView;
    }

    @Override // lib.zj.pdfeditor.AsyncTask
    public final String b(Void[] voidArr) {
        return this.f16358i.f14015d0.checkFocusedSignature();
    }

    @Override // lib.zj.pdfeditor.AsyncTask
    public final void f(String str) {
        String str2 = str;
        if (str2 != null) {
            int i10 = PDFPageView.f14014n0;
            PDFPageView pDFPageView = this.f16358i;
            if (pDFPageView.N()) {
                AlertDialog.Builder builder = new AlertDialog.Builder(pDFPageView.f14024m0);
                builder.setTitle("Signature checked");
                builder.setPositiveButton(R.string.okay, new g());
                AlertDialog alertDialogCreate = builder.create();
                alertDialogCreate.setMessage(str2);
                alertDialogCreate.show();
            }
        }
    }
}
