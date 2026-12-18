package com.iab.omid.library.corpmailru.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.corpmailru.d.d;
import com.iab.omid.library.corpmailru.d.f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class TreeWalker implements com.iab.omid.library.corpmailru.c.a.InterfaceC0093a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static TreeWalker f8716a = new TreeWalker();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Handler f8717b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Handler f8718c = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Runnable f8719j = new Runnable() { // from class: com.iab.omid.library.corpmailru.walking.TreeWalker.2
        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.getInstance().h();
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Runnable f8720k = new Runnable() { // from class: com.iab.omid.library.corpmailru.walking.TreeWalker.3
        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.f8718c != null) {
                TreeWalker.f8718c.post(TreeWalker.f8719j);
                TreeWalker.f8718c.postDelayed(TreeWalker.f8720k, 200L);
            }
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f8721e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f8725i;
    private List<TreeWalkerTimeLogger> d = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f8723g = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.iab.omid.library.corpmailru.c.b f8722f = new com.iab.omid.library.corpmailru.c.b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f8724h = new b(new com.iab.omid.library.corpmailru.walking.a.c());

    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int i10, long j10);
    }

    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int i10, long j10);
    }

    private void a(long j10) {
        if (this.d.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.d) {
                treeWalkerTimeLogger.onTreeProcessed(this.f8721e, TimeUnit.NANOSECONDS.toMillis(j10));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f8721e, j10);
                }
            }
        }
    }

    private void a(View view, com.iab.omid.library.corpmailru.c.a aVar, JSONObject jSONObject, c cVar) {
        aVar.a(view, jSONObject, this, cVar == c.PARENT_VIEW);
    }

    private void a(String str, View view, JSONObject jSONObject) {
        com.iab.omid.library.corpmailru.c.a aVarB = this.f8722f.b();
        String strA = this.f8723g.a(str);
        if (strA != null) {
            JSONObject jSONObjectA = aVarB.a(view);
            com.iab.omid.library.corpmailru.d.b.a(jSONObjectA, str);
            com.iab.omid.library.corpmailru.d.b.b(jSONObjectA, strA);
            com.iab.omid.library.corpmailru.d.b.a(jSONObject, jSONObjectA);
        }
    }

    private boolean a(View view, JSONObject jSONObject) {
        String strA = this.f8723g.a(view);
        if (strA == null) {
            return false;
        }
        com.iab.omid.library.corpmailru.d.b.a(jSONObject, strA);
        this.f8723g.e();
        return true;
    }

    private void b(View view, JSONObject jSONObject) {
        a.C0094a c0094aB = this.f8723g.b(view);
        if (c0094aB != null) {
            com.iab.omid.library.corpmailru.d.b.a(jSONObject, c0094aB);
        }
    }

    public static TreeWalker getInstance() {
        return f8716a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        i();
        d();
        j();
    }

    private void i() {
        this.f8721e = 0;
        this.f8725i = d.a();
    }

    private void j() {
        a(d.a() - this.f8725i);
    }

    private void k() {
        if (f8718c == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f8718c = handler;
            handler.post(f8719j);
            f8718c.postDelayed(f8720k, 200L);
        }
    }

    private void l() {
        Handler handler = f8718c;
        if (handler != null) {
            handler.removeCallbacks(f8720k);
            f8718c = null;
        }
    }

    public void a() {
        k();
    }

    @Override // com.iab.omid.library.corpmailru.c.a.InterfaceC0093a
    public void a(View view, com.iab.omid.library.corpmailru.c.a aVar, JSONObject jSONObject) {
        c cVarC;
        if (f.d(view) && (cVarC = this.f8723g.c(view)) != c.UNDERLYING_VIEW) {
            JSONObject jSONObjectA = aVar.a(view);
            com.iab.omid.library.corpmailru.d.b.a(jSONObject, jSONObjectA);
            if (!a(view, jSONObjectA)) {
                b(view, jSONObjectA);
                a(view, aVar, jSONObjectA, cVarC);
            }
            this.f8721e++;
        }
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.d.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.d.add(treeWalkerTimeLogger);
    }

    public void b() {
        c();
        this.d.clear();
        f8717b.post(new Runnable() { // from class: com.iab.omid.library.corpmailru.walking.TreeWalker.1
            @Override // java.lang.Runnable
            public void run() {
                TreeWalker.this.f8724h.a();
            }
        });
    }

    public void c() {
        l();
    }

    public void d() {
        this.f8723g.c();
        long jA = d.a();
        com.iab.omid.library.corpmailru.c.a aVarA = this.f8722f.a();
        if (this.f8723g.b().size() > 0) {
            for (String str : this.f8723g.b()) {
                JSONObject jSONObjectA = aVarA.a(null);
                a(str, this.f8723g.b(str), jSONObjectA);
                com.iab.omid.library.corpmailru.d.b.a(jSONObjectA);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(str);
                this.f8724h.b(jSONObjectA, hashSet, jA);
            }
        }
        if (this.f8723g.a().size() > 0) {
            JSONObject jSONObjectA2 = aVarA.a(null);
            a(null, aVarA, jSONObjectA2, c.PARENT_VIEW);
            com.iab.omid.library.corpmailru.d.b.a(jSONObjectA2);
            this.f8724h.a(jSONObjectA2, this.f8723g.a(), jA);
        } else {
            this.f8724h.a();
        }
        this.f8723g.d();
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.d.contains(treeWalkerTimeLogger)) {
            this.d.remove(treeWalkerTimeLogger);
        }
    }
}
