package a;

import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.pages.FileSearchActivity;
import alldocumentreader.office.viewer.filereader.view.FakeLoadingProgressBar;
import alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.e0;
import alldocumentreader.office.viewer.filereader.viewer.pdf.scroll.ZjScrollHandle2;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSScrollHandle;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSScrollHandle2;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.ContentLoadingProgressBar;
import com.my.target.d0;
import com.my.target.n9;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16b;

    public /* synthetic */ h(Object obj, int i10) {
        this.f15a = i10;
        this.f16b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f15a;
        int i11 = 4;
        Object obj = this.f16b;
        switch (i10) {
            case 0:
                MainActivity mainActivity = (MainActivity) obj;
                MainActivity.a aVar = MainActivity.L;
                kotlin.jvm.internal.f.f(mainActivity, fd.b.t("BmgHc0Ew", "QaK0XpY6"));
                mainActivity.Z(mainActivity.f313v, true);
                break;
            case 1:
                alldocumentreader.office.viewer.filereader.main.home.d dVar = (alldocumentreader.office.viewer.filereader.main.home.d) obj;
                int i12 = alldocumentreader.office.viewer.filereader.main.home.d.q0;
                kotlin.jvm.internal.f.f(dVar, fd.b.t("OWhRc2ww", "TsM8HnwF"));
                dVar.u0();
                break;
            case 2:
                h.m mVar = (h.m) obj;
                int i13 = h.m.L;
                kotlin.jvm.internal.f.f(mVar, fd.b.t("EGgkc0Aw", "oiWVuxsw"));
                AppCompatTextView appCompatTextView = mVar.f11702v;
                if (appCompatTextView != null) {
                    appCompatTextView.setVisibility(0);
                }
                AppCompatEditText appCompatEditText = mVar.t;
                if (appCompatEditText != null) {
                    appCompatEditText.setText((CharSequence) null);
                }
                AppCompatEditText appCompatEditText2 = mVar.t;
                if (appCompatEditText2 != null) {
                    appCompatEditText2.setVisibility(8);
                }
                mVar.m();
                break;
            case 3:
                FileSearchActivity fileSearchActivity = (FileSearchActivity) obj;
                FileSearchActivity.a aVar2 = FileSearchActivity.f563w;
                kotlin.jvm.internal.f.f(fileSearchActivity, fd.b.t("EGgkc0Aw", "1rb4YpQg"));
                EditText editText = fileSearchActivity.f564m;
                if (editText != null) {
                    try {
                        editText.post(new alldocumentreader.office.viewer.filereader.main.a(i11, editText, fileSearchActivity));
                    } catch (Exception e4) {
                        e4.printStackTrace();
                        return;
                    }
                    break;
                }
                break;
            case 4:
                FakeLoadingProgressBar this$0 = (FakeLoadingProgressBar) obj;
                int i14 = FakeLoadingProgressBar.f1076f;
                kotlin.jvm.internal.f.f(this$0, "this$0");
                this$0.a();
                break;
            case 5:
                BaseViewerActivity baseViewerActivity = (BaseViewerActivity) obj;
                String str = BaseViewerActivity.f1185g0;
                kotlin.jvm.internal.f.f(baseViewerActivity, fd.b.t("EGgkc0Aw", "bQcMivGN"));
                View view = baseViewerActivity.f1201q;
                if (view != null) {
                    view.setVisibility(8);
                    break;
                }
                break;
            case 6:
                ((e0) obj).A0.l0();
                break;
            case 7:
                ((ZjScrollHandle2) obj).f();
                break;
            case 8:
                WPSScrollHandle wPSScrollHandle = (WPSScrollHandle) obj;
                if (wPSScrollHandle.t && wPSScrollHandle.getVisibility() != 8) {
                    wPSScrollHandle.setVisibility(4);
                    break;
                }
                break;
            case 9:
                WPSScrollHandle2 wPSScrollHandle2 = (WPSScrollHandle2) obj;
                wPSScrollHandle2.setScroll(wPSScrollHandle2.f1525q);
                if (!wPSScrollHandle2.f1514f.a()) {
                    wPSScrollHandle2.b();
                } else {
                    wPSScrollHandle2.setVisibility(4);
                }
                break;
            case 10:
                alldocumentreader.office.viewer.filereader.viewer.wps.search.d dVar2 = (alldocumentreader.office.viewer.filereader.viewer.wps.search.d) obj;
                kotlin.jvm.internal.f.f(dVar2, fd.b.t("BmgHc0Ew", "ZIcWWCD0"));
                Log.d(dVar2.f1573a, fd.b.t("FG8mID10VnJEIDloPHdlaTdlIA==", "kRxAN7ct") + System.currentTimeMillis());
                dVar2.f1582k.set(System.currentTimeMillis());
                break;
            case 11:
                ContentLoadingProgressBar contentLoadingProgressBar = (ContentLoadingProgressBar) obj;
                int i15 = ContentLoadingProgressBar.f3568c;
                contentLoadingProgressBar.getClass();
                System.currentTimeMillis();
                contentLoadingProgressBar.setVisibility(0);
                break;
            case 12:
                ((d0) obj).c();
                break;
            default:
                ((n9) obj).c();
                break;
        }
    }
}
