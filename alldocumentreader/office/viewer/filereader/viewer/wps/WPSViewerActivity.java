package alldocumentreader.office.viewer.filereader.viewer.wps;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.data.DbHelper;
import alldocumentreader.office.viewer.filereader.utils.o;
import alldocumentreader.office.viewer.filereader.view.GoToPageView;
import alldocumentreader.office.viewer.filereader.view.GuideLayout;
import alldocumentreader.office.viewer.filereader.view.LoadingView;
import alldocumentreader.office.viewer.filereader.view.NaviLastPageView;
import alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity;
import alldocumentreader.office.viewer.filereader.viewer.data.ViewFileType;
import alldocumentreader.office.viewer.filereader.viewer.data.ViewType;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSScrollHandle2;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSViewerScrollHandleInter;
import alldocumentreader.office.viewer.filereader.viewer.wps.search.SearchHelper;
import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.b.DBDataRepo;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import androidx.appcompat.widget.wps.ss.control.ExcelView;
import androidx.appcompat.widget.wps.ss.sheetbar.SheetBar;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;
import androidx.appcompat.widget.wps.system.p;
import com.airbnb.lottie.LottieAnimationView;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.f;
import kotlin.text.j;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.internal.i;
import kotlinx.coroutines.t0;
import lh.l;

/* JADX INFO: loaded from: classes.dex */
public final class WPSViewerActivity extends BaseViewerActivity {
    public static final /* synthetic */ int O0 = 0;
    public long A0;
    public long B0;
    public boolean C0;
    public final DbHelper D0;
    public int E0;
    public SearchHelper F0;
    public boolean G0;
    public boolean H0;
    public final alldocumentreader.office.viewer.filereader.viewer.wps.a I0;
    public GoToPageView J0;
    public Runnable K0;
    public boolean L0;
    public boolean M0;
    public c N0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public View f1451i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public WPSViewerScrollHandleInter f1452j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public NaviLastPageView f1453k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public ViewGroup f1454l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public AppCompatTextView f1455m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public AppCompatTextView f1456n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public g f1457o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f1458p0;
    public int q0;
    public WPSViewerActivity$startTimer$1 r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public long f1459s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public GuideLayout f1460t0;
    public Bundle u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f1461v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f1462w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f1463x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f1464y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final String f1465z0;

    public static final class a implements u.d {
        public a() {
        }

        @Override // u.d
        public final void a() {
            WPSViewerActivity wPSViewerActivity = WPSViewerActivity.this;
            if (wPSViewerActivity.f1452j0 != null) {
                WPSViewerActivity.t0(wPSViewerActivity);
            }
        }
    }

    public static final class b implements u.c {
        public b() {
        }

        @Override // u.c
        public final void a(float f10) {
            WPSViewerScrollHandleInter wPSViewerScrollHandleInter;
            ViewGroup viewGroup;
            Runnable bVar;
            z2.a aVar;
            WPSViewerActivity wPSViewerActivity = WPSViewerActivity.this;
            if (wPSViewerActivity.G0 || wPSViewerActivity.L || wPSViewerActivity.H0 || (wPSViewerScrollHandleInter = wPSViewerActivity.f1452j0) == null) {
                return;
            }
            APageListView aPageListView = wPSViewerScrollHandleInter.f1531a;
            boolean z10 = false;
            if ((aPageListView == null || (aVar = aPageListView.f2801l) == null) ? false : aVar.f19655c) {
                int i10 = 1;
                if (f10 > 0.0f) {
                    View view = wPSViewerActivity.f1194j;
                    if (view != null && view.getVisibility() == 0) {
                        z10 = true;
                    }
                    if (!z10) {
                        return;
                    }
                    wPSViewerActivity.H0 = true;
                    View view2 = wPSViewerActivity.f1194j;
                    viewGroup = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
                    if (viewGroup == null) {
                        return;
                    }
                    alldocumentreader.office.viewer.filereader.viewer.common.b.a(viewGroup, o.c(wPSViewerActivity, wPSViewerActivity.getResources().getDimensionPixelSize(R.dimen.actionBarSize)), null, 12);
                    bVar = new alldocumentreader.office.viewer.filereader.viewer.wps.a(wPSViewerActivity, i10);
                } else {
                    if (f10 >= 0.0f) {
                        return;
                    }
                    View view3 = wPSViewerActivity.f1194j;
                    if (view3 != null && view3.getVisibility() == 8) {
                        z10 = true;
                    }
                    if (!z10) {
                        return;
                    }
                    wPSViewerActivity.H0 = true;
                    View view4 = wPSViewerActivity.f1194j;
                    viewGroup = view4 instanceof ViewGroup ? (ViewGroup) view4 : null;
                    if (viewGroup == null) {
                        return;
                    }
                    alldocumentreader.office.viewer.filereader.viewer.common.b.b(viewGroup, o.c(wPSViewerActivity, wPSViewerActivity.getResources().getDimensionPixelSize(R.dimen.actionBarSize)), null, 12);
                    bVar = new alldocumentreader.office.viewer.filereader.viewer.wps.b(wPSViewerActivity, i10);
                }
                viewGroup.postDelayed(bVar, 500L);
            }
        }
    }

    public static final class c extends u6.b {
        public c() {
        }

        @Override // u6.b, u6.a
        public final void b() {
            WPSViewerActivity wPSViewerActivity = WPSViewerActivity.this;
            wPSViewerActivity.f1462w0 = true;
            WPSViewerActivity.s0(wPSViewerActivity);
            wPSViewerActivity.f1461v0 = false;
            wPSViewerActivity.v0();
        }

