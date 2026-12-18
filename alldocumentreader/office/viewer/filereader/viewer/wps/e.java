package alldocumentreader.office.viewer.filereader.viewer.wps;

import com.my.target.t3;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1480c;

    public /* synthetic */ e(int i10, int i11, Object obj) {
        this.f1478a = i11;
        this.f1480c = obj;
        this.f1479b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f1478a;
        int i11 = this.f1479b;
        Object obj = this.f1480c;
        switch (i10) {
            case 0:
                WPSViewerActivity wPSViewerActivity = (WPSViewerActivity) obj;
                kotlin.jvm.internal.f.f(wPSViewerActivity, fd.b.t("BmgHc0Ew", "0GqPCNKv"));
                wPSViewerActivity.n0(i11);
                wPSViewerActivity.V();
                break;
            default:
                ((t3.a) obj).a(i11);
                break;
        }
    }
}
