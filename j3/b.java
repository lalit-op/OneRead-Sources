package j3;

import alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Handler;
import android.text.ClipboardManager;
import android.view.View;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;
import androidx.appcompat.widget.wps.system.i;
import androidx.appcompat.widget.wps.system.j;
import androidx.appcompat.widget.wps.system.r;
import androidx.appcompat.widget.wps.wp.control.PrintWord;
import androidx.appcompat.widget.wps.wp.control.WPPageListItem;
import androidx.appcompat.widget.wps.wp.control.Word;
import java.util.Iterator;
import m3.k;

/* JADX INFO: loaded from: classes.dex */
public final class b extends androidx.appcompat.widget.wps.system.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.appcompat.widget.wps.system.g f12722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Word f12723c;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f12724a;

        public a(Object obj) {
            this.f12724a = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            if (bVar.f12721a) {
                return;
            }
            j jVarI = bVar.f12722b.i();
            ((Boolean) this.f12724a).booleanValue();
            jVarI.getClass();
        }
    }

    /* JADX INFO: renamed from: j3.b$b, reason: collision with other inner class name */
    public class RunnableC0136b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f12726a;

        public RunnableC0136b(Object obj) {
            this.f12726a = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            if (bVar.f12721a) {
                return;
            }
            j jVarI = bVar.f12722b.i();
            jVarI.getClass();
        }
    }

    public class c extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f12728a;

        public c(Object obj) {
            this.f12728a = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            if (bVar.f12721a) {
                return;
            }
            j jVarI = bVar.f12722b.i();
            jVarI.getClass();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            if (bVar.f12721a) {
                return;
            }
            bVar.i().getClass();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            if (bVar.f12721a) {
                return;
            }
            bVar.f12722b.i().getClass();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b.this.i().getClass();
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            if (bVar.f12721a) {
                return;
            }
            Word word = bVar.f12723c;
            b1.b bVarB = word.f2900j.b();
            if (bVarB != null) {
                try {
                    if (word.getCurrentRootType() == 2) {
                        ((WPPageListItem) word.f2908r.getListView().getCurrentPageView()).a();
                        return;
                    }
                    u1.c cVar = u1.c.f16393c;
                    boolean z10 = cVar.f16396b;
                    cVar.f16396b = true;
                    z0.a aVar = (z0.a) bVarB;
                    Bitmap bitmapB = aVar.b(word.getWidth(), word.getHeight());
                    if (bitmapB == null) {
                        return;
                    }
                    float zoom = word.getZoom();
                    float f10 = -word.getScrollX();
                    float f11 = -word.getScrollY();
                    if (bitmapB.getWidth() != word.getWidth() || bitmapB.getHeight() != word.getHeight()) {
                        float zoom2 = word.getZoom() * Math.min(bitmapB.getWidth() / word.getWidth(), bitmapB.getHeight() / word.getHeight());
                        m3.j jVar = word.f2906p;
                        float fMin = ((jVar != null ? ((float) jVar.f12670m.getWidth()) * zoom2 : 0.0f) > ((float) bitmapB.getWidth()) || word.getCurrentRootType() == 1) ? Math.min((word.getScrollX() / zoom) * zoom2, (word.getWordWidth() * zoom2) - bitmapB.getWidth()) : 0.0f;
                        float fMin2 = Math.min((word.getScrollY() / zoom) * zoom2, (word.getWordHeight() * zoom2) - word.getHeight());
                        f10 = -Math.max(0.0f, fMin);
                        f11 = -Math.max(0.0f, fMin2);
                        zoom = zoom2;
                    }
                    Canvas canvas = new Canvas(bitmapB);
                    canvas.translate(f10, f11);
                    canvas.drawColor(-7829368);
                    if (word.getCurrentRootType() == 0) {
                        word.f2906p.s(0, 0, zoom, canvas);
                    } else if (word.getCurrentRootType() == 1) {
                        word.f2907q.s(0, 0, zoom, canvas);
                    }
                    aVar.a(bitmapB);
                    cVar.f16396b = z10;
                } catch (Exception unused) {
                }
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            if (bVar.f12721a) {
                return;
            }
            bVar.i().getClass();
        }
    }

    public b(androidx.appcompat.widget.wps.system.g gVar, i2.f fVar) {
        this.f12722b = gVar;
        this.f12723c = new Word(((alldocumentreader.office.viewer.filereader.viewer.wps.g) gVar.i()).f1483g.getApplicationContext(), fVar, this);
    }

    public final void G() {
        this.f12723c.post(new g());
    }

    public final void H() {
        this.f12723c.post(new h());
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final b1.b b() {
        return this.f12722b.b();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final r c() {
        return this.f12722b.c();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final void dispose() {
        PrintWord.b bVar;
        this.f12721a = true;
        Word word = this.f12723c;
        word.f2900j = null;
        if (word.f2902l != null) {
            word.f2902l = null;
        }
        g2.a aVar = word.f2903m;
        if (aVar != null) {
            aVar.l();
            word.f2903m = null;
        }
        j3.d dVar = word.f2904n;
        if (dVar != null) {
            dVar.g();
            word.f2904n = null;
        }
        m3.j jVar = word.f2906p;
        if (jVar != null) {
            jVar.dispose();
            word.f2906p = null;
        }
        m3.h hVar = word.f2907q;
        if (hVar != null) {
            hVar.dispose();
            word.f2907q = null;
        }
        j3.c cVar = word.f2905o;
        if (cVar != null) {
            cVar.f12735a = null;
            word.f2905o = null;
        }
        if (word.t != null) {
            word.t = null;
        }
        i2.f fVar = word.f2901k;
        if (fVar != null) {
            fVar.dispose();
            word.f2901k = null;
        }
        PrintWord printWord = word.f2908r;
        if (printWord != null) {
            printWord.f2880e = null;
            APageListView aPageListView = printWord.f2881f;
            if (aPageListView != null) {
                aPageListView.b();
            }
            Handler handler = printWord.f2877a;
            if (handler != null && (bVar = printWord.f2878b) != null) {
                handler.removeCallbacks(bVar);
            }
            printWord.f2883h = null;
            printWord.f2884i = null;
        }
        word.setOnClickListener(null);
        word.f2901k = null;
        word.f2909s = null;
        word.f2910u = null;
        this.f12723c = null;
        this.f12722b = null;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final boolean f() {
        return this.f12722b.f();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final byte g() {
        return (byte) 0;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final View getView() {
        return this.f12723c;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.appcompat.widget.wps.system.g
    public final void h(int i10, Object obj) {
        Word word;
        Runnable aVar;
        float f10;
        Word word2;
        Runnable dVar;
        float width;
        int height;
        m3.j jVar;
        j2.e eVar;
        int iIntValue = 0;
        switch (i10) {
            case -268435456:
                this.f12723c.postInvalidate();
                break;
            case 19:
                Word word3 = this.f12723c;
                m3.h hVar = word3.f2907q;
                if (hVar != null) {
                    hVar.G();
                } else {
                    word3.f2906p.G();
                }
                word3.d = true;
                if (word3.getCurrentRootType() != 2) {
                    word3.post(new j3.f(word3));
                    break;
                }
                break;
            case 20:
                H();
                break;
            case 22:
                this.f12723c.post(new e());
                if (f()) {
                    ((alldocumentreader.office.viewer.filereader.viewer.wps.g) i()).f1483g.onBackPressed();
                }
                break;
            case 26:
                if (this.f12723c.getParent() != null) {
                    word = this.f12723c;
                    aVar = new a(obj);
                    word.post(aVar);
                }
                break;
            case 27:
                if (this.f12723c.getParent() == null) {
                    new c(obj).start();
                } else {
                    word = this.f12723c;
                    aVar = new RunnableC0136b(obj);
                    word.post(aVar);
                }
                break;
            case 268435458:
                ((ClipboardManager) q().getSystemService("clipboard")).setText(this.f12723c.getHighlight().a());
                break;
            case 536870914:
                Word word4 = this.f12723c;
                i2.f document = word4.getDocument();
                long jB = word4.getHighlight().b();
                long jG = word4.getHighlight().g();
                String strB = jB != jG ? document.b(jB, jG) : "";
                r rVarC = word4.getControl().c();
                WPSViewerActivity wPSViewerActivity = ((alldocumentreader.office.viewer.filereader.viewer.wps.g) word4.getControl().i()).f1483g;
                rVarC.getClass();
                r.i(wPSViewerActivity, strB);
                break;
            case 536870917:
                int[] iArr = (int[]) obj;
                Word word5 = this.f12723c;
                float f11 = iArr[0] / 10000.0f;
                int width2 = iArr[1];
                int height2 = iArr[2];
                int i11 = word5.f2895e;
                if (i11 != 0) {
                    if (i11 == 2) {
                        word5.f2908r.f2881f.s(f11, width2, height2, true);
                    } else if (i11 == 1) {
                        f10 = word5.f2899i;
                        word5.f2899i = f11;
                    } else {
                        f10 = 1.0f;
                    }
                    word2 = this.f12723c;
                    dVar = new d();
                    word2.post(dVar);
                } else {
                    f10 = word5.f2898h;
                    word5.f2898h = f11;
                    rb.a.P(word5.f2906p, f11);
                }
                if (width2 == Integer.MIN_VALUE && height2 == Integer.MIN_VALUE) {
                    width2 = word5.getWidth() / 2;
                    height2 = word5.getHeight() / 2;
                }
                if (word5.getCurrentRootType() != 0 || (jVar = word5.f2906p) == null || (eVar = jVar.f12670m) == null) {
                    width = word5.getWidth();
                    height = word5.getHeight();
                } else {
                    width = eVar.getWidth();
                    height = word5.f2906p.f12670m.getHeight();
                }
                float f12 = height;
                int i12 = (int) (f12 * f10);
                int i13 = (int) (f10 * width);
                word5.scrollBy((int) ((((int) (width * f11)) - i13) * (((word5.getScrollX() + width2) * 1.0f) / i13)), (int) ((((int) (f12 * f11)) - i12) * (((word5.getScrollY() + height2) * 1.0f) / i12)));
                word2 = this.f12723c;
                dVar = new d();
                word2.post(dVar);
                break;
            case 536870920:
                t1.a aVar2 = (t1.a) obj;
                if (aVar2 != null) {
                    try {
                        if (aVar2.f16145a != 5) {
                            ((alldocumentreader.office.viewer.filereader.viewer.wps.g) i()).f(aVar2.f16146b);
                        } else {
                            r rVarC2 = c();
                            if (rVarC2.f2868h == null) {
                                rVarC2.f2868h = new q1.b(0);
                            }
                            q1.a aVar3 = (q1.a) rVarC2.f2868h.f15381b.get(aVar2.f16146b);
                            if (aVar3 != null) {
                                fd.b.G(this.f12723c, aVar3.f15379a);
                            }
                        }
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 536870922:
                G();
                break;
            case 536870925:
                if (this.f12723c.getCurrentRootType() != 1) {
                    Word word6 = this.f12723c;
                    word6.d(word6.getCurrentPageNumber() - 2, 536870925);
                } else if (this.f12723c.getEventManage() != null) {
                    this.f12723c.getEventManage().onScroll(null, null, 0.0f, (-this.f12723c.getHeight()) + 10);
                }
                if (this.f12723c.getCurrentRootType() == 2) {
                }
                H();
                G();
                break;
            case 536870926:
                if (this.f12723c.getCurrentRootType() != 1) {
                    Word word7 = this.f12723c;
                    word7.d(word7.getCurrentPageNumber(), 536870926);
                } else if (this.f12723c.getEventManage() != null) {
                    this.f12723c.getEventManage().onScroll(null, null, 0.0f, this.f12723c.getHeight() + 10);
                }
                if (this.f12723c.getCurrentRootType() == 2) {
                }
                H();
                G();
                break;
            case 536870933:
                this.f12723c.setFitSize(((Integer) obj).intValue());
                break;
            case 536870942:
                this.f12723c.getPrintWord().getListView().getCurrentPageView().c();
                break;
            case 805306368:
                this.f12723c.getStatus().f12720a = !this.f12723c.getStatus().f12720a;
                break;
            case 805306369:
                if (obj != null) {
                    iIntValue = ((Integer) obj).intValue();
                } else if (this.f12723c.getCurrentRootType() == 0) {
                    iIntValue = 1;
                }
                this.f12723c.e(iIntValue);
                H();
                if (iIntValue == 2) {
                }
                G();
                break;
            case 805306370:
                this.f12723c.d(((Integer) obj).intValue(), 805306370);
                if (this.f12723c.getCurrentRootType() == 2) {
                }
                H();
                G();
                break;
            case 805306373:
                if (this.f12723c.getCurrentRootType() == 1) {
                    this.f12723c.setExportImageAfterZoom(true);
                    Word word8 = this.f12723c;
                    m3.h hVar2 = word8.f2907q;
                    if (hVar2 != null) {
                        hVar2.A = false;
                        hVar2.f14305p = false;
                        word8.post(new j3.g(word8));
                    }
                }
                break;
            case 805306375:
                if (this.f12723c.getCurrentRootType() != 2) {
                    this.f12723c.e(2);
                    H();
                    break;
                }
                break;
            case 805306376:
                Word word9 = this.f12723c;
                if (word9 != null) {
                    m3.j jVar2 = word9.f2906p;
                    if (jVar2 != null) {
                        Iterator it = jVar2.f14324u.iterator();
                        while (true) {
                            boolean z10 = false;
                            while (true) {
                                if (it.hasNext()) {
                                    k kVar = (k) it.next();
                                    if (!z10) {
                                        int size = jVar2.f14324u.size();
                                        if (k.H(kVar.f14327r, size) || k.H(kVar.f14328s, size)) {
                                        }
                                    }
                                    z10 = true;
                                } else if (z10) {
                                    word9.f2900j.h(536870922, null);
                                }
                            }
                        }
                    }
                    if (this.f12723c.getParent() != null) {
                        word2 = this.f12723c;
                        dVar = new f();
                        word2.post(dVar);
                    } else {
                        i().getClass();
                    }
                }
                break;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final j i() {
        return this.f12722b.i();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final i j() {
        return this.f12723c.getFind();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final void k() {
        this.f12722b.k();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final Object n(int i10) {
        switch (i10) {
            case 536870917:
                return Float.valueOf(this.f12723c.getZoom());
            case 536870918:
                return Float.valueOf(this.f12723c.getFitZoom());
            case 536870923:
                return Integer.valueOf(this.f12723c.getPageCount());
            case 536870924:
                return Integer.valueOf(this.f12723c.getCurrentPageNumber());
            case 536870934:
                Word word = this.f12723c;
                if (word != null) {
                    return Integer.valueOf(word.getFitSizeState());
                }
            case 536870928:
            case 536870931:
            default:
                return null;
            case 536870936:
                return null;
            case 805306368:
                return Boolean.valueOf(this.f12723c.getStatus().f12720a);
            case 805306371:
                throw null;
            case 805306372:
                throw null;
            case 805306374:
                return Integer.valueOf(this.f12723c.getCurrentRootType());
        }
    }

    @Override // androidx.appcompat.widget.wps.system.b, androidx.appcompat.widget.wps.system.g
    public final int p() {
        return this.f12723c.getCurrentPageNumber();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final WPSViewerActivity q() {
        return ((alldocumentreader.office.viewer.filereader.viewer.wps.g) i()).f1483g;
    }
}
