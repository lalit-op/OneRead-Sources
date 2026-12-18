package com.google.firebase.storage;

import alldocumentreader.office.viewer.filereader.viewer.pdf.g0;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.appset.zzq;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.firebase.storage.n.a;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.concurrent.Executor;
import zb.x;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n<ResultT extends a> extends com.google.firebase.storage.a<ResultT> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final HashMap<Integer, HashSet<Integer>> f8612j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q<zb.e<? super ResultT>, ResultT> f8614b;
    public final q<zb.c<ResultT>, ResultT> d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ResultT f8620i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8613a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q<zb.d, ResultT> f8615c = new q<>(this, 64, new a5.d(this, 6));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q<zb.b, ResultT> f8616e = new q<>(this, 256, new s6.b(this, 15));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q<e<? super ResultT>, ResultT> f8617f = new q<>(this, -465, new a5.b(20));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q<d<? super ResultT>, ResultT> f8618g = new q<>(this, 16, new n4.m(22));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile int f8619h = 1;

    public interface a {
        Exception a();
    }

    public class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Exception f8621a;

        public b(n nVar, StorageException storageException) {
            StorageException storageExceptionFromErrorStatus;
            Status status;
            if (storageException != null) {
                this.f8621a = storageException;
                return;
            }
            if (!nVar.m()) {
                if (nVar.f8619h == 64) {
                    status = Status.f7224g;
                } else {
                    storageExceptionFromErrorStatus = null;
                }
                this.f8621a = storageExceptionFromErrorStatus;
            }
            status = Status.f7226i;
            storageExceptionFromErrorStatus = StorageException.fromErrorStatus(status);
            this.f8621a = storageExceptionFromErrorStatus;
        }

        @Override // com.google.firebase.storage.n.a
        public final Exception a() {
            return this.f8621a;
        }
    }

    static {
        HashMap map = new HashMap();
        HashMap<Integer, HashSet<Integer>> map2 = new HashMap<>();
        f8612j = map2;
        map.put(1, new HashSet(Arrays.asList(16, 256)));
        map.put(2, new HashSet(Arrays.asList(8, 32)));
        map.put(4, new HashSet(Arrays.asList(8, 32)));
        map.put(16, new HashSet(Arrays.asList(2, 256)));
        map.put(64, new HashSet(Arrays.asList(2, 256)));
        map2.put(1, new HashSet<>(Arrays.asList(2, 64)));
        map2.put(2, new HashSet<>(Arrays.asList(4, 64, 128)));
        map2.put(4, new HashSet<>(Arrays.asList(4, 64, 128)));
        map2.put(8, new HashSet<>(Arrays.asList(16, 64, 128)));
        map2.put(32, new HashSet<>(Arrays.asList(256, 64, 128)));
    }

    public n() {
        int i10 = 9;
        this.f8614b = new q<>(this, 128, new g0(this, i10));
        this.d = new q<>(this, 448, new alldocumentreader.office.viewer.filereader.viewer.pdf.h(this, i10));
    }

    public static String t(int i10) {
        if (i10 == 1) {
            return "INTERNAL_STATE_NOT_STARTED";
        }
        if (i10 == 2) {
            return "INTERNAL_STATE_QUEUED";
        }
        if (i10 == 4) {
            return "INTERNAL_STATE_IN_PROGRESS";
        }
        if (i10 == 8) {
            return "INTERNAL_STATE_PAUSING";
        }
        if (i10 == 16) {
            return "INTERNAL_STATE_PAUSED";
        }
        if (i10 == 32) {
            return "INTERNAL_STATE_CANCELING";
        }
        if (i10 == 64) {
            return "INTERNAL_STATE_FAILURE";
        }
        if (i10 != 128) {
            return i10 != 256 ? "Unknown Internal State!" : "INTERNAL_STATE_CANCELED";
        }
        return "INTERNAL_STATE_SUCCESS";
    }

    public final boolean A(int i10) {
        int[] iArr = {i10};
        HashMap<Integer, HashSet<Integer>> map = f8612j;
        synchronized (this.f8613a) {
            int i11 = iArr[0];
            HashSet<Integer> hashSet = map.get(Integer.valueOf(this.f8619h));
            if (hashSet == null || !hashSet.contains(Integer.valueOf(i11))) {
                StringBuilder sb2 = new StringBuilder("unable to change internal state to: ");
                StringBuilder sb3 = new StringBuilder();
                sb3.append(t(iArr[0]));
                sb3.append(", ");
                sb2.append(sb3.substring(0, sb3.length() - 2));
                sb2.append(" isUser: false from state:");
                sb2.append(t(this.f8619h));
                Log.w("StorageTask", sb2.toString());
                return false;
            }
            this.f8619h = i11;
            int i12 = this.f8619h;
            if (i12 == 2) {
                o.f8622c.a(this);
            } else if (i12 != 4 && i12 != 16 && i12 != 64 && i12 != 128 && i12 == 256) {
                v();
            }
            this.f8614b.b();
            this.f8615c.b();
            this.f8616e.b();
            this.d.b();
            this.f8618g.b();
            this.f8617f.b();
            if (Log.isLoggable("StorageTask", 3)) {
                Log.d("StorageTask", "changed internal state to: " + t(i11) + " isUser: false from state:" + t(this.f8619h));
            }
            return true;
        }
    }

    @Override // zb.g
    public final void a(Executor executor, zb.b bVar) {
        com.google.android.gms.common.internal.l.h(bVar);
        com.google.android.gms.common.internal.l.h(executor);
        this.f8616e.a(executor, bVar);
    }

    @Override // zb.g
    public final void b(zb.b bVar) {
        this.f8616e.a(null, bVar);
    }

    @Override // zb.g
    public final void c(Executor executor, zb.c cVar) {
        com.google.android.gms.common.internal.l.h(executor);
        this.d.a(executor, cVar);
    }

    @Override // zb.g
    public final zb.g<Object> d(Executor executor, zb.d dVar) {
        com.google.android.gms.common.internal.l.h(dVar);
        com.google.android.gms.common.internal.l.h(executor);
        this.f8615c.a(executor, dVar);
        return this;
    }

    @Override // zb.g
    public final zb.g<Object> e(zb.d dVar) {
        this.f8615c.a(null, dVar);
        return this;
    }

    @Override // zb.g
    public final zb.g<Object> f(Executor executor, zb.e<? super Object> eVar) {
        com.google.android.gms.common.internal.l.h(executor);
        com.google.android.gms.common.internal.l.h(eVar);
        this.f8614b.a(executor, eVar);
        return this;
    }

    @Override // zb.g
    public final zb.g<Object> g(zb.e<? super Object> eVar) {
        this.f8614b.a(null, eVar);
        return this;
    }

    @Override // zb.g
    public final <ContinuationResultT> zb.g<ContinuationResultT> h(Executor executor, final zb.a<ResultT, ContinuationResultT> aVar) {
        final zb.h hVar = new zb.h();
        this.d.a(executor, new zb.c() { // from class: com.google.firebase.storage.h
            @Override // zb.c
            public final void onComplete(zb.g gVar) {
                zb.a aVar2 = aVar;
                zb.h hVar2 = hVar;
                n nVar = this.f8600a;
                nVar.getClass();
                try {
                    Object objThen = aVar2.then(nVar);
                    if (hVar2.f19910a.n()) {
                        return;
                    }
                    hVar2.b(objThen);
                } catch (RuntimeExecutionException e4) {
                    e = e4;
                    if (e.getCause() instanceof Exception) {
                        e = (Exception) e.getCause();
                    }
                    hVar2.a(e);
                } catch (Exception e10) {
                    e = e10;
                    hVar2.a(e);
                }
            }
        });
        return hVar.f19910a;
    }

    @Override // zb.g
    public final zb.g i(zzq zzqVar) {
        return q(null, zzqVar);
    }

    @Override // zb.g
    public final <ContinuationResultT> zb.g<ContinuationResultT> j(Executor executor, zb.a<ResultT, zb.g<ContinuationResultT>> aVar) {
        return q(executor, aVar);
    }

    @Override // zb.g
    public final Exception k() {
        if (s() == null) {
            return null;
        }
        return s().a();
    }

    @Override // zb.g
    public final Object l() {
        if (s() == null) {
            throw new IllegalStateException();
        }
        Exception excA = s().a();
        if (excA == null) {
            return s();
        }
        throw new RuntimeExecutionException(excA);
    }

    @Override // zb.g
    public final boolean m() {
        return this.f8619h == 256;
    }

    @Override // zb.g
    public final boolean n() {
        return (this.f8619h & 448) != 0;
    }

    @Override // zb.g
    public final boolean o() {
        return (this.f8619h & 128) != 0;
    }

    @Override // zb.g
    public final <ContinuationResultT> zb.g<ContinuationResultT> p(Executor executor, zb.f<ResultT, ContinuationResultT> fVar) {
        return z(executor, fVar);
    }

    public final x q(Executor executor, final zb.a aVar) {
        final f3.p pVar = new f3.p(5);
        final zb.h hVar = new zb.h((k2.c) pVar.f10931b);
        this.d.a(executor, new zb.c() { // from class: com.google.firebase.storage.i
            @Override // zb.c
            public final void onComplete(zb.g gVar) {
                zb.a aVar2 = aVar;
                zb.h hVar2 = hVar;
                n nVar = this.f8603a;
                nVar.getClass();
                try {
                    zb.g gVar2 = (zb.g) aVar2.then(nVar);
                    if (hVar2.f19910a.n()) {
                        return;
                    }
                    if (gVar2 == null) {
                        e = new NullPointerException("Continuation returned null");
                        hVar2.a(e);
                        return;
                    }
                    gVar2.g(new k(hVar2));
                    gVar2.e(new l(hVar2));
                    f3.p pVar2 = pVar;
                    Objects.requireNonNull(pVar2);
                    gVar2.b(new m(pVar2));
                } catch (RuntimeExecutionException e4) {
                    e = e4;
                    if (e.getCause() instanceof Exception) {
                        e = (Exception) e.getCause();
                    }
                } catch (Exception e10) {
                    e = e10;
                }
            }
        });
        return hVar.f19910a;
    }

    public final void r() {
        if (n()) {
            return;
        }
        if (((this.f8619h & 16) != 0) || this.f8619h == 2 || A(256)) {
            return;
        }
        A(64);
    }

    public final ResultT s() {
        ResultT resultt = this.f8620i;
        if (resultt != null) {
            return resultt;
        }
        if (!n()) {
            return null;
        }
        if (this.f8620i == null) {
            this.f8620i = (ResultT) x();
        }
        return this.f8620i;
    }

    public abstract g u();

    public void v() {
    }

    public abstract void w();

    public final ResultT x() {
        r.b bVarY;
        synchronized (this.f8613a) {
            bVarY = y();
        }
        return bVarY;
    }

    public abstract r.b y();

    public final x z(Executor executor, final zb.f fVar) {
        final f3.p pVar = new f3.p(5);
        final zb.h hVar = new zb.h((k2.c) pVar.f10931b);
        this.f8614b.a(executor, new zb.e() { // from class: com.google.firebase.storage.j
            @Override // zb.e
            public final void onSuccess(Object obj) {
                zb.f fVar2 = fVar;
                zb.h hVar2 = hVar;
                try {
                    zb.g gVarH = fVar2.h((n.a) obj);
                    Objects.requireNonNull(hVar2);
                    gVarH.g(new k(hVar2));
                    gVarH.e(new l(hVar2));
                    f3.p pVar2 = pVar;
                    Objects.requireNonNull(pVar2);
                    gVarH.b(new m(pVar2));
                } catch (RuntimeExecutionException e4) {
                    e = e4;
                    if (e.getCause() instanceof Exception) {
                        e = (Exception) e.getCause();
                    }
                    hVar2.a(e);
                } catch (Exception e10) {
                    e = e10;
                    hVar2.a(e);
                }
            }
        });
        return hVar.f19910a;
    }
}
