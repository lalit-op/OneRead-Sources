package alldocumentreader.office.viewer.filereader.main;

import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import alldocumentreader.office.viewer.filereader.main.home.HomePageAdapter;
import alldocumentreader.office.viewer.filereader.main.home.HomePageItemType;
import alldocumentreader.office.viewer.filereader.main.home.HomePageLayoutType;
import alldocumentreader.office.viewer.filereader.pages.DirectoriesActivity;
import alldocumentreader.office.viewer.filereader.pages.FavoriteActivity;
import alldocumentreader.office.viewer.filereader.pages.FileListActivity;
import alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.lf.BaseLoadFileRepo;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.drojian.pdfscanner.baselib.data.LanCode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: classes.dex */
public final class HomeFragment extends m0.c implements SwipeRefreshLayout.f, HomePageAdapter.d {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final /* synthetic */ int f412w0 = 0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public AppCompatImageView f413g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public AppCompatImageView f414h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public SwipeRefreshLayout f415i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public RecyclerView f416j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public View f417k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public View f418l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public AppCompatTextView f419m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public View f420n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public View f421o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public LinearLayoutManager f422p0;
    public GridLayoutManager q0;
    public HomePageAdapter r0;
    public z0 u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final LinkedHashMap f425v0 = new LinkedHashMap();

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final ArrayList<alldocumentreader.office.viewer.filereader.main.home.a> f423s0 = new ArrayList<>();

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final Handler f424t0 = new Handler(Looper.getMainLooper());

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f427b;

