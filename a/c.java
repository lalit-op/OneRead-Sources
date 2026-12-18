package a;

import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.pages.FileSearchActivity;
import alldocumentreader.office.viewer.filereader.pages.StorageActivity;
import alldocumentreader.office.viewer.filereader.pages.list.q;
import alldocumentreader.office.viewer.filereader.view.FakeLoadingProgressBar;
import alldocumentreader.office.viewer.filereader.view.GuideLayout;
import alldocumentreader.office.viewer.filereader.view.LoadingView;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PdfEditActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.e0;
import alldocumentreader.office.viewer.filereader.viewer.pdf.guide.ConfirmEditGuideLayout;
import alldocumentreader.office.viewer.filereader.viewer.pdf.scroll.ZjScrollHandle2;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSScrollHandle;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSViewerScrollHandleInter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.EditText;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Map;
import lib.zj.pdfeditor.PageView;
import u8.w;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f5a = i10;
        this.f6b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v33, types: [alldocumentreader.office.viewer.filereader.viewer.pdf.d0] */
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
        int i10 = this.f5a;
        int i11 = 1;
        Object obj = this.f6b;
        switch (i10) {
            case 0:
                MainActivity mainActivity = (MainActivity) obj;
                MainActivity.a aVar = MainActivity.L;
                kotlin.jvm.internal.f.f(mainActivity, fd.b.t("TWgFc2cw", "OQ9lCmfK"));
                if (mainActivity.f11107b) {
                    mainActivity.a0(false);
                }
                break;
            case 1:
                h.m mVar = (h.m) obj;
                int i12 = h.m.L;
                kotlin.jvm.internal.f.f(mVar, fd.b.t("EGgkc0Aw", "KT3NGoCV"));
                AppCompatImageView appCompatImageView = mVar.x;
                if (appCompatImageView != null) {
                    appCompatImageView.setVisibility(0);
                    break;
                }
                break;
            case 2:
                f8.b bVar = (f8.b) obj;
                FileSearchActivity.a aVar2 = FileSearchActivity.f563w;
                if (bVar != null) {
                    bVar.u0();
                }
                break;
            case 3:
                FileSearchActivity fileSearchActivity = (FileSearchActivity) obj;
                FileSearchActivity.a aVar3 = FileSearchActivity.f563w;
                kotlin.jvm.internal.f.f(fileSearchActivity, fd.b.t("BmgHc0Ew", "zUEkyScx"));
                EditText editText = fileSearchActivity.f564m;
                if (editText != null) {
                    try {
                        editText.post(new alldocumentreader.office.viewer.filereader.main.a(4, editText, fileSearchActivity));
                    } catch (Exception e4) {
                        e4.printStackTrace();
                        return;
                    }
                    break;
                }
                break;
            case 4:
                StorageActivity storageActivity = (StorageActivity) obj;
                StorageActivity.a aVar4 = StorageActivity.f612w;
                kotlin.jvm.internal.f.f(storageActivity, fd.b.t("EGgkc0Aw", "uVBZk2fX"));
                RecyclerView recyclerView = storageActivity.f615j;
                RecyclerView.o layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    q qVar = storageActivity.f617l;
                    linearLayoutManager.scrollToPositionWithOffset((qVar != null ? qVar.getItemCount() : 1) - 1, 0);
                }
                break;
            case 5:
                FakeLoadingProgressBar this$0 = (FakeLoadingProgressBar) obj;
                int i13 = FakeLoadingProgressBar.f1076f;
                kotlin.jvm.internal.f.f(this$0, "this$0");
                FakeLoadingProgressBar.a aVar5 = this$0.f1081e;
                if (aVar5 != null) {
                    aVar5.a(this$0.f1080c);
                }
                break;
            case 6:
                PDFPreviewActivity.this.f1265p0 = false;
                break;
            case 7:
                final e0 e0Var = (e0) obj;
                int i14 = e0.B0;
                e0Var.getClass();
                ?? r0 = new GuideLayout.a() { // from class: alldocumentreader.office.viewer.filereader.viewer.pdf.d0
                    @Override // alldocumentreader.office.viewer.filereader.view.GuideLayout.a
                    public final void a(GuideLayout guideLayout) {
                        PDFPreviewActivity pDFPreviewActivity = e0Var.A0;
                        pDFPreviewActivity.O0 = 2;
                        PDFPreviewActivity.W(pDFPreviewActivity);
                    }
                };
                String str = PDFPreviewActivity.f1235q1;
                PDFPreviewActivity pDFPreviewActivity = e0Var.A0;
                pDFPreviewActivity.O0 = pDFPreviewActivity.N0(r0) ? 1 : -1;
                PDFPreviewActivity.W(pDFPreviewActivity);
                break;
            case 8:
                for (Map.Entry<vh.d, View> entry : ((PdfEditActivity.a) obj).f1324a.t.d.entrySet()) {
                    if (entry.getKey().f17316a) {
                        View value = entry.getValue();
                        if (value instanceof PageView) {
                            PageView pageView = (PageView) value;
                            pageView.z();
                            th.b<Void, Boolean> bVar2 = pageView.f14092m;
                            if (bVar2 != null) {
                                bVar2.a();
                                pageView.f14092m = null;
                            }
                            pageView.f14093n = null;
                            pageView.f14094o = null;
                            pageView.J(false, false);
                            pageView.I();
                        }
                    }
                }
                break;
            case 9:
                ConfirmEditGuideLayout confirmEditGuideLayout = (ConfirmEditGuideLayout) obj;
                int i15 = ConfirmEditGuideLayout.f1370v;
                kotlin.jvm.internal.f.f(confirmEditGuideLayout, fd.b.t("BmgHc0Ew", "h2efDf0d"));
                View view = confirmEditGuideLayout.t;
                if (view != null) {
                    String strT = fd.b.t("EHIsbhdsLHRZbyNZ", "ymNZT1Wx");
                    Context context = confirmEditGuideLayout.getContext();
                    kotlin.jvm.internal.f.e(context, fd.b.t("B28jdAF4dA==", "6J2G4xW8"));
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, strT, 0.0f, (int) (((double) (context.getResources().getDisplayMetrics().density * 5.0f)) + 0.5d));
                    objectAnimatorOfFloat.setDuration(1500L);
                    objectAnimatorOfFloat.setRepeatCount(-1);
                    objectAnimatorOfFloat.setRepeatMode(2);
                    objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                    objectAnimatorOfFloat.start();
                    break;
                }
                break;
            case 10:
                int i16 = ZjScrollHandle2.f1420s;
                ((ZjScrollHandle2) obj).c();
                break;
            case 11:
                ((WPSScrollHandle) obj).B = true;
                break;
            case 12:
                WPSViewerScrollHandleInter wPSViewerScrollHandleInter = (WPSViewerScrollHandleInter) obj;
                int i17 = WPSViewerScrollHandleInter.t;
                kotlin.jvm.internal.f.f(wPSViewerScrollHandleInter, fd.b.t("BmgHc0Ew", "djalI9GZ"));
                LoadingView loadingView = wPSViewerScrollHandleInter.d;
                if (loadingView != null) {
                    loadingView.setVisibility(8);
                }
                if (loadingView != null) {
                    ProgressBar progressBar = loadingView.d;
                    if (progressBar != null) {
                        progressBar.clearAnimation();
                    }
                    loadingView.f1106e = null;
                }
                break;
            case 13:
                alldocumentreader.office.viewer.filereader.viewer.wps.search.d dVar = (alldocumentreader.office.viewer.filereader.viewer.wps.search.d) obj;
                kotlin.jvm.internal.f.f(dVar, fd.b.t("EGgkc0Aw", "grdV88Av"));
                Log.d(dVar.f1573a, fd.b.t("Hm8JIAFpKW05c3M=", "7MBGaVt9"));
                break;
            case 14:
                w wVar = (w) obj;
                u8.b.a aVarJ = wVar.J();
                wVar.O(aVarJ, 1028, new u8.d(aVarJ, i11));
                wVar.f16510f.c();
                break;
            case 15:
                ((com.google.android.exoplayer2.source.hls.k) ((com.google.android.exoplayer2.source.hls.m.a) obj)).s();
                break;
            default:
                Object obj2 = com.google.firebase.installations.a.f8481m;
                ((com.google.firebase.installations.a) obj).c(false);
                break;
        }
    }
}
