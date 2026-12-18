package b2;

import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.pg.control.Presentation;
import androidx.appcompat.widget.wps.system.i;
import c2.f;
import i2.k;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import w1.g;
import w1.l;
import w1.m;
import w1.n;

/* JADX INFO: loaded from: classes.dex */
public final class d implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Presentation f4700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4702c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f4703e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f4704f = new AtomicBoolean(false);
    public final Rectangle d = new Rectangle();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            d.this.h();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            d.this.h();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            d.this.h();
        }
    }

    public d(Presentation presentation) {
        this.f4700a = presentation;
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final void a() {
        this.f4701b = null;
        Presentation presentation = this.f4700a;
        presentation.a();
        if (presentation.getEditor().f4698b != null) {
            presentation.getEditor().d.clear();
        }
        g();
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final void b() {
        this.f4704f.set(true);
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final boolean c(String str) {
        Presentation presentation = this.f4700a;
        if (str == null) {
            return false;
        }
        this.f4701b = str;
        AtomicBoolean atomicBoolean = this.f4704f;
        try {
            atomicBoolean.set(false);
            if (presentation.getEditor().f4698b != null) {
                presentation.getEditor().d.clear();
                presentation.getEditor().f4698b.c();
            }
            this.f4702c = 0;
            int currentIndex = presentation.getCurrentIndex();
            while (!atomicBoolean.get()) {
                e(currentIndex);
                currentIndex++;
                if (currentIndex == presentation.getRealSlideCount()) {
                    currentIndex = 0;
                }
                if (currentIndex == presentation.getCurrentIndex()) {
                    if (presentation.getEditor().f4698b != null) {
                        presentation.getEditor().f4698b.k();
                        if (!presentation.getEditor().f4698b.h()) {
                            return false;
                        }
                        if (!presentation.getEditor().f4698b.i()) {
                            presentation.getEditor().f4698b.next();
                        }
                        this.f4703e.post(new a());
                        return true;
                    }
                }
                return false;
            }
            return false;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final boolean d() {
        if (this.f4701b == null) {
            return false;
        }
        Presentation presentation = this.f4700a;
        if (presentation.getEditor().f4698b == null) {
            return false;
        }
        boolean zJ = presentation.getEditor().f4698b.j();
        this.f4703e.post(new b());
        return zJ;
    }

    public final void e(int i10) {
        int iF;
        n nVar;
        k kVar;
        int iIndexOf;
        this = this;
        Presentation presentation = this.f4700a;
        f fVarB = presentation.f2731h.b(i10);
        int i11 = 0;
        while (true) {
            g gVarE = null;
            if (fVarB.f4848a) {
                iF = fVarB.d;
                if (iF <= 0) {
                    fVarB.f4852f = new ArrayList();
                    int i12 = 0;
                    for (g gVar : fVarB.f4851e) {
                        if (gVar.getType() == 6) {
                            int i13 = 0;
                            while (true) {
                                l[] lVarArr = ((m) gVar).f17428k;
                                if (i13 < lVarArr.length) {
                                    l lVar = i13 >= lVarArr.length ? null : lVarArr[i13];
                                    if (lVar != null && (nVar = lVar.f17425e) != null) {
                                        fVarB.f4852f.add(nVar);
                                        i12++;
                                    }
                                    i13++;
                                }
                            }
                        } else {
                            fVarB.f4852f.add(gVar);
                            i12++;
                        }
                    }
                    fVarB.d = i12;
                    iF = i12;
                }
            } else {
                iF = fVarB.f();
            }
            if (i11 >= iF || this.f4704f.get()) {
                return;
            }
            if (!fVarB.f4848a) {
                gVarE = fVarB.e(i11);
            } else if (i11 >= 0 && i11 < fVarB.f4852f.size()) {
                gVarE = (g) fVarB.f4852f.get(i11);
            }
            g gVar2 = gVarE;
            if (gVar2 != null && gVar2.getType() == 1 && (kVar = ((n) gVar2).f17438l) != null && kVar.f12265b - kVar.f12264a != 0) {
                int i14 = -1;
                int i15 = -1;
                while (i15 >= i14 && i15 < kVar.f12265b) {
                    if (i15 >= 0) {
                        presentation.getRenderersDoc();
                        String text = kVar.getText();
                        String str = this.f4701b;
                        iIndexOf = text.indexOf(str, str.length() + i15);
                    } else {
                        presentation.getRenderersDoc();
                        iIndexOf = kVar.getText().indexOf(this.f4701b);
                    }
                    int i16 = iIndexOf;
                    if (i16 >= 0) {
                        if (presentation.getEditor().f4698b != null) {
                            ArrayList arrayList = presentation.getEditor().d;
                            if (!arrayList.contains(gVar2)) {
                                arrayList.add(gVar2);
                            }
                            g2.f fVar = presentation.getEditor().f4698b;
                            int i17 = this.f4702c;
                            this.f4702c = i17 + 1;
                            fVar.f11426a.add(new g2.e(i17, i10, gVar2, i16, this.f4701b.length() + i16));
                        }
                        i14 = -1;
                        i15 = i16;
                    } else {
                        i15 = -2;
                        i14 = -1;
                    }
                }
            }
            i11++;
            this = this;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final boolean f() {
        if (this.f4701b == null) {
            return false;
        }
        Presentation presentation = this.f4700a;
        if (presentation.getEditor().f4698b == null) {
            return false;
        }
        boolean next = presentation.getEditor().f4698b.next();
        this.f4703e.post(new c());
        return next;
    }

    public final void g() {
        Presentation presentation = this.f4700a;
        if (presentation == null || presentation.getView() == null || presentation.getView().getListView() == null) {
            return;
        }
        presentation.getView().getListView().postInvalidate();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    public final void h() {
        int i10;
        Rectangle rectangle = this.d;
        Presentation presentation = this.f4700a;
        try {
            if (presentation.getEditor().f4698b == null) {
                return;
            }
            g2.f fVar = presentation.getEditor().f4698b;
            int i11 = fVar.f11427b;
            boolean z10 = false;
            if (i11 >= 0) {
                ArrayList<g2.e> arrayList = fVar.f11426a;
                if (i11 < arrayList.size()) {
                    i10 = arrayList.get(fVar.f11427b).f11423b;
                } else {
                    i10 = 0;
                }
            } else {
                i10 = 0;
            }
            if (i10 != presentation.getCurrentIndex()) {
                presentation.i(i10, true);
            } else {
                rectangle.setBounds(0, 0, 0, 0);
                presentation.getEditor().b(presentation.getEditor().f4698b.b(), rectangle);
                if (presentation.getView().getListView().k(rectangle.x, rectangle.f2535y)) {
                    z10 = true;
                } else {
                    presentation.getView().getListView().q(rectangle.x, rectangle.f2535y);
                }
            }
            if (z10) {
                g();
            }
            presentation.getControl().h(20, null);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
