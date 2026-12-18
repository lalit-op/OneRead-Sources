package alldocumentreader.office.viewer.filereader.viewer.wps;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.utils.o;
import alldocumentreader.office.viewer.filereader.view.NaviLastPageView;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSViewerScrollHandleInter;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;
import androidx.fragment.app.i;
import java.io.File;
import lh.p;
import n.l;
import s.j;

/* JADX INFO: loaded from: classes.dex */
public final class g extends z0.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WPSViewerActivity f1483g;

    public static final class a implements j.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WPSViewerActivity f1484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f1485b;

        public a(WPSViewerActivity wPSViewerActivity, String str) {
            this.f1484a = wPSViewerActivity;
            this.f1485b = str;
        }

        @Override // s.j.b
        public final void a() {
            String strT = fd.b.t("B28jdAF4dA==", "DmDmObAO");
            WPSViewerActivity wPSViewerActivity = this.f1484a;
            kotlin.jvm.internal.f.f(wPSViewerActivity, strT);
            String strT2 = fd.b.t("DHJs", "FlyZv91U");
            String str = this.f1485b;
            kotlin.jvm.internal.f.f(str, strT2);
            try {
                wPSViewerActivity.startActivity(new Intent(fd.b.t("Bm4Mcl1pCi5Zbj5lPXQfYTl0Hm8eLmBJA1c=", "NKgh2nqr"), Uri.parse(str)));
            } catch (Throwable th2) {
                th2.printStackTrace();
                l.g(wPSViewerActivity, wPSViewerActivity.getString(R.string.pdf_reader1_open_link_failed));
            }
        }
    }

    public g(WPSViewerActivity wPSViewerActivity) {
        this.f1483g = wPSViewerActivity;
    }

    @Override // z0.c
    public final void d(int i10, Throwable th2) {
        WPSViewerActivity.u0(this.f1483g, i10, th2);
    }

    public final File e() {
        File file = new File(this.f1483g.getFilesDir() + fd.b.t("XXceczFlN3Av", "ex4THrpa"));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public final void f(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        WPSViewerActivity wPSViewerActivity = this.f1483g;
        if (wPSViewerActivity.isFinishing() || wPSViewerActivity.isDestroyed() || str == null) {
            return;
        }
        String strT = a0.b.t(str);
        int i10 = j.f15924o0;
        j jVarA = j.a.a(strT, new a(wPSViewerActivity, str));
        i supportFragmentManager = wPSViewerActivity.getSupportFragmentManager();
        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("HnUhcFhyEkZCYS1tNm5FTTtuFmcVcg==", "psmQ7fuP"));
        jVarA.y0(supportFragmentManager);
    }

    public final void g() {
        int i10 = WPSViewerActivity.O0;
        final WPSViewerActivity wPSViewerActivity = this.f1483g;
        if (e0.d.a.c(wPSViewerActivity.E) == 3 || wPSViewerActivity.G0) {
            return;
        }
        boolean z10 = !wPSViewerActivity.L;
        wPSViewerActivity.N = true;
        wPSViewerActivity.g0(z10);
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter = wPSViewerActivity.f1452j0;
        if (wPSViewerScrollHandleInter != null) {
            wPSViewerScrollHandleInter.setIsFullScreen(z10);
        }
        wPSViewerActivity.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: alldocumentreader.office.viewer.filereader.viewer.wps.c
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i11) {
                boolean zB;
                int i12 = WPSViewerActivity.O0;
                String strT = fd.b.t("EGgkc0Aw", "1LMGNuAC");
                WPSViewerActivity wPSViewerActivity2 = wPSViewerActivity;
                kotlin.jvm.internal.f.f(wPSViewerActivity2, strT);
                boolean z11 = false;
                if (wPSViewerActivity2.N) {
                    wPSViewerActivity2.N = false;
                    return;
                }
                if ((i11 & 4) == 0) {
                    k.a.d.a(wPSViewerActivity2);
                    zB = k.a.b(wPSViewerActivity2);
                } else {
                    k.a.d.a(wPSViewerActivity2);
                    zB = k.a.b(wPSViewerActivity2);
                    z11 = true;
                }
                o.p(wPSViewerActivity2, z11, zB);
                wPSViewerActivity2.e0(z11);
            }
        });
    }

    @Override // z0.c, androidx.appcompat.widget.wps.system.j
    public final int getSavedPageCount() {
        return this.f1483g.E0;
    }

    public final void h() {
        final WPSViewerActivity wPSViewerActivity = this.f1483g;
        if (!wPSViewerActivity.L0) {
            wPSViewerActivity.L0 = true;
            alldocumentreader.office.viewer.filereader.data.b.x.a(wPSViewerActivity).a();
        }
        s.d dVar = wPSViewerActivity.H;
        if (dVar != null) {
            dVar.u0();
        }
        wPSViewerActivity.H = null;
        wPSViewerActivity.f1207y = true;
        wPSViewerActivity.f1458p0 = true;
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter = wPSViewerActivity.f1452j0;
        if (wPSViewerScrollHandleInter != null) {
            View viewC = c();
            kotlin.jvm.internal.f.e(viewC, fd.b.t("QWkkdw==", "Ny7AzMCd"));
            wPSViewerScrollHandleInter.setListView(viewC);
        }
        wPSViewerActivity.B0();
        NaviLastPageView naviLastPageView = wPSViewerActivity.f1453k0;
        if (naviLastPageView != null) {
            naviLastPageView.setOnNavigate(new p<Integer, Boolean, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity$mayNavigatePage$1$1
                {
                    super(2);
                }

                @Override // lh.p
                public /* bridge */ /* synthetic */ eh.d invoke(Integer num, Boolean bool) {
                    invoke(num.intValue(), bool.booleanValue());
                    return eh.d.f10775a;
                }

                public final void invoke(int i10, boolean z10) {
                    if (!z10) {
                        WPSViewerActivity wPSViewerActivity2 = wPSViewerActivity;
                        int i11 = WPSViewerActivity.O0;
                        if (i10 <= 1) {
                            wPSViewerActivity2.V();
                            return;
                        }
                        wPSViewerActivity2.getClass();
                        f fVar = new f(wPSViewerActivity2, i10);
                        wPSViewerActivity2.K0 = fVar;
                        wPSViewerActivity2.A.post(fVar);
                        return;
                    }
                    WPSViewerActivity wPSViewerActivity3 = wPSViewerActivity;
                    int i12 = WPSViewerActivity.O0;
                    wPSViewerActivity3.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j10 = rb.a.f15849z;
                    if (jCurrentTimeMillis <= j10) {
                        jCurrentTimeMillis = 1 + j10;
                    }
                    rb.a.f15849z = jCurrentTimeMillis;
                    wPSViewerActivity3.B0 = jCurrentTimeMillis;
                    d dVar2 = new d(wPSViewerActivity3, i10);
                    wPSViewerActivity3.K0 = dVar2;
                    wPSViewerActivity3.A.post(dVar2);
                }
            });
            naviLastPageView.setCanShowNaviView(new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity$mayNavigatePage$1$2
                {
                    super(0);
                }

                @Override // lh.a
                public /* bridge */ /* synthetic */ eh.d invoke() {
                    invoke2();
                    return eh.d.f10775a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    WPSViewerActivity wPSViewerActivity2 = wPSViewerActivity;
                    wPSViewerActivity2.f1463x0 = true;
                    WPSViewerActivity.s0(wPSViewerActivity2);
                }
            });
            if (naviLastPageView.a(wPSViewerActivity.F)) {
                return;
            }
            wPSViewerActivity.V();
        }
    }

    public final void i(float f10) {
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter;
        z2.a aVar;
        float f11;
        Log.e(fd.b.t("CG8BbUgtd3o/bxVUbw==", "snvPAxam"), String.valueOf(f10));
        WPSViewerActivity wPSViewerActivity = this.f1483g;
        if (e0.d.a.c(wPSViewerActivity.E) == 3) {
            float f12 = (((f10 - 1) / 4.0f) * 2.0f) + 0.5f;
            if (f12 >= 1.0f) {
                f12 = (float) (((((double) f10) * 2.6d) - ((double) 1)) / ((double) 4.0f));
            }
            wPSViewerActivity.k0(f12);
            return;
        }
        boolean z10 = false;
        if (c() instanceof APageListView) {
            if (!(f10 % ((float) 1) == 0.0f)) {
                if (c().getWidth() < c().getHeight()) {
                    View viewC = c();
                    if (viewC == null) {
                        throw new NullPointerException(fd.b.t("HHUCbEVjO24+bwwgMWVIY1JzRiA3b21uCG53bkBsFCAGeR5lRWE0ZCJvEWQrLglwQ2NdbTNhOS4QaT5nUHRWdwJzQHMccy5lPS4aZTJuGy5DYVVlL2k+dElBCmFSZTRpAXQ4aQB3", "gZ5x0A1j"));
                    }
                    f11 = ((APageListView) viewC).f(1);
                } else {
                    View viewC2 = c();
                    if (viewC2 == null) {
                        throw new NullPointerException(fd.b.t("HHUCbEVjO24+bwwgMWVIY1JzRiA3b21uCW57bgBsXCAGeR5lRWE0ZCJvEWQrLglwQ2NdbTNhOS4RaTJnEHQedwJzQHMccy5lPS4aZTJuGy5DYVVlL2k+dEhBBmESZXxpAXQ4aQB3", "fVu0029M"));
                    }
                    f11 = ((APageListView) viewC2).t;
                }
                f10 = f10 >= f11 ? (((f10 - f11) / (10.0f - f11)) * 9.0f) + 1.0f : ((f10 - 0.5f) / 0.68f) + 0.5f;
            }
        }
        Log.e(fd.b.t("CG8BbUgtd3o/bxVUPC1FLTU=", "af2lEdlc"), String.valueOf(f10));
        int i10 = WPSViewerActivity.O0;
        wPSViewerActivity.A0();
        if (!wPSViewerActivity.G0 && !wPSViewerActivity.L && !wPSViewerActivity.H0 && (wPSViewerScrollHandleInter = wPSViewerActivity.f1452j0) != null) {
            APageListView aPageListView = wPSViewerScrollHandleInter.f1531a;
            if ((aPageListView == null || (aVar = aPageListView.f2801l) == null) ? false : aVar.f19655c) {
                View view = wPSViewerActivity.f1194j;
                if (view != null && view.getVisibility() == 8) {
                    WPSViewerScrollHandleInter wPSViewerScrollHandleInter2 = wPSViewerActivity.f1452j0;
                    if (wPSViewerScrollHandleInter2 != null && wPSViewerScrollHandleInter2.a()) {
                        z10 = true;
                    }
                    if (z10) {
                        wPSViewerActivity.H0 = true;
                        View view2 = wPSViewerActivity.f1194j;
                        ViewGroup viewGroup = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
                        if (viewGroup != null) {
                            alldocumentreader.office.viewer.filereader.viewer.common.b.b(viewGroup, o.c(wPSViewerActivity, wPSViewerActivity.getResources().getDimensionPixelSize(R.dimen.actionBarSize)), null, 12);
                            viewGroup.postDelayed(new defpackage.a(wPSViewerActivity, 7), 500L);
                        }
                    }
                }
            }
        }
        wPSViewerActivity.k0(f10);
    }
}
