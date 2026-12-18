package b2;

import alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity;
import android.view.View;
import androidx.appcompat.widget.wps.pg.control.PGPrintMode;
import androidx.appcompat.widget.wps.pg.control.Presentation;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.system.i;
import androidx.appcompat.widget.wps.system.j;
import androidx.appcompat.widget.wps.system.r;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public final class a extends androidx.appcompat.widget.wps.system.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Presentation f4686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f4687c;
    public boolean d;

    /* JADX INFO: renamed from: b2.a$a, reason: collision with other inner class name */
    public class RunnableC0038a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f4688a;

        public RunnableC0038a(Object obj) {
            this.f4688a = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f4685a) {
                return;
            }
            j jVarI = aVar.f4687c.i();
            ((Boolean) this.f4688a).booleanValue();
            jVarI.getClass();
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f4690a;

        public b(Object obj) {
            this.f4690a = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f4685a) {
                return;
            }
            j jVarI = aVar.f4687c.i();
            jVarI.getClass();
        }
    }

    public class c extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f4692a;

        public c(Object obj) {
            this.f4692a = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f4685a) {
                return;
            }
            j jVarI = aVar.f4687c.i();
            jVarI.getClass();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f4685a || aVar.i() == null) {
                return;
            }
            aVar.i().getClass();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f4685a) {
                return;
            }
            aVar.i().getClass();
        }
    }

    public a(g gVar, c2.d dVar) {
        this.f4687c = gVar;
        this.f4686b = new Presentation(((alldocumentreader.office.viewer.filereader.viewer.wps.g) i()).f1483g, dVar, this);
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final b1.b b() {
        return this.f4687c.b();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final r c() {
        g gVar = this.f4687c;
        if (gVar == null) {
            return null;
        }
        return gVar.c();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final void dispose() {
        this.f4685a = true;
        Presentation presentation = this.f4686b;
        presentation.f2730g = null;
        presentation.f2731h.a();
        presentation.f2731h = null;
        this.f4686b = null;
        this.f4687c = null;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final boolean f() {
        return this.f4687c.f();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final byte g() {
        return (byte) 2;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final View getView() {
        return this.f4686b;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final void h(int i10, Object obj) {
        Presentation presentation;
        Runnable runnableC0038a;
        Presentation presentation2;
        int currentIndex;
        Presentation presentation3 = this.f4686b;
        if (presentation3 == null) {
        }
        boolean z10 = true;
        PGPrintMode pGPrintMode = presentation3.f2732i;
        switch (i10) {
            case -268435456:
            case 1342177281:
                presentation3.postInvalidate();
                break;
            case 19:
                presentation3.getClass();
                if (((int) (pGPrintMode.getZoom() * 100.0f)) == 100) {
                    pGPrintMode.d.s(pGPrintMode.getFitZoom(), Integer.MIN_VALUE, Integer.MIN_VALUE, true);
                }
                break;
            case 20:
                presentation3.post(new d());
                break;
            case 22:
                if (f()) {
                    ((alldocumentreader.office.viewer.filereader.viewer.wps.g) i()).f1483g.onBackPressed();
                }
                break;
            case 26:
                if (presentation3.getParent() != null) {
                    presentation = this.f4686b;
                    runnableC0038a = new RunnableC0038a(obj);
                    presentation.post(runnableC0038a);
                }
                break;
            case 27:
                if (presentation3.getParent() == null) {
                    new c(obj).start();
                } else {
                    presentation = this.f4686b;
                    runnableC0038a = new b(obj);
                    presentation.post(runnableC0038a);
                }
                break;
            case 536870917:
                int[] iArr = (int[]) obj;
                pGPrintMode.d.s(iArr[0] / 10000.0f, iArr[1], iArr[2], true);
                this.f4686b.post(new e());
                break;
            case 536870920:
                String str = ((t1.a) obj).f16146b;
                if (str != null) {
                    try {
                        ((alldocumentreader.office.viewer.filereader.viewer.wps.g) i()).f(str);
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 536870925:
                if (presentation3.getCurrentIndex() > 0) {
                    presentation2 = this.f4686b;
                    currentIndex = presentation2.getCurrentIndex() - 1;
                    presentation2.i(currentIndex, false);
                }
                break;
            case 536870926:
                if (presentation3.getCurrentIndex() < this.f4686b.getRealSlideCount() - 1) {
                    presentation2 = this.f4686b;
                    currentIndex = presentation2.getCurrentIndex() + 1;
                    presentation2.i(currentIndex, false);
                }
                break;
            case 536870927:
                if (this.d) {
                    if (presentation3.f2726b < presentation3.getRealSlideCount()) {
                        presentation3.post(new b2.e(presentation3));
                        pGPrintMode.d.t(presentation3.f2726b);
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        this.d = false;
                        this.f4686b.post(new b2.b(this));
                    }
                }
                break;
            case 536870933:
                presentation3.setFitSize(((Integer) obj).intValue());
                break;
            case 1342177280:
                new Vector().add(presentation3.getCurrentSlide().f4853g.f4847b);
                break;
            case 1342177282:
                int iIntValue = ((Integer) obj).intValue();
                Presentation presentation4 = this.f4686b;
                if (presentation4 != null && iIntValue >= 0 && iIntValue < presentation4.getSlideCount()) {
                    this.d = false;
                    if (iIntValue >= this.f4686b.getRealSlideCount()) {
                        this.d = true;
                        i().getClass();
                        this.f4687c.k();
                    }
                    this.f4686b.i(iIntValue, false);
                }
                break;
            case 1358954498:
                presentation3.g();
                break;
            case 1358954503:
                presentation3.setAnimationDuration(((Integer) obj).intValue());
                break;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final j i() {
        g gVar = this.f4687c;
        if (gVar == null) {
            return null;
        }
        return gVar.i();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final i j() {
        Presentation presentation = this.f4686b;
        if (presentation == null) {
            return null;
        }
        return presentation.getFind();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final void k() {
        this.f4687c.k();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final Object n(int i10) {
        Presentation presentation = this.f4686b;
        if (presentation == null) {
            return null;
        }
        switch (i10) {
            case 536870917:
                return Float.valueOf(presentation.getZoom());
            case 536870918:
                return Float.valueOf(presentation.getFitZoom());
            case 536870923:
                return Integer.valueOf(presentation.getSlideCount());
            case 536870924:
                return Integer.valueOf(presentation.getCurrentIndex() + 1);
            case 536870925:
                synchronized (presentation) {
                    break;
                }
                return Boolean.FALSE;
            case 536870926:
                presentation.h();
                return Boolean.FALSE;
            case 536870928:
            case 536870931:
            case 1358954506:
            default:
                return null;
            case 536870934:
                return Integer.valueOf(presentation.getFitSizeState());
            case 536870935:
                return Integer.valueOf(presentation.getRealSlideCount());
            case 536870936:
                return null;
            case 1342177283:
                throw null;
            case 1342177284:
                throw null;
            case 1342177285:
                throw null;
            case 1358954496:
                return Boolean.FALSE;
            case 1358954501:
                return Boolean.FALSE;
            case 1358954502:
                return Boolean.FALSE;
            case 1358954504:
                throw null;
            case 1358954505:
                throw null;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.b, androidx.appcompat.widget.wps.system.g
    public final boolean o() {
        this.f4686b.getClass();
        return false;
    }

    @Override // androidx.appcompat.widget.wps.system.b, androidx.appcompat.widget.wps.system.g
    public final int p() {
        Presentation presentation = this.f4686b;
        if (presentation == null) {
            return 0;
        }
        return presentation.getCurrentIndex() + 1;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final WPSViewerActivity q() {
        return ((alldocumentreader.office.viewer.filereader.viewer.wps.g) this.f4687c.i()).f1483g;
    }
}
