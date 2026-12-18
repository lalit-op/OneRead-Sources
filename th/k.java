package th;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;
import lib.zj.pdfeditor.PDFPageView;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PDFPageView f16359a;

    public k(PDFPageView pDFPageView) {
        this.f16359a = pDFPageView;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        WeakReference<d> weakReference;
        int i11 = PDFPageView.f14014n0;
        PDFPageView pDFPageView = this.f16359a;
        if (!pDFPageView.N() || (weakReference = pDFPageView.c0) == null || weakReference.get() == null) {
            return;
        }
        weakReference.get().h();
    }
}
