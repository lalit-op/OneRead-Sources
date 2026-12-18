package alldocumentreader.office.viewer.filereader.viewer.wps.search;

import alldocumentreader.office.viewer.filereader.utils.debug.j;
import alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSViewerScrollHandleInter;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.wps.system.p;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.l;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: classes.dex */
public final class SearchHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WPSViewerActivity f1550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewGroup f1551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AppCompatImageView f1552c;
    public AppCompatEditText d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AppCompatImageView f1553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f1554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AppCompatImageView f1555g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AppCompatImageView f1556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ViewGroup f1557i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LottieAnimationView f1558j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AppCompatImageView f1559k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d f1560l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f1561m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Handler f1562n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final defpackage.b f1563o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final SearchHelper$lifecycleObserver$1 f1564p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public alldocumentreader.office.viewer.filereader.pages.list.c f1565q;

    /* JADX WARN: Type inference failed for: r3v3, types: [alldocumentreader.office.viewer.filereader.viewer.wps.search.SearchHelper$lifecycleObserver$1] */
    public SearchHelper(WPSViewerActivity wPSViewerActivity) {
        kotlin.jvm.internal.f.f(wPSViewerActivity, fd.b.t("F2MmaUFpJnk=", "DuvR7RdH"));
        this.f1550a = wPSViewerActivity;
        this.f1562n = new Handler(Looper.getMainLooper());
        this.f1563o = new defpackage.b(this, 12);
        this.f1564p = new androidx.lifecycle.e() { // from class: alldocumentreader.office.viewer.filereader.viewer.wps.search.SearchHelper$lifecycleObserver$1
            @l(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                SearchHelper searchHelper = this.f1566a;
                searchHelper.f1562n.removeCallbacksAndMessages(null);
                searchHelper.f1550a.getLifecycle().b(this);
            }

            @l(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
            }
        };
    }

    public static void a(SearchHelper searchHelper) {
        d dVar;
        kotlin.jvm.internal.f.f(searchHelper, fd.b.t("EGgkc0Aw", "1wTkYWpB"));
        final androidx.appcompat.widget.wps.system.i iVarF = searchHelper.f();
        if (iVarF == null || (dVar = searchHelper.f1560l) == null) {
            return;
        }
        g gVar = new g(searchHelper);
        fd.b.t("G0YHbmQ=", "3RgLNAca");
        fd.b.t("B2EhbAZhLms=", "pdCzAPhB");
        if (dVar.d) {
            return;
        }
        Log.d(dVar.f1573a, fd.b.t("AWUPcgZoGGEzaw9hIWQ=", "Hq0FQ3GM"));
        dVar.a(gVar, new lh.a<Boolean>() { // from class: alldocumentreader.office.viewer.filereader.viewer.wps.search.OfficeSearchTask$searchBackward$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // lh.a
            public final Boolean invoke() {
                return Boolean.valueOf(iVarF.d());
            }
        });
    }

    public static void b(SearchHelper searchHelper) {
        d dVar;
        kotlin.jvm.internal.f.f(searchHelper, fd.b.t("BmgHc0Ew", "H1ST7sMs"));
        final androidx.appcompat.widget.wps.system.i iVarF = searchHelper.f();
        if (iVarF == null || (dVar = searchHelper.f1560l) == null) {
            return;
        }
        h hVar = new h(searchHelper);
        fd.b.t("G0YHbmQ=", "tZK7CSHU");
        fd.b.t("L2EbbC9hJ2s=", "fqLwMDEc");
        if (dVar.d) {
            return;
        }
        Log.d(dVar.f1573a, fd.b.t("SmUichloDm9CdytyZA==", "uZ9CzHJe"));
        dVar.a(hVar, new lh.a<Boolean>() { // from class: alldocumentreader.office.viewer.filereader.viewer.wps.search.OfficeSearchTask$searchForward$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // lh.a
            public final Boolean invoke() {
                return Boolean.valueOf(iVarF.f());
            }
        });
    }

    public static final void c(SearchHelper searchHelper, int i10) {
        ViewGroup viewGroup = searchHelper.f1557i;
        int i11 = 1;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            long jAbs = Math.abs(System.currentTimeMillis() - searchHelper.f1561m);
            j.a aVar = j.f998e;
            WPSViewerActivity wPSViewerActivity = searchHelper.f1550a;
            aVar.a(wPSViewerActivity);
            if (jAbs < 500) {
                alldocumentreader.office.viewer.filereader.pages.list.c cVar = new alldocumentreader.office.viewer.filereader.pages.list.c(i10, i11, searchHelper);
                searchHelper.f1565q = cVar;
                Handler handler = searchHelper.f1562n;
                aVar.a(wPSViewerActivity);
                handler.postDelayed(cVar, 500 - jAbs);
                return;
            }
        }
        searchHelper.i(i10);
    }

    public final void d() {
        d dVar = this.f1560l;
        if (dVar != null) {
            androidx.appcompat.widget.wps.system.i iVarF = f();
            Log.d(dVar.f1573a, fd.b.t("B2EjYwFsbXNVYT9jaA==", "DYZRLrkV"));
            dVar.f1579h = true;
            if (iVarF != null) {
                iVarF.b();
            }
        }
    }

    public final void e(boolean z10) {
        Handler handler = this.f1562n;
        handler.removeCallbacks(this.f1563o);
        ViewGroup viewGroup = this.f1557i;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            long jAbs = Math.abs(System.currentTimeMillis() - this.f1561m);
            if (!z10) {
                j.a aVar = j.f998e;
                WPSViewerActivity wPSViewerActivity = this.f1550a;
                aVar.a(wPSViewerActivity);
                if (jAbs < 500) {
                    defpackage.a aVar2 = new defpackage.a(this, 10);
                    aVar.a(wPSViewerActivity);
                    handler.postDelayed(aVar2, 500 - jAbs);
                    return;
                }
            }
            h();
        }
    }

    public final androidx.appcompat.widget.wps.system.i f() {
        p pVar;
        try {
            alldocumentreader.office.viewer.filereader.viewer.wps.g gVar = this.f1550a.f1457o0;
            if (gVar == null || (pVar = gVar.f19625a) == null) {
                return null;
            }
            return pVar.j();
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    public final void g(boolean z10) {
        View view = this.f1554f;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
        }
        AppCompatImageView appCompatImageView = this.f1555g;
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(z10 ? 0 : 8);
        }
        AppCompatImageView appCompatImageView2 = this.f1556h;
        if (appCompatImageView2 == null) {
            return;
        }
        appCompatImageView2.setVisibility(z10 ? 0 : 8);
    }

    public final void h() {
        ViewGroup viewGroup = this.f1557i;
        boolean z10 = false;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            z10 = true;
        }
        if (z10) {
            ViewGroup viewGroup2 = this.f1557i;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            AppCompatImageView appCompatImageView = this.f1555g;
            if (appCompatImageView != null) {
                appCompatImageView.setEnabled(true);
            }
            AppCompatImageView appCompatImageView2 = this.f1556h;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setEnabled(true);
            }
            AppCompatEditText appCompatEditText = this.d;
            if (appCompatEditText != null) {
                appCompatEditText.setEnabled(true);
            }
            AppCompatImageView appCompatImageView3 = this.f1553e;
            if (appCompatImageView3 != null) {
                appCompatImageView3.setEnabled(true);
            }
            WPSViewerActivity wPSViewerActivity = this.f1550a;
            ViewGroup viewGroup3 = wPSViewerActivity.f1454l0;
            if (viewGroup3 != null) {
                viewGroup3.setEnabled(true);
            }
            WPSViewerScrollHandleInter wPSViewerScrollHandleInter = wPSViewerActivity.f1452j0;
            if (wPSViewerScrollHandleInter == null) {
                return;
            }
            wPSViewerScrollHandleInter.setEnableTouch(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001c  */
    public final void i(int i10) {
        String string;
        boolean z10;
        WPSViewerActivity wPSViewerActivity = this.f1550a;
        try {
            string = wPSViewerActivity.getString(i10);
        } catch (Throwable unused) {
            string = null;
        }
        if (string != null) {
            ViewGroup viewGroup = this.f1551b;
            if (viewGroup != null) {
                z10 = viewGroup.getVisibility() == 0;
            }
            if (z10) {
                wPSViewerActivity.getClass();
                fd.b.t("BmUWdA==", "Qi30csVc");
                wPSViewerActivity.U();
                Handler handler = wPSViewerActivity.A;
                a.h hVar = wPSViewerActivity.f1190e0;
                handler.removeCallbacks(hVar);
                AppCompatImageView appCompatImageView = wPSViewerActivity.f1202r;
                if (appCompatImageView != null) {
                    appCompatImageView.setVisibility(8);
                }
                AppCompatTextView appCompatTextView = wPSViewerActivity.f1203s;
                if (appCompatTextView != null) {
                    appCompatTextView.setText(string);
                }
                View view = wPSViewerActivity.f1201q;
                if (view != null) {
                    view.setVisibility(0);
                }
                handler.postDelayed(hVar, 1500L);
            }
        }
    }
}
