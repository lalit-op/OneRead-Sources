package alldocumentreader.office.viewer.filereader.viewer.pdf;

import android.view.View;
import android.widget.Adapter;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import lib.zj.pdfeditor.PDFPageAdapter;
import lib.zj.pdfeditor.PDFPageView;
import lib.zj.pdfeditor.PageView;
import lib.zj.pdfeditor.SearchTask;
import lib.zj.pdfeditor.ZjPDFCore;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ZjPDFCore f1395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f1396b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PDFPreviewActivity f1397c;

    public s(PDFPreviewActivity pDFPreviewActivity, ZjPDFCore zjPDFCore) {
        this.f1397c = pDFPreviewActivity;
        this.f1395a = zjPDFCore;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PDFPreviewActivity pDFPreviewActivity = this.f1397c;
        SearchTask searchTask = pDFPreviewActivity.f1251i0;
        ZjPDFCore zjPDFCore = this.f1395a;
        if (searchTask != null) {
            searchTask.f14189b = zjPDFCore;
        }
        e0 e0Var = pDFPreviewActivity.t;
        if (e0Var != null) {
            Adapter adapter = e0Var.f14132a;
            if (adapter instanceof PDFPageAdapter) {
                ((PDFPageAdapter) adapter).setNewCore(zjPDFCore);
            }
            HashMap<vh.d, View> map = e0Var.d;
            for (Map.Entry<vh.d, View> entry : map.entrySet()) {
                if (entry.getKey().f17316a) {
                    View value = entry.getValue();
                    if (value instanceof PDFPageView) {
                        ((PDFPageView) value).setNewCore(zjPDFCore);
                    }
                }
            }
            Iterator<WeakReference<View>> it = e0Var.f14135e.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view instanceof PDFPageView) {
                    ((PDFPageView) view).setNewCore(zjPDFCore);
                }
            }
            if (this.f1396b) {
                for (Map.Entry<vh.d, View> entry2 : map.entrySet()) {
                    if (entry2.getKey().f17316a) {
                        View value2 = entry2.getValue();
                        if (value2 instanceof PageView) {
                            PageView pageView = (PageView) value2;
                            th.b<Void, Boolean> bVar = pageView.f14092m;
                            if (bVar != null) {
                                bVar.a();
                                pageView.f14092m = null;
                            }
                            pageView.I();
                            pageView.J(true, true);
                        }
                    }
                }
            }
            pDFPreviewActivity.t.C();
        }
        s.b bVar2 = pDFPreviewActivity.f1240c1;
        if (bVar2 != null) {
            bVar2.q0 = zjPDFCore.countPages();
        }
    }
}
