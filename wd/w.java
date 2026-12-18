package wd;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.File;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f18611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0 f18612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.appcompat.widget.r f18613c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h2.c f18614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h2.c f18615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f18616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.firebase.crashlytics.internal.common.b f18617h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f0 f18618i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final be.d f18619j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final vd.b f18620k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ud.a f18621l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ExecutorService f18622m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final g f18623n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final td.a f18624o;

    public class a implements Callable<Boolean> {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        public final Boolean call() {
            try {
                h2.c cVar = w.this.f18614e;
                be.d dVar = (be.d) cVar.f11748b;
                String str = (String) cVar.f11747a;
                dVar.getClass();
                boolean zDelete = new File(dVar.f4785b, str).delete();
                if (!zDelete) {
                    Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
                }
                return Boolean.valueOf(zDelete);
            } catch (Exception e4) {
                Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e4);
                return Boolean.FALSE;
            }
        }
    }

    public w(fd.e eVar, f0 f0Var, td.b bVar, a0 a0Var, alldocumentreader.office.viewer.filereader.viewer.pdf.h hVar, s6.b bVar2, be.d dVar, ExecutorService executorService) {
        this.f18612b = a0Var;
        eVar.a();
        this.f18611a = eVar.f11351a;
        this.f18618i = f0Var;
        this.f18624o = bVar;
        this.f18620k = hVar;
        this.f18621l = bVar2;
        this.f18622m = executorService;
        this.f18619j = dVar;
        this.f18623n = new g(executorService);
        this.d = System.currentTimeMillis();
        this.f18613c = new androidx.appcompat.widget.r(5);
    }

    public static zb.g a(final w wVar, de.e eVar) {
        zb.g gVarD;
        if (!Boolean.TRUE.equals(wVar.f18623n.d.get())) {
            throw new IllegalStateException("Not running on background worker thread as intended.");
        }
        wVar.f18614e.d();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                wVar.f18620k.g(new vd.a() { // from class: wd.t
                    @Override // vd.a
                    public final void a(String str) {
                        w wVar2 = this.f18606a;
                        wVar2.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis() - wVar2.d;
                        com.google.firebase.crashlytics.internal.common.b bVar = wVar2.f18617h;
                        bVar.getClass();
                        bVar.f8416e.a(new p(bVar, jCurrentTimeMillis, str));
                    }
                });
                com.google.firebase.crashlytics.internal.settings.a aVar = (com.google.firebase.crashlytics.internal.settings.a) eVar;
                if (aVar.b().f10394b.f10398a) {
                    if (!wVar.f18617h.e(aVar)) {
                        Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                    }
                    gVarD = wVar.f18617h.g(aVar.f8441i.get().f19910a);
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Collection of crash reports disabled in Crashlytics settings.", null);
                    }
                    gVarD = zb.j.d(new RuntimeException("Collection of crash reports disabled in Crashlytics settings."));
                }
            } catch (Exception e4) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e4);
                gVarD = zb.j.d(e4);
            }
            return gVarD;
        } finally {
            wVar.b();
        }
    }

    public final void b() {
        this.f18623n.a(new a());
    }

    public final void c(Boolean bool) {
        Boolean boolA;
        a0 a0Var = this.f18612b;
        synchronized (a0Var) {
            if (bool != null) {
                try {
                    a0Var.f18541f = false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (bool != null) {
                boolA = bool;
            } else {
                fd.e eVar = a0Var.f18538b;
                eVar.a();
                boolA = a0Var.a(eVar.f11351a);
            }
            a0Var.f18542g = boolA;
            SharedPreferences.Editor editorEdit = a0Var.f18537a.edit();
            if (bool != null) {
                editorEdit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
            } else {
                editorEdit.remove("firebase_crashlytics_collection_enabled");
            }
            editorEdit.apply();
            synchronized (a0Var.f18539c) {
                if (a0Var.b()) {
                    if (!a0Var.f18540e) {
                        a0Var.d.d(null);
                        a0Var.f18540e = true;
                    }
                } else if (a0Var.f18540e) {
                    a0Var.d = new zb.h<>();
                    a0Var.f18540e = false;
                }
            }
        }
    }

    public final void d(String str, String str2) {
        com.google.firebase.crashlytics.internal.common.b bVar = this.f18617h;
        bVar.getClass();
        try {
            bVar.d.a(str, str2);
        } catch (IllegalArgumentException e4) {
            Context context = bVar.f8413a;
            if (context != null) {
                if ((context.getApplicationInfo().flags & 2) != 0) {
                    throw e4;
                }
            }
            Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
        }
    }
}
