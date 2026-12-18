package alldocumentreader.office.viewer.filereader.viewer;

import android.graphics.Color;
import android.view.View;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseViewerActivity f1216b;

    public /* synthetic */ a(BaseViewerActivity baseViewerActivity, int i10) {
        this.f1215a = i10;
        this.f1216b = baseViewerActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f1215a;
        BaseViewerActivity baseViewerActivity = this.f1216b;
        switch (i10) {
            case 0:
                f.f(baseViewerActivity, fd.b.t("Q2hbc2Aw", "dm72DAzf"));
                break;
            default:
                f.f(baseViewerActivity, fd.b.t("EGgkc0Aw", "JdVoLyKV"));
                View view = baseViewerActivity.f1193i;
                if (view != null) {
                    view.setBackgroundColor(Color.parseColor(fd.b.t("dzEMMTYxRA==", "jqTNuB8v")));
                }
                break;
        }
    }
}
