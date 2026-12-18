package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Debug;
import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Scanner;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class CommonUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f8405a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f8406b = -1;

    public enum Architecture {
        X86_32,
        X86_64,
        ARM_UNKNOWN,
        PPC,
        PPC64,
        ARMV6,
        ARMV7,
        UNKNOWN,
        ARMV7S,
        ARM64;


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final HashMap f8407a;

        static {
            Architecture architecture = X86_32;
            Architecture architecture2 = ARMV6;
            Architecture architecture3 = ARMV7;
            Architecture architecture4 = ARM64;
            HashMap map = new HashMap(4);
            f8407a = map;
            map.put("armeabi-v7a", architecture3);
            map.put("armeabi", architecture2);
            map.put("arm64-v8a", architecture4);
            map.put("x86", architecture);
        }

        public static Architecture getValue() {
            String str = Build.CPU_ABI;
            if (!TextUtils.isEmpty(str)) {
                Architecture architecture = (Architecture) f8407a.get(str.toLowerCase(Locale.US));
                return architecture == null ? UNKNOWN : architecture;
            }
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
            }
            return UNKNOWN;
        }
    }

    public static void a(Closeable closeable, String str) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e4) {
                Log.e("FirebaseCrashlytics", str, e4);
            }
        }
    }

    public static long b(int i10, String str, String str2) {
        return Long.parseLong(str.split(str2)[0].trim()) * ((long) i10);
    }

    public static String c(File file) throws Throwable {
        BufferedReader bufferedReader;
        String str = null;
        str = null;
        str = null;
        BufferedReader bufferedReader2 = null;
        if (file.exists()) {
            try {
                bufferedReader = new BufferedReader(new FileReader(file), 1024);
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            String[] strArrSplit = Pattern.compile("\\s*:\\s*").split(line, 2);
                            if (strArrSplit.length > 1 && strArrSplit[0].equals("MemTotal")) {
                                str = strArrSplit[1];
                                break;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader2 = bufferedReader;
                            a(bufferedReader2, "Failed to close system file reader.");
                            throw th;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        Log.e("FirebaseCrashlytics", "Error parsing " + file, e);
                    }
                }
            } catch (Exception e10) {
                e = e10;
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                a(bufferedReader2, "Failed to close system file reader.");
                throw th;
            }
            a(bufferedReader, "Failed to close system file reader.");
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    public static int d() {
        boolean zI = i();
        ?? r0 = zI;
        if (j()) {
            r0 = (zI ? 1 : 0) | 2;
        }
        return Debug.isDebuggerConnected() || Debug.waitingForDebugger() ? r0 | 4 : r0;
    }

    public static String e(Context context) {
        int iF = f(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (iF == 0) {
            iF = f(context, "com.crashlytics.android.build_id", "string");
        }
        if (iF != 0) {
            return context.getResources().getString(iF);
        }
        return null;
    }

    public static int f(Context context, String str, String str2) {
        String resourcePackageName;
        Resources resources = context.getResources();
        int i10 = context.getApplicationContext().getApplicationInfo().icon;
        if (i10 > 0) {
            try {
                resourcePackageName = context.getResources().getResourcePackageName(i10);
                if ("android".equals(resourcePackageName)) {
                    resourcePackageName = context.getPackageName();
                }
            } catch (Resources.NotFoundException unused) {
                resourcePackageName = context.getPackageName();
            }
        } else {
            resourcePackageName = context.getPackageName();
        }
        return resources.getIdentifier(str, str2, resourcePackageName);
    }

    public static synchronized long g() {
        long jB;
        if (f8406b == -1) {
            String strC = c(new File("/proc/meminfo"));
            if (TextUtils.isEmpty(strC)) {
                jB = 0;
                f8406b = jB;
            } else {
                String upperCase = strC.toUpperCase(Locale.US);
                try {
                    if (upperCase.endsWith("KB")) {
                        jB = b(1024, upperCase, "KB");
                    } else if (upperCase.endsWith("MB")) {
                        jB = b(1048576, upperCase, "MB");
                    } else if (upperCase.endsWith("GB")) {
                        jB = b(1073741824, upperCase, "GB");
                    } else {
                        Log.w("FirebaseCrashlytics", "Unexpected meminfo format while computing RAM: ".concat(upperCase), null);
                        jB = 0;
                    }
                } catch (NumberFormatException e4) {
                    Log.e("FirebaseCrashlytics", "Unexpected meminfo format while computing RAM: " + upperCase, e4);
                }
                f8406b = jB;
            }
            throw th;
        }
        return f8406b;
    }

    public static String h(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            int i11 = bArr[i10] & 255;
            int i12 = i10 * 2;
            char[] cArr2 = f8405a;
            cArr[i12] = cArr2[i11 >>> 4];
            cArr[i12 + 1] = cArr2[i11 & 15];
        }
        return new String(cArr);
    }

    public static boolean i() {
        if (!Build.PRODUCT.contains("sdk")) {
            String str = Build.HARDWARE;
            if (!str.contains("goldfish") && !str.contains("ranchu")) {
                return false;
            }
        }
        return true;
    }

    public static boolean j() {
        boolean zI = i();
        String str = Build.TAGS;
        if ((zI || str == null || !str.contains("test-keys")) && !new File("/system/app/Superuser.apk").exists()) {
            return !zI && new File("/system/xbin/su").exists();
        }
        return true;
    }

    public static String k(String str) {
        byte[] bytes = str.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bytes);
            return h(messageDigest.digest());
        } catch (NoSuchAlgorithmException e4) {
            Log.e("FirebaseCrashlytics", "Could not create hashing algorithm: SHA-1, returning empty string.", e4);
            return "";
        }
    }

    public static String l(FileInputStream fileInputStream) {
        Scanner scannerUseDelimiter = new Scanner(fileInputStream).useDelimiter("\\A");
        return scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
    }
}
