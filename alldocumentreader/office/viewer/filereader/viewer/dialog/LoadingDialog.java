package alldocumentreader.office.viewer.filereader.viewer.dialog;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.view.FakeLoadingProgressBar;
import android.app.Dialog;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.e;
import eh.d;
import f8.b;
import java.util.LinkedHashMap;
import lh.l;
import s.f;
import s.g;

/* JADX INFO: loaded from: classes.dex */
public final class LoadingDialog extends b {
    public static final /* synthetic */ int r0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public FakeLoadingProgressBar f1223l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public AppCompatTextView f1224m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f1225n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public a f1226o0;
    public final LinkedHashMap q0 = new LinkedHashMap();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public l<? super Integer, d> f1227p0 = new l<Integer, d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.dialog.LoadingDialog$progressListener$1
        @Override // lh.l
        public /* bridge */ /* synthetic */ d invoke(Integer num) {
            invoke(num.intValue());
            return d.f10775a;
        }

        public final void invoke(int i10) {
        }
    };

    public interface a {
        void b();
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        this.q0.clear();
    }

    @Override // f8.b
    public final float v0() {
        return 0.792f;
    }

    @Override // f8.b
    public final int w0() {
        return R.layout.dialog_loading;
    }

    @Override // f8.b
    public final void x0(e eVar, View view) {
        fd.b.t("Fm8idA==", "vQy6BgLk");
        fd.b.t("F28ldCl4dA==", "VqtKLFEZ");
        t0(false);
        this.f1223l0 = (FakeLoadingProgressBar) view.findViewById(R.id.loading_progress_bar);
        this.f1224m0 = (AppCompatTextView) view.findViewById(R.id.tv_progress);
        FakeLoadingProgressBar fakeLoadingProgressBar = this.f1223l0;
        if (fakeLoadingProgressBar != null) {
            fakeLoadingProgressBar.b(0);
        }
        FakeLoadingProgressBar fakeLoadingProgressBar2 = this.f1223l0;
        if (fakeLoadingProgressBar2 != null) {
            fakeLoadingProgressBar2.setPlanTime(0L);
        }
        AppCompatTextView appCompatTextView = this.f1224m0;
        if (appCompatTextView != null) {
            appCompatTextView.setText(eVar.getString(R.string.loading_x, fd.b.t("VCU=", "gLuoldc1")));
        }
        FakeLoadingProgressBar fakeLoadingProgressBar3 = this.f1223l0;
        if (fakeLoadingProgressBar3 != null) {
            fakeLoadingProgressBar3.setOnProgressListener(new f(this, eVar));
        }
        if (this.f1225n0) {
            this.f1225n0 = true;
            FakeLoadingProgressBar fakeLoadingProgressBar4 = this.f1223l0;
            if (fakeLoadingProgressBar4 != null) {
                fakeLoadingProgressBar4.f1080c = 100;
                FakeLoadingProgressBar.a aVar = fakeLoadingProgressBar4.f1081e;
                if (aVar != null) {
                    aVar.a(100);
                }
                fakeLoadingProgressBar4.invalidate();
            }
            FakeLoadingProgressBar fakeLoadingProgressBar5 = this.f1223l0;
            if (fakeLoadingProgressBar5 != null) {
                fakeLoadingProgressBar5.postDelayed(new defpackage.a(this, 5), 200L);
            }
        }
        Dialog dialog = this.f3693g0;
        if (dialog != null) {
            dialog.setOnKeyListener(new g(this));
        }
    }
}
