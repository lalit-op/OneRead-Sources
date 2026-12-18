package u9;

import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.l1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<n.c> f16522a = new ArrayList<>(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet<n.c> f16523b = new HashSet<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t.a f16524c = new t.a();
    public final com.google.android.exoplayer2.drm.c.a d = new com.google.android.exoplayer2.drm.c.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Looper f16525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l1 f16526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public u8.x f16527g;

    @Override // u9.n
    public final void a(n.c cVar) {
        this.f16525e.getClass();
        HashSet<n.c> hashSet = this.f16523b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(cVar);
        if (zIsEmpty) {
            p();
        }
    }

    @Override // u9.n
    public final void b(Handler handler, t tVar) {
        t.a aVar = this.f16524c;
        aVar.getClass();
        aVar.f16627c.add(new t.a.C0204a(handler, tVar));
    }

    @Override // u9.n
    public final void d(Handler handler, com.google.android.exoplayer2.drm.c cVar) {
        com.google.android.exoplayer2.drm.c.a aVar = this.d;
        aVar.getClass();
        aVar.f6064c.add(new com.google.android.exoplayer2.drm.c.a.C0059a(handler, cVar));
    }

    @Override // u9.n
    public final void e(com.google.android.exoplayer2.drm.c cVar) {
        CopyOnWriteArrayList<com.google.android.exoplayer2.drm.c.a.C0059a> copyOnWriteArrayList = this.d.f6064c;
        for (com.google.android.exoplayer2.drm.c.a.C0059a c0059a : copyOnWriteArrayList) {
            if (c0059a.f6066b == cVar) {
                copyOnWriteArrayList.remove(c0059a);
            }
        }
    }

    @Override // u9.n
    public final /* synthetic */ void h() {
    }

    @Override // u9.n
    public final void i(t tVar) {
        CopyOnWriteArrayList<t.a.C0204a> copyOnWriteArrayList = this.f16524c.f16627c;
        for (t.a.C0204a c0204a : copyOnWriteArrayList) {
            if (c0204a.f16629b == tVar) {
                copyOnWriteArrayList.remove(c0204a);
            }
        }
    }

    @Override // u9.n
    public final /* synthetic */ void j() {
    }

    @Override // u9.n
    public final void l(n.c cVar) {
        ArrayList<n.c> arrayList = this.f16522a;
        arrayList.remove(cVar);
        if (!arrayList.isEmpty()) {
            m(cVar);
            return;
        }
        this.f16525e = null;
        this.f16526f = null;
        this.f16527g = null;
        this.f16523b.clear();
        s();
    }

    @Override // u9.n
    public final void m(n.c cVar) {
        HashSet<n.c> hashSet = this.f16523b;
        boolean z10 = !hashSet.isEmpty();
        hashSet.remove(cVar);
        if (z10 && hashSet.isEmpty()) {
            o();
        }
    }

    @Override // u9.n
    public final void n(n.c cVar, ja.x xVar, u8.x xVar2) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f16525e;
        ka.a.c(looper == null || looper == looperMyLooper);
        this.f16527g = xVar2;
        l1 l1Var = this.f16526f;
        this.f16522a.add(cVar);
        if (this.f16525e == null) {
            this.f16525e = looperMyLooper;
            this.f16523b.add(cVar);
            q(xVar);
        } else if (l1Var != null) {
            a(cVar);
            cVar.a(l1Var);
        }
    }

    public void o() {
    }

    public void p() {
    }

    public abstract void q(ja.x xVar);

    public final void r(l1 l1Var) {
        this.f16526f = l1Var;
        Iterator<n.c> it = this.f16522a.iterator();
        while (it.hasNext()) {
            it.next().a(l1Var);
        }
    }

    public abstract void s();
}