        @Override // u6.b, u6.a
        public final void e(boolean z10) {
            if (z10) {
                return;
            }
            WPSViewerActivity wPSViewerActivity = WPSViewerActivity.this;
            wPSViewerActivity.f1461v0 = false;
            WPSViewerActivity.s0(wPSViewerActivity);
            wPSViewerActivity.v0();
        }
    }

    public static final class d implements GuideLayout.a {
        public d() {
        }

        @Override // alldocumentreader.office.viewer.filereader.view.GuideLayout.a
        public final void a(GuideLayout guideLayout) {
            kotlin.jvm.internal.f.f(guideLayout, fd.b.t("A3UkZAFMLHlfdXQ=", "ZzkONx3D"));
            WPSViewerActivity wPSViewerActivity = WPSViewerActivity.this;
            wPSViewerActivity.f1464y0 = 2;
            wPSViewerActivity.v0();
        }
    }

    public WPSViewerActivity() {
        new LinkedHashMap();
        fd.b.t("FGkCZTVhLmg=", "nKXcSY7D");
        this.f1465z0 = fd.b.t("FGkCZTByaQ==", "JZavPGk4");
        this.D0 = new DbHelper(this);
        this.I0 = new alldocumentreader.office.viewer.filereader.viewer.wps.a(this, 0);
    }

    public static final void s0(WPSViewerActivity wPSViewerActivity) {
        NaviLastPageView naviLastPageView;
        if (wPSViewerActivity.f1463x0) {
            boolean z10 = wPSViewerActivity.f1461v0;
            Handler handler = wPSViewerActivity.A;
            if (!z10) {
                naviLastPageView = wPSViewerActivity.f1453k0;
                if (naviLastPageView == null) {
                    return;
                }
            } else if (!wPSViewerActivity.f1462w0 || (naviLastPageView = wPSViewerActivity.f1453k0) == null) {
                return;
            }
            naviLastPageView.e(wPSViewerActivity.F, wPSViewerActivity.E, handler);
        }
    }

    public static final void t0(WPSViewerActivity wPSViewerActivity) {
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter = wPSViewerActivity.f1452j0;
        if (wPSViewerScrollHandleInter != null) {
            String strValueOf = String.valueOf(wPSViewerScrollHandleInter.getCurrentPageNum());
            String strValueOf2 = String.valueOf(wPSViewerScrollHandleInter.getPageCount());
            wPSViewerActivity.A0();
            AppCompatTextView appCompatTextView = wPSViewerActivity.f1455m0;
            if (appCompatTextView != null) {
                appCompatTextView.setText(strValueOf);
            }
            AppCompatTextView appCompatTextView2 = wPSViewerActivity.f1456n0;
            if (appCompatTextView2 == null) {
                return;
            }
            appCompatTextView2.setText(strValueOf2);
        }
    }

    public static final void u0(WPSViewerActivity wPSViewerActivity, int i10, Throwable th2) {
        wPSViewerActivity.getClass();
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        fd.b.L(wPSViewerActivity, i.f13595a, new WPSViewerActivity$whenOpenError$1(wPSViewerActivity, i10, th2, null), 2);
    }

