package k2;

import alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity;
import android.text.ClipboardManager;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.wps.ss.control.ExcelView;
import androidx.appcompat.widget.wps.ss.control.Spreadsheet;
import androidx.appcompat.widget.wps.ss.sheetbar.SheetBar;
import androidx.appcompat.widget.wps.system.i;
import androidx.appcompat.widget.wps.system.j;
import androidx.appcompat.widget.wps.system.r;
import java.io.File;
import java.util.ArrayList;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public final class a extends androidx.appcompat.widget.wps.system.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.appcompat.widget.wps.system.g f13194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Spreadsheet f13196c;
    public ExcelView d;

    /* JADX INFO: renamed from: k2.a$a, reason: collision with other inner class name */
    public class RunnableC0144a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f13197a;

        public RunnableC0144a(Object obj) {
            this.f13197a = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f13195b) {
                return;
            }
            j jVarI = aVar.f13194a.i();
            ((Boolean) this.f13197a).booleanValue();
            jVarI.getClass();
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f13199a;

        public b(Object obj) {
            this.f13199a = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f13195b) {
                return;
            }
            j jVarI = aVar.f13194a.i();
            jVarI.getClass();
        }
    }

    public class c extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f13201a;

        public c(Object obj) {
            this.f13201a = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f13195b) {
                return;
            }
            j jVarI = aVar.f13194a.i();
            jVarI.getClass();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f13195b) {
                return;
            }
            aVar.i().getClass();
            aVar.G();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f13195b) {
                return;
            }
            aVar.G();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f13195b) {
                return;
            }
            aVar.G();
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f13195b) {
                return;
            }
            aVar.i().getClass();
        }
    }

    public a(androidx.appcompat.widget.wps.system.g gVar, n2.e eVar, String str) {
        this.f13194a = gVar;
        ExcelView excelView = new ExcelView(((alldocumentreader.office.viewer.filereader.viewer.wps.g) i()).f1483g, str, eVar, this);
        this.d = excelView;
        this.f13196c = excelView.getSpreadsheet();
    }

    public final void G() {
        this.f13196c.post(new g());
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final b1.b b() {
        return this.f13194a.b();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final r c() {
        androidx.appcompat.widget.wps.system.g gVar = this.f13194a;
        if (gVar == null) {
            return null;
        }
        return gVar.c();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final void dispose() {
        this.f13195b = true;
        this.f13194a = null;
        this.f13196c = null;
        ExcelView excelView = this.d;
        if (excelView == null) {
            excelView.d = null;
            Spreadsheet spreadsheet = excelView.f2734b;
            if (spreadsheet != null) {
                spreadsheet.f2736a = null;
                spreadsheet.f2742h = null;
                spreadsheet.f2743i = null;
                spreadsheet.f2744j = null;
                w2.g gVar = spreadsheet.f2745k;
                if (gVar != null) {
                    gVar.d = null;
                    gVar.f17472a = null;
                    w2.d dVar = gVar.f17473b;
                    if (dVar != null) {
                        dVar.f17465a = null;
                        dVar.d = null;
                        gVar.f17473b = null;
                    }
                    w2.c cVar = gVar.f17474c;
                    if (cVar != null) {
                        cVar.f17462a = null;
                        cVar.d = null;
                        gVar.f17474c = null;
                    }
                    w2.b bVar = gVar.f17481k;
                    if (bVar != null) {
                        bVar.f17452a = null;
                        w2.a aVar = bVar.f17453b;
                        if (aVar != null) {
                            aVar.f17451a = null;
                            bVar.f17453b = null;
                        }
                        bVar.f17458h = null;
                        if (bVar.f17455e != null) {
                            bVar.f17455e = null;
                        }
                        t2.f fVar = bVar.f17456f;
                        if (fVar != null) {
                            if (((l2.a) fVar.f16171b) != null) {
                                fVar.f16171b = null;
                            }
                            if (((t2.e) fVar.f16172c) != null) {
                                fVar.f16172c = null;
                            }
                            bVar.f17456f = null;
                        }
                        bVar.f17457g = null;
                        bVar.f17460j = null;
                        if (bVar.f17461k != null) {
                            bVar.f17461k = null;
                        }
                        gVar.f17481k = null;
                    }
                    w2.e eVar = gVar.f17479i;
                    if (eVar != null) {
                        eVar.f17468a = null;
                        eVar.f17469b = null;
                        eVar.f17470c = null;
                        gVar.f17479i = null;
                    }
                    if (gVar.f17482l != null) {
                        gVar.f17482l = null;
                    }
                    if (gVar.f17483m != null) {
                        gVar.f17483m = null;
                    }
                    t2.c cVar2 = gVar.f17488r;
                    if (cVar2 != null) {
                        cVar2.f16159a = null;
                        cVar2.f16160b = null;
                        cVar2.f16161c = null;
                        gVar.f17488r = null;
                    }
                    ArrayList arrayList = gVar.f17489s;
                    if (arrayList != null) {
                        arrayList.clear();
                        gVar.f17489s = null;
                    }
                    gVar.f17486p = null;
                    gVar.f17476f = null;
                    gVar.f17487q = null;
                    spreadsheet.f2745k = null;
                }
                k2.d dVar2 = spreadsheet.f2746l;
                if (dVar2 != null) {
                    dVar2.g();
                    spreadsheet.f2746l = null;
                }
                k2.c cVar3 = spreadsheet.f2747m;
                if (cVar3 != null) {
                    cVar3.f13208a = null;
                    spreadsheet.f2747m = null;
                }
            }
            excelView.f2735c = null;
            this.d = null;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final boolean f() {
        return this.f13194a.f();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final byte g() {
        return (byte) 1;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final View getView() {
        return this.d;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final void h(int i10, Object obj) {
        Spreadsheet spreadsheet;
        Runnable runnableC0144a;
        Spreadsheet spreadsheet2;
        Runnable dVar;
        switch (i10) {
            case -268435456:
                this.f13196c.postInvalidate();
                break;
            case 19:
                ExcelView excelView = this.d;
                Spreadsheet spreadsheet3 = excelView.f2734b;
                int iLastIndexOf = spreadsheet3.f2742h.lastIndexOf(File.separator);
                if (iLastIndexOf > 0) {
                    spreadsheet3.f2742h = spreadsheet3.f2742h.substring(iLastIndexOf + 1);
                }
                spreadsheet3.f2743i.h(1073741824, spreadsheet3.f2742h + " : " + spreadsheet3.f2744j.k(0).f14686m);
                if (spreadsheet3.f2745k == null) {
                    spreadsheet3.f2745k = new w2.g(spreadsheet3, spreadsheet3.f2744j.k(0));
                }
                spreadsheet3.d = true;
                if (spreadsheet3.f2744j.k(0).j() != 2) {
                    spreadsheet3.f2744j.k(0).f14694v = spreadsheet3;
                    spreadsheet3.f2743i.h(26, Boolean.TRUE);
                }
                spreadsheet3.post(new k2.e(spreadsheet3));
                spreadsheet3.postInvalidate();
                if (excelView.f2733a) {
                    excelView.f2735c = new SheetBar(excelView.getContext(), excelView.d, excelView.getResources().getDisplayMetrics().widthPixels);
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams.addRule(x1.a.f18667b != 2 ? 12 : 10);
                    excelView.addView(excelView.f2735c, layoutParams);
                    break;
                }
                break;
            case 22:
                if (this.f13194a.f()) {
                    ((alldocumentreader.office.viewer.filereader.viewer.wps.g) i()).f1483g.onBackPressed();
                }
                break;
            case 26:
                Spreadsheet spreadsheet4 = this.f13196c;
                if (spreadsheet4 != null && spreadsheet4.getParent() != null) {
                    spreadsheet = this.f13196c;
                    runnableC0144a = new RunnableC0144a(obj);
                    spreadsheet.post(runnableC0144a);
                    break;
                }
                break;
            case 27:
                Spreadsheet spreadsheet5 = this.f13196c;
                if (spreadsheet5 == null || spreadsheet5.getParent() == null) {
                    new c(obj).start();
                } else {
                    spreadsheet = this.f13196c;
                    runnableC0144a = new b(obj);
                    spreadsheet.post(runnableC0144a);
                }
                break;
            case 268435458:
                ((ClipboardManager) ((alldocumentreader.office.viewer.filereader.viewer.wps.g) i()).f1483g.getSystemService("clipboard")).setText(this.f13196c.getActiveCellContent());
                break;
            case 536870914:
                r rVarC = c();
                String activeCellContent = this.f13196c.getActiveCellContent();
                WPSViewerActivity wPSViewerActivity = ((alldocumentreader.office.viewer.filereader.viewer.wps.g) i()).f1483g;
                rVarC.getClass();
                r.i(wPSViewerActivity, activeCellContent);
                break;
            case 536870917:
                this.f13196c.setZoom(((int[]) obj)[0] / 10000.0f);
                spreadsheet2 = this.f13196c;
                dVar = new d();
                spreadsheet2.post(dVar);
                break;
            case 536870919:
                G();
                break;
            case 536870920:
                t1.a activeCellHyperlink = this.f13196c.getActiveCellHyperlink();
                if (activeCellHyperlink != null) {
                    try {
                        int i11 = activeCellHyperlink.f16145a;
                        if (i11 == 2) {
                            String str = activeCellHyperlink.f16146b;
                            int iIndexOf = str.indexOf("!");
                            String strReplace = str.substring(0, iIndexOf).replace("'", "");
                            String strSubstring = str.substring(iIndexOf + 1, str.length());
                            int iJ = rb.a.J(strSubstring);
                            int iB = rb.a.B(strSubstring);
                            this.f13196c.getWorkbook().l(strReplace).n(iJ, iB);
                            this.d.a(strReplace);
                            int i12 = iJ - 1;
                            int i13 = iB - 1;
                            w2.g sheetView = this.f13196c.getSheetView();
                            if (i12 < 0) {
                                i12 = 0;
                            }
                            sheetView.h(i12, i13 >= 0 ? i13 : 0);
                            ((z0.c) i()).a(20, null);
                            this.f13196c.postInvalidate();
                        } else if (i11 == 3 || i11 == 1) {
                            ((alldocumentreader.office.viewer.filereader.viewer.wps.g) i()).f(activeCellHyperlink.f16146b);
                        } else {
                            this.f13194a.h(17, "not supported hyperlink!");
                        }
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 536870921:
                if (this.f13194a.m() != null) {
                    this.f13194a.m().abortReader();
                }
                break;
            case 536870925:
                if (this.f13196c.getEventManage() != null) {
                    this.f13196c.getEventManage().onScroll(null, null, 0.0f, (-this.f13196c.getHeight()) + 10);
                    Spreadsheet spreadsheet6 = this.f13196c;
                    if (spreadsheet6 != null) {
                        spreadsheet6.post(new k2.b(this));
                    }
                    spreadsheet2 = this.f13196c;
                    dVar = new e();
                    spreadsheet2.post(dVar);
                }
                break;
            case 536870926:
                if (this.f13196c.getEventManage() != null) {
                    this.f13196c.getEventManage().onScroll(null, null, 0.0f, this.f13196c.getHeight() - 10);
                    Spreadsheet spreadsheet7 = this.f13196c;
                    if (spreadsheet7 != null) {
                        spreadsheet7.post(new k2.b(this));
                    }
                    spreadsheet2 = this.f13196c;
                    dVar = new f();
                    spreadsheet2.post(dVar);
                }
                break;
            case 536870942:
                this.f13196c.g();
                break;
            case 1073741825:
                ExcelView excelView2 = this.d;
                int iIntValue = ((Integer) obj).intValue();
                excelView2.f2734b.h(iIntValue);
                if (!excelView2.f2733a) {
                    ((z0.c) excelView2.d.i()).a(1073741828, Integer.valueOf(iIntValue));
                } else {
                    excelView2.f2735c.a(iIntValue, false);
                }
                break;
            case 1073741829:
                ExcelView excelView3 = this.d;
                excelView3.f2733a = false;
                excelView3.removeView(excelView3.f2735c);
                break;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final j i() {
        androidx.appcompat.widget.wps.system.g gVar = this.f13194a;
        if (gVar == null) {
            return null;
        }
        return gVar.i();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final i j() {
        return this.f13196c;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final void k() {
        this.f13194a.k();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final Object n(int i10) {
        switch (i10) {
            case 536870917:
                return Float.valueOf(this.f13196c.getZoom());
            case 536870918:
                return Float.valueOf(this.f13196c.getFitZoom());
            case 536870923:
                return Integer.valueOf(this.f13196c.getSheetCount());
            case 536870924:
                return Integer.valueOf(this.f13196c.getCurrentSheetNumber());
            case 536870928:
            case 536870936:
                return null;
            case 1073741826:
                Vector vector = new Vector();
                n2.e workbook = this.f13196c.getWorkbook();
                int size = workbook.f14698c.size();
                for (int i11 = 0; i11 < size; i11++) {
                    vector.add(workbook.k(i11).f14686m);
                }
                return vector;
            case 1073741827:
                throw null;
            default:
                return null;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.b, androidx.appcompat.widget.wps.system.g
    public final int p() {
        return this.d.getCurrentViewIndex();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final WPSViewerActivity q() {
        return ((alldocumentreader.office.viewer.filereader.viewer.wps.g) this.f13194a.i()).f1483g;
    }
}
