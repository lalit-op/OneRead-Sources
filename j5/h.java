package j5;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements Cloneable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f12782u = {2, 1, 3, 4};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f12783v = new a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final ThreadLocal<t3.b<Animator, b>> f12784w = new ThreadLocal<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<o> f12794k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList<o> f12795l;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c f12802s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12785a = getClass().getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f12786b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f12787c = -1;
    public TimeInterpolator d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<Integer> f12788e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<View> f12789f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public w5.g f12790g = new w5.g(2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w5.g f12791h = new w5.g(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m f12792i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f12793j = f12782u;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<Animator> f12796m = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f12797n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f12798o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f12799p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList<d> f12800q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList<Animator> f12801r = new ArrayList<>();
    public androidx.appcompat.widget.wps.system.b t = f12783v;

    public static class a extends androidx.appcompat.widget.wps.system.b {
        @Override // androidx.appcompat.widget.wps.system.b
        public final Path u(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f12803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f12804b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final o f12805c;
        public final z d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final h f12806e;

        public b(View view, String str, h hVar, y yVar, o oVar) {
            this.f12803a = view;
            this.f12804b = str;
            this.f12805c = oVar;
            this.d = yVar;
            this.f12806e = hVar;
        }
    }

    public static abstract class c {
    }

    public interface d {
        void a();

        void b();

        void c();

        void d();

        void e(h hVar);
    }

    public static void c(w5.g gVar, View view, o oVar) {
        ((t3.b) gVar.f17521a).put(view, oVar);
        int id2 = view.getId();
        if (id2 >= 0) {
            SparseArray sparseArray = (SparseArray) gVar.f17522b;
            if (sparseArray.indexOfKey(id2) >= 0) {
                sparseArray.put(id2, null);
            } else {
                sparseArray.put(id2, view);
            }
        }
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        String strK = n4.n.h.k(view);
        if (strK != null) {
            if (((t3.b) gVar.d).containsKey(strK)) {
                ((t3.b) gVar.d).put(strK, null);
            } else {
                ((t3.b) gVar.d).put(strK, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                t3.e eVar = (t3.e) gVar.f17523c;
                if (eVar.f16191a) {
                    eVar.d();
                }
                if (a.m.n(eVar.f16192b, eVar.d, itemIdAtPosition) < 0) {
                    n4.n.c.r(view, true);
                    eVar.f(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) eVar.e(itemIdAtPosition, null);
                if (view2 != null) {
                    n4.n.c.r(view2, false);
                    eVar.f(itemIdAtPosition, null);
                }
            }
        }
    }

    public static t3.b<Animator, b> o() {
        ThreadLocal<t3.b<Animator, b>> threadLocal = f12784w;
        t3.b<Animator, b> bVar = threadLocal.get();
        if (bVar != null) {
            return bVar;
        }
        t3.b<Animator, b> bVar2 = new t3.b<>();
        threadLocal.set(bVar2);
        return bVar2;
    }

    public static boolean t(o oVar, o oVar2, String str) {
        Object obj = oVar.f12824a.get(str);
        Object obj2 = oVar2.f12824a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(c cVar) {
        this.f12802s = cVar;
    }

    public void B(TimeInterpolator timeInterpolator) {
        this.d = timeInterpolator;
    }

    public void C(androidx.appcompat.widget.wps.system.b bVar) {
        if (bVar == null) {
            bVar = f12783v;
        }
        this.t = bVar;
    }

    public void D() {
    }

    public void E(long j10) {
        this.f12786b = j10;
    }

    public final void F() {
        if (this.f12797n == 0) {
            ArrayList<d> arrayList = this.f12800q;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f12800q.clone();
                int size = arrayList2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((d) arrayList2.get(i10)).c();
                }
            }
            this.f12799p = false;
        }
        this.f12797n++;
    }

    public String G(String str) {
        StringBuilder sbH = a.a.h(str);
        sbH.append(getClass().getSimpleName());
        sbH.append("@");
        sbH.append(Integer.toHexString(hashCode()));
        sbH.append(": ");
        String string = sbH.toString();
        if (this.f12787c != -1) {
            StringBuilder sbK = a.a.k(string, "dur(");
            sbK.append(this.f12787c);
            sbK.append(") ");
            string = sbK.toString();
        }
        if (this.f12786b != -1) {
            StringBuilder sbK2 = a.a.k(string, "dly(");
            sbK2.append(this.f12786b);
            sbK2.append(") ");
            string = sbK2.toString();
        }
        if (this.d != null) {
            StringBuilder sbK3 = a.a.k(string, "interp(");
            sbK3.append(this.d);
            sbK3.append(") ");
            string = sbK3.toString();
        }
        ArrayList<Integer> arrayList = this.f12788e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f12789f;
        if (size <= 0 && arrayList2.size() <= 0) {
            return string;
        }
        String strH = androidx.appcompat.widget.wps.fc.codec.a.h(string, "tgts(");
        if (arrayList.size() > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                if (i10 > 0) {
                    strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, ", ");
                }
                StringBuilder sbH2 = a.a.h(strH);
                sbH2.append(arrayList.get(i10));
                strH = sbH2.toString();
            }
        }
        if (arrayList2.size() > 0) {
            for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                if (i11 > 0) {
                    strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, ", ");
                }
                StringBuilder sbH3 = a.a.h(strH);
                sbH3.append(arrayList2.get(i11));
                strH = sbH3.toString();
            }
        }
        return androidx.appcompat.widget.wps.fc.codec.a.h(strH, ")");
    }

    public void a(d dVar) {
        if (this.f12800q == null) {
            this.f12800q = new ArrayList<>();
        }
        this.f12800q.add(dVar);
    }

    public void b(View view) {
        this.f12789f.add(view);
    }

    public abstract void d(o oVar);

    public final void e(View view, boolean z10) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            o oVar = new o(view);
            if (z10) {
                g(oVar);
            } else {
                d(oVar);
            }
            oVar.f12826c.add(this);
            f(oVar);
            c(z10 ? this.f12790g : this.f12791h, view, oVar);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                e(viewGroup.getChildAt(i10), z10);
            }
        }
    }

    public void f(o oVar) {
    }

    public abstract void g(o oVar);

    public final void h(ViewGroup viewGroup, boolean z10) {
        i(z10);
        ArrayList<Integer> arrayList = this.f12788e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f12789f;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z10);
            return;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            View viewFindViewById = viewGroup.findViewById(arrayList.get(i10).intValue());
            if (viewFindViewById != null) {
                o oVar = new o(viewFindViewById);
                if (z10) {
                    g(oVar);
                } else {
                    d(oVar);
                }
                oVar.f12826c.add(this);
                f(oVar);
                c(z10 ? this.f12790g : this.f12791h, viewFindViewById, oVar);
            }
        }
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            View view = arrayList2.get(i11);
            o oVar2 = new o(view);
            if (z10) {
                g(oVar2);
            } else {
                d(oVar2);
            }
            oVar2.f12826c.add(this);
            f(oVar2);
            c(z10 ? this.f12790g : this.f12791h, view, oVar2);
        }
    }

    public final void i(boolean z10) {
        w5.g gVar;
        if (z10) {
            ((t3.b) this.f12790g.f17521a).clear();
            ((SparseArray) this.f12790g.f17522b).clear();
            gVar = this.f12790g;
        } else {
            ((t3.b) this.f12791h.f17521a).clear();
            ((SparseArray) this.f12791h.f17522b).clear();
            gVar = this.f12791h;
        }
        ((t3.e) gVar.f17523c).b();
    }

    @Override // 
    /* JADX INFO: renamed from: j */
    public h clone() {
        try {
            h hVar = (h) super.clone();
            hVar.f12801r = new ArrayList<>();
            hVar.f12790g = new w5.g(2);
            hVar.f12791h = new w5.g(2);
            hVar.f12794k = null;
            hVar.f12795l = null;
            return hVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator k(ViewGroup viewGroup, o oVar, o oVar2) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003f  */
    /* JADX WARN: Multi-variable type inference failed */
    public void l(ViewGroup viewGroup, w5.g gVar, w5.g gVar2, ArrayList<o> arrayList, ArrayList<o> arrayList2) {
        Animator animatorK;
        View view;
        Animator animator;
        o oVar;
        Animator animator2;
        o oVar2;
        t3.b<Animator, b> bVarO = o();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            o oVar3 = arrayList.get(i10);
            o oVar4 = arrayList2.get(i10);
            if (oVar3 != null && !oVar3.f12826c.contains(this)) {
                oVar3 = null;
            }
            if (oVar4 != null && !oVar4.f12826c.contains(this)) {
                oVar4 = null;
            }
            if (oVar3 != null || oVar4 != null) {
                if ((oVar3 == null || oVar4 == null || r(oVar3, oVar4)) && (animatorK = k(viewGroup, oVar3, oVar4)) != null) {
                    if (oVar4 != null) {
                        String[] strArrP = p();
                        view = oVar4.f12825b;
                        if (strArrP != null && strArrP.length > 0) {
                            oVar2 = new o(view);
                            o oVar5 = (o) ((t3.b) gVar2.f17521a).getOrDefault(view, null);
                            if (oVar5 != null) {
                                int i11 = 0;
                                while (i11 < strArrP.length) {
                                    HashMap map = oVar2.f12824a;
                                    Animator animator3 = animatorK;
                                    String str = strArrP[i11];
                                    map.put(str, oVar5.f12824a.get(str));
                                    i11++;
                                    animatorK = animator3;
                                    strArrP = strArrP;
                                }
                            }
                            Animator animator4 = animatorK;
                            int i12 = bVarO.f16212c;
                            int i13 = 0;
                            while (true) {
                                if (i13 >= i12) {
                                    animator2 = animator4;
                                    break;
                                }
                                b orDefault = bVarO.getOrDefault(bVarO.h(i13), null);
                                if (orDefault.f12805c != null && orDefault.f12803a == view && orDefault.f12804b.equals(this.f12785a) && orDefault.f12805c.equals(oVar2)) {
                                    animator2 = null;
                                    break;
                                }
                                i13++;
                            }
                        } else {
                            animator2 = animatorK;
                            oVar2 = null;
                        }
                        animator = animator2;
                        oVar = oVar2;
                    } else {
                        view = oVar3.f12825b;
                        animator = animatorK;
                        oVar = null;
                    }
                    if (animator != null) {
                        String str2 = this.f12785a;
                        s sVar = q.f12828a;
                        bVarO.put(animator, new b(view, str2, this, new y(viewGroup), oVar));
                        this.f12801r.add(animator);
                    }
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i14 = 0; i14 < sparseIntArray.size(); i14++) {
                Animator animator5 = this.f12801r.get(sparseIntArray.keyAt(i14));
                animator5.setStartDelay(animator5.getStartDelay() + (((long) sparseIntArray.valueAt(i14)) - Long.MAX_VALUE));
            }
        }
    }

    public final void m() {
        int i10 = this.f12797n - 1;
        this.f12797n = i10;
        if (i10 == 0) {
            ArrayList<d> arrayList = this.f12800q;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f12800q.clone();
                int size = arrayList2.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((d) arrayList2.get(i11)).e(this);
                }
            }
            for (int i12 = 0; i12 < ((t3.e) this.f12790g.f17523c).g(); i12++) {
                View view = (View) ((t3.e) this.f12790g.f17523c).h(i12);
                if (view != null) {
                    WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
                    n4.n.c.r(view, false);
                }
            }
            for (int i13 = 0; i13 < ((t3.e) this.f12791h.f17523c).g(); i13++) {
                View view2 = (View) ((t3.e) this.f12791h.f17523c).h(i13);
                if (view2 != null) {
                    WeakHashMap<View, n4.s> weakHashMap2 = n4.n.f14736a;
                    n4.n.c.r(view2, false);
                }
            }
            this.f12799p = true;
        }
    }

    public final o n(View view, boolean z10) {
        m mVar = this.f12792i;
        if (mVar != null) {
            return mVar.n(view, z10);
        }
        ArrayList<o> arrayList = z10 ? this.f12794k : this.f12795l;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            }
            o oVar = arrayList.get(i10);
            if (oVar == null) {
                return null;
            }
            if (oVar.f12825b == view) {
                break;
            }
            i10++;
        }
        if (i10 >= 0) {
            return (z10 ? this.f12795l : this.f12794k).get(i10);
        }
        return null;
    }

    public String[] p() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final o q(View view, boolean z10) {
        m mVar = this.f12792i;
        if (mVar != null) {
            return mVar.q(view, z10);
        }
        return (o) ((t3.b) (z10 ? this.f12790g : this.f12791h).f17521a).getOrDefault(view, null);
    }

    public boolean r(o oVar, o oVar2) {
        if (oVar == null || oVar2 == null) {
            return false;
        }
        String[] strArrP = p();
        if (strArrP == null) {
            Iterator it = oVar.f12824a.keySet().iterator();
            while (it.hasNext()) {
                if (t(oVar, oVar2, (String) it.next())) {
                }
            }
            return false;
        }
        for (String str : strArrP) {
            if (!t(oVar, oVar2, str)) {
            }
        }
        return false;
        return true;
    }

    public final boolean s(View view) {
        int id2 = view.getId();
        ArrayList<Integer> arrayList = this.f12788e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f12789f;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id2)) || arrayList2.contains(view);
    }

    public final String toString() {
        return G("");
    }

    public void u(View view) {
        int i10;
        if (this.f12799p) {
            return;
        }
        t3.b<Animator, b> bVarO = o();
        int i11 = bVarO.f16212c;
        s sVar = q.f12828a;
        WindowId windowId = view.getWindowId();
        int i12 = i11 - 1;
        while (true) {
            i10 = 0;
            if (i12 < 0) {
                break;
            }
            b bVarL = bVarO.l(i12);
            if (bVarL.f12803a != null) {
                z zVar = bVarL.d;
                if ((zVar instanceof y) && ((y) zVar).f12849a.equals(windowId)) {
                    i10 = 1;
                }
                if (i10 != 0) {
                    bVarO.h(i12).pause();
                }
            }
            i12--;
        }
        ArrayList<d> arrayList = this.f12800q;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f12800q.clone();
            int size = arrayList2.size();
            while (i10 < size) {
                ((d) arrayList2.get(i10)).a();
                i10++;
            }
        }
        this.f12798o = true;
    }

    public void v(d dVar) {
        ArrayList<d> arrayList = this.f12800q;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(dVar);
        if (this.f12800q.size() == 0) {
            this.f12800q = null;
        }
    }

    public void w(View view) {
        this.f12789f.remove(view);
    }

    public void x(ViewGroup viewGroup) {
        if (this.f12798o) {
            if (!this.f12799p) {
                t3.b<Animator, b> bVarO = o();
                int i10 = bVarO.f16212c;
                s sVar = q.f12828a;
                WindowId windowId = viewGroup.getWindowId();
                for (int i11 = i10 - 1; i11 >= 0; i11--) {
                    b bVarL = bVarO.l(i11);
                    if (bVarL.f12803a != null) {
                        z zVar = bVarL.d;
                        if ((zVar instanceof y) && ((y) zVar).f12849a.equals(windowId)) {
                            bVarO.h(i11).resume();
                        }
                    }
                }
                ArrayList<d> arrayList = this.f12800q;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f12800q.clone();
                    int size = arrayList2.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        ((d) arrayList2.get(i12)).d();
                    }
                }
            }
            this.f12798o = false;
        }
    }

    public void y() {
        F();
        t3.b<Animator, b> bVarO = o();
        for (Animator animator : this.f12801r) {
            if (bVarO.containsKey(animator)) {
                F();
                if (animator != null) {
                    animator.addListener(new i(this, bVarO));
                    long j10 = this.f12787c;
                    if (j10 >= 0) {
                        animator.setDuration(j10);
                    }
                    long j11 = this.f12786b;
                    if (j11 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j11);
                    }
                    TimeInterpolator timeInterpolator = this.d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new j(this));
                    animator.start();
                }
            }
        }
        this.f12801r.clear();
        m();
    }

    public void z(long j10) {
        this.f12787c = j10;
    }
}