    public final void A0() {
        if (this.O == ViewFileType.EXCEL) {
            ViewGroup viewGroup = this.f1454l0;
            if (viewGroup == null) {
                return;
            }
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = this.f1454l0;
        if (viewGroup2 != null) {
            WPSViewerScrollHandleInter wPSViewerScrollHandleInter = this.f1452j0;
            viewGroup2.setVisibility((wPSViewerScrollHandleInter != null && wPSViewerScrollHandleInter.a()) ^ true ? 0 : 8);
        }
        Handler handler = this.A;
        alldocumentreader.office.viewer.filereader.viewer.wps.a aVar = this.I0;
        handler.removeCallbacks(aVar);
        if (this.L) {
            handler.postDelayed(aVar, 2000L);
        }
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity$startTimer$1, android.os.CountDownTimer] */
    public final void B0() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = j10 + 1;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        this.f1459s0 = jCurrentTimeMillis;
        try {
            WPSViewerActivity$startTimer$1 wPSViewerActivity$startTimer$1 = this.r0;
            if (wPSViewerActivity$startTimer$1 != null) {
                wPSViewerActivity$startTimer$1.cancel();
            }
            long j11 = 5;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            long j12 = rb.a.f15849z;
            if (jCurrentTimeMillis2 <= j12) {
                jCurrentTimeMillis2 = j12 + 1;
            }
            rb.a.f15849z = jCurrentTimeMillis2;
            final long j13 = j11 * jCurrentTimeMillis2;
            ?? r3 = new CountDownTimer(j13) { // from class: alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity$startTimer$1
                @Override // android.os.CountDownTimer
                public final void onFinish() {
                }

                @Override // android.os.CountDownTimer
                public final void onTick(long j14) {
                    kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
                    t0 t0Var = i.f13595a;
                    WPSViewerActivity wPSViewerActivity = this.f1470a;
                    fd.b.L(wPSViewerActivity, t0Var, new WPSViewerActivity$startTimer$1$onTick$1(wPSViewerActivity, null), 2);
                }
            };
            this.r0 = r3;
            r3.start();
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("E3Ysc3Q=", "WeJDfbXv"), th2);
        }
    }

    public final void C0() {
        a0.a.v(fd.b.t("F3QicDBpIGVy", "KBR6jeGp"));
        try {
            WPSViewerActivity$startTimer$1 wPSViewerActivity$startTimer$1 = this.r0;
            if (wPSViewerActivity$startTimer$1 != null) {
                wPSViewerActivity$startTimer$1.cancel();
            }
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("BWEAdHQ=", "HRrsFGtJ"), th2);
        }
    }

    public final boolean D0(int i10) {
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter;
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter2;
        GuideLayout guideLayout;
        GuideLayout guideLayout2 = this.f1460t0;
        if ((guideLayout2 != null && guideLayout2.f1095m) && (wPSViewerScrollHandleInter2 = this.f1452j0) != null && wPSViewerScrollHandleInter2.a() && (guideLayout = this.f1460t0) != null) {
            guideLayout.b();
        }
        if (i10 != 0 && !this.M0 && (wPSViewerScrollHandleInter = this.f1452j0) != null && !wPSViewerScrollHandleInter.a()) {
            ViewGroup viewGroup = this.f1454l0;
            if (viewGroup != null) {
                kotlin.jvm.internal.f.c(this.f1452j0);
                GuideLayout guideLayoutF = a0.a.F(this, viewGroup, new d());
                this.f1460t0 = guideLayoutF;
                return guideLayoutF != null;
            }
            this.M0 = true;
        }
        return false;
    }

    @Override // f8.a
    public final int I() {
        return R.layout.activity_wps_viewer;
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity, f8.a
    public final void J() {
        this.F0 = new SearchHelper(this);
        super.J();
        if (this.F.length() > 0) {
            this.E0 = this.D0.b(this.F);
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0280  */
    /* JADX WARN: Code duplicated, block: B:93:0x024b  */
    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity, f8.a
    public final void K() {
        Uri uri;
        String path;
        boolean z10;
        String strSubstring;
        char c4;
        char c10;
        final SearchHelper searchHelper = this.F0;
        int i10 = 21;
        int i11 = 18;
        if (searchHelper != null) {
            WPSViewerActivity wPSViewerActivity = searchHelper.f1550a;
            searchHelper.f1551b = (ViewGroup) wPSViewerActivity.findViewById(R.id.toolbar_search);
            searchHelper.f1552c = (AppCompatImageView) wPSViewerActivity.findViewById(R.id.cancelSearchIv);
            searchHelper.d = (AppCompatEditText) wPSViewerActivity.findViewById(R.id.searchEt);
            searchHelper.f1553e = (AppCompatImageView) wPSViewerActivity.findViewById(R.id.searchClearIv);
            searchHelper.f1554f = wPSViewerActivity.findViewById(R.id.searchLineView);
            searchHelper.f1555g = (AppCompatImageView) wPSViewerActivity.findViewById(R.id.searchBackIv);
            searchHelper.f1556h = (AppCompatImageView) wPSViewerActivity.findViewById(R.id.searchForwardIv);
            searchHelper.f1557i = (ViewGroup) wPSViewerActivity.findViewById(R.id.searchLoadingLayout);
            searchHelper.f1558j = (LottieAnimationView) wPSViewerActivity.findViewById(R.id.searchLoadingView);
            searchHelper.f1559k = (AppCompatImageView) wPSViewerActivity.findViewById(R.id.searchLoadingCloseIv);
            searchHelper.g(false);
            AppCompatImageView appCompatImageView = searchHelper.f1552c;
            int i12 = 19;
            if (appCompatImageView != null) {
                appCompatImageView.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.d(searchHelper, i12));
            }
            final AppCompatEditText appCompatEditText = searchHelper.d;
            if (appCompatEditText != null) {
                appCompatEditText.addTextChangedListener(new alldocumentreader.office.viewer.filereader.viewer.wps.search.i(searchHelper));
                appCompatEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: alldocumentreader.office.viewer.filereader.viewer.wps.search.e
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView, int i13, KeyEvent keyEvent) {
                        final androidx.appcompat.widget.wps.system.i iVarF;
                        String strT = fd.b.t("BmgHc0Ew", "o9o0Y6q3");
                        SearchHelper searchHelper2 = searchHelper;
                        kotlin.jvm.internal.f.f(searchHelper2, strT);
                        String strT2 = fd.b.t("VnQGaRZfO3AgbHk=", "REPCa7SX");
                        AppCompatEditText appCompatEditText2 = appCompatEditText;
                        kotlin.jvm.internal.f.f(appCompatEditText2, strT2);
                        if (3 != i13 || (iVarF = searchHelper2.f()) == null) {
                            return false;
                        }
                        androidx.appcompat.widget.wps.system.i iVarF2 = searchHelper2.f();
                        if (iVarF2 != null) {
                            iVarF2.a();
                        }
                        final String string = j.p0(String.valueOf(appCompatEditText2.getText())).toString();
                        if (TextUtils.isEmpty(string)) {
                            searchHelper2.i(R.string.no_results_found);
                            return false;
                        }
                        d dVar = searchHelper2.f1560l;
                        if (dVar != null) {
                            f fVar = new f(searchHelper2);
                            fd.b.t("G0YHbmQ=", "oJ0i1WLU");
                            kotlin.jvm.internal.f.f(string, fd.b.t("EW8AdABudA==", "kNDNTHd5"));
                            fd.b.t("B2EhbAZhLms=", "DzkBfYGY");
                            if (!dVar.d) {
                                Log.d(dVar.f1573a, fd.b.t("AWUPcgZoGW8+dB1udA==", "FiStPE4j"));
                                dVar.a(fVar, new lh.a<Boolean>() { // from class: alldocumentreader.office.viewer.filereader.viewer.wps.search.OfficeSearchTask$searchContent$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Can't rename method to resolve collision */
                                    @Override // lh.a
                                    public final Boolean invoke() {
                                        return Boolean.valueOf(iVarF.c(string));
                                    }
                                });
                            }
                        }
                        Handler handler = searchHelper2.f1562n;
                        alldocumentreader.office.viewer.filereader.utils.debug.j.f998e.a(searchHelper2.f1550a);
                        handler.postDelayed(searchHelper2.f1563o, 200L);
                        return false;
                    }
                });
            }
            AppCompatImageView appCompatImageView2 = searchHelper.f1553e;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.f(searchHelper, i11));
            }
            AppCompatImageView appCompatImageView3 = searchHelper.f1555g;
            if (appCompatImageView3 != null) {
                appCompatImageView3.setOnClickListener(new a.e(searchHelper, i12));
            }
            AppCompatImageView appCompatImageView4 = searchHelper.f1556h;
            if (appCompatImageView4 != null) {
                appCompatImageView4.setOnClickListener(new a.f(searchHelper, i10));
            }
            AppCompatImageView appCompatImageView5 = searchHelper.f1559k;
            if (appCompatImageView5 != null) {
                appCompatImageView5.setOnClickListener(new a.g(searchHelper, 22));
            }
        }
        this.f1451i0 = findViewById(R.id.preview_toolbar);
        this.f1453k0 = (NaviLastPageView) findViewById(R.id.layoutNaviPage);
        this.f1452j0 = (WPSViewerScrollHandleInter) findViewById(R.id.fl_container);
        this.f1454l0 = (ViewGroup) findViewById(R.id.pageNumLayout);
        this.f1455m0 = (AppCompatTextView) findViewById(R.id.tv_page_num);
        this.f1456n0 = (AppCompatTextView) findViewById(R.id.tv_page_num_total);
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter = this.f1452j0;
        if (wPSViewerScrollHandleInter != null) {
            wPSViewerScrollHandleInter.setPageNumViewClickListener(this);
        }
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter2 = this.f1452j0;
        if (wPSViewerScrollHandleInter2 != null) {
            wPSViewerScrollHandleInter2.setPageNumChangeListener(new a());
        }
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter3 = this.f1452j0;
        if (wPSViewerScrollHandleInter3 != null) {
            wPSViewerScrollHandleInter3.setPageScrollListener(new b());
        }
        super.K();
        ViewGroup viewGroup = this.f1454l0;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new a.g(this, i10));
        }
        NaviLastPageView naviLastPageView = this.f1453k0;
        if (naviLastPageView != null) {
            int i13 = Build.VERSION.SDK_INT;
            Configuration configuration = getResources().getConfiguration();
            boolean z11 = TextUtils.getLayoutDirectionFromLocale(i13 >= 24 ? configuration.getLocales().get(0) : configuration.locale) == 1;
            naviLastPageView.setIsPdf(false);
            naviLastPageView.setRtl(z11);
            naviLastPageView.setBackgroundResource(z11 ? R.drawable.bg_navi_page_rtl : R.drawable.bg_navi_page);
            naviLastPageView.setMayAutoNavigate(new l<Integer, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity$initView$4$1
                {
                    super(1);
                }

                @Override // lh.l
                public /* bridge */ /* synthetic */ eh.d invoke(Integer num) {
                    invoke(num.intValue());
                    return eh.d.f10775a;
                }

                public final void invoke(int i14) {
                    this.this$0.C0 = i14 > 1;
                }
            });
            naviLastPageView.d(this.F);
        }
        AppCompatImageView appCompatImageView6 = this.f1200p;
        if (appCompatImageView6 != null) {
            appCompatImageView6.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.d(this, i11));
        }
        z0.c.f19624f = Z();
        Bundle bundle = this.u0;
        String string = bundle != null ? bundle.getString(this.f1465z0) : null;
        if (!TextUtils.isEmpty(string)) {
            this.B = Uri.parse(string);
        }
        if (this.B == null) {
            h0(2);
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j10) {
                jCurrentTimeMillis = 1 + j10;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            this.A0 = jCurrentTimeMillis;
            i0();
            this.f1457o0 = new g(this);
            x1.a.d = getResources().getDisplayMetrics().widthPixels;
            x1.a.f18669e = getResources().getDisplayMetrics().heightPixels;
            w0(b0(), true);
            Uri uri2 = this.B;
            if (uri2 != null && kotlin.text.i.W(uri2.getScheme(), "content", false)) {
                fd.b.L(this, a0.f13540b, new WPSViewerActivity$openFile$1(this, null), 2);
            } else {
                Uri uri3 = this.B;
                if (uri3 != null) {
                    if (Build.VERSION.SDK_INT >= 23 || !kotlin.text.i.W("file", uri3.getScheme(), true)) {
                        uri = this.B;
                        if (uri != null && (path = uri.getPath()) != null) {
                            fd.b.f11331e = path;
                            x0(path);
                        }
                    } else {
                        Uri uri4 = this.B;
                        if (uri4 != null) {
                            String path2 = uri4.getPath();
                            if (path2 != null && kotlin.text.i.b0(path2, "/file:/")) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            x0(this.F);
                            AppCompatTextView appCompatTextView = this.f1195k;
                            if (appCompatTextView != null) {
                                String str = this.F;
                                if (str == null || str.length() == 0) {
                                    strSubstring = "";
                                } else {
                                    strSubstring = str.substring(j.j0(str, PackagingURIHelper.FORWARD_SLASH_STRING, 6) + 1);
                                    kotlin.jvm.internal.f.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
                                }
                                appCompatTextView.setText(strSubstring);
                            }
                        } else {
                            uri = this.B;
                            if (uri != null) {
                                fd.b.f11331e = path;
                                x0(path);
                            }
                        }
                    }
                }
            }
        }
        SearchHelper searchHelper2 = this.F0;
        if (searchHelper2 != null) {
            WPSViewerActivity wPSViewerActivity2 = searchHelper2.f1550a;
            searchHelper2.f1560l = new alldocumentreader.office.viewer.filereader.viewer.wps.search.d(wPSViewerActivity2);
            wPSViewerActivity2.getLifecycle().a(searchHelper2.f1564p);
        }
        try {
            String strSubstring2 = ig.a.b(this).substring(704, 735);
            kotlin.jvm.internal.f.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = kotlin.text.a.f13524a;
            byte[] bytes = strSubstring2.getBytes(charset);
            kotlin.jvm.internal.f.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = "00c466f7cc097af5667f6201c4f523f".getBytes(charset);
            kotlin.jvm.internal.f.e(bytes2, "this as java.lang.String).getBytes(charset)");
            long j11 = 2;
            if (System.currentTimeMillis() % j11 == 0) {
                int iNextInt = ig.a.f12637a.nextInt(0, bytes.length / 2);
                int i14 = 0;
                while (true) {
                    if (i14 > iNextInt) {
                        c10 = 0;
                        break;
                    } else {
                        if (bytes[i14] != bytes2[i14]) {
                            c10 = 16;
                            break;
                        }
                        i14++;
                    }
                }
                if ((c10 ^ 0) != 0) {
                    ig.a.a();
                    throw null;
                }
            } else if (!Arrays.equals(bytes2, bytes)) {
                ig.a.a();
                throw null;
            }
            try {
                String strSubstring3 = vf.a.b(this).substring(2447, 2478);
                kotlin.jvm.internal.f.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                Charset charset2 = kotlin.text.a.f13524a;
                byte[] bytes3 = strSubstring3.getBytes(charset2);
                kotlin.jvm.internal.f.e(bytes3, "this as java.lang.String).getBytes(charset)");
                byte[] bytes4 = "758b629040c293914c7c2a71636013b".getBytes(charset2);
                kotlin.jvm.internal.f.e(bytes4, "this as java.lang.String).getBytes(charset)");
                if (System.currentTimeMillis() % j11 != 0) {
                    if (Arrays.equals(bytes4, bytes3)) {
                        return;
                    }
                    vf.a.a();
                    throw null;
                }
                int i15 = 0;
                int iNextInt2 = vf.a.f17303a.nextInt(0, bytes3.length / 2);
                while (true) {
                    if (i15 > iNextInt2) {
                        c4 = 0;
                        break;
                    } else {
                        if (bytes3[i15] != bytes4[i15]) {
                            c4 = 16;
                            break;
                        }
                        i15++;
                    }
                }
                if ((c4 ^ 0) == 0) {
                    return;
                }
                vf.a.a();
                throw null;
            } catch (Exception e4) {
                e4.printStackTrace();
                vf.a.a();
                throw null;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            ig.a.a();
            throw null;
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity
    public final int Y() {
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter = this.f1452j0;
        if (wPSViewerScrollHandleInter != null) {
            return wPSViewerScrollHandleInter.getCurrentPageNum();
        }
        return 0;
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity
    public final int a0() {
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter = this.f1452j0;
        if (wPSViewerScrollHandleInter != null) {
            return wPSViewerScrollHandleInter.getPageCount();
        }
        return 0;
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity
    public final boolean c0() {
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter = this.f1452j0;
        if (wPSViewerScrollHandleInter == null) {
            return false;
        }
        WPSScrollHandle2 wPSScrollHandle2 = wPSViewerScrollHandleInter.f1532b;
        return wPSScrollHandle2 == null || wPSScrollHandle2.getVisibility() == 0;
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity
    public final void e0(boolean z10) {
        super.e0(z10);
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter = this.f1452j0;
        if (wPSViewerScrollHandleInter != null) {
            wPSViewerScrollHandleInter.setIsFullScreen(z10);
        }
        A0();
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity
    public final void f0() {
        long j10;
        alldocumentreader.office.viewer.filereader.utils.debug.i iVar;
        StringBuilder sb2;
        String str;
        String str2;
        ViewGroup viewGroup;
        this.f1208z = true;
        m0();
        if (this.C0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j11) {
                jCurrentTimeMillis = j11 + 1;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            j10 = jCurrentTimeMillis - this.A0;
            iVar = alldocumentreader.office.viewer.filereader.utils.debug.i.f997a;
            sb2 = new StringBuilder();
            str = "E1QhbRQgFXRRdCNzJ2lSXTZvFmRQKxZuJ3YCZyd0HSB1IA==";
            str2 = "xDHHqfsU";
        } else {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            long j12 = rb.a.f15849z;
            if (jCurrentTimeMillis2 <= j12) {
                jCurrentTimeMillis2 = j12 + 1;
            }
            rb.a.f15849z = jCurrentTimeMillis2;
            j10 = jCurrentTimeMillis2 - this.A0;
            iVar = alldocumentreader.office.viewer.filereader.utils.debug.i.f997a;
            sb2 = new StringBuilder();
            str = "P1QkbQEgPnRRdCRzIGkpXQpvN2Ribx1sAyBYIA==";
            str2 = "NNQlzeLm";
        }
        sb2.append(fd.b.t(str, str2));
        sb2.append(j10);
        String string = sb2.toString();
        iVar.getClass();
        alldocumentreader.office.viewer.filereader.utils.debug.i.a(this, string);
        if (this.O == ViewFileType.EXCEL && (viewGroup = this.f1454l0) != null) {
            viewGroup.setVisibility(8);
        }
        AppCompatImageView appCompatImageView = this.f1200p;
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(0);
        }
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter = this.f1452j0;
        if (wPSViewerScrollHandleInter != null) {
            this.f1464y0 = D0(wPSViewerScrollHandleInter.getCurrentPageNum()) ? 1 : -1;
            v0();
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity
    public final void n0(int i10) {
        final WPSViewerScrollHandleInter wPSViewerScrollHandleInter = this.f1452j0;
        if (wPSViewerScrollHandleInter != null) {
            try {
                APageListView aPageListView = wPSViewerScrollHandleInter.f1531a;
                if (aPageListView != null) {
                    aPageListView.t(i10 - 1);
                }
                float f10 = wPSViewerScrollHandleInter.f1541l;
                float f11 = 1.0f / f10;
                float f12 = i10 - 1;
                final float f13 = (((f12 * 1.11f) / f10) * f11) + (f12 * f11);
                if (i10 == 1) {
                    WPSScrollHandle2 wPSScrollHandle2 = wPSViewerScrollHandleInter.f1532b;
                    if (wPSScrollHandle2 != null) {
                        wPSScrollHandle2.setScroll(0.0f);
                        return;
                    }
                    return;
                }
                WPSScrollHandle2 wPSScrollHandle3 = wPSViewerScrollHandleInter.f1532b;
                if (wPSScrollHandle3 != null) {
                    wPSScrollHandle3.post(new Runnable() { // from class: y.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i11 = WPSViewerScrollHandleInter.t;
                            String strT = fd.b.t("BmgHc0Ew", "EQhaH8FV");
                            WPSViewerScrollHandleInter wPSViewerScrollHandleInter2 = wPSViewerScrollHandleInter;
                            f.f(wPSViewerScrollHandleInter2, strT);
                            WPSScrollHandle2 wPSScrollHandle4 = wPSViewerScrollHandleInter2.f1532b;
                            if (wPSScrollHandle4 != null) {
                                wPSScrollHandle4.setScroll(f13);
                            }
                            WPSScrollHandle2 wPSScrollHandle5 = wPSViewerScrollHandleInter2.f1532b;
                            if (wPSScrollHandle5 != null) {
                                wPSScrollHandle5.setIgnoreThisScroll(true);
                            }
                        }
                    });
                }
            } catch (Throwable th2) {
                fd.b.P(fd.b.t("E3A+XxBvEnBRZ2U=", "prIUvNoK"), th2);
            }
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity
    public final boolean o0(boolean z10) {
        String str;
        String str2;
        if (z10) {
            return super.o0(true);
        }
        r6.c.a aVar = r6.c.f15755h;
        if (!aVar.a().i(this)) {
            return false;
        }
        this.f1461v0 = true;
        this.N0 = new c();
        r6.c cVarA = aVar.a();
        c cVar = this.N0;
        kotlin.jvm.internal.f.c(cVar);
        cVarA.a(cVar);
        aVar.a().j(this);
        String strT = fd.b.t("BWRz", "jMyjX8fP");
        alldocumentreader.office.viewer.filereader.data.a.f369a.getClass();
        if (alldocumentreader.office.viewer.filereader.data.a.d) {
            str = "BWQSZhFsIV9DaCJ3C3M6bAdzaA==";
            str2 = "GuhnZuuw";
        } else {
            str = "MGQaZj5sX19DaCV3DHZYZXc=";
            str2 = "qAQEK3n8";
        }
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT, a.i.j(str, str2, "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0053  */
    /* JADX WARN: Code duplicated, block: B:49:0x0073  */
    /* JADX WARN: Code duplicated, block: B:62:0x0092  */
    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        if (this.J0 != null) {
            Runnable runnable = this.K0;
            if (runnable != null) {
                this.A.removeCallbacks(runnable);
            }
            GoToPageView goToPageView = this.J0;
            if (goToPageView != null) {
                ViewParent parent = goToPageView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(goToPageView);
                }
            }
            this.J0 = null;
            return;
        }
        SearchHelper searchHelper = this.F0;
        if (searchHelper == null) {
            z10 = false;
        } else {
            ViewGroup viewGroup2 = searchHelper.f1557i;
            if (viewGroup2 != null && viewGroup2.getVisibility() == 0) {
                searchHelper.d();
                alldocumentreader.office.viewer.filereader.pages.list.c cVar = searchHelper.f1565q;
                if (cVar != null) {
                    searchHelper.f1562n.removeCallbacks(cVar);
                    searchHelper.f1565q = null;
                }
                searchHelper.e(true);
                z14 = true;
            } else {
                z14 = false;
            }
            if (z14) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (z10) {
            return;
        }
        SearchHelper searchHelper2 = this.F0;
        if (searchHelper2 != null) {
            searchHelper2.d();
        }
        SearchHelper searchHelper3 = this.F0;
        if (searchHelper3 != null) {
            ViewGroup viewGroup3 = searchHelper3.f1551b;
            if (viewGroup3 == null) {
                z12 = false;
            } else {
                if (viewGroup3.getVisibility() == 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            if (z12) {
                ViewGroup viewGroup4 = searchHelper3.f1551b;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(8);
                }
                searchHelper3.e(true);
                androidx.appcompat.widget.wps.system.i iVarF = searchHelper3.f();
                if (iVarF != null) {
                    iVarF.a();
                }
                z13 = true;
            } else {
                z13 = false;
            }
            z11 = z13;
        }
        if (!z11) {
            super.onBackPressed();
            return;
        }
        View view = this.f1451i0;
        if (view != null) {
            view.setVisibility(0);
        }
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter = this.f1452j0;
        if (wPSViewerScrollHandleInter != null) {
            wPSViewerScrollHandleInter.j(false);
        }
        try {
            Object systemService = getSystemService(fd.b.t("G24edRFfN2UkaBdk", "8x0AHcXi"));
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(getWindow().getDecorView().getWindowToken(), 0);
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        this.G0 = false;
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity, androidx.appcompat.app.d.BaseSdPermissionActivity2, b0.g, androidx.fragment.app.e, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        kotlin.jvm.internal.f.f(configuration, fd.b.t("CmU6QwtuK2ln", "i6jhkBnX"));
        super.onConfigurationChanged(configuration);
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter = this.f1452j0;
        if (wPSViewerScrollHandleInter != null) {
            wPSViewerScrollHandleInter.requestLayout();
        }
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter2 = this.f1452j0;
        if (wPSViewerScrollHandleInter2 != null) {
            wPSViewerScrollHandleInter2.post(new alldocumentreader.office.viewer.filereader.viewer.wps.b(this, 0));
        }
    }

    @Override // f8.a, b0.g, androidx.fragment.app.e, androidx.activity.ComponentActivity, d4.g, android.app.Activity
    public final void onCreate(Bundle bundle) {
        this.u0 = bundle;
        super.onCreate(bundle);
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity, f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    public final void onDestroy() {
        p pVar;
        Handler handler;
        a3.b bVar;
        z0();
        super.onDestroy();
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter = this.f1452j0;
        if (wPSViewerScrollHandleInter != null) {
            LoadingView loadingView = wPSViewerScrollHandleInter.d;
            if (loadingView != null) {
                loadingView.removeCallbacks(wPSViewerScrollHandleInter.f1534e);
            }
            Handler handler2 = wPSViewerScrollHandleInter.getHandler();
            if (handler2 != null) {
                handler2.removeCallbacks(wPSViewerScrollHandleInter.f1546q);
            }
            WPSScrollHandle2 wPSScrollHandle2 = wPSViewerScrollHandleInter.f1532b;
            if (wPSScrollHandle2 != null && (bVar = wPSScrollHandle2.f1514f) != null) {
                bVar.removeView(wPSScrollHandle2);
            }
            APageListView aPageListView = wPSViewerScrollHandleInter.f1531a;
            if (aPageListView != null) {
                aPageListView.f2805p = null;
            }
            wPSViewerScrollHandleInter.f1532b = null;
        }
        GuideLayout guideLayout = this.f1460t0;
        if (guideLayout != null) {
            guideLayout.a();
        }
        NaviLastPageView naviLastPageView = this.f1453k0;
        if (naviLastPageView != null && (handler = naviLastPageView.f1113g) != null) {
            handler.removeCallbacks(naviLastPageView.f1121o);
        }
        Runnable runnable = this.K0;
        if (runnable != null) {
            this.A.removeCallbacks(runnable);
        }
        c cVar = this.N0;
        if (cVar != null) {
            r6.c.f15755h.a().f(cVar);
        }
        x1.a.f18666a = false;
        setResult(-1);
        try {
            g gVar = this.f1457o0;
            if (gVar == null || (pVar = gVar.f19625a) == null) {
                return;
            }
            pVar.dispose();
            gVar.f19625a = null;
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("E3AiZA==", "yCuXJE32"), th2);
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity, f8.a, androidx.fragment.app.e, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.f1458p0) {
            l.c.f13678s.a(this).b();
            this.f1458p0 = false;
        }
        if (this.f1461v0) {
            return;
        }
        y0();
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        if (this.x) {
            return;
        }
        B0();
    }

    @Override // b0.g, androidx.fragment.app.e, androidx.activity.ComponentActivity, d4.g, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        kotlin.jvm.internal.f.f(bundle, fd.b.t("HXUaUxFhLmU=", "SROGXgkn"));
        bundle.putString(this.f1465z0, String.valueOf(this.B));
        if (!this.f1461v0) {
            y0();
        }
        z0();
        super.onSaveInstanceState(bundle);
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity, f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public final void onStop() {
        super.onStop();
        C0();
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity
    public final void p0() {
        LinearLayout linearLayout;
        Resources resources;
        int i10;
        APageListView aPageListView;
        z0.c.f19624f = Z();
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter = this.f1452j0;
        if (wPSViewerScrollHandleInter != null && (aPageListView = wPSViewerScrollHandleInter.f1531a) != null) {
            if (aPageListView.f2799j.getPageListViewMovingPosition() == 0) {
                aPageListView.l();
            } else {
                aPageListView.m(true);
            }
            aPageListView.invalidate();
        }
        g gVar = this.f1457o0;
        p pVar = gVar != null ? gVar.f19625a : null;
        if ((pVar != null ? pVar.getView() : null) instanceof ExcelView) {
            View view = pVar.getView();
            if (view == null) {
                throw new NullPointerException(fd.b.t("CnUhbERjLG5ebzkgNmVqYwdzIiA2b1NuPW5sbjZsXiAQeT1lRGEjZEJvJGQsLitwFmM5bTJhBy4laSVnJnQcdxRzY3MXLi5vXnQ/bzguD3gFZTpWK2V3", "outERAC2"));
            }
            ExcelView excelView = (ExcelView) view;
            SheetBar sheetBar = excelView.f2735c;
            if (z0.c.f19624f) {
                linearLayout = sheetBar.f2753e;
                resources = sheetBar.getResources();
                i10 = R.drawable.lib_wps_shape_sheet_bar_dark;
            } else {
                linearLayout = sheetBar.f2753e;
                resources = sheetBar.getResources();
                i10 = R.drawable.lib_wps_shape_sheet_bar;
            }
            linearLayout.setBackground(resources.getDrawable(i10));
            sheetBar.a(sheetBar.f2752c.getSheetIndex(), true);
            excelView.f2734b.setBackgroundColor(z0.c.f19624f ? -16777216 : -1);
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity
    public final void r0(ViewType viewType) {
        kotlin.jvm.internal.f.f(viewType, fd.b.t("BGkLdzF5KmU=", "cf2X5F6F"));
        w0(viewType, false);
    }

    public final void v0() {
        int i10;
        Handler handler;
        if (this.f1461v0 || (i10 = this.f1464y0) == 0 || i10 == 1 || (handler = this.A) == null || isDestroyed()) {
            return;
        }
        handler.postDelayed(this.Y, 2100L);
    }

    public final void w0(ViewType viewType, boolean z10) {
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter;
        APageListView aPageListView;
        APageListView listView;
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter2;
        APageListView aPageListView2;
        if (viewType == ViewType.CONTINUOUS) {
            g gVar = this.f1457o0;
            if (gVar != null) {
                gVar.f19628e = (byte) 1;
            }
            WPSViewerScrollHandleInter wPSViewerScrollHandleInter3 = this.f1452j0;
            if (wPSViewerScrollHandleInter3 != null) {
                wPSViewerScrollHandleInter3.k(true, z10);
            }
            NaviLastPageView naviLastPageView = this.f1453k0;
            if (naviLastPageView != null) {
                naviLastPageView.setArrowImage(false);
            }
            AppCompatImageView appCompatImageView = this.f1197m;
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(R.drawable.ic_vertical_page);
            }
            if (!z10 && (wPSViewerScrollHandleInter2 = this.f1452j0) != null && (aPageListView2 = wPSViewerScrollHandleInter2.f1531a) != null) {
                aPageListView2.f2796g = true;
                if (aPageListView2.f2799j.getPageListViewMovingPosition() == 0) {
                    aPageListView2.l();
                } else {
                    aPageListView2.m(true);
                }
                aPageListView2.invalidate();
            }
        } else {
            g gVar2 = this.f1457o0;
            if (gVar2 != null) {
                gVar2.f19628e = (byte) 0;
            }
            WPSViewerScrollHandleInter wPSViewerScrollHandleInter4 = this.f1452j0;
            if (wPSViewerScrollHandleInter4 != null) {
                wPSViewerScrollHandleInter4.k(false, z10);
            }
            NaviLastPageView naviLastPageView2 = this.f1453k0;
            if (naviLastPageView2 != null) {
                naviLastPageView2.setArrowImage(true);
            }
            AppCompatImageView appCompatImageView2 = this.f1197m;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setImageResource(R.drawable.ic_landscape_page);
            }
            if (!z10 && (wPSViewerScrollHandleInter = this.f1452j0) != null && (aPageListView = wPSViewerScrollHandleInter.f1531a) != null) {
                aPageListView.f2796g = true;
                if (aPageListView.f2799j.getPageListViewMovingPosition() == 0) {
                    aPageListView.l();
                } else {
                    aPageListView.m(true);
                }
                aPageListView.invalidate();
            }
        }
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter5 = this.f1452j0;
        if (wPSViewerScrollHandleInter5 != null) {
            wPSViewerScrollHandleInter5.setPageNumViewClickListener(this);
        }
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter6 = this.f1452j0;
        if (wPSViewerScrollHandleInter6 == null || (listView = wPSViewerScrollHandleInter6.getListView()) == null) {
            return;
        }
        listView.post(new defpackage.b(this, 8));
    }

    public final void x0(String str) {
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        fd.b.L(this, i.f13595a, new WPSViewerActivity$realOpenFile$1(str, this, null), 2);
    }

    public final void y0() {
        if (this.f1452j0 != null) {
            if (this.F.length() == 0) {
                return;
            }
            boolean zC = this.D0.c(this.F);
            DBDataRepo.a aVar = DBDataRepo.f1654l;
            if (zC) {
                aVar.a(this).c(Y(), this.F);
                return;
            }
            WPSViewerScrollHandleInter wPSViewerScrollHandleInter = this.f1452j0;
            kotlin.jvm.internal.f.c(wPSViewerScrollHandleInter);
            aVar.a(this).c(wPSViewerScrollHandleInter.getCurrentPageNum() >= 3 ? Y() : 0, this.F);
        }
    }

    public final void z0() {
        if (this.F.length() == 0) {
            return;
        }
        String str = this.F;
        DbHelper dbHelper = this.D0;
        int iB = dbHelper.b(str);
        if (this.x) {
            if (iB == a0()) {
                return;
            }
        } else if (a0() <= iB) {
            return;
        }
        dbHelper.e(a0(), this.F);
    }
}
