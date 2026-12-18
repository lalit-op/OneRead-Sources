package com.my.target;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class p {
    public Boolean A;
    public Boolean B;
    public Boolean C;
    public Boolean D;
    public Boolean E;
    public Boolean F;
    public Boolean G;
    public Boolean H;
    public Boolean I;
    public s6 J;
    public c K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9564b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList<w8> f9567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList<z0> f9568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p f9569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f9570i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f9571j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f9572k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9573l;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f9581u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f9582v;
    public Boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Boolean f9584y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Boolean f9585z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<p> f9565c = new ArrayList<>();
    public final ArrayList<w8> d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x8 f9566e = x8.e();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9574m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9575n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f9576o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f9577p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f9578q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f9579r = -1.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f9580s = -1.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f9583w = -1.0f;

    public p(String str, String str2) {
        this.f9564b = str;
        this.f9563a = str2;
    }

    public static p a(String str, String str2) {
        return new p(str, str2);
    }

    public static p b(String str) {
        return a(str, null);
    }

    public int A() {
        return this.f9575n;
    }

    public int B() {
        return this.f9573l;
    }

    public int C() {
        return this.f9577p;
    }

    public ArrayList<p> D() {
        return this.f9565c;
    }

    public boolean E() {
        return this.t;
    }

    public boolean F() {
        return this.f9581u;
    }

    public Boolean G() {
        return this.I;
    }

    public boolean H() {
        return this.f9582v;
    }

    public c a() {
        return this.K;
    }

    public ArrayList<w8> a(String str) {
        ArrayList<w8> arrayList = new ArrayList<>();
        for (w8 w8Var : this.d) {
            if (str.equals(w8Var.a())) {
                arrayList.add(w8Var);
            }
        }
        return arrayList;
    }

    public void a(float f10) {
        this.f9583w = f10;
    }

    public void a(int i10) {
        this.f9578q = i10;
    }

    public void a(c cVar) {
        this.K = cVar;
    }

    public void a(p pVar) {
        this.f9565c.add(pVar);
    }

    public void a(s6 s6Var) {
        this.J = s6Var;
    }

    public void a(w8 w8Var) {
        this.d.add(w8Var);
    }

    public void a(Boolean bool) {
        this.F = bool;
    }

    public void a(ArrayList<w8> arrayList) {
        ArrayList<w8> arrayList2 = this.f9567f;
        if (arrayList2 == null) {
            this.f9567f = arrayList;
        } else if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
    }

    public void a(boolean z10) {
        this.t = z10;
    }

    public String b() {
        return this.f9572k;
    }

    public void b(float f10) {
        this.f9579r = f10;
    }

    public void b(int i10) {
        this.f9576o = i10;
    }

    public void b(p pVar) {
        this.f9569h = pVar;
        if (pVar != null) {
            pVar.d(this.f9575n);
        }
    }

    public void b(Boolean bool) {
        this.x = bool;
    }

    public void b(ArrayList<z0> arrayList) {
        this.f9568g = arrayList;
    }

    public void b(boolean z10) {
        this.f9581u = z10;
    }

    public Boolean c() {
        return this.F;
    }

    public void c(float f10) {
        this.f9580s = f10;
    }

    public void c(int i10) {
        this.f9574m = i10;
    }

    public void c(Boolean bool) {
        this.f9584y = bool;
    }

    public void c(String str) {
        this.f9572k = str;
    }

    public void c(ArrayList<w8> arrayList) {
        this.f9567f = arrayList;
    }

    public void c(boolean z10) {
        this.f9582v = z10;
    }

    public Boolean d() {
        return this.x;
    }

    public void d(int i10) {
        this.f9575n = i10;
        p pVar = this.f9569h;
        if (pVar != null) {
            pVar.d(i10);
        }
    }

    public void d(Boolean bool) {
        this.E = bool;
    }

    public void d(String str) {
        this.f9571j = str;
    }

    public float e() {
        return this.f9583w;
    }

    public void e(int i10) {
        this.f9573l = i10;
    }

    public void e(Boolean bool) {
        this.f9585z = bool;
    }

    public void e(String str) {
        this.f9570i = str;
    }

    public Boolean f() {
        return this.f9584y;
    }

    public void f(int i10) {
        this.f9577p = i10;
    }

    public void f(Boolean bool) {
        this.A = bool;
    }

    public Boolean g() {
        return this.E;
    }

    public void g(Boolean bool) {
        this.B = bool;
    }

    public Boolean h() {
        return this.f9585z;
    }

    public void h(Boolean bool) {
        this.G = bool;
    }

    public Boolean i() {
        return this.A;
    }

    public void i(Boolean bool) {
        this.H = bool;
    }

    public Boolean j() {
        return this.B;
    }

    public void j(Boolean bool) {
        this.C = bool;
    }

    public Boolean k() {
        return this.G;
    }

    public void k(Boolean bool) {
        this.I = bool;
    }

    public Boolean l() {
        return this.H;
    }

    public void l(Boolean bool) {
        this.D = bool;
    }

    public x8 m() {
        return this.f9566e;
    }

    public int n() {
        return this.f9578q;
    }

    public ArrayList<z0> o() {
        return this.f9568g;
    }

    public String p() {
        return this.f9571j;
    }

    public Boolean q() {
        return this.C;
    }

    public int r() {
        return this.f9576o;
    }

    public int s() {
        return this.f9574m;
    }

    public ArrayList<w8> t() {
        if (this.f9567f != null) {
            return new ArrayList<>(this.f9567f);
        }
        return null;
    }

    public String u() {
        return this.f9570i;
    }

    public s6 v() {
        return this.J;
    }

    public p w() {
        return this.f9569h;
    }

    public Boolean x() {
        return this.D;
    }

    public float y() {
        return this.f9579r;
    }

    public float z() {
        return this.f9580s;
    }
}
