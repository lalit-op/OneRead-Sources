package alldocumentreader.office.viewer.filereader.viewer.wps.search;

import alldocumentreader.office.viewer.filereader.R;

/* JADX INFO: loaded from: classes.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchHelper f1585a;

    public f(SearchHelper searchHelper) {
        this.f1585a = searchHelper;
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.wps.search.a
    public final void a(boolean z10) {
        SearchHelper searchHelper = this.f1585a;
        searchHelper.e(false);
        if (z10) {
            searchHelper.g(true);
        } else {
            SearchHelper.c(searchHelper, R.string.no_results_found);
        }
    }
}
