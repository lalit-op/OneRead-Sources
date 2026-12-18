package alldocumentreader.office.viewer.filereader.viewer.wps.search;

import alldocumentreader.office.viewer.filereader.R;

/* JADX INFO: loaded from: classes.dex */
public final class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchHelper f1586a;

    public g(SearchHelper searchHelper) {
        this.f1586a = searchHelper;
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.wps.search.a
    public final void a(boolean z10) {
        SearchHelper searchHelper = this.f1586a;
        searchHelper.e(false);
        if (z10) {
            return;
        }
        SearchHelper.c(searchHelper, R.string.no_more_results);
    }
}
