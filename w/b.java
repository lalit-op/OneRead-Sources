package w;

import a.g;
import alldocumentreader.office.viewer.filereader.R;
import android.app.Dialog;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.i;
import h.l;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b extends f8.b {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final /* synthetic */ int f17327s0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public AppCompatEditText f17328l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public AppCompatImageView f17329m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public View f17330n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f17331o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public a f17332p0;
    public boolean q0;
    public final LinkedHashMap r0 = new LinkedHashMap();

    public interface a {
        void a();

        void b(String str);
    }

    public final void A0() {
        AppCompatEditText appCompatEditText;
        AppCompatImageView appCompatImageView = this.f17329m0;
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(R.drawable.ic_more_eye);
        }
        AppCompatEditText appCompatEditText2 = this.f17328l0;
        if (appCompatEditText2 != null) {
            appCompatEditText2.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        }
        View view = this.f17330n0;
        if (view != null) {
            view.setVisibility(0);
        }
        androidx.fragment.app.e eVarA = A();
        if (eVarA == null || (appCompatEditText = this.f17328l0) == null) {
            return;
        }
        try {
            appCompatEditText.postDelayed(new l(appCompatEditText, eVarA, 1), 120L);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        this.r0.clear();
    }

    @Override // f8.b
    public final int w0() {
        return R.layout.dialog_enter_password;
    }

    @Override // f8.b
    public final void x0(androidx.fragment.app.e eVar, View view) {
        AppCompatEditText appCompatEditText;
        fd.b.t("AG8BdA==", "Wf00pUy0");
        fd.b.t("B28jdAF4dA==", "I2D6bNkj");
        t0(this.q0);
        this.f17328l0 = (AppCompatEditText) view.findViewById(R.id.et_password);
        this.f17329m0 = (AppCompatImageView) view.findViewById(R.id.iv_visible);
        this.f17330n0 = view.findViewById(R.id.ll_error_tip);
        AppCompatEditText appCompatEditText2 = this.f17328l0;
        if (appCompatEditText2 != null) {
            appCompatEditText2.addTextChangedListener(new c(this));
        }
        AppCompatImageView appCompatImageView = this.f17329m0;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new a.e(this, 18));
        }
        View viewFindViewById = view.findViewById(R.id.tv_bt_positive);
        int i10 = 20;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new a.f(this, i10));
        }
        View viewFindViewById2 = view.findViewById(R.id.tv_bt_negative);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new g(this, i10));
        }
        androidx.fragment.app.e eVarA = A();
        if (eVarA != null && (appCompatEditText = this.f17328l0) != null) {
            try {
                appCompatEditText.postDelayed(new l(appCompatEditText, eVarA, 1), 120L);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
        z0();
        Dialog dialog = this.f3693g0;
        if (dialog != null) {
            dialog.setOnKeyListener(new d(this));
        }
    }

    @Override // f8.b
    public final void y0(i iVar) {
        AppCompatEditText appCompatEditText;
        kotlin.jvm.internal.f.f(iVar, fd.b.t("FHIPZwhlNHQdYRZhNGVy", "0ZlM6sy3"));
        super.y0(iVar);
        androidx.fragment.app.e eVarA = A();
        if (eVarA != null) {
            AppCompatEditText appCompatEditText2 = this.f17328l0;
            int i10 = 1;
            if (appCompatEditText2 != null) {
                try {
                    appCompatEditText2.postDelayed(new l(appCompatEditText2, eVarA, i10), 120L);
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            if ((eVarA.getResources().getConfiguration().orientation != 1 ? 0 : 1) == 0 || (appCompatEditText = this.f17328l0) == null) {
                return;
            }
            appCompatEditText.getViewTreeObserver().addOnWindowFocusChangeListener(new b8.a(appCompatEditText));
        }
    }

    public final void z0() {
        if (this.f17331o0) {
            AppCompatImageView appCompatImageView = this.f17329m0;
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(R.drawable.ic_more_eye);
            }
            AppCompatEditText appCompatEditText = this.f17328l0;
            if (appCompatEditText != null) {
                appCompatEditText.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            }
        } else {
            AppCompatImageView appCompatImageView2 = this.f17329m0;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setImageResource(R.drawable.ic_more_eye_no);
            }
            AppCompatEditText appCompatEditText2 = this.f17328l0;
            if (appCompatEditText2 != null) {
                appCompatEditText2.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
        AppCompatEditText appCompatEditText3 = this.f17328l0;
        if (appCompatEditText3 != null) {
            p4.g.e(appCompatEditText3, R.style.FontMedium);
        }
        AppCompatEditText appCompatEditText4 = this.f17328l0;
        if (appCompatEditText4 == null) {
            return;
        }
        try {
            appCompatEditText4.setSelection(appCompatEditText4.getText().length());
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }
}
