package com.iab.omid.library.corpmailru.walking;

import android.view.View;
import com.iab.omid.library.corpmailru.d.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f8727a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0094a> f8728b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f8729c = new HashMap<>();
    private final HashSet<View> d = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f8730e = new HashSet<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f8731f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f8732g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f8733h;

    /* JADX INFO: renamed from: com.iab.omid.library.corpmailru.walking.a$a, reason: collision with other inner class name */
    public static class C0094a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.iab.omid.library.corpmailru.b.c f8734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f8735b = new ArrayList<>();

        public C0094a(com.iab.omid.library.corpmailru.b.c cVar, String str) {
            this.f8734a = cVar;
            a(str);
        }

        public com.iab.omid.library.corpmailru.b.c a() {
            return this.f8734a;
        }

        public void a(String str) {
            this.f8735b.add(str);
        }

        public ArrayList<String> b() {
            return this.f8735b;
        }
    }

    private void a(com.iab.omid.library.corpmailru.adsession.a aVar) {
        Iterator<com.iab.omid.library.corpmailru.b.c> it = aVar.a().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(com.iab.omid.library.corpmailru.b.c cVar, com.iab.omid.library.corpmailru.adsession.a aVar) {
        View view = cVar.a().get();
        if (view == null) {
            return;
        }
        C0094a c0094a = this.f8728b.get(view);
        if (c0094a != null) {
            c0094a.a(aVar.getAdSessionId());
        } else {
            this.f8728b.put(view, new C0094a(cVar, aVar.getAdSessionId()));
        }
    }

    private String d(View view) {
        if (!view.hasWindowFocus()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String strE = f.e(view);
            if (strE != null) {
                return strE;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.d.addAll(hashSet);
        return null;
    }

    public String a(View view) {
        if (this.f8727a.size() == 0) {
            return null;
        }
        String str = this.f8727a.get(view);
        if (str != null) {
            this.f8727a.remove(view);
        }
        return str;
    }

    public String a(String str) {
        return this.f8732g.get(str);
    }

    public HashSet<String> a() {
        return this.f8730e;
    }

    public View b(String str) {
        return this.f8729c.get(str);
    }

    public C0094a b(View view) {
        C0094a c0094a = this.f8728b.get(view);
        if (c0094a != null) {
            this.f8728b.remove(view);
        }
        return c0094a;
    }

    public HashSet<String> b() {
        return this.f8731f;
    }

    public c c(View view) {
        if (this.d.contains(view)) {
            return c.PARENT_VIEW;
        }
        return this.f8733h ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void c() {
        com.iab.omid.library.corpmailru.b.a aVarA = com.iab.omid.library.corpmailru.b.a.a();
        if (aVarA != null) {
            for (com.iab.omid.library.corpmailru.adsession.a aVar : aVarA.c()) {
                View viewD = aVar.d();
                if (aVar.e()) {
                    String adSessionId = aVar.getAdSessionId();
                    if (viewD != null) {
                        String strD = d(viewD);
                        if (strD == null) {
                            this.f8730e.add(adSessionId);
                            this.f8727a.put(viewD, adSessionId);
                            a(aVar);
                        } else {
                            this.f8731f.add(adSessionId);
                            this.f8729c.put(adSessionId, viewD);
                            this.f8732g.put(adSessionId, strD);
                        }
                    } else {
                        this.f8731f.add(adSessionId);
                        this.f8732g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    public void d() {
        this.f8727a.clear();
        this.f8728b.clear();
        this.f8729c.clear();
        this.d.clear();
        this.f8730e.clear();
        this.f8731f.clear();
        this.f8732g.clear();
        this.f8733h = false;
    }

    public void e() {
        this.f8733h = true;
    }
}
