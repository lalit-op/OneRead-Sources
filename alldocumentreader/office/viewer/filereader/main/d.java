package alldocumentreader.office.viewer.filereader.main;

import alldocumentreader.office.viewer.filereader.data.enumerate.SortContentType;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortOrderType;
import alldocumentreader.office.viewer.filereader.pages.AllFeedbackActivity;
import alldocumentreader.office.viewer.filereader.pages.FaqActivity;
import alldocumentreader.office.viewer.filereader.pages.FileListActivity;
import alldocumentreader.office.viewer.filereader.pages.FileSearchActivity;
import alldocumentreader.office.viewer.filereader.pages.StorageActivity;
import alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog;
import alldocumentreader.office.viewer.filereader.pages.dialog.p;
import alldocumentreader.office.viewer.filereader.pages.dialog.u;
import alldocumentreader.office.viewer.filereader.pages.dialog.y;
import alldocumentreader.office.viewer.filereader.utils.debug.DebugActivity;
import alldocumentreader.office.viewer.filereader.utils.debug.DebugBusinessActivity;
import alldocumentreader.office.viewer.filereader.utils.debug.TestDialogActivity;
import alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PdfEditActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.g0;
import alldocumentreader.office.viewer.filereader.viewer.pdf.guide.ConfirmEditGuideLayout;
import alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSViewerScrollHandleInter;
import alldocumentreader.office.viewer.filereader.viewer.wps.search.SearchHelper;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f449b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f448a = i10;
        this.f449b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x030c  */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        v6.a aVar;
        String strT;
        String str;
        String str2;
        int i10;
        AppCompatImageView appCompatImageView;
        com.drojian.pdfscanner.baselib.utils.d.a aVar2 = com.drojian.pdfscanner.baselib.utils.d.f5680b;
        int i11 = this.f448a;
        Object obj = this.f449b;
        switch (i11) {
            case 0:
                androidx.fragment.app.e eVar = (androidx.fragment.app.e) obj;
                kotlin.jvm.internal.f.f(eVar, fd.b.t("dGNWbhBlPnQ=", "riP9dFoP"));
                if (Build.VERSION.SDK_INT >= 30) {
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("E24KcgppPiBhMVhuPCAYZUFtW3MwaSJu", "gnKz9SHa"), fd.b.t("DG8gZVUxEmdfcyh0C2MmaQVr", "k1oFIcbw"));
                    a0.a.f71p0 = true;
                    a.m.f19a = true;
                    fd.b.U(eVar);
                    alldocumentreader.office.viewer.filereader.utils.o.l(eVar);
                }
                break;
            case 1:
                AllFeedbackActivity allFeedbackActivity = (AllFeedbackActivity) obj;
                AllFeedbackActivity.a aVar3 = AllFeedbackActivity.G;
                kotlin.jvm.internal.f.f(allFeedbackActivity, fd.b.t("EGgkc0Aw", "pCGnUMmk"));
                allFeedbackActivity.onBackPressed();
                break;
            case 2:
                FaqActivity faqActivity = (FaqActivity) obj;
                FaqActivity.a aVar4 = FaqActivity.f520q;
                kotlin.jvm.internal.f.f(faqActivity, fd.b.t("BmgHc0Ew", "qIdb9aTd"));
                faqActivity.onBackPressed();
                break;
            case 3:
                FileListActivity fileListActivity = (FileListActivity) obj;
                FileListActivity.a aVar5 = FileListActivity.O;
                kotlin.jvm.internal.f.f(fileListActivity, fd.b.t("ImgZc1ww", "q2VpxDuH"));
                a.m.D(fileListActivity.f560z, 4, new e0.d());
                int i12 = y.F;
                y.a.a(fileListActivity, new alldocumentreader.office.viewer.filereader.pages.n(fileListActivity, fileListActivity)).show();
                break;
            case 4:
                StorageActivity storageActivity = (StorageActivity) obj;
                StorageActivity.a aVar6 = StorageActivity.f612w;
                kotlin.jvm.internal.f.f(storageActivity, fd.b.t("EGgkc0Aw", "Uu4TIfQn"));
                FileSearchActivity.a.b(FileSearchActivity.f563w, storageActivity);
                break;
            case 5:
                FileMoreBottomDialog fileMoreBottomDialog = (FileMoreBottomDialog) obj;
                int i13 = FileMoreBottomDialog.f635n;
                kotlin.jvm.internal.f.f(fileMoreBottomDialog, fd.b.t("EGgkc0Aw", "rm4GZ2pz"));
                fileMoreBottomDialog.f638m.e(fileMoreBottomDialog.f637l);
                fileMoreBottomDialog.dismiss();
                break;
            case 6:
                p pVar = (p) obj;
                int i14 = p.f681o0;
                kotlin.jvm.internal.f.f(pVar, fd.b.t("EGgkc0Aw", "dhYGEiAt"));
                pVar.u0();
                break;
            case 7:
                u uVar = (u) obj;
                int i15 = u.f706v0;
                kotlin.jvm.internal.f.f(uVar, fd.b.t("EGgkc0Aw", "4uXf8MwJ"));
                uVar.u0();
                break;
            case 8:
                y yVar = (y) obj;
                int i16 = y.F;
                kotlin.jvm.internal.f.f(yVar, fd.b.t("EGgkc0Aw", "wNih1PZe"));
                int i17 = y.c.f732b[yVar.A.ordinal()];
                if (i17 == 1) {
                    int i18 = y.c.f731a[yVar.B.ordinal()];
                    if (i18 == 1) {
                        aVar = v6.a.f17007a;
                        strT = fd.b.t("AW8cdEVieQ==", "ofuH3OvS");
                        str = "AW8cdDpvMV8zbBFjOF8MYUdlbW5v";
                        str2 = "JqswfTw0";
                    } else if (i18 == 2) {
                        aVar = v6.a.f17007a;
                        strT = fd.b.t("AW8cdEVieQ==", "fM7LVjx5");
                        str = "F28/dDtvJl9TbCRjP18uYRJlCW9u";
                        str2 = "KghCyX4A";
                    }
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, strT, fd.b.t(str, str2));
                } else if (i17 == 2) {
                    int i19 = y.c.f731a[yVar.B.ordinal()];
                    if (i19 == 1) {
                        aVar = v6.a.f17007a;
                        strT = fd.b.t("Pm8YdBFieQ==", "8qMj19hY");
                        str = "F28/dDtvJl9TbCRjP18kYQtlCWF6";
                        str2 = "QPyF1lkA";
                    } else if (i19 == 2) {
                        aVar = v6.a.f17007a;
                        strT = fd.b.t("Gm8GdHFieQ==", "FAitQ88q");
                        str = "Nm8DdDpvIl9TbCNjOF9fYTdlKHph";
                        str2 = "MYEqeIQ7";
                    }
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, strT, fd.b.t(str, str2));
                } else if (i17 == 3) {
                    int i20 = y.c.f731a[yVar.B.ordinal()];
                    if (i20 == 1) {
                        aVar = v6.a.f17007a;
                        strT = fd.b.t("AW8cdEVieQ==", "vIC5Mp3H");
                        str = "F28/dDtvJl9TbCRjP185aRxlCWxz";
                        str2 = "Ew2MsFvy";
                    } else if (i20 == 2) {
                        aVar = v6.a.f17007a;
                        strT = fd.b.t("Am8xdFNieQ==", "XkqCsuBk");
                        str = "F28/dDtvJl9TbCRjP185aRxlCXNs";
                        str2 = "pTUIKvkX";
                    }
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, strT, fd.b.t(str, str2));
                }
                SortContentType sortContentType = yVar.A;
                alldocumentreader.office.viewer.filereader.data.b.a aVar7 = alldocumentreader.office.viewer.filereader.data.b.x;
                Context context = yVar.getContext();
                kotlin.jvm.internal.f.e(context, fd.b.t("EW8AdAB4dA==", "aPnNRi47"));
                if (sortContentType == aVar7.a(context).h()) {
                    SortOrderType sortOrderType = yVar.B;
                    Context context2 = yVar.getContext();
                    kotlin.jvm.internal.f.e(context2, fd.b.t("EW8AdAB4dA==", "ceraPbhS"));
                    if (sortOrderType != aVar7.a(context2).i()) {
                        Context context3 = yVar.getContext();
                        kotlin.jvm.internal.f.e(context3, fd.b.t("B28jdAF4dA==", "sUuDtnZ4"));
                        alldocumentreader.office.viewer.filereader.data.b bVarA = aVar7.a(context3);
                        SortContentType sortContentType2 = yVar.A;
                        SortOrderType sortOrderType2 = yVar.B;
                        kotlin.jvm.internal.f.f(sortContentType2, fd.b.t("AW8cdCZvNHQ1bgxUKnBl", "fgReqN0B"));
                        kotlin.jvm.internal.f.f(sortOrderType2, fd.b.t("AW8cdCpyPmUiVAFwZQ==", "HPgTSHG1"));
                        bVarA.f382c = sortContentType2;
                        bVarA.d = sortOrderType2;
                        com.drojian.pdfscanner.baselib.utils.d dVarA = aVar2.a(bVarA.f380a);
                        fd.b.t("F28/dCdvI3RVbjlULXBl", "BCKMg1eG");
                        fd.b.t("NG83dHZyCWVCVDNwZQ==", "K6GE9m8R");
                        dVarA.f(sortOrderType2.ordinal() + (sortContentType2.ordinal() * 10), alldocumentreader.office.viewer.filereader.data.b.C, true);
                        yVar.f717k.a();
                    }
                } else {
                    Context context4 = yVar.getContext();
                    kotlin.jvm.internal.f.e(context4, fd.b.t("B28jdAF4dA==", "sUuDtnZ4"));
                    alldocumentreader.office.viewer.filereader.data.b bVarA2 = aVar7.a(context4);
                    SortContentType sortContentType3 = yVar.A;
                    SortOrderType sortOrderType3 = yVar.B;
                    kotlin.jvm.internal.f.f(sortContentType3, fd.b.t("AW8cdCZvNHQ1bgxUKnBl", "fgReqN0B"));
                    kotlin.jvm.internal.f.f(sortOrderType3, fd.b.t("AW8cdCpyPmUiVAFwZQ==", "HPgTSHG1"));
                    bVarA2.f382c = sortContentType3;
                    bVarA2.d = sortOrderType3;
                    com.drojian.pdfscanner.baselib.utils.d dVarA2 = aVar2.a(bVarA2.f380a);
                    fd.b.t("F28/dCdvI3RVbjlULXBl", "BCKMg1eG");
                    fd.b.t("NG83dHZyCWVCVDNwZQ==", "K6GE9m8R");
                    dVarA2.f(sortOrderType3.ordinal() + (sortContentType3.ordinal() * 10), alldocumentreader.office.viewer.filereader.data.b.C, true);
                    yVar.f717k.a();
                }
                yVar.dismiss();
                break;
            case 9:
                alldocumentreader.office.viewer.filereader.permission.b bVar = (alldocumentreader.office.viewer.filereader.permission.b) obj;
                int i21 = alldocumentreader.office.viewer.filereader.permission.b.f916m;
                kotlin.jvm.internal.f.f(bVar, fd.b.t("G2gYc0ow", "oYoqn96o"));
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("E24KcgxvPiBhMFhwNnIFaUBzW28tXzE=", "UV2h2l0u"), fd.b.t("FGU/bQ1zPmlfbnxfZTAVYwpvJWUdYx9pLms=", "GcVgMZpu"));
                bVar.f918l.q();
                bVar.dismiss();
                break;
            case 10:
                l.b bVar2 = (l.b) obj;
                int i22 = l.b.f13673o;
                kotlin.jvm.internal.f.f(bVar2, fd.b.t("BmgHc0Ew", "7aieSb3g"));
                String str3 = fd.b.t("E3MFXwJvNWQPYxRpMGtf", "PyWaVus7") + bVar2.f13675l;
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("G3QLbSxk", "rct0rpJO", str3, "LW48dQ1yNCBAbz11cA==", "NWxYUX6D", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), str3);
                bVar2.f13676m.f(bVar2.f13674k);
                bVar2.f13677n = true;
                bVar2.dismiss();
                break;
            case 11:
                DebugActivity debugActivity = (DebugActivity) obj;
                int i23 = DebugActivity.f959c;
                kotlin.jvm.internal.f.f(debugActivity, fd.b.t("EGgkc0Aw", "nskxzTTp"));
                fd.b.t("B28jdAF4dA==", "fdOsPK2A");
                debugActivity.startActivity(new Intent(debugActivity, (Class<?>) TestDialogActivity.class));
                break;
            case 12:
                DebugBusinessActivity debugBusinessActivity = (DebugBusinessActivity) obj;
                int i24 = DebugBusinessActivity.f960k;
                kotlin.jvm.internal.f.f(debugBusinessActivity, fd.b.t("EGgkc0Aw", "o4O8wx8K"));
                AppCompatEditText appCompatEditText = debugBusinessActivity.f965h;
                try {
                    i10 = Integer.parseInt(String.valueOf(appCompatEditText != null ? appCompatEditText.getText() : null));
                } catch (Throwable unused) {
                    i10 = 0;
                }
                aVar2.a(alldocumentreader.office.viewer.filereader.utils.debug.j.f998e.a(debugBusinessActivity).f1007a).f(i10, alldocumentreader.office.viewer.filereader.utils.debug.j.f1003j, false);
                Toast.makeText(debugBusinessActivity, fd.b.t("IWUaIDZ1OWM1cwsgIQ==", "mcOSv5qO"), 0).show();
                break;
            case 13:
                BaseViewerActivity baseViewerActivity = (BaseViewerActivity) obj;
                String str4 = BaseViewerActivity.f1185g0;
                kotlin.jvm.internal.f.f(baseViewerActivity, fd.b.t("BmgHc0Ew", "8aCxaKvN"));
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("FHIodg1ldw==", "tMJsOfwL"), fd.b.t("EmkodzttImRVXy5sPWMhXw==", "VKFIuTsR") + baseViewerActivity.X() + '_' + baseViewerActivity.W());
                baseViewerActivity.l0();
                break;
            case 14:
                s.b bVar3 = (s.b) obj;
                int i25 = s.b.f15902v0;
                kotlin.jvm.internal.f.f(bVar3, fd.b.t("EGgkc0Aw", "oMQVlzgN"));
                AppCompatEditText appCompatEditText2 = bVar3.f15903l0;
                if (appCompatEditText2 != null) {
                    appCompatEditText2.setText("");
                }
                break;
            case 15:
                s.j jVar = (s.j) obj;
                int i26 = s.j.f15924o0;
                kotlin.jvm.internal.f.f(jVar, fd.b.t("LGgtc3Ew", "8XXDUXfH"));
                s.j.b bVar4 = jVar.f15925l0;
                if (bVar4 != null) {
                    bVar4.a();
                }
                jVar.u0();
                break;
            case 16:
                s.l lVar = (s.l) obj;
                int i27 = s.l.C;
                kotlin.jvm.internal.f.f(lVar, fd.b.t("BmgHc0Ew", "iSFrqlIO"));
                lVar.f15936q.d(lVar.f15935p);
                lVar.dismiss();
                break;
            case 17:
                ConfirmEditGuideLayout confirmEditGuideLayout = (ConfirmEditGuideLayout) obj;
                int i28 = ConfirmEditGuideLayout.f1370v;
                kotlin.jvm.internal.f.f(confirmEditGuideLayout, fd.b.t("EGgkc0Aw", "sFQJR8M3"));
                confirmEditGuideLayout.p();
                ConfirmEditGuideLayout.a aVar8 = confirmEditGuideLayout.f1374u;
                if (aVar8 != null && (appCompatImageView = ((PdfEditActivity) ((g0) aVar8).f1369b).J1) != null) {
                    appCompatImageView.performClick();
                    break;
                }
                break;
            case 18:
                WPSViewerActivity wPSViewerActivity = (WPSViewerActivity) obj;
                int i29 = WPSViewerActivity.O0;
                kotlin.jvm.internal.f.f(wPSViewerActivity, fd.b.t("IWghc2Aw", "6UUHD7jZ"));
                if (!wPSViewerActivity.M) {
                    wPSViewerActivity.G0 = true;
                    View view2 = wPSViewerActivity.f1451i0;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    wPSViewerActivity.U();
                    WPSViewerScrollHandleInter wPSViewerScrollHandleInter = wPSViewerActivity.f1452j0;
                    if (wPSViewerScrollHandleInter != null) {
                        wPSViewerScrollHandleInter.j(true);
                    }
                    SearchHelper searchHelper = wPSViewerActivity.F0;
                    if (searchHelper != null) {
                        ViewGroup viewGroup = searchHelper.f1551b;
                        if (viewGroup != null) {
                            viewGroup.setVisibility(0);
                        }
                        AppCompatEditText appCompatEditText3 = searchHelper.d;
                        if (appCompatEditText3 != null) {
                            appCompatEditText3.setText("");
                        }
                        AppCompatEditText appCompatEditText4 = searchHelper.d;
                        if (appCompatEditText4 != null) {
                            appCompatEditText4.requestFocus();
                        }
                        AppCompatEditText appCompatEditText5 = searchHelper.d;
                        if (appCompatEditText5 != null) {
                            searchHelper.f1550a.showKeyboard(appCompatEditText5);
                        }
                    }
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("AnILdgxldw==", "NTNOQASt"), fd.b.t("EmkodztzKGFCYyVfN2wjYw1f", "tWvArxRl").concat(wPSViewerActivity.W()));
                    break;
                }
                break;
            case 19:
                SearchHelper searchHelper2 = (SearchHelper) obj;
                kotlin.jvm.internal.f.f(searchHelper2, fd.b.t("Qmgac1ww", "IZ6sxDHZ"));
                searchHelper2.f1550a.onBackPressed();
                break;
            case 20:
                h0.a this$0 = (h0.a) obj;
                int i30 = h0.a.b.f11723f;
                kotlin.jvm.internal.f.f(this$0, "this$0");
                this$0.f11720h.q();
                break;
            default:
                com.google.android.material.bottomsheet.a bottomSheetDialog = (com.google.android.material.bottomsheet.a) obj;
                kotlin.jvm.internal.f.f(bottomSheetDialog, "$bottomSheetDialog");
                bottomSheetDialog.dismiss();
                break;
        }
    }
}
