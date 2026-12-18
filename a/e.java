package a;

import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortContentType;
import alldocumentreader.office.viewer.filereader.main.RecentFragment;
import alldocumentreader.office.viewer.filereader.pages.DirectoriesActivity;
import alldocumentreader.office.viewer.filereader.pages.FaqActivity;
import alldocumentreader.office.viewer.filereader.pages.FavoriteActivity;
import alldocumentreader.office.viewer.filereader.pages.FileSearchActivity;
import alldocumentreader.office.viewer.filereader.pages.RecentSelectActivity;
import alldocumentreader.office.viewer.filereader.pages.dialog.o;
import alldocumentreader.office.viewer.filereader.pages.dialog.r;
import alldocumentreader.office.viewer.filereader.pages.dialog.y;
import alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity;
import alldocumentreader.office.viewer.filereader.viewer.notsupport.NotSupportFileActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity;
import alldocumentreader.office.viewer.filereader.viewer.wps.search.SearchHelper;
import android.graphics.RectF;
import android.os.Handler;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.my.target.h7;
import com.my.target.s;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f9a = i10;
        this.f10b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        o.a aVar;
        RectF[] rectFArr;
        int length;
        int i10 = this.f9a;
        int i11 = 0;
        Object obj = this.f10b;
        switch (i10) {
            case 0:
                MainActivity mainActivity = (MainActivity) obj;
                MainActivity.a aVar2 = MainActivity.L;
                kotlin.jvm.internal.f.f(mainActivity, fd.b.t("BmgHc0Ew", "7UzSlE2y"));
                mainActivity.Z(MainActivity.BottomTabType.TAB_HOME, false);
                break;
            case 1:
                RecentFragment recentFragment = (RecentFragment) obj;
                int i12 = RecentFragment.f429s0;
                kotlin.jvm.internal.f.f(recentFragment, fd.b.t("BmgHc0Ew", "wfZRtn0m"));
                androidx.fragment.app.e eVarA = recentFragment.A();
                if (eVarA != null) {
                    RecentSelectActivity.D.getClass();
                    RecentSelectActivity.a.a(eVarA, null);
                }
                break;
            case 2:
                h.m mVar = (h.m) obj;
                int i13 = h.m.L;
                kotlin.jvm.internal.f.f(mVar, fd.b.t("NmgGc0ww", "qbBohu98"));
                mVar.dismiss();
                break;
            case 3:
                DirectoriesActivity directoriesActivity = (DirectoriesActivity) obj;
                DirectoriesActivity.a aVar3 = DirectoriesActivity.f508p;
                kotlin.jvm.internal.f.f(directoriesActivity, fd.b.t("PWgnc3Aw", "H2INTV1T"));
                directoriesActivity.finish();
                break;
            case 4:
                FaqActivity faqActivity = (FaqActivity) obj;
                FaqActivity.a aVar4 = FaqActivity.f520q;
                kotlin.jvm.internal.f.f(faqActivity, fd.b.t("BmgHc0Ew", "aXcNL4YW"));
                String strT = fd.b.t("AmE8XwJlLHRFcihfN2wjY2s=", "TLWeVjDK");
                fd.b.t("PXRXbTlk", "KUT2pET9");
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, i.j("AmFx", "ng3k32Cx", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                int i14 = h.m.L;
                alldocumentreader.office.viewer.filereader.pages.e eVar = new alldocumentreader.office.viewer.filereader.pages.e(faqActivity);
                fd.b.t("WGMiaU5pHnk=", "sM9V8j22");
                h.m mVar2 = new h.m(faqActivity, 3, eVar, null);
                mVar2.k();
                mVar2.show();
                break;
            case 5:
                FavoriteActivity favoriteActivity = (FavoriteActivity) obj;
                e0.d dVar = FavoriteActivity.G;
                kotlin.jvm.internal.f.f(favoriteActivity, fd.b.t("EGgkc0Aw", "cK1WDyYC"));
                FileSearchActivity.a.b(FileSearchActivity.f563w, favoriteActivity);
                m.D(11, 5, new e0.d());
                break;
            case 6:
                RecentSelectActivity recentSelectActivity = (RecentSelectActivity) obj;
                RecentSelectActivity.a aVar5 = RecentSelectActivity.D;
                kotlin.jvm.internal.f.f(recentSelectActivity, fd.b.t("AWg7cxMw", "4iuR7uRX"));
                g.a aVar6 = recentSelectActivity.f584v;
                if (aVar6 != null && aVar6.j()) {
                    g.a aVar7 = recentSelectActivity.f584v;
                    if (aVar7 != null) {
                        aVar7.e();
                    }
                } else {
                    m.F(10, 21);
                    g.a aVar8 = recentSelectActivity.f584v;
                    if (aVar8 != null) {
                        aVar8.m();
                    }
                }
                recentSelectActivity.T();
                break;
            case 7:
                alldocumentreader.office.viewer.filereader.pages.dialog.b bVar = (alldocumentreader.office.viewer.filereader.pages.dialog.b) obj;
                int i15 = alldocumentreader.office.viewer.filereader.pages.dialog.b.f644n0;
                kotlin.jvm.internal.f.f(bVar, fd.b.t("BmgHc0Ew", "SVSmr7HB"));
                bVar.r0(false, false);
                break;
            case 8:
                o oVar = (o) obj;
                int i16 = o.f677o0;
                kotlin.jvm.internal.f.f(oVar, fd.b.t("A2gYc3Yw", "gwwqR3Vn"));
                List<e0.d> list = oVar.f678l0;
                if (list != null && (aVar = oVar.f679m0) != null) {
                    aVar.f(list);
                }
                oVar.u0();
                break;
            case 9:
                r rVar = (r) obj;
                int i17 = r.f693v0;
                kotlin.jvm.internal.f.f(rVar, fd.b.t("EGgkc0Aw", "QZY8Uy4E"));
                rVar.u0();
                break;
            case 10:
                y yVar = (y) obj;
                int i18 = y.F;
                kotlin.jvm.internal.f.f(yVar, fd.b.t("BmgHc0Ew", "AaaofpYv"));
                yVar.A = SortContentType.FILE_SIZE;
                yVar.l();
                break;
            case 11:
                alldocumentreader.office.viewer.filereader.permission.c cVar = (alldocumentreader.office.viewer.filereader.permission.c) obj;
                int i19 = alldocumentreader.office.viewer.filereader.permission.c.f919m;
                kotlin.jvm.internal.f.f(cVar, fd.b.t("BmgHc0Ew", "hMD5cFJF"));
                m.d = true;
                m.f21c = false;
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BW4pcg1vKSABMG1wMXInaRVzP28sXzI=", "8K4IKmvr"), fd.b.t("AWUzbTlzKWlfbnhfYjBuZzVzEnQvY1ppJWs=", "UWqAPZFm"));
                cVar.f921l.a();
                cVar.dismiss();
                break;
            case 12:
                alldocumentreader.office.viewer.filereader.utils.debug.g gVar = (alldocumentreader.office.viewer.filereader.utils.debug.g) obj;
                int i20 = alldocumentreader.office.viewer.filereader.utils.debug.g.f990s0;
                kotlin.jvm.internal.f.f(gVar, fd.b.t("MGgYc3Iw", "EzDqVhfz"));
                AppCompatEditText appCompatEditText = gVar.f991l0;
                if (appCompatEditText != null) {
                    appCompatEditText.setText("");
                }
                break;
            case 13:
                BaseViewerActivity baseViewerActivity = (BaseViewerActivity) obj;
                String str = BaseViewerActivity.f1185g0;
                kotlin.jvm.internal.f.f(baseViewerActivity, fd.b.t("BmgHc0Ew", "bfuskP2S"));
                baseViewerActivity.d0();
                baseViewerActivity.finish();
                break;
            case 14:
                s.d dVar2 = (s.d) obj;
                int i21 = s.d.f15912o0;
                kotlin.jvm.internal.f.f(dVar2, fd.b.t("BmgHc0Ew", "40BDmKIQ"));
                s.d.b bVar2 = dVar2.f15914m0;
                if (bVar2 != null) {
                    bVar2.a();
                }
                dVar2.u0();
                break;
            case 15:
                s.l lVar = (s.l) obj;
                int i22 = s.l.C;
                kotlin.jvm.internal.f.f(lVar, fd.b.t("BmgHc0Ew", "b8ojghzS"));
                lVar.dismiss();
                lVar.f15936q.g(lVar.f15935p);
                break;
            case 16:
                NotSupportFileActivity notSupportFileActivity = (NotSupportFileActivity) obj;
                int i23 = NotSupportFileActivity.f1232e;
                kotlin.jvm.internal.f.f(notSupportFileActivity, fd.b.t("BmgHc0Ew", "QiAjOafd"));
                notSupportFileActivity.finish();
                break;
            case 17:
                PDFPreviewActivity pDFPreviewActivity = (PDFPreviewActivity) obj;
                pDFPreviewActivity.f1257l0 = false;
                pDFPreviewActivity.f1259m0 = true;
                PDFPreviewActivity.r.f1307b = false;
                long[] jArrA = a8.f.a(pDFPreviewActivity, null);
                long j10 = 0;
                if (jArrA != null && jArrA.length == 3 && pDFPreviewActivity.t != null) {
                    PDFPreviewActivity.r.f1306a = jArrA[0];
                    long j11 = jArrA[1];
                    pDFPreviewActivity.f1255k0 = j11;
                    long j12 = jArrA[2];
                    if (j11 >= 0) {
                        pDFPreviewActivity.f1255k0 = j11 + 1;
                    }
                    long j13 = j12 - 1;
                    if (pDFPreviewActivity.f1255k0 > j13) {
                        pDFPreviewActivity.f1255k0 = j13;
                    }
                    fd.b.t("NHcKIBdlOW8mZQogO2kPaBNsW2crdCA=", "rSj0rhWi");
                    fd.b.t("LA==", "9Teh2mNE");
                    fd.b.t("LA==", "BeqznH6P");
                    long jCurrentTimeMillis = System.currentTimeMillis() - pDFPreviewActivity.R0;
                    if (jCurrentTimeMillis <= 1500 && jCurrentTimeMillis >= 0) {
                        j10 = 1500 - jCurrentTimeMillis;
                    }
                    pDFPreviewActivity.t.postDelayed(new alldocumentreader.office.viewer.filereader.viewer.pdf.c(pDFPreviewActivity, i11), j10);
                    break;
                } else {
                    pDFPreviewActivity.b0();
                    fd.b.t("IncpIBdlLHJTaCA=", "LnLyO1eK");
                    s2.b bVar3 = s2.b.f15972e;
                    if (bVar3 != null && (rectFArr = (RectF[]) bVar3.d) != null && (length = rectFArr.length) > 0) {
                        long j14 = pDFPreviewActivity.f1255k0;
                        if (j14 < 0 || j14 >= length - 1) {
                            pDFPreviewActivity.w0(1, false);
                            Handler handler = pDFPreviewActivity.f1267q;
                            alldocumentreader.office.viewer.filereader.utils.debug.j.f998e.a(pDFPreviewActivity);
                            handler.postDelayed(pDFPreviewActivity.f1264o1, 200L);
                        } else {
                            long j15 = j14 + 1;
                            pDFPreviewActivity.f1255k0 = j15;
                            pDFPreviewActivity.t.X(bVar3.f15974b, j15);
                        }
                        fd.b.t("AncpOiA=", "TyQM2OIb");
                        fd.b.t("RGwobi0=", "FLtUxcnK");
                        break;
                    }
                }
                break;
            case 18:
                w.b bVar4 = (w.b) obj;
                int i24 = w.b.f17327s0;
                kotlin.jvm.internal.f.f(bVar4, fd.b.t("EGgkc0Aw", "KXfvYzfz"));
                bVar4.f17331o0 = !bVar4.f17331o0;
                bVar4.z0();
                break;
            case 19:
                SearchHelper.a((SearchHelper) obj);
                break;
            case 20:
                androidx.appcompat.app.d.b this$0 = (androidx.appcompat.app.d.b) obj;
                int i25 = androidx.appcompat.app.d.b.f1689m;
                kotlin.jvm.internal.f.f(this$0, "this$0");
                this$0.f1691l.onClick();
                this$0.dismiss();
                break;
            case 21:
                ((h7) obj).b(view);
                break;
            default:
                ((s) obj).a(view);
                break;
        }
    }
}
