package com.my.target;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class k6 extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<e6> f9340c = new ArrayList<>();
    public final ArrayList<Pair<String, String>> d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public JSONObject f9341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f9343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f9344h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f9345i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f9346j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f9347k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f9348l;

    public k6(String str) {
        this.f9339b = str;
    }

    public static k6 b(String str) {
        return new k6(str);
    }

    @Override // com.my.target.o
    public int a() {
        return this.f9340c.size();
    }

    public String a(String str) {
        for (Pair<String, String> pair : this.d) {
            if (str.equals(pair.first)) {
                return (String) pair.second;
            }
        }
        return null;
    }

    public void a(e6 e6Var) {
        this.f9340c.add(e6Var);
    }

    public void a(JSONObject jSONObject) {
        this.f9341e = jSONObject;
    }

    public void a(boolean z10) {
        this.f9342f = z10;
    }

    public List<e6> c() {
        return new ArrayList(this.f9340c);
    }

    public void c(String str) {
        this.f9345i = str;
    }

    public String d() {
        return this.f9345i;
    }

    public void d(String str) {
        this.f9347k = str;
    }

    public String e() {
        return this.f9347k;
    }

    public void e(String str) {
        this.f9344h = str;
    }

    public String f() {
        return this.f9344h;
    }

    public void f(String str) {
        this.f9348l = str;
    }

    public String g() {
        return this.f9348l;
    }

    public void g(String str) {
        this.f9346j = str;
    }

    public String h() {
        return this.f9346j;
    }

    public void h(String str) {
        this.f9343g = str;
    }

    public String i() {
        return this.f9339b;
    }

    public JSONObject j() {
        return this.f9341e;
    }

    public ArrayList<Pair<String, String>> k() {
        return this.d;
    }

    public String l() {
        return this.f9343g;
    }

    public boolean m() {
        return this.f9342f;
    }
}
