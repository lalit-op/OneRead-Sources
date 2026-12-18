package s;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.view.FakeLoadingProgressBar;
import alldocumentreader.office.viewer.filereader.viewer.dialog.LoadingDialog;
import android.content.Context;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes.dex */
public final class f implements FakeLoadingProgressBar.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LoadingDialog f15917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f15918b;

    public f(LoadingDialog loadingDialog, androidx.fragment.app.e eVar) {
        this.f15917a = loadingDialog;
        this.f15918b = eVar;
    }

    @Override // alldocumentreader.office.viewer.filereader.view.FakeLoadingProgressBar.a
    public final void a(int i10) {
        LoadingDialog loadingDialog = this.f15917a;
        AppCompatTextView appCompatTextView = loadingDialog.f1224m0;
        if (appCompatTextView != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i10);
            sb2.append('%');
            appCompatTextView.setText(this.f15918b.getString(R.string.loading_x, sb2.toString()));
        }
        loadingDialog.f1227p0.invoke(Integer.valueOf(i10));
    }
}
