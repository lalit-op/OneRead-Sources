package com.google.firebase.crashlytics.ndk;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;
import yd.d0;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final Charset d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f8446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final be.d f8447c;

    public a(Context context, e eVar, be.d dVar) {
        this.f8445a = context;
        this.f8446b = eVar;
        this.f8447c = dVar;
    }

    public static String a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream2);
                    try {
                        gZIPOutputStream.write(byteArray);
                        gZIPOutputStream.finish();
                        String strEncodeToString = Base64.getEncoder().encodeToString(byteArrayOutputStream2.toByteArray());
                        gZIPOutputStream.close();
                        byteArrayOutputStream2.close();
                        return strEncodeToString;
                    } catch (Throwable th2) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    public static File c(File file, String str) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.getName().endsWith(str)) {
                return file2;
            }
        }
        return null;
    }

    public static void g(be.d dVar, String str, String str2, String str3) throws Throwable {
        File file = new File(dVar.b(str), str3);
        BufferedWriter bufferedWriter = null;
        try {
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), d));
            try {
                bufferedWriter2.write(str2);
                CommonUtils.a(bufferedWriter2, "Failed to close " + file);
            } catch (IOException unused) {
                bufferedWriter = bufferedWriter2;
                CommonUtils.a(bufferedWriter, "Failed to close " + file);
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter = bufferedWriter2;
                CommonUtils.a(bufferedWriter, "Failed to close " + file);
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final f b(String str) {
        be.d dVar = this.f8447c;
        File fileB = dVar.b(str);
        File file = new File(fileB, "pending");
        String str2 = "Minidump directory: " + file.getAbsolutePath();
        yd.c cVarA = null;
        String strA = null;
        cVarA = null;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str2, null);
        }
        File fileC = c(file, ".dmp");
        String strConcat = "Minidump file ".concat((fileC == null || !fileC.exists()) ? "does not exist" : "exists");
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", strConcat, null);
        }
        f.a aVar = new f.a();
        if (fileB.exists() && file.exists()) {
            File fileC2 = c(file, ".dmp");
            if (Build.VERSION.SDK_INT >= 31) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f8445a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                long jLastModified = dVar.c(str, "start-time").lastModified();
                ArrayList arrayList = new ArrayList();
                for (ApplicationExitInfo applicationExitInfo : historicalProcessExitReasons) {
                    if (applicationExitInfo.getReason() == 5 && applicationExitInfo.getTimestamp() >= jLastModified) {
                        arrayList.add(applicationExitInfo);
                    }
                }
                if (!arrayList.isEmpty()) {
                    ApplicationExitInfo applicationExitInfo2 = (ApplicationExitInfo) arrayList.get(0);
                    yd.c.a aVar2 = new yd.c.a();
                    aVar2.d = Integer.valueOf(applicationExitInfo2.getImportance());
                    aVar2.b(applicationExitInfo2.getProcessName());
                    aVar2.f19437c = Integer.valueOf(applicationExitInfo2.getReason());
                    aVar2.f19440g = Long.valueOf(applicationExitInfo2.getTimestamp());
                    aVar2.f19435a = Integer.valueOf(applicationExitInfo2.getPid());
                    aVar2.f19438e = Long.valueOf(applicationExitInfo2.getPss());
                    aVar2.f19439f = Long.valueOf(applicationExitInfo2.getRss());
                    try {
                        strA = a(applicationExitInfo2.getTraceInputStream());
                    } catch (IOException unused) {
                        Log.w("FirebaseCrashlytics", "Failed to get input stream from ApplicationExitInfo", null);
                    }
                    aVar2.f19441h = strA;
                    cVarA = aVar2.a();
                }
            }
            aVar.f8460a = new f.b(fileC2, cVarA);
            aVar.f8461b = c(fileB, ".device_info");
            aVar.f8462c = new File(fileB, "session.json");
            aVar.d = new File(fileB, "app.json");
            aVar.f8463e = new File(fileB, "device.json");
            aVar.f8464f = new File(fileB, "os.json");
        }
        return new f(aVar);
    }

    public final void d(String str, String str2, long j10) throws Throwable {
        HashMap map = new HashMap();
        map.put("session_id", str);
        map.put("generator", str2);
        map.put("started_at_seconds", Long.valueOf(j10));
        g(this.f8447c, str, new JSONObject(map).toString(), "session.json");
    }

    public final void e(String str, d0.a aVar) throws Throwable {
        String strA = aVar.a();
        String strE = aVar.e();
        String strF = aVar.f();
        String strD = aVar.d();
        int iB = aVar.b();
        td.c cVarC = aVar.c();
        if (cVarC.f16304b == null) {
            cVarC.f16304b = new td.c.a(cVarC);
        }
        String str2 = cVarC.f16304b.f16305a;
        td.c cVarC2 = aVar.c();
        if (cVarC2.f16304b == null) {
            cVarC2.f16304b = new td.c.a(cVarC2);
        }
        String str3 = cVarC2.f16304b.f16306b;
        HashMap map = new HashMap();
        map.put("app_identifier", strA);
        map.put("version_code", strE);
        map.put("version_name", strF);
        map.put("install_uuid", strD);
        map.put("delivery_mechanism", Integer.valueOf(iB));
        if (str2 == null) {
            str2 = "";
        }
        map.put("development_platform", str2);
        if (str3 == null) {
            str3 = "";
        }
        map.put("development_platform_version", str3);
        g(this.f8447c, str, new JSONObject(map).toString(), "app.json");
    }

    public final void f(String str, d0.b bVar) throws Throwable {
        int iA = bVar.a();
        String strF = bVar.f();
        int iB = bVar.b();
        long jI = bVar.i();
        long jC = bVar.c();
        boolean zD = bVar.d();
        int iH = bVar.h();
        String strE = bVar.e();
        String strG = bVar.g();
        HashMap map = new HashMap();
        map.put("arch", Integer.valueOf(iA));
        map.put("build_model", strF);
        map.put("available_processors", Integer.valueOf(iB));
        map.put("total_ram", Long.valueOf(jI));
        map.put("disk_space", Long.valueOf(jC));
        map.put("is_emulator", Boolean.valueOf(zD));
        map.put("state", Integer.valueOf(iH));
        map.put("build_manufacturer", strE);
        map.put("build_product", strG);
        g(this.f8447c, str, new JSONObject(map).toString(), "device.json");
    }

    public final void h(String str, d0.c cVar) throws Throwable {
        String strC = cVar.c();
        String strB = cVar.b();
        boolean zA = cVar.a();
        HashMap map = new HashMap();
        map.put("version", strC);
        map.put("build_version", strB);
        map.put("is_rooted", Boolean.valueOf(zA));
        g(this.f8447c, str, new JSONObject(map).toString(), "os.json");
    }
}
