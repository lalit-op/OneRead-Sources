package alldocumentreader.office.viewer.filereader.main.setting;

import a.i;
import alldocumentreader.office.viewer.filereader.R;
import android.view.View;
import androidx.fragment.app.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import eh.d;
import h.n;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.f;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
public final class b extends f8.b {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public a f504l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public alldocumentreader.office.viewer.filereader.main.setting.a f505m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final LinkedHashMap f506n0 = new LinkedHashMap();

    public interface a {
        void q(int i10);
    }

    @Override // androidx.fragment.app.Fragment
    public final void S() {
        this.B = true;
        this.f504l0 = null;
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        this.f506n0.clear();
    }

    @Override // f8.b
    public final int w0() {
        return R.layout.dialog_select_apptheme;
    }

    @Override // f8.b
    public final void x0(e eVar, View view) {
        fd.b.t("AG8BdA==", "UXoTqFNS");
        fd.b.t("B28jdAF4dA==", "YDZCRbmX");
        alldocumentreader.office.viewer.filereader.main.setting.a aVar = new alldocumentreader.office.viewer.filereader.main.setting.a(eVar);
        SelectAppThemeDialog$initView$1$1 selectAppThemeDialog$initView$1$1 = new p<Integer, Integer, d>() { // from class: alldocumentreader.office.viewer.filereader.main.setting.SelectAppThemeDialog$initView$1$1
            @Override // lh.p
            public /* bridge */ /* synthetic */ d invoke(Integer num, Integer num2) {
                invoke(num.intValue(), num2.intValue());
                return d.f10775a;
            }

            public final void invoke(int i10, int i11) {
                if (i10 != i11) {
                    i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("F2V0", "UUvJzzte"), fd.b.t("S2UadDBuUHNvdCJlPmVuYzZpFGs=", "Mo8nY7wy"));
                }
            }
        };
        f.f(selectAppThemeDialog$initView$1$1, fd.b.t("UHNSdGA/Pg==", "2Ml7M4jI"));
        aVar.f502l = selectAppThemeDialog$initView$1$1;
        this.f505m0 = aVar;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.rcv_list);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(eVar, 1, false));
        }
        if (recyclerView != null) {
            recyclerView.setAdapter(this.f505m0);
        }
        View viewFindViewById = view.findViewById(R.id.tv_bt_ok);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new n(0, this, eVar));
        }
    }
}
