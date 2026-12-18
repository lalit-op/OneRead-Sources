package lib.zj.pdfeditor;

import th.q;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SignatureState f14230b;

    public g(boolean z10, int i10) {
        super(z10);
        this.f14230b = SignatureState.values()[i10];
    }

    @Override // th.q
    public final void a(PDFPageView.a.RunnableC0158a.C0159a c0159a) {
        c0159a.H(this);
    }
}
