package lib.zj.pdfeditor;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends a<Void, Boolean> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bitmap f14216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f14217c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f14218e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f14219f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f14220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f14221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ PDFPageView f14222i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(PDFPageView pDFPageView, ZjPDFCore zjPDFCore, Bitmap bitmap, int i10, int i11, int i12, int i13) {
        super(zjPDFCore);
        this.f14222i = pDFPageView;
        this.f14216b = bitmap;
        this.f14217c = i10;
        this.d = i11;
        this.f14220g = i12;
        this.f14221h = i13;
    }

    @Override // lib.zj.pdfeditor.a
    public final Boolean a(ZjPDFCore.b bVar, Object[] objArr) {
        Bitmap bitmap;
        if (bVar == null || (bitmap = this.f14216b) == null || bitmap.isRecycled()) {
            return null;
        }
        PDFPageView pDFPageView = this.f14222i;
        pDFPageView.f14015d0.drawPage(this.f14216b, pDFPageView.f14082b, this.f14217c, this.d, this.f14218e, this.f14219f, this.f14220g, this.f14221h, bVar);
        PDFPageView.L(pDFPageView);
        return Boolean.TRUE;
    }
}
