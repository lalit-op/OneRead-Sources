package alldocumentreader.office.viewer.filereader.pages.list;

import alldocumentreader.office.viewer.filereader.viewer.wps.search.SearchHelper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f802c;

    public /* synthetic */ c(int i10, int i11, Object obj) {
        this.f800a = i11;
        this.f802c = obj;
        this.f801b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f800a;
        int i11 = this.f801b;
        Object obj = this.f802c;
        switch (i10) {
            case 0:
                DirectoriesVPAdapter directoriesVPAdapter = (DirectoriesVPAdapter) obj;
                kotlin.jvm.internal.f.f(directoriesVPAdapter, fd.b.t("BmgHc0Ew", "1hih0ntW"));
                directoriesVPAdapter.a(i11);
                break;
            default:
                SearchHelper searchHelper = (SearchHelper) obj;
                kotlin.jvm.internal.f.f(searchHelper, fd.b.t("BWgxc2ww", "nQqXHGMW"));
                searchHelper.i(i11);
                break;
        }
    }
}
