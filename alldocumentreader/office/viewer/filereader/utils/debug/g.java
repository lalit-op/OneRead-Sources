package alldocumentreader.office.viewer.filereader.utils.debug;

import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g extends f8.b {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final /* synthetic */ int f990s0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public AppCompatEditText f991l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public View f992m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public View f993n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public AppCompatTextView f994o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public e0.d f995p0;
    public a q0;
    public final LinkedHashMap r0 = new LinkedHashMap();

    public interface a {
        void c(e0.d dVar, String str);
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        this.r0.clear();
    }

    @Override // f8.b
    public final int w0() {
        return R.layout.dialog_file_rename;
    }

    @Override // f8.b
    public final void x0(final androidx.fragment.app.e eVar, View view) {
        char c4;
        char c10;
        AppCompatEditText appCompatEditText;
        fd.b.t("Nm8pdA==", "3fDFrjO9");
        fd.b.t("B28jdAF4dA==", "GTXZdpkJ");
        this.f991l0 = (AppCompatEditText) view.findViewById(R.id.et_name);
        this.f992m0 = view.findViewById(R.id.iv_clear);
        this.f993n0 = view.findViewById(R.id.ll_error_tip);
        this.f994o0 = (AppCompatTextView) view.findViewById(R.id.tv_error_tip);
        e0.d dVar = this.f995p0;
        if (dVar != null) {
            final File fileI = dVar.i();
            final String strL0 = a.m.l0(fileI);
            final String strB0 = a.m.B0(fileI);
            AppCompatEditText appCompatEditText2 = this.f991l0;
            if (appCompatEditText2 != null) {
                appCompatEditText2.setText(strL0);
            }
            AppCompatEditText appCompatEditText3 = this.f991l0;
            if (appCompatEditText3 != null) {
                appCompatEditText3.setHint(strL0);
            }
            AppCompatEditText appCompatEditText4 = this.f991l0;
            if (appCompatEditText4 != null) {
                appCompatEditText4.addTextChangedListener(new h(this));
            }
            View view2 = this.f992m0;
            int i10 = 1;
            if (view2 != null) {
                view2.setVisibility(strL0.length() == 0 ? 4 : 0);
            }
            View view3 = this.f992m0;
            if (view3 != null) {
                view3.setOnClickListener(new a.e(this, 12));
            }
            View viewFindViewById = view.findViewById(R.id.tv_bt_positive);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: alldocumentreader.office.viewer.filereader.utils.debug.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        String string;
                        g.a aVar;
                        View view5;
                        Editable text;
                        String string2;
                        String strT = fd.b.t("BmgHc0Ew", "0vvvATrq");
                        g gVar = this.f986a;
                        kotlin.jvm.internal.f.f(gVar, strT);
                        String strT2 = fd.b.t("VmMBbhFlInQ=", "YN48ZtRS");
                        Context context = eVar;
                        kotlin.jvm.internal.f.f(context, strT2);
                        String strT3 = fd.b.t("QGYkbAFQP2VWaTVONW1l", "YWRmJLpW");
                        String str = strL0;
                        kotlin.jvm.internal.f.f(str, strT3);
                        String strT4 = fd.b.t("VmYHbABTL2Y2aQBOMm1l", "5qR3kNss");
                        String str2 = strB0;
                        kotlin.jvm.internal.f.f(str2, strT4);
                        String strT5 = fd.b.t("VnILbgRtP0Y5bGU=", "lf5WV0nU");
                        File file = fileI;
                        kotlin.jvm.internal.f.f(file, strT5);
                        AppCompatEditText appCompatEditText5 = gVar.f991l0;
                        if (appCompatEditText5 == null || (text = appCompatEditText5.getText()) == null || (string2 = text.toString()) == null || (string = kotlin.text.j.p0(string2).toString()) == null) {
                            string = "";
                        }
                        if (!(string.length() == 0)) {
                            if (!kotlin.jvm.internal.f.a(string, str)) {
                                int iB = com.drojian.pdfscanner.baselib.utils.a.b(string.concat(str2));
                                if (iB != 1) {
                                    AppCompatTextView appCompatTextView = gVar.f994o0;
                                    if (appCompatTextView != null) {
                                        appCompatTextView.setText(gVar.z0(context, iB));
                                    }
                                    view5 = gVar.f993n0;
                                    if (view5 == null) {
                                        return;
                                    }
                                } else if (com.drojian.pdfscanner.baselib.utils.a.c(file, string.concat(str2))) {
                                    AppCompatTextView appCompatTextView2 = gVar.f994o0;
                                    if (appCompatTextView2 != null) {
                                        appCompatTextView2.setText(gVar.z0(context, -5));
                                    }
                                    view5 = gVar.f993n0;
                                    if (view5 == null) {
                                        return;
                                    }
                                } else {
                                    e0.d dVar2 = gVar.f995p0;
                                    if (dVar2 != null && (aVar = gVar.q0) != null) {
                                        aVar.c(dVar2, string.concat(str2));
                                    }
                                }
                            }
                            gVar.u0();
                            return;
                        }
                        AppCompatTextView appCompatTextView3 = gVar.f994o0;
                        if (appCompatTextView3 != null) {
                            appCompatTextView3.setText(gVar.z0(context, -1));
                        }
                        view5 = gVar.f993n0;
                        if (view5 == null) {
                            return;
                        }
                        view5.setVisibility(0);
                    }
                });
            }
            View viewFindViewById2 = view.findViewById(R.id.tv_bt_negative);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(new a.g(this, 15));
            }
            androidx.fragment.app.e eVarA = A();
            if (eVarA != null && (appCompatEditText = this.f991l0) != null) {
                try {
                    appCompatEditText.postDelayed(new h.l(appCompatEditText, eVarA, i10), 120L);
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            androidx.fragment.app.e eVarA2 = A();
            if (eVarA2 != null) {
                try {
                    String strSubstring = hf.a.b(eVarA2).substring(1280, 1311);
                    kotlin.jvm.internal.f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    Charset charset = kotlin.text.a.f13524a;
                    byte[] bytes = strSubstring.getBytes(charset);
                    kotlin.jvm.internal.f.e(bytes, "this as java.lang.String).getBytes(charset)");
                    byte[] bytes2 = "f7a13205f378ca662ec1d81ed548897".getBytes(charset);
                    kotlin.jvm.internal.f.e(bytes2, "this as java.lang.String).getBytes(charset)");
                    long j10 = 2;
                    if (System.currentTimeMillis() % j10 == 0) {
                        int iNextInt = hf.a.f12242a.nextInt(0, bytes.length / 2);
                        int i11 = 0;
                        while (true) {
                            if (i11 > iNextInt) {
                                c10 = 0;
                                break;
                            } else {
                                if (bytes[i11] != bytes2[i11]) {
                                    c10 = 16;
                                    break;
                                }
                                i11++;
                            }
                        }
                        if ((c10 ^ 0) != 0) {
                            hf.a.a();
                            throw null;
                        }
                    } else if (!Arrays.equals(bytes2, bytes)) {
                        hf.a.a();
                        throw null;
                    }
                    try {
                        String strSubstring2 = lg.a.b(eVarA2).substring(1476, 1507);
                        kotlin.jvm.internal.f.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        Charset charset2 = kotlin.text.a.f13524a;
                        byte[] bytes3 = strSubstring2.getBytes(charset2);
                        kotlin.jvm.internal.f.e(bytes3, "this as java.lang.String).getBytes(charset)");
                        byte[] bytes4 = "71fd42ab5a2d95b8ba80221a9fc7d5d".getBytes(charset2);
                        kotlin.jvm.internal.f.e(bytes4, "this as java.lang.String).getBytes(charset)");
                        if (System.currentTimeMillis() % j10 != 0) {
                            if (Arrays.equals(bytes4, bytes3)) {
                                return;
                            }
                            lg.a.a();
                            throw null;
                        }
                        int iNextInt2 = lg.a.f13968a.nextInt(0, bytes3.length / 2);
                        int i12 = 0;
                        while (true) {
                            if (i12 > iNextInt2) {
                                c4 = 0;
                                break;
                            } else {
                                if (bytes3[i12] != bytes4[i12]) {
                                    c4 = 16;
                                    break;
                                }
                                i12++;
                            }
                        }
                        if ((c4 ^ 0) == 0) {
                            return;
                        }
                        lg.a.a();
                        throw null;
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        lg.a.a();
                        throw null;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    hf.a.a();
                    throw null;
                }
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
        if (eVarA != null && (appCompatEditText = this.f991l0) != null) {
            try {
                appCompatEditText.postDelayed(new h.l(appCompatEditText, eVarA, i11), 120L);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
        if (i10 == -5) {
            string = context.getString(R.string.already_in_use);
            str = "Bm9ddAZ4HS5XZT5TJ3JYbj0oJS4DdERpKGdFYSpyHWEBeWxpDV8cc1Up";
            str2 = "7ne3ci1l";
        } else if (i10 == -3) {
            string = context.getString(R.string.note_max_length_toast, fd.b.t("VjU1", "vibrLTmc"));
            str = "EW8odBx4LS5XZT5TJ3JYbj0oJS4DdERppIDNZRltGXgtbCNuHnQxX0RvK3MnLBMybzVVKQ==";
            str2 = "YFrFyYBH";
        } else if (i10 != -1) {
            string = context.getString(R.string.contain_invalid_char);
            str = "CG8mdAh4Mi5XZT5TJ3JYbj0oJS4DdERpKGdFYyluDGECbhdpA3YnbFlkFWM7YUMp";
            str2 = "JekHmF2d";
        } else {
            string = context.getString(R.string.file_name_not_empty);
            str = "EW8AdAB4Li43ZQxTJ3IBblQoYC4wdD9pXWdrZhBsL18cYQNlOm41dA9lFXAneSk=";
            str2 = "3EyJreSB";
        }
        kotlin.jvm.internal.f.e(string, fd.b.t(str, str2));
        return string;
    }
}
