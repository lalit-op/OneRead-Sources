package h;

import alldocumentreader.office.viewer.filereader.view.LoadingView;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.q;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSScrollHandle2;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSViewerScrollHandleInter;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;
import androidx.recyclerview.widget.RecyclerView;
import com.drojian.pdfedit.relation.db.PdfPreviewEntity;
import com.drojian.pdfscanner.baselib.data.LanCode;
import com.my.target.g1;
import java.util.ArrayList;
import ka.z;
import lib.zj.pdfeditor.ZjPDFCore;
import th.w;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11715c;

    public /* synthetic */ o(int i10, Object obj, Object obj2) {
        this.f11713a = i10;
        this.f11714b = obj;
        this.f11715c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0150  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        ZjPDFCore zjPDFCore;
        ZjPDFCore zjPDFCore2;
        int i10 = this.f11713a;
        int i11 = 0;
        Object obj = this.f11715c;
        Object obj2 = this.f11714b;
        switch (i10) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) obj2;
                p pVar = (p) obj;
                kotlin.jvm.internal.f.f(pVar, fd.b.t("BmgHc0Ew", "lHox0Obg"));
                h hVar = pVar.f11717l0;
                if (hVar != null) {
                    ArrayList<LanCode> arrayList = hVar.f11680i;
                    int size = arrayList.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        if (arrayList.get(i12) == hVar.f11681j) {
                            i11 = i12;
                        }
                    }
                }
                recyclerView.scrollToPosition(i11);
                break;
            case 1:
                PDFPreviewActivity pDFPreviewActivity = (PDFPreviewActivity) obj2;
                Bundle bundle = (Bundle) obj;
                String str = PDFPreviewActivity.f1235q1;
                Intent intent = pDFPreviewActivity.getIntent();
                pDFPreviewActivity.q0 = (PdfPreviewEntity) intent.getSerializableExtra(fd.b.t("F2gidztwKWY=", "AG8pRoPg"));
                boolean booleanExtra = intent.getBooleanExtra(fd.b.t("AWQkdA==", "eDc8AWZC"), false);
                pDFPreviewActivity.H0 = booleanExtra;
                pDFPreviewActivity.I0 = booleanExtra;
                s2.b.f15972e = null;
                w.f16379a.clear();
                ZjPDFCore zjPDFCore3 = pDFPreviewActivity.f1277x0;
                if (zjPDFCore3 == null) {
                    zjPDFCore = pDFPreviewActivity.f1277x0;
                    if (zjPDFCore != null && zjPDFCore.countPages() == 0) {
                        pDFPreviewActivity.f1277x0 = null;
                    }
                    if (pDFPreviewActivity.f1277x0 == null) {
                        int i13 = s.d.f15912o0;
                        s.d.a.a(2, new v.b(pDFPreviewActivity, 2)).y0(pDFPreviewActivity.getSupportFragmentManager());
                        i11 = 1;
                    }
                } else {
                    if (zjPDFCore3.needsPassword()) {
                        pDFPreviewActivity.f1281z0 = 1;
                        if (TextUtils.isEmpty(pDFPreviewActivity.f1279y0) || (zjPDFCore2 = pDFPreviewActivity.f1277x0) == null || !zjPDFCore2.authenticatePassword(pDFPreviewActivity.f1279y0)) {
                            int i14 = w.b.f17327s0;
                            q qVar = new q(pDFPreviewActivity, bundle);
                            fd.b.t("CGk+dAFuKHI=", "hu1FhGmd");
                            w.b bVar = new w.b();
                            bVar.f17332p0 = qVar;
                            bVar.q0 = false;
                            pDFPreviewActivity.X0 = bVar;
                            a.i.n("PWUTYThsdA==", "O8YuMLP9", v6.a.f17007a, fd.b.t("AnILdgxldw==", "lW7vadym"), fd.b.t("B2k8dw1wU3NDdyVyN19CaDV3", "byqYR2Pe"));
                            pDFPreviewActivity.X0.y0(pDFPreviewActivity.getSupportFragmentManager());
                        } else {
                            pDFPreviewActivity.e0(bundle);
                        }
                    } else {
                        pDFPreviewActivity.f1281z0 = -1;
                        zjPDFCore = pDFPreviewActivity.f1277x0;
                        if (zjPDFCore != null) {
                            pDFPreviewActivity.f1277x0 = null;
                        }
                        if (pDFPreviewActivity.f1277x0 == null) {
                            int i15 = s.d.f15912o0;
                            s.d.a.a(2, new v.b(pDFPreviewActivity, 2)).y0(pDFPreviewActivity.getSupportFragmentManager());
                        }
                    }
                    i11 = 1;
                }
                if (i11 == 0) {
                    pDFPreviewActivity.e0(bundle);
                    ZjPDFCore zjPDFCore4 = pDFPreviewActivity.f1277x0;
                    if (zjPDFCore4 != null) {
                        fd.b.t("E1AGTwtG", "QDTTDEH6").equals(zjPDFCore4.fileFormat());
                    }
                    break;
                }
                break;
            case 2:
                WPSViewerScrollHandleInter wPSViewerScrollHandleInter = (WPSViewerScrollHandleInter) obj2;
                View view = (View) obj;
                int i16 = WPSViewerScrollHandleInter.t;
                kotlin.jvm.internal.f.f(wPSViewerScrollHandleInter, fd.b.t("EGgkc0Aw", "Lkv8rBRo"));
                kotlin.jvm.internal.f.f(view, fd.b.t("QHYkZXc=", "dCBsbZzx"));
                wPSViewerScrollHandleInter.addView(view, new RelativeLayout.LayoutParams(-1, -1));
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(13, -1);
                LoadingView loadingView = wPSViewerScrollHandleInter.d;
                if (loadingView != null) {
                    loadingView.setVisibility(8);
                }
                wPSViewerScrollHandleInter.addView(loadingView, layoutParams);
                if (view instanceof APageListView) {
                    wPSViewerScrollHandleInter.f1531a = (APageListView) view;
                    WPSScrollHandle2 wPSScrollHandle2 = wPSViewerScrollHandleInter.f1532b;
                    if (wPSScrollHandle2 != null) {
                        wPSScrollHandle2.setupLayout(wPSViewerScrollHandleInter);
                    }
                    WPSScrollHandle2 wPSScrollHandle3 = wPSViewerScrollHandleInter.f1532b;
                    if (wPSScrollHandle3 != null) {
                        wPSScrollHandle3.setListView(wPSViewerScrollHandleInter.f1531a);
                    }
                    APageListView aPageListView = wPSViewerScrollHandleInter.f1531a;
                    if (aPageListView != null) {
                        aPageListView.setScrollHandleListener(wPSViewerScrollHandleInter);
                    }
                    break;
                }
                break;
            case 3:
                com.google.android.exoplayer2.audio.a.C0055a c0055a = (com.google.android.exoplayer2.audio.a.C0055a) obj2;
                c0055a.getClass();
                int i17 = z.f13456a;
                c0055a.f5809b.k((Exception) obj);
                break;
            case 4:
                la.o.a aVar = (la.o.a) obj2;
                aVar.getClass();
                int i18 = z.f13456a;
                aVar.f13899b.onVideoSizeChanged((la.p) obj);
                break;
            case 5:
                rd.a aVar2 = (rd.a) obj2;
                Runnable runnable = (Runnable) obj;
                Process.setThreadPriority(aVar2.f15857c);
                StrictMode.ThreadPolicy threadPolicy = aVar2.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                break;
            case 6:
                rd.h.b bVar2 = (rd.h.b) obj;
                try {
                    ((Runnable) obj2).run();
                } catch (Exception e4) {
                    ((rd.h.a) bVar2).a(e4);
                }
                break;
            default:
                ((g1) obj2).c((Context) obj);
                break;
        }
    }
}
