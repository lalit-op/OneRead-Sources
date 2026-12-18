package wg;

import android.os.StatFs;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b f18654a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f18655b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f18656c = -1;
    public static long d = -1;

    public static long a(int i10, String str, String str2) {
        return Long.parseLong(str.split(str2)[0].trim()) * ((long) i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v6 */
    public static String b(File file) throws Throwable {
        BufferedReader bufferedReader;
        ?? Exists = file.exists();
        String str = null;
        str = null;
        str = null;
        str = null;
        ?? r3 = 0;
        try {
            if (Exists != 0) {
                try {
                    bufferedReader = new BufferedReader(new FileReader(file), 1024);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            Exists = bufferedReader;
                            if (line == null) {
                                break;
                            }
                            String[] strArrSplit = Pattern.compile("\\s*:\\s*").split(line, 2);
                            if (strArrSplit.length > 1 && strArrSplit[0].equals("MemTotal")) {
                                str = strArrSplit[1];
                                Exists = bufferedReader;
                                break;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            fd.b.C().getClass();
                            fd.b.Q(e);
                            Exists = bufferedReader;
                            if (bufferedReader != null) {
                                break;
                            }
                            return str;
                        }
                    }
                } catch (Exception e10) {
                    e = e10;
                    bufferedReader = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (r3 != 0) {
                        try {
                            r3.close();
                        } catch (IOException e11) {
                            fd.b.C().getClass();
                            fd.b.Q(e11);
                        }
                    }
                    throw th;
                }
                try {
                    Exists.close();
                } catch (IOException e12) {
                    fd.b.C().getClass();
                    fd.b.Q(e12);
                }
            }
            return str;
        } catch (Throwable th3) {
            th = th3;
            r3 = Exists;
        }
    }

    public static synchronized b c() {
        if (f18654a == null) {
            f18654a = new b();
        }
        return f18654a;
    }

    public static float d(String str) {
        try {
            StatFs statFs = new StatFs(str);
            float freeBlocks = ((((long) statFs.getFreeBlocks()) * ((long) statFs.getBlockSize())) / 1024) / 1024.0f;
            if (freeBlocks > 0.0f) {
                return freeBlocks;
            }
            return 100.0f;
        } catch (Error e4) {
            e4.printStackTrace();
            return 100.0f;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 100.0f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x005e -> B:21:0x0060). Please report as a decompilation issue!!! */
    public final synchronized long e() {
        long jA;
        if (d == -1) {
            String strB = b(new File("/proc/meminfo"));
            if (TextUtils.isEmpty(strB)) {
                jA = 0;
                d = jA;
            } else {
                String upperCase = strB.toUpperCase(Locale.US);
                try {
                    if (upperCase.endsWith("KB")) {
                        jA = a(1024, upperCase, "KB");
                    } else if (upperCase.endsWith("MB")) {
                        jA = a(1048576, upperCase, "MB");
                    } else if (upperCase.endsWith("GB")) {
                        jA = a(1073741824, upperCase, "GB");
                    } else {
                        jA = 0;
                    }
                } catch (NumberFormatException e4) {
                    fd.b.C().getClass();
                    fd.b.Q(e4);
                }
                d = jA;
            }
            throw th;
        }
        return d;
    }
}
