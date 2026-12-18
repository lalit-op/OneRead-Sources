package fd;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.internal.l;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import qb.j;
import qd.k;
import qd.o;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f11349j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final t3.b f11350k = new t3.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f11353c;
    public final k d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o<re.a> f11356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final me.b<le.e> f11357h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f11354e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f11355f = new AtomicBoolean();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f11358i = new CopyOnWriteArrayList();

    public interface a {
        void a(boolean z10);
    }

    @TargetApi(14)
    public static class b implements mb.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final AtomicReference<b> f11359a = new AtomicReference<>();

        @Override // mb.b.a
        public final void a(boolean z10) {
            synchronized (e.f11349j) {
                for (e eVar : new ArrayList(e.f11350k.values())) {
                    if (eVar.f11354e.get()) {
                        Log.d("FirebaseApp", "Notifying background state change listeners.");
                        Iterator it = eVar.f11358i.iterator();
                        while (it.hasNext()) {
                            ((a) it.next()).a(z10);
                        }
                    }
                }
            }
        }
    }

    @TargetApi(24)
    public static class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final AtomicReference<c> f11360b = new AtomicReference<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f11361a;

        public c(Context context) {
            this.f11361a = context;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            synchronized (e.f11349j) {
                Iterator it = ((t3.g.e) e.f11350k.values()).iterator();
                while (it.hasNext()) {
                    ((e) it.next()).d();
                }
            }
            this.f11361a.unregisterReceiver(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0070  */
    /* JADX WARN: Code duplicated, block: B:16:0x007a  */
    /* JADX WARN: Code duplicated, block: B:19:0x008d  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bb A[LOOP:0: B:25:0x00b5->B:27:0x00bb, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    public e(final Context context, f fVar, String str) {
        Bundle bundle;
        ?? arrayList;
        Iterator it;
        ArrayList arrayList2;
        a aVar;
        String str2;
        int i10 = 0;
        new CopyOnWriteArrayList();
        this.f11351a = context;
        l.e(str);
        this.f11352b = str;
        this.f11353c = fVar;
        fd.a aVar2 = FirebaseInitProvider.f8526a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList3 = new ArrayList();
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    str2 = ComponentDiscoveryService.class + " has no service info.";
                } else {
                    bundle = serviceInfo.metaData;
                }
                if (bundle == null) {
                    Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
                    arrayList = Collections.emptyList();
                } else {
                    arrayList = new ArrayList();
                    for (String str3 : bundle.keySet()) {
                        if (!"com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str3)) && str3.startsWith("com.google.firebase.components:")) {
                            arrayList.add(str3.substring(31));
                        }
                    }
                }
                it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList3.add(new qd.e((String) it.next(), i10));
                }
                Trace.endSection();
                Trace.beginSection("Runtime");
                UiExecutor uiExecutor = UiExecutor.INSTANCE;
                ArrayList arrayList4 = new ArrayList();
                arrayList2 = new ArrayList();
                arrayList4.addAll(arrayList3);
                final FirebaseCommonRegistrar firebaseCommonRegistrar = new FirebaseCommonRegistrar();
                arrayList4.add(new me.b() { // from class: qd.j
                    @Override // me.b
                    public final Object get() {
                        return firebaseCommonRegistrar;
                    }
                });
                final ExecutorsRegistrar executorsRegistrar = new ExecutorsRegistrar();
                arrayList4.add(new me.b() { // from class: qd.j
                    @Override // me.b
                    public final Object get() {
                        return executorsRegistrar;
                    }
                });
                arrayList2.add(qd.c.b(context, Context.class, new Class[0]));
                arrayList2.add(qd.c.b(this, e.class, new Class[0]));
                arrayList2.add(qd.c.b(fVar, f.class, new Class[0]));
                xe.b bVar = new xe.b();
                if (j4.g.a(context) && FirebaseInitProvider.f8527b.get()) {
                    arrayList2.add(qd.c.b(aVar2, g.class, new Class[0]));
                }
                k kVar = new k(uiExecutor, arrayList4, arrayList2, bVar);
                this.d = kVar;
                Trace.endSection();
                this.f11356g = new o<>(new me.b() { // from class: fd.c
                    @Override // me.b
                    public final Object get() {
                        e eVar = this.f11346a;
                        return new re.a(context, eVar.c(), (ke.c) eVar.d.a(ke.c.class));
                    }
                });
                this.f11357h = kVar.d(le.e.class);
                aVar = new a() { // from class: fd.d
                    @Override // fd.e.a
                    public final void a(boolean z10) {
                        e eVar = this.f11348a;
                        if (z10) {
                            eVar.getClass();
                        } else {
                            eVar.f11357h.get().b();
                        }
                    }
                };
                a();
                if (this.f11354e.get() && mb.b.f14470e.f14471a.get()) {
                    aVar.a(true);
                }
                this.f11358i.add(aVar);
                Trace.endSection();
            }
            str2 = "Context has no PackageManager.";
            Log.w("ComponentDiscovery", str2);
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        bundle = null;
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.emptyList();
        } else {
            arrayList = new ArrayList();
            while (r4.hasNext()) {
                if (!"com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str3))) {
                }
            }
        }
        it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(new qd.e((String) it.next(), i10));
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        UiExecutor uiExecutor2 = UiExecutor.INSTANCE;
        ArrayList arrayList5 = new ArrayList();
        arrayList2 = new ArrayList();
        arrayList5.addAll(arrayList3);
        final ComponentRegistrar firebaseCommonRegistrar2 = new FirebaseCommonRegistrar();
        arrayList5.add(new me.b() { // from class: qd.j
            @Override // me.b
            public final Object get() {
                return firebaseCommonRegistrar2;
            }
        });
        final ComponentRegistrar executorsRegistrar2 = new ExecutorsRegistrar();
        arrayList5.add(new me.b() { // from class: qd.j
            @Override // me.b
            public final Object get() {
                return executorsRegistrar2;
            }
        });
        arrayList2.add(qd.c.b(context, Context.class, new Class[0]));
        arrayList2.add(qd.c.b(this, e.class, new Class[0]));
        arrayList2.add(qd.c.b(fVar, f.class, new Class[0]));
        xe.b bVar2 = new xe.b();
        if (j4.g.a(context)) {
            arrayList2.add(qd.c.b(aVar2, g.class, new Class[0]));
        }
        k kVar2 = new k(uiExecutor2, arrayList5, arrayList2, bVar2);
        this.d = kVar2;
        Trace.endSection();
        this.f11356g = new o<>(new me.b() { // from class: fd.c
            @Override // me.b
            public final Object get() {
                e eVar = this.f11346a;
                return new re.a(context, eVar.c(), (ke.c) eVar.d.a(ke.c.class));
            }
        });
        this.f11357h = kVar2.d(le.e.class);
        aVar = new a() { // from class: fd.d
            @Override // fd.e.a
            public final void a(boolean z10) {
                e eVar = this.f11348a;
                if (z10) {
                    eVar.getClass();
                } else {
                    eVar.f11357h.get().b();
                }
            }
        };
        a();
        if (this.f11354e.get()) {
            aVar.a(true);
        }
        this.f11358i.add(aVar);
        Trace.endSection();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static e b() {
        e eVar;
        synchronized (f11349j) {
            eVar = (e) f11350k.getOrDefault("[DEFAULT]", null);
            if (eVar == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + j.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return eVar;
    }

    public static e e(Context context) {
        synchronized (f11349j) {
            if (f11350k.containsKey("[DEFAULT]")) {
                return b();
            }
            f fVarA = f.a(context);
            if (fVarA == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return f(context, fVarA);
        }
    }

    public static e f(Context context, f fVar) {
        e eVar;
        boolean z10;
        AtomicReference<b> atomicReference = b.f11359a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference<b> atomicReference2 = b.f11359a;
            if (atomicReference2.get() == null) {
                b bVar = new b();
                while (true) {
                    if (atomicReference2.compareAndSet(null, bVar)) {
                        z10 = true;
                        break;
                    }
                    if (atomicReference2.get() != null) {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    mb.b.b(application);
                    mb.b.f14470e.a(bVar);
                }
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f11349j) {
            t3.b bVar2 = f11350k;
            l.j("FirebaseApp name [DEFAULT] already exists!", true ^ bVar2.containsKey("[DEFAULT]"));
            l.i(context, "Application context cannot be null.");
            eVar = new e(context, fVar, "[DEFAULT]");
            bVar2.put("[DEFAULT]", eVar);
        }
        eVar.d();
        return eVar;
    }

    public final void a() {
        l.j("FirebaseApp was deleted", !this.f11355f.get());
    }

    public final String c() {
        StringBuilder sb2 = new StringBuilder();
        a();
        byte[] bytes = this.f11352b.getBytes(Charset.defaultCharset());
        sb2.append(bytes == null ? null : Base64.encodeToString(bytes, 11));
        sb2.append("+");
        a();
        byte[] bytes2 = this.f11353c.f11363b.getBytes(Charset.defaultCharset());
        sb2.append(bytes2 != null ? Base64.encodeToString(bytes2, 11) : null);
        return sb2.toString();
    }

    public final void d() {
        HashMap map;
        boolean z10 = true;
        if (!j4.g.a(this.f11351a)) {
            StringBuilder sb2 = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb2.append(this.f11352b);
            Log.i("FirebaseApp", sb2.toString());
            Context context = this.f11351a;
            AtomicReference<c> atomicReference = c.f11360b;
            if (atomicReference.get() == null) {
                c cVar = new c(context);
                while (!atomicReference.compareAndSet(null, cVar)) {
                    if (atomicReference.get() != null) {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb3 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb3.append(this.f11352b);
        Log.i("FirebaseApp", sb3.toString());
        k kVar = this.d;
        a();
        boolean zEquals = "[DEFAULT]".equals(this.f11352b);
        AtomicReference<Boolean> atomicReference2 = kVar.f15615e;
        Boolean boolValueOf = Boolean.valueOf(zEquals);
        while (!atomicReference2.compareAndSet(null, boolValueOf)) {
            if (atomicReference2.get() != null) {
                z10 = false;
                break;
            }
        }
        if (z10) {
            synchronized (kVar) {
                map = new HashMap(kVar.f15612a);
            }
            kVar.g(map, zEquals);
        }
        this.f11357h.get().b();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        eVar.a();
        return this.f11352b.equals(eVar.f11352b);
    }

    public final boolean g() {
        boolean z10;
        a();
        re.a aVar = this.f11356g.get();
        synchronized (aVar) {
            z10 = aVar.f15881b;
        }
        return z10;
    }

    public final int hashCode() {
        return this.f11352b.hashCode();
    }

    public final String toString() {
        com.google.android.gms.common.internal.k.a aVar = new com.google.android.gms.common.internal.k.a(this);
        aVar.a(this.f11352b, "name");
        aVar.a(this.f11353c, "options");
        return aVar.toString();
    }
}
