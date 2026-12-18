package alldocumentreader.office.viewer.filereader.pages.dialog;

import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.drojian.pdfscanner.baselib.data.LanCode;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class z extends f8.b {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final /* synthetic */ int f733o0 = 0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final LinkedHashMap f736n0 = new LinkedHashMap();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public String f734l0 = "";

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public String f735m0 = "";

    public static final class a {
        public static z a(String str, String str2) {
            kotlin.jvm.internal.f.f(str, fd.b.t("J3ZXaVhhKmxVUzphMGU=", "BlF64Htm"));
            kotlin.jvm.internal.f.f(str2, fd.b.t("FmU8dQ1yKFNAYS5l", "LZYhGUKA"));
            z zVar = new z();
            zVar.f734l0 = str;
            zVar.f735m0 = str2;
            return zVar;
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f737a;

        static {
            int[] iArr = new int[LanCode.values().length];
            iArr[LanCode.KO.ordinal()] = 1;
            iArr[LanCode.JA.ordinal()] = 2;
            iArr[LanCode.AR.ordinal()] = 3;
            iArr[LanCode.RU.ordinal()] = 4;
            iArr[LanCode.UK.ordinal()] = 5;
            iArr[LanCode.ZH_CN.ordinal()] = 6;
            iArr[LanCode.ZH_TW.ordinal()] = 7;
            f737a = iArr;
        }
    }

    public static void z0(androidx.fragment.app.e eVar, AppCompatTextView appCompatTextView, String str, String str2, String str3) {
        Object styleSpan;
        try {
            SpannableString spannableString = new SpannableString(str);
            switch (b.f737a[a0.b.l(eVar).ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    appCompatTextView.setIncludeFontPadding(true);
                    styleSpan = new StyleSpan(1);
                    break;
                default:
                    appCompatTextView.setIncludeFontPadding(false);
                    ThreadLocal<TypedValue> threadLocal = f4.f.f11028a;
                    Typeface typefaceB = eVar.isRestricted() ? null : f4.f.b(eVar, R.font.poppins_semibold, new TypedValue(), 0, null, false);
                    styleSpan = typefaceB == null ? new StyleSpan(1) : new n.d(typefaceB);
                    break;
            }
            int iG0 = kotlin.text.j.g0(str, str2, 0, false, 6);
            spannableString.setSpan(styleSpan, iG0, str2.length() + iG0, 33);
            spannableString.setSpan(new AbsoluteSizeSpan(eVar.getResources().getDimensionPixelSize(R.dimen.sp_16), false), iG0, str2.length() + iG0, 33);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(str3)), iG0, str2.length() + iG0, 33);
            appCompatTextView.setText(spannableString);
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("AW4LZBZz", "apCbf68c"), th2);
            appCompatTextView.setText(str);
        }
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        this.f736n0.clear();
    }

    @Override // f8.b
    public final int w0() {
        return R.layout.dialog_storage_not_enough;
    }

    @Override // f8.b
    @SuppressLint({"SetTextI18n"})
    public final void x0(androidx.fragment.app.e eVar, View view) {
        fd.b.t("AG8BdA==", "7L38QakI");
        fd.b.t("B28jdAF4dA==", "XyXzCmwi");
        View viewFindViewById = view.findViewById(R.id.tv_bt_positive);
        AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(R.id.tv_space_available_tip);
        String string = eVar.getString(R.string.music4_remaining_x, this.f734l0);
        kotlin.jvm.internal.f.e(string, fd.b.t("NW8XdA14MC5XZT5TJ3JYbj0oJS4DdERppIDNYS9uEW4xXwEsSGEyYVlsK2I/ZWJwO2MSKQ==", "c6VyhDqo"));
        kotlin.jvm.internal.f.e(appCompatTextView, fd.b.t("EGgkcw==", "cVg6D1wx"));
        z0(eVar, appCompatTextView, string, this.f734l0, fd.b.t("R0Z6MV0xRQ==", "iA6AZBO6"));
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) view.findViewById(R.id.tv_space_require_tip);
        String string2 = eVar.getString(R.string.lock3_recommend_space, this.f735m0);
        kotlin.jvm.internal.f.e(string2, fd.b.t("EW8AdAB4Li43ZQxTJ3IBblQoYC4wdD9ppoDHbQFuN18BcA9jACx6cjVxDWkhZTtwUmNXKQ==", "DadSQ6G9"));
        kotlin.jvm.internal.f.e(appCompatTextView2, fd.b.t("EGgkcw==", "EKsjAjdx"));
        z0(eVar, appCompatTextView2, string2, this.f735m0, fd.b.t("UTNdNSNGRg==", "OLaklGYO"));
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new h.n(eVar, this));
        }
    }
}
