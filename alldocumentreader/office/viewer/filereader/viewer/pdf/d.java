package alldocumentreader.office.viewer.filereader.viewer.pdf;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements lh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1357b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f1356a = i10;
        this.f1357b = obj;
    }

    @Override // lh.a
    public final Object invoke() {
        int i10 = this.f1356a;
        Object obj = this.f1357b;
        switch (i10) {
            case 0:
                e0 e0Var = ((PDFPreviewActivity) obj).t;
                if (e0Var != null) {
                    e0Var.setSkipLoad(false);
                }
                break;
            default:
                e0 e0Var2 = PDFPreviewActivity.this.t;
                if (e0Var2 != null) {
                    e0Var2.setSkipLoad(false);
                }
                break;
        }
        return null;
    }
}
