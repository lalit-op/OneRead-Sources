package a;

import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.base.DebugAdActivity;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortOrderType;
import alldocumentreader.office.viewer.filereader.main.n;
import alldocumentreader.office.viewer.filereader.pages.FavoriteActivity;
import alldocumentreader.office.viewer.filereader.pages.FileListActivity;
import alldocumentreader.office.viewer.filereader.pages.RecentSelectActivity;
import alldocumentreader.office.viewer.filereader.pages.StorageActivity;
import alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog;
import alldocumentreader.office.viewer.filereader.pages.dialog.p;
import alldocumentreader.office.viewer.filereader.pages.dialog.y;
import alldocumentreader.office.viewer.filereader.test.TestFileUploadActivity;
import alldocumentreader.office.viewer.filereader.utils.debug.DebugActivity;
import alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity;
import alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity;
import alldocumentreader.office.viewer.filereader.viewer.wps.search.SearchHelper;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f13a = i10;
        this.f14b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Editable text;
        p.a aVar;
        String string;
        int i10;
        String str;
        String str2;
        int i11 = this.f13a;
        com.drojian.pdfscanner.baselib.utils.d.a aVar2 = com.drojian.pdfscanner.baselib.utils.d.f5680b;
        Object obj = this.f14b;
        switch (i11) {
            case 0:
                MainActivity mainActivity = (MainActivity) obj;
                MainActivity.a aVar3 = MainActivity.L;
                kotlin.jvm.internal.f.f(mainActivity, fd.b.t("BmgHc0Ew", "5FnndyRs"));
                mainActivity.Z(MainActivity.BottomTabType.TAB_SETTINGS, false);
                alldocumentreader.office.viewer.filereader.data.b bVarA = alldocumentreader.office.viewer.filereader.data.b.x.a(mainActivity);
                bVarA.f398u = Boolean.TRUE;
                com.drojian.pdfscanner.baselib.utils.d.e(aVar2.a(bVarA.f380a), alldocumentreader.office.viewer.filereader.data.b.Z, true);
                mainActivity.c0();
                return;
            case 1:
                n nVar = (n) obj;
                int i12 = n.f489m0;
                kotlin.jvm.internal.f.f(nVar, fd.b.t("BmgHc0Ew", "nG9a3tG7"));
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("F2V0", "GE4rJvNV"), fd.b.t("AWUadAxuPXMPbBluNHUJZ1ZfUWwqY2s=", "wWuv0FD5"));
                h.p pVar = new h.p();
                androidx.fragment.app.j jVarJ = nVar.J();
                kotlin.jvm.internal.f.e(jVarJ, fd.b.t("EWgHbAFGKGE3bR1uJ00JblJnV3I=", "M8FFv5wS"));
                pVar.y0(jVarJ);
                return;
            case 2:
                h.f fVar = (h.f) obj;
                int i13 = h.f.f11673l;
                kotlin.jvm.internal.f.f(fVar, fd.b.t("F2hec1Uw", "m3c7qprg"));
                fVar.dismiss();
                return;
            case 3:
                h.m mVar = (h.m) obj;
                int i14 = h.m.L;
                kotlin.jvm.internal.f.f(mVar, fd.b.t("EGgkc0Aw", "GbNwBjYY"));
                String strT = fd.b.t("FGUPdBByZQ==", "ZOl3Ze0X");
                String strConcat = fd.b.t("AmUsdBFyKF9DdS9tPXQVYwppNWtf", "2GG3ngDu").concat(mVar.l());
                fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
                kotlin.jvm.internal.f.f(strConcat, fd.b.t("G3QLbSxk", "LJW00fLs"));
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT, strConcat);
                if (mVar.D) {
                    mVar.H = true;
                    alldocumentreader.office.viewer.filereader.data.b.a aVar4 = alldocumentreader.office.viewer.filereader.data.b.x;
                    Activity activity = mVar.f11692k;
                    alldocumentreader.office.viewer.filereader.data.b bVarA2 = aVar4.a(activity);
                    bVarA2.f397s = -1;
                    aVar2.a(bVarA2.f380a).f(-1, alldocumentreader.office.viewer.filereader.data.b.X, false);
                    for (h.e eVar : mVar.f11696o) {
                        if (eVar.d) {
                            String strT2 = fd.b.t("FGUPdBByZQ==", "ikb5M6BU");
                            String str3 = fd.b.t("MGUudD1yHV9DdShtOnRudCNwEl8=", "x6VOHxl8") + eVar.f11670a;
                            fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
                            kotlin.jvm.internal.f.f(str3, fd.b.t("G3QLbSxk", "LJW00fLs"));
                            i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT2, str3);
                        }
                    }
                    if (mVar.C) {
                        Activity activity2 = mVar.f11692k;
                        String strT3 = fd.b.t("E2wCcgBhPmUiZh1lN2IJY1hAVW0iaSEuN29t", "T7Weq5da");
                        String string2 = activity.getString(R.string.fb_feedback_email_title, activity.getString(R.string.app_name));
                        kotlin.jvm.internal.f.e(string2, fd.b.t("E2MaaRNpLnl+Zx10AHQaaV1nGlJtczlyloD1dEFpNGdaUkBzEXIzbjcuGXAjXwZhXmUbKQ==", "tS3ZNHEP"));
                        StringBuilder sb2 = new StringBuilder();
                        AppCompatEditText appCompatEditText = mVar.t;
                        sb2.append((appCompatEditText == null || (text = appCompatEditText.getText()) == null) ? null : text.toString());
                        sb2.append(fd.b.t("Qwp/VBhnbk5Vd2pGNmFFdShl", "HUIuyTTP"));
                        rb.a.f0(activity2, strT3, string2, sb2.toString(), null, null);
                    }
                    mVar.dismiss();
                    boolean z10 = mVar.C;
                    int i15 = mVar.f11693l;
                    if (!z10) {
                        h.m.b bVar = mVar.f11694m;
                        if (bVar != null) {
                            bVar.a(i15);
                            return;
                        }
                        return;
                    }
                    if (i15 == 3) {
                        a0.a.f61k0 = true;
                        return;
                    } else {
                        a0.a.f63l0 = Integer.valueOf(i15);
                        a0.a.f59j0 = true;
                        return;
                    }
                }
                return;
            case 4:
                FavoriteActivity favoriteActivity = (FavoriteActivity) obj;
                e0.d dVar = FavoriteActivity.G;
                kotlin.jvm.internal.f.f(favoriteActivity, fd.b.t("EGgkc0Aw", "BpdNhyG6"));
                m.F(11, 20);
                alldocumentreader.office.viewer.filereader.pages.list.f fVar2 = favoriteActivity.x;
                if (fVar2 != null) {
                    fVar2.n(true, null);
                }
                favoriteActivity.W(true);
                return;
            case 5:
                FileListActivity fileListActivity = (FileListActivity) obj;
                FileListActivity.a aVar5 = FileListActivity.O;
                kotlin.jvm.internal.f.f(fileListActivity, fd.b.t("BmgHc0Ew", "l5MrMeco"));
                m.F(fileListActivity.f560z, 20);
                alldocumentreader.office.viewer.filereader.pages.list.i iVar = fileListActivity.A;
                if (iVar != null) {
                    iVar.n(true, null);
                }
                fileListActivity.Y(true);
                return;
            case 6:
                RecentSelectActivity recentSelectActivity = (RecentSelectActivity) obj;
                RecentSelectActivity.a aVar6 = RecentSelectActivity.D;
                kotlin.jvm.internal.f.f(recentSelectActivity, fd.b.t("BmgHc0Ew", "RUJ5eA3o"));
                m.F(10, 22);
                g.a aVar7 = recentSelectActivity.f584v;
                if (aVar7 != null) {
                    ArrayList<e0.d> arrayListH = aVar7.h();
                    i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, j.i("G3QLbSxk", "0lx9qZJL", "AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), fd.b.t("FGkCZTpkP2w1dB1fIGgHd2xjWm8sc2U=", "0KactYKx"));
                    fd.b.t("BWM5aRJpOXk=", "PVxpMrMV");
                    fd.b.t("FGkCZShvPmU8TBFzdA==", "0kl7S9q8");
                    fd.b.t("DmkqdFJuD3I=", "ItbY7jtu");
                    int i16 = alldocumentreader.office.viewer.filereader.pages.dialog.i.q0;
                    alldocumentreader.office.viewer.filereader.pages.dialog.i iVarA = alldocumentreader.office.viewer.filereader.pages.dialog.i.a.a(arrayListH, recentSelectActivity);
                    androidx.fragment.app.i supportFragmentManager = recentSelectActivity.getSupportFragmentManager();
                    kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("E2MaaRNpLnl+cw1wI28adHVyU2cuZSN0eGFcYSBlcg==", "52G891iY"));
                    iVarA.y0(supportFragmentManager);
                    return;
                }
                return;
            case 7:
                StorageActivity storageActivity = (StorageActivity) obj;
                StorageActivity.a aVar8 = StorageActivity.f612w;
                kotlin.jvm.internal.f.f(storageActivity, fd.b.t("Jmgec2Aw", "9oRwDxMj"));
                storageActivity.finish();
                return;
            case 8:
                FileMoreBottomDialog fileMoreBottomDialog = (FileMoreBottomDialog) obj;
                int i17 = FileMoreBottomDialog.f635n;
                kotlin.jvm.internal.f.f(fileMoreBottomDialog, fd.b.t("EGgkc0Aw", "64RZRAc8"));
                fileMoreBottomDialog.f638m.c(fileMoreBottomDialog.f637l);
                fileMoreBottomDialog.dismiss();
                return;
            case 9:
                p pVar2 = (p) obj;
                int i18 = p.f681o0;
                kotlin.jvm.internal.f.f(pVar2, fd.b.t("BmgHc0Ew", "fia3hnUy"));
                List<e0.d> list = pVar2.f682l0;
                if (list != null && (aVar = pVar2.f683m0) != null) {
                    aVar.B(list);
                }
                pVar2.u0();
                return;
            case 10:
                y yVar = (y) obj;
                int i19 = y.F;
                kotlin.jvm.internal.f.f(yVar, fd.b.t("EGgkc0Aw", "zLcvnzKc"));
                yVar.B = SortOrderType.ASCENDING;
                yVar.l();
                return;
            case 11:
                alldocumentreader.office.viewer.filereader.permission.a aVar9 = (alldocumentreader.office.viewer.filereader.permission.a) obj;
                int i20 = alldocumentreader.office.viewer.filereader.permission.a.f914l;
                kotlin.jvm.internal.f.f(aVar9, fd.b.t("EGgkc0Aw", "ZcBDvo2P"));
                m.f20b = true;
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("E24KcgxvPiBhMVhwNnIFaUBzW29u", "LU1R5ETp"), fd.b.t("AmUcbQxzKWk/bicxYl8JbF9vRV8gbCRjaw==", "QW4VYSzE"));
                aVar9.f915k.a();
                aVar9.dismiss();
                return;
            case 12:
                l.b bVar2 = (l.b) obj;
                int i21 = l.b.f13673o;
                kotlin.jvm.internal.f.f(bVar2, fd.b.t("BmgHc0Ew", "Ej5C1nR6"));
                bVar2.dismiss();
                return;
            case 13:
                TestFileUploadActivity testFileUploadActivity = (TestFileUploadActivity) obj;
                int i22 = TestFileUploadActivity.f955b;
                kotlin.jvm.internal.f.f(testFileUploadActivity, fd.b.t("BmgHc0Ew", "DZXIiMd5"));
                String str4 = fd.b.f11331e;
                Context applicationContext = testFileUploadActivity.getApplicationContext();
                kotlin.jvm.internal.f.e(applicationContext, fd.b.t("WHAbbCFjN3RZbyRDPG5FZSJ0", "Pt9kHVhW"));
                rb.a.m(applicationContext, str4);
                return;
            case 14:
                DebugActivity debugActivity = (DebugActivity) obj;
                int i23 = DebugActivity.f959c;
                kotlin.jvm.internal.f.f(debugActivity, fd.b.t("EGgkc0Aw", "MmCPxmUy"));
                DebugAdActivity.f337m.getClass();
                fd.b.t("EW8AdAB4dA==", "BwiXPT5E");
                debugActivity.startActivity(new Intent(debugActivity, (Class<?>) DebugAdActivity.class));
                return;
            case 15:
                alldocumentreader.office.viewer.filereader.utils.debug.g gVar = (alldocumentreader.office.viewer.filereader.utils.debug.g) obj;
                int i24 = alldocumentreader.office.viewer.filereader.utils.debug.g.f990s0;
                kotlin.jvm.internal.f.f(gVar, fd.b.t("EGgkc0Aw", "mCILdFCG"));
                gVar.u0();
                return;
            case 16:
                BaseViewerActivity baseViewerActivity = (BaseViewerActivity) obj;
                String str5 = BaseViewerActivity.f1185g0;
                kotlin.jvm.internal.f.f(baseViewerActivity, fd.b.t("EGgkc0Aw", "FAslZDmD"));
                boolean z11 = !baseViewerActivity.Z();
                int i25 = BaseViewerActivity.a.f1210b[baseViewerActivity.O.ordinal()];
                if (i25 == 1) {
                    alldocumentreader.office.viewer.filereader.data.b bVarA3 = alldocumentreader.office.viewer.filereader.data.b.x.a(baseViewerActivity);
                    bVarA3.f389k = Boolean.valueOf(z11);
                    com.drojian.pdfscanner.baselib.utils.d.e(aVar2.a(bVarA3.f380a), alldocumentreader.office.viewer.filereader.data.b.K, z11);
                } else if (i25 == 2) {
                    alldocumentreader.office.viewer.filereader.data.b bVarA4 = alldocumentreader.office.viewer.filereader.data.b.x.a(baseViewerActivity);
                    bVarA4.f390l = Boolean.valueOf(z11);
                    com.drojian.pdfscanner.baselib.utils.d.e(aVar2.a(bVarA4.f380a), alldocumentreader.office.viewer.filereader.data.b.L, z11);
                } else if (i25 == 3) {
                    alldocumentreader.office.viewer.filereader.data.b bVarA5 = alldocumentreader.office.viewer.filereader.data.b.x.a(baseViewerActivity);
                    bVarA5.f392n = Boolean.valueOf(z11);
                    com.drojian.pdfscanner.baselib.utils.d.e(aVar2.a(bVarA5.f380a), alldocumentreader.office.viewer.filereader.data.b.N, z11);
                } else if (i25 != 4) {
                    alldocumentreader.office.viewer.filereader.data.b bVarA6 = alldocumentreader.office.viewer.filereader.data.b.x.a(baseViewerActivity);
                    bVarA6.f391m = Boolean.valueOf(z11);
                    com.drojian.pdfscanner.baselib.utils.d.e(aVar2.a(bVarA6.f380a), alldocumentreader.office.viewer.filereader.data.b.M, z11);
                } else {
                    alldocumentreader.office.viewer.filereader.data.b bVarA7 = alldocumentreader.office.viewer.filereader.data.b.x.a(baseViewerActivity);
                    bVarA7.f393o = Boolean.valueOf(z11);
                    com.drojian.pdfscanner.baselib.utils.d.e(aVar2.a(bVarA7.f380a), alldocumentreader.office.viewer.filereader.data.b.O, z11);
                }
                baseViewerActivity.q0();
                baseViewerActivity.p0();
                baseViewerActivity.U();
                if (baseViewerActivity.Z()) {
                    string = baseViewerActivity.getString(R.string.invert_color_on_off_x, baseViewerActivity.getString(R.string.samsung_on));
                    kotlin.jvm.internal.f.e(string, fd.b.t("A2U5UxByJG5XKB8uJ3Q4aQhneGksdhZypoDsaQFneVJKczlyDW4qLkNhIHMhbi1fCW5/KQ==", "TCoADJoQ"));
                    i10 = R.drawable.ic_invert_color_on;
                } else {
                    string = baseViewerActivity.getString(R.string.invert_color_on_off_x, baseViewerActivity.getString(R.string.samsung_off));
                    kotlin.jvm.internal.f.e(string, fd.b.t("FWUaUxFyM243KCouIHQaaV1nHGktdihygICfbgIoai4BdBxpC2d0czFtC3U9ZzdvVWYbKQ==", "b9e8SHic"));
                    i10 = R.drawable.ic_invert_color_off;
                }
                baseViewerActivity.j0(i10, string);
                v6.a aVar10 = v6.a.f17007a;
                String strT4 = fd.b.t("FHIodg1ldw==", "ZefQ31UE");
                StringBuilder sb3 = new StringBuilder();
                sb3.append(fd.b.t("EmkodztpI3ZVcjlfN2wjYw1f", "2jm2JMTU"));
                boolean Z = baseViewerActivity.Z();
                if (Z) {
                    str = "AGE/aw==";
                    str2 = "rGVRtDIt";
                } else {
                    if (Z) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "HmkJaHQ=";
                    str2 = "VxESVsNW";
                }
                sb3.append(fd.b.t(str, str2));
                sb3.append('_');
                sb3.append(baseViewerActivity.W());
                i.n("AGUrYRFsdA==", "kgPGMxTv", aVar10, strT4, sb3.toString());
                return;
            case 17:
                s.a aVar11 = (s.a) obj;
                int i26 = s.a.f15898n;
                kotlin.jvm.internal.f.f(aVar11, fd.b.t("Q2gdcx0w", "fn7t9WqR"));
                aVar11.f15899k.onCancel();
                aVar11.dismiss();
                return;
            case 18:
                s.h hVar = (s.h) obj;
                int i27 = s.h.f15920n0;
                kotlin.jvm.internal.f.f(hVar, fd.b.t("EGgkc0Aw", "NJOUXcfF"));
                hVar.u0();
                return;
            case 19:
                s.l lVar = (s.l) obj;
                int i28 = s.l.C;
                kotlin.jvm.internal.f.f(lVar, fd.b.t("QmgYc2Uw", "RW6qABz4"));
                lVar.f15936q.a(lVar.f15935p);
                lVar.dismiss();
                return;
            case 20:
                w.b bVar3 = (w.b) obj;
                int i29 = w.b.f17327s0;
                kotlin.jvm.internal.f.f(bVar3, fd.b.t("BmgHc0Ew", "ISQL3ZxD"));
                w.b.a aVar12 = bVar3.f17332p0;
                if (aVar12 != null) {
                    aVar12.a();
                }
                bVar3.u0();
                return;
            case 21:
                WPSViewerActivity wPSViewerActivity = (WPSViewerActivity) obj;
                int i30 = WPSViewerActivity.O0;
                kotlin.jvm.internal.f.f(wPSViewerActivity, fd.b.t("EGgkc0Aw", "2mZXr3e2"));
                wPSViewerActivity.n(false);
                return;
            case 22:
                SearchHelper searchHelper = (SearchHelper) obj;
                kotlin.jvm.internal.f.f(searchHelper, fd.b.t("BmgHc0Ew", "WlFW5pu6"));
                searchHelper.d();
                alldocumentreader.office.viewer.filereader.pages.list.c cVar = searchHelper.f1565q;
                if (cVar != null) {
                    searchHelper.f1562n.removeCallbacks(cVar);
                    searchHelper.f1565q = null;
                }
                searchHelper.h();
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("FHIodg1ldw==", "IsKeNTRu"), fd.b.t("BGkLdzpzP2EiYxBsPGEMX1BsXXNl", "FfacaQuQ"));
                return;
            case 23:
                g0.b this$0 = (g0.b) obj;
                int i31 = g0.b.t;
                kotlin.jvm.internal.f.f(this$0, "this$0");
                h0.c cVar2 = this$0.f11398k;
                if (cVar2 != null) {
                    if (this$0.P().f12260c && cVar2.b().size() < 1) {
                        ImageView imageView = this$0.f11395h;
                        if (imageView != null) {
                            imageView.setVisibility(0);
                        }
                        TextView textView = this$0.f11394g;
                        if (textView == null) {
                            return;
                        }
                        textView.setVisibility(0);
                        return;
                    }
                    g0.c.a aVar13 = g0.c.f11409b;
                    g0.c cVar3 = g0.c.f11410c;
                    if (cVar3 == null) {
                        synchronized (aVar13) {
                            cVar3 = g0.c.f11410c;
                            if (cVar3 == null) {
                                cVar3 = new g0.c();
                                g0.c.f11410c = cVar3;
                            }
                            break;
                        }
                    }
                    k0.a aVar14 = cVar3.f11411a;
                    if (aVar14 != null) {
                        aVar14.a(5);
                    }
                    this$0.P().getClass();
                    EditText editText = this$0.f11392e;
                    String strValueOf = String.valueOf(editText != null ? editText.getText() : null);
                    h0.c cVar4 = this$0.f11398k;
                    this$0.Q(strValueOf, cVar4 != null ? cVar4.b() : null, this$0.f11404q);
                    return;
                }
                return;
            default:
                ((com.my.target.d) obj).a(view);
                return;
        }
    }
}
