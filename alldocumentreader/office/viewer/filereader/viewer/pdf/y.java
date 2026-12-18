package alldocumentreader.office.viewer.filereader.viewer.pdf;

import android.net.Uri;
import android.widget.TextView;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class y implements lh.l<Boolean, eh.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0.d f1445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f8.b f1446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PDFPreviewActivity f1447c;

    public y(PDFPreviewActivity pDFPreviewActivity, e0.d dVar, alldocumentreader.office.viewer.filereader.pages.dialog.r rVar) {
        this.f1447c = pDFPreviewActivity;
        this.f1445a = dVar;
        this.f1446b = rVar;
    }

    @Override // lh.l
    public final eh.d invoke(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        PDFPreviewActivity pDFPreviewActivity = this.f1447c;
        if (!zBooleanValue) {
            f8.b bVar = this.f1446b;
            if (bVar != null) {
                bVar.u0();
            }
            if (!pDFPreviewActivity.isDestroyed() && !pDFPreviewActivity.isFinishing()) {
                n.l.f(false, pDFPreviewActivity);
            }
            fd.b.f11340n = false;
            return null;
        }
        v6.a aVar = v6.a.f17007a;
        String strT = fd.b.t("Jm8DZR5wCGVGaS93", "egKqAzZQ");
        String strT2 = fd.b.t("BGkLdwhvKGUPch1uMm0NX1dvXGVf", "cS9OWkiA");
        int i10 = c.b.f4816a;
        a.i.n("FmUIYRBsdA==", "R2EE6SJ9", aVar, strT, strT2.concat(fd.b.t("AmRm", "GaFLAQEQ")));
        TextView textView = pDFPreviewActivity.D;
        e0.d dVar = this.f1445a;
        textView.setText(dVar.f10475f);
        pDFPreviewActivity.q0.setName(dVar.f10475f);
        pDFPreviewActivity.q0.setPath(dVar.f10476g);
        pDFPreviewActivity.f1271t0 = Uri.fromFile(new File(dVar.f10476g));
        pDFPreviewActivity.u0 = dVar.f10476g;
        pDFPreviewActivity.f1274v0 = dVar.f10475f;
        a8.g.a(pDFPreviewActivity.getApplicationContext()).f186b.execute(new x(this));
        return null;
    }
}
