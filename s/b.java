package s;

import alldocumentreader.office.viewer.filereader.R;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b extends f8.b {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final /* synthetic */ int f15902v0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public AppCompatEditText f15903l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public View f15904m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public View f15905n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public AppCompatTextView f15906o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public AppCompatTextView f15907p0;
    public int q0;
    public InterfaceC0192b r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public Boolean f15908s0;
    public final LinkedHashMap u0 = new LinkedHashMap();

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f15909t0 = true;

    public static final class a {
        public static b a(int i10, InterfaceC0192b interfaceC0192b) {
            fd.b.t("HmkddABuP3I=", "n35MwMrG");
            b bVar = new b();
            bVar.q0 = i10;
            bVar.r0 = interfaceC0192b;
            return bVar;
        }
    }

    /* JADX INFO: renamed from: s.b$b, reason: collision with other inner class name */
    public interface InterfaceC0192b {
        void d(int i10);

        void i();
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        this.u0.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void X() {
        this.B = true;
        this.f15909t0 = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Y() {
        this.B = true;
        this.f15909t0 = true;
    }

    @Override // f8.b
    public final int w0() {
        return R.layout.dialog_go_to_page;
    }

    @Override // f8.b
    public final void x0(androidx.fragment.app.e eVar, View view) {
        AppCompatEditText appCompatEditText;
        fd.b.t("AG8BdA==", "5fojCXYc");
        fd.b.t("EW8AdAB4dA==", "M8D2w356");
        this.f15903l0 = (AppCompatEditText) view.findViewById(R.id.et_name);
        this.f15904m0 = view.findViewById(R.id.iv_clear);
        this.f15905n0 = view.findViewById(R.id.ll_error_tip);
        this.f15906o0 = (AppCompatTextView) view.findViewById(R.id.tv_error_tip);
        this.f15907p0 = (AppCompatTextView) view.findViewById(R.id.tv_loading_tip);
        Boolean bool = this.f15908s0;
        if (bool == null || bool.booleanValue()) {
            AppCompatTextView appCompatTextView = this.f15907p0;
            if (appCompatTextView != null) {
                appCompatTextView.setVisibility(8);
            }
        } else {
            AppCompatTextView appCompatTextView2 = this.f15907p0;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setVisibility(0);
            }
        }
        AppCompatEditText appCompatEditText2 = this.f15903l0;
        int i10 = 1;
        if (appCompatEditText2 != null) {
            appCompatEditText2.setHint(M(R.string.enter_page_num, fd.b.t("MQ==", "fq8t7OVa"), String.valueOf(this.q0)));
        }
        AppCompatEditText appCompatEditText3 = this.f15903l0;
        if (appCompatEditText3 != null) {
            appCompatEditText3.setFilters(new com.drojian.pdfscanner.baselib.utils.b[]{new com.drojian.pdfscanner.baselib.utils.b()});
        }
        AppCompatEditText appCompatEditText4 = this.f15903l0;
        if (appCompatEditText4 != null) {
            appCompatEditText4.addTextChangedListener(new c(this, eVar));
        }
        View view2 = this.f15904m0;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.f15904m0;
        if (view3 != null) {
            view3.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.d(this, 14));
        }
        View viewFindViewById = view.findViewById(R.id.tv_bt_positive);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.l(this, 12));
        }
        View viewFindViewById2 = view.findViewById(R.id.tv_bt_negative);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.f(this, 15));
        }
        androidx.fragment.app.e eVarA = A();
        if (eVarA != null) {
            AppCompatEditText appCompatEditText5 = this.f15903l0;
            if (appCompatEditText5 != null) {
                try {
                    appCompatEditText5.postDelayed(new h.l(appCompatEditText5, eVarA, i10), 120L);
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            if (!(eVarA.getResources().getConfiguration().orientation == 1) || (appCompatEditText = this.f15903l0) == null) {
                return;
            }
            appCompatEditText.getViewTreeObserver().addOnWindowFocusChangeListener(new b8.a(appCompatEditText));
        }
    }

    @Override // f8.b
    public final void y0(androidx.fragment.app.i iVar) {
        AppCompatEditText appCompatEditText;
        kotlin.jvm.internal.f.f(iVar, fd.b.t("FHIPZwhlNHQdYRZhNGVy", "g99doSij"));
        super.y0(iVar);
        androidx.fragment.app.e eVarA = A();
        if (eVarA == null || (appCompatEditText = this.f15903l0) == null) {
            return;
        }
        try {
            appCompatEditText.postDelayed(new h.l(appCompatEditText, eVarA, 1), 120L);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public final void z0(boolean z10) {
        AppCompatTextView appCompatTextView;
        int i10;
        this.f15908s0 = Boolean.valueOf(z10);
        if (this.f15909t0) {
            if (z10) {
                appCompatTextView = this.f15907p0;
                if (appCompatTextView == null) {
                    return;
                } else {
                    i10 = 8;
                }
            } else {
                appCompatTextView = this.f15907p0;
                if (appCompatTextView == null) {
                    return;
                } else {
                    i10 = 0;
                }
            }
            appCompatTextView.setVisibility(i10);
        }
    }
}
