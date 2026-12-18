package te;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import zb.j;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Random f16324j = new Random();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final HashMap f16325k = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f16326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f16327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f16328c;
    public final fd.e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ne.d f16329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final gd.b f16330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final me.b<jd.a> f16331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f16332h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f16333i;

    public static class a implements mb.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final AtomicReference<a> f16334a = new AtomicReference<>();

        @Override // mb.b.a
        public final void a(boolean z10) {
            Random random = i.f16324j;
            synchronized (i.class) {
                Iterator it = i.f16325k.values().iterator();
                while (it.hasNext()) {
                    ((e) it.next()).c(z10);
                }
            }
        }
    }

    public i() {
        throw null;
    }

    public i(Context context, @ld.b ScheduledExecutorService scheduledExecutorService, fd.e eVar, ne.d dVar, gd.b bVar, me.b<jd.a> bVar2) {
        boolean z10;
        this.f16326a = new HashMap();
        this.f16333i = new HashMap();
        this.f16327b = context;
        this.f16328c = scheduledExecutorService;
        this.d = eVar;
        this.f16329e = dVar;
        this.f16330f = bVar;
        this.f16331g = bVar2;
        eVar.a();
        this.f16332h = eVar.f11353c.f11363b;
        AtomicReference<a> atomicReference = a.f16334a;
        Application application = (Application) context.getApplicationContext();
        AtomicReference<a> atomicReference2 = a.f16334a;
        if (atomicReference2.get() == null) {
            a aVar = new a();
            while (true) {
                if (atomicReference2.compareAndSet(null, aVar)) {
                    z10 = true;
                    break;
                } else if (atomicReference2.get() != null) {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                mb.b.b(application);
                mb.b.f14470e.a(aVar);
            }
        }
        j.c(new Callable() { // from class: te.h
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f16323a.c();
            }
        }, scheduledExecutorService);
    }

    public final synchronized e a(fd.e eVar, ne.d dVar, gd.b bVar, ScheduledExecutorService scheduledExecutorService, ue.e eVar2, ue.e eVar3, ue.e eVar4, ConfigFetchHandler configFetchHandler, ue.h hVar, com.google.firebase.remoteconfig.internal.b bVar2) {
        if (!this.f16326a.containsKey("firebase")) {
            eVar.a();
            e eVar5 = new e(dVar, eVar.f11352b.equals("[DEFAULT]") ? bVar : null, scheduledExecutorService, eVar2, eVar3, eVar4, configFetchHandler, hVar, bVar2, e(eVar, dVar, configFetchHandler, eVar3, this.f16327b, bVar2));
            eVar3.b();
            eVar4.b();
            eVar2.b();
            this.f16326a.put("firebase", eVar5);
            f16325k.put("firebase", eVar5);
        }
        return (e) this.f16326a.get("firebase");
    }

    public final ue.e b(String str) {
        ue.j jVar;
        String str2 = String.format("%s_%s_%s_%s.json", "frc", this.f16332h, "firebase", str);
        ScheduledExecutorService scheduledExecutorService = this.f16328c;
        Context context = this.f16327b;
        HashMap map = ue.j.f16770c;
        synchronized (ue.j.class) {
            HashMap map2 = ue.j.f16770c;
            if (!map2.containsKey(str2)) {
                map2.put(str2, new ue.j(context, str2));
            }
            jVar = (ue.j) map2.get(str2);
        }
        return ue.e.c(scheduledExecutorService, jVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [te.g] */
    public final e c() {
        e eVarA;
        synchronized (this) {
            ue.e eVarB = b("fetch");
            ue.e eVarB2 = b("activate");
            ue.e eVarB3 = b("defaults");
            com.google.firebase.remoteconfig.internal.b bVar = new com.google.firebase.remoteconfig.internal.b(this.f16327b.getSharedPreferences(String.format("%s_%s_%s_%s", "frc", this.f16332h, "firebase", "settings"), 0));
            ue.h hVar = new ue.h(this.f16328c, eVarB2, eVarB3);
            fd.e eVar = this.d;
            me.b<jd.a> bVar2 = this.f16331g;
            eVar.a();
            final t2.f fVar = eVar.f11352b.equals("[DEFAULT]") ? new t2.f(bVar2) : null;
            if (fVar != null) {
                hVar.a(new qb.b() { // from class: te.g
                    @Override // qb.b
                    public final void a(String str, ue.f fVar2) {
                        JSONObject jSONObjectOptJSONObject;
                        t2.f fVar3 = fVar;
                        jd.a aVar = (jd.a) ((me.b) fVar3.f16171b).get();
                        if (aVar == null) {
                            return;
                        }
                        JSONObject jSONObject = fVar2.f16757e;
                        if (jSONObject.length() < 1) {
                            return;
                        }
                        JSONObject jSONObject2 = fVar2.f16755b;
                        if (jSONObject2.length() >= 1 && (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) != null) {
                            String strOptString = jSONObjectOptJSONObject.optString("choiceId");
                            if (strOptString.isEmpty()) {
                                return;
                            }
                            synchronized (((Map) fVar3.f16172c)) {
                                if (!strOptString.equals(((Map) fVar3.f16172c).get(str))) {
                                    ((Map) fVar3.f16172c).put(str, strOptString);
                                    Bundle bundle = new Bundle();
                                    bundle.putString("arm_key", str);
                                    bundle.putString("arm_value", jSONObject2.optString(str));
                                    bundle.putString("personalization_id", jSONObjectOptJSONObject.optString("personalizationId"));
                                    bundle.putInt("arm_index", jSONObjectOptJSONObject.optInt("armIndex", -1));
                                    bundle.putString("group", jSONObjectOptJSONObject.optString("group"));
                                    aVar.c(bundle, "fp", "personalization_assignment");
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putString("_fpid", strOptString);
                                    aVar.c(bundle2, "fp", "_fpc");
                                }
                            }
                        }
                    }
                });
            }
            eVarA = a(this.d, this.f16329e, this.f16330f, this.f16328c, eVarB, eVarB2, eVarB3, d(eVarB, bVar), hVar, bVar);
        }
        return eVarA;
    }

    public final synchronized ConfigFetchHandler d(ue.e eVar, com.google.firebase.remoteconfig.internal.b bVar) {
        ne.d dVar;
        me.b jVar;
        ScheduledExecutorService scheduledExecutorService;
        Random random;
        String str;
        fd.e eVar2;
        dVar = this.f16329e;
        fd.e eVar3 = this.d;
        eVar3.a();
        jVar = eVar3.f11352b.equals("[DEFAULT]") ? this.f16331g : new rd.j(1);
        scheduledExecutorService = this.f16328c;
        random = f16324j;
        fd.e eVar4 = this.d;
        eVar4.a();
        str = eVar4.f11353c.f11362a;
        eVar2 = this.d;
        eVar2.a();
        return new ConfigFetchHandler(dVar, jVar, scheduledExecutorService, random, eVar, new ConfigFetchHttpClient(this.f16327b, eVar2.f11353c.f11363b, str, bVar.f8560a.getLong("fetch_timeout_in_seconds", 60L), bVar.f8560a.getLong("fetch_timeout_in_seconds", 60L)), bVar, this.f16333i);
    }

    public final synchronized ue.i e(fd.e eVar, ne.d dVar, ConfigFetchHandler configFetchHandler, ue.e eVar2, Context context, com.google.firebase.remoteconfig.internal.b bVar) {
        return new ue.i(eVar, dVar, configFetchHandler, eVar2, context, bVar, this.f16328c);
    }
}
