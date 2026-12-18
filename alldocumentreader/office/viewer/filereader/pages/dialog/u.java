package alldocumentreader.office.viewer.filereader.pages.dialog;

import alldocumentreader.office.viewer.filereader.R;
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
public final class u extends f8.b implements w {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final /* synthetic */ int f706v0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public AppCompatEditText f707l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public View f708m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public View f709n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public AppCompatTextView f710o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public e0.d f711p0;
    public a q0;
    public boolean r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public long f712s0;
    public final LinkedHashMap u0 = new LinkedHashMap();

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public String f713t0 = "";

    public interface a {
        void j(f8.b bVar, e0.d dVar, String str);
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        this.u0.clear();
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.w
    public final void d(androidx.fragment.app.i iVar) {
        kotlin.jvm.internal.f.f(iVar, fd.b.t("FHIPZwhlNHQdYRZhNGVy", "5SBvgA33"));
        this.r0 = true;
        y0(iVar);
        this.f712s0 = System.currentTimeMillis();
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.w
    public final long h() {
        return this.f712s0;
    }

    @Override // f8.b
    public final int w0() {
        return R.layout.dialog_file_rename;
    }

    @Override // f8.b
    public final void x0(final androidx.fragment.app.e eVar, View view) {
        AppCompatEditText appCompatEditText;
        fd.b.t("A28DdA==", "JVqliGqN");
        fd.b.t("B28jdAF4dA==", "oiePGXNX");
        this.f707l0 = (AppCompatEditText) view.findViewById(R.id.et_name);
        this.f708m0 = view.findViewById(R.id.iv_clear);
        this.f709n0 = view.findViewById(R.id.ll_error_tip);
        this.f710o0 = (AppCompatTextView) view.findViewById(R.id.tv_error_tip);
        e0.d dVar = this.f711p0;
        if (dVar != null) {
            final File fileI = dVar.i();
            final String strL0 = a.m.l0(fileI);
            final String strB0 = a.m.B0(fileI);
            View viewFindViewById = view.findViewById(R.id.tv_bt_positive);
            View viewFindViewById2 = view.findViewById(R.id.tv_bt_negative);
            ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.anim_layout);
            LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(R.id.load_anim);
            if (this.r0) {
                Dialog dialog = this.f3693g0;
                if (dialog != null) {
                    dialog.setCanceledOnTouchOutside(false);
                }
                AppCompatEditText appCompatEditText2 = this.f707l0;
                if (appCompatEditText2 != null) {
                    appCompatEditText2.setText(this.f713t0);
                }
                AppCompatEditText appCompatEditText3 = this.f707l0;
                if (appCompatEditText3 != null) {
                    appCompatEditText3.setSelection(0, this.f713t0.length());
                }
                AppCompatEditText appCompatEditText4 = this.f707l0;
                if (appCompatEditText4 != null) {
                    appCompatEditText4.setFocusable(false);
                }
                AppCompatEditText appCompatEditText5 = this.f707l0;
                if (appCompatEditText5 != null) {
                    appCompatEditText5.setFocusableInTouchMode(false);
                }
                AppCompatEditText appCompatEditText6 = this.f707l0;
                if (appCompatEditText6 != null) {
                    appCompatEditText6.clearFocus();
                }
                View view2 = this.f708m0;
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
            AppCompatEditText appCompatEditText7 = this.f707l0;
            if (appCompatEditText7 != null) {
                appCompatEditText7.setText(strL0);
            }
            AppCompatEditText appCompatEditText8 = this.f707l0;
            if (appCompatEditText8 != null) {
                appCompatEditText8.setHint(strL0);
            }
            AppCompatEditText appCompatEditText9 = this.f707l0;
            int i10 = 1;
            if (appCompatEditText9 != null) {
                appCompatEditText9.setFilters(new InputFilter[]{new e(), new InputFilter.LengthFilter(80)});
            }
            AppCompatEditText appCompatEditText10 = this.f707l0;
            if (appCompatEditText10 != null) {
                appCompatEditText10.addTextChangedListener(new v(this));
            }
            View view3 = this.f708m0;
            if (view3 != null) {
                view3.setVisibility(strL0.length() == 0 ? 4 : 0);
            }
            View view4 = this.f708m0;
            if (view4 != null) {
                view4.setOnClickListener(new a.f(this, 12));
            }
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: alldocumentreader.office.viewer.filereader.pages.dialog.t
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        String string;
                        u.a aVar;
                        View view6;
                        Editable text;
                        String string2;
                        String strT = fd.b.t("EGgkc0Aw", "Dinu6C6s");
                        u uVar = this.f702a;
                        kotlin.jvm.internal.f.f(uVar, strT);
                        String strT2 = fd.b.t("QGMibhBlNXQ=", "b26xLVCb");
                        Context context = eVar;
                        kotlin.jvm.internal.f.f(context, strT2);
                        String strT3 = fd.b.t("VmYHbABQKGU2aQBOMm1l", "evtjaTZP");
                        String str = strL0;
                        kotlin.jvm.internal.f.f(str, strT3);
                        String strT4 = fd.b.t("VmYHbABTL2Y2aQBOMm1l", "bZzajYNA");
                        String str2 = strB0;
                        kotlin.jvm.internal.f.f(str2, strT4);
                        String strT5 = fd.b.t("QHIobgVtKEZZbGU=", "n4Q1uWJe");
                        File file = fileI;
                        kotlin.jvm.internal.f.f(file, strT5);
                        AppCompatEditText appCompatEditText11 = uVar.f707l0;
                        if (appCompatEditText11 == null || (text = appCompatEditText11.getText()) == null || (string2 = text.toString()) == null || (string = kotlin.text.j.p0(string2).toString()) == null) {
                            string = "";
                        }
                        uVar.f713t0 = string;
                        if (!(string.length() == 0)) {
                            if (!kotlin.jvm.internal.f.a(uVar.f713t0, str)) {
                                int iB = com.drojian.pdfscanner.baselib.utils.a.b(uVar.f713t0 + str2);
                                if (iB != 1) {
                                    AppCompatTextView appCompatTextView = uVar.f710o0;
                                    if (appCompatTextView != null) {
                                        appCompatTextView.setText(uVar.z0(context, iB));
                                    }
                                    view6 = uVar.f709n0;
                                    if (view6 == null) {
                                        return;
                                    }
                                } else {
                                    if (com.drojian.pdfscanner.baselib.utils.a.c(file, uVar.f713t0 + str2)) {
                                        AppCompatTextView appCompatTextView2 = uVar.f710o0;
                                        if (appCompatTextView2 != null) {
                                            appCompatTextView2.setText(uVar.z0(context, -5));
                                        }
                                        view6 = uVar.f709n0;
                                        if (view6 == null) {
                                            return;
                                        }
                                    } else {
                                        e0.d dVar2 = uVar.f711p0;
                                        if (dVar2 != null && (aVar = uVar.q0) != null) {
                                            aVar.j(uVar, dVar2, alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder(), uVar.f713t0, str2));
                                        }
                                    }
                                }
                            }
                            uVar.u0();
                            return;
                        }
                        AppCompatTextView appCompatTextView3 = uVar.f710o0;
                        if (appCompatTextView3 != null) {
                            appCompatTextView3.setText(uVar.z0(context, -1));
                        }
                        view6 = uVar.f709n0;
                        if (view6 == null) {
                            return;
                        }
                        view6.setVisibility(0);
                    }
                });
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.d(this, 7));
            }
            androidx.fragment.app.e eVarA = A();
            if (eVarA == null || (appCompatEditText = this.f707l0) == null) {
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
        if (eVarA != null && (appCompatEditText = this.f707l0) != null) {
            try {
                appCompatEditText.postDelayed(new h.l(appCompatEditText, eVarA, i11), 120L);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
        if (i10 == -5) {
            string = context.getString(R.string.already_in_use);
            str = "B28jdAF4OS5XZTlTIHIjbgEoBC4xdAFpOGdgYRVyJGEAeRJpCl84c1Up";
            str2 = "EX3YVNyA";
        } else if (i10 == -3) {
            string = context.getString(R.string.note_max_length_toast, fd.b.t("QDU1", "E0Nt2eHq"));
            str = "B28jdAF4OS5XZTlTIHIjbgEoBC4xdAFpioDLXxdhCF8IZSNnEGgSdF9hPnR4IGgyUzV0KQ==";
            str2 = "fokthmzp";
        } else if (i10 != -1) {
            string = context.getString(R.string.contain_invalid_char);
            str = "J28KdAx4Gy5XZT5TJ3JYbj0oJS4DdERpKGdFYyluDGEtbjtpB3YObFlkFWM7YUMp";
            str2 = "CbDdio9f";
        } else {
            string = context.getString(R.string.file_name_not_empty);
            str = "AG8DdCd4Qy5XZT5TJ3JYbj0oJS4DdERpKGdFZi9sHV8NYQBlHW5YdG9lJ3AneSk=";
            str2 = "gGcmB7Dy";
        }
        kotlin.jvm.internal.f.e(string, fd.b.t(str, str2));
        return string;
    }
}
