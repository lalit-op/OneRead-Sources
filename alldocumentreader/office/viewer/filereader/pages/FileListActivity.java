package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortContentType;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortOrderType;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import alldocumentreader.office.viewer.filereader.main.home.HomePageItemType;
import alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog;
import alldocumentreader.office.viewer.filereader.pages.dialog.u;
import alldocumentreader.office.viewer.filereader.pages.dialog.w;
import alldocumentreader.office.viewer.filereader.pages.dialog.z;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import alldocumentreader.office.viewer.filereader.view.FakeLoadingProgressBar;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.app.b.DBDataRepo;
import androidx.appcompat.app.d.BaseSdPermissionActivity2;
import androidx.appcompat.app.lf.BaseLoadFileRepo;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.t;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: classes.dex */
public final class FileListActivity extends m0.b implements alldocumentreader.office.viewer.filereader.pages.list.i.b, u.a, alldocumentreader.office.viewer.filereader.pages.dialog.m, SwipeRefreshLayout.f {
    public alldocumentreader.office.viewer.filereader.pages.list.i A;
    public boolean B;
    public f8.b C;
    public final eh.c D;
    public alldocumentreader.office.viewer.filereader.main.home.d E;
    public ArrayList<e0.d> F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public z M;
    public z0 N;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e0.d f549m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public AppCompatTextView f550n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AppCompatImageView f551o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AppCompatImageView f552p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AppCompatImageView f553q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public SwipeRefreshLayout f554r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public View f555s;
    public RecyclerView t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public View f556u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public View f557v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public View f558w;
    public View x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public View f559y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f560z;
    public static final String P = fd.b.t("F2kxZnQ=", "ISSRmmhr");
    public static final a O = new a();

    public static final class a {

        /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.pages.FileListActivity$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0007a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f561a;

            static {
                int[] iArr = new int[HomePageItemType.values().length];
                iArr[HomePageItemType.PDF.ordinal()] = 1;
                iArr[HomePageItemType.WORD.ordinal()] = 2;
                iArr[HomePageItemType.EXCEL.ordinal()] = 3;
                iArr[HomePageItemType.PPT.ordinal()] = 4;
                iArr[HomePageItemType.TXT.ordinal()] = 5;
                f561a = iArr;
            }
        }

        public static void a(Activity activity, int i10, boolean z10) {
            Intent intent = new Intent(activity, (Class<?>) FileListActivity.class);
            intent.putExtra(fd.b.t("F2kxZnQ=", "pqZ0aT4g"), i10);
            if (z10) {
                intent.addFlags(67108864);
            }
            activity.startActivity(intent);
        }

