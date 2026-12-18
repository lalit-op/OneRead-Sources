package alldocumentreader.office.viewer.filereader.pages.dialog;

import alldocumentreader.office.viewer.filereader.R;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o extends f8.b {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final /* synthetic */ int f677o0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public List<e0.d> f678l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public a f679m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final LinkedHashMap f680n0 = new LinkedHashMap();

    public interface a {
        void f(List<e0.d> list);
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        this.f680n0.clear();
    }

    @Override // f8.b
    public final int w0() {
        return R.layout.dialog_file_remove_recent_confirm;
    }

    @Override // f8.b
    public final void x0(androidx.fragment.app.e eVar, View view) {
        fd.b.t("BW8DdA==", "RIwlqTEO");
        fd.b.t("B28jdAF4dA==", "bFOOhJGf");
        ((AppCompatTextView) view.findViewById(R.id.tv_title)).setText(eVar.getString(R.string.remove_from_x, eVar.getString(R.string.favorite)));
        ((AppCompatTextView) view.findViewById(R.id.tv_hint)).setText(eVar.getString(R.string.only_remove_x_not_delete, eVar.getString(R.string.favorite)));
        View viewFindViewById = view.findViewById(R.id.tv_bt_positive);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new a.e(this, 8));
        }
        View viewFindViewById2 = view.findViewById(R.id.tv_bt_negative);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new a.f(this, 11));
        }
    }
}
