package androidx.appcompat.widget.wps.system;

import alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity;
import android.app.ProgressDialog;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.wps.fc.doc.TXTKit;
import androidx.appcompat.widget.wps.fc.pdf.PDFLib;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class p extends androidx.appcompat.widget.wps.system.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2846c;
    public byte d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f2847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j f2848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b1.b f2849g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k f2850h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Toast f2851i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ProgressDialog f2852j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public n f2853k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.appcompat.widget.wps.system.b f2854l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final r f2855m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.appcompat.widget.wps.system.a f2856n;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f2857a;

        public a(Object obj) {
            this.f2857a = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            p pVar = p.this;
            if (pVar.f2844a) {
                return;
            }
            j jVar = pVar.f2848f;
            ((Boolean) this.f2857a).booleanValue();
            jVar.getClass();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            p pVar = p.this;
            if (pVar.f2844a) {
                return;
            }
            pVar.f2848f.getClass();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            p pVar = p.this;
            if (pVar.f2844a) {
                return;
            }
            pVar.f2848f.getClass();
        }
    }

    public p(j jVar) {
        this.f2848f = jVar;
        androidx.appcompat.widget.wps.system.a aVar = new androidx.appcompat.widget.wps.system.a(this);
        this.f2856n = aVar;
        Thread.setDefaultUncaughtExceptionHandler(aVar);
        this.f2855m = new r(this);
        new m(this);
        this.f2853k = new n(this, Looper.getMainLooper());
        boolean z10 = false;
        this.f2851i = Toast.makeText(q().getApplicationContext(), "", 0);
        String stringExtra = q().getIntent().getStringExtra("autoTest");
        if (stringExtra != null && stringExtra.equals("true")) {
            z10 = true;
        }
        this.f2846c = z10;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    public static void G(p pVar, Object obj) throws Exception {
        androidx.appcompat.widget.wps.system.b aVar;
        boolean z10;
        if (obj == null) {
            pVar.getClass();
            throw new Exception("Document with password");
        }
        byte b10 = pVar.d;
        if (b10 == 0) {
            aVar = new j3.b(pVar, (i2.f) obj);
        } else if (b10 == 1) {
            aVar = new k2.a(pVar, (n2.e) obj, pVar.f2847e);
        } else {
            if (b10 != 2) {
                if (b10 == 3) {
                    aVar = new z1.a(pVar, (PDFLib) obj);
                }
                if (pVar.d == 3 || !((PDFLib) obj).hasPasswordSync()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (pVar.d == 3 || !z10) {
                    ((alldocumentreader.office.viewer.filereader.viewer.wps.g) pVar.f2848f).h();
                }
                u1.c.f16393c.f16396b = true;
                pVar.f2853k.post(new o(pVar, z10));
            }
            aVar = new b2.a(pVar, (c2.d) obj);
        }
        pVar.f2854l = aVar;
        if (pVar.d == 3) {
            z10 = false;
        } else {
            z10 = false;
        }
        if (pVar.d == 3) {
            ((alldocumentreader.office.viewer.filereader.viewer.wps.g) pVar.f2848f).h();
        } else {
            ((alldocumentreader.office.viewer.filereader.viewer.wps.g) pVar.f2848f).h();
        }
        u1.c.f16393c.f16396b = true;
        pVar.f2853k.post(new o(pVar, z10));
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final b1.b b() {
        return this.f2849g;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final r c() {
        return this.f2855m;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final void dispose() {
        this.f2844a = true;
        androidx.appcompat.widget.wps.system.b bVar = this.f2854l;
        if (bVar != null) {
            bVar.dispose();
            this.f2854l = null;
        }
        k kVar = this.f2850h;
        if (kVar != null) {
            kVar.dispose();
            this.f2850h = null;
        }
        if (this.f2849g != null) {
            this.f2849g = null;
        }
        ProgressDialog progressDialog = this.f2852j;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f2852j = null;
        }
        this.f2848f = null;
        n nVar = this.f2853k;
        if (nVar != null) {
            nVar.removeCallbacksAndMessages(null);
            this.f2853k = null;
        }
        androidx.appcompat.widget.wps.system.a aVar = this.f2856n;
        if (aVar != null) {
            aVar.f2762a = null;
            this.f2856n = null;
        }
        this.f2851i = null;
        this.f2847e = null;
        System.gc();
        r rVar = this.f2855m;
        if (rVar != null) {
            rVar.f2869i = null;
            e eVar = rVar.f2862a;
            if (eVar != null) {
                eVar.f2831a = null;
                rVar.f2862a = null;
            }
            u1.e eVar2 = rVar.f2863b;
            if (eVar2 != null) {
                eVar2.g();
                ArrayList arrayList = eVar2.f16403c;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((u1.a) it.next()).f16388c = null;
                    }
                    arrayList.clear();
                }
                eVar2.f16402b.clear();
                eVar2.d = null;
                File file = new File(eVar2.f16401a);
                try {
                    u1.b bVar2 = eVar2.f16404e;
                    if (bVar2 != null) {
                        bVar2.b();
                    }
                    new u1.d(eVar2, file).start();
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                rVar.f2863b = null;
            }
            t1.b bVar3 = rVar.f2864c;
            if (bVar3 != null) {
                List list = (List) bVar3.f16148b;
                if (list != null) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        ((t1.a) it2.next()).f16146b = null;
                    }
                    ((List) bVar3.f16148b).clear();
                }
                Map map = (Map) bVar3.f16149c;
                if (map != null) {
                    map.clear();
                }
                rVar.f2864c = null;
            }
            l8.c cVar = rVar.d;
            if (cVar != null) {
                LinkedHashMap linkedHashMap = (LinkedHashMap) cVar.f13798a;
                if (linkedHashMap != null) {
                    Iterator it3 = linkedHashMap.keySet().iterator();
                    while (it3.hasNext()) {
                        s1.a aVar2 = (s1.a) linkedHashMap.get((Integer) it3.next());
                        s1.b[] bVarArr = aVar2.f15951c;
                        if (bVarArr != null) {
                            for (s1.b bVar4 : bVarArr) {
                                bVar4.f15955c = null;
                            }
                            aVar2.f15951c = null;
                        }
                    }
                    linkedHashMap.clear();
                }
                rVar.d = null;
            }
            c2.a aVar3 = rVar.f2865e;
            if (aVar3 != null) {
                List list2 = (List) aVar3.f4824a;
                if (list2 != null) {
                    list2.clear();
                    aVar3.f4824a = null;
                }
                rVar.f2865e = null;
            }
            r1.b bVar5 = rVar.f2866f;
            if (bVar5 != null) {
                List list3 = (List) bVar5.f15681a;
                if (list3 != null) {
                    list3.clear();
                    bVar5.f15681a = null;
                }
                rVar.f2866f = null;
            }
            n2.c cVar2 = rVar.f2867g;
            if (cVar2 != null) {
                cVar2.b();
                rVar.f2867g = null;
            }
            q1.b bVar6 = rVar.f2868h;
            if (bVar6 != null) {
                bVar6.a();
                rVar.f2868h = null;
            }
            a2.a aVar4 = rVar.f2870j;
            if (aVar4 != null) {
                aVar4.f112a = null;
                rVar.f2870j = null;
            }
            y2.a aVar5 = rVar.f2871k;
            if (aVar5 != null) {
                aVar5.f18839c.clear();
                aVar5.f18839c = null;
                rVar.f2871k = null;
            }
        }
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final boolean f() {
        return this.f2846c;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final byte g() {
        return this.d;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final View getView() {
        androidx.appcompat.widget.wps.system.b bVar = this.f2854l;
        if (bVar == null) {
            return null;
        }
        return bVar.getView();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final void h(int i10, Object obj) {
        n nVar;
        Runnable cVar;
        TXTKit tXTKitInstance;
        n nVar2;
        String str;
        String str2;
        if (i10 == 23 && this.f2850h != null) {
            androidx.appcompat.widget.wps.system.b bVar = this.f2854l;
            if (bVar != null) {
                bVar.h(i10, obj);
            }
            this.f2850h.dispose();
            this.f2850h = null;
        }
        j jVar = this.f2848f;
        if (jVar == null || ((z0.c) jVar).a(i10, obj)) {
            return;
        }
        if (i10 == -268435456) {
            getView().postInvalidate();
            return;
        }
        if (i10 == 0) {
            try {
                Message message = new Message();
                message.obj = obj;
                this.f2850h.dispose();
                message.what = 0;
                this.f2853k.handleMessage(message);
                return;
            } catch (Throwable th2) {
                this.f2855m.c().a(false, th2);
                return;
            }
        }
        if (i10 == 26) {
            n nVar3 = this.f2853k;
            if (nVar3 != null) {
                nVar3.post(new a(obj));
                return;
            }
            return;
        }
        if (i10 == 536870919) {
            this.f2854l.h(i10, obj);
            this.f2848f.getClass();
            return;
        }
        if (i10 == 536870921) {
            k kVar = this.f2850h;
            if (kVar != null) {
                kVar.abortReader();
                return;
            }
            return;
        }
        if (i10 == 17) {
            if (obj == null || !(obj instanceof String)) {
                return;
            }
            this.f2851i.setText((String) obj);
            this.f2851i.setGravity(17, 0, 0);
            this.f2851i.show();
            return;
        }
        if (i10 == 18) {
            this.f2851i.cancel();
            return;
        }
        if (i10 == 23) {
            nVar = this.f2853k;
            if (nVar == null) {
                return;
            } else {
                cVar = new c();
            }
        } else {
            if (i10 != 24) {
                if (i10 == 117440512) {
                    tXTKitInstance = TXTKit.instance();
                    nVar2 = this.f2853k;
                    str = this.f2847e;
                    str2 = (String) obj;
                } else {
                    if (i10 != 117440513) {
                        androidx.appcompat.widget.wps.system.b bVar2 = this.f2854l;
                        if (bVar2 != null) {
                            bVar2.h(i10, obj);
                            return;
                        }
                        return;
                    }
                    String[] strArr = (String[]) obj;
                    if (strArr.length != 2) {
                        return;
                    }
                    this.f2847e = strArr[0];
                    this.d = (byte) 0;
                    tXTKitInstance = TXTKit.instance();
                    nVar2 = this.f2853k;
                    str = this.f2847e;
                    str2 = strArr[1];
                }
                tXTKitInstance.reopenFile(this, nVar2, str, str2);
                return;
            }
            nVar = this.f2853k;
            if (nVar == null) {
                return;
            } else {
                cVar = new b();
            }
        }
        nVar.post(cVar);
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final j i() {
        return this.f2848f;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final i j() {
        return this.f2854l.j();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final void k() {
    }

    @Override // androidx.appcompat.widget.wps.system.b, androidx.appcompat.widget.wps.system.g
    public final k m() {
        return this.f2850h;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final Object n(int i10) {
        if (i10 == 1) {
            return this.f2847e;
        }
        androidx.appcompat.widget.wps.system.b bVar = this.f2854l;
        if (bVar == null) {
            return null;
        }
        if (i10 != 536870928 && i10 != 805306371 && i10 != 536870931 && i10 != 1342177283 && i10 != 1358954506) {
            return bVar.n(i10);
        }
        u1.c cVar = u1.c.f16393c;
        boolean z10 = cVar.f16396b;
        this.f2848f.getClass();
        cVar.f16396b = true;
        if (i10 == 536870928) {
            this.f2848f.getClass();
        }
        Object objN = this.f2854l.n(i10);
        if (i10 == 536870928) {
            this.f2848f.getClass();
        }
        cVar.f16396b = z10;
        return objN;
    }

    @Override // androidx.appcompat.widget.wps.system.b, androidx.appcompat.widget.wps.system.g
    public final int p() {
        return this.f2854l.p();
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public final WPSViewerActivity q() {
        return ((alldocumentreader.office.viewer.filereader.viewer.wps.g) this.f2848f).f1483g;
    }
}
