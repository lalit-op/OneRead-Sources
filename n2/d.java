package n2;

import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.ss.control.Spreadsheet;
import j2.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import k2.f;
import w1.g;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f14675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14677c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14678e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14681h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14682i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public short f14683j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f14686m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a f14687n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f14690q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public short f14693u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public p2.a f14694v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayList f14695w;
    public ArrayList x;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f14685l = 2.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f14692s = 18;
    public int t = 72;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public short f14684k = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public HashMap f14688o = new HashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f14689p = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f14679f = 2.1474836E9f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f14680g = 2.1474836E9f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f14691r = new ArrayList();

    public final void a(b bVar) {
        int iMax;
        if (bVar == null) {
            return;
        }
        this.f14688o.put(Integer.valueOf(bVar.d), bVar);
        if (this.f14688o.size() == 1) {
            iMax = bVar.d;
            this.f14676b = iMax;
        } else {
            this.f14676b = Math.min(this.f14676b, bVar.d);
            iMax = Math.max(this.f14677c, bVar.d);
        }
        this.f14677c = iMax;
    }

    public final void b(w1.b bVar) {
        this.f14691r.add(bVar);
    }

    public final void c() {
        int i10;
        int i11;
        if (this.f14675a.f14706l) {
            this.d = Math.min(this.d, Variant.VT_ILLEGAL);
            i10 = this.f14678e;
            i11 = FunctionEval.FunctionID.EXTERNAL_FUNC;
        } else {
            this.d = Math.min(this.d, 1048575);
            i10 = this.f14678e;
            i11 = 16383;
        }
        this.f14678e = Math.min(i10, i11);
    }

    public void d() {
        this.f14675a = null;
        this.f14686m = null;
        this.f14694v = null;
        a aVar = this.f14687n;
        if (aVar != null) {
            aVar.a();
            this.f14687n = null;
        }
        HashMap map = this.f14688o;
        if (map != null) {
            for (b bVar : map.values()) {
                Iterator<a> it = bVar.f14672h.values().iterator();
                while (it.hasNext()) {
                    it.next().a();
                }
                bVar.f14672h.clear();
                c cVar = bVar.f14671g;
                if (cVar != null) {
                    cVar.b();
                    bVar.f14671g = null;
                }
                bVar.f14666a = null;
                bVar.f14672h = null;
            }
            this.f14688o.clear();
            this.f14688o = null;
        }
        ArrayList arrayList = this.f14689p;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((l2.a) it2.next()).getClass();
            }
            this.f14689p.clear();
            this.f14689p = null;
        }
        ArrayList arrayList2 = this.f14690q;
        if (arrayList2 != null) {
            arrayList2.clear();
            this.f14690q = null;
        }
        ArrayList arrayList3 = this.f14691r;
        if (arrayList3 != null) {
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                ((g) it3.next()).dispose();
            }
            this.f14691r.clear();
            this.f14691r = null;
        }
        if (this.f14695w != null) {
            m();
            this.f14695w = null;
        }
        ArrayList arrayList4 = this.x;
        if (arrayList4 != null) {
            arrayList4.clear();
            this.x = null;
        }
    }

    public final float e(int i10) {
        if (this.f14690q != null) {
            int i11 = 0;
            while (i11 < this.f14690q.size()) {
                int i12 = i11 + 1;
                q2.a aVar = (q2.a) this.f14690q.get(i11);
                if (aVar.f15382a <= i10 && aVar.f15383b >= i10) {
                    return aVar.f15384c;
                }
                i11 = i12;
            }
        }
        return this.t;
    }

    public final int f(int i10) {
        if (this.f14690q != null) {
            int i11 = 0;
            while (i11 < this.f14690q.size()) {
                int i12 = i11 + 1;
                q2.a aVar = (q2.a) this.f14690q.get(i11);
                if (aVar.f15382a <= i10 && aVar.f15383b >= i10) {
                    return aVar.f15385e;
                }
                i11 = i12;
            }
        }
        return 0;
    }

    public final l2.a g(int i10) {
        if (i10 < 0 || i10 >= this.f14689p.size()) {
            return null;
        }
        return (l2.a) this.f14689p.get(i10);
    }

    public final b h(int i10) {
        return (b) this.f14688o.get(Integer.valueOf(i10));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    public final b i(int i10) {
        b bVar = (b) this.f14688o.get(Integer.valueOf(i10));
        if (bVar != null) {
            return bVar;
        }
        ArrayList arrayList = this.f14690q;
        if (arrayList == null || arrayList.size() == 0) {
            return null;
        }
        int i11 = 0;
        while (i11 < this.f14690q.size()) {
            int i12 = i11 + 1;
            r2.e eVarF = this.f14675a.f(((q2.a) this.f14690q.get(i11)).f15385e);
            if (eVarF != null) {
                if (eVarF.h() == 0) {
                    eVarF.c();
                    if ((eVarF.f15696e.d & 16777215) == 16777215) {
                        if (eVarF.e() <= 0 || eVarF.g() > 0 || eVarF.f() > 0 || eVarF.d() > 0) {
                        }
                    }
                } else if (eVarF.e() <= 0) {
                }
                b bVar2 = new b(1);
                bVar2.d = i10;
                bVar2.f14670f = this.f14692s;
                bVar2.f14666a = this;
                bVar2.f14671g.c((short) 1, Boolean.TRUE);
                this.f14688o.put(Integer.valueOf(i10), bVar2);
                return bVar2;
            }
            i11 = i12;
        }
        return null;
    }

    public final synchronized short j() {
        return this.f14693u;
    }

    public final boolean k() {
        return this.f14693u == 2;
    }

    public final boolean l(int i10) {
        if (this.f14690q != null) {
            int i11 = 0;
            while (i11 < this.f14690q.size()) {
                int i12 = i11 + 1;
                q2.a aVar = (q2.a) this.f14690q.get(i11);
                if (aVar.f15382a <= i10 && aVar.f15383b >= i10) {
                    return aVar.d;
                }
                i11 = i12;
            }
        }
        return false;
    }

    public final void m() {
        ArrayList arrayList = this.f14695w;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                h hVar = (h) this.f14695w.get(i10);
                if (hVar != null) {
                    hVar.dispose();
                }
                i10 = i11;
            }
            this.f14695w.clear();
        }
        int i12 = this.f14676b;
        while (i12 <= this.f14677c) {
            int i13 = i12 + 1;
            b bVarH = h(i12);
            if (bVarH != null && !bVarH.d()) {
                bVarH.f(false);
                Iterator<a> it = bVarH.f14672h.values().iterator();
                while (it.hasNext()) {
                    it.next().f14665g.f15381b.remove((short) 4);
                }
            }
            i12 = i13;
        }
    }

    public final void n(int i10, int i11) {
        this.f14684k = (short) 0;
        this.d = i10;
        this.f14678e = i11;
        c();
        int i12 = 0;
        while (true) {
            if (i12 >= this.f14689p.size()) {
                break;
            }
            int i13 = i12 + 1;
            l2.a aVar = (l2.a) this.f14689p.get(i12);
            int i14 = aVar.f13709a;
            if (i14 <= i10 && i10 <= aVar.f13711c && aVar.f13710b <= i11 && i11 <= aVar.d) {
                this.d = i14;
                this.f14678e = aVar.f13710b;
            }
            i12 = i13;
        }
        this.f14687n = h(i10) != null ? h(i10).e(i11, true) : null;
    }

    public final void o(short s10) {
        float f10;
        int i10;
        p2.a aVar;
        Spreadsheet spreadsheet;
        androidx.appcompat.widget.wps.system.g gVar;
        this.f14693u = s10;
        if (s10 == 2 && (aVar = this.f14694v) != null && (gVar = (spreadsheet = (Spreadsheet) aVar).f2743i) != null && ((alldocumentreader.office.viewer.filereader.viewer.wps.g) gVar.i()).f1483g != null) {
            spreadsheet.post(new f(spreadsheet));
        }
        this.f14679f = 0.0f;
        this.f14680g = 0.0f;
        ArrayList<q2.a> arrayList = this.f14690q;
        int i11 = 0;
        if (arrayList != null) {
            for (q2.a aVar2 : arrayList) {
                int i12 = (aVar2.f15383b - aVar2.f15382a) + 1;
                i11 += i12;
                if (!aVar2.d) {
                    this.f14679f = (aVar2.f15384c * i12) + this.f14679f;
                }
            }
        }
        int size = this.f14688o.size();
        Iterator it = this.f14688o.values().iterator();
        while (it.hasNext()) {
            this.f14680g += ((b) it.next()).f14670f;
        }
        if (this.f14675a.f14706l) {
            this.f14679f += (256 - i11) * this.t;
            f10 = this.f14680g;
            i10 = 65536;
        } else {
            this.f14679f += (16384 - i11) * this.t;
            f10 = this.f14680g;
            i10 = 1048576;
        }
        this.f14680g = f10 + ((i10 - size) * this.f14692s);
    }
}
