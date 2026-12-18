package h;

import alldocumentreader.office.viewer.filereader.R;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p extends f8.b {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ int f11716n0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public h f11717l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final LinkedHashMap f11718m0 = new LinkedHashMap();

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        this.f11718m0.clear();
    }

    @Override // f8.b
    public final int w0() {
        return R.layout.dialog_select_language;
    }

    @Override // f8.b
    public final void x0(androidx.fragment.app.e eVar, View view) {
        fd.b.t("Fm8idA==", "OBTfQFpW");
        fd.b.t("B28jdAF4dA==", "Weww6El8");
        this.f11717l0 = new h(eVar);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.rcv_list);
        int i10 = 0;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(eVar, 1, false));
        }
        if (recyclerView != null) {
            recyclerView.setAdapter(this.f11717l0);
        }
        if (recyclerView != null) {
            recyclerView.post(new o(i10, recyclerView, this));
        }
        View viewFindViewById = view.findViewById(R.id.tv_bt_ok);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.m(eVar, this));
        }
    }
}
