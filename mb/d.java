package mb;

import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.internal.base.zal;
import com.google.android.gms.internal.base.zaq;
import com.google.android.gms.internal.common.zzd;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.GuardedBy;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Handler.Callback {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Status f14480p = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Status f14481q = new Status(4, "The user must be signed in to make this API call.");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Object f14482r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @GuardedBy("lock")
    public static d f14483s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f14484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.gms.common.internal.o f14486c;
    public ob.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f14487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final lb.e f14488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.gms.common.internal.y f14489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicInteger f14490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f14491i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ConcurrentHashMap f14492j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @GuardedBy("lock")
    public s f14493k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @GuardedBy("lock")
    public final t3.d f14494l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final t3.d f14495m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotOnlyInitialized
    public final zaq f14496n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile boolean f14497o;

    public d(Context context, Looper looper) {
        lb.e eVar = lb.e.d;
        this.f14484a = 10000L;
        this.f14485b = false;
        this.f14490h = new AtomicInteger(1);
        this.f14491i = new AtomicInteger(0);
        this.f14492j = new ConcurrentHashMap(5, 0.75f, 1);
        this.f14493k = null;
        this.f14494l = new t3.d();
        this.f14495m = new t3.d();
        this.f14497o = true;
        this.f14487e = context;
        zaq zaqVar = new zaq(looper, this);
        this.f14496n = zaqVar;
        this.f14488f = eVar;
        this.f14489g = new com.google.android.gms.common.internal.y();
        PackageManager packageManager = context.getPackageManager();
        if (qb.f.f15532e == null) {
            qb.f.f15532e = Boolean.valueOf(qb.h.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (qb.f.f15532e.booleanValue()) {
            this.f14497o = false;
        }
        zaqVar.sendMessage(zaqVar.obtainMessage(6));
    }

    public static Status d(a<?> aVar, lb.b bVar) {
        String str = aVar.f14453b.f7232b;
        String strValueOf = String.valueOf(bVar);
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 63 + strValueOf.length());
        sb2.append("API: ");
        sb2.append(str);
        sb2.append(" is not available on this device. Connection failed with: ");
        sb2.append(strValueOf);
        return new Status(1, 17, sb2.toString(), bVar.f13908c, bVar);
    }

    public static d g(Context context) {
        d dVar;
        synchronized (f14482r) {
            if (f14483s == null) {
                Looper looper = com.google.android.gms.common.internal.g.b().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = lb.e.f13919c;
                f14483s = new d(applicationContext, looper);
            }
            dVar = f14483s;
        }
        return dVar;
    }

    public final void a(s sVar) {
        synchronized (f14482r) {
            if (this.f14493k != sVar) {
                this.f14493k = sVar;
                this.f14494l.clear();
            }
            this.f14494l.addAll(sVar.f14542f);
        }
    }

    public final boolean b() {
        if (this.f14485b) {
            return false;
        }
        com.google.android.gms.common.internal.n nVar = com.google.android.gms.common.internal.m.a().f7327a;
        if (nVar != null && !nVar.f7330b) {
            return false;
        }
        int i10 = this.f14489g.f7363a.get(203400000, -1);
        return i10 == -1 || i10 == 0;
    }

    public final boolean c(lb.b bVar, int i10) {
        PendingIntent activity;
        lb.e eVar = this.f14488f;
        eVar.getClass();
        Context context = this.f14487e;
        if (rb.a.M(context)) {
            return false;
        }
        int i11 = bVar.f13907b;
        if ((i11 == 0 || bVar.f13908c == null) ? false : true) {
            activity = bVar.f13908c;
        } else {
            activity = null;
            Intent intentB = eVar.b(i11, null, context);
            if (intentB != null) {
                activity = PendingIntent.getActivity(context, 0, intentB, zzd.zza | 134217728);
            }
        }
        if (activity == null) {
            return false;
        }
        int i12 = GoogleApiActivity.f7219b;
        Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
        intent.putExtra("pending_intent", activity);
        intent.putExtra("failing_client_id", i10);
        intent.putExtra("notify_manager", true);
        eVar.h(context, i11, zal.zaa(context, 0, intent, zal.zaa | 134217728));
        return true;
    }

    public final a0<?> e(com.google.android.gms.common.api.c<?> cVar) {
        Object apiKey = cVar.getApiKey();
        ConcurrentHashMap concurrentHashMap = this.f14492j;
        a0<?> a0Var = (a0) concurrentHashMap.get(apiKey);
        if (a0Var == null) {
            a0Var = new a0<>(this, cVar);
            concurrentHashMap.put(apiKey, a0Var);
        }
        if (a0Var.f14456b.requiresSignIn()) {
            this.f14495m.add(apiKey);
        }
        a0Var.k();
        return a0Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    public final <T> void f(zb.h<T> hVar, int i10, com.google.android.gms.common.api.c cVar) {
        h0 h0Var;
        if (i10 != 0) {
            a apiKey = cVar.getApiKey();
            if (b()) {
                com.google.android.gms.common.internal.n nVar = com.google.android.gms.common.internal.m.a().f7327a;
                boolean z10 = true;
                if (nVar != null) {
                    if (nVar.f7330b) {
                        a0 a0Var = (a0) this.f14492j.get(apiKey);
                        if (a0Var != null) {
                            Object obj = a0Var.f14456b;
                            if (obj instanceof com.google.android.gms.common.internal.b) {
                                com.google.android.gms.common.internal.b bVar = (com.google.android.gms.common.internal.b) obj;
                                if (!bVar.hasConnectionInfo() || bVar.isConnecting()) {
                                    z10 = nVar.f7331c;
                                } else {
                                    com.google.android.gms.common.internal.d dVarA = h0.a(a0Var, bVar, i10);
                                    if (dVarA != null) {
                                        a0Var.f14465l++;
                                        z10 = dVarA.f7272c;
                                    }
                                }
                            }
                        } else {
                            z10 = nVar.f7331c;
                        }
                    }
                    h0Var = null;
                }
                h0Var = new h0(this, i10, apiKey, z10 ? System.currentTimeMillis() : 0L, z10 ? SystemClock.elapsedRealtime() : 0L);
            } else {
                h0Var = null;
            }
            if (h0Var != null) {
                final zaq zaqVar = this.f14496n;
                zaqVar.getClass();
                hVar.f19910a.c(new Executor() { // from class: mb.v
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        zaqVar.post(runnable);
                    }
                }, h0Var);
            }
        }
    }

    public final void h(lb.b bVar, int i10) {
        if (c(bVar, i10)) {
            return;
        }
        zaq zaqVar = this.f14496n;
        zaqVar.sendMessage(zaqVar.obtainMessage(5, i10, 0, bVar));
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:139:0x032f  */
    /* JADX WARN: Code duplicated, block: B:140:0x033a  */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        lb.d[] dVarArrG;
        boolean z10;
        int i10 = message.what;
        zaq zaqVar = this.f14496n;
        ConcurrentHashMap concurrentHashMap = this.f14492j;
        Context context = this.f14487e;
        a0 a0Var = null;
        switch (i10) {
            case 1:
                this.f14484a = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                zaqVar.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    zaqVar.sendMessageDelayed(zaqVar.obtainMessage(12, (a) it.next()), this.f14484a);
                }
                return true;
            case 2:
                ((u0) message.obj).getClass();
                throw null;
            case 3:
                for (a0 a0Var2 : concurrentHashMap.values()) {
                    com.google.android.gms.common.internal.l.c(a0Var2.f14466m.f14496n);
                    a0Var2.f14464k = null;
                    a0Var2.k();
                }
                return true;
            case 4:
            case 8:
            case 13:
                k0 k0Var = (k0) message.obj;
                a0<?> a0VarE = (a0) concurrentHashMap.get(k0Var.f14519c.getApiKey());
                if (a0VarE == null) {
                    a0VarE = e(k0Var.f14519c);
                }
                boolean zRequiresSignIn = a0VarE.f14456b.requiresSignIn();
                t0 t0Var = k0Var.f14517a;
                if (!zRequiresSignIn || this.f14491i.get() == k0Var.f14518b) {
                    a0VarE.l(t0Var);
                } else {
                    t0Var.a(f14480p);
                    a0VarE.n();
                }
                return true;
            case 5:
                int i11 = message.arg1;
                lb.b bVar = (lb.b) message.obj;
                for (a0 a0Var3 : concurrentHashMap.values()) {
                    if (a0Var3.f14460g == i11) {
                        a0Var = a0Var3;
                        if (a0Var != null) {
                            StringBuilder sb2 = new StringBuilder(76);
                            sb2.append("Could not find API instance ");
                            sb2.append(i11);
                            sb2.append(" while trying to fail enqueued calls.");
                            Log.wtf("GoogleApiManager", sb2.toString(), new Exception());
                        } else if (bVar.f13907b == 13) {
                            this.f14488f.getClass();
                            AtomicBoolean atomicBoolean = lb.h.f13926a;
                            String strS = lb.b.s(bVar.f13907b);
                            int length = String.valueOf(strS).length();
                            String str = bVar.d;
                            StringBuilder sb3 = new StringBuilder(length + 69 + String.valueOf(str).length());
                            sb3.append("Error resolution was canceled by the user, original error message: ");
                            sb3.append(strS);
                            sb3.append(": ");
                            sb3.append(str);
                            a0Var.b(new Status(17, sb3.toString()));
                        } else {
                            a0Var.b(d(a0Var.f14457c, bVar));
                        }
                        return true;
                    }
                }
                if (a0Var != null) {
                    StringBuilder sb4 = new StringBuilder(76);
                    sb4.append("Could not find API instance ");
                    sb4.append(i11);
                    sb4.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb4.toString(), new Exception());
                } else if (bVar.f13907b == 13) {
                    this.f14488f.getClass();
                    AtomicBoolean atomicBoolean2 = lb.h.f13926a;
                    String strS2 = lb.b.s(bVar.f13907b);
                    int length2 = String.valueOf(strS2).length();
                    String str2 = bVar.d;
                    StringBuilder sb5 = new StringBuilder(length2 + 69 + String.valueOf(str2).length());
                    sb5.append("Error resolution was canceled by the user, original error message: ");
                    sb5.append(strS2);
                    sb5.append(": ");
                    sb5.append(str2);
                    a0Var.b(new Status(17, sb5.toString()));
                } else {
                    a0Var.b(d(a0Var.f14457c, bVar));
                }
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    b.b((Application) context.getApplicationContext());
                    b bVar2 = b.f14470e;
                    bVar2.a(new w(this));
                    AtomicBoolean atomicBoolean3 = bVar2.f14472b;
                    boolean z11 = atomicBoolean3.get();
                    AtomicBoolean atomicBoolean4 = bVar2.f14471a;
                    if (!z11) {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                        ActivityManager.getMyMemoryState(runningAppProcessInfo);
                        if (!atomicBoolean3.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                            atomicBoolean4.set(true);
                        }
                    }
                    if (!atomicBoolean4.get()) {
                        this.f14484a = 300000L;
                    }
                }
                return true;
            case 7:
                e((com.google.android.gms.common.api.c) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    a0 a0Var4 = (a0) concurrentHashMap.get(message.obj);
                    com.google.android.gms.common.internal.l.c(a0Var4.f14466m.f14496n);
                    if (a0Var4.f14462i) {
                        a0Var4.k();
                    }
                }
                return true;
            case 10:
                t3.d dVar = this.f14495m;
                Iterator it2 = dVar.iterator();
                while (true) {
                    t3.g.a aVar = (t3.g.a) it2;
                    if (!aVar.hasNext()) {
                        dVar.clear();
                        return true;
                    }
                    a0 a0Var5 = (a0) concurrentHashMap.remove((a) aVar.next());
                    if (a0Var5 != null) {
                        a0Var5.n();
                    }
                }
                break;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    a0 a0Var6 = (a0) concurrentHashMap.get(message.obj);
                    d dVar2 = a0Var6.f14466m;
                    com.google.android.gms.common.internal.l.c(dVar2.f14496n);
                    boolean z12 = a0Var6.f14462i;
                    if (z12) {
                        if (z12) {
                            d dVar3 = a0Var6.f14466m;
                            zaq zaqVar2 = dVar3.f14496n;
                            Object obj = a0Var6.f14457c;
                            zaqVar2.removeMessages(11, obj);
                            dVar3.f14496n.removeMessages(9, obj);
                            a0Var6.f14462i = false;
                        }
                        a0Var6.b(dVar2.f14488f.d(dVar2.f14487e) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
                        a0Var6.f14456b.disconnect("Timing out connection while resuming.");
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ((a0) concurrentHashMap.get(message.obj)).j(true);
                }
                return true;
            case 14:
                t tVar = (t) message.obj;
                a<?> aVar2 = tVar.f14545a;
                tVar.f14546b.b(!concurrentHashMap.containsKey(aVar2) ? Boolean.FALSE : Boolean.valueOf(((a0) concurrentHashMap.get(aVar2)).j(false)));
                return true;
            case 15:
                b0 b0Var = (b0) message.obj;
                if (concurrentHashMap.containsKey(b0Var.f14474a)) {
                    a0 a0Var7 = (a0) concurrentHashMap.get(b0Var.f14474a);
                    if (a0Var7.f14463j.contains(b0Var) && !a0Var7.f14462i) {
                        if (a0Var7.f14456b.isConnected()) {
                            a0Var7.d();
                        } else {
                            a0Var7.k();
                        }
                    }
                }
                return true;
            case 16:
                b0 b0Var2 = (b0) message.obj;
                if (concurrentHashMap.containsKey(b0Var2.f14474a)) {
                    a0<?> a0Var8 = (a0) concurrentHashMap.get(b0Var2.f14474a);
                    if (a0Var8.f14463j.remove(b0Var2)) {
                        d dVar4 = a0Var8.f14466m;
                        dVar4.f14496n.removeMessages(15, b0Var2);
                        dVar4.f14496n.removeMessages(16, b0Var2);
                        LinkedList linkedList = a0Var8.f14455a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        Iterator it3 = linkedList.iterator();
                        while (true) {
                            boolean zHasNext = it3.hasNext();
                            lb.d dVar5 = b0Var2.f14475b;
                            if (zHasNext) {
                                t0 t0Var2 = (t0) it3.next();
                                if ((t0Var2 instanceof g0) && (dVarArrG = ((g0) t0Var2).g(a0Var8)) != null) {
                                    int length3 = dVarArrG.length;
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 < length3) {
                                            if (com.google.android.gms.common.internal.k.a(dVarArrG[i12], dVar5)) {
                                                z10 = i12 >= 0;
                                            } else {
                                                i12++;
                                            }
                                        }
                                    }
                                    if (z10) {
                                        arrayList.add(t0Var2);
                                    }
                                }
                            } else {
                                int size = arrayList.size();
                                for (int i13 = 0; i13 < size; i13++) {
                                    t0 t0Var3 = (t0) arrayList.get(i13);
                                    linkedList.remove(t0Var3);
                                    t0Var3.b(new UnsupportedApiCallException(dVar5));
                                }
                            }
                        }
                    }
                }
                return true;
            case 17:
                com.google.android.gms.common.internal.o oVar = this.f14486c;
                if (oVar != null) {
                    if (oVar.f7333a > 0 || b()) {
                        if (this.d == null) {
                            this.d = new ob.c(context);
                        }
                        this.d.a(oVar);
                    }
                    this.f14486c = null;
                }
                return true;
            case 18:
                i0 i0Var = (i0) message.obj;
                long j10 = i0Var.f14513c;
                com.google.android.gms.common.internal.j jVar = i0Var.f14511a;
                int i14 = i0Var.f14512b;
                if (j10 == 0) {
                    com.google.android.gms.common.internal.o oVar2 = new com.google.android.gms.common.internal.o(i14, Arrays.asList(jVar));
                    if (this.d == null) {
                        this.d = new ob.c(context);
                    }
                    this.d.a(oVar2);
                } else {
                    com.google.android.gms.common.internal.o oVar3 = this.f14486c;
                    if (oVar3 != null) {
                        List<com.google.android.gms.common.internal.j> list = oVar3.f7334b;
                        if (oVar3.f7333a != i14 || (list != null && list.size() >= i0Var.d)) {
                            zaqVar.removeMessages(17);
                            com.google.android.gms.common.internal.o oVar4 = this.f14486c;
                            if (oVar4 != null) {
                                if (oVar4.f7333a > 0 || b()) {
                                    if (this.d == null) {
                                        this.d = new ob.c(context);
                                    }
                                    this.d.a(oVar4);
                                }
                                this.f14486c = null;
                            }
                        } else {
                            com.google.android.gms.common.internal.o oVar5 = this.f14486c;
                            if (oVar5.f7334b == null) {
                                oVar5.f7334b = new ArrayList();
                            }
                            oVar5.f7334b.add(jVar);
                        }
                    }
                    if (this.f14486c == null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(jVar);
                        this.f14486c = new com.google.android.gms.common.internal.o(i14, arrayList2);
                        zaqVar.sendMessageDelayed(zaqVar.obtainMessage(17), i0Var.f14513c);
                    }
                }
                return true;
            case 19:
                this.f14485b = false;
                return true;
            default:
                a.a.m(31, "Unknown message id: ", i10, "GoogleApiManager");
                return false;
        }
    }
}
