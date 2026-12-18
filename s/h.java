package s;

import alldocumentreader.office.viewer.filereader.R;
import android.app.Dialog;
import android.view.View;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h extends f8.b {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ int f15920n0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public a f15921l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final LinkedHashMap f15922m0 = new LinkedHashMap();

    public interface a {
        void a();
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        this.f15922m0.clear();
    }

    @Override // f8.b
    public final int w0() {
        return R.layout.dialog_not_print;
    }

    @Override // f8.b
    public final void x0(androidx.fragment.app.e eVar, View view) {
        fd.b.t("AG8BdA==", "17MaQ2lw");
        fd.b.t("Fm8WdFx4dA==", "Buux9vrh");
        t0(false);
        View viewFindViewById = view.findViewById(R.id.tv_bt_ok);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new a.g(this, 18));
        }
        Dialog dialog = this.f3693g0;
        if (dialog != null) {
            dialog.setOnKeyListener(new i(this));
        }
    }
}
