package alldocumentreader.office.viewer.filereader.pages.dialog;

import alldocumentreader.office.viewer.filereader.R;
import android.app.Dialog;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c extends f8.b {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ int f647n0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public a f648l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final LinkedHashMap f649m0 = new LinkedHashMap();

    public interface a {
        void a();

        void b();
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        this.f649m0.clear();
    }

    @Override // f8.b
    public final int w0() {
        return R.layout.dialog_file_not_support;
    }

    @Override // f8.b
    public final void x0(androidx.fragment.app.e eVar, View view) {
        fd.b.t("GW8udA==", "E9kANDfb");
        fd.b.t("EW8AdAB4dA==", "0yTuwvCz");
        t0(false);
        AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(R.id.tv_content);
        if (appCompatTextView != null) {
            String strL = L(R.string.unsupported_file_content);
            kotlin.jvm.internal.f.e(strL, fd.b.t("FWUaUxFyM243KCouIHQaaV1nHHUtczhwPG8odDFkEmYbbAtfBm80dDVuDCk=", "LZTMrBah"));
            a.m.u0(appCompatTextView, strL);
        }
        View viewFindViewById = view.findViewById(R.id.tv_bt_ok);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.f(this, 9));
        }
        Dialog dialog = this.f3693g0;
        if (dialog != null) {
            dialog.setOnKeyListener(new d(this));
        }
    }
}
