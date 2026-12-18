package com.my.target;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class x8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<w8> f10034a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<a7> f10035b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<w8> f10036c = new HashSet();
    public final Set<w8> d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<w6> f10037e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<g5> f10038f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Comparator<w6> f10039g = new ha.i(2);

    public static /* synthetic */ int a(a7 a7Var, a7 a7Var2) {
        return (int) (a7Var2.e() - a7Var.e());
    }

    public static x8 e() {
        return new x8();
    }

    public ArrayList<g5> a() {
        return new ArrayList<>(this.f10038f);
    }

    public List<w8> a(String str) {
        return new ArrayList(str.equals("portrait") ? this.f10036c : this.d);
    }

    public void a(w8 w8Var) {
        if (w8Var instanceof v6) {
            String strD = ((v6) w8Var).d();
            if ("landscape".equals(strD)) {
                this.d.add(w8Var);
                return;
            } else {
                if ("portrait".equals(strD)) {
                    this.f10036c.add(w8Var);
                    return;
                }
                return;
            }
        }
        if (w8Var instanceof a7) {
            this.f10035b.add((a7) w8Var);
            return;
        }
        if (!(w8Var instanceof w6)) {
            if (w8Var instanceof g5) {
                this.f10038f.add((g5) w8Var);
                return;
            } else {
                this.f10034a.add(w8Var);
                return;
            }
        }
        w6 w6Var = (w6) w8Var;
        int iBinarySearch = Collections.binarySearch(this.f10037e, w6Var, this.f10039g);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f10037e.add(iBinarySearch, w6Var);
    }

    public void a(x8 x8Var, float f10) {
        this.f10034a.addAll(x8Var.f10034a);
        this.f10038f.addAll(x8Var.f10038f);
        this.f10036c.addAll(x8Var.f10036c);
        this.d.addAll(x8Var.d);
        if (f10 <= 0.0f) {
            this.f10035b.addAll(x8Var.f10035b);
            this.f10037e.addAll(x8Var.f10037e);
            return;
        }
        for (a7 a7Var : x8Var.f10035b) {
            float fD = a7Var.d();
            if (fD >= 0.0f) {
                a7Var.b((fD * f10) / 100.0f);
                a7Var.a(-1.0f);
            }
            a(a7Var);
        }
        for (w6 w6Var : x8Var.f10037e) {
            float fD2 = w6Var.d();
            if (fD2 >= 0.0f) {
                w6Var.b((fD2 * f10) / 100.0f);
                w6Var.a(-1.0f);
            }
            a(w6Var);
        }
    }

    public void a(ArrayList<a7> arrayList) {
        this.f10035b.addAll(arrayList);
    }

    public void a(List<w8> list) {
        Iterator<w8> it = list.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    public ArrayList<w6> b() {
        return new ArrayList<>(this.f10037e);
    }

    public ArrayList<w8> b(String str) {
        ArrayList<w8> arrayList = new ArrayList<>();
        for (w8 w8Var : this.f10034a) {
            if (str.equals(w8Var.a())) {
                arrayList.add(w8Var);
            }
        }
        return arrayList;
    }

    public void b(List<a7> list) {
        list.addAll(this.f10035b);
        Collections.sort(list, new e.a(5));
    }

    public Set<a7> c() {
        return new HashSet(this.f10035b);
    }

    public boolean d() {
        return (this.f10034a.isEmpty() && this.f10035b.isEmpty() && this.f10037e.isEmpty() && this.f10038f.isEmpty()) ? false : true;
    }
}
