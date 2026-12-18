package alldocumentreader.office.viewer.filereader.main;

import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortContentType;
import alldocumentreader.office.viewer.filereader.pages.FaqActivity;
import alldocumentreader.office.viewer.filereader.pages.FavoriteActivity;
import alldocumentreader.office.viewer.filereader.pages.FileListActivity;
import alldocumentreader.office.viewer.filereader.pages.FileSearchActivity;
import alldocumentreader.office.viewer.filereader.pages.RecentSelectActivity;
import alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity;
import alldocumentreader.office.viewer.filereader.pages.dialog.y;
import alldocumentreader.office.viewer.filereader.pages.list.p;
import alldocumentreader.office.viewer.filereader.utils.debug.DebugBusinessActivity;
import alldocumentreader.office.viewer.filereader.view.GuideLayout;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.guide.ConfirmEditGuideLayout;
import alldocumentreader.office.viewer.filereader.viewer.wps.search.SearchHelper;
import android.graphics.RectF;
import android.os.Handler;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatEditText;
import com.my.target.d6;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f454b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f453a = i10;
        this.f454b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x021f  */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z10;
        boolean z11;
        long j10;
        RectF[] rectFArr;
        int length;
        com.drojian.pdfscanner.baselib.utils.d.a aVar = com.drojian.pdfscanner.baselib.utils.d.f5680b;
        int i10 = this.f453a;
        Object obj = this.f454b;
        switch (i10) {
            case 0:
                HomeFragment homeFragment = (HomeFragment) obj;
                kotlin.jvm.internal.f.f(homeFragment, fd.b.t("TGhec3Ew", "9q87Ushq"));
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BW4pcgtpKSABMW1uOyA6ZRRtP3MxaRxu", "yQonKBbC"), fd.b.t("DG8gZVUxEmdfXy5sPWNr", "QRFwWxUI"));
                if (homeFragment.A() instanceof MainActivity) {
                    androidx.fragment.app.e eVarA = homeFragment.A();
                    if (eVarA == null) {
                        throw new NullPointerException(fd.b.t("CnUhbERjLG5ebzkgNmVqYwdzIiA2b1NuWW5hbjpsPCAQeT1lRGEhbFRvLnU5ZSR0FGU3ZCdyXW9QZiVjKi4maQF3KHJKZiRsVXIoYTBlOC4rYT9uA2MHaUBpOHk=", "ejmo6LOP"));
                    }
                    ((MainActivity) eVarA).W();
                    return;
                }
                return;
            case 1:
                n nVar = (n) obj;
                int i11 = n.f489m0;
                kotlin.jvm.internal.f.f(nVar, fd.b.t("BmgHc0Ew", "as0MXnOu"));
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("AWV0", "pgdaStFK"), fd.b.t("AWUadAxuPXMPZh1hJ3UaZWxjXmkgaw==", "hGkfFW45"));
                androidx.fragment.app.e eVarA2 = nVar.A();
                if (eVarA2 == null) {
                    return;
                }
                int i12 = h.m.L;
                o oVar = new o(eVarA2);
                fd.b.t("WGMiaU5pHnk=", "sM9V8j22");
                h.m mVar = new h.m(eVarA2, 2, oVar, null);
                mVar.k();
                mVar.show();
                alldocumentreader.office.viewer.filereader.data.b bVarA = alldocumentreader.office.viewer.filereader.data.b.x.a(eVarA2);
                bVarA.t = Boolean.TRUE;
                com.drojian.pdfscanner.baselib.utils.d.e(aVar.a(bVarA.f380a), alldocumentreader.office.viewer.filereader.data.b.Y, true);
                nVar.y0();
                return;
            case 2:
                FaqActivity faqActivity = (FaqActivity) obj;
                FaqActivity.a aVar2 = FaqActivity.f520q;
                kotlin.jvm.internal.f.f(faqActivity, fd.b.t("EGgkc0Aw", "ZdEZmK42"));
                String strConcat = fd.b.t("FGEfXwNlP2QyYRtrDGMEaVBrXw==", "130l2pOq").concat(faqActivity.f531l ? fd.b.t("FmE5ZQ==", "G1N18kgc") : fd.b.t("AmFx", "B3n1T4xC"));
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("PXRXbTlk", "KUT2pET9", strConcat, "AmFx", "ng3k32Cx", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strConcat);
                faqActivity.P();
                return;
            case 3:
                FavoriteActivity favoriteActivity = (FavoriteActivity) obj;
                e0.d dVar = FavoriteActivity.G;
                kotlin.jvm.internal.f.f(favoriteActivity, fd.b.t("DWgOcxIw", "mJyg6j7c"));
                favoriteActivity.onBackPressed();
                return;
            case 4:
                FileListActivity fileListActivity = (FileListActivity) obj;
                FileListActivity.a aVar3 = FileListActivity.O;
                kotlin.jvm.internal.f.f(fileListActivity, fd.b.t("BmgHc0Ew", "2JaPUgSx"));
                a.m.F(fileListActivity.f560z, 22);
                alldocumentreader.office.viewer.filereader.pages.list.i iVar = fileListActivity.A;
                if (iVar != null) {
                    ArrayList<e0.d> arrayListH = iVar.h();
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("G3QLbSxk", "0lx9qZJL", "AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), fd.b.t("FGkCZTpkP2w1dB1fIGgHd2xjWm8sc2U=", "QgSjP3BK"));
                    fd.b.t("BWM5aRJpOXk=", "PVxpMrMV");
                    fd.b.t("FGkCZShvPmU8TBFzdA==", "0kl7S9q8");
                    fd.b.t("DmkqdFJuD3I=", "ItbY7jtu");
                    int i13 = alldocumentreader.office.viewer.filereader.pages.dialog.i.q0;
                    alldocumentreader.office.viewer.filereader.pages.dialog.i iVarA = alldocumentreader.office.viewer.filereader.pages.dialog.i.a.a(arrayListH, fileListActivity);
                    androidx.fragment.app.i supportFragmentManager = fileListActivity.getSupportFragmentManager();
                    kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("E2MaaRNpLnl+cw1wI28adHVyU2cuZSN0eGFcYSBlcg==", "52G891iY"));
                    iVarA.y0(supportFragmentManager);
                    return;
                }
                return;
            case 5:
                FileSearchActivity fileSearchActivity = (FileSearchActivity) obj;
                FileSearchActivity.a aVar4 = FileSearchActivity.f563w;
                kotlin.jvm.internal.f.f(fileSearchActivity, fd.b.t("EGgkc0Aw", "tGBsQPRV"));
                fileSearchActivity.finish();
                return;
            case 6:
                RecentSelectActivity recentSelectActivity = (RecentSelectActivity) obj;
                RecentSelectActivity.a aVar5 = RecentSelectActivity.D;
                kotlin.jvm.internal.f.f(recentSelectActivity, fd.b.t("BmgHc0Ew", "ecHy0YnU"));
                recentSelectActivity.onBackPressed();
                return;
            case 7:
                RecycleBinActivity recycleBinActivity = (RecycleBinActivity) obj;
                int i14 = RecycleBinActivity.f588z;
                kotlin.jvm.internal.f.f(recycleBinActivity, fd.b.t("BmgHc0Ew", "J05Y8BY5"));
                p pVar = recycleBinActivity.f606v;
                if (!(pVar != null && pVar.f880m)) {
                    recycleBinActivity.N(true);
                    String strT = fd.b.t("BmkjXwdoIm9DZRJzPG93", "yYxZsJs2");
                    fd.b.t("DXQobS1k", "iF6WQeUe");
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.i.j("AGUNeQZsPyAyaW4=", "b5xU59li", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                    return;
                }
                if (pVar != null) {
                    Iterator<e0.d> it = pVar.f879l.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z11 = true;
                        } else if (!it.next().d) {
                            z11 = false;
                        }
                    }
                    if (z11) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                if (z10) {
                    p pVar2 = recycleBinActivity.f606v;
                    if (pVar2 != null) {
                        Iterator<e0.d> it2 = pVar2.f879l.iterator();
                        while (it2.hasNext()) {
                            it2.next().d = false;
                        }
                        pVar2.b();
                    }
                } else {
                    p pVar3 = recycleBinActivity.f606v;
                    if (pVar3 != null) {
                        Iterator<e0.d> it3 = pVar3.f879l.iterator();
                        while (it3.hasNext()) {
                            it3.next().d = true;
                        }
                        pVar3.b();
                    }
                }
                recycleBinActivity.Q();
                recycleBinActivity.O();
                return;
            case 8:
                alldocumentreader.office.viewer.filereader.pages.dialog.a aVar6 = (alldocumentreader.office.viewer.filereader.pages.dialog.a) obj;
                int i15 = alldocumentreader.office.viewer.filereader.pages.dialog.a.f642m0;
                kotlin.jvm.internal.f.f(aVar6, fd.b.t("BmgHc0Ew", "T5tuhqxD"));
                aVar6.u0();
                return;
            case 9:
                alldocumentreader.office.viewer.filereader.pages.dialog.c cVar = (alldocumentreader.office.viewer.filereader.pages.dialog.c) obj;
                int i16 = alldocumentreader.office.viewer.filereader.pages.dialog.c.f647n0;
                kotlin.jvm.internal.f.f(cVar, fd.b.t("BmgHc0Ew", "2TcwS3Af"));
                alldocumentreader.office.viewer.filereader.pages.dialog.c.a aVar7 = cVar.f648l0;
                if (aVar7 != null) {
                    aVar7.a();
                }
                cVar.u0();
                return;
            case 10:
                y yVar = (y) obj;
                int i17 = y.F;
                kotlin.jvm.internal.f.f(yVar, fd.b.t("HWghc3Mw", "4ZiHWIAX"));
                yVar.A = SortContentType.FILE_NAME;
                yVar.l();
                return;
            case 11:
                alldocumentreader.office.viewer.filereader.permission.c cVar2 = (alldocumentreader.office.viewer.filereader.permission.c) obj;
                int i18 = alldocumentreader.office.viewer.filereader.permission.c.f919m;
                kotlin.jvm.internal.f.f(cVar2, fd.b.t("Rmg7c2Mw", "gu2RGHiR"));
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("E24KcgxvPiBhMFhwNnIFaUBzW28tXzI=", "xeSM7SAD"), fd.b.t("FGU/bQ1zPmlfbn9fZTAVYwpvJWUdYx9pOms=", "XszlYCjG"));
                cVar2.f921l.q();
                cVar2.dismiss();
                return;
            case 12:
                l.e eVar = (l.e) obj;
                int i19 = l.e.f13705k;
                kotlin.jvm.internal.f.f(eVar, fd.b.t("BmgHc0Ew", "bMkzUP5G"));
                eVar.dismiss();
                return;
            case 13:
                DebugBusinessActivity debugBusinessActivity = (DebugBusinessActivity) obj;
                int i20 = DebugBusinessActivity.f960k;
                kotlin.jvm.internal.f.f(debugBusinessActivity, fd.b.t("EGgkc0Aw", "dvEjOQ4W"));
                AppCompatEditText appCompatEditText = debugBusinessActivity.f967j;
                try {
                    j10 = Long.parseLong(String.valueOf(appCompatEditText != null ? appCompatEditText.getText() : null));
                    break;
                } catch (Throwable unused) {
                    j10 = 500;
                }
                com.drojian.pdfscanner.baselib.utils.d.g(aVar.a(alldocumentreader.office.viewer.filereader.utils.debug.j.f998e.a(debugBusinessActivity).f1007a), alldocumentreader.office.viewer.filereader.utils.debug.j.f1005l, j10);
                Toast.makeText(debugBusinessActivity, fd.b.t("N2U5IDd1LmNVcz4gIQ==", "4MJGkdhw"), 0).show();
                return;
            case 14:
                GuideLayout guideLayout = (GuideLayout) obj;
                int i21 = GuideLayout.f1083n;
                kotlin.jvm.internal.f.f(guideLayout, fd.b.t("BmgHc0Ew", "NDJc0xXu"));
                guideLayout.b();
                return;
            case 15:
                s.b bVar = (s.b) obj;
                int i22 = s.b.f15902v0;
                kotlin.jvm.internal.f.f(bVar, fd.b.t("LGgmc3Ew", "87XOUxlC"));
                bVar.u0();
                return;
            case 16:
                PDFPreviewActivity pDFPreviewActivity = (PDFPreviewActivity) obj;
                pDFPreviewActivity.f1257l0 = true;
                pDFPreviewActivity.f1259m0 = false;
                PDFPreviewActivity.r.f1307b = false;
                long[] jArrA = a8.f.a(pDFPreviewActivity, null);
                long j11 = 0;
                if (jArrA != null && jArrA.length == 3 && pDFPreviewActivity.t != null) {
                    PDFPreviewActivity.r.f1306a = jArrA[0];
                    long j12 = jArrA[1];
                    pDFPreviewActivity.f1255k0 = j12;
                    long j13 = jArrA[2] - 1;
                    if (j12 > j13) {
                        pDFPreviewActivity.f1255k0 = j13;
                    }
                    long j14 = pDFPreviewActivity.f1255k0;
                    if (j14 > 0) {
                        pDFPreviewActivity.f1255k0 = j14 - 1;
                    }
                    fd.b.t("MGENa0VyP2M/dh1yc2gBZ1sgXmkkaDkg", "wyaGhk1c");
                    fd.b.t("LA==", "Pkgh8fgy");
                    long jCurrentTimeMillis = System.currentTimeMillis() - pDFPreviewActivity.R0;
                    if (jCurrentTimeMillis <= 1500 && jCurrentTimeMillis >= 0) {
                        j11 = 1500 - jCurrentTimeMillis;
                    }
                    pDFPreviewActivity.t.postDelayed(new a.d(pDFPreviewActivity, 5), j11);
                    return;
                }
                pDFPreviewActivity.b0();
                fd.b.t("JmEua0RzKGFCYyUg", "RPYVs3kf");
                s2.b bVar2 = s2.b.f15972e;
                if (bVar2 == null || (rectFArr = (RectF[]) bVar2.d) == null || (length = rectFArr.length) <= 0) {
                    return;
                }
                long j15 = pDFPreviewActivity.f1255k0;
                if (j15 <= 0 || j15 > length - 1) {
                    pDFPreviewActivity.w0(-1, false);
                    Handler handler = pDFPreviewActivity.f1267q;
                    alldocumentreader.office.viewer.filereader.utils.debug.j.f998e.a(pDFPreviewActivity);
                    handler.postDelayed(pDFPreviewActivity.f1264o1, 200L);
                } else {
                    long j16 = j15 - 1;
                    pDFPreviewActivity.f1255k0 = j16;
                    pDFPreviewActivity.t.X(bVar2.f15974b, j16);
                }
                fd.b.t("BmEua14g", "6oEmMN8D");
                fd.b.t("RGwobi0=", "jybtmCkD");
                return;
            case 17:
                ConfirmEditGuideLayout confirmEditGuideLayout = (ConfirmEditGuideLayout) obj;
                int i23 = ConfirmEditGuideLayout.f1370v;
                kotlin.jvm.internal.f.f(confirmEditGuideLayout, fd.b.t("EGgkc0Aw", "2EK4zkOY"));
                confirmEditGuideLayout.p();
                return;
            case 18:
                SearchHelper searchHelper = (SearchHelper) obj;
                kotlin.jvm.internal.f.f(searchHelper, fd.b.t("BmgHc0Ew", "MV0yJb4L"));
                searchHelper.d();
                searchHelper.e(true);
                alldocumentreader.office.viewer.filereader.pages.list.c cVar3 = searchHelper.f1565q;
                if (cVar3 != null) {
                    searchHelper.f1562n.removeCallbacks(cVar3);
                    searchHelper.f1565q = null;
                }
                AppCompatEditText appCompatEditText2 = searchHelper.d;
                if (appCompatEditText2 != null) {
                    appCompatEditText2.setText("");
                    return;
                }
                return;
            default:
                ((d6) obj).a(view);
                return;
        }
    }
}
