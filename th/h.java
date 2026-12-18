package th;

import android.content.DialogInterface;
import lib.zj.pdfeditor.AsyncTask;
import lib.zj.pdfeditor.PDFPageView;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String[] f16355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PDFPageView f16356b;

    public class a extends AsyncTask<String, Void, Void> {
        public a() {
        }

        @Override // lib.zj.pdfeditor.AsyncTask
        public final Void b(String[] strArr) {
            h.this.f16356b.f14015d0.setFocusedWidgetChoiceSelected(new String[]{strArr[0]});
            return null;
        }

        @Override // lib.zj.pdfeditor.AsyncTask
        public final void f(Void r3) {
            h.this.f16356b.f14023l0.run();
        }
    }

    public h(PDFPageView pDFPageView, String[] strArr) {
        this.f16356b = pDFPageView;
        this.f16355a = strArr;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        a aVar = new a();
        this.f16356b.f14022k0 = aVar;
        aVar.c(this.f16355a[i10]);
    }
}
