package lib.zj.pdfeditor;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends a<Void, Boolean> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bitmap f14209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f14210c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f14211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f14212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f14213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f14214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ PDFPageView f14215i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(PDFPageView pDFPageView, ZjPDFCore zjPDFCore, Bitmap bitmap, int i10, int i11, int i12, int i13, int i14, int i15) {
        super(zjPDFCore);
        this.f14215i = pDFPageView;
        this.f14209b = bitmap;
        this.f14210c = i10;
        this.d = i11;
        this.f14211e = i12;
        this.f14212f = i13;
        this.f14213g = i14;
        this.f14214h = i15;
    }

    @Override // lib.zj.pdfeditor.a
    public final Boolean a(ZjPDFCore.b bVar, Object[] objArr) {
        Bitmap bitmap;
        if (bVar == null || (bitmap = this.f14209b) == null || bitmap.isRecycled()) {
            return null;
        }
        PDFPageView pDFPageView = this.f14215i;
        pDFPageView.f14015d0.drawPage(this.f14209b, pDFPageView.f14082b, this.f14210c, this.d, this.f14211e, this.f14212f, this.f14213g, this.f14214h, bVar);
        return Boolean.TRUE;
    }
}
