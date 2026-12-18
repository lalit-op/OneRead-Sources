package alldocumentreader.office.viewer.filereader.pages;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FileListActivity f749b;

    public /* synthetic */ k(FileListActivity fileListActivity, int i10) {
        this.f748a = i10;
        this.f749b = fileListActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = this.f748a;
        FileListActivity fileListActivity = this.f749b;
        switch (i10) {
            case 0:
                FileListActivity.a aVar = FileListActivity.O;
                kotlin.jvm.internal.f.f(fileListActivity, fd.b.t("EGgkc0Aw", "F1woyuPo"));
                FileSearchActivity.a aVar2 = FileSearchActivity.f563w;
                int i11 = fileListActivity.f560z;
                aVar2.getClass();
                FileSearchActivity.a.a(fileListActivity, i11);
                a.m.D(fileListActivity.f560z, 5, new e0.d());
                break;
            default:
                FileListActivity.a aVar3 = FileListActivity.O;
                kotlin.jvm.internal.f.f(fileListActivity, fd.b.t("BmgHc0Ew", "gKWbSwkC"));
                fileListActivity.onBackPressed();
                break;
        }
    }
}
