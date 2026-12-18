package com.google.firebase.installations;

import android.annotation.SuppressLint;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.l;
import com.google.firebase.concurrent.SequentialExecutor;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.remote.InstallationResponse;
import com.google.firebase.installations.remote.TokenResult;
import com.google.firebase.installations.remote.c;
import fd.e;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import me.b;
import ne.d;
import ne.f;
import ne.h;
import ne.i;
import ne.j;
import org.json.JSONException;
import org.json.JSONObject;
import qd.o;
import zb.x;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object f8481m = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f8482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f8483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PersistedInstallation f8484c;
    public final j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o<pe.a> f8485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f8486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f8487g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ExecutorService f8488h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f8489i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f8490j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashSet f8491k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f8492l;

    /* JADX INFO: renamed from: com.google.firebase.installations.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0089a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f8494b;

        static {
            int[] iArr = new int[TokenResult.ResponseCode.values().length];
            f8494b = iArr;
            try {
                iArr[TokenResult.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8494b[TokenResult.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8494b[TokenResult.ResponseCode.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[InstallationResponse.ResponseCode.values().length];
            f8493a = iArr2;
            try {
                iArr2[InstallationResponse.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8493a[InstallationResponse.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        new AtomicInteger(1);
    }

    @SuppressLint({"ThreadPoolCreation"})
    public a() {
        throw null;
    }

    @SuppressLint({"ThreadPoolCreation"})
    public a(e eVar, b bVar, ExecutorService executorService, SequentialExecutor sequentialExecutor) {
        eVar.a();
        c cVar = new c(eVar.f11351a, bVar);
        PersistedInstallation persistedInstallation = new PersistedInstallation(eVar);
        if (rb.a.A == null) {
            rb.a.A = new rb.a();
        }
        rb.a aVar = rb.a.A;
        if (j.d == null) {
            j.d = new j(aVar);
        }
        j jVar = j.d;
        o<pe.a> oVar = new o<>(new qd.e(eVar, 1));
        h hVar = new h();
        this.f8487g = new Object();
        this.f8491k = new HashSet();
        this.f8492l = new ArrayList();
        this.f8482a = eVar;
        this.f8483b = cVar;
        this.f8484c = persistedInstallation;
        this.d = jVar;
        this.f8485e = oVar;
        this.f8486f = hVar;
        this.f8488h = executorService;
        this.f8489i = sequentialExecutor;
    }

    public static a e() {
        e eVarB = e.b();
        eVarB.a();
        return (a) eVarB.d.a(d.class);
    }

    @Override // ne.d
    public final x a() {
        g();
        zb.h hVar = new zb.h();
        b(new ne.e(this.d, hVar));
        this.f8488h.execute(new Runnable() { // from class: ne.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ boolean f14881b = false;

            @Override // java.lang.Runnable
            public final void run() {
                this.f14880a.c(this.f14881b);
            }
        });
        return hVar.f19910a;
    }

    public final void b(i iVar) {
        synchronized (this.f8487g) {
            this.f8492l.add(iVar);
        }
    }

    public final void c(final boolean z10) {
        com.google.firebase.installations.local.a aVarC;
        synchronized (f8481m) {
            e eVar = this.f8482a;
            eVar.a();
            t1.b bVarA = t1.b.a(eVar.f11351a);
            try {
                aVarC = this.f8484c.c();
                PersistedInstallation.RegistrationStatus registrationStatus = PersistedInstallation.RegistrationStatus.NOT_GENERATED;
                PersistedInstallation.RegistrationStatus registrationStatus2 = aVarC.f8499c;
                if (registrationStatus2 == registrationStatus || registrationStatus2 == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION) {
                    String strH = h(aVarC);
                    PersistedInstallation persistedInstallation = this.f8484c;
                    com.google.firebase.installations.local.a.C0090a c0090a = new com.google.firebase.installations.local.a.C0090a(aVarC);
                    c0090a.f8504a = strH;
                    c0090a.b(PersistedInstallation.RegistrationStatus.UNREGISTERED);
                    aVarC = c0090a.a();
                    persistedInstallation.b(aVarC);
                }
                if (bVarA != null) {
                    bVarA.e();
                }
            } catch (Throwable th2) {
                if (bVarA != null) {
                    bVarA.e();
                }
                throw th2;
            }
        }
        if (z10) {
            com.google.firebase.installations.local.a.C0090a c0090a2 = new com.google.firebase.installations.local.a.C0090a(aVarC);
            c0090a2.f8506c = null;
            aVarC = c0090a2.a();
        }
        k(aVarC);
        this.f8489i.execute(new Runnable() { // from class: ne.b
            @Override // java.lang.Runnable
            public final void run() {
                com.google.firebase.installations.local.a aVarC2;
                com.google.firebase.installations.local.a aVarI;
                com.google.firebase.installations.a aVar = this.f14878a;
                boolean z11 = z10;
                aVar.getClass();
                synchronized (com.google.firebase.installations.a.f8481m) {
                    fd.e eVar2 = aVar.f8482a;
                    eVar2.a();
                    t1.b bVarA2 = t1.b.a(eVar2.f11351a);
                    try {
                        aVarC2 = aVar.f8484c.c();
                        if (bVarA2 != null) {
                            bVarA2.e();
                        }
                    } catch (Throwable th3) {
                        if (bVarA2 != null) {
                            bVarA2.e();
                        }
                        throw th3;
                    }
                }
                try {
                    PersistedInstallation.RegistrationStatus registrationStatusF = aVarC2.f();
                    PersistedInstallation.RegistrationStatus registrationStatus3 = PersistedInstallation.RegistrationStatus.REGISTER_ERROR;
                    boolean z12 = true;
                    if (registrationStatusF == registrationStatus3) {
                        aVarI = aVar.i(aVarC2);
                    } else {
                        if (aVarC2.f() == PersistedInstallation.RegistrationStatus.UNREGISTERED) {
                            aVarI = aVar.i(aVarC2);
                        } else {
                            if (!z11 && !aVar.d.a(aVarC2)) {
                                return;
                            }
                            aVarI = aVar.d(aVarC2);
                        }
                    }
                    aVar.f(aVarI);
                    aVar.m(aVarC2, aVarI);
                    if (aVarI.f() == PersistedInstallation.RegistrationStatus.REGISTERED) {
                        aVar.l(aVarI.f8498b);
                    }
                    if (aVarI.f() == registrationStatus3) {
                        e = new FirebaseInstallationsException(FirebaseInstallationsException.Status.BAD_CONFIG);
                    } else {
                        PersistedInstallation.RegistrationStatus registrationStatus4 = PersistedInstallation.RegistrationStatus.NOT_GENERATED;
                        PersistedInstallation.RegistrationStatus registrationStatus5 = aVarI.f8499c;
                        if (registrationStatus5 != registrationStatus4 && registrationStatus5 != PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION) {
                            z12 = false;
                        }
                        if (!z12) {
                            aVar.k(aVarI);
                            return;
                        }
                        e = new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request.");
                    }
                } catch (FirebaseInstallationsException e4) {
                    e = e4;
                }
                aVar.j(e);
            }
        });
    }

    public final com.google.firebase.installations.local.a d(com.google.firebase.installations.local.a aVar) throws FirebaseInstallationsException {
        HttpURLConnection httpURLConnectionC;
        com.google.firebase.installations.remote.b bVarF;
        com.google.firebase.installations.remote.b.a aVar2;
        TokenResult.ResponseCode responseCode;
        e eVar = this.f8482a;
        eVar.a();
        String str = eVar.f11353c.f11362a;
        eVar.a();
        String str2 = eVar.f11353c.f11367g;
        String str3 = aVar.f8500e;
        c cVar = this.f8483b;
        qe.a aVar3 = cVar.f8525c;
        if (!aVar3.b()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        URL urlA = c.a(String.format("projects/%s/installations/%s/authTokens:generate", str2, aVar.f8498b));
        int i10 = 0;
        while (true) {
            if (i10 > 1) {
                throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
            }
            TrafficStats.setThreadStatsTag(32771);
            httpURLConnectionC = cVar.c(urlA, str);
            try {
                httpURLConnectionC.setRequestMethod("POST");
                httpURLConnectionC.addRequestProperty("Authorization", "FIS_v2 " + str3);
                httpURLConnectionC.setDoOutput(true);
                c.h(httpURLConnectionC);
                int responseCode2 = httpURLConnectionC.getResponseCode();
                aVar3.d(responseCode2);
                if (!(responseCode2 >= 200 && responseCode2 < 300)) {
                    c.b(httpURLConnectionC, null, str, str2);
                    if (responseCode2 == 401 || responseCode2 == 404) {
                        aVar2 = new com.google.firebase.installations.remote.b.a();
                        aVar2.f8520a = 0L;
                        responseCode = TokenResult.ResponseCode.AUTH_ERROR;
                    } else {
                        if (responseCode2 == 429) {
                            throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.Status.TOO_MANY_REQUESTS);
                        }
                        if (responseCode2 < 500 || responseCode2 >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            aVar2 = new com.google.firebase.installations.remote.b.a();
                            aVar2.f8520a = 0L;
                            responseCode = TokenResult.ResponseCode.BAD_CONFIG;
                        } else {
                            httpURLConnectionC.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            i10++;
                        }
                    }
                    aVar2.f8521b = responseCode;
                    bVarF = aVar2.a();
                    break;
                }
                bVarF = c.f(httpURLConnectionC);
                break;
            } catch (IOException | AssertionError unused) {
            } catch (Throwable th2) {
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th2;
            }
        }
        httpURLConnectionC.disconnect();
        TrafficStats.clearThreadStatsTag();
        int i11 = C0089a.f8494b[bVarF.f8519c.ordinal()];
        if (i11 == 1) {
            j jVar = this.d;
            jVar.getClass();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            jVar.f14889a.getClass();
            long seconds = timeUnit.toSeconds(System.currentTimeMillis());
            com.google.firebase.installations.local.a.C0090a c0090a = new com.google.firebase.installations.local.a.C0090a(aVar);
            c0090a.f8506c = bVarF.f8517a;
            c0090a.f8507e = Long.valueOf(bVarF.f8518b);
            c0090a.f8508f = Long.valueOf(seconds);
            return c0090a.a();
        }
        if (i11 == 2) {
            com.google.firebase.installations.local.a.C0090a c0090aH = aVar.h();
            c0090aH.f8509g = "BAD CONFIG";
            c0090aH.b(PersistedInstallation.RegistrationStatus.REGISTER_ERROR);
            return c0090aH.a();
        }
        if (i11 != 3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        l(null);
        com.google.firebase.installations.local.a.C0090a c0090a2 = new com.google.firebase.installations.local.a.C0090a(aVar);
        c0090a2.b(PersistedInstallation.RegistrationStatus.NOT_GENERATED);
        return c0090a2.a();
    }

    public final void f(com.google.firebase.installations.local.a aVar) {
        synchronized (f8481m) {
            e eVar = this.f8482a;
            eVar.a();
            t1.b bVarA = t1.b.a(eVar.f11351a);
            try {
                this.f8484c.b(aVar);
                if (bVarA != null) {
                    bVarA.e();
                }
            } catch (Throwable th2) {
                if (bVarA != null) {
                    bVarA.e();
                }
                throw th2;
            }
        }
    }

    public final void g() {
        e eVar = this.f8482a;
        eVar.a();
        l.f("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", eVar.f11353c.f11363b);
        eVar.a();
        l.f("Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", eVar.f11353c.f11367g);
        eVar.a();
        l.f("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", eVar.f11353c.f11362a);
        eVar.a();
        String str = eVar.f11353c.f11363b;
        Pattern pattern = j.f14888c;
        l.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        eVar.a();
        l.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", j.f14888c.matcher(eVar.f11353c.f11362a).matches());
    }

    @Override // ne.d
    public final x getId() {
        String str;
        g();
        synchronized (this) {
            str = this.f8490j;
        }
        if (str != null) {
            return zb.j.e(str);
        }
        zb.h hVar = new zb.h();
        b(new f(hVar));
        x xVar = hVar.f19910a;
        this.f8488h.execute(new a.c(this, 16));
        return xVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0033  */
    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x0045 A[Catch: all -> 0x005a, TryCatch #0 {, blocks: (B:15:0x003e, B:19:0x0049, B:18:0x0045), top: B:27:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    public final String h(com.google.firebase.installations.local.a aVar) {
        boolean z10;
        pe.a aVar2;
        String strA;
        e eVar = this.f8482a;
        eVar.a();
        if (eVar.f11352b.equals("CHIME_ANDROID_SDK")) {
            if (aVar.f8499c == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                aVar2 = this.f8485e.get();
                synchronized (aVar2.f15361a) {
                    strA = aVar2.a();
                    if (strA != null) {
                        strA = aVar2.b();
                    }
                    if (TextUtils.isEmpty(strA)) {
                        return strA;
                    }
                    this.f8486f.getClass();
                    return h.a();
                }
            }
        } else {
            e eVar2 = this.f8482a;
            eVar2.a();
            if ("[DEFAULT]".equals(eVar2.f11352b)) {
                if (aVar.f8499c == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    aVar2 = this.f8485e.get();
                    synchronized (aVar2.f15361a) {
                        strA = aVar2.a();
                        if (strA != null) {
                            strA = aVar2.b();
                        }
                    }
                    if (TextUtils.isEmpty(strA)) {
                        return strA;
                    }
                    this.f8486f.getClass();
                    return h.a();
                }
            }
        }
        this.f8486f.getClass();
        return h.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v3 */
    public final com.google.firebase.installations.local.a i(com.google.firebase.installations.local.a aVar) throws FirebaseInstallationsException {
        com.google.firebase.installations.remote.a aVarE;
        String str = aVar.f8498b;
        String string = null;
        if (str != null && str.length() == 11) {
            pe.a aVar2 = this.f8485e.get();
            synchronized (aVar2.f15361a) {
                String[] strArr = pe.a.f15360c;
                for (int i10 = 0; i10 < 4; i10++) {
                    String str2 = strArr[i10];
                    String string2 = aVar2.f15361a.getString("|T|" + aVar2.f15362b + "|" + str2, null);
                    if (string2 != null && !string2.isEmpty()) {
                        if (!string2.startsWith("{")) {
                            string = string2;
                            break;
                        }
                        try {
                            string = new JSONObject(string2).getString("token");
                            break;
                        } catch (JSONException unused) {
                            break;
                        }
                    }
                }
            }
        }
        c cVar = this.f8483b;
        e eVar = this.f8482a;
        eVar.a();
        String str3 = eVar.f11353c.f11362a;
        String str4 = aVar.f8498b;
        e eVar2 = this.f8482a;
        eVar2.a();
        String str5 = eVar2.f11353c.f11367g;
        e eVar3 = this.f8482a;
        eVar3.a();
        String str6 = eVar3.f11353c.f11363b;
        qe.a aVar3 = cVar.f8525c;
        if (!aVar3.b()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        ?? r10 = 1;
        URL urlA = c.a(String.format("projects/%s/installations", str5));
        int i11 = 0;
        while (true) {
            if (i11 > r10) {
                throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
            }
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionC = cVar.c(urlA, str3);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.setDoOutput(r10);
                    if (string != null) {
                        httpURLConnectionC.addRequestProperty("x-goog-fis-android-iid-migration-auth", string);
                    }
                    c.g(httpURLConnectionC, str4, str6);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    aVar3.d(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        aVarE = c.e(httpURLConnectionC);
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        break;
                    }
                    c.b(httpURLConnectionC, str6, str3, str5);
                    if (responseCode == 429) {
                        throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.Status.TOO_MANY_REQUESTS);
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        com.google.firebase.installations.remote.a aVar4 = new com.google.firebase.installations.remote.a(null, null, null, null, InstallationResponse.ResponseCode.BAD_CONFIG);
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        aVarE = aVar4;
                        break;
                    }
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i11++;
                    r10 = 1;
                } catch (IOException | AssertionError unused2) {
                }
            } catch (Throwable th2) {
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th2;
            }
        }
        int i12 = C0089a.f8493a[aVarE.f8516e.ordinal()];
        if (i12 != r10) {
            if (i12 != 2) {
                throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
            }
            com.google.firebase.installations.local.a.C0090a c0090aH = aVar.h();
            c0090aH.f8509g = "BAD CONFIG";
            c0090aH.b(PersistedInstallation.RegistrationStatus.REGISTER_ERROR);
            return c0090aH.a();
        }
        String str7 = aVarE.f8514b;
        String str8 = aVarE.f8515c;
        j jVar = this.d;
        jVar.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        jVar.f14889a.getClass();
        long seconds = timeUnit.toSeconds(System.currentTimeMillis());
        String strB = aVarE.d.b();
        long jC = aVarE.d.c();
        com.google.firebase.installations.local.a.C0090a c0090a = new com.google.firebase.installations.local.a.C0090a(aVar);
        c0090a.f8504a = str7;
        c0090a.b(PersistedInstallation.RegistrationStatus.REGISTERED);
        c0090a.f8506c = strB;
        c0090a.d = str8;
        c0090a.f8507e = Long.valueOf(jC);
        c0090a.f8508f = Long.valueOf(seconds);
        return c0090a.a();
    }

    public final void j(Exception exc) {
        synchronized (this.f8487g) {
            Iterator it = this.f8492l.iterator();
            while (it.hasNext()) {
                if (((i) it.next()).b(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void k(com.google.firebase.installations.local.a aVar) {
        synchronized (this.f8487g) {
            Iterator it = this.f8492l.iterator();
            while (it.hasNext()) {
                if (((i) it.next()).a(aVar)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void l(String str) {
        this.f8490j = str;
    }

    public final synchronized void m(com.google.firebase.installations.local.a aVar, com.google.firebase.installations.local.a aVar2) {
        if (this.f8491k.size() != 0 && !TextUtils.equals(aVar.f8498b, aVar2.f8498b)) {
            Iterator it = this.f8491k.iterator();
            while (it.hasNext()) {
                ((oe.a) it.next()).a();
            }
        }
    }
}
