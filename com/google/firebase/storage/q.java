package com.google.firebase.storage;

import android.os.Handler;
import com.google.firebase.storage.n.a;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class q<ListenerTypeT, ResultT extends n.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentLinkedQueue f8630a = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<ListenerTypeT, ve.d> f8631b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n<ResultT> f8632c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a<ListenerTypeT, ResultT> f8633e;

    public interface a<ListenerTypeT, ResultT> {
        void b(Object obj, n.a aVar);
    }

    public q(n<ResultT> nVar, int i10, a<ListenerTypeT, ResultT> aVar) {
        this.f8632c = nVar;
        this.d = i10;
        this.f8633e = aVar;
    }

    public final void a(Executor executor, Object obj) {
        boolean z10;
        ve.d dVar;
        com.google.android.gms.common.internal.l.h(obj);
        synchronized (this.f8632c.f8613a) {
            z10 = (this.f8632c.f8619h & this.d) != 0;
            this.f8630a.add(obj);
            dVar = new ve.d(executor);
            this.f8631b.put(obj, dVar);
        }
        if (z10) {
            a5.o oVar = new a5.o(4, this, obj, this.f8632c.x());
            Handler handler = dVar.f17299a;
            if (handler != null) {
                handler.post(oVar);
            } else if (executor != null) {
                executor.execute(oVar);
            } else {
                p.f8627c.execute(oVar);
            }
        }
    }

    public final void b() {
        if ((this.f8632c.f8619h & this.d) != 0) {
            n.a aVarX = this.f8632c.x();
            for (Object obj : this.f8630a) {
                ve.d dVar = this.f8631b.get(obj);
                if (dVar != null) {
                    a5.n nVar = new a5.n(3, this, obj, aVarX);
                    Handler handler = dVar.f17299a;
                    if (handler == null) {
                        Executor executor = dVar.f17300b;
                        if (executor != null) {
                            executor.execute(nVar);
                        } else {
                            p.f8627c.execute(nVar);
                        }
                    } else {
                        handler.post(nVar);
                    }
                }
            }
        }
    }
}
