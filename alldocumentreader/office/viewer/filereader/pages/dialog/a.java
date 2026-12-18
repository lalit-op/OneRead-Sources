package alldocumentreader.office.viewer.filereader.pages.dialog;

import alldocumentreader.office.viewer.filereader.R;
import android.view.View;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f8.b {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final /* synthetic */ int f642m0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final LinkedHashMap f643l0 = new LinkedHashMap();

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        this.f643l0.clear();
    }

    @Override // f8.b
    public final int w0() {
        return R.layout.dialog_favorite_file_path_changed_exception;
    }

    @Override // f8.b
    public final void x0(androidx.fragment.app.e eVar, View view) {
        fd.b.t("AG8BdA==", "ciy5eBl7");
        fd.b.t("B28jdAF4dA==", "FmLQsC1Q");
        View viewFindViewById = view.findViewById(R.id.tv_bt_ok);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.f(this, 8));
        }
    }
}
