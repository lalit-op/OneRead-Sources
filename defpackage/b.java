package defpackage;

import a.i;
import a5.r;
import alldocumentreader.office.viewer.filereader.view.FakeLoadingProgressBar;
import alldocumentreader.office.viewer.filereader.view.NaviLastPageView;
import alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PdfEditActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.e0;
import alldocumentreader.office.viewer.filereader.viewer.pdf.i0;
import alldocumentreader.office.viewer.filereader.viewer.pdf.scroll.ZjScrollHandle;
import alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSScrollHandle2;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSViewerScrollHandleInter;
import alldocumentreader.office.viewer.filereader.viewer.wps.search.SearchHelper;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.ContentLoadingProgressBar;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.exoplayer2.drm.DefaultDrmSession;
import com.my.target.d8;
import com.my.target.l2;
import com.my.target.n9;
import com.my.target.w7;
import com.my.target.z6;
import h.l;
import h.m;
import java.util.Iterator;
import kotlin.jvm.internal.f;
import w.a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4512b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f4511a = i10;
        this.f4512b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = 0;
        switch (this.f4511a) {
            case 0:
                Activity activity = (Activity) this.f4512b;
                f.f(activity, "$activity");
                if (c.f4810f) {
                    return;
                }
                c.f4810f = true;
                c cVar = c.f4806a;
                Iterator<c.a> it = c.f4807b.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().a(activity);
                    } catch (Throwable unused) {
                    }
                }
                return;
            case 1:
                m mVar = (m) this.f4512b;
                int i11 = m.L;
                f.f(mVar, fd.b.t("BmgHc0Ew", "QUqrSkTl"));
                AppCompatEditText appCompatEditText = mVar.t;
                if (appCompatEditText != null) {
                    appCompatEditText.postDelayed(new l(appCompatEditText, mVar.f11692k, i10), 120L);
                    return;
                }
                return;
            case 2:
                FakeLoadingProgressBar this$0 = (FakeLoadingProgressBar) this.f4512b;
                int i12 = FakeLoadingProgressBar.f1076f;
                f.f(this$0, "this$0");
                this$0.a();
                return;
            case 3:
                NaviLastPageView naviLastPageView = (NaviLastPageView) this.f4512b;
                int i13 = NaviLastPageView.f1107p;
                f.f(naviLastPageView, fd.b.t("EGgkc0Aw", "Adz1fJMi"));
                naviLastPageView.setVisibility(0);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(naviLastPageView, fd.b.t("BnIPbhZsO3Q5bxZY", "b5zH7cw9"), naviLastPageView.d ? 0 - naviLastPageView.getWidth() : naviLastPageView.getWidth(), 0.0f);
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat.start();
                return;
            case 4:
                BaseViewerActivity baseViewerActivity = (BaseViewerActivity) this.f4512b;
                String str = BaseViewerActivity.f1185g0;
                f.f(baseViewerActivity, fd.b.t("B2glc3Yw", "wFsLRiqK"));
                AppCompatTextView appCompatTextView = baseViewerActivity.f1198n;
                if (appCompatTextView == null) {
                    return;
                }
                appCompatTextView.setVisibility(8);
                return;
            case 5:
                ((e0) this.f4512b).A0.F0();
                return;
            case 6:
                i0 i0Var = (i0) this.f4512b;
                i0Var.getClass();
                fd.b.f11340n = false;
                PdfEditActivity pdfEditActivity = i0Var.f1382a;
                a aVar = pdfEditActivity.Y0;
                if (aVar == null || !aVar.isShowing()) {
                    return;
                }
                pdfEditActivity.Y0.cancel();
                return;
            case 7:
                ((ZjScrollHandle) this.f4512b).f();
                return;
            case 8:
                WPSViewerActivity wPSViewerActivity = (WPSViewerActivity) this.f4512b;
                int i14 = WPSViewerActivity.O0;
                f.f(wPSViewerActivity, fd.b.t("EGgkc0Aw", "MTQRYnRv"));
                wPSViewerActivity.A0();
                return;
            case 9:
                y.a aVar2 = (y.a) this.f4512b;
                f.f(aVar2, fd.b.t("Pmgvc3Mw", "oGJFWHeX"));
                if (aVar2.f18824h) {
                    aVar2.f18824h = false;
                    aVar2.f18818a.c();
                    return;
                }
                return;
            case 10:
                WPSScrollHandle2 wPSScrollHandle2 = (WPSScrollHandle2) this.f4512b;
                int i15 = WPSScrollHandle2.f1509y;
                wPSScrollHandle2.setVisibility(4);
                return;
            case 11:
                WPSViewerScrollHandleInter.m0setSwipeVertical$lambda2((WPSViewerScrollHandleInter) this.f4512b);
                return;
            case 12:
                SearchHelper searchHelper = (SearchHelper) this.f4512b;
                f.f(searchHelper, fd.b.t("Q2g/c0Ew", "UO7VetY9"));
                ViewGroup viewGroup = searchHelper.f1557i;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                    LottieAnimationView lottieAnimationView = searchHelper.f1558j;
                    if (lottieAnimationView != null) {
                        lottieAnimationView.setAnimation(fd.b.t("AWUPcgZoBXAibx9yNnMbLllzXW4=", "Rh7Y65dF"));
                        lottieAnimationView.setRepeatCount(-1);
                        lottieAnimationView.f();
                    }
                    AppCompatImageView appCompatImageView = searchHelper.f1555g;
                    if (appCompatImageView != null) {
                        appCompatImageView.setEnabled(false);
                    }
                    AppCompatImageView appCompatImageView2 = searchHelper.f1556h;
                    if (appCompatImageView2 != null) {
                        appCompatImageView2.setEnabled(false);
                    }
                    AppCompatEditText appCompatEditText2 = searchHelper.d;
                    if (appCompatEditText2 != null) {
                        appCompatEditText2.setEnabled(false);
                    }
                    AppCompatImageView appCompatImageView3 = searchHelper.f1553e;
                    if (appCompatImageView3 != null) {
                        appCompatImageView3.setEnabled(false);
                    }
                    WPSViewerActivity wPSViewerActivity2 = searchHelper.f1550a;
                    ViewGroup viewGroup2 = wPSViewerActivity2.f1454l0;
                    if (viewGroup2 != null) {
                        viewGroup2.setEnabled(false);
                    }
                    WPSViewerScrollHandleInter wPSViewerScrollHandleInter = wPSViewerActivity2.f1452j0;
                    if (wPSViewerScrollHandleInter != null) {
                        wPSViewerScrollHandleInter.setEnableTouch(false);
                    }
                    searchHelper.f1561m = System.currentTimeMillis();
                }
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("AnILdgxldw==", "PjS9pp5Y"), fd.b.t("BGkLdzpzP2EiYxBsPGEMX0BoXXc=", "bCHaMg0g"));
                return;
            case 13:
                ContentLoadingProgressBar contentLoadingProgressBar = (ContentLoadingProgressBar) this.f4512b;
                int i16 = ContentLoadingProgressBar.f3568c;
                contentLoadingProgressBar.setVisibility(8);
                return;
            case 14:
                a5.m mVar2 = (a5.m) this.f4512b;
                synchronized (mVar2) {
                    mVar2.f134e = false;
                    mVar2.f136g.b();
                    break;
                }
                return;
            case 15:
                ((r) this.f4512b).getClass();
                throw null;
            case 16:
            default:
                ((w7) this.f4512b).b();
                return;
            case 17:
                View this_showInputOnReady = (View) this.f4512b;
                f.f(this_showInputOnReady, "$this_showInputOnReady");
                try {
                    Object systemService = this_showInputOnReady.getContext().getSystemService("input_method");
                    InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                    if (inputMethodManager != null) {
                        this_showInputOnReady.setFocusable(true);
                        this_showInputOnReady.requestFocus();
                        inputMethodManager.showSoftInput(this_showInputOnReady, 0, null);
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 18:
                ((DefaultDrmSession) this.f4512b).c(null);
                return;
            case 19:
                z6.a((Context) this.f4512b).b(d8.f9005a);
                return;
            case 20:
                ((l2) this.f4512b).a();
                return;
            case 21:
                ((n9) this.f4512b).b();
                return;
        }
    }
}
