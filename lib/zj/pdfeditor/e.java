package lib.zj.pdfeditor;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends a<Void, Boolean> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bitmap f14223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f14224c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f14225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f14226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f14227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f14228h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ PDFPageView f14229i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(PDFPageView pDFPageView, ZjPDFCore zjPDFCore, Bitmap bitmap, int i10, int i11, int i12, int i13, int i14, int i15) {
        super(zjPDFCore);
        this.f14229i = pDFPageView;
        this.f14223b = bitmap;
        this.f14224c = i10;
        this.d = i11;
        this.f14225e = i12;
        this.f14226f = i13;
        this.f14227g = i14;
        this.f14228h = i15;
    }

    @Override // lib.zj.pdfeditor.a
    public final Boolean a(ZjPDFCore.b bVar, Object[] objArr) {
        Bitmap bitmap;
        if (bVar == null || (bitmap = this.f14223b) == null || bitmap.isRecycled()) {
            return null;
        }
        PDFPageView pDFPageView = this.f14229i;
        pDFPageView.f14015d0.updatePage(this.f14223b, pDFPageView.f14082b, this.f14224c, this.d, this.f14225e, this.f14226f, this.f14227g, this.f14228h, bVar);
        PDFPageView.L(pDFPageView);
        return Boolean.TRUE;
    }
}
