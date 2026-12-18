package com.my.target;

import android.util.LruCache;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a6 extends o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LruCache<String, String> f8779c = new LruCache<>(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<n5> f8780b = new ArrayList<>();

    public static LruCache<String, String> d() {
        return f8779c;
    }

    public static a6 f() {
        return new a6();
    }

    @Override // com.my.target.o
    public int a() {
        return this.f8780b.size();
    }

    public void a(n5 n5Var) {
        this.f8780b.add(n5Var);
        f8779c.put(n5Var.getId(), n5Var.getId());
    }

    public List<n5> c() {
        return new ArrayList(this.f8780b);
    }

    public n5 e() {
        if (this.f8780b.size() > 0) {
            return this.f8780b.get(0);
        }
        return null;
    }
}
