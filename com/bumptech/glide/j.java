package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p7.m;
import p7.n;
import p7.p;

/* JADX INFO: loaded from: classes.dex */
public final class j implements ComponentCallbacks2, p7.i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final s7.d f5362k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.b f5363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p7.h f5365c;
    public final n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f5366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f5367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f5368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p7.b f5369h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList<s7.c<Object>> f5370i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public s7.d f5371j;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            j jVar = j.this;
            jVar.f5365c.a(jVar);
        }
    }

    public class b implements p7.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n f5373a;

        public b(n nVar) {
            this.f5373a = nVar;
        }
    }

    static {
        s7.d dVarC = new s7.d().c(Bitmap.class);
        dVarC.t = true;
        f5362k = dVarC;
        new s7.d().c(n7.c.class).t = true;
    }

    public j(com.bumptech.glide.b bVar, p7.h hVar, m mVar, Context context) {
        s7.d dVar;
        n nVar = new n();
        p7.c cVar = bVar.f5347g;
        this.f5367f = new p();
        a aVar = new a();
        this.f5368g = aVar;
        this.f5363a = bVar;
        this.f5365c = hVar;
        this.f5366e = mVar;
        this.d = nVar;
        this.f5364b = context;
        Context applicationContext = context.getApplicationContext();
        b bVar2 = new b(nVar);
        ((p7.e) cVar).getClass();
        boolean z10 = androidx.core.content.a.a(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z10 ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        p7.b dVar2 = z10 ? new p7.d(applicationContext, bVar2) : new p7.j();
        this.f5369h = dVar2;
        if (w7.j.g()) {
            w7.j.e().post(aVar);
        } else {
            hVar.a(this);
        }
        hVar.a(dVar2);
        this.f5370i = new CopyOnWriteArrayList<>(bVar.f5344c.d);
        g gVar = bVar.f5344c;
        synchronized (gVar) {
            if (gVar.f5357i == null) {
                ((c) gVar.f5352c).getClass();
                s7.d dVar3 = new s7.d();
                dVar3.t = true;
                gVar.f5357i = dVar3;
            }
            dVar = gVar.f5357i;
        }
        m(dVar);
        bVar.c(this);
    }

    public final void i(t7.c<?> cVar) {
        boolean z10;
        if (cVar == null) {
            return;
        }
        boolean zN = n(cVar);
        s7.b bVarG = cVar.g();
        if (zN) {
            return;
        }
        com.bumptech.glide.b bVar = this.f5363a;
        synchronized (bVar.f5348h) {
            Iterator it = bVar.f5348h.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                } else if (((j) it.next()).n(cVar)) {
                    z10 = true;
                    break;
                }
            }
        }
        if (z10 || bVarG == null) {
            return;
        }
        cVar.f(null);
        bVarG.clear();
    }

    public final i<Drawable> j(Drawable drawable) {
        return new i(this.f5363a, this, Drawable.class, this.f5364b).t(drawable).p(new s7.d().d(c7.f.f5023a));
    }

    public final synchronized void k() {
        n nVar = this.d;
        nVar.f15246c = true;
        for (s7.b bVar : w7.j.d(nVar.f15244a)) {
            if (bVar.isRunning()) {
                bVar.d();
                nVar.f15245b.add(bVar);
            }
        }
    }

    public final synchronized void l() {
        n nVar = this.d;
        nVar.f15246c = false;
        for (s7.b bVar : w7.j.d(nVar.f15244a)) {
            if (!bVar.b() && !bVar.isRunning()) {
                bVar.j();
            }
        }
        nVar.f15245b.clear();
    }

    public final synchronized void m(s7.d dVar) {
        s7.d dVarClone = dVar.clone();
        if (dVarClone.t && !dVarClone.f16039v) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        dVarClone.f16039v = true;
        dVarClone.t = true;
        this.f5371j = dVarClone;
    }

    public final synchronized boolean n(t7.c<?> cVar) {
        s7.b bVarG = cVar.g();
        if (bVarG == null) {
            return true;
        }
        if (!this.d.a(bVarG)) {
            return false;
        }
        this.f5367f.f15252a.remove(cVar);
        cVar.f(null);
        return true;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // p7.i
    public final synchronized void onDestroy() {
        this.f5367f.onDestroy();
        Iterator it = w7.j.d(this.f5367f.f15252a).iterator();
        while (it.hasNext()) {
            i((t7.c) it.next());
        }
        this.f5367f.f15252a.clear();
        n nVar = this.d;
        Iterator it2 = w7.j.d(nVar.f15244a).iterator();
        while (it2.hasNext()) {
            nVar.a((s7.b) it2.next());
        }
        nVar.f15245b.clear();
        this.f5365c.b(this);
        this.f5365c.b(this.f5369h);
        w7.j.e().removeCallbacks(this.f5368g);
        this.f5363a.d(this);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // p7.i
    public final synchronized void onStart() {
        l();
        this.f5367f.onStart();
    }

    @Override // p7.i
    public final synchronized void onStop() {
        k();
        this.f5367f.onStop();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.d + ", treeNode=" + this.f5366e + "}";
    }
}
