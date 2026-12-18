package lib.zj.pdfeditor;

import android.graphics.PointF;
import th.m;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PointF f14207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PDFPageAdapter.b f14208b;

    public b(PDFPageAdapter.b bVar, PointF pointF) {
        this.f14208b = bVar;
        this.f14207a = pointF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PDFPageAdapter.b bVar = this.f14208b;
        m repository = PDFPageAdapter.this.getRepository();
        PointF pointF = this.f14207a;
        int i10 = bVar.f14008a;
        repository.b(i10, pointF);
        vh.c cVar = PDFPageAdapter.this.getRepository().f16361a.get(i10);
        PDFPageView pDFPageView = bVar.f14009b;
        if (pDFPageView.getPage() == i10) {
            pDFPageView.G(i10, new PointF(cVar.d, cVar.f17315e), cVar.f17314c, i10 == bVar.f14010c);
        }
    }
}
