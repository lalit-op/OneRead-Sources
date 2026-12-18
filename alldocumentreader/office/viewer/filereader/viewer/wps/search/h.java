package alldocumentreader.office.viewer.filereader.viewer.wps.search;

import alldocumentreader.office.viewer.filereader.R;

/* JADX INFO: loaded from: classes.dex */
public final class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchHelper f1587a;

    public h(SearchHelper searchHelper) {
        this.f1587a = searchHelper;
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.wps.search.a
    public final void a(boolean z10) {
        SearchHelper searchHelper = this.f1587a;
        searchHelper.e(false);
        if (z10) {
            return;
        }
        SearchHelper.c(searchHelper, R.string.no_more_results);
    }
}
