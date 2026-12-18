package alldocumentreader.office.viewer.filereader.viewer.pdf;

import alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity;
import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements lh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1349b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f1348a = i10;
        this.f1349b = obj;
    }

    @Override // lh.a
    public final Object invoke() {
        int i10 = this.f1348a;
        Object obj = this.f1349b;
        switch (i10) {
            case 0:
                String str = PDFPreviewActivity.f1235q1;
                int i11 = RecycleBinActivity.f588z;
                RecycleBinActivity.a.a((Activity) obj, 2);
                break;
            default:
                e0 e0Var = PDFPreviewActivity.this.t;
                if (e0Var != null) {
                    e0Var.setSkipLoad(true);
                }
                break;
        }
        return null;
    }
}
