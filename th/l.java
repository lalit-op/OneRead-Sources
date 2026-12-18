package th;

import android.util.Base64;
import lib.zj.pdfeditor.AsyncTask;
import lib.zj.pdfeditor.PDFReflowView;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends AsyncTask<Void, Void, byte[]> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ PDFReflowView f16360i;

    public l(PDFReflowView pDFReflowView) {
        this.f16360i = pDFReflowView;
    }

    @Override // lib.zj.pdfeditor.AsyncTask
    public final byte[] b(Void[] voidArr) {
        PDFReflowView pDFReflowView = this.f16360i;
        return pDFReflowView.f14073a.html(pDFReflowView.f14075c);
    }

    @Override // lib.zj.pdfeditor.AsyncTask
    public final void f(byte[] bArr) {
        byte[] bArr2 = bArr;
        if (bArr2 == null || bArr2.length <= 0) {
            return;
        }
        this.f16360i.loadData(Base64.encodeToString(bArr2, 0), "text/html; charset=utf-8", "base64");
    }
}