        public static void b(androidx.fragment.app.e eVar, HomePageItemType homePageItemType) {
            kotlin.jvm.internal.f.f(eVar, fd.b.t("EW8AdAB4dA==", "h0eHwDiB"));
            kotlin.jvm.internal.f.f(homePageItemType, fd.b.t("Gm8DZTVhPWUZdB1tB3kYZQ==", "HSPnIqOG"));
            int i10 = C0007a.f561a[homePageItemType.ordinal()];
            int i11 = 1;
            if (i10 != 1) {
                i11 = 2;
                if (i10 != 2) {
                    i11 = 3;
                    if (i10 != 3) {
                        i11 = 4;
                        if (i10 != 4) {
                            i11 = 5;
                            if (i10 != 5) {
                                i11 = 0;
                            }
                        }
                    }
                }
            }
            a(eVar, i11, false);
        }
    }

    public static final class b extends RecyclerView.t {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        @SuppressLint({"NotifyDataSetChanged"})
        public final void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            alldocumentreader.office.viewer.filereader.pages.list.i iVar;
            kotlin.jvm.internal.f.f(recyclerView, fd.b.t("RmUOeQRsKHJmaS93", "qy4mgMfG"));
            super.onScrollStateChanged(recyclerView, i10);
            boolean z10 = i10 == 0;
            FileListActivity fileListActivity = FileListActivity.this;
            fileListActivity.G = z10;
            if (i10 == 0 && fileListActivity.H) {
                fileListActivity.H = false;
                if (fileListActivity.isDestroyed() || (iVar = fileListActivity.A) == null) {
                    return;
                }
                iVar.b();
            }
        }
    }

    /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.pages.FileListActivity$onResume$2, reason: invalid class name */
    @gh.c(c = "alldocumentreader.office.viewer.filereader.pages.FileListActivity$onResume$2", f = "FileListActivity.kt", l = {214}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
        int label;

        public AnonymousClass2(kotlin.coroutines.c<? super AnonymousClass2> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return FileListActivity.this.new AnonymousClass2(cVar);
        }

        @Override // lh.p
        public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
            return ((AnonymousClass2) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                rb.a.n0(obj);
                LoadFileRepo.a aVar = LoadFileRepo.f404m;
                Context applicationContext = FileListActivity.this.getApplicationContext();
                kotlin.jvm.internal.f.e(applicationContext, fd.b.t("E3AebAxjO3Q5bxZDPG4cZUt0", "GAAaw7Ka"));
                LoadFileRepo loadFileRepoA = aVar.a(applicationContext);
                this.label = 1;
                if (loadFileRepoA.j(null, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgS2kodixrPCdEdyR0DCAub0JvOHQ9bmU=", "kpEYlFCY"));
                }
                rb.a.n0(obj);
            }
            return eh.d.f10775a;
        }
    }

    public FileListActivity() {
        new LinkedHashMap();
        this.D = kotlin.a.a(new lh.a<Handler>() { // from class: alldocumentreader.office.viewer.filereader.pages.FileListActivity$mainHandler$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // lh.a
            public final Handler invoke() {
                return new Handler(Looper.getMainLooper());
            }
        });
        this.F = new ArrayList<>();
        this.G = true;
        this.I = true;
        this.J = true;
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void E(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, String str, String str2) {
        fd.b.t("FmkPbApn", "8viapcSO");
        kotlin.jvm.internal.f.f(str, fd.b.t("E3YPaQlhOGw1UwhhMGU=", "hnhjUX5d"));
        kotlin.jvm.internal.f.f(str2, fd.b.t("AGUfdQxyP1MgYRtl", "SY6ZaO55"));
        if (str.length() == 0) {
            return;
        }
        if (str2.length() == 0) {
            return;
        }
        iVar.u0();
        z zVar = this.M;
        if (zVar != null) {
            zVar.u0();
        }
        int i10 = z.f733o0;
        z zVarA = z.a.a(str, str2);
        this.M = zVarA;
        androidx.fragment.app.i supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "uni05W7S"));
        zVarA.y0(supportFragmentManager);
    }

    @Override // m0.e
    public final void G() {
        SwipeRefreshLayout swipeRefreshLayout = this.f554r;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
        alldocumentreader.office.viewer.filereader.main.home.d dVar = this.E;
        if (dVar != null) {
            FakeLoadingProgressBar fakeLoadingProgressBar = dVar.f473l0;
            if ((fakeLoadingProgressBar != null ? fakeLoadingProgressBar.getCurrentProgress() : 0) < 50) {
                FakeLoadingProgressBar fakeLoadingProgressBar2 = dVar.f473l0;
                if (fakeLoadingProgressBar2 != null) {
                    fakeLoadingProgressBar2.b(50);
                }
                ((Handler) this.D.getValue()).postDelayed(new a.b(1, dVar, this), 600L);
            } else {
                dVar.z0();
                this.E = null;
            }
        }
        g();
    }

    @Override // f8.a
    public final int I() {
        return R.layout.activity_file_list;
    }

    @Override // f8.a
    public final void J() {
        boolean zB;
        r6.c.a aVar = r6.c.f15755h;
        if (aVar.a().i(this)) {
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BWRz", "vTnec4tz"), a.i.j("BWQuZkFsKF9DaCV3DGZebD5lcg==", "1hdq4DU3", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"));
            aVar.a().j(this);
        }
        a.m.z0(false, this);
        a0.a.f51f0 = false;
        fd.b.t("EW8AdAB4dA==", "H0SMxpEI");
        if (Build.VERSION.SDK_INT >= 30) {
            zB = Environment.isExternalStorageManager();
        } else {
            String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
            zB = com.drojian.pdfscanner.baselib.utils.c.b(this);
        }
        this.I = zB;
        int intExtra = getIntent().getIntExtra(P, 0);
        this.f560z = intExtra;
        ArrayList arrayListG = LoadFileDataUtil.g(this, intExtra, true);
        alldocumentreader.office.viewer.filereader.data.b.a aVar2 = alldocumentreader.office.viewer.filereader.data.b.x;
        SortContentType sortContentType = aVar2.a(this).h();
        SortOrderType sortOrderType = aVar2.a(this).i();
        kotlin.jvm.internal.f.f(sortContentType, "sortContentType");
        kotlin.jvm.internal.f.f(sortOrderType, "sortOrderType");
        ArrayList<e0.d> arrayList = new ArrayList<>(arrayListG);
        try {
            fh.d.Z(arrayList, new e.b(sortContentType, sortOrderType));
        } catch (Throwable th2) {
            fd.b.P("fmusl", th2);
        }
        this.F = arrayList;
        final alldocumentreader.office.viewer.filereader.pages.list.i iVar = new alldocumentreader.office.viewer.filereader.pages.list.i(this, arrayList, this);
        new lh.l<Integer, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FileListActivity$initData$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(Integer num) {
                invoke(num.intValue());
                return eh.d.f10775a;
            }

            public final void invoke(int i10) {
                if (i10 < 0 || i10 >= this.this$0.F.size() || this.this$0.isDestroyed()) {
                    return;
                }
                FileListActivity fileListActivity = this.this$0;
                if (fileListActivity.t != null) {
                    alldocumentreader.office.viewer.filereader.pages.list.i iVar2 = iVar;
                    if (fileListActivity.G) {
                        iVar2.c(i10);
                    } else {
                        fileListActivity.H = true;
                    }
                }
            }
        };
        this.A = iVar;
    }

    @Override // f8.a
    public final void K() {
        char c4;
        alldocumentreader.office.viewer.filereader.pages.list.i iVar;
        this.f550n = (AppCompatTextView) findViewById(R.id.tv_name);
        this.f551o = (AppCompatImageView) findViewById(R.id.iv_option_1);
        this.f552p = (AppCompatImageView) findViewById(R.id.iv_option_2);
        this.f553q = (AppCompatImageView) findViewById(R.id.iv_option_3);
        this.f554r = (SwipeRefreshLayout) findViewById(R.id.swipe_refresh_layout);
        this.f555s = findViewById(R.id.cl_empty);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rcv_list);
        kotlin.jvm.internal.f.e(recyclerView, "");
        alldocumentreader.office.viewer.filereader.utils.o.g(recyclerView);
        this.t = recyclerView;
        this.f557v = findViewById(R.id.bottom_layout);
        this.f559y = findViewById(R.id.bottom_placeholder);
        this.f558w = findViewById(R.id.ll_share);
        this.x = findViewById(R.id.ll_delete);
        View view = this.f558w;
        if (view != null) {
            a.m.r(view, 2000L, new lh.l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FileListActivity$initView$2
                {
                    super(1);
                }

                @Override // lh.l
                public /* bridge */ /* synthetic */ eh.d invoke(View view2) {
                    invoke2(view2);
                    return eh.d.f10775a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(View view2) {
                    kotlin.jvm.internal.f.f(view2, fd.b.t("WHQ=", "Hq1yA8Jn"));
                    a.m.F(this.this$0.f560z, 23);
                    alldocumentreader.office.viewer.filereader.pages.list.i iVar2 = this.this$0.A;
                    if (iVar2 != null) {
                        ArrayList<e0.d> arrayListH = iVar2.h();
                        FileListActivity fileListActivity = this.this$0;
                        String string = fileListActivity.getString(R.string.all_reader_share_text_short_1, fileListActivity.getString(R.string.one_read), fd.b.t("DHQ5cBc6Yi9DdGNzPW06bANoM2EudBsuG3Q9LxtBCGoddQ==", "dCKmwYnB"));
                        kotlin.jvm.internal.f.e(string, fd.b.t("A2U5UxByJG5XKB8uJ3Q4aQhneGEubCxyuoDFcAlhFmEnbyNzEGEjdB5BHVALRxpfM1IaKQ==", "GV3UXcMb"));
                        ProcessFileUtil.m(fileListActivity, arrayListH, string);
                    }
                }
            });
        }
        View view2 = this.x;
        if (view2 != null) {
            view2.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.f(this, 4));
        }
        SwipeRefreshLayout swipeRefreshLayout = this.f554r;
        int i10 = 1;
        int i11 = 0;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setColorSchemeColors(Color.parseColor(fd.b.t("R0Z5NFwzMQ==", "gjGWmdJ1")));
        }
        SwipeRefreshLayout swipeRefreshLayout2 = this.f554r;
        if (swipeRefreshLayout2 != null) {
            swipeRefreshLayout2.setOnRefreshListener(this);
        }
        View viewFindViewById = findViewById(R.id.iv_close);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new k(this, i10));
        }
        RecyclerView recyclerView2 = this.t;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(this, 1, false));
        }
        RecyclerView recyclerView3 = this.t;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.A);
        }
        RecyclerView recyclerView4 = this.t;
        if (recyclerView4 != null && (iVar = this.A) != null) {
            iVar.d(recyclerView4);
        }
        RecyclerView recyclerView5 = this.t;
        if (recyclerView5 != null) {
            recyclerView5.addOnScrollListener(new b());
        }
        this.f556u = findViewById(R.id.no_permission_top);
        findViewById(R.id.bt_no_permission_go).setOnClickListener(new l(this, i10));
        Y(false);
        cg.a.c(this);
        try {
            String strSubstring = fg.a.b(this).substring(1599, 1630);
            kotlin.jvm.internal.f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = kotlin.text.a.f13524a;
            byte[] bytes = strSubstring.getBytes(charset);
            kotlin.jvm.internal.f.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = "3b84311cfc96402168de358d78fd095".getBytes(charset);
            kotlin.jvm.internal.f.e(bytes2, "this as java.lang.String).getBytes(charset)");
            if (System.currentTimeMillis() % ((long) 2) != 0) {
                if (Arrays.equals(bytes2, bytes)) {
                    return;
                }
                fg.a.a();
                throw null;
            }
            int iNextInt = fg.a.f11369a.nextInt(0, bytes.length / 2);
            while (true) {
                if (i11 > iNextInt) {
                    c4 = 0;
                    break;
                } else {
                    if (bytes[i11] != bytes2[i11]) {
                        c4 = 16;
                        break;
                    }
                    i11++;
                }
            }
            if ((c4 ^ 0) == 0) {
                return;
            }
            fg.a.a();
            throw null;
        } catch (Exception e4) {
            e4.printStackTrace();
            fg.a.a();
            throw null;
        }
    }

    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2
    public final void M() {
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BW4pcg1vKSABMG1wMXInaRVzP28sXwBk", "xArRTmfM"), fd.b.t("AmUcbQxzKWk/bidnIWEGdGxjXmkgaw==", "aciP3uPR"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2
    public final void O() {
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BW4pcg1vKSABMG1wMXInaRVzP28sXwBk", "VVt2wVQX"), fd.b.t("AmUcbQxzKWk/bidzN18Mb11l", "sx3CZk53"));
        androidx.lifecycle.f fVar = this.C;
        w wVar = fVar instanceof w ? (w) fVar : null;
        if (wVar != null) {
            androidx.fragment.app.i supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("SnU1cBdyEUZCYS1tNm5FTTtuFmcVcg==", "Vk9Exeeq"));
            wVar.d(supportFragmentManager);
            f8.b bVar = this.C;
            if (bVar != 0) {
                long j10 = 0;
                if ((bVar instanceof w) && ((w) bVar).h() > 0) {
                    j10 = 1000;
                }
                ((Handler) this.D.getValue()).postDelayed(new alldocumentreader.office.viewer.filereader.main.g(bVar, 2), j10);
            }
        }
    }

    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2
    public final void R() {
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BW4pcg1vKSABMG1wMXInaRVzP28sXwBk", "liBfnXzc"), fd.b.t("AmUcbQxzKWk/bidzN18baFx3", "zlSeBibK"));
    }

    public final void S() {
        boolean zB;
        fd.b.t("EW8AdAB4dA==", "H0SMxpEI");
        if (Build.VERSION.SDK_INT >= 30) {
            zB = Environment.isExternalStorageManager();
        } else {
            String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
            zB = com.drojian.pdfscanner.baselib.utils.c.b(this);
        }
        View view = this.f556u;
        if (view == null) {
            return;
        }
        view.setVisibility(!zB && (!this.B || this.F.isEmpty()) ? 0 : 8);
    }

    public final void T() {
        SwipeRefreshLayout swipeRefreshLayout = this.f554r;
        if (swipeRefreshLayout == null) {
            return;
        }
        swipeRefreshLayout.setEnabled(this.J && (!this.B || this.F.isEmpty()));
    }

    public final String U() {
        String string;
        String str;
        String str2;
        int i10 = this.f560z;
        if (i10 == 1) {
            string = getString(R.string.screenshot_type_x_files, fd.b.t("IkRG", "Q4fCDS5F"));
            str = "L2VGUyZyXm5XKBguIHRDaTRnWXMTclNlKHMDbzJfDHk4ZW14DWZebFVzZiBxUHVGeCk=";
            str2 = "mGH2R7hp";
        } else if (i10 == 2) {
            string = getString(R.string.screenshot_type_x_files, fd.b.t("JW8cZA==", "0WnvR7pd"));
            str = "FWUaUxFyM243KCouIHQaaV1nHHMgcihl2oDDaF10anQLcAtfHV88aTxlCyxzIj9vQWQQKQ==";
            str2 = "8e25zVRH";
        } else if (i10 == 3) {
            string = getString(R.string.screenshot_type_x_files, fd.b.t("IXguZWw=", "Pby3wbKP"));
            str = "A2U5UxByJG5XKB8uJ3Q4aQhneHMhchZl0YDDby5fHnkUZRJ4O2YkbFVzYSB2RTJjA2x0KQ==";
            str2 = "cekZ3eZj";
        } else if (i10 == 4) {
            string = getString(R.string.screenshot_type_x_files, fd.b.t("ClBU", "kHZNx9fR"));
            str = "FWUaUxFyM243KCouIHQaaV1nHHMgcihlJnNYbwZfA3kCZTF4OmYzbDVzVCBxUDhUESk=";
            str2 = "H0rwb2OO";
        } else if (i10 != 5) {
            string = getString(R.string.exe_all);
            str = "FWUaUxFyM243KCouIHQaaV1nHGU7ZRJhO2wp";
            str2 = "Wg0WD3wy";
        } else {
            string = getString(R.string.screenshot_type_x_files, fd.b.t("JlhU", "5q8XdN19"));
            str = "DGUaUxNyOW5XKBguIHRDaTRnWXMTclNlKHMDbzJfDHkbZTF4OGY5bFVzZiBxVGlUeCk=";
            str2 = "rvkngPq3";
        }
        kotlin.jvm.internal.f.e(string, fd.b.t(str, str2));
        return string;
    }

    public final void V() {
        int i10 = this.f560z;
        alldocumentreader.office.viewer.filereader.pages.list.i iVar = this.A;
        boolean z10 = false;
        ArrayList arrayListG = LoadFileDataUtil.g(this, i10, !(iVar != null && iVar.f837o));
        alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
        SortContentType sortContentType = aVar.a(this).h();
        SortOrderType sortOrderType = aVar.a(this).i();
        kotlin.jvm.internal.f.f(sortContentType, "sortContentType");
        kotlin.jvm.internal.f.f(sortOrderType, "sortOrderType");
        ArrayList<e0.d> arrayList = new ArrayList<>(arrayListG);
        try {
            fh.d.Z(arrayList, new e.b(sortContentType, sortOrderType));
        } catch (Throwable th2) {
            fd.b.P("fmusl", th2);
        }
        this.F = arrayList;
        alldocumentreader.office.viewer.filereader.pages.list.i iVar2 = this.A;
        if (iVar2 != null) {
            iVar2.p(arrayList);
        }
        alldocumentreader.office.viewer.filereader.pages.list.i iVar3 = this.A;
        if (iVar3 != null && iVar3.f837o) {
            z10 = true;
        }
        Y(z10);
    }

    public final void W(boolean z10) {
        View view;
        View view2;
        if (!z10) {
            if (this.L || (view = this.f557v) == null) {
                return;
            }
            fd.b.J(view, new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FileListActivity$showHideBottomWithAnim$2$1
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
                    this.this$0.L = true;
                }
            }, new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FileListActivity$showHideBottomWithAnim$2$2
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
                    this.this$0.L = false;
                }
            });
            return;
        }
        if (this.K || (view2 = this.f557v) == null) {
            return;
        }
        lh.a<eh.d> aVar = new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FileListActivity$showHideBottomWithAnim$1$1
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
                this.this$0.K = true;
            }
        };
        lh.a<eh.d> aVar2 = new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FileListActivity$showHideBottomWithAnim$1$2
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
                this.this$0.K = false;
            }
        };
        fd.b.t("DGkidw==", "OqzGxsB1");
        view2.setVisibility(4);
        view2.post(new r.a(0, view2, aVar2, aVar));
    }

    public final void X() {
        int i10 = alldocumentreader.office.viewer.filereader.main.home.d.q0;
        alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
        Context applicationContext = getApplicationContext();
        kotlin.jvm.internal.f.e(applicationContext, fd.b.t("EHAUbF5jCHRZbyRDPG5FZSJ0", "PKqd7ieo"));
        long jC = aVar.a(applicationContext).c();
        alldocumentreader.office.viewer.filereader.main.home.d dVar = new alldocumentreader.office.viewer.filereader.main.home.d();
        if (jC > 0) {
            dVar.f476o0 = jC;
        }
        this.E = dVar;
        androidx.fragment.app.i supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "DAGd5sPi"));
        dVar.y0(supportFragmentManager);
    }

    /* JADX WARN: Code duplicated, block: B:136:0x0179  */
    public final void Y(boolean z10) {
        AppCompatImageView appCompatImageView;
        View.OnClickListener lVar;
        AppCompatImageView appCompatImageView2;
        int i10;
        boolean z11;
        boolean z12;
        int i11 = 0;
        if (this.F.isEmpty()) {
            View view = this.f555s;
            if (view != null) {
                view.setVisibility(0);
            }
            RecyclerView recyclerView = this.t;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            alldocumentreader.office.viewer.filereader.pages.list.i iVar = this.A;
            if (iVar != null) {
                iVar.f837o = false;
            }
            T();
            AppCompatTextView appCompatTextView = this.f550n;
            if (appCompatTextView != null) {
                appCompatTextView.setText(U());
            }
            AppCompatImageView appCompatImageView3 = this.f551o;
            if (appCompatImageView3 != null) {
                appCompatImageView3.setVisibility(8);
            }
            AppCompatImageView appCompatImageView4 = this.f552p;
            if (appCompatImageView4 != null) {
                appCompatImageView4.setVisibility(8);
            }
            AppCompatImageView appCompatImageView5 = this.f551o;
            if (appCompatImageView5 != null) {
                appCompatImageView5.setOnClickListener(null);
            }
            AppCompatImageView appCompatImageView6 = this.f552p;
            if (appCompatImageView6 != null) {
                appCompatImageView6.setOnClickListener(null);
            }
            AppCompatImageView appCompatImageView7 = this.f553q;
            if (appCompatImageView7 != null) {
                appCompatImageView7.setImageResource(R.drawable.ic_search);
            }
            appCompatImageView = this.f553q;
            if (appCompatImageView != null) {
                lVar = new k(this, i11);
                appCompatImageView.setOnClickListener(lVar);
            }
        } else {
            View view2 = this.f555s;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            RecyclerView recyclerView2 = this.t;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(0);
            }
            if (z10) {
                this.B = true;
                T();
                alldocumentreader.office.viewer.filereader.pages.list.i iVar2 = this.A;
                int i12 = iVar2 != null ? iVar2.i() : 0;
                AppCompatTextView appCompatTextView2 = this.f550n;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setText(getString(R.string.x_selected, String.valueOf(i12)));
                }
                AppCompatImageView appCompatImageView8 = this.f551o;
                if (appCompatImageView8 != null) {
                    appCompatImageView8.setVisibility(8);
                }
                AppCompatImageView appCompatImageView9 = this.f552p;
                if (appCompatImageView9 != null) {
                    appCompatImageView9.setVisibility(8);
                }
                alldocumentreader.office.viewer.filereader.pages.list.i iVar3 = this.A;
                if (iVar3 != null && iVar3.j()) {
                    appCompatImageView2 = this.f553q;
                    if (appCompatImageView2 != null) {
                        i10 = R.drawable.ic_unselect_all;
                        appCompatImageView2.setImageResource(i10);
                    }
                } else {
                    appCompatImageView2 = this.f553q;
                    if (appCompatImageView2 != null) {
                        i10 = R.drawable.ic_select_all;
                        appCompatImageView2.setImageResource(i10);
                    }
                }
                AppCompatImageView appCompatImageView10 = this.f551o;
                if (appCompatImageView10 != null) {
                    appCompatImageView10.setOnClickListener(null);
                }
                AppCompatImageView appCompatImageView11 = this.f552p;
                if (appCompatImageView11 != null) {
                    appCompatImageView11.setOnClickListener(null);
                }
                appCompatImageView = this.f553q;
                if (appCompatImageView != null) {
                    lVar = new l(this, i11);
                    appCompatImageView.setOnClickListener(lVar);
                }
            } else {
                this.B = false;
                T();
                AppCompatImageView appCompatImageView12 = this.f551o;
                if (appCompatImageView12 != null) {
                    appCompatImageView12.setVisibility(0);
                }
                AppCompatImageView appCompatImageView13 = this.f552p;
                if (appCompatImageView13 != null) {
                    appCompatImageView13.setVisibility(0);
                }
                AppCompatTextView appCompatTextView3 = this.f550n;
                if (appCompatTextView3 != null) {
                    appCompatTextView3.setText(U());
                }
                AppCompatImageView appCompatImageView14 = this.f551o;
                if (appCompatImageView14 != null) {
                    appCompatImageView14.setImageResource(R.drawable.ic_select);
                }
                AppCompatImageView appCompatImageView15 = this.f552p;
                if (appCompatImageView15 != null) {
                    appCompatImageView15.setImageResource(R.drawable.ic_sort);
                }
                AppCompatImageView appCompatImageView16 = this.f553q;
                if (appCompatImageView16 != null) {
                    appCompatImageView16.setImageResource(R.drawable.ic_search);
                }
                AppCompatImageView appCompatImageView17 = this.f551o;
                if (appCompatImageView17 != null) {
                    appCompatImageView17.setOnClickListener(new a.g(this, 5));
                }
                AppCompatImageView appCompatImageView18 = this.f552p;
                if (appCompatImageView18 != null) {
                    appCompatImageView18.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.d(this, 3));
                }
                appCompatImageView = this.f553q;
                if (appCompatImageView != null) {
                    lVar = new alldocumentreader.office.viewer.filereader.main.l(this, 2);
                    appCompatImageView.setOnClickListener(lVar);
                }
            }
        }
        S();
        alldocumentreader.office.viewer.filereader.pages.list.i iVar4 = this.A;
        if (!(iVar4 != null && iVar4.f837o)) {
            View view3 = this.f557v;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = this.f559y;
            if (view4 == null) {
                return;
            }
            view4.setVisibility(8);
            return;
        }
        if (iVar4 != null) {
            Iterator<e0.d> it = iVar4.f834l.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z12 = false;
                    break;
                } else if (it.next().d) {
                    z12 = true;
                    break;
                }
            }
            if (z12) {
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
        }
        if (z11) {
            View view5 = this.f557v;
            if (view5 != null && view5.getVisibility() == 8) {
                View view6 = this.f559y;
                if (view6 != null) {
                    view6.setVisibility(0);
                }
                W(true);
                return;
            }
            return;
        }
        View view7 = this.f557v;
        if (view7 != null && view7.getVisibility() == 0) {
            View view8 = this.f559y;
            if (view8 != null) {
                view8.setVisibility(8);
            }
            W(false);
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i.b
    public final void a(e0.d dVar) {
        fd.b.t("AmkhZSlvKWVs", "zL8IVln2");
        boolean z10 = false;
        a.m.D(this.f560z, 0, dVar);
        alldocumentreader.office.viewer.filereader.pages.list.i iVar = this.A;
        if (iVar != null && iVar.f837o) {
            z10 = true;
        }
        if (z10) {
            Y(true);
            return;
        }
        if (dVar.f10471a == 1) {
            this.f549m = dVar;
        }
        ProcessFileUtil.f922a.l(this, dVar);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i.b
    public final void b(e0.d dVar) {
        fd.b.t("FGkCZShvPmVs", "mGSl79K7");
        a0.a.c0 = true;
        a0.a.f47d0 = true;
        a0.a.f51f0 = true;
        a0.a.f65m0 = true;
        a0.a.f67n0 = true;
        boolean zE = dVar.e();
        DBDataRepo.a aVar = DBDataRepo.f1654l;
        if (zE) {
            a.m.D(this.f560z, 1, dVar);
            aVar.a(this).a(dVar);
        } else {
            a.m.D(this.f560z, 2, dVar);
            aVar.a(this).n(dVar);
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i.b
    public final void c(e0.d dVar) {
        fd.b.t("CmkaZQ5vIWVs", "MGlvCEV9");
        a.m.D(this.f560z, 3, dVar);
        a.m.E(this.f560z, 40);
        int i10 = FileMoreBottomDialog.f635n;
        FileMoreBottomDialog.a.a(this, 3, dVar, new m(this)).show();
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void e(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, final boolean z10, String str) {
        fd.b.t("FmkPbApn", "OPZFy0CT");
        fd.b.t("B2goYw9QLHRo", "d2JeJLvi");
        this.C = iVar;
        BaseSdPermissionActivity2.f1679g = new lh.l<Boolean, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FileListActivity$onSdCardPermission$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return eh.d.f10775a;
            }

            public final void invoke(boolean z11) {
                alldocumentreader.office.viewer.filereader.pages.dialog.i iVar2;
                if (z11) {
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BW4pcg1vKSABMG1wMXInaRVzP28sXwBk", "1yJfebco"), fd.b.t("NWUGbQNzQGlfbhVzN19VbzRl", "RqEtj3w2"));
                    if (z10) {
                        FileListActivity fileListActivity = this;
                        f8.b bVar = fileListActivity.C;
                        iVar2 = bVar instanceof alldocumentreader.office.viewer.filereader.pages.dialog.i ? (alldocumentreader.office.viewer.filereader.pages.dialog.i) bVar : null;
                        if (iVar2 != null) {
                            androidx.fragment.app.i supportFragmentManager = fileListActivity.getSupportFragmentManager();
                            kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "GbOtAm3i"));
                            iVar2.F0(supportFragmentManager);
                            return;
                        }
                        return;
                    }
                    FileListActivity fileListActivity2 = this;
                    f8.b bVar2 = fileListActivity2.C;
                    iVar2 = bVar2 instanceof alldocumentreader.office.viewer.filereader.pages.dialog.i ? (alldocumentreader.office.viewer.filereader.pages.dialog.i) bVar2 : null;
                    if (iVar2 != null) {
                        androidx.fragment.app.i supportFragmentManager2 = fileListActivity2.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager2, fd.b.t("RHU6cClyGEZCYS1tNm5FTTtuFmcVcg==", "lI7JFlpV"));
                        iVar2.E0(supportFragmentManager2);
                    }
                }
            }
        };
        iVar.u0();
        Q(str);
    }

    @Override // m0.e
    public final void g() {
        alldocumentreader.office.viewer.filereader.pages.list.i iVar = this.A;
        boolean z10 = false;
        if (iVar != null && !iVar.f837o) {
            z10 = true;
        }
        if (z10) {
            V();
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void i(final alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, List<e0.d> list) {
        kotlin.jvm.internal.f.f(iVar, fd.b.t("AGksbAtn", "AlUijrBo"));
        kotlin.jvm.internal.f.f(list, fd.b.t("M2U1ZRplAWlcZQdvN2VdTDNzdA==", "iHWYnGAm"));
        fd.b.f11340n = true;
        ProcessFileUtil.c(this, list, false, new lh.l<List<? extends e0.d>, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FileListActivity$onFileDeleteConfirm$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(List<? extends e0.d> list2) {
                invoke2((List<e0.d>) list2);
                return eh.d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<e0.d> list2) {
                kotlin.jvm.internal.f.f(list2, fd.b.t("UXQ=", "yl8HFHMK"));
                iVar.u0();
                alldocumentreader.office.viewer.filereader.pages.list.i iVar2 = this.A;
                if (iVar2 != null) {
                    iVar2.f837o = false;
                }
                if (iVar2 != null) {
                    iVar2.l(list2);
                }
                this.Y(false);
                if (!this.isDestroyed() && !this.isFinishing()) {
                    String strT = fd.b.t("FGkCZTpkP2w1dB1fN28GZWxzWm80XylpJWUudCZ5", "WMJSPNqE");
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("G3QLbSxk", "0lx9qZJL", "AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                    n.l.b(true, this);
                }
                fd.b.f11340n = false;
            }
        });
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.u.a
    public final void j(f8.b bVar, final e0.d dVar, String str) {
        fd.b.t("FmkPbApn", "mhnAaYaG");
        fd.b.t("EWUfYRRlNGlcZQdvN2Vs", "w7cqyrkH");
        kotlin.jvm.internal.f.f(str, fd.b.t("HGUZTgRtZQ==", "tl4Q0T6k"));
        this.C = bVar;
        fd.b.f11340n = true;
        ProcessFileUtil.e(this, dVar, str, new lh.l<Boolean, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FileListActivity$onFileRename$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return eh.d.f10775a;
            }

            public final void invoke(boolean z10) {
                if (z10) {
                    a.m.E(this.this$0.f560z, 42);
                    alldocumentreader.office.viewer.filereader.pages.list.i iVar = this.this$0.A;
                    if (iVar != null) {
                        iVar.c(iVar.g(dVar));
                    }
                }
                if (!this.this$0.isDestroyed() && !this.this$0.isFinishing()) {
                    n.l.f(z10, this.this$0);
                }
                fd.b.f11340n = false;
            }
        });
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void m(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, List<e0.d> list) {
        kotlin.jvm.internal.f.f(iVar, fd.b.t("FmkPbApn", "aejplMMV"));
        kotlin.jvm.internal.f.f(list, fd.b.t("AGUhZRBlC2lcZQBvMGUmTA9zdA==", "XCbyOfW1"));
        fd.b.L(this, null, new FileListActivity$onFileRecycleConfirm$1(this, list, iVar, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000b  */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        boolean z10;
        alldocumentreader.office.viewer.filereader.pages.list.i iVar = this.A;
        if (iVar != null) {
            z10 = iVar.f837o;
        }
        if (!z10) {
            super.onBackPressed();
            return;
        }
        if (iVar != null) {
            iVar.n(false, null);
        }
        Y(false);
    }

    @Override // androidx.fragment.app.e, android.app.Activity, d4.c.a
    public final void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        kotlin.jvm.internal.f.f(strArr, fd.b.t("FGU/bQ1zPmlfbnM=", "D6KtJo86"));
        kotlin.jvm.internal.f.f(iArr, fd.b.t("FXIPbhFSP3MlbAxz", "seQZP5iZ"));
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 == 201) {
            String[] strArr2 = com.drojian.pdfscanner.baselib.utils.c.f5678a;
            if (com.drojian.pdfscanner.baselib.utils.c.a(this, strArr, iArr)) {
                this.J = true;
                String strT = fd.b.t("DG8gZTtuInRZYyhfMG8kZTl0M24=", "OND41EiI");
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("G3QLbSxk", "SJnrF1rs", "FGU/bQ1zPmlfbm1uO3QjY2U=", "YRbfcY4X", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                this.I = true;
                View view = this.f556u;
                if (view != null) {
                    view.setVisibility(8);
                }
                X();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    @Override // m0.b, f8.a, androidx.fragment.app.e, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public final void onResume() {
        boolean zB;
        super.onResume();
        SwipeRefreshLayout swipeRefreshLayout = this.f554r;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
        if (a0.a.f51f0) {
            a0.a.f51f0 = false;
            if (a.m.f22e) {
                a.m.f22e = false;
                e0.d dVar = this.f549m;
                if (dVar != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j10 = rb.a.f15849z;
                    if (jCurrentTimeMillis <= j10) {
                        jCurrentTimeMillis = 1 + j10;
                    }
                    rb.a.f15849z = jCurrentTimeMillis;
                    dVar.f10474e = jCurrentTimeMillis;
                    LoadFileRepo.a aVar = LoadFileRepo.f404m;
                    Context applicationContext = getApplicationContext();
                    kotlin.jvm.internal.f.e(applicationContext, fd.b.t("EnAWbD5jEXRZbyRDPG5FZSJ0", "9LsfWpZ3"));
                    LoadFileRepo loadFileRepoA = aVar.a(applicationContext);
                    fd.b.t("HGULZDBwPmEkZT5pP2Ulb1dlbA==", "wSCgXiND");
                    try {
                        for (e0.d dVar2 : loadFileRepoA.C()) {
                            if (kotlin.jvm.internal.f.a(dVar2.f10476g, dVar.f10476g)) {
                                dVar2.f10474e = dVar.f10474e;
                                dVar2.f10477h = dVar2.f10477h;
                            }
                        }
                    } catch (Throwable th2) {
                        fd.b.P(fd.b.t("HmYcZwNtOHA=", "UKb0aUnl"), th2);
                    }
                }
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
                EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
                CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
                CoroutineContext coroutineContextA = CoroutineContextKt.a(emptyCoroutineContext, emptyCoroutineContext, true);
                kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
                if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
                    coroutineContextA = coroutineContextA.plus(bVar);
                }
                CoroutineContext.a s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, anonymousClass2) : new z0(coroutineContextA, true);
                coroutineStart.invoke(anonymousClass2, s0Var, s0Var);
            }
            V();
        }
        fd.b.t("EW8AdAB4dA==", "H0SMxpEI");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            zB = Environment.isExternalStorageManager();
        } else {
            String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
            zB = com.drojian.pdfscanner.baselib.utils.c.b(this);
        }
        this.J = zB;
        T();
        S();
        if (!this.J) {
            alldocumentreader.office.viewer.filereader.data.a.f369a.getClass();
            if (!alldocumentreader.office.viewer.filereader.data.a.f375h) {
                alldocumentreader.office.viewer.filereader.data.a.f375h = true;
                String strConcat = fd.b.t("OG9VZRRuAXRZYy9fIGhed18=", "gkP8KnE7").concat(i10 >= 30 ? fd.b.t("F2xl", "TtxbapuU") : fd.b.t("EGVu", "AikXK4zK"));
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("G3QLbSxk", "SJnrF1rs", strConcat, "FGU/bQ1zPmlfbm1uO3QjY2U=", "YRbfcY4X", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strConcat);
            }
        }
        if (!this.J || this.I) {
            return;
        }
        this.I = true;
        X();
        String strConcat2 = fd.b.t("DG8gZTtuInRZYyhfMG8kZV8=", "tow8wf1L").concat(i10 >= 30 ? fd.b.t("F2xl", "7A531xyd") : fd.b.t("OWVu", "UZM7dOz6"));
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("G3QLbSxk", "SJnrF1rs", strConcat2, "FGU/bQ1zPmlfbm1uO3QjY2U=", "YRbfcY4X", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strConcat2);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i.b
    public final void r(e0.d dVar) {
        fd.b.t("FGkCZShvPmVs", "5xs0bzxR");
        a(dVar);
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f
    public final void x() {
        if (this.B) {
            SwipeRefreshLayout swipeRefreshLayout = this.f554r;
            if (swipeRefreshLayout != null) {
                swipeRefreshLayout.postDelayed(new a.d(this, 2), 1000L);
                return;
            }
            return;
        }
        BaseLoadFileRepo baseLoadFileRepo = androidx.appcompat.app.lf.a.f1703b.a().f1705a;
        if (baseLoadFileRepo != null) {
            baseLoadFileRepo.i(this);
        }
    }
}
