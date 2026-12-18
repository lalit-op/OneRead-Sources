package com.drojian.pdfscanner.loglib;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Calendar;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.scheduling.a;
import kotlinx.coroutines.scheduling.b;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: classes.dex */
public final class LogFileHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f5683a = true;

    public static final String a() {
        Calendar calendar = Calendar.getInstance();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(calendar.get(1));
        sb2.append('-');
        sb2.append(calendar.get(2) + 1);
        sb2.append('-');
        sb2.append(calendar.get(5));
        sb2.append(' ');
        sb2.append(calendar.get(11));
        sb2.append(':');
        sb2.append(calendar.get(12));
        sb2.append(':');
        sb2.append(calendar.get(13));
        return sb2.toString();
    }

    public static void b(Context context) throws IOException {
        Throwable th2;
        FileInputStream fileInputStream;
        File file = new File(d(context).concat("/crash.log"));
        if (!file.exists()) {
            file.createNewFile();
            return;
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                if (fileInputStream.available() / 1024 > 5000) {
                    file.delete();
                    file.createNewFile();
                }
            } catch (Throwable th3) {
                th2 = th3;
                try {
                    th2.printStackTrace();
                } finally {
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                }
            }
        } catch (Throwable th4) {
            th2 = th4;
            fileInputStream = null;
        }
    }

    public static File c(Context context) {
        f.f(context, "context");
        try {
            b(context);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return new File(d(context).concat("/crash.log"));
    }

    public static String d(Context context) {
        File file = new File(context.getApplicationContext().getCacheDir().getAbsolutePath() + "/crash/");
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath = file.getAbsolutePath();
        f.e(absolutePath, "file.absolutePath");
        return absolutePath;
    }

    public static void e(Context context, String content) {
        f.f(context, "context");
        f.f(content, "content");
        if (f5683a) {
            a aVar = a0.f13540b;
            LogFileHelper$logToFile$1 logFileHelper$logToFile$1 = new LogFileHelper$logToFile$1(content, context, null);
            CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
            CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar, true);
            b bVar = a0.f13539a;
            if (coroutineContextA != bVar && coroutineContextA.get(d.a.f13502a) == null) {
                coroutineContextA = coroutineContextA.plus(bVar);
            }
            CoroutineContext.a s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, logFileHelper$logToFile$1) : new z0(coroutineContextA, true);
            coroutineStart.invoke(logFileHelper$logToFile$1, s0Var, s0Var);
        }
    }
}
