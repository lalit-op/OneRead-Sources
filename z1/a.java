package z1;

import alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity;
import android.view.View;
import androidx.appcompat.widget.wps.fc.pdf.PDFLib;
import androidx.appcompat.widget.wps.pdf.PDFView;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.system.i;
import androidx.appcompat.widget.wps.system.j;
import androidx.appcompat.widget.wps.system.r;

/* JADX INFO: loaded from: classes.dex */
public final class a extends androidx.appcompat.widget.wps.system.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f19631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f19632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PDFView f19633c;

    /* JADX INFO: renamed from: z1.a$a, reason: collision with other inner class name */
    public class RunnableC0239a implements Runnable {
        public RunnableC0239a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PDFView pDFView;
            APageListView aPageListView;
            a aVar = a.this;
            if (aVar.f19631a || (aPageListView = (pDFView = aVar.f19633c).f2702e) == null) {
                return;
            }
            pDFView.f2703f = pDFView.d.getAllPagesSize();
            ((alldocumentreader.office.viewer.filereader.viewer.wps.g) pDFView.f2700b.i()).h();
            aPageListView.f2794e = true;
            aPageListView.requestLayout();
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f19635a;

        public b(Object obj) {
            this.f19635a = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f19631a) {
                return;
            }
            j jVarI = aVar.f19632b.i();
            ((Boolean) this.f19635a).booleanValue();
            jVarI.getClass();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f19631a) {
                return;
            }
            aVar.i().getClass();
        }
    }

    public a(g gVar, PDFLib pDFLib) {
        this.f19632b = gVar;
        this.f19633c = new PDFView(((alldocumentreader.office.viewer.filereader.viewer.wps.g) gVar.i()).f1483g.getApplicationContext(), pDFLib, this);
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final b1.b b() {
        return this.f19632b.b();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final r c() {
        return this.f19632b.c();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final void dispose() {
        this.f19631a = true;
        PDFView pDFView = this.f19633c;
        z1.b bVar = pDFView.f2701c;
        if (bVar != null) {
            bVar.f19642f = null;
            bVar.f19639b = null;
        }
        if (bVar != null) {
            bVar.f19642f = null;
            bVar.f19639b = null;
            pDFView.f2701c = null;
        }
        PDFLib pDFLib = pDFView.d;
        if (pDFLib != null) {
            pDFLib.setStopFlagSync(1);
            pDFView.d = null;
        }
        APageListView aPageListView = pDFView.f2702e;
        if (aPageListView != null) {
            aPageListView.b();
        }
        pDFView.f2700b = null;
        this.f19633c = null;
        this.f19632b = null;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final boolean f() {
        return this.f19632b.f();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final byte g() {
        return (byte) 3;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final View getView() {
        return this.f19633c;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final void h(int i10, Object obj) {
        PDFView pDFView;
        Runnable cVar;
        switch (i10) {
            case 19:
                PDFView pDFView2 = this.f19633c;
                if (pDFView2.d.hasPasswordSync()) {
                    g gVar = pDFView2.f2700b;
                    gVar.i().getClass();
                    gVar.k();
                    return;
                }
                return;
            case 20:
                pDFView = this.f19633c;
                cVar = new c();
                break;
            case 22:
                if (f()) {
                    ((alldocumentreader.office.viewer.filereader.viewer.wps.g) i()).f1483g.onBackPressed();
                    return;
                }
                return;
            case 26:
                this.f19633c.post(new b(obj));
                return;
            case 536870917:
                int[] iArr = (int[]) obj;
                this.f19633c.f2702e.s(iArr[0] / 10000.0f, iArr[1], iArr[2], true);
                return;
            case 536870925:
                this.f19633c.f2702e.p();
                return;
            case 536870926:
                this.f19633c.f2702e.n();
                return;
            case 536870930:
                pDFView = this.f19633c;
                cVar = new RunnableC0239a();
                break;
            case 536870933:
                this.f19633c.setFitSize(((Integer) obj).intValue());
                return;
            case 536870942:
                this.f19633c.getListView().getCurrentPageView().c();
                return;
            case 1610612736:
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue < 0 || iIntValue >= this.f19633c.getPageCount()) {
                    return;
                }
                this.f19633c.f2702e.t(iIntValue);
                return;
            default:
                return;
        }
        pDFView.post(cVar);
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final j i() {
        return this.f19632b.i();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final i j() {
        return this.f19633c.getFind();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final void k() {
        this.f19632b.k();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final Object n(int i10) {
        switch (i10) {
            case 536870917:
                return Float.valueOf(this.f19633c.getZoom());
            case 536870918:
                return Float.valueOf(this.f19633c.getFitZoom());
            case 536870923:
                return Integer.valueOf(this.f19633c.getPageCount());
            case 536870924:
                return Integer.valueOf(this.f19633c.getCurrentPageNumber());
            case 536870934:
                PDFView pDFView = this.f19633c;
                if (pDFView != null) {
                    return Integer.valueOf(pDFView.getFitSizeState());
                }
            case 536870928:
            case 536870929:
            case 536870931:
            case 536870932:
            default:
                return null;
            case 536870936:
                return null;
            case 1610612737:
                throw null;
            case 1610612738:
                throw null;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final WPSViewerActivity q() {
        return ((alldocumentreader.office.viewer.filereader.viewer.wps.g) i()).f1483g;
    }
}
