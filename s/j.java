package s;

import alldocumentreader.office.viewer.filereader.R;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j extends f8.b {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final /* synthetic */ int f15924o0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public b f15925l0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final LinkedHashMap f15927n0 = new LinkedHashMap();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public String f15926m0 = "";

    public static final class a {
        public static j a(String str, b bVar) {
            kotlin.jvm.internal.f.f(str, fd.b.t("B3Js", "xVkSF6Oj"));
            fd.b.t("H2kwdF1uXHI=", "rTsC898W");
            j jVar = new j();
            jVar.f15926m0 = str;
            jVar.f15925l0 = bVar;
            return jVar;
        }
    }

    public interface b {
        void a();
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        this.f15927n0.clear();
    }

    @Override // f8.b
    public final int w0() {
        return R.layout.dialog_open_link;
    }

    @Override // f8.b
    public final void x0(androidx.fragment.app.e eVar, View view) {
        fd.b.t("AG8BdA==", "vWSVWRCK");
        fd.b.t("B28jdAF4dA==", "Cosr3DbY");
        AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(R.id.tv_content);
        if (appCompatTextView != null) {
            CharSequence charSequenceM = M(R.string.pdf_reader1_open_link_desc_gpt, this.f15926m0);
            kotlin.jvm.internal.f.e(charSequenceM, fd.b.t("MGU/U01yDm5XKBguIHRDaTRnWXAUZmlypIDNXylwHW4IbCJuUl8DZUNjFWcjdB0gL3IbKQ==", "JLWK9gbR"));
            try {
                int iG0 = kotlin.text.j.g0(charSequenceM, this.f15926m0, 0, false, 6);
                SpannableString spannableString = new SpannableString(charSequenceM);
                spannableString.setSpan(new ForegroundColorSpan(androidx.core.content.a.b(eVar, R.color.faq_content_link)), iG0, this.f15926m0.length() + iG0, 33);
                charSequenceM = spannableString;
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            appCompatTextView.setText(charSequenceM);
        }
        View viewFindViewById = view.findViewById(R.id.tv_bt_ok);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.d(this, 15));
        }
        View viewFindViewById2 = view.findViewById(R.id.tv_bt_cancel);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.l(this, 13));
        }
    }
}
