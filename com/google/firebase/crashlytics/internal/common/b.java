package com.google.firebase.crashlytics.internal.common;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import be.d;
import de.e;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.TreeSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import wd.a0;
import wd.e0;
import wd.f0;
import wd.g;
import wd.h0;
import wd.i0;
import wd.j;
import wd.j0;
import wd.s;
import yd.b0;
import yd.c0;
import yd.f;
import yd.i;
import yd.k;
import yd.l;
import yd.m;
import yd.n;
import yd.q;
import yd.v;
import yd.x;
import yd.y;
import yd.z;
import zb.h;
import zb.o;
import zb.w;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final j f8412r = new FilenameFilter() { // from class: wd.j
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith(".ae");
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0 f8414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h2.c f8415c;
    public final xd.j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f8416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f0 f8417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f8418g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final wd.a f8419h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final xd.c f8420i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final td.a f8421j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ud.a f8422k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i0 f8423l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f8424m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final h<Boolean> f8425n = new h<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final h<Boolean> f8426o = new h<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final h<Void> f8427p = new h<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AtomicBoolean f8428q = new AtomicBoolean(false);

    public b(Context context, g gVar, f0 f0Var, a0 a0Var, d dVar, h2.c cVar, wd.a aVar, xd.j jVar, xd.c cVar2, i0 i0Var, td.a aVar2, ud.a aVar3) {
        this.f8413a = context;
        this.f8416e = gVar;
        this.f8417f = f0Var;
        this.f8414b = a0Var;
        this.f8418g = dVar;
        this.f8415c = cVar;
        this.f8419h = aVar;
        this.d = jVar;
        this.f8420i = cVar2;
        this.f8421j = aVar2;
        this.f8422k = aVar3;
        this.f8423l = i0Var;
    }

    public static void a(b bVar, String str) {
        Integer num;
        bVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strD = a.a.d("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", strD, null);
        }
        Locale locale = Locale.US;
        String str2 = String.format(locale, "Crashlytics Android SDK/%s", "18.3.6");
        f0 f0Var = bVar.f8417f;
        String str3 = f0Var.f18568c;
        wd.a aVar = bVar.f8419h;
        y yVar = new y(str3, aVar.f18534f, aVar.f18535g, f0Var.c(), DeliveryMechanism.determineFrom(aVar.d).getId(), aVar.f18536h);
        String str4 = Build.VERSION.RELEASE;
        String str5 = Build.VERSION.CODENAME;
        yd.a0 a0Var = new yd.a0(str4, str5, CommonUtils.j());
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        int iOrdinal = CommonUtils.Architecture.getValue().ordinal();
        String str6 = Build.MODEL;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jG = CommonUtils.g();
        boolean zI = CommonUtils.i();
        int iD = CommonUtils.d();
        String str7 = Build.MANUFACTURER;
        String str8 = Build.PRODUCT;
        bVar.f8421j.a(str, str2, jCurrentTimeMillis, new x(yVar, a0Var, new z(iOrdinal, str6, iAvailableProcessors, jG, blockCount, zI, iD, str7, str8)));
        bVar.f8420i.a(str);
        i0 i0Var = bVar.f8423l;
        wd.y yVar2 = i0Var.f18577a;
        yVar2.getClass();
        Charset charset = b0.f19426a;
        yd.b.a aVar2 = new yd.b.a();
        aVar2.f19418a = "18.3.6";
        wd.a aVar3 = yVar2.f18631c;
        String str9 = aVar3.f18530a;
        if (str9 == null) {
            throw new NullPointerException("Null gmpAppId");
        }
        aVar2.f19419b = str9;
        f0 f0Var2 = yVar2.f18630b;
        String strC = f0Var2.c();
        if (strC == null) {
            throw new NullPointerException("Null installationUuid");
        }
        aVar2.d = strC;
        String str10 = aVar3.f18534f;
        if (str10 == null) {
            throw new NullPointerException("Null buildVersion");
        }
        aVar2.f19421e = str10;
        String str11 = aVar3.f18535g;
        if (str11 == null) {
            throw new NullPointerException("Null displayVersion");
        }
        aVar2.f19422f = str11;
        aVar2.f19420c = 4;
        yd.h.a aVar4 = new yd.h.a();
        aVar4.f19466e = Boolean.FALSE;
        aVar4.f19465c = Long.valueOf(jCurrentTimeMillis);
        if (str == null) {
            throw new NullPointerException("Null identifier");
        }
        aVar4.f19464b = str;
        String str12 = wd.y.f18628g;
        if (str12 == null) {
            throw new NullPointerException("Null generator");
        }
        aVar4.f19463a = str12;
        String str13 = f0Var2.f18568c;
        if (str13 == null) {
            throw new NullPointerException("Null identifier");
        }
        String strC2 = f0Var2.c();
        td.c cVar = aVar3.f18536h;
        if (cVar.f16304b == null) {
            cVar.f16304b = new td.c.a(cVar);
        }
        td.c.a aVar5 = cVar.f16304b;
        String str14 = aVar5.f16305a;
        if (aVar5 == null) {
            cVar.f16304b = new td.c.a(cVar);
        }
        aVar4.f19467f = new i(str13, str10, str11, strC2, str14, cVar.f16304b.f16306b);
        v.a aVar6 = new v.a();
        aVar6.f19553a = 3;
        aVar6.f19554b = str4;
        aVar6.f19555c = str5;
        aVar6.d = Boolean.valueOf(CommonUtils.j());
        aVar4.f19469h = aVar6.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        String str15 = Build.CPU_ABI;
        int iIntValue = (TextUtils.isEmpty(str15) || (num = (Integer) wd.y.f18627f.get(str15.toLowerCase(locale))) == null) ? 7 : num.intValue();
        int iAvailableProcessors2 = Runtime.getRuntime().availableProcessors();
        long jG2 = CommonUtils.g();
        long blockCount2 = ((long) statFs2.getBlockCount()) * ((long) statFs2.getBlockSize());
        boolean zI2 = CommonUtils.i();
        int iD2 = CommonUtils.d();
        k.a aVar7 = new k.a();
        aVar7.f19487a = Integer.valueOf(iIntValue);
        aVar7.f19488b = str6;
        aVar7.f19489c = Integer.valueOf(iAvailableProcessors2);
        aVar7.d = Long.valueOf(jG2);
        aVar7.f19490e = Long.valueOf(blockCount2);
        aVar7.f19491f = Boolean.valueOf(zI2);
        aVar7.f19492g = Integer.valueOf(iD2);
        aVar7.f19493h = str7;
        aVar7.f19494i = str8;
        aVar4.f19470i = aVar7.a();
        aVar4.f19472k = 3;
        aVar2.f19423g = aVar4.a();
        yd.b bVarA = aVar2.a();
        d dVar = i0Var.f18578b.f4782b;
        b0.e eVar = bVarA.f19415h;
        if (eVar == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                return;
            }
            return;
        }
        String strG = eVar.g();
        try {
            be.c.f4778f.getClass();
            ie.d dVar2 = zd.a.f19951a;
            dVar2.getClass();
            StringWriter stringWriter = new StringWriter();
            try {
                dVar2.a(bVarA, stringWriter);
            } catch (IOException unused) {
            }
            be.c.e(dVar.c(strG, "report"), stringWriter.toString());
            File fileC = dVar.c(strG, "start-time");
            long jI = eVar.i();
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileC), be.c.d);
            try {
                outputStreamWriter.write("");
                fileC.setLastModified(jI * 1000);
                outputStreamWriter.close();
            } catch (Throwable th2) {
                try {
                    outputStreamWriter.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        } catch (IOException e4) {
            String strD2 = a.a.d("Could not persist report for session ", strG);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", strD2, e4);
            }
        }
    }

    public static zb.x b(b bVar) {
        boolean z10;
        zb.x xVarC;
        bVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (File file : d.f(bVar.f8418g.f4785b.listFiles(f8412r))) {
            try {
                long j10 = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    z10 = true;
                } catch (ClassNotFoundException unused) {
                    z10 = false;
                }
                if (z10) {
                    Log.w("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, FirebaseCrash exists", null);
                    xVarC = zb.j.e(null);
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Logging app exception event to Firebase Analytics", null);
                    }
                    xVarC = zb.j.c(new s(bVar, j10), new ScheduledThreadPoolExecutor(1));
                }
                arrayList.add(xVarC);
            } catch (NumberFormatException unused2) {
                Log.w("FirebaseCrashlytics", "Could not parse app exception timestamp from file " + file.getName(), null);
            }
            file.delete();
        }
        return zb.j.f(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x037c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0391  */
    /* JADX WARN: Code duplicated, block: B:116:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:117:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:119:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:121:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:127:0x045e  */
    /* JADX WARN: Code duplicated, block: B:131:0x048c  */
    /* JADX WARN: Code duplicated, block: B:159:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:160:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:163:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:167:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:172:0x0529  */
    /* JADX WARN: Code duplicated, block: B:175:0x054a  */
    /* JADX WARN: Code duplicated, block: B:176:0x054b A[Catch: IOException -> 0x0572, TryCatch #8 {IOException -> 0x0572, blocks: (B:173:0x052d, B:177:0x0556, B:179:0x056a, B:176:0x054b), top: B:289:0x052d }] */
    /* JADX WARN: Code duplicated, block: B:185:0x058b  */
    /* JADX WARN: Code duplicated, block: B:186:0x0595  */
    /* JADX WARN: Code duplicated, block: B:189:0x05be  */
    /* JADX WARN: Code duplicated, block: B:190:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:192:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:195:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:199:0x05f2 A[LOOP:3: B:199:0x05f2->B:204:0x060f, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:201:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:203:0x060b  */
    /* JADX WARN: Code duplicated, block: B:208:0x0625  */
    /* JADX WARN: Code duplicated, block: B:210:0x0639  */
    /* JADX WARN: Code duplicated, block: B:213:0x0655  */
    /* JADX WARN: Code duplicated, block: B:215:0x0664  */
    /* JADX WARN: Code duplicated, block: B:216:0x066a  */
    /* JADX WARN: Code duplicated, block: B:220:0x0680  */
    /* JADX WARN: Code duplicated, block: B:227:0x06a4 A[Catch: IOException -> 0x06d3, TryCatch #6 {IOException -> 0x06d3, blocks: (B:221:0x0687, B:222:0x068e, B:224:0x069c, B:225:0x069f, B:227:0x06a4, B:229:0x06b0, B:242:0x06cb, B:241:0x06c8, B:244:0x06cd, B:245:0x06d2), top: B:288:0x0687, inners: #16 }] */
    /* JADX WARN: Code duplicated, block: B:232:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:250:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:251:0x0700  */
    /* JADX WARN: Code duplicated, block: B:255:0x0725 A[Catch: IOException -> 0x0775, TRY_ENTER, TryCatch #2 {IOException -> 0x0775, blocks: (B:252:0x070d, B:255:0x0725, B:259:0x0741, B:261:0x0758, B:263:0x0765, B:260:0x074d, B:264:0x076d, B:265:0x0774), top: B:284:0x070d }] */
    /* JADX WARN: Code duplicated, block: B:257:0x073e  */
    /* JADX WARN: Code duplicated, block: B:258:0x073f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:259:0x0741 A[Catch: IOException -> 0x0775, TryCatch #2 {IOException -> 0x0775, blocks: (B:252:0x070d, B:255:0x0725, B:259:0x0741, B:261:0x0758, B:263:0x0765, B:260:0x074d, B:264:0x076d, B:265:0x0774), top: B:284:0x070d }] */
    /* JADX WARN: Code duplicated, block: B:260:0x074d A[Catch: IOException -> 0x0775, TryCatch #2 {IOException -> 0x0775, blocks: (B:252:0x070d, B:255:0x0725, B:259:0x0741, B:261:0x0758, B:263:0x0765, B:260:0x074d, B:264:0x076d, B:265:0x0774), top: B:284:0x070d }] */
    /* JADX WARN: Code duplicated, block: B:264:0x076d A[Catch: IOException -> 0x0775, TryCatch #2 {IOException -> 0x0775, blocks: (B:252:0x070d, B:255:0x0725, B:259:0x0741, B:261:0x0758, B:263:0x0765, B:260:0x074d, B:264:0x076d, B:265:0x0774), top: B:284:0x070d }] */
    /* JADX WARN: Code duplicated, block: B:272:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:275:0x07b8 A[LOOP:7: B:273:0x07b2->B:275:0x07b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:276:0x07c2 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:301:0x0499 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x04b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x0486 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x04f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x04e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x060f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x0787 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x06e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0221  */
    /* JADX WARN: Code duplicated, block: B:90:0x0332 A[PHI: r0 r2 r16 r17
  0x0332: PHI (r0v98 java.lang.String) = (r0v97 java.lang.String), (r0v104 java.lang.String) binds: [B:89:0x0330, B:86:0x031d] A[DONT_GENERATE, DONT_INLINE]
  0x0332: PHI (r2v6 be.c) = (r2v5 be.c), (r2v7 be.c) binds: [B:89:0x0330, B:86:0x031d] A[DONT_GENERATE, DONT_INLINE]
  0x0332: PHI (r16v4 java.util.ArrayList) = (r16v3 java.util.ArrayList), (r16v5 java.util.ArrayList) binds: [B:89:0x0330, B:86:0x031d] A[DONT_GENERATE, DONT_INLINE]
  0x0332: PHI (r17v4 be.d) = (r17v3 be.d), (r17v5 be.d) binds: [B:89:0x0330, B:86:0x031d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:97:0x0354  */
    /* JADX WARN: Code duplicated, block: B:99:0x0361  */
    /* JADX WARN: Instruction removed from duplicated block: B:106:0x037c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:108:0x0391, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:250:0x06ec, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final void c(boolean z10, e eVar) throws Throwable {
        ArrayList arrayList;
        be.c cVar;
        d dVar;
        td.a aVar;
        String str;
        long jCurrentTimeMillis;
        d dVar2;
        File file;
        boolean z11;
        NavigableSet<String> navigableSetDescendingSet;
        int size;
        File file2;
        ArrayList arrayListB;
        int size2;
        Iterator it;
        String strD;
        List listF;
        ArrayList arrayList2;
        Iterator it2;
        boolean z12;
        boolean zHasNext;
        zd.a aVar2;
        File fileC;
        yd.b bVarJ;
        c0<b0.e.d> c0Var;
        b0.e eVar2;
        yd.b bVarA;
        b0.e eVar3;
        File file3;
        File file4;
        JsonReader jsonReader;
        String name;
        boolean z13;
        String strI;
        String strD2;
        String strD3;
        td.d dVarB;
        File fileE;
        b0.a aVarD;
        Throwable th2;
        long jLastModified;
        xd.c cVar2;
        d dVar3;
        File fileB;
        File fileE2;
        Object eVar4;
        Throwable th3;
        ArrayList arrayList3;
        Iterator it3;
        File fileC2;
        String str2;
        yd.b bVarA2;
        yd.g gVarB;
        InputStream inputStreamE;
        String str3;
        String strB;
        ApplicationExitInfo applicationExitInfo;
        String string;
        be.c cVar3;
        c0<b0.a.AbstractC0225a> c0Var2;
        b bVar = this;
        i0 i0Var = bVar.f8423l;
        be.c cVar4 = i0Var.f18578b;
        cVar4.getClass();
        ArrayList arrayList4 = new ArrayList(new TreeSet(d.f(cVar4.f4782b.f4786c.list())).descendingSet());
        if (arrayList4.size() <= z10) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No open sessions to be closed.", null);
                return;
            }
            return;
        }
        String str4 = (String) arrayList4.get(z10 ? 1 : 0);
        boolean z14 = ((com.google.firebase.crashlytics.internal.settings.a) eVar).b().f10394b.f10399b;
        be.c cVar5 = i0Var.f18578b;
        d dVar4 = bVar.f8418g;
        if (z14) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                List historicalProcessExitReasons = ((ActivityManager) bVar.f8413a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    xd.c cVar6 = new xd.c(dVar4, str4);
                    xd.e eVar5 = new xd.e(dVar4);
                    xd.j jVar = new xd.j(str4, dVar4, bVar.f8416e);
                    jVar.d.f18806a.getReference().d(eVar5.b(str4, false));
                    jVar.f18804e.f18806a.getReference().d(eVar5.b(str4, true));
                    jVar.f18805f.set(eVar5.c(str4), false);
                    long jLastModified2 = cVar5.f4782b.c(str4, "start-time").lastModified();
                    Iterator it4 = historicalProcessExitReasons.iterator();
                    do {
                        if (it4.hasNext()) {
                            applicationExitInfo = (ApplicationExitInfo) it4.next();
                            if (applicationExitInfo.getTimestamp() < jLastModified2) {
                            }
                        }
                        applicationExitInfo = null;
                        break;
                    } while (applicationExitInfo.getReason() != 6);
                    if (applicationExitInfo == null) {
                        String strD4 = a.a.d("No relevant ApplicationExitInfo occurred during session: ", str4);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", strD4, null);
                        }
                        arrayList = arrayList4;
                        cVar = cVar5;
                        dVar = dVar4;
                    } else {
                        try {
                            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
                            if (traceInputStream != null) {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                byte[] bArr = new byte[8192];
                                while (true) {
                                    int i11 = traceInputStream.read(bArr);
                                    if (i11 == -1) {
                                        break;
                                    } else {
                                        byteArrayOutputStream.write(bArr, 0, i11);
                                    }
                                    string = null;
                                }
                                string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                            } else {
                                string = null;
                            }
                        } catch (IOException e4) {
                            Log.w("FirebaseCrashlytics", "Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e4, null);
                        }
                        yd.c.a aVar3 = new yd.c.a();
                        aVar3.d = Integer.valueOf(applicationExitInfo.getImportance());
                        aVar3.b(applicationExitInfo.getProcessName());
                        aVar3.f19437c = Integer.valueOf(applicationExitInfo.getReason());
                        aVar3.f19440g = Long.valueOf(applicationExitInfo.getTimestamp());
                        aVar3.f19435a = Integer.valueOf(applicationExitInfo.getPid());
                        aVar3.f19438e = Long.valueOf(applicationExitInfo.getPss());
                        aVar3.f19439f = Long.valueOf(applicationExitInfo.getRss());
                        aVar3.f19441h = string;
                        yd.c cVarA = aVar3.a();
                        wd.y yVar = i0Var.f18577a;
                        int i12 = yVar.f18629a.getResources().getConfiguration().orientation;
                        l.a aVar4 = new l.a();
                        aVar4.f19500b = "anr";
                        long j10 = cVarA.f19432g;
                        aVar4.f19499a = Long.valueOf(j10);
                        arrayList = arrayList4;
                        if (((com.google.firebase.crashlytics.internal.settings.a) yVar.f18632e).b().f10394b.f10400c) {
                            wd.a aVar5 = yVar.f18631c;
                            if (aVar5.f18532c.size() > 0) {
                                ArrayList arrayList5 = new ArrayList();
                                Iterator<wd.d> it5 = aVar5.f18532c.iterator();
                                while (it5.hasNext()) {
                                    Iterator<wd.d> it6 = it5;
                                    wd.d next = it5.next();
                                    d dVar5 = dVar4;
                                    String str5 = next.f18553a;
                                    if (str5 == null) {
                                        throw new NullPointerException("Null libraryName");
                                    }
                                    String str6 = next.f18554b;
                                    if (str6 == null) {
                                        throw new NullPointerException("Null arch");
                                    }
                                    String str7 = next.f18555c;
                                    if (str7 == null) {
                                        throw new NullPointerException("Null buildId");
                                    }
                                    arrayList5.add(new yd.d(str6, str5, str7));
                                    it5 = it6;
                                    dVar4 = dVar5;
                                    cVar5 = cVar5;
                                }
                                cVar3 = cVar5;
                                dVar = dVar4;
                                c0Var2 = new c0<>(arrayList5);
                            } else {
                                cVar3 = cVar5;
                                dVar = dVar4;
                                c0Var2 = null;
                            }
                        } else {
                            cVar3 = cVar5;
                            dVar = dVar4;
                            c0Var2 = null;
                        }
                        yd.c.a aVar6 = new yd.c.a();
                        aVar6.d = Integer.valueOf(cVarA.d);
                        aVar6.b(cVarA.f19428b);
                        aVar6.f19437c = Integer.valueOf(cVarA.f19429c);
                        aVar6.f19440g = Long.valueOf(j10);
                        aVar6.f19435a = Integer.valueOf(cVarA.f19427a);
                        aVar6.f19438e = Long.valueOf(cVarA.f19430e);
                        aVar6.f19439f = Long.valueOf(cVarA.f19431f);
                        aVar6.f19441h = cVarA.f19433h;
                        aVar6.f19442i = c0Var2;
                        yd.c cVarA2 = aVar6.a();
                        Boolean boolValueOf = Boolean.valueOf(cVarA2.d != 100);
                        Integer numValueOf = Integer.valueOf(i12);
                        Long l10 = 0L;
                        String str8 = l10 == null ? " address" : "";
                        if (!str8.isEmpty()) {
                            throw new IllegalStateException("Missing required properties:".concat(str8));
                        }
                        n nVar = new n(null, null, cVarA2, new q("0", "0", l10.longValue()), yVar.a());
                        String strConcat = numValueOf == null ? "".concat(" uiOrientation") : "";
                        if (!strConcat.isEmpty()) {
                            throw new IllegalStateException("Missing required properties:".concat(strConcat));
                        }
                        aVar4.f19501c = new m(nVar, null, null, boolValueOf, numValueOf.intValue());
                        aVar4.d = yVar.b(i12);
                        l lVarA = aVar4.a();
                        String strD5 = a.a.d("Persisting anr for session ", str4);
                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                            Log.d("FirebaseCrashlytics", strD5, null);
                        }
                        cVar = cVar3;
                        cVar.c(i0.a(lVarA, cVar6, jVar), str4, true);
                    }
                } else {
                    arrayList = arrayList4;
                    cVar = cVar5;
                    dVar = dVar4;
                    strB = a.a.d("No ApplicationExitInfo available. Session: ", str4);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", strB, null);
                    }
                }
            } else {
                arrayList = arrayList4;
                cVar = cVar5;
                dVar = dVar4;
                strB = alldocumentreader.office.viewer.filereader.utils.d.b("ANR feature enabled, but device is API ", i10);
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", strB, null);
                }
            }
            aVar = bVar.f8421j;
            if (aVar.d(str4)) {
                strD3 = a.a.d("Finalizing native report for session ", str4);
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", strD3, null);
                }
                dVarB = aVar.b(str4);
                fileE = dVarB.e();
                aVarD = dVarB.d();
                if (fileE == null && fileE.exists()) {
                    th2 = null;
                } else {
                    Log.w("FirebaseCrashlytics", "No minidump data found for session " + str4, null);
                    th2 = null;
                }
                if (aVarD == null) {
                    Log.i("FirebaseCrashlytics", "No Tombstones data found for session " + str4, th2);
                }
                if (!(fileE == null && fileE.exists()) && aVarD == null) {
                    str3 = "No native core present";
                } else {
                    jLastModified = fileE.lastModified();
                    dVar3 = dVar;
                    cVar2 = new xd.c(dVar3, str4);
                    fileB = dVar3.b(str4);
                    if (fileB.isDirectory()) {
                        bVar.d(jLastModified);
                        byte[] bArrC = cVar2.f18778b.c();
                        File fileC3 = dVar3.c(str4, "user-data");
                        File fileC4 = dVar3.c(str4, "keys");
                        ArrayList<h0> arrayList6 = new ArrayList();
                        arrayList6.add(new wd.e("logs_file", bArrC, "logs"));
                        arrayList6.add(new e0("crash_meta_file", "metadata", dVarB.g()));
                        arrayList6.add(new e0("session_meta_file", "session", dVarB.f()));
                        arrayList6.add(new e0("app_meta_file", "app", dVarB.a()));
                        arrayList6.add(new e0("device_meta_file", "device", dVarB.c()));
                        arrayList6.add(new e0("os_meta_file", "os", dVarB.b()));
                        fileE2 = dVarB.e();
                        if (fileE2 == null && fileE2.exists()) {
                            eVar4 = new e0("minidump_file", "minidump", fileE2);
                        } else {
                            eVar4 = new wd.e("minidump_file", new byte[]{0}, "minidump");
                        }
                        arrayList6.add(eVar4);
                        arrayList6.add(new e0("user_meta_file", "user", fileC3));
                        arrayList6.add(new e0("keys_file", "keys", fileC4));
                        for (h0 h0Var : arrayList6) {
                            try {
                                inputStreamE = h0Var.e();
                                if (inputStreamE != null) {
                                    try {
                                        fd.b.H(new File(fileB, h0Var.a()), inputStreamE);
                                    } catch (IOException unused) {
                                    } catch (Throwable th4) {
                                        th = th4;
                                        if (inputStreamE != null) {
                                            try {
                                                inputStreamE.close();
                                            } catch (RuntimeException e10) {
                                                throw e10;
                                            } catch (Exception unused2) {
                                            }
                                        }
                                        throw th;
                                    }
                                }
                            } catch (IOException unused3) {
                                inputStreamE = null;
                            } catch (Throwable th5) {
                                th = th5;
                                inputStreamE = null;
                            }
                            if (inputStreamE != null) {
                                try {
                                    inputStreamE.close();
                                } catch (RuntimeException e11) {
                                    throw e11;
                                } catch (Exception unused4) {
                                }
                            }
                        }
                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                            th3 = null;
                            Log.d("FirebaseCrashlytics", "CrashlyticsController#finalizePreviousNativeSession", null);
                        } else {
                            th3 = null;
                        }
                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                            Log.d("FirebaseCrashlytics", "SessionReportingCoordinator#finalizeSessionWithNativeEvent", th3);
                        }
                        arrayList3 = new ArrayList();
                        it3 = arrayList6.iterator();
                        while (it3.hasNext()) {
                            gVarB = ((h0) it3.next()).b();
                            if (gVarB != null) {
                                arrayList3.add(gVarB);
                            }
                        }
                        f fVar = new f(new c0(arrayList3), null);
                        d dVar6 = cVar.f4782b;
                        fileC2 = dVar6.c(str4, "report");
                        str2 = "Writing native session report for " + str4 + " to file: " + fileC2;
                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                            Log.d("FirebaseCrashlytics", str2, null);
                        }
                        try {
                            zd.a aVar7 = be.c.f4778f;
                            String strD6 = be.c.d(fileC2);
                            aVar7.getClass();
                            yd.b.a aVar8 = new yd.b.a(zd.a.h(strD6));
                            aVar8.f19423g = null;
                            aVar8.f19424h = fVar;
                            bVarA2 = aVar8.a();
                            if (aVarD == null) {
                                yd.b.a aVar9 = new yd.b.a(bVarA2);
                                aVar9.f19425i = aVarD;
                                bVarA2 = aVar9.a();
                            }
                            File file5 = new File(dVar6.f4788f, str4);
                            ie.d dVar7 = zd.a.f19951a;
                            dVar7.getClass();
                            StringWriter stringWriter = new StringWriter();
                            try {
                                dVar7.a(bVarA2, stringWriter);
                            } catch (IOException unused5) {
                            }
                            be.c.e(file5, stringWriter.toString());
                        } catch (IOException e12) {
                            Log.w("FirebaseCrashlytics", "Could not synthesize final native report file for " + fileC2, e12);
                        }
                        cVar2.f18778b.d();
                    } else {
                        str3 = "Couldn't create directory to store native session files, aborting.";
                    }
                }
                Log.w("FirebaseCrashlytics", str3, null);
            }
            if (z10 != 0) {
                str = (String) arrayList.get(0);
            } else {
                str = null;
            }
            jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            dVar2 = cVar.f4782b;
            dVar2.getClass();
            file = dVar2.f4784a;
            d.a(new File(file, ".com.google.firebase.crashlytics"));
            d.a(new File(file, ".com.google.firebase.crashlytics-ndk"));
            if (Build.VERSION.SDK_INT >= 28) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                d.a(new File(file, ".com.google.firebase.crashlytics.files.v1"));
            }
            navigableSetDescendingSet = new TreeSet(d.f(cVar.f4782b.f4786c.list())).descendingSet();
            if (str != null) {
                navigableSetDescendingSet.remove(str);
            }
            size = navigableSetDescendingSet.size();
            file2 = dVar2.f4786c;
            if (size > 8) {
                while (navigableSetDescendingSet.size() > 8) {
                    String str9 = (String) navigableSetDescendingSet.last();
                    strD2 = a.a.d("Removing session over cap: ", str9);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", strD2, null);
                    }
                    d.e(new File(file2, str9));
                    navigableSetDescendingSet.remove(str9);
                }
            }
            for (String str10 : navigableSetDescendingSet) {
                strD = a.a.d("Finalizing report for session ", str10);
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", strD, null);
                }
                be.b bVar2 = be.c.f4780h;
                File file6 = new File(file2, str10);
                file6.mkdirs();
                listF = d.f(file6.listFiles(bVar2));
                if (!listF.isEmpty()) {
                    Collections.sort(listF);
                    arrayList2 = new ArrayList();
                    it2 = listF.iterator();
                    while (true) {
                        z12 = false;
                        while (true) {
                            zHasNext = it2.hasNext();
                            aVar2 = be.c.f4778f;
                            if (zHasNext) {
                                if (!arrayList2.isEmpty()) {
                                    String strC = new xd.e(dVar2).c(str10);
                                    fileC = dVar2.c(str10, "report");
                                    try {
                                        String strD7 = be.c.d(fileC);
                                        aVar2.getClass();
                                        bVarJ = zd.a.h(strD7).j(jCurrentTimeMillis, strC, z12);
                                        c0Var = new c0<>(arrayList2);
                                        eVar2 = bVarJ.f19415h;
                                        if (eVar2 != null) {
                                            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                                        }
                                        yd.b.a aVar10 = new yd.b.a(bVarJ);
                                        yd.h.a aVarL = eVar2.l();
                                        aVarL.f19471j = c0Var;
                                        aVar10.f19423g = aVarL.a();
                                        bVarA = aVar10.a();
                                        eVar3 = bVarA.f19415h;
                                        if (eVar3 != null) {
                                            break;
                                        }
                                        if (z12) {
                                            file3 = new File(dVar2.f4787e, eVar3.g());
                                        } else {
                                            file3 = new File(dVar2.d, eVar3.g());
                                        }
                                        ie.d dVar8 = zd.a.f19951a;
                                        dVar8.getClass();
                                        StringWriter stringWriter2 = new StringWriter();
                                        try {
                                            dVar8.a(bVarA, stringWriter2);
                                        } catch (IOException unused6) {
                                        }
                                        be.c.e(file3, stringWriter2.toString());
                                        break;
                                    } catch (IOException e13) {
                                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + fileC, e13);
                                        break;
                                    }
                                }
                                Log.w("FirebaseCrashlytics", "Could not parse event files for session " + str10, null);
                                break;
                            }
                            file4 = (File) it2.next();
                            try {
                                String strD8 = be.c.d(file4);
                                aVar2.getClass();
                                try {
                                    jsonReader = new JsonReader(new StringReader(strD8));
                                    try {
                                        l lVarE = zd.a.e(jsonReader);
                                        jsonReader.close();
                                        arrayList2.add(lVarE);
                                        if (!z12) {
                                            name = file4.getName();
                                            if (name.startsWith("event") || !name.endsWith("_")) {
                                                z13 = false;
                                            } else {
                                                z13 = true;
                                            }
                                            if (!z13) {
                                                break;
                                            }
                                        }
                                        z12 = true;
                                    } catch (Throwable th6) {
                                        try {
                                            jsonReader.close();
                                        } catch (Throwable th7) {
                                            th6.addSuppressed(th7);
                                        }
                                        throw th6;
                                    }
                                } catch (IllegalStateException e14) {
                                    throw new IOException(e14);
                                }
                            } catch (IOException e15) {
                                Log.w("FirebaseCrashlytics", "Could not add event to report for " + file4, e15);
                            }
                        }
                    }
                } else {
                    strI = androidx.appcompat.widget.wps.fc.codec.a.i("Session ", str10, " has no events.");
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", strI, null);
                    }
                }
                d.e(new File(file2, str10));
            }
            ((com.google.firebase.crashlytics.internal.settings.a) cVar.f4783c).b().f10393a.getClass();
            arrayListB = cVar.b();
            size2 = arrayListB.size();
            if (size2 <= 4) {
                return;
            }
            it = arrayListB.subList(4, size2).iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
        }
        arrayList = arrayList4;
        cVar = cVar5;
        dVar = dVar4;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "ANR feature disabled.", null);
        }
        bVar = this;
        aVar = bVar.f8421j;
        if (aVar.d(str4)) {
            strD3 = a.a.d("Finalizing native report for session ", str4);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", strD3, null);
            }
            dVarB = aVar.b(str4);
            fileE = dVarB.e();
            aVarD = dVarB.d();
            if (fileE == null) {
                Log.w("FirebaseCrashlytics", "No minidump data found for session " + str4, null);
                th2 = null;
            } else {
                Log.w("FirebaseCrashlytics", "No minidump data found for session " + str4, null);
                th2 = null;
            }
            if (aVarD == null) {
                Log.i("FirebaseCrashlytics", "No Tombstones data found for session " + str4, th2);
            }
            if (!(fileE == null && fileE.exists()) && aVarD == null) {
                str3 = "No native core present";
            } else {
                jLastModified = fileE.lastModified();
                dVar3 = dVar;
                cVar2 = new xd.c(dVar3, str4);
                fileB = dVar3.b(str4);
                if (fileB.isDirectory()) {
                    str3 = "Couldn't create directory to store native session files, aborting.";
                } else {
                    bVar.d(jLastModified);
                    byte[] bArrC2 = cVar2.f18778b.c();
                    File fileC5 = dVar3.c(str4, "user-data");
                    File fileC6 = dVar3.c(str4, "keys");
                    ArrayList<h0> arrayList7 = new ArrayList();
                    arrayList7.add(new wd.e("logs_file", bArrC2, "logs"));
                    arrayList7.add(new e0("crash_meta_file", "metadata", dVarB.g()));
                    arrayList7.add(new e0("session_meta_file", "session", dVarB.f()));
                    arrayList7.add(new e0("app_meta_file", "app", dVarB.a()));
                    arrayList7.add(new e0("device_meta_file", "device", dVarB.c()));
                    arrayList7.add(new e0("os_meta_file", "os", dVarB.b()));
                    fileE2 = dVarB.e();
                    if (fileE2 == null) {
                        eVar4 = new wd.e("minidump_file", new byte[]{0}, "minidump");
                    } else {
                        eVar4 = new wd.e("minidump_file", new byte[]{0}, "minidump");
                    }
                    arrayList7.add(eVar4);
                    arrayList7.add(new e0("user_meta_file", "user", fileC5));
                    arrayList7.add(new e0("keys_file", "keys", fileC6));
                    while (r0.hasNext()) {
                        inputStreamE = h0Var.e();
                        if (inputStreamE != null) {
                            fd.b.H(new File(fileB, h0Var.a()), inputStreamE);
                        }
                        if (inputStreamE != null) {
                            inputStreamE.close();
                        }
                    }
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        th3 = null;
                        Log.d("FirebaseCrashlytics", "CrashlyticsController#finalizePreviousNativeSession", null);
                    } else {
                        th3 = null;
                    }
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "SessionReportingCoordinator#finalizeSessionWithNativeEvent", th3);
                    }
                    arrayList3 = new ArrayList();
                    it3 = arrayList7.iterator();
                    while (it3.hasNext()) {
                        gVarB = ((h0) it3.next()).b();
                        if (gVarB != null) {
                            arrayList3.add(gVarB);
                        }
                    }
                    f fVar2 = new f(new c0(arrayList3), null);
                    d dVar9 = cVar.f4782b;
                    fileC2 = dVar9.c(str4, "report");
                    str2 = "Writing native session report for " + str4 + " to file: " + fileC2;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str2, null);
                    }
                    zd.a aVar11 = be.c.f4778f;
                    String strD9 = be.c.d(fileC2);
                    aVar11.getClass();
                    yd.b.a aVar12 = new yd.b.a(zd.a.h(strD9));
                    aVar12.f19423g = null;
                    aVar12.f19424h = fVar2;
                    bVarA2 = aVar12.a();
                    if (aVarD == null) {
                        yd.b.a aVar13 = new yd.b.a(bVarA2);
                        aVar13.f19425i = aVarD;
                        bVarA2 = aVar13.a();
                    }
                    File file7 = new File(dVar9.f4788f, str4);
                    ie.d dVar10 = zd.a.f19951a;
                    dVar10.getClass();
                    StringWriter stringWriter3 = new StringWriter();
                    dVar10.a(bVarA2, stringWriter3);
                    be.c.e(file7, stringWriter3.toString());
                    cVar2.f18778b.d();
                }
            }
            Log.w("FirebaseCrashlytics", str3, null);
        }
        if (z10 != 0) {
            str = (String) arrayList.get(0);
        } else {
            str = null;
        }
        jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        dVar2 = cVar.f4782b;
        dVar2.getClass();
        file = dVar2.f4784a;
        d.a(new File(file, ".com.google.firebase.crashlytics"));
        d.a(new File(file, ".com.google.firebase.crashlytics-ndk"));
        if (Build.VERSION.SDK_INT >= 28) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            d.a(new File(file, ".com.google.firebase.crashlytics.files.v1"));
        }
        navigableSetDescendingSet = new TreeSet(d.f(cVar.f4782b.f4786c.list())).descendingSet();
        if (str != null) {
            navigableSetDescendingSet.remove(str);
        }
        size = navigableSetDescendingSet.size();
        file2 = dVar2.f4786c;
        if (size > 8) {
            while (navigableSetDescendingSet.size() > 8) {
                String str11 = (String) navigableSetDescendingSet.last();
                strD2 = a.a.d("Removing session over cap: ", str11);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", strD2, null);
                }
                d.e(new File(file2, str11));
                navigableSetDescendingSet.remove(str11);
            }
        }
        while (r3.hasNext()) {
            strD = a.a.d("Finalizing report for session ", str10);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", strD, null);
            }
            be.b bVar3 = be.c.f4780h;
            File file8 = new File(file2, str10);
            file8.mkdirs();
            listF = d.f(file8.listFiles(bVar3));
            if (!listF.isEmpty()) {
                strI = androidx.appcompat.widget.wps.fc.codec.a.i("Session ", str10, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", strI, null);
                }
            } else {
                Collections.sort(listF);
                arrayList2 = new ArrayList();
                it2 = listF.iterator();
                while (true) {
                    z12 = false;
                    while (true) {
                        zHasNext = it2.hasNext();
                        aVar2 = be.c.f4778f;
                        if (zHasNext) {
                            if (!arrayList2.isEmpty()) {
                                Log.w("FirebaseCrashlytics", "Could not parse event files for session " + str10, null);
                                break;
                                break;
                            }
                            String strC2 = new xd.e(dVar2).c(str10);
                            fileC = dVar2.c(str10, "report");
                            String strD10 = be.c.d(fileC);
                            aVar2.getClass();
                            bVarJ = zd.a.h(strD10).j(jCurrentTimeMillis, strC2, z12);
                            c0Var = new c0<>(arrayList2);
                            eVar2 = bVarJ.f19415h;
                            if (eVar2 != null) {
                                throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                            }
                            yd.b.a aVar14 = new yd.b.a(bVarJ);
                            yd.h.a aVarL2 = eVar2.l();
                            aVarL2.f19471j = c0Var;
                            aVar14.f19423g = aVarL2.a();
                            bVarA = aVar14.a();
                            eVar3 = bVarA.f19415h;
                            if (eVar3 != null) {
                                break;
                                break;
                            }
                            if (z12) {
                                file3 = new File(dVar2.f4787e, eVar3.g());
                            } else {
                                file3 = new File(dVar2.d, eVar3.g());
                            }
                            ie.d dVar11 = zd.a.f19951a;
                            dVar11.getClass();
                            StringWriter stringWriter4 = new StringWriter();
                            dVar11.a(bVarA, stringWriter4);
                            be.c.e(file3, stringWriter4.toString());
                            break;
                            break;
                        }
                        file4 = (File) it2.next();
                        String strD11 = be.c.d(file4);
                        aVar2.getClass();
                        jsonReader = new JsonReader(new StringReader(strD11));
                        l lVarE2 = zd.a.e(jsonReader);
                        jsonReader.close();
                        arrayList2.add(lVarE2);
                        if (!z12) {
                            name = file4.getName();
                            if (name.startsWith("event")) {
                                z13 = false;
                            } else {
                                z13 = false;
                            }
                            if (!z13) {
                                break;
                            }
                        }
                        z12 = true;
                    }
                }
            }
            d.e(new File(file2, str10));
        }
        ((com.google.firebase.crashlytics.internal.settings.a) cVar.f4783c).b().f10393a.getClass();
        arrayListB = cVar.b();
        size2 = arrayListB.size();
        if (size2 <= 4) {
            return;
        }
        it = arrayListB.subList(4, size2).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public final void d(long j10) {
        try {
            d dVar = this.f8418g;
            String str = ".ae" + j10;
            dVar.getClass();
            if (new File(dVar.f4785b, str).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e4) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e4);
        }
    }

    public final boolean e(e eVar) throws Throwable {
        if (!Boolean.TRUE.equals(this.f8416e.d.get())) {
            throw new IllegalStateException("Not running on background worker thread as intended.");
        }
        c cVar = this.f8424m;
        if (cVar != null && cVar.f8432e.get()) {
            Log.w("FirebaseCrashlytics", "Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Finalizing previously open sessions.", null);
        }
        try {
            c(true, eVar);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Closed all previously open sessions.", null);
            }
            return true;
        } catch (Exception e4) {
            Log.e("FirebaseCrashlytics", "Unable to finalize previously open sessions.", e4);
            return false;
        }
    }

    public final String f() {
        be.c cVar = this.f8423l.f18578b;
        cVar.getClass();
        NavigableSet navigableSetDescendingSet = new TreeSet(d.f(cVar.f4782b.f4786c.list())).descendingSet();
        if (navigableSetDescendingSet.isEmpty()) {
            return null;
        }
        return (String) navigableSetDescendingSet.first();
    }

    @SuppressLint({"TaskMainThread"})
    public final zb.g g(zb.x xVar) {
        zb.x xVar2;
        zb.x xVarE;
        d dVar = this.f8423l.f18578b.f4782b;
        int i10 = 1;
        boolean z10 = (d.f(dVar.d.listFiles()).isEmpty() && d.f(dVar.f4787e.listFiles()).isEmpty() && d.f(dVar.f4788f.listFiles()).isEmpty()) ? false : true;
        h<Boolean> hVar = this.f8425n;
        if (!z10) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            hVar.d(Boolean.FALSE);
            return zb.j.e(null);
        }
        a0.b bVar = a0.b.O;
        bVar.w("Crash reports are available to be sent.");
        a0 a0Var = this.f8414b;
        if (a0Var.b()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Automatic data collection is enabled. Allowing upload.", null);
            }
            hVar.d(Boolean.FALSE);
            xVarE = zb.j.e(Boolean.TRUE);
        } else {
            bVar.h("Automatic data collection is disabled.");
            bVar.w("Notifying that unsent reports are available.");
            hVar.d(Boolean.TRUE);
            synchronized (a0Var.f18539c) {
                xVar2 = a0Var.d.f19910a;
            }
            a0.a aVar = new a0.a();
            xVar2.getClass();
            w wVar = zb.i.f19911a;
            zb.x xVar3 = new zb.x();
            xVar2.f19945b.a(new o(wVar, aVar, xVar3, i10));
            xVar2.u();
            bVar.h("Waiting for send/deleteUnsentReports to be called.");
            zb.x xVar4 = this.f8426o.f19910a;
            ExecutorService executorService = j0.f18581a;
            h hVar2 = new h();
            s6.b bVar2 = new s6.b(hVar2, 14);
            xVar3.q(bVar2);
            xVar4.q(bVar2);
            xVarE = hVar2.f19910a;
        }
        wd.o oVar = new wd.o(this, xVar);
        xVarE.getClass();
        w wVar2 = zb.i.f19911a;
        zb.x xVar5 = new zb.x();
        xVarE.f19945b.a(new o(wVar2, oVar, xVar5, i10));
        xVarE.u();
        return xVar5;
    }
}
