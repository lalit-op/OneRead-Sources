package mb;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.api.a.c;
import com.google.android.gms.internal.base.zaq;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes.dex */
public final class a0<O extends com.google.android.gms.common.api.a.c> implements com.google.android.gms.common.api.d.a, com.google.android.gms.common.api.d.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotOnlyInitialized
    public final com.google.android.gms.common.api.a.e f14456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a<O> f14457c;
    public final r d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f14460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n0 f14461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14462i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d f14466m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f14455a = new LinkedList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f14458e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f14459f = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f14463j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public lb.b f14464k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14465l = 0;

    public a0(d dVar, com.google.android.gms.common.api.c<O> cVar) {
        this.f14466m = dVar;
        com.google.android.gms.common.api.a.e eVarZab = cVar.zab(dVar.f14496n.getLooper(), this);
        this.f14456b = eVarZab;
        this.f14457c = cVar.getApiKey();
        this.d = new r();
        this.f14460g = cVar.zaa();
        if (!eVarZab.requiresSignIn()) {
            this.f14461h = null;
        } else {
            this.f14461h = cVar.zac(dVar.f14487e, dVar.f14496n);
        }
    }

    public final void a(lb.b bVar) {
        HashSet hashSet = this.f14458e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        u0 u0Var = (u0) it.next();
        if (com.google.android.gms.common.internal.k.a(bVar, lb.b.f13905e)) {
            this.f14456b.getEndpointPackageName();
        }
        u0Var.getClass();
        throw null;
    }

    public final void b(Status status) {
        com.google.android.gms.common.internal.l.c(this.f14466m.f14496n);
        c(status, null, false);
    }

    public final void c(Status status, RuntimeException runtimeException, boolean z10) {
        com.google.android.gms.common.internal.l.c(this.f14466m.f14496n);
        if ((status == null) == (runtimeException == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f14455a.iterator();
        while (it.hasNext()) {
            t0 t0Var = (t0) it.next();
            if (!z10 || t0Var.f14547a == 2) {
                if (status != null) {
                    t0Var.a(status);
                } else {
                    t0Var.b(runtimeException);
                }
                it.remove();
            }
        }
    }

    public final void d() {
        LinkedList linkedList = this.f14455a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            t0 t0Var = (t0) arrayList.get(i10);
            if (!this.f14456b.isConnected()) {
                return;
            }
            if (h(t0Var)) {
                linkedList.remove(t0Var);
            }
        }
    }

    public final void e() {
        d dVar = this.f14466m;
        com.google.android.gms.common.internal.l.c(dVar.f14496n);
        this.f14464k = null;
        a(lb.b.f13905e);
        if (this.f14462i) {
            zaq zaqVar = dVar.f14496n;
            a<O> aVar = this.f14457c;
            zaqVar.removeMessages(11, aVar);
            dVar.f14496n.removeMessages(9, aVar);
            this.f14462i = false;
        }
        Iterator it = this.f14459f.values().iterator();
        if (it.hasNext()) {
            ((l0) it.next()).getClass();
            throw null;
        }
        d();
        g();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0079  */
    public final void f(int i10) {
        Iterator it;
        String str;
        d dVar = this.f14466m;
        com.google.android.gms.common.internal.l.c(dVar.f14496n);
        this.f14464k = null;
        this.f14462i = true;
        String lastDisconnectMessage = this.f14456b.getLastDisconnectMessage();
        r rVar = this.d;
        rVar.getClass();
        StringBuilder sb2 = new StringBuilder("The connection to Google Play services was lost");
        if (i10 != 1) {
            str = i10 == 3 ? " due to dead object exception." : " due to service disconnection.";
            if (lastDisconnectMessage != null) {
                sb2.append(" Last reason for disconnect: ");
                sb2.append(lastDisconnectMessage);
            }
            rVar.a(true, new Status(20, sb2.toString()));
            zaq zaqVar = dVar.f14496n;
            a<O> aVar = this.f14457c;
            zaqVar.sendMessageDelayed(Message.obtain(zaqVar, 9, aVar), 5000L);
            zaq zaqVar2 = dVar.f14496n;
            zaqVar2.sendMessageDelayed(Message.obtain(zaqVar2, 11, aVar), 120000L);
            dVar.f14489g.f7363a.clear();
            it = this.f14459f.values().iterator();
            if (it.hasNext()) {
                ((l0) it.next()).getClass();
                throw null;
            }
            return;
        }
        sb2.append(str);
        if (lastDisconnectMessage != null) {
            sb2.append(" Last reason for disconnect: ");
            sb2.append(lastDisconnectMessage);
        }
        rVar.a(true, new Status(20, sb2.toString()));
        zaq zaqVar3 = dVar.f14496n;
        a<O> aVar2 = this.f14457c;
        zaqVar3.sendMessageDelayed(Message.obtain(zaqVar3, 9, aVar2), 5000L);
        zaq zaqVar4 = dVar.f14496n;
        zaqVar4.sendMessageDelayed(Message.obtain(zaqVar4, 11, aVar2), 120000L);
        dVar.f14489g.f7363a.clear();
        it = this.f14459f.values().iterator();
        if (it.hasNext()) {
            return;
        }
        ((l0) it.next()).getClass();
        throw null;
    }

    public final void g() {
        d dVar = this.f14466m;
        zaq zaqVar = dVar.f14496n;
        a<O> aVar = this.f14457c;
        zaqVar.removeMessages(12, aVar);
        zaq zaqVar2 = dVar.f14496n;
        zaqVar2.sendMessageDelayed(zaqVar2.obtainMessage(12, aVar), dVar.f14484a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean h(t0 t0Var) {
        lb.d dVar;
        if (!(t0Var instanceof g0)) {
            com.google.android.gms.common.api.a.e eVar = this.f14456b;
            t0Var.d(this.d, eVar.requiresSignIn());
            try {
                t0Var.c(this);
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                eVar.disconnect("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        g0 g0Var = (g0) t0Var;
        lb.d[] dVarArrG = g0Var.g(this);
        if (dVarArrG == null || dVarArrG.length == 0) {
            dVar = null;
            break;
        }
        lb.d[] availableFeatures = this.f14456b.getAvailableFeatures();
        if (availableFeatures == null) {
            availableFeatures = new lb.d[0];
        }
        t3.b bVar = new t3.b(availableFeatures.length);
        for (lb.d dVar2 : availableFeatures) {
            bVar.put(dVar2.f13915a, Long.valueOf(dVar2.s()));
        }
        int length = dVarArrG.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                dVar = null;
                break;
            }
            dVar = dVarArrG[i10];
            Long l10 = (Long) bVar.getOrDefault(dVar.f13915a, null);
            if (l10 == null || l10.longValue() < dVar.s()) {
                break;
            }
            i10++;
        }
        if (dVar == null) {
            com.google.android.gms.common.api.a.e eVar2 = this.f14456b;
            t0Var.d(this.d, eVar2.requiresSignIn());
            try {
                t0Var.c(this);
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                eVar2.disconnect("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        String name = this.f14456b.getClass().getName();
        String str = dVar.f13915a;
        long jS = dVar.s();
        StringBuilder sb2 = new StringBuilder(name.length() + 77 + String.valueOf(str).length());
        sb2.append(name);
        sb2.append(" could not execute call because it requires feature (");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(jS);
        sb2.append(").");
        Log.w("GoogleApiManager", sb2.toString());
        if (!this.f14466m.f14497o || !g0Var.f(this)) {
            g0Var.b(new UnsupportedApiCallException(dVar));
            return true;
        }
        b0 b0Var = new b0(this.f14457c, dVar);
        int iIndexOf = this.f14463j.indexOf(b0Var);
        if (iIndexOf >= 0) {
            b0 b0Var2 = (b0) this.f14463j.get(iIndexOf);
            this.f14466m.f14496n.removeMessages(15, b0Var2);
            zaq zaqVar = this.f14466m.f14496n;
            Message messageObtain = Message.obtain(zaqVar, 15, b0Var2);
            this.f14466m.getClass();
            zaqVar.sendMessageDelayed(messageObtain, 5000L);
        } else {
            this.f14463j.add(b0Var);
            zaq zaqVar2 = this.f14466m.f14496n;
            Message messageObtain2 = Message.obtain(zaqVar2, 15, b0Var);
            this.f14466m.getClass();
            zaqVar2.sendMessageDelayed(messageObtain2, 5000L);
            zaq zaqVar3 = this.f14466m.f14496n;
            Message messageObtain3 = Message.obtain(zaqVar3, 16, b0Var);
            this.f14466m.getClass();
            zaqVar3.sendMessageDelayed(messageObtain3, 120000L);
            lb.b bVar2 = new lb.b(2, null);
            if (!i(bVar2)) {
                this.f14466m.c(bVar2, this.f14460g);
            }
        }
        return false;
    }

    public final boolean i(lb.b bVar) {
        synchronized (d.f14482r) {
            try {
                d dVar = this.f14466m;
                boolean z10 = false;
                if (dVar.f14493k == null || !dVar.f14494l.contains(this.f14457c)) {
                    return false;
                }
                s sVar = this.f14466m.f14493k;
                int i10 = this.f14460g;
                sVar.getClass();
                v0 v0Var = new v0(bVar, i10);
                AtomicReference<v0> atomicReference = sVar.f14557c;
                do {
                    if (atomicReference.compareAndSet(null, v0Var)) {
                        z10 = true;
                        break;
                    }
                } while (atomicReference.get() == null);
                if (z10) {
                    sVar.d.post(new w0(sVar, v0Var));
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean j(boolean z10) {
        com.google.android.gms.common.internal.l.c(this.f14466m.f14496n);
        com.google.android.gms.common.api.a.e eVar = this.f14456b;
        if (!eVar.isConnected() || this.f14459f.size() != 0) {
            return false;
        }
        r rVar = this.d;
        if (!((rVar.f14538a.isEmpty() && rVar.f14539b.isEmpty()) ? false : true)) {
            eVar.disconnect("Timing out service connection.");
            return true;
        }
        if (z10) {
            g();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [com.google.android.gms.common.api.a$e, xb.f] */
    public final void k() {
        lb.b bVar;
        d dVar = this.f14466m;
        com.google.android.gms.common.internal.l.c(dVar.f14496n);
        com.google.android.gms.common.api.a.e eVar = this.f14456b;
        if (eVar.isConnected() || eVar.isConnecting()) {
            return;
        }
        try {
            com.google.android.gms.common.internal.y yVar = dVar.f14489g;
            Context context = dVar.f14487e;
            yVar.getClass();
            com.google.android.gms.common.internal.l.h(context);
            int iC = 0;
            if (eVar.requiresGooglePlayServices()) {
                int minApkVersion = eVar.getMinApkVersion();
                SparseIntArray sparseIntArray = yVar.f7363a;
                int i10 = sparseIntArray.get(minApkVersion, -1);
                if (i10 != -1) {
                    iC = i10;
                } else {
                    int i11 = 0;
                    while (true) {
                        if (i11 >= sparseIntArray.size()) {
                            iC = -1;
                            break;
                        }
                        int iKeyAt = sparseIntArray.keyAt(i11);
                        if (iKeyAt > minApkVersion && sparseIntArray.get(iKeyAt) == 0) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                    if (iC == -1) {
                        iC = yVar.f7364b.c(context, minApkVersion);
                    }
                    sparseIntArray.put(minApkVersion, iC);
                }
            }
            if (iC != 0) {
                lb.b bVar2 = new lb.b(iC, null);
                String name = eVar.getClass().getName();
                String string = bVar2.toString();
                StringBuilder sb2 = new StringBuilder(name.length() + 35 + string.length());
                sb2.append("The service for ");
                sb2.append(name);
                sb2.append(" is not available: ");
                sb2.append(string);
                Log.w("GoogleApiManager", sb2.toString());
                m(bVar2, null);
                return;
            }
            d0 d0Var = new d0(dVar, eVar, this.f14457c);
            if (eVar.requiresSignIn()) {
                n0 n0Var = this.f14461h;
                com.google.android.gms.common.internal.l.h(n0Var);
                xb.f fVar = n0Var.f14531f;
                if (fVar != null) {
                    fVar.disconnect();
                }
                Integer numValueOf = Integer.valueOf(System.identityHashCode(n0Var));
                com.google.android.gms.common.internal.c cVar = n0Var.f14530e;
                cVar.f7265h = numValueOf;
                xb.b bVar3 = n0Var.f14529c;
                Context context2 = n0Var.f14527a;
                Handler handler = n0Var.f14528b;
                n0Var.f14531f = bVar3.buildClient(context2, handler.getLooper(), cVar, cVar.f7264g, (com.google.android.gms.common.api.d.a) n0Var, (com.google.android.gms.common.api.d.b) n0Var);
                n0Var.f14532g = d0Var;
                Set<Scope> set = n0Var.d;
                if (set == null || set.isEmpty()) {
                    handler.post(new oa.u(n0Var, 2));
                } else {
                    n0Var.f14531f.b();
                }
            }
            try {
                eVar.connect(d0Var);
                return;
            } catch (SecurityException e4) {
                e = e4;
                bVar = new lb.b(10);
            }
        } catch (IllegalStateException e10) {
            e = e10;
            bVar = new lb.b(10);
        }
        m(bVar, e);
    }

    public final void l(t0 t0Var) {
        com.google.android.gms.common.internal.l.c(this.f14466m.f14496n);
        boolean zIsConnected = this.f14456b.isConnected();
        LinkedList linkedList = this.f14455a;
        if (zIsConnected) {
            if (h(t0Var)) {
                g();
                return;
            } else {
                linkedList.add(t0Var);
                return;
            }
        }
        linkedList.add(t0Var);
        lb.b bVar = this.f14464k;
        if (bVar != null) {
            if ((bVar.f13907b == 0 || bVar.f13908c == null) ? false : true) {
                m(bVar, null);
                return;
            }
        }
        k();
    }

    public final void m(lb.b bVar, RuntimeException runtimeException) {
        xb.f fVar;
        com.google.android.gms.common.internal.l.c(this.f14466m.f14496n);
        n0 n0Var = this.f14461h;
        if (n0Var != null && (fVar = n0Var.f14531f) != null) {
            fVar.disconnect();
        }
        com.google.android.gms.common.internal.l.c(this.f14466m.f14496n);
        this.f14464k = null;
        this.f14466m.f14489g.f7363a.clear();
        a(bVar);
        if ((this.f14456b instanceof ob.d) && bVar.f13907b != 24) {
            d dVar = this.f14466m;
            dVar.f14485b = true;
            zaq zaqVar = dVar.f14496n;
            zaqVar.sendMessageDelayed(zaqVar.obtainMessage(19), 300000L);
        }
        if (bVar.f13907b == 4) {
            b(d.f14481q);
            return;
        }
        if (this.f14455a.isEmpty()) {
            this.f14464k = bVar;
            return;
        }
        if (runtimeException != null) {
            com.google.android.gms.common.internal.l.c(this.f14466m.f14496n);
            c(null, runtimeException, false);
            return;
        }
        if (!this.f14466m.f14497o) {
            b(d.d(this.f14457c, bVar));
            return;
        }
        c(d.d(this.f14457c, bVar), null, true);
        if (this.f14455a.isEmpty() || i(bVar) || this.f14466m.c(bVar, this.f14460g)) {
            return;
        }
        if (bVar.f13907b == 18) {
            this.f14462i = true;
        }
        if (!this.f14462i) {
            b(d.d(this.f14457c, bVar));
            return;
        }
        zaq zaqVar2 = this.f14466m.f14496n;
        Message messageObtain = Message.obtain(zaqVar2, 9, this.f14457c);
        this.f14466m.getClass();
        zaqVar2.sendMessageDelayed(messageObtain, 5000L);
    }

    public final void n() {
        com.google.android.gms.common.internal.l.c(this.f14466m.f14496n);
        Status status = d.f14480p;
        b(status);
        r rVar = this.d;
        rVar.getClass();
        rVar.a(false, status);
        for (g.a aVar : (g.a[]) this.f14459f.keySet().toArray(new g.a[0])) {
            l(new s0(aVar, new zb.h()));
        }
        a(new lb.b(4));
        com.google.android.gms.common.api.a.e eVar = this.f14456b;
        if (eVar.isConnected()) {
            eVar.onUserSignOut(new z(this));
        }
    }

    @Override // mb.i
    public final void onConnectionFailed(lb.b bVar) {
        m(bVar, null);
    }

    @Override // mb.c
    public final void onConnectionSuspended(int i10) {
        Looper looperMyLooper = Looper.myLooper();
        d dVar = this.f14466m;
        if (looperMyLooper == dVar.f14496n.getLooper()) {
            f(i10);
        } else {
            dVar.f14496n.post(new x(this, i10));
        }
    }

    @Override // mb.c
    public final void r() {
        Looper looperMyLooper = Looper.myLooper();
        d dVar = this.f14466m;
        if (looperMyLooper == dVar.f14496n.getLooper()) {
            e();
        } else {
            dVar.f14496n.post(new oa.u(this, 1));
        }
    }
}
