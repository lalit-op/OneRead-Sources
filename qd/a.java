package qd;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.DeliveryMechanism;
import com.google.firebase.crashlytics.ndk.CrashlyticsNdkRegistrar;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlinx.coroutines.u;
import wd.a0;
import wd.d0;
import wd.f0;
import wd.i0;
import wd.j0;
import wd.v;
import wd.w;
import wd.x;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15590b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f15589a = i10;
        this.f15590b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0456  */
    /* JADX WARN: Code duplicated, block: B:105:0x0459  */
    /* JADX WARN: Code duplicated, block: B:109:0x0464 A[Catch: Exception -> 0x0497, TryCatch #6 {Exception -> 0x0497, blocks: (B:107:0x045e, B:109:0x0464, B:110:0x0468, B:112:0x047a, B:113:0x0480, B:121:0x0493), top: B:152:0x045e }] */
    /* JADX WARN: Code duplicated, block: B:112:0x047a A[Catch: Exception -> 0x0497, TRY_LEAVE, TryCatch #6 {Exception -> 0x0497, blocks: (B:107:0x045e, B:109:0x0464, B:110:0x0468, B:112:0x047a, B:113:0x0480, B:121:0x0493), top: B:152:0x045e }] */
    /* JADX WARN: Code duplicated, block: B:127:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:138:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:69:0x02df  */
    /* JADX WARN: Code duplicated, block: B:81:0x0352  */
    /* JADX WARN: Code duplicated, block: B:92:0x0430 A[Catch: Exception -> 0x04aa, TryCatch #3 {Exception -> 0x04aa, blocks: (B:86:0x03b6, B:88:0x0400, B:90:0x0408, B:92:0x0430, B:97:0x043f, B:99:0x044d), top: B:148:0x03b6 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x043a  */
    /* JADX WARN: Code duplicated, block: B:95:0x043c  */
    @Override // qd.f
    public final Object g(s sVar) {
        w wVar;
        String str;
        Throwable th2;
        boolean z10;
        wd.a aVar;
        boolean z11;
        ExecutorService executorService;
        String str2;
        boolean z12;
        boolean zExists;
        boolean zEquals;
        boolean z13;
        boolean z14;
        String str3;
        NetworkInfo activeNetworkInfo;
        Resources resources;
        int i10 = this.f15589a;
        Object obj = this.f15590b;
        switch (i10) {
            case 0:
                return obj;
            case 1:
                ((CrashlyticsRegistrar) obj).getClass();
                fd.e eVar = (fd.e) sVar.a(fd.e.class);
                me.a aVarG = sVar.g(td.a.class);
                me.a aVarG2 = sVar.g(jd.a.class);
                ne.d dVar = (ne.d) sVar.a(ne.d.class);
                eVar.a();
                Context context = eVar.f11351a;
                String packageName = context.getPackageName();
                Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 18.3.6 for " + packageName, null);
                be.d dVar2 = new be.d(context);
                a0 a0Var = new a0(eVar);
                f0 f0Var = new f0(context, packageName, dVar, a0Var);
                td.b bVar = new td.b(aVarG);
                sd.a aVar2 = new sd.a(aVarG2);
                w wVar2 = wVar;
                w wVar3 = new w(eVar, f0Var, bVar, a0Var, new alldocumentreader.office.viewer.filereader.viewer.pdf.h(aVar2, 5), new s6.b(aVar2, 12), dVar2, d0.a("Crashlytics Exception Handler"));
                eVar.a();
                String str4 = eVar.f11353c.f11363b;
                String strE = CommonUtils.e(context);
                ArrayList<wd.d> arrayList = new ArrayList();
                int iF = CommonUtils.f(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
                int iF2 = CommonUtils.f(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
                int iF3 = CommonUtils.f(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
                if (iF == 0 || iF2 == 0 || iF3 == 0) {
                    wVar = wVar2;
                    String str5 = String.format("Could not find resources: %d %d %d", Integer.valueOf(iF), Integer.valueOf(iF2), Integer.valueOf(iF3));
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        str = str5;
                        th2 = null;
                        Log.d("FirebaseCrashlytics", str, null);
                    } else {
                        th2 = null;
                    }
                } else {
                    String[] stringArray = context.getResources().getStringArray(iF);
                    String[] stringArray2 = context.getResources().getStringArray(iF2);
                    String[] stringArray3 = context.getResources().getStringArray(iF3);
                    if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                        int i11 = 0;
                        while (i11 < stringArray3.length) {
                            arrayList.add(new wd.d(stringArray[i11], stringArray2[i11], stringArray3[i11]));
                            i11++;
                            wVar2 = wVar2;
                        }
                        wVar = wVar2;
                    } else {
                        wVar = wVar2;
                        str = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                            th2 = null;
                            Log.d("FirebaseCrashlytics", str, null);
                        }
                    }
                    th2 = null;
                }
                String strD = a.a.d("Mapping file ID is: ", strE);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", strD, th2);
                }
                for (wd.d dVar3 : arrayList) {
                    String str6 = String.format("Build id for %s on %s: %s", dVar3.f18553a, dVar3.f18554b, dVar3.f18555c);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str6, null);
                    }
                }
                td.c cVar = new td.c(context);
                try {
                    String packageName2 = context.getPackageName();
                    String strD2 = f0Var.d();
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName2, 0);
                    String string = Integer.toString(packageInfo.versionCode);
                    String str7 = packageInfo.versionName;
                    if (str7 == null) {
                        str7 = "0.0";
                    }
                    String str8 = str7;
                    wd.a aVar3 = new wd.a(str4, strE, arrayList, strD2, packageName2, string, str8, cVar);
                    String strD3 = a.a.d("Installer package name is: ", strD2);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", strD3, null);
                    }
                    ExecutorService executorServiceA = d0.a("com.google.firebase.crashlytics.startup");
                    a0.a aVar4 = new a0.a();
                    String strD4 = f0Var.d();
                    u uVar = new u();
                    l8.c cVar2 = new l8.c(uVar);
                    c2.a aVar5 = new c2.a(dVar2);
                    Locale locale = Locale.US;
                    t2.c cVar3 = new t2.c(String.format(locale, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str4), aVar4);
                    String str9 = Build.MANUFACTURER;
                    String str10 = f0.f18565h;
                    String str11 = String.format(locale, "%s/%s", str9.replaceAll(str10, ""), Build.MODEL.replaceAll(str10, ""));
                    String strReplaceAll = Build.VERSION.INCREMENTAL.replaceAll(str10, "");
                    String strReplaceAll2 = Build.VERSION.RELEASE.replaceAll(str10, "");
                    String[] strArr = {CommonUtils.e(context), str4, str8, string};
                    ArrayList arrayList2 = new ArrayList();
                    int i12 = 0;
                    for (int i13 = 4; i12 < i13; i13 = 4) {
                        String str12 = strArr[i12];
                        if (str12 != null) {
                            arrayList2.add(str12.replace("-", "").toLowerCase(Locale.US));
                        }
                        i12++;
                    }
                    Collections.sort(arrayList2);
                    StringBuilder sb2 = new StringBuilder();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        sb2.append((String) it.next());
                    }
                    String string2 = sb2.toString();
                    com.google.firebase.crashlytics.internal.settings.a aVar6 = new com.google.firebase.crashlytics.internal.settings.a(context, new de.f(str4, str11, strReplaceAll, strReplaceAll2, f0Var, string2.length() > 0 ? CommonUtils.k(string2) : null, str8, string, DeliveryMechanism.determineFrom(strD4).getId()), uVar, cVar2, aVar5, cVar3, a0Var);
                    aVar6.c(executorServiceA).h(executorServiceA, new fd.b());
                    w wVar4 = wVar;
                    wd.g gVar = wVar4.f18623n;
                    be.d dVar4 = wVar4.f18619j;
                    Context context2 = wVar4.f18611a;
                    if (context2 == null || (resources = context2.getResources()) == null) {
                        z10 = true;
                    } else {
                        int iF4 = CommonUtils.f(context2, "com.crashlytics.RequireBuildId", "bool");
                        if (iF4 > 0) {
                            z10 = resources.getBoolean(iF4);
                        } else {
                            int iF5 = CommonUtils.f(context2, "com.crashlytics.RequireBuildId", "string");
                            if (iF5 > 0) {
                                z10 = Boolean.parseBoolean(context2.getString(iF5));
                            } else {
                                z10 = true;
                            }
                        }
                    }
                    if (z10) {
                        aVar = aVar3;
                        if (TextUtils.isEmpty(aVar.f18531b)) {
                            Log.e("FirebaseCrashlytics", ".");
                            Log.e("FirebaseCrashlytics", ".     |  | ");
                            Log.e("FirebaseCrashlytics", ".     |  |");
                            Log.e("FirebaseCrashlytics", ".     |  |");
                            Log.e("FirebaseCrashlytics", ".   \\ |  | /");
                            Log.e("FirebaseCrashlytics", ".    \\    /");
                            Log.e("FirebaseCrashlytics", ".     \\  /");
                            Log.e("FirebaseCrashlytics", ".      \\/");
                            Log.e("FirebaseCrashlytics", ".");
                            Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                            Log.e("FirebaseCrashlytics", ".");
                            Log.e("FirebaseCrashlytics", ".      /\\");
                            Log.e("FirebaseCrashlytics", ".     /  \\");
                            Log.e("FirebaseCrashlytics", ".    /    \\");
                            Log.e("FirebaseCrashlytics", ".   / |  | \\");
                            Log.e("FirebaseCrashlytics", ".     |  |");
                            Log.e("FirebaseCrashlytics", ".     |  |");
                            Log.e("FirebaseCrashlytics", ".     |  |");
                            Log.e("FirebaseCrashlytics", ".");
                            z11 = false;
                        }
                        if (z11) {
                            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                        }
                        new wd.f(wVar4.f18618i);
                        String str13 = wd.f.f18563b;
                        try {
                            wVar4.f18615f = new h2.c("crash_marker", dVar4);
                            wVar4.f18614e = new h2.c("initialization_marker", dVar4);
                            xd.j jVar = new xd.j(str13, dVar4, gVar);
                            xd.c cVar4 = new xd.c(dVar4);
                            executorService = executorServiceA;
                            try {
                                try {
                                    wVar4.f18617h = new com.google.firebase.crashlytics.internal.common.b(wVar4.f18611a, wVar4.f18623n, wVar4.f18618i, wVar4.f18612b, wVar4.f18619j, wVar4.f18615f, aVar, jVar, cVar4, i0.b(wVar4.f18611a, wVar4.f18618i, wVar4.f18619j, aVar, cVar4, jVar, new s2.b(new ee.b[]{new a.m()}), aVar6, wVar4.f18613c), wVar4.f18624o, wVar4.f18621l);
                                    h2.c cVar5 = wVar4.f18614e;
                                    be.d dVar5 = (be.d) cVar5.f11748b;
                                    String str14 = (String) cVar5.f11747a;
                                    dVar5.getClass();
                                    zExists = new File(dVar5.f4785b, str14).exists();
                                    try {
                                        zEquals = Boolean.TRUE.equals((Boolean) j0.a(gVar.a(new x(wVar4))));
                                    } catch (Exception unused) {
                                        zEquals = false;
                                    }
                                    wVar4.f18616g = zEquals;
                                    com.google.firebase.crashlytics.internal.common.b bVar2 = wVar4.f18617h;
                                    Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                                    bVar2.getClass();
                                    bVar2.f8416e.a(new wd.r(bVar2, str13));
                                    com.google.firebase.crashlytics.internal.common.c cVar6 = new com.google.firebase.crashlytics.internal.common.c(new com.google.firebase.crashlytics.internal.common.a(bVar2), aVar6, defaultUncaughtExceptionHandler, bVar2.f8421j);
                                    bVar2.f8424m = cVar6;
                                    Thread.setDefaultUncaughtExceptionHandler(cVar6);
                                    if (zExists) {
                                        if (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                        if (z13 || ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting())) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                        if (z14) {
                                            str2 = "FirebaseCrashlytics";
                                            try {
                                                if (Log.isLoggable(str2, 3)) {
                                                    Log.d(str2, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                                                }
                                                Future<?> futureSubmit = wVar4.f18622m.submit(new v(wVar4, aVar6));
                                                if (Log.isLoggable(str2, 3)) {
                                                    Log.d(str2, "Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.", null);
                                                }
                                                try {
                                                    futureSubmit.get(3L, TimeUnit.SECONDS);
                                                } catch (InterruptedException e4) {
                                                    e = e4;
                                                    str3 = "Crashlytics was interrupted during initialization.";
                                                    Log.e(str2, str3, e);
                                                } catch (ExecutionException e10) {
                                                    e = e10;
                                                    str3 = "Crashlytics encountered a problem during initialization.";
                                                    Log.e(str2, str3, e);
                                                } catch (TimeoutException e11) {
                                                    e = e11;
                                                    str3 = "Crashlytics timed out during initialization.";
                                                    Log.e(str2, str3, e);
                                                }
                                            } catch (Exception e12) {
                                                e = e12;
                                                Log.e(str2, "Crashlytics was not started due to an exception during initialization", e);
                                                wVar4.f18617h = null;
                                            }
                                            z12 = false;
                                            break;
                                        }
                                        zb.j.c(new sd.d(z12, wVar4, aVar6), executorService);
                                        return new FirebaseCrashlytics(wVar4);
                                    }
                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                        Log.d("FirebaseCrashlytics", "Successfully configured exception handler.", null);
                                    }
                                    z12 = true;
                                } catch (Exception e13) {
                                    e = e13;
                                    str2 = "FirebaseCrashlytics";
                                }
                            } catch (Exception e14) {
                                e = e14;
                                str2 = "FirebaseCrashlytics";
                                Log.e(str2, "Crashlytics was not started due to an exception during initialization", e);
                                wVar4.f18617h = null;
                                z12 = false;
                                zb.j.c(new sd.d(z12, wVar4, aVar6), executorService);
                                return new FirebaseCrashlytics(wVar4);
                            }
                        } catch (Exception e15) {
                            e = e15;
                            executorService = executorServiceA;
                        }
                        zb.j.c(new sd.d(z12, wVar4, aVar6), executorService);
                        return new FirebaseCrashlytics(wVar4);
                    }
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Configured not to require a build ID.", null);
                    }
                    aVar = aVar3;
                    z11 = true;
                    if (z11) {
                        throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    }
                    new wd.f(wVar4.f18618i);
                    String str15 = wd.f.f18563b;
                    wVar4.f18615f = new h2.c("crash_marker", dVar4);
                    wVar4.f18614e = new h2.c("initialization_marker", dVar4);
                    xd.j jVar2 = new xd.j(str15, dVar4, gVar);
                    xd.c cVar7 = new xd.c(dVar4);
                    executorService = executorServiceA;
                    wVar4.f18617h = new com.google.firebase.crashlytics.internal.common.b(wVar4.f18611a, wVar4.f18623n, wVar4.f18618i, wVar4.f18612b, wVar4.f18619j, wVar4.f18615f, aVar, jVar2, cVar7, i0.b(wVar4.f18611a, wVar4.f18618i, wVar4.f18619j, aVar, cVar7, jVar2, new s2.b(new ee.b[]{new a.m()}), aVar6, wVar4.f18613c), wVar4.f18624o, wVar4.f18621l);
                    h2.c cVar8 = wVar4.f18614e;
                    be.d dVar6 = (be.d) cVar8.f11748b;
                    String str16 = (String) cVar8.f11747a;
                    dVar6.getClass();
                    zExists = new File(dVar6.f4785b, str16).exists();
                    zEquals = Boolean.TRUE.equals((Boolean) j0.a(gVar.a(new x(wVar4))));
                    wVar4.f18616g = zEquals;
                    com.google.firebase.crashlytics.internal.common.b bVar3 = wVar4.f18617h;
                    Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler2 = Thread.getDefaultUncaughtExceptionHandler();
                    bVar3.getClass();
                    bVar3.f8416e.a(new wd.r(bVar3, str15));
                    com.google.firebase.crashlytics.internal.common.c cVar9 = new com.google.firebase.crashlytics.internal.common.c(new com.google.firebase.crashlytics.internal.common.a(bVar3), aVar6, defaultUncaughtExceptionHandler2, bVar3.f8421j);
                    bVar3.f8424m = cVar9;
                    Thread.setDefaultUncaughtExceptionHandler(cVar9);
                    if (zExists) {
                        if (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            z14 = true;
                        } else {
                            z14 = true;
                        }
                        if (z14) {
                            str2 = "FirebaseCrashlytics";
                            if (Log.isLoggable(str2, 3)) {
                                Log.d(str2, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                            }
                            Future<?> futureSubmit2 = wVar4.f18622m.submit(new v(wVar4, aVar6));
                            if (Log.isLoggable(str2, 3)) {
                                Log.d(str2, "Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.", null);
                            }
                            futureSubmit2.get(3L, TimeUnit.SECONDS);
                            z12 = false;
                        }
                        zb.j.c(new sd.d(z12, wVar4, aVar6), executorService);
                        return new FirebaseCrashlytics(wVar4);
                    }
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Successfully configured exception handler.", null);
                    }
                    z12 = true;
                    zb.j.c(new sd.d(z12, wVar4, aVar6), executorService);
                    return new FirebaseCrashlytics(wVar4);
                } catch (PackageManager.NameNotFoundException e16) {
                    Log.e("FirebaseCrashlytics", "Error retrieving app package info.", e16);
                    return null;
                }
            default:
                return CrashlyticsNdkRegistrar.a((CrashlyticsNdkRegistrar) obj, sVar);
        }
    }
}
