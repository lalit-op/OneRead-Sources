package alldocumentreader.office.viewer.filereader.main.home;

import a.h;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.view.FakeLoadingProgressBar;
import android.content.DialogInterface;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.e;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class d extends f8.b {
    public static final /* synthetic */ int q0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public FakeLoadingProgressBar f473l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public AppCompatTextView f474m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f475n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f476o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final LinkedHashMap f477p0 = new LinkedHashMap();

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        this.f477p0.clear();
    }

    @Override // f8.b, androidx.fragment.app.c, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        f.f(dialogInterface, fd.b.t("AGksbAtn", "jMkfjcze"));
        super.onDismiss(dialogInterface);
    }

    @Override // f8.b
    public final float v0() {
        return 0.792f;
    }

    @Override // f8.b
    public final int w0() {
        return R.layout.dialog_home_page_loading;
    }

    @Override // f8.b
    public final void x0(e eVar, View view) {
        fd.b.t("PG8HdA==", "iHNhXXom");
        fd.b.t("EW8AdAB4dA==", "KTeEMSU1");
        t0(false);
        this.f473l0 = (FakeLoadingProgressBar) view.findViewById(R.id.loading_progress_bar);
        this.f474m0 = (AppCompatTextView) view.findViewById(R.id.tv_progress);
        FakeLoadingProgressBar fakeLoadingProgressBar = this.f473l0;
        if (fakeLoadingProgressBar != null) {
            fakeLoadingProgressBar.b(0);
        }
        FakeLoadingProgressBar fakeLoadingProgressBar2 = this.f473l0;
        if (fakeLoadingProgressBar2 != null) {
            fakeLoadingProgressBar2.setOnProgressListener(new c(this, eVar));
        }
        long j10 = this.f476o0;
        if (j10 != 0) {
            FakeLoadingProgressBar fakeLoadingProgressBar3 = this.f473l0;
            if (fakeLoadingProgressBar3 != null) {
                fakeLoadingProgressBar3.setPlanTime(j10);
            }
        } else {
            FakeLoadingProgressBar fakeLoadingProgressBar4 = this.f473l0;
            if (fakeLoadingProgressBar4 != null) {
                fakeLoadingProgressBar4.setPlanTime(180000L);
            }
        }
        if (this.f475n0) {
            z0();
        }
    }

    public final void z0() {
        int i10 = 1;
        this.f475n0 = true;
        FakeLoadingProgressBar fakeLoadingProgressBar = this.f473l0;
        if (fakeLoadingProgressBar != null) {
            fakeLoadingProgressBar.f1080c = 100;
            FakeLoadingProgressBar.a aVar = fakeLoadingProgressBar.f1081e;
            if (aVar != null) {
                aVar.a(100);
            }
            fakeLoadingProgressBar.invalidate();
        }
        FakeLoadingProgressBar fakeLoadingProgressBar2 = this.f473l0;
        if (fakeLoadingProgressBar2 != null) {
            fakeLoadingProgressBar2.postDelayed(new h(this, i10), 200L);
        }
    }
}
