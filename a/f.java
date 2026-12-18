package a;

import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortOrderType;
import alldocumentreader.office.viewer.filereader.main.HomeFragment;
import alldocumentreader.office.viewer.filereader.main.RecentFragment;
import alldocumentreader.office.viewer.filereader.main.home.HomePageAdapter;
import alldocumentreader.office.viewer.filereader.main.home.HomePageLayoutType;
import alldocumentreader.office.viewer.filereader.main.n;
import alldocumentreader.office.viewer.filereader.pages.DirectoriesActivity;
import alldocumentreader.office.viewer.filereader.pages.FavoriteActivity;
import alldocumentreader.office.viewer.filereader.pages.FileSearchActivity;
import alldocumentreader.office.viewer.filereader.pages.RecentSelectActivity;
import alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog;
import alldocumentreader.office.viewer.filereader.pages.dialog.o;
import alldocumentreader.office.viewer.filereader.pages.dialog.u;
import alldocumentreader.office.viewer.filereader.pages.dialog.y;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import alldocumentreader.office.viewer.filereader.splash.SplashActivity;
import alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity;
import alldocumentreader.office.viewer.filereader.viewer.wps.search.SearchHelper;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import com.my.target.s0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f11a = i10;
        this.f12b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Editable text;
        String string;
        com.drojian.pdfscanner.baselib.utils.d.a aVar = com.drojian.pdfscanner.baselib.utils.d.f5680b;
        int i10 = this.f11a;
        String str = "";
        boolean z10 = false;
        Object obj = this.f12b;
        switch (i10) {
            case 0:
                MainActivity mainActivity = (MainActivity) obj;
                MainActivity.a aVar2 = MainActivity.L;
                kotlin.jvm.internal.f.f(mainActivity, fd.b.t("BmgHc0Ew", "GIaeiY6t"));
                mainActivity.Z(MainActivity.BottomTabType.TAB_RECENT, false);
                break;
            case 1:
                HomeFragment homeFragment = (HomeFragment) obj;
                int i11 = HomeFragment.f412w0;
                kotlin.jvm.internal.f.f(homeFragment, fd.b.t("BmgHc0Ew", "AJ5971za"));
                HomePageAdapter homePageAdapter = homeFragment.r0;
                HomePageLayoutType homePageLayoutType = homePageAdapter != null ? homePageAdapter.f462k : null;
                HomePageLayoutType homePageLayoutType2 = HomePageLayoutType.GRID;
                v6.a aVar3 = v6.a.f17007a;
                if (homePageLayoutType == homePageLayoutType2) {
                    i.n("AGUrYRFsdA==", "kgPGMxTv", aVar3, fd.b.t("JW9aZVlwFGdl", "mAM7yuey"), fd.b.t("Gm8DZTp2M2UnXxtsOmMDX19pQXQ=", "4cxqhoR5"));
                    AppCompatImageView appCompatImageView = homeFragment.f414h0;
                    if (appCompatImageView != null) {
                        appCompatImageView.setImageResource(R.drawable.ic_grid);
                    }
                    homePageLayoutType2 = HomePageLayoutType.LINEAR;
                } else {
                    i.n("AGUrYRFsdA==", "kgPGMxTv", aVar3, fd.b.t("Gm8DZUVwO2dl", "x0pNmcS3"), fd.b.t("Gm8DZTp2M2UnXxtsOmMDX1RyW2Q=", "kS3R8S1y"));
                    AppCompatImageView appCompatImageView2 = homeFragment.f414h0;
                    if (appCompatImageView2 != null) {
                        appCompatImageView2.setImageResource(R.drawable.ic_list);
                    }
                }
                homeFragment.D0(homePageLayoutType2);
                break;
            case 2:
                RecentFragment recentFragment = (RecentFragment) obj;
                int i12 = RecentFragment.f429s0;
                kotlin.jvm.internal.f.f(recentFragment, fd.b.t("BmgHc0Ew", "IGA5LgG3"));
                androidx.fragment.app.e eVarA = recentFragment.A();
                if (eVarA != null) {
                    FileSearchActivity.a.b(FileSearchActivity.f563w, eVarA);
                }
                break;
            case 3:
                n nVar = (n) obj;
                int i13 = n.f489m0;
                kotlin.jvm.internal.f.f(nVar, fd.b.t("H2gmc1ww", "cxkOxM27"));
                androidx.fragment.app.e eVarA2 = nVar.A();
                if (eVarA2 != null) {
                    alldocumentreader.office.viewer.filereader.data.b.a aVar4 = alldocumentreader.office.viewer.filereader.data.b.x;
                    boolean zG = true ^ aVar4.a(eVarA2).g();
                    com.drojian.pdfscanner.baselib.utils.d.e(aVar.a(aVar4.a(eVarA2).f380a), alldocumentreader.office.viewer.filereader.data.b.W, zG);
                    AppCompatImageView appCompatImageView3 = view instanceof AppCompatImageView ? (AppCompatImageView) view : null;
                    if (appCompatImageView3 != null) {
                        appCompatImageView3.setImageResource(zG ? R.drawable.ic_switch_open : R.drawable.ic_switch_close);
                    }
                    if (zG) {
                        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("QGV0", "tC3nR9qp"), fd.b.t("F2U5dA1uKnNvayhlJF8ubwhl", "joovPNkA"));
                    }
                }
                break;
            case 4:
                h.f fVar = (h.f) obj;
                int i14 = h.f.f11673l;
                kotlin.jvm.internal.f.f(fVar, fd.b.t("EGgkc0Aw", "ztJNbOYJ"));
                fVar.dismiss();
                break;
            case 5:
                h.m mVar = (h.m) obj;
                int i15 = h.m.L;
                kotlin.jvm.internal.f.f(mVar, fd.b.t("BmgHc0Ew", "aBp6Cmmg"));
                mVar.G = true;
                mVar.dismiss();
                h.m.b bVar = mVar.f11694m;
                if (bVar != null) {
                    bVar.b();
                }
                break;
            case 6:
                DirectoriesActivity directoriesActivity = (DirectoriesActivity) obj;
                DirectoriesActivity.a aVar5 = DirectoriesActivity.f508p;
                kotlin.jvm.internal.f.f(directoriesActivity, fd.b.t("A2gQc0gw", "Izwyl9Ku"));
                FileSearchActivity.a.b(FileSearchActivity.f563w, directoriesActivity);
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("AmkhZURkJHJVYzlvJmkvcw==", "YN1X3z8i"), fd.b.t("FmkcZQZ0NXI5ZQtfIGUJclBobWMvaS5r", "i0hQ0a96"));
                break;
            case 7:
                FavoriteActivity favoriteActivity = (FavoriteActivity) obj;
                e0.d dVar = FavoriteActivity.G;
                kotlin.jvm.internal.f.f(favoriteActivity, fd.b.t("TWgBc0Mw", "kt9hgj6e"));
                alldocumentreader.office.viewer.filereader.pages.list.f fVar2 = favoriteActivity.x;
                if (fVar2 != null && fVar2.j()) {
                    z10 = true;
                }
                if (z10) {
                    alldocumentreader.office.viewer.filereader.pages.list.f fVar3 = favoriteActivity.x;
                    if (fVar3 != null) {
                        fVar3.e();
                    }
                } else {
                    m.F(11, 21);
                    alldocumentreader.office.viewer.filereader.pages.list.f fVar4 = favoriteActivity.x;
                    if (fVar4 != null) {
                        fVar4.m();
                    }
                }
                favoriteActivity.W(true);
                break;
            case 8:
                FileSearchActivity fileSearchActivity = (FileSearchActivity) obj;
                FileSearchActivity.a aVar6 = FileSearchActivity.f563w;
                kotlin.jvm.internal.f.f(fileSearchActivity, fd.b.t("P2gsc0ww", "V8KEhA3H"));
                EditText editText = fileSearchActivity.f564m;
                if (editText != null) {
                    editText.setText("");
                }
                fileSearchActivity.S();
                EditText editText2 = fileSearchActivity.f564m;
                if (editText2 != null) {
                    editText2.postDelayed(new c(fileSearchActivity, 3), 300L);
                }
                break;
            case 9:
                RecentSelectActivity recentSelectActivity = (RecentSelectActivity) obj;
                RecentSelectActivity.a aVar7 = RecentSelectActivity.D;
                kotlin.jvm.internal.f.f(recentSelectActivity, fd.b.t("BWhac0Ew", "lLq3etWj"));
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("KXUhdA1wIWUQYyVvPWNl", "2exujV8L"), fd.b.t("EWgBbxZlBXI1bRd2Nl8LbFpjaw==", "7ArNTHP5"));
                g.a aVar8 = recentSelectActivity.f584v;
                if (aVar8 != null) {
                    ProcessFileUtil.n(recentSelectActivity, aVar8.h(), recentSelectActivity);
                }
                break;
            case 10:
                FileMoreBottomDialog fileMoreBottomDialog = (FileMoreBottomDialog) obj;
                int i16 = FileMoreBottomDialog.f635n;
                kotlin.jvm.internal.f.f(fileMoreBottomDialog, fd.b.t("EGgkc0Aw", "oPfQpAWK"));
                fileMoreBottomDialog.f638m.b(fileMoreBottomDialog.f637l);
                fileMoreBottomDialog.dismiss();
                break;
            case 11:
                o oVar = (o) obj;
                int i17 = o.f677o0;
                kotlin.jvm.internal.f.f(oVar, fd.b.t("EGgkc0Aw", "ubPX8F3j"));
                oVar.u0();
                break;
            case 12:
                u uVar = (u) obj;
                int i18 = u.f706v0;
                kotlin.jvm.internal.f.f(uVar, fd.b.t("BmgHc0Ew", "C01m6Yrh"));
                AppCompatEditText appCompatEditText = uVar.f707l0;
                if (appCompatEditText != null) {
                    appCompatEditText.setText("");
                }
                break;
            case 13:
                y yVar = (y) obj;
                int i19 = y.F;
                kotlin.jvm.internal.f.f(yVar, fd.b.t("BmgHc0Ew", "5aPpMas5"));
                yVar.B = SortOrderType.DESCENDING;
                yVar.l();
                break;
            case 14:
                alldocumentreader.office.viewer.filereader.pages.list.f fVar5 = (alldocumentreader.office.viewer.filereader.pages.list.f) obj;
                kotlin.jvm.internal.f.f(fVar5, fd.b.t("R2gCc2Ew", "Aq3kEqfB"));
                fVar5.t = false;
                alldocumentreader.office.viewer.filereader.data.b bVarA = alldocumentreader.office.viewer.filereader.data.b.x.a(fVar5.f824r);
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j10 = rb.a.f15849z;
                if (jCurrentTimeMillis <= j10) {
                    jCurrentTimeMillis = 1 + j10;
                }
                rb.a.f15849z = jCurrentTimeMillis;
                com.drojian.pdfscanner.baselib.utils.d.g(aVar.a(bVarA.f380a), alldocumentreader.office.viewer.filereader.data.b.D, jCurrentTimeMillis);
                fVar5.b();
                break;
            case 15:
                alldocumentreader.office.viewer.filereader.permission.a aVar9 = (alldocumentreader.office.viewer.filereader.permission.a) obj;
                int i20 = alldocumentreader.office.viewer.filereader.permission.a.f914l;
                kotlin.jvm.internal.f.f(aVar9, fd.b.t("EGgkc0Aw", "1yZIXuuy"));
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("DW4ochlvKyABMWpwNnJcaSlzHm9u", "qslLpOrh"), fd.b.t("AmUcbQxzKWk/bidjP28bZWxjXmkgaw==", "LAM5zDCw"));
                aVar9.f915k.q();
                aVar9.dismiss();
                break;
            case 16:
                SplashActivity splashActivity = (SplashActivity) obj;
                int i21 = SplashActivity.D;
                kotlin.jvm.internal.f.f(splashActivity, fd.b.t("EGgkc0Aw", "DojBzz8M"));
                splashActivity.W();
                break;
            case 17:
                BaseViewerActivity baseViewerActivity = (BaseViewerActivity) obj;
                String str2 = BaseViewerActivity.f1185g0;
                kotlin.jvm.internal.f.f(baseViewerActivity, fd.b.t("EGgkc0Aw", "J4kM3gli"));
                if (baseViewerActivity.getResources().getConfiguration().orientation == 2) {
                    baseViewerActivity.setRequestedOrientation(1);
                } else if (baseViewerActivity.getResources().getConfiguration().orientation == 1) {
                    i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("AnILdgxldw==", "3yDAy60I"), fd.b.t("EmkodztoInJZeiJuIGEmXwVsP2MpXw==", "FNtebVzX").concat(baseViewerActivity.W()));
                    baseViewerActivity.setRequestedOrientation(0);
                }
                break;
            case 18:
                s.a aVar10 = (s.a) obj;
                int i22 = s.a.f15898n;
                kotlin.jvm.internal.f.f(aVar10, fd.b.t("PWgcc1Iw", "sqIuv74w"));
                aVar10.f15899k.b();
                aVar10.dismiss();
                break;
            case 19:
                s.l lVar = (s.l) obj;
                int i23 = s.l.C;
                kotlin.jvm.internal.f.f(lVar, fd.b.t("BmgHc0Ew", "aAb8hJKg"));
                lVar.f15936q.c(lVar.f15935p);
                lVar.dismiss();
                break;
            case 20:
                w.b bVar2 = (w.b) obj;
                int i24 = w.b.f17327s0;
                kotlin.jvm.internal.f.f(bVar2, fd.b.t("EGgkc0Aw", "UtoK6WVy"));
                AppCompatEditText appCompatEditText2 = bVar2.f17328l0;
                if (appCompatEditText2 != null && (text = appCompatEditText2.getText()) != null && (string = text.toString()) != null) {
                    str = string;
                }
                w.b.a aVar11 = bVar2.f17332p0;
                if (aVar11 != null) {
                    aVar11.b(str);
                }
                break;
            case 21:
                SearchHelper.b((SearchHelper) obj);
                break;
            case 22:
                g0.b this$0 = (g0.b) obj;
                int i25 = g0.b.t;
                kotlin.jvm.internal.f.f(this$0, "this$0");
                this$0.finish();
                break;
            default:
                ((s0) obj).a(view);
                break;
        }
    }
}
