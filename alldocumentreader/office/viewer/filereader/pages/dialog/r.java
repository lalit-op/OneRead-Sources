package alldocumentreader.office.viewer.filereader.pages.dialog;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import com.airbnb.lottie.LottieAnimationView;
import java.io.File;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r extends f8.b implements w {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final /* synthetic */ int f693v0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public AppCompatEditText f694l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public View f695m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public View f696n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public AppCompatTextView f697o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public e0.d f698p0;
    public a q0;
    public boolean r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public long f699s0;
    public final LinkedHashMap u0 = new LinkedHashMap();

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public String f700t0 = "";

    public interface a {
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        this.u0.clear();
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.w
    public final void d(androidx.fragment.app.i iVar) {
        kotlin.jvm.internal.f.f(iVar, fd.b.t("FHIPZwhlNHQdYRZhNGVy", "or98aOxs"));
        this.r0 = true;
        y0(iVar);
        this.f699s0 = System.currentTimeMillis();
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.w
    public final long h() {
        return this.f699s0;
    }

    @Override // f8.b
    public final int w0() {
        return R.layout.dialog_file_rename_delay_cancel;
    }

    @Override // f8.b
    public final void x0(final androidx.fragment.app.e eVar, View view) {
        AppCompatEditText appCompatEditText;
        fd.b.t("AG8BdA==", "0hOdejMH");
        fd.b.t("EW8AdAB4dA==", "kWIx8N75");
        this.f694l0 = (AppCompatEditText) view.findViewById(R.id.et_name);
        this.f695m0 = view.findViewById(R.id.iv_clear);
        this.f696n0 = view.findViewById(R.id.ll_error_tip);
        this.f697o0 = (AppCompatTextView) view.findViewById(R.id.tv_error_tip);
        e0.d dVar = this.f698p0;
        if (dVar != null) {
            final File fileI = dVar.i();
            final String strL0 = a.m.l0(fileI);
            final String strB0 = a.m.B0(fileI);
            final View viewFindViewById = view.findViewById(R.id.tv_bt_positive);
            final View viewFindViewById2 = view.findViewById(R.id.tv_bt_negative);
            final ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.anim_layout);
            final LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(R.id.load_anim);
            if (this.r0) {
                Dialog dialog = this.f3693g0;
                if (dialog != null) {
                    dialog.setCanceledOnTouchOutside(false);
                }
                AppCompatEditText appCompatEditText2 = this.f694l0;
                if (appCompatEditText2 != null) {
                    appCompatEditText2.setText(this.f700t0);
                }
                AppCompatEditText appCompatEditText3 = this.f694l0;
                if (appCompatEditText3 != null) {
                    appCompatEditText3.setSelection(0, this.f700t0.length());
                }
                AppCompatEditText appCompatEditText4 = this.f694l0;
                if (appCompatEditText4 != null) {
                    appCompatEditText4.setFocusable(false);
                }
                AppCompatEditText appCompatEditText5 = this.f694l0;
                if (appCompatEditText5 != null) {
                    appCompatEditText5.setFocusableInTouchMode(false);
                }
                AppCompatEditText appCompatEditText6 = this.f694l0;
                if (appCompatEditText6 != null) {
                    appCompatEditText6.clearFocus();
                }
                View view2 = this.f695m0;
                if (view2 != null) {
                    view2.setVisibility(4);
                }
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(4);
                }
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(4);
                }
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                if (lottieAnimationView != null) {
                    lottieAnimationView.f();
                    return;
                }
                return;
            }
            AppCompatEditText appCompatEditText7 = this.f694l0;
            if (appCompatEditText7 != null) {
                appCompatEditText7.setText(strL0);
            }
            AppCompatEditText appCompatEditText8 = this.f694l0;
            if (appCompatEditText8 != null) {
                appCompatEditText8.setHint(strL0);
            }
            AppCompatEditText appCompatEditText9 = this.f694l0;
            int i10 = 1;
            if (appCompatEditText9 != null) {
                appCompatEditText9.setFilters(new InputFilter[]{new e(), new InputFilter.LengthFilter(80)});
            }
            AppCompatEditText appCompatEditText10 = this.f694l0;
            if (appCompatEditText10 != null) {
                appCompatEditText10.addTextChangedListener(new s(this));
            }
            View view3 = this.f695m0;
            if (view3 != null) {
                view3.setVisibility(strL0.length() == 0 ? 4 : 0);
            }
            View view4 = this.f695m0;
            if (view4 != null) {
                view4.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.l(this, 6));
            }
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: alldocumentreader.office.viewer.filereader.pages.dialog.q
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        String string;
                        View view6;
                        Editable text;
                        String string2;
                        String strT = fd.b.t("EGgkc0Aw", "jkrgVNoF");
                        r rVar = this.f685a;
                        kotlin.jvm.internal.f.f(rVar, strT);
                        String strT2 = fd.b.t("QGMibhBlNXQ=", "BcxsYMC4");
                        Context context = eVar;
                        kotlin.jvm.internal.f.f(context, strT2);
                        String strT3 = fd.b.t("XGYAbDBQO2VWaTJOMm1l", "WOxiUI87");
                        String str = strL0;
                        kotlin.jvm.internal.f.f(str, strT3);
                        String strT4 = fd.b.t("QGYkbAFTOGZWaTVONW1l", "rXmXePCV");
                        String str2 = strB0;
                        kotlin.jvm.internal.f.f(str2, strT4);
                        String strT5 = fd.b.t("QHIobgVtKEZZbGU=", "ZDMoRcJd");
                        File file = fileI;
                        kotlin.jvm.internal.f.f(file, strT5);
                        AppCompatEditText appCompatEditText11 = rVar.f694l0;
                        if (appCompatEditText11 == null || (text = appCompatEditText11.getText()) == null || (string2 = text.toString()) == null || (string = kotlin.text.j.p0(string2).toString()) == null) {
                            string = "";
                        }
                        rVar.f700t0 = string;
                        if (string.length() == 0) {
                            AppCompatTextView appCompatTextView = rVar.f697o0;
                            if (appCompatTextView != null) {
                                appCompatTextView.setText(rVar.z0(context, -1));
                            }
                            view6 = rVar.f696n0;
                            if (view6 == null) {
                                return;
                            }
                        } else {
                            if (kotlin.jvm.internal.f.a(rVar.f700t0, str)) {
                                rVar.u0();
                                return;
                            }
                            int iB = com.drojian.pdfscanner.baselib.utils.a.b(rVar.f700t0 + str2);
                            if (iB != 1) {
                                AppCompatTextView appCompatTextView2 = rVar.f697o0;
                                if (appCompatTextView2 != null) {
                                    appCompatTextView2.setText(rVar.z0(context, iB));
                                }
                                view6 = rVar.f696n0;
                                if (view6 == null) {
                                    return;
                                }
                            } else {
                                if (!com.drojian.pdfscanner.baselib.utils.a.c(file, rVar.f700t0 + str2)) {
                                    e0.d dVar2 = rVar.f698p0;
                                    if (dVar2 != null) {
                                        Dialog dialog2 = rVar.f3693g0;
                                        if (dialog2 != null) {
                                            dialog2.setCanceledOnTouchOutside(false);
                                        }
                                        String strT6 = fd.b.t("HWs=", "6oJ1p3KS");
                                        View view7 = viewFindViewById;
                                        kotlin.jvm.internal.f.e(view7, strT6);
                                        view7.setVisibility(4);
                                        View view8 = viewFindViewById2;
                                        if (view8 != null) {
                                            view8.setVisibility(4);
                                        }
                                        ViewGroup viewGroup2 = viewGroup;
                                        if (viewGroup2 != null) {
                                            viewGroup2.setVisibility(0);
                                        }
                                        LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                                        if (lottieAnimationView2 != null) {
                                            lottieAnimationView2.f();
                                        }
                                        r.a aVar = rVar.q0;
                                        if (aVar != null) {
                                            String strE = alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder(), rVar.f700t0, str2);
                                            PDFPreviewActivity pDFPreviewActivity = (PDFPreviewActivity) aVar;
                                            pDFPreviewActivity.f1248g1 = rVar;
                                            fd.b.f11340n = true;
                                            ProcessFileUtil.e(pDFPreviewActivity, dVar2, strE, new alldocumentreader.office.viewer.filereader.viewer.pdf.y(pDFPreviewActivity, dVar2, rVar));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                AppCompatTextView appCompatTextView3 = rVar.f697o0;
                                if (appCompatTextView3 != null) {
                                    appCompatTextView3.setText(rVar.z0(context, -5));
                                }
                                view6 = rVar.f696n0;
                                if (view6 == null) {
                                    return;
                                }
                            }
                        }
                        view6.setVisibility(0);
                    }
                });
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(new a.e(this, 9));
            }
            androidx.fragment.app.e eVarA = A();
            if (eVarA == null || (appCompatEditText = this.f694l0) == null) {
                return;
            }
            try {
                appCompatEditText.postDelayed(new h.l(appCompatEditText, eVarA, i10), 120L);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    @SuppressLint({"StringFormatInvalid"})
    public final String z0(Context context, int i10) {
        String string;
        String str;
        String str2;
        AppCompatEditText appCompatEditText;
        androidx.fragment.app.e eVarA = A();
        int i11 = 1;
        if (eVarA != null && (appCompatEditText = this.f694l0) != null) {
            try {
                appCompatEditText.postDelayed(new h.l(appCompatEditText, eVarA, i11), 120L);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
        if (i10 == -5) {
            string = context.getString(R.string.already_in_use);
            str = "B28jdAF4OS5XZTlTIHIjbgEoBC4xdAFpDGdhYRRyUWEAeRJpCl84c1Up";
            str2 = "JYAebOx4";
        } else if (i10 == -3) {
            string = context.getString(R.string.note_max_length_toast, fd.b.t("QDU1", "Ht7YgqSc"));
            str = "B28jdAF4OS5XZTlTIHIjbgEoBC4xdAFp0YCXXyphH18IZSNnEGgSdF9hPnR4IGgyUzV0KQ==";
            str2 = "DEIe31Gg";
        } else if (i10 != -1) {
            string = context.getString(R.string.contain_invalid_char);
            str = "B28jdAF4OS5XZTlTIHIjbgEoBC4xdAFpNGd+YyFuMmENbhJpCnYsbFlkEmM8YTgp";
            str2 = "K2RGZPNF";
        } else {
            string = context.getString(R.string.file_name_not_empty);
            str = "B28jdAF4OS5XZTlTIHIjbgEoBC4xdAFpHmdpZjhsDV8KYSBlO24idG9lIHAgeSk=";
            str2 = "WB8ZpGQh";
        }
        kotlin.jvm.internal.f.e(string, fd.b.t(str, str2));
        return string;
    }
}
