package defpackage;

import a5.p;
import a5.r;
import alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity;
import alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity;
import alldocumentreader.office.viewer.filereader.viewer.dialog.LoadingDialog;
import alldocumentreader.office.viewer.filereader.viewer.notsupport.NotSupportFileActivity;
import alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSScrollHandle;
import alldocumentreader.office.viewer.filereader.viewer.wps.search.SearchHelper;
import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.storage.n;
import com.my.target.common.views.StarsRatingView;
import com.my.target.d2;
import fd.b;
import h.d;
import h.e;
import h.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.f;
import lib.zj.pdfeditor.PageView;
import m0.c;
import u9.l;
import u9.v;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f0a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f0a = i10;
        this.f1b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f0a;
        int i11 = 0;
        Object obj = this.f1b;
        switch (i10) {
            case 0:
                Activity activity = (Activity) obj;
                f.f(activity, "$activity");
                c.d = activity;
                if (!c.f4810f) {
                    c.f4810f = true;
                    c cVar = c.f4806a;
                    Iterator<c.a> it = c.f4807b.iterator();
                    while (it.hasNext()) {
                        try {
                            it.next().a(activity);
                        } catch (Throwable unused) {
                        }
                    }
                }
                Iterator<c.a> it2 = c.f4807b.iterator();
                while (it2.hasNext()) {
                    try {
                        it2.next().c(activity);
                    } catch (Throwable unused2) {
                    }
                }
                return;
            case 1:
                m mVar = (m) obj;
                int i12 = m.L;
                f.f(mVar, b.t("EGgvc20w", "QfdFIq61"));
                AppCompatEditText appCompatEditText = mVar.t;
                if (appCompatEditText != null) {
                    appCompatEditText.setVisibility(0);
                }
                RecyclerView recyclerView = mVar.f11700s;
                Activity context = mVar.f11692k;
                if (recyclerView != null) {
                    f.f(context, "context");
                    recyclerView.setPadding((int) (((double) (context.getResources().getDisplayMetrics().density * 19.0f)) + 0.5d), 0, 0, 0);
                }
                if (mVar.J == null) {
                    mVar.J = new LinearLayoutManager(context, 0, false);
                }
                LinearLayoutManager linearLayoutManager = mVar.J;
                if (linearLayoutManager != null) {
                    mVar.E = 0;
                    RecyclerView recyclerView2 = mVar.f11700s;
                    if (recyclerView2 != null) {
                        recyclerView2.setLayoutManager(linearLayoutManager);
                    }
                    d dVar = mVar.f11701u;
                    if (dVar != null) {
                        ArrayList<e> arrayList = new ArrayList<>();
                        ArrayList<e> arrayList2 = mVar.f11696o;
                        if (arrayList2.get(5).d) {
                            arrayList.add(arrayList2.get(5));
                        }
                        int i13 = 0;
                        for (e eVar : arrayList2) {
                            int i14 = i13 + 1;
                            if (i13 < 0) {
                                b.V();
                                throw null;
                            }
                            e eVar2 = eVar;
                            if (i13 != 5 && eVar2.d) {
                                arrayList.add(eVar2);
                            }
                            i13 = i14;
                        }
                        for (e eVar3 : arrayList2) {
                            int i15 = i11 + 1;
                            if (i11 < 0) {
                                b.V();
                                throw null;
                            }
                            e eVar4 = eVar3;
                            if (i11 != 5 && !eVar4.d) {
                                arrayList.add(eVar4);
                            }
                            i11 = i15;
                        }
                        if (!arrayList2.get(5).d) {
                            arrayList.add(arrayList2.get(5));
                        }
                        dVar.a(arrayList);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                RecycleBinActivity recycleBinActivity = (RecycleBinActivity) obj;
                int i16 = RecycleBinActivity.f588z;
                f.f(recycleBinActivity, b.t("Amg7cxMw", "6rvR7MOK"));
                View view = recycleBinActivity.f597l;
                if (view != null) {
                    view.setVisibility(8);
                }
                View view2 = recycleBinActivity.f597l;
                if (view2 != null) {
                    view2.setClickable(false);
                }
                View view3 = recycleBinActivity.f603r;
                if (view3 == null) {
                    return;
                }
                view3.setVisibility(8);
                return;
            case 3:
                alldocumentreader.office.viewer.filereader.pages.list.a aVar = (alldocumentreader.office.viewer.filereader.pages.list.a) obj;
                f.f(aVar, b.t("DGg9c3ww", "47xTXdyu"));
                aVar.f792g = false;
                return;
            case 4:
                BaseViewerActivity baseViewerActivity = (BaseViewerActivity) obj;
                String str = BaseViewerActivity.f1185g0;
                f.f(baseViewerActivity, b.t("EGgkc0Aw", "GWXN6rwG"));
                AppCompatTextView appCompatTextView = baseViewerActivity.f1195k;
                if (appCompatTextView == null) {
                    return;
                }
                appCompatTextView.setVisibility(8);
                return;
            case 5:
                LoadingDialog loadingDialog = (LoadingDialog) obj;
                int i17 = LoadingDialog.r0;
                f.f(loadingDialog, b.t("BmgHc0Ew", "DXis9uap"));
                loadingDialog.u0();
                return;
            case 6:
                NotSupportFileActivity notSupportFileActivity = (NotSupportFileActivity) obj;
                int i18 = NotSupportFileActivity.f1232e;
                f.f(notSupportFileActivity, b.t("EGgkc0Aw", "pNcrivIO"));
                AppCompatTextView appCompatTextView2 = notSupportFileActivity.d;
                if (appCompatTextView2 == null) {
                    return;
                }
                appCompatTextView2.setVisibility(8);
                return;
            case 7:
                WPSViewerActivity wPSViewerActivity = (WPSViewerActivity) obj;
                int i19 = WPSViewerActivity.O0;
                f.f(wPSViewerActivity, b.t("BmgHc0Ew", "5Nekn7Cx"));
                wPSViewerActivity.H0 = false;
                return;
            case 8:
                y.a aVar2 = (y.a) obj;
                f.f(aVar2, b.t("PGg7c0Mw", "XoHRgixW"));
                if (aVar2.f18823g) {
                    aVar2.f18823g = false;
                    return;
                }
                return;
            case 9:
                WPSScrollHandle wPSScrollHandle = (WPSScrollHandle) obj;
                wPSScrollHandle.setScroll(wPSScrollHandle.f1505v);
                if (wPSScrollHandle.f1494j.a()) {
                    wPSScrollHandle.setVisibility(4);
                    return;
                } else {
                    wPSScrollHandle.b();
                    return;
                }
            case 10:
                SearchHelper searchHelper = (SearchHelper) obj;
                f.f(searchHelper, b.t("Pmguc0gw", "xoJGlv67"));
                searchHelper.h();
                return;
            case 11:
                c this$0 = (c) obj;
                int i20 = c.f14262f0;
                f.f(this$0, "this$0");
                m0.e.a.g(this$0);
                return;
            case 12:
                ((p) obj).getClass();
                Collections.emptyList();
                throw null;
            case 13:
                ((r) obj).getClass();
                throw null;
            case 14:
                v vVar = (v) obj;
                if (vVar.L) {
                    return;
                }
                l.a aVar3 = vVar.f16645q;
                aVar3.getClass();
                aVar3.m(vVar);
                return;
            case 15:
                n nVar = (n) obj;
                HashMap<Integer, HashSet<Integer>> map = n.f8612j;
                nVar.getClass();
                try {
                    nVar.w();
                    return;
                } finally {
                    nVar.r();
                }
            case 16:
                ((StarsRatingView) obj).createBitmap();
                return;
            case 17:
                ((d2) obj).b();
                return;
            default:
                Point point = PageView.f14079b0;
                ((PageView) obj).J(true, false);
                return;
        }
    }
}
