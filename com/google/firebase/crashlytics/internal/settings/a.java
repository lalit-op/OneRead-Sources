package com.google.firebase.crashlytics.internal.settings;

import alldocumentreader.office.viewer.filereader.viewer.pdf.g0;
import android.content.Context;
import android.util.Log;
import de.b;
import de.e;
import de.f;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.u;
import l8.c;
import org.json.JSONObject;
import wd.a0;
import wd.j0;
import zb.h;
import zb.j;
import zb.x;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f8435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f8436c;
    public final u d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c2.a f8437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t2.c f8438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a0 f8439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicReference<b> f8440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicReference<h<b>> f8441i;

    public a(Context context, f fVar, u uVar, c cVar, c2.a aVar, t2.c cVar2, a0 a0Var) {
        AtomicReference<b> atomicReference = new AtomicReference<>();
        this.f8440h = atomicReference;
        this.f8441i = new AtomicReference<>(new h());
        this.f8434a = context;
        this.f8435b = fVar;
        this.d = uVar;
        this.f8436c = cVar;
        this.f8437e = aVar;
        this.f8438f = cVar2;
        this.f8439g = a0Var;
        atomicReference.set(de.a.b(uVar));
    }

    public static void d(JSONObject jSONObject, String str) {
        StringBuilder sbH = a.a.h(str);
        sbH.append(jSONObject.toString());
        String string = sbH.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", string, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0052 A[Catch: Exception -> 0x0057, TRY_LEAVE, TryCatch #1 {Exception -> 0x0057, blocks: (B:21:0x004a, B:23:0x0052), top: B:38:0x004a }] */
    public final b a(SettingsCacheBehavior settingsCacheBehavior) throws Throwable {
        b bVar = null;
        try {
            if (!SettingsCacheBehavior.SKIP_CACHE_LOOKUP.equals(settingsCacheBehavior)) {
                JSONObject jSONObjectM = this.f8437e.m();
                if (jSONObjectM != null) {
                    b bVarA = this.f8436c.a(jSONObjectM);
                    if (bVarA != null) {
                        d(jSONObjectM, "Loaded cached settings: ");
                        this.d.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION.equals(settingsCacheBehavior)) {
                            try {
                                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                    Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                                }
                                bVar = bVarA;
                            } catch (Exception e4) {
                                e = e4;
                                bVar = bVarA;
                                Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            }
                        } else {
                            if (!(bVarA.f10395c < jCurrentTimeMillis)) {
                                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                    Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                                }
                                bVar = bVarA;
                            } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                            }
                        }
                    } else {
                        Log.e("FirebaseCrashlytics", "Failed to parse cached settings data.", null);
                    }
                } else if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "No cached settings data found.", null);
                }
            }
        } catch (Exception e10) {
            e = e10;
        }
        return bVar;
    }

    public final b b() {
        return this.f8440h.get();
    }

    public final x c(ExecutorService executorService) throws Throwable {
        x xVar;
        Object objP;
        b bVarA;
        SettingsCacheBehavior settingsCacheBehavior = SettingsCacheBehavior.USE_CACHE;
        boolean z10 = !this.f8434a.getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(this.f8435b.f10407f);
        AtomicReference<h<b>> atomicReference = this.f8441i;
        AtomicReference<b> atomicReference2 = this.f8440h;
        if (z10 || (bVarA = a(settingsCacheBehavior)) == null) {
            b bVarA2 = a(SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION);
            if (bVarA2 != null) {
                atomicReference2.set(bVarA2);
                atomicReference.get().d(bVarA2);
            }
            a0 a0Var = this.f8439g;
            x xVar2 = a0Var.f18543h.f19910a;
            synchronized (a0Var.f18539c) {
                xVar = a0Var.d.f19910a;
            }
            ExecutorService executorService2 = j0.f18581a;
            h hVar = new h();
            g0 g0Var = new g0(hVar, 8);
            xVar2.h(executorService, g0Var);
            xVar.h(executorService, g0Var);
            objP = hVar.f19910a.p(executorService, new de.c(this));
        } else {
            atomicReference2.set(bVarA);
            atomicReference.get().d(bVarA);
            objP = j.e(null);
        }
        return (x) objP;
    }
}
