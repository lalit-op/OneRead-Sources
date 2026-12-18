package alldocumentreader.office.viewer.filereader.main;

import alldocumentreader.office.viewer.filereader.pages.FavoriteActivity;
import alldocumentreader.office.viewer.filereader.pages.FileListActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f8.b f456b;

    public /* synthetic */ g(f8.b bVar, int i10) {
        this.f455a = i10;
        this.f456b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f455a;
        f8.b bVar = this.f456b;
        switch (i10) {
            case 0:
                if (bVar != null) {
                    bVar.u0();
                }
                break;
            case 1:
                e0.d dVar = FavoriteActivity.G;
                if (bVar != null) {
                    bVar.u0();
                }
                break;
            default:
                FileListActivity.a aVar = FileListActivity.O;
                if (bVar != null) {
                    bVar.u0();
                }
                break;
        }
    }
}