        static {
            int[] iArr = new int[HomePageItemType.values().length];
            iArr[HomePageItemType.DIRECTORIES.ordinal()] = 1;
            iArr[HomePageItemType.MORE.ordinal()] = 2;
            iArr[HomePageItemType.RECYCLE_BIN.ordinal()] = 3;
            iArr[HomePageItemType.FAVORITES.ordinal()] = 4;
            iArr[HomePageItemType.WORD.ordinal()] = 5;
            iArr[HomePageItemType.EXCEL.ordinal()] = 6;
            iArr[HomePageItemType.PDF.ordinal()] = 7;
            iArr[HomePageItemType.PPT.ordinal()] = 8;
            iArr[HomePageItemType.ALL_FILE.ordinal()] = 9;
            iArr[HomePageItemType.TXT.ordinal()] = 10;
            f426a = iArr;
            int[] iArr2 = new int[LanCode.values().length];
            iArr2[LanCode.UK.ordinal()] = 1;
            f427b = iArr2;
        }
    }

    public static boolean x0(Context context) {
        return LoadFileRepo.f404m.a(context).l() || alldocumentreader.office.viewer.filereader.data.b.x.a(context).f() > 0;
    }

    public final void A0() {
        AppCompatTextView appCompatTextView;
        Resources resources;
        int i10;
        AppCompatTextView appCompatTextView2;
        Resources resources2;
        int i11;
        androidx.fragment.app.e eVarA = A();
        if (eVarA == null) {
            return;
        }
        E0();
        View view = this.f417k0;
        int i12 = 0;
        if (view != null && (appCompatTextView2 = (AppCompatTextView) view.findViewById(R.id.tv_bt_no_permission_go_to_set)) != null) {
            if (a.f427b[a0.b.l(eVarA).ordinal()] == 1) {
                resources2 = eVarA.getResources();
                i11 = R.dimen.cm_sp_16;
            } else {
                resources2 = eVarA.getResources();
                i11 = R.dimen.cm_sp_18;
            }
            appCompatTextView2.setTextSize(0, resources2.getDimension(i11));
            appCompatTextView2.setOnClickListener(new d(eVarA, i12));
        }
        if (com.drojian.pdfscanner.baselib.utils.d.f5680b.a(alldocumentreader.office.viewer.filereader.data.b.x.a(eVarA).f380a).a(alldocumentreader.office.viewer.filereader.data.b.A, false)) {
            View view2 = this.f418l0;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        } else {
            View view3 = this.f418l0;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            View view4 = this.f418l0;
            AppCompatTextView appCompatTextView3 = null;
            View viewFindViewById = view4 != null ? view4.findViewById(R.id.iv_close_open_file_from_file_manage) : null;
            View view5 = this.f418l0;
            if (view5 != null && (appCompatTextView = (AppCompatTextView) view5.findViewById(R.id.tv_bt_file_manage)) != null) {
                if (a.f427b[a0.b.l(eVarA).ordinal()] == 1) {
                    resources = eVarA.getResources();
                    i10 = R.dimen.cm_sp_13;
                } else {
                    resources = eVarA.getResources();
                    i10 = R.dimen.cm_sp_14;
                }
                appCompatTextView.setTextSize(0, resources.getDimension(i10));
                appCompatTextView3 = appCompatTextView;
            }
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new e(i12, this, eVarA));
            }
            if (appCompatTextView3 != null) {
                appCompatTextView3.setOnClickListener(new f(this, i12));
            }
        }
        if (x0(eVarA)) {
            g();
        }
    }

    public final void B0() {
        boolean zB;
        Context contextK = K();
        if (contextK != null) {
            fd.b.t("EW8AdAB4dA==", "H0SMxpEI");
            if (Build.VERSION.SDK_INT >= 30) {
                zB = Environment.isExternalStorageManager();
            } else {
                String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
                zB = com.drojian.pdfscanner.baselib.utils.c.b(contextK);
            }
            if (zB) {
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("Gm8DZUVwO2dl", "vU0bgPOk"), fd.b.t("DG8gZTtzJW93", "fMRjNC83"));
            } else {
                this.f424t0.postDelayed(new alldocumentreader.office.viewer.filereader.main.a(0, this, contextK), 500L);
            }
        }
    }

    public final void C0() {
        View view = this.f417k0;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.f420n0;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        AppCompatImageView appCompatImageView = this.f413g0;
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(0);
        }
        AppCompatImageView appCompatImageView2 = this.f414h0;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setVisibility(0);
        }
        SwipeRefreshLayout swipeRefreshLayout = this.f415i0;
        if (swipeRefreshLayout == null) {
            return;
        }
        swipeRefreshLayout.setVisibility(0);
    }

    public final void D0(HomePageLayoutType homePageLayoutType) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        androidx.fragment.app.e eVarA = A();
        if (eVarA == null) {
            return;
        }
        HomePageLayoutType homePageLayoutType2 = HomePageLayoutType.LINEAR;
        if (homePageLayoutType == homePageLayoutType2) {
            RecyclerView recyclerView3 = this.f416j0;
            if (recyclerView3 != null) {
                recyclerView3.setPadding(0, 0, 0, (int) (((double) (eVarA.getResources().getDisplayMetrics().density * 24.0f)) + 0.5d));
            }
            HomePageAdapter homePageAdapter = this.r0;
            if (homePageAdapter != null) {
                kotlin.jvm.internal.f.f(homePageLayoutType2, fd.b.t("TnMLdEg/Pg==", "0UpzXLj5"));
                homePageAdapter.f462k = homePageLayoutType2;
            }
            if (this.f422p0 == null) {
                this.f422p0 = new LinearLayoutManager(eVarA, 1, false);
            }
            LinearLayoutManager linearLayoutManager = this.f422p0;
            if (linearLayoutManager != null && (recyclerView2 = this.f416j0) != null) {
                recyclerView2.setLayoutManager(linearLayoutManager);
            }
            alldocumentreader.office.viewer.filereader.data.b.x.a(eVarA).m(homePageLayoutType2);
            return;
        }
        RecyclerView recyclerView4 = this.f416j0;
        if (recyclerView4 != null) {
            recyclerView4.setPadding(0, (int) (((double) (eVarA.getResources().getDisplayMetrics().density * 11.0f)) + 0.5d), 0, (int) (((double) (eVarA.getResources().getDisplayMetrics().density * 24.0f)) + 0.5d));
        }
        HomePageAdapter homePageAdapter2 = this.r0;
        if (homePageAdapter2 != null) {
            HomePageLayoutType homePageLayoutType3 = HomePageLayoutType.GRID;
            kotlin.jvm.internal.f.f(homePageLayoutType3, fd.b.t("TnMLdEg/Pg==", "0UpzXLj5"));
            homePageAdapter2.f462k = homePageLayoutType3;
        }
        if (this.q0 == null) {
            this.q0 = new GridLayoutManager((Activity) eVarA, 3);
        }
        GridLayoutManager gridLayoutManager = this.q0;
        if (gridLayoutManager != null && (recyclerView = this.f416j0) != null) {
            recyclerView.setLayoutManager(gridLayoutManager);
        }
        alldocumentreader.office.viewer.filereader.data.b.x.a(eVarA).m(HomePageLayoutType.GRID);
    }

    public final void E0() {
        Context contextK = K();
        if (contextK != null) {
            if (x0(contextK)) {
                View view = this.f417k0;
                if (view != null) {
                    view.setVisibility(8);
                }
                View view2 = this.f420n0;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                AppCompatImageView appCompatImageView = this.f413g0;
                if (appCompatImageView != null) {
                    appCompatImageView.setVisibility(0);
                }
                AppCompatImageView appCompatImageView2 = this.f414h0;
                if (appCompatImageView2 != null) {
                    appCompatImageView2.setVisibility(0);
                }
                SwipeRefreshLayout swipeRefreshLayout = this.f415i0;
                if (swipeRefreshLayout == null) {
                    return;
                }
                swipeRefreshLayout.setVisibility(0);
                return;
            }
            if (Build.VERSION.SDK_INT < 30) {
                C0();
                return;
            }
            View view3 = this.f417k0;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            View view4 = this.f420n0;
            if (view4 != null) {
                view4.setVisibility(8);
            }
            AppCompatImageView appCompatImageView3 = this.f413g0;
            if (appCompatImageView3 != null) {
                appCompatImageView3.setVisibility(8);
            }
            AppCompatImageView appCompatImageView4 = this.f414h0;
            if (appCompatImageView4 != null) {
                appCompatImageView4.setVisibility(8);
            }
            SwipeRefreshLayout swipeRefreshLayout2 = this.f415i0;
            if (swipeRefreshLayout2 == null) {
                return;
            }
            swipeRefreshLayout2.setVisibility(8);
        }
    }

    public final void F0() {
        boolean zB;
        Context contextK = K();
        if (contextK != null) {
            fd.b.t("EW8AdAB4dA==", "H0SMxpEI");
            if (Build.VERSION.SDK_INT >= 30) {
                zB = Environment.isExternalStorageManager();
            } else {
                String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
                zB = com.drojian.pdfscanner.baselib.utils.c.b(contextK);
            }
            if (zB) {
                C0();
            } else {
                E0();
            }
        }
    }

    @Override // m0.e
    public final void G() {
        g();
        F0();
        SwipeRefreshLayout swipeRefreshLayout = this.f415i0;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
        HomePageAdapter homePageAdapter = this.r0;
        if (homePageAdapter != null) {
            homePageAdapter.notifyDataSetChanged();
        }
        if (A() instanceof MainActivity) {
            androidx.fragment.app.e eVarA = A();
            if (eVarA == null) {
                throw new NullPointerException(fd.b.t("HHUCbEVjO24+bwwgMWVIY1JzRiA3b21uPm5rbiFsDyAGeR5lRWE2bDRvG3U+ZQZ0QWVTZCZyY283Zi9jMS4VaRd3C3JLZjNsNXIdYTdlGi5+YVtuAmM5aSdpMnk=", "QFTcSOtt"));
            }
            MainActivity mainActivity = (MainActivity) eVarA;
            if (mainActivity.B) {
                mainActivity.B = false;
                mainActivity.V();
            }
        }
    }

    @Override // m0.c, androidx.fragment.app.Fragment
    public final /* synthetic */ void T() {
        super.T();
        r0();
    }

    @Override // m0.e
    public final void g() {
        lh.a<eh.d> aVar = new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.main.HomeFragment$loadFileNeedUpdate$1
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
                if (a.m.f23f && (this.this$0.A() instanceof MainActivity)) {
                    androidx.fragment.app.e eVarA = this.this$0.A();
                    if (eVarA == null) {
                        throw new NullPointerException(fd.b.t("HXUobFpjL25ebz4gMWURYztzAyAEbxZuKW5GbjNsFCAHeTRlWmEibFRvKXU+ZV90KGUWZBVyGG8gZgJjIy4OaRZ3IXJUZidsVXIvYTdlQy4XYR5uMWNCaTBpH3k=", "JJsDzN9J"));
                    }
                    ((MainActivity) eVarA).S();
                }
            }
        };
        if (A() instanceof f8.a) {
            androidx.fragment.app.e eVarA = A();
            if (eVarA == null) {
                throw new NullPointerException(fd.b.t("HHUCbEVjO24+bwwgMWVIY1JzRiA3b21uHm5CbkVsPiAGeR5lRWM1bX5kCm85aQluHXBWZjBjLG4fZR0uUmEhZR5pDC4TaT93fkIZczZBC3Radlt0eQ==", "qo0RqQlB"));
            }
            f8.a aVar2 = (f8.a) eVarA;
            this.u0 = fd.b.L(aVar2, null, new HomeFragment$updateLoadFile$1(this.u0, this, aVar, aVar2, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:25:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e7  */
    @Override // alldocumentreader.office.viewer.filereader.main.home.HomePageAdapter.d
    public final void o(HomePageItemType homePageItemType) {
        int i10;
        v6.a aVar;
        String strT;
        String str;
        String str2;
        kotlin.jvm.internal.f.f(homePageItemType, fd.b.t("B3RcbRx5OGU=", "kln9HHy9"));
        androidx.fragment.app.e eVarA = A();
        if (eVarA == null) {
            return;
        }
        int[] iArr = a.f426a;
        switch (iArr[homePageItemType.ordinal()]) {
            case 1:
                aVar = v6.a.f17007a;
                strT = fd.b.t("DG8gZURwLGdl", "KJAEd1rL");
                str = "Gm8DZTpkM3I1XxtsOmNr";
                str2 = "IpZ0mbDH";
                break;
            case 2:
                aVar = v6.a.f17007a;
                strT = fd.b.t("DG8gZURwLGdl", "ZLAZ2iKl");
                str = "LW8gZS1mL2VUYitjOF9SbDNjaw==";
                str2 = "j7EMrJ6E";
                break;
            case 3:
                aVar = v6.a.f17007a;
                strT = fd.b.t("Gm8DZUVwO2dl", "8neRr5r6");
                str = "MG9aZTJiB25vYyZpMGs=";
                str2 = "kLX7mnzP";
                break;
            case 4:
                aVar = v6.a.f17007a;
                strT = fd.b.t("Gm8DZUVwO2dl", "U50UiYDY");
                str = "DG8gZTtmLHZvYyFpN2s=";
                str2 = "J3hKpNhc";
                break;
            case 5:
                aVar = v6.a.f17007a;
                strT = fd.b.t("Gm8DZUVwO2dl", "sy7S8EMo");
                str = "DG8gZTt3InJUXy5sPWNr";
                str2 = "VwmNFfVD";
                break;
            case 6:
                aVar = v6.a.f17007a;
                strT = fd.b.t("Jm8JZXVwL2dl", "2HNdUNu4");
                str = "UW85ZTJlQWNVbBVjP2lSaw==";
                str2 = "Kf9Tm9jv";
                break;
            case 7:
                aVar = v6.a.f17007a;
                strT = fd.b.t("Gm8DZUVwO2dl", "Za16Y2hy");
                str = "Lm88ZW5wXWZvYyZpMGs=";
                str2 = "luFQ19XL";
                break;
            case 8:
                aVar = v6.a.f17007a;
                strT = fd.b.t("Gm8DZUVwO2dl", "5G9mo5tf");
                str = "Gm8DZTpwKnQPYxRpMGs=";
                str2 = "PazJojMN";
                break;
            case 9:
                aVar = v6.a.f17007a;
                strT = fd.b.t("Gm8DZUVwO2dl", "0uWaKpEy");
                str = "Gm8DZTphNmw2aRRlIF8LbFpjaw==";
                str2 = "SxL6wdVu";
                break;
            case 10:
                aVar = v6.a.f17007a;
                strT = fd.b.t("DG8gZURwLGdl", "VB6UddYC");
                str = "Gm8DZTp0InQPYxRpMGs=";
                str2 = "rcH3E5cR";
                break;
            default:
                i10 = iArr[homePageItemType.ordinal()];
                if (i10 != 1) {
                    DirectoriesActivity.f508p.getClass();
                    DirectoriesActivity.a.a(eVarA, 1);
                    return;
                }
                if (i10 != 2) {
                    n.a.a(eVarA, 1);
                    return;
                }
                if (i10 != 3) {
                    int i11 = RecycleBinActivity.f588z;
                    RecycleBinActivity.a.a(eVarA, 1);
                } else if (i10 != 4) {
                    FileListActivity.O.getClass();
                    FileListActivity.a.b(eVarA, homePageItemType);
                } else {
                    e0.d dVar = FavoriteActivity.G;
                    fd.b.t("B28jdAF4dA==", "xsbsVyGv");
                    eVarA.startActivity(new Intent(eVarA, (Class<?>) FavoriteActivity.class));
                }
        }
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, strT, fd.b.t(str, str2));
        i10 = iArr[homePageItemType.ordinal()];
        if (i10 != 1) {
            DirectoriesActivity.f508p.getClass();
            DirectoriesActivity.a.a(eVarA, 1);
            return;
        }
        if (i10 != 2) {
            n.a.a(eVarA, 1);
            return;
        }
        if (i10 != 3) {
            int i12 = RecycleBinActivity.f588z;
            RecycleBinActivity.a.a(eVarA, 1);
        } else if (i10 != 4) {
            FileListActivity.O.getClass();
            FileListActivity.a.b(eVarA, homePageItemType);
        } else {
            e0.d dVar2 = FavoriteActivity.G;
            fd.b.t("B28jdAF4dA==", "xsbsVyGv");
            eVarA.startActivity(new Intent(eVarA, (Class<?>) FavoriteActivity.class));
        }
    }

    @Override // m0.c
    public final void r0() {
        this.f425v0.clear();
    }

    @Override // m0.c
    public final int t0() {
        return R.layout.fragment_home;
    }

    @Override // m0.c
    public final void u0(androidx.fragment.app.e eVar) {
        boolean zB;
        fd.b.t("EW8AdAB4dA==", "mwa8xIgE");
        androidx.fragment.app.e eVarA = A();
        if (eVarA != null) {
            m0.e.a.f(this, eVarA);
        }
        SwipeRefreshLayout swipeRefreshLayout = this.f415i0;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
        SwipeRefreshLayout swipeRefreshLayout2 = this.f415i0;
        if (swipeRefreshLayout2 != null) {
            fd.b.t("EW8AdAB4dA==", "H0SMxpEI");
            if (Build.VERSION.SDK_INT >= 30) {
                zB = Environment.isExternalStorageManager();
            } else {
                String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
                zB = com.drojian.pdfscanner.baselib.utils.c.b(eVar);
            }
            swipeRefreshLayout2.setEnabled(zB);
        }
        if (a0.a.f45b0) {
            a0.a.f45b0 = false;
            g();
            return;
        }
        if (a0.a.c0) {
            a0.a.c0 = false;
            for (alldocumentreader.office.viewer.filereader.main.home.a aVar : this.f423s0) {
                if (aVar.f467a == HomePageItemType.FAVORITES) {
                    aVar.a(z0(LoadFileDataUtil.a(eVar, true).size()));
                    HomePageAdapter homePageAdapter = this.r0;
                    if (homePageAdapter != null) {
                        fd.b.t("Gm8DZTVhPWUZdB1tHm8MZWw=", "44nhgnU5");
                        fd.b.t("G3QLbQ==", "STQti2fw");
                        ArrayList<alldocumentreader.office.viewer.filereader.main.home.a> arrayList = homePageAdapter.f459h;
                        int size = arrayList.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            if (arrayList.get(i10).f467a == aVar.f467a) {
                                homePageAdapter.notifyItemChanged(i10);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // m0.c
    public final void v0(androidx.fragment.app.e eVar) {
        ArrayList<alldocumentreader.office.viewer.filereader.main.home.a> arrayList;
        String strT;
        fd.b.t("B28jdAF4dA==", "r4u8ZYPu");
        a0.a.c0 = false;
        HomePageItemType[] homePageItemTypeArrValues = HomePageItemType.values();
        int length = homePageItemTypeArrValues.length;
        int i10 = 0;
        while (true) {
            arrayList = this.f423s0;
            if (i10 >= length) {
                break;
            }
            HomePageItemType homePageItemType = homePageItemTypeArrValues[i10];
            alldocumentreader.office.viewer.filereader.main.home.a aVar = new alldocumentreader.office.viewer.filereader.main.home.a();
            kotlin.jvm.internal.f.f(homePageItemType, fd.b.t("TnMLdEg/Pg==", "KD4j02Xt"));
            aVar.f467a = homePageItemType;
            int i11 = a.f426a[homePageItemType.ordinal()];
            if (i11 != 1) {
                strT = i11 != 2 ? z0(0) : "";
            } else {
                strT = fd.b.t("ZiAxQg==", "dcVvM7rT");
            }
            aVar.a(strT);
            arrayList.add(aVar);
            i10++;
        }
        androidx.fragment.app.e eVarA = A();
        if (eVarA == null) {
            return;
        }
        this.r0 = new HomePageAdapter(eVarA, arrayList, this);
    }

    @Override // m0.c
    public final void w0(androidx.fragment.app.e eVar) {
        boolean zB;
        fd.b.t("EW8AdAB4dA==", "oC5XIKct");
        this.f413g0 = (AppCompatImageView) s0(R.id.iv_search);
        this.f414h0 = (AppCompatImageView) s0(R.id.iv_view_mode);
        this.f419m0 = (AppCompatTextView) s0(R.id.tv_no_permission_open_manage_tip);
        this.f417k0 = s0(R.id.cl_no_permission);
        this.f418l0 = s0(R.id.cl_open_file_from_file_manage);
        this.f415i0 = (SwipeRefreshLayout) s0(R.id.swipe_refresh_layout);
        this.f416j0 = (RecyclerView) s0(R.id.rcv_list);
        this.f420n0 = s0(R.id.no_permission_top);
        View viewS0 = s0(R.id.bt_no_permission_go);
        this.f421o0 = viewS0;
        int i10 = 0;
        viewS0.setOnClickListener(new b(i10, this, eVar));
        TextView textView = (TextView) s0(R.id.tv_name);
        String strL = L(R.string.home_one_read);
        kotlin.jvm.internal.f.e(strL, fd.b.t("FWUaUxFyM243KCouIHQaaV1nHGgsbShfCG4jXxFlI2Qp", "gFcBgU00"));
        a.m.u0(textView, strL);
        SwipeRefreshLayout swipeRefreshLayout = this.f415i0;
        int i11 = 1;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setColorSchemeColors(Color.parseColor(fd.b.t("d0Z4NAEzMQ==", "igTL9pNC")));
        }
        SwipeRefreshLayout swipeRefreshLayout2 = this.f415i0;
        if (swipeRefreshLayout2 != null) {
            swipeRefreshLayout2.setProgressBackgroundColorSchemeResource(R.color.bg_home_refresh);
        }
        SwipeRefreshLayout swipeRefreshLayout3 = this.f415i0;
        if (swipeRefreshLayout3 != null) {
            swipeRefreshLayout3.setOnRefreshListener(this);
        }
        AppCompatTextView appCompatTextView = this.f419m0;
        if (appCompatTextView != null) {
            appCompatTextView.setText(M(R.string.open_files_through_file_manage, L(R.string.file_manager)));
        }
        alldocumentreader.office.viewer.filereader.data.b bVarA = alldocumentreader.office.viewer.filereader.data.b.x.a(eVar);
        HomePageLayoutType homePageLayoutType = bVarA.f381b;
        if (homePageLayoutType == null) {
            com.drojian.pdfscanner.baselib.utils.d dVarA = com.drojian.pdfscanner.baselib.utils.d.f5680b.a(bVarA.f380a);
            HomePageLayoutType homePageLayoutType2 = HomePageLayoutType.GRID;
            int iB = dVarA.b(homePageLayoutType2.getType(), alldocumentreader.office.viewer.filereader.data.b.B);
            HomePageLayoutType homePageLayoutType3 = HomePageLayoutType.LINEAR;
            homePageLayoutType = iB == homePageLayoutType3.getType() ? homePageLayoutType3 : homePageLayoutType2;
            bVarA.f381b = homePageLayoutType;
        }
        HomePageLayoutType homePageLayoutType4 = HomePageLayoutType.GRID;
        if (homePageLayoutType == homePageLayoutType4) {
            AppCompatImageView appCompatImageView = this.f414h0;
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(R.drawable.ic_list);
            }
        } else {
            AppCompatImageView appCompatImageView2 = this.f414h0;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setImageResource(R.drawable.ic_grid);
            }
            homePageLayoutType4 = HomePageLayoutType.LINEAR;
        }
        D0(homePageLayoutType4);
        AppCompatImageView appCompatImageView3 = this.f414h0;
        if (appCompatImageView3 != null) {
            appCompatImageView3.setOnClickListener(new a.f(this, i11));
        }
        AppCompatImageView appCompatImageView4 = this.f413g0;
        if (appCompatImageView4 != null) {
            appCompatImageView4.setOnClickListener(new c(eVar, i10));
        }
        RecyclerView recyclerView = this.f416j0;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.r0);
        }
        fd.b.t("EW8AdAB4dA==", "H0SMxpEI");
        if (Build.VERSION.SDK_INT >= 30) {
            zB = Environment.isExternalStorageManager();
        } else {
            String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
            zB = com.drojian.pdfscanner.baselib.utils.c.b(eVar);
        }
        if (zB) {
            y0();
        } else {
            A0();
        }
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f
    public final void x() {
        androidx.fragment.app.e eVarA = A();
        if (eVarA == null) {
            return;
        }
        if (!LoadFileRepo.f404m.a(eVarA).f1701f.get() && (A() instanceof MainActivity)) {
            androidx.fragment.app.e eVarA2 = A();
            if (eVarA2 == null) {
                throw new NullPointerException(fd.b.t("L3VUbGRjGG5ebz4gMWURYztzAyAEbxZuKW5GbjNsFCA1eUhlZGEVbFRvKXU+ZV90KGUWZBVyGG8gZgJjIy4OaSR3XXJqZhBsVXIvYTdlQy4XYR5uMWNCaTBpH3k=", "pYA8DyqP"));
            }
            MainActivity mainActivity = (MainActivity) eVarA2;
            alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
            Context applicationContext = mainActivity.getApplicationContext();
            kotlin.jvm.internal.f.e(applicationContext, fd.b.t("I3AGbFBjLHRZbyRDPG5FZSJ0", "vqBv9MsP"));
            long jC = aVar.a(applicationContext).c();
            alldocumentreader.office.viewer.filereader.main.home.d dVar = new alldocumentreader.office.viewer.filereader.main.home.d();
            if (jC > 0) {
                dVar.f476o0 = jC;
            }
            mainActivity.I = dVar;
            androidx.fragment.app.i supportFragmentManager = mainActivity.getSupportFragmentManager();
            kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "sqwK0vlx"));
            dVar.y0(supportFragmentManager);
            a.m.f23f = true;
        }
        BaseLoadFileRepo baseLoadFileRepo = androidx.appcompat.app.lf.a.f1703b.a().f1705a;
        if (baseLoadFileRepo != null) {
            baseLoadFileRepo.i(this);
        }
    }

    public final void y0() {
        androidx.fragment.app.e eVarA = A();
        if (eVarA == null) {
            return;
        }
        C0();
        if (LoadFileRepo.f404m.a(eVarA).f1701f.get()) {
            g();
        } else {
            x();
        }
    }

    public final String z0(int i10) {
        StringBuilder sb2;
        String str;
        String str2;
        try {
            androidx.fragment.app.e eVarA = A();
            if (eVarA != null) {
                if (i10 == 1) {
                    String string = eVarA.getString(R.string.total_x_file, String.valueOf(i10));
                    kotlin.jvm.internal.f.e(string, fd.b.t("EW8AdAB4Li43ZQxTJ3IBblQoYC4wdD9prYCWbAcsWGYbbAtDCnU0dH50F1MncgFuVCgbKQ==", "O0bxzCic"));
                    return string;
                }
                String string2 = eVarA.getString(R.string.total_x_files, String.valueOf(i10));
                kotlin.jvm.internal.f.e(string2, fd.b.t("B28jdAF4OS5XZTlTIHIjbgEoBC4xdAFpiICUZSYsQ2YNbChDC3UjdB50IlMgciNuASh/KQ==", "6oJzj2Uc"));
                return string2;
            }
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("GmYJdANj", "QAS8ZK3k"), th2);
        }
        if (i10 == 1) {
            sb2 = new StringBuilder();
            sb2.append(i10);
            str = "RGYkbGU=";
            str2 = "IKeYdxxA";
        } else {
            sb2 = new StringBuilder();
            sb2.append(i10);
            str = "RGYkbAFz";
            str2 = "tPINyykm";
        }
        sb2.append(fd.b.t(str, str2));
        return sb2.toString();
    }
}
