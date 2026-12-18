package alldocumentreader.office.viewer.filereader.pages.dialog;

import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b extends f8.b {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ int f644n0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public e0.d f645l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final LinkedHashMap f646m0 = new LinkedHashMap();

    public static final class a {
        public static b a(e0.d dVar) {
            kotlin.jvm.internal.f.f(dVar, fd.b.t("Lmk4ZT1vAmVs", "qZHTpfjX"));
            b bVar = new b();
            bVar.f645l0 = dVar;
            return bVar;
        }
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        this.f646m0.clear();
    }

    @Override // f8.b
    public final int w0() {
        return R.layout.dialog_file_info;
    }

    @Override // f8.b
    @SuppressLint({"SetTextI18n"})
    public final void x0(androidx.fragment.app.e eVar, View view) {
        String strU;
        fd.b.t("Fm8idA==", "Jwby6RXi");
        fd.b.t("B28jdAF4dA==", "DppkoceO");
        AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(R.id.tv_name);
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) view.findViewById(R.id.tv_file_size);
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) view.findViewById(R.id.tv_file_path);
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) view.findViewById(R.id.tv_last_modified_time);
        AppCompatTextView appCompatTextView5 = (AppCompatTextView) view.findViewById(R.id.tv_last_view_time_title);
        AppCompatTextView appCompatTextView6 = (AppCompatTextView) view.findViewById(R.id.tv_last_view_time);
        e0.d dVar = this.f645l0;
        if (dVar != null) {
            if (appCompatTextView != null) {
                appCompatTextView.setText(dVar.f10475f);
            }
            if (a0.b.m(eVar)) {
                if (appCompatTextView2 != null) {
                    strU = a.m.L(eVar, dVar.f10477h);
                    appCompatTextView2.setText(strU);
                }
            } else if (appCompatTextView2 != null) {
                strU = a.m.U(eVar, dVar.f10477h);
                appCompatTextView2.setText(strU);
            }
            if (appCompatTextView3 != null) {
                appCompatTextView3.setText(dVar.f10476g);
            }
            if (appCompatTextView4 != null) {
                appCompatTextView4.setText(rb.a.D(eVar, dVar.f10474e));
            }
            if (dVar.f10473c > 0) {
                if (appCompatTextView5 != null) {
                    appCompatTextView5.setVisibility(0);
                }
                if (appCompatTextView6 != null) {
                    appCompatTextView6.setVisibility(0);
                }
                if (appCompatTextView6 != null) {
                    appCompatTextView6.setText(rb.a.D(eVar, dVar.f10473c));
                }
            } else {
                if (appCompatTextView5 != null) {
                    appCompatTextView5.setVisibility(8);
                }
                if (appCompatTextView6 != null) {
                    appCompatTextView6.setVisibility(8);
                }
            }
        }
        View viewFindViewById = view.findViewById(R.id.tv_bt_ok);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new a.e(this, 7));
        }
    }
}
