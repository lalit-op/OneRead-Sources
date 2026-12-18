package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.b;
import fd.e;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.concurrent.Callable;
import sd.c;
import wd.h;
import wd.p;
import wd.q;
import wd.w;
import zb.g;
import zb.j;
import zb.x;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseCrashlytics {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f8404a;

    public FirebaseCrashlytics(w wVar) {
        this.f8404a = wVar;
    }

    public static FirebaseCrashlytics getInstance() {
        e eVarB = e.b();
        eVarB.a();
        FirebaseCrashlytics firebaseCrashlytics = (FirebaseCrashlytics) eVarB.d.a(FirebaseCrashlytics.class);
        if (firebaseCrashlytics != null) {
            return firebaseCrashlytics;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    public g<Boolean> checkForUnsentReports() {
        b bVar = this.f8404a.f18617h;
        if (bVar.f8428q.compareAndSet(false, true)) {
            return bVar.f8425n.f19910a;
        }
        Log.w("FirebaseCrashlytics", "checkForUnsentReports should only be called once per execution.", null);
        return j.e(Boolean.FALSE);
    }

    public void deleteUnsentReports() {
        b bVar = this.f8404a.f18617h;
        bVar.f8426o.d(Boolean.FALSE);
        x xVar = bVar.f8427p.f19910a;
    }

    public boolean didCrashOnPreviousExecution() {
        return this.f8404a.f18616g;
    }

    public void log(String str) {
        w wVar = this.f8404a;
        wVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - wVar.d;
        b bVar = wVar.f18617h;
        bVar.getClass();
        bVar.f8416e.a(new p(bVar, jCurrentTimeMillis, str));
    }

    public void recordException(Throwable th2) {
        if (th2 == null) {
            Log.w("FirebaseCrashlytics", "A null value was passed to recordException. Ignoring.", null);
            return;
        }
        b bVar = this.f8404a.f18617h;
        Thread threadCurrentThread = Thread.currentThread();
        bVar.getClass();
        q qVar = new q(bVar, System.currentTimeMillis(), th2, threadCurrentThread);
        wd.g gVar = bVar.f8416e;
        gVar.getClass();
        gVar.a(new h(qVar));
    }

    public void sendUnsentReports() {
        b bVar = this.f8404a.f18617h;
        bVar.f8426o.d(Boolean.TRUE);
        x xVar = bVar.f8427p.f19910a;
    }

    public void setCrashlyticsCollectionEnabled(Boolean bool) {
        this.f8404a.c(bool);
    }

    public void setCrashlyticsCollectionEnabled(boolean z10) {
        this.f8404a.c(Boolean.valueOf(z10));
    }

    public void setCustomKey(String str, double d) {
        this.f8404a.d(str, Double.toString(d));
    }

    public void setCustomKey(String str, float f10) {
        this.f8404a.d(str, Float.toString(f10));
    }

    public void setCustomKey(String str, int i10) {
        this.f8404a.d(str, Integer.toString(i10));
    }

    public void setCustomKey(String str, long j10) {
        this.f8404a.d(str, Long.toString(j10));
    }

    public void setCustomKey(String str, String str2) {
        this.f8404a.d(str, str2);
    }

    public void setCustomKey(String str, boolean z10) {
        this.f8404a.d(str, Boolean.toString(z10));
    }

    public void setCustomKeys(c cVar) {
        throw null;
    }

    public void setUserId(String str) {
        boolean zEquals;
        final xd.j jVar = this.f8404a.f18617h.d;
        jVar.getClass();
        String strB = xd.b.b(1024, str);
        synchronized (jVar.f18805f) {
            String reference = jVar.f18805f.getReference();
            if (strB == null) {
                zEquals = reference == null;
            } else {
                zEquals = strB.equals(reference);
            }
            if (zEquals) {
                return;
            }
            jVar.f18805f.set(strB, true);
            jVar.f18802b.a(new Callable() { // from class: xd.h
                @Override // java.util.concurrent.Callable
                public final Object call() throws Throwable {
                    BufferedWriter bufferedWriter;
                    boolean z10;
                    String reference2;
                    BufferedWriter bufferedWriter2;
                    j jVar2 = jVar;
                    synchronized (jVar2.f18805f) {
                        bufferedWriter = null;
                        z10 = false;
                        if (jVar2.f18805f.isMarked()) {
                            reference2 = jVar2.f18805f.getReference();
                            jVar2.f18805f.set(reference2, false);
                            z10 = true;
                        } else {
                            reference2 = null;
                        }
                    }
                    if (z10) {
                        File fileC = jVar2.f18801a.f18780a.c(jVar2.f18803c, "user-data");
                        try {
                            String string = new d(reference2).toString();
                            bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileC), e.f18779b));
                            try {
                                bufferedWriter2.write(string);
                                bufferedWriter2.flush();
                            } catch (Exception e4) {
                                e = e4;
                                try {
                                    Log.w("FirebaseCrashlytics", "Error serializing user metadata.", e);
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedWriter = bufferedWriter2;
                                    bufferedWriter2 = bufferedWriter;
                                    CommonUtils.a(bufferedWriter2, "Failed to close user metadata file.");
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                CommonUtils.a(bufferedWriter2, "Failed to close user metadata file.");
                                throw th;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            bufferedWriter2 = null;
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedWriter2 = bufferedWriter;
                            CommonUtils.a(bufferedWriter2, "Failed to close user metadata file.");
                            throw th;
                        }
                        CommonUtils.a(bufferedWriter2, "Failed to close user metadata file.");
                    }
                    return null;
                }
            });
        }
    }
}
