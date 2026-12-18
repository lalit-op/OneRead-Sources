package c2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4850c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f4852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f4853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p1.b f4854h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HashMap f4856j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f4857k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashMap f4858l;
    public int d = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f4855i = {-1, -1};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f4851e = new ArrayList();

    public final void a(int i10, ArrayList arrayList) {
        if (this.f4856j == null) {
            this.f4856j = new HashMap();
        }
        int size = arrayList.size();
        Integer[] numArr = new Integer[size];
        arrayList.toArray(numArr);
        for (int i11 = 0; i11 < size; i11++) {
            Integer num = numArr[i11];
            if (this.f4856j.containsKey(num)) {
                List list = (List) this.f4856j.remove(num);
                arrayList.remove(num);
                arrayList.addAll(list);
            }
        }
        this.f4856j.put(Integer.valueOf(i10), arrayList);
    }

    public final void b(a2.c cVar) {
        if (this.f4857k == null) {
            this.f4857k = new ArrayList();
        }
        if (cVar != null) {
            this.f4857k.add(cVar);
        }
    }

    public final void c(w1.b bVar) {
        if (bVar == null) {
            return;
        }
        if (!this.f4848a) {
            this.f4848a = bVar.getType() == 6;
        }
        this.f4851e.add(bVar);
    }

    public final void d() {
        e eVar = this.f4853g;
        if (eVar != null) {
            eVar.f4847b = null;
            this.f4853g = null;
        }
        ArrayList arrayList = this.f4852f;
        if (arrayList != null) {
            arrayList.clear();
            this.f4852f = null;
        }
        ArrayList arrayList2 = this.f4851e;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((w1.g) it.next()).dispose();
            }
            this.f4851e.clear();
            this.f4851e = null;
        }
        p1.b bVar = this.f4854h;
        if (bVar != null) {
            bVar.f15137b = null;
            p1.a aVar = bVar.f15140f;
            if (aVar != null) {
                aVar.f15135b = null;
                bVar.f15140f = null;
            }
            this.f4854h = null;
        }
        ArrayList arrayList3 = this.f4857k;
        if (arrayList3 != null) {
            arrayList3.clear();
            this.f4857k = null;
        }
    }

    public final w1.g e(int i10) {
        if (i10 < 0 || i10 >= this.f4851e.size()) {
            return null;
        }
        return (w1.g) this.f4851e.get(i10);
    }

    public final int f() {
        return this.f4851e.size();
    }

    public final w1.g g(int i10) {
        int size = this.f4851e.size();
        for (int i11 = 0; i11 < size; i11++) {
            w1.g gVar = (w1.g) this.f4851e.get(i11);
            if (gVar.getType() == 1 && gVar.e() == i10) {
                return gVar;
            }
        }
        return null;
    }
}
