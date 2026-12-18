package com.my.target;

import com.my.target.common.models.AudioData;
import com.my.target.common.models.VideoData;
import com.my.target.l4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class m4<T extends l4> extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9425c;
    public final ArrayList<k4<T>> d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<p> f9426e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<p> f9427f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<p> f9428g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9429h = 10;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9430i = -1;

    public m4(String str) {
        this.f9425c = str;
        str.getClass();
        switch (str) {
            case "preroll":
                this.f9424b = 1;
                break;
            case "postroll":
                this.f9424b = 3;
                break;
            case "pauseroll":
                this.f9424b = 4;
                break;
            case "midroll":
                this.f9424b = 2;
                break;
            default:
                this.f9424b = 0;
                break;
        }
    }

    public static m4<AudioData> a(String str) {
        return b(str);
    }

    public static <T extends l4> m4<T> b(String str) {
        return new m4<>(str);
    }

    public static m4<VideoData> c(String str) {
        return b(str);
    }

    @Override // com.my.target.o
    public int a() {
        return this.d.size();
    }

    public ArrayList<p> a(float f10) {
        ArrayList<p> arrayList = new ArrayList<>();
        for (p pVar : this.f9427f) {
            if (pVar.y() == f10) {
                arrayList.add(pVar);
            }
        }
        if (arrayList.size() > 0) {
            this.f9427f.removeAll(arrayList);
        }
        return arrayList;
    }

    public void a(int i10) {
        this.f9429h = i10;
    }

    public void a(k4<T> k4Var) {
        k4Var.setMediaSectionType(this.f9424b);
        this.d.add(k4Var);
    }

    public void a(k4<T> k4Var, int i10) {
        int size = this.d.size();
        if (i10 < 0 || i10 > size) {
            return;
        }
        k4Var.setMediaSectionType(this.f9424b);
        this.d.add(i10, k4Var);
        for (p pVar : this.f9428g) {
            int iA = pVar.A();
            if (iA >= i10) {
                pVar.d(iA + 1);
            }
        }
    }

    public void a(m4<T> m4Var) {
        Iterator<k4<T>> it = m4Var.d.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        this.f9426e.addAll(m4Var.f9426e);
        this.f9427f.addAll(m4Var.f9427f);
    }

    public void a(p pVar) {
        ArrayList<p> arrayList;
        if (pVar.H()) {
            arrayList = this.f9427f;
        } else {
            arrayList = pVar.F() ? this.f9426e : this.f9428g;
        }
        arrayList.add(pVar);
    }

    public void b(int i10) {
        this.f9430i = i10;
    }

    public void c() {
        this.f9428g.clear();
    }

    public List<k4<T>> d() {
        return new ArrayList(this.d);
    }

    public int e() {
        return this.f9429h;
    }

    public int f() {
        return this.f9430i;
    }

    public ArrayList<p> g() {
        return new ArrayList<>(this.f9427f);
    }

    public String h() {
        return this.f9425c;
    }

    public boolean i() {
        return (this.f9427f.isEmpty() && this.f9426e.isEmpty()) ? false : true;
    }

    public p j() {
        if (this.f9426e.size() > 0) {
            return this.f9426e.remove(0);
        }
        return null;
    }
}
