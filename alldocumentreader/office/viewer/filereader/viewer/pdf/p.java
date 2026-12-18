package alldocumentreader.office.viewer.filereader.viewer.pdf;

import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class p extends a0.a {
    public final /* synthetic */ PDFPreviewActivity I0;

    public p(PDFPreviewActivity pDFPreviewActivity) {
        this.I0 = pDFPreviewActivity;
    }

    public final void V() {
        String str = PDFPreviewActivity.f1235q1;
        PDFPreviewActivity pDFPreviewActivity = this.I0;
        pDFPreviewActivity.f0();
        e0 e0Var = pDFPreviewActivity.t;
        if (e0Var != null) {
            for (Map.Entry<vh.d, View> entry : e0Var.d.entrySet()) {
                if (entry.getKey().f17316a) {
                    ((lib.zj.pdfeditor.f) ((View) entry.getValue())).h();
                }
            }
        }
    }

    public final void W() {
        a aVar;
        PDFPreviewActivity pDFPreviewActivity = this.I0;
        ViewGroup viewGroup = pDFPreviewActivity.x;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        a8.j<PDFPreviewActivity> jVar = pDFPreviewActivity.Z0;
        if (jVar == null || (aVar = pDFPreviewActivity.f1242d1) == null) {
            return;
        }
        jVar.removeCallbacks(aVar);
        pDFPreviewActivity.Z0.postDelayed(pDFPreviewActivity.f1242d1, 1500L);
    }
}
