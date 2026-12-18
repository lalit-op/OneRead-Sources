package alldocumentreader.office.viewer.filereader.main.home;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.view.FakeLoadingProgressBar;
import android.content.Context;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.e;

/* JADX INFO: loaded from: classes.dex */
public final class c implements FakeLoadingProgressBar.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f472b;

    public c(d dVar, e eVar) {
        this.f471a = dVar;
        this.f472b = eVar;
    }

    @Override // alldocumentreader.office.viewer.filereader.view.FakeLoadingProgressBar.a
    public final void a(int i10) {
        AppCompatTextView appCompatTextView = this.f471a.f474m0;
        if (appCompatTextView == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append('%');
        appCompatTextView.setText(this.f472b.getString(R.string.loading_files_x, sb2.toString()));
    }
}
