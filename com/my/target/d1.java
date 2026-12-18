package com.my.target;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import com.google.ads.ADRequestList;
import com.my.target.common.MyTargetVersion;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class d1 extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile String f8933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f8934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8935c = false;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f8936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f8937b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f8938c;
        public final String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f8939e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f8940f;

        public a(String str, String str2, String str3, String str4, String str5, String str6) {
            this.f8936a = str;
            this.f8937b = str2;
            this.f8938c = str3;
            this.d = str4;
            this.f8939e = str5;
            this.f8940f = str6;
        }

        public static a a(String str, String str2, String str3, String str4, String str5, String str6) {
            return new a(str, str2, str3, str4, str5, str6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        addParam("rooted", String.valueOf(b() ? 1 : 0));
    }

    public a a() {
        return this.f8934b;
    }

    public final void a(Context context) {
        File filesDir = context.getFilesDir();
        if (filesDir == null) {
            return;
        }
        long totalSpace = filesDir.getTotalSpace();
        long freeSpace = filesDir.getFreeSpace();
        addParam("mm_tt", String.valueOf(totalSpace));
        addParam("mm_av", String.valueOf(freeSpace));
    }

    public final void b(Context context) {
        List<InputMethodInfo> enabledInputMethodList;
        InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
        if (inputMethodManager == null || (enabledInputMethodList = inputMethodManager.getEnabledInputMethodList()) == null) {
            return;
        }
        Iterator<InputMethodInfo> it = enabledInputMethodList.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            List<InputMethodSubtype> enabledInputMethodSubtypeList = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true);
            if (enabledInputMethodSubtypeList != null) {
                for (InputMethodSubtype inputMethodSubtype : enabledInputMethodSubtypeList) {
                    if ("keyboard".equals(inputMethodSubtype.getMode())) {
                        String locale = inputMethodSubtype.getLocale();
                        if (!TextUtils.isEmpty(locale)) {
                            if (hashSet == null) {
                                hashSet = new HashSet();
                            }
                            hashSet.add(locale.split("_", 2)[0]);
                        }
                    }
                }
            }
        }
        if (hashSet == null || hashSet.isEmpty()) {
            return;
        }
        String strJoin = TextUtils.join(",", hashSet);
        if (TextUtils.isEmpty(strJoin)) {
            return;
        }
        addParam("kb_lang", strJoin);
    }

    /* JADX WARN: Code duplicated, block: B:83:0x00a7 A[EXC_TOP_SPLITTER, PHI: r0 r7
  0x00a7: PHI (r0v15 boolean) = (r0v16 boolean), (r0v13 boolean) binds: [B:45:0x00a5, B:42:0x00a0] A[DONT_GENERATE, DONT_INLINE]
  0x00a7: PHI (r7v9 java.lang.Process) = (r7v10 java.lang.Process), (r7v11 java.lang.Process) binds: [B:45:0x00a5, B:42:0x00a0] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00aa A[SYNTHETIC] */
    public boolean b() {
        Process processExec;
        BufferedReader bufferedReader;
        String str = Build.TAGS;
        boolean z10 = str != null && str.contains("test-keys");
        if (!z10) {
            String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};
            for (int i10 = 0; i10 < 10; i10++) {
                if (new File(strArr[i10]).exists()) {
                    z10 = true;
                    break;
                }
            }
        }
        BufferedReader bufferedReader2 = null;
        if (!z10) {
            Runtime runtime = Runtime.getRuntime();
            String[] strArr2 = {"/system/xbin/which su", "/system/bin/which su", "which su"};
            for (int i11 = 0; i11 < 3; i11++) {
                try {
                    processExec = runtime.exec(strArr2[i11]);
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb2.append(line);
                            }
                            processExec.destroy();
                            if (TextUtils.isEmpty(sb2.toString())) {
                                try {
                                    bufferedReader.close();
                                    if (processExec != null) {
                                        processExec.destroy();
                                    }
                                } catch (Throwable unused) {
                                    if (processExec != null) {
                                    }
                                }
                            } else {
                                try {
                                    bufferedReader.close();
                                    try {
                                        processExec.destroy();
                                    } catch (Throwable unused2) {
                                    }
                                    z10 = true;
                                    break;
                                } catch (Throwable unused3) {
                                    z10 = true;
                                    if (processExec != null) {
                                        try {
                                            processExec.destroy();
                                        } catch (Throwable unused4) {
                                        }
                                    }
                                }
                            }
                        } catch (Throwable unused5) {
                            if (bufferedReader != null) {
                            }
                            if (processExec != null) {
                                processExec.destroy();
                            }
                        }
                    } catch (Throwable unused6) {
                        bufferedReader = null;
                    }
                } catch (Throwable unused7) {
                    processExec = null;
                }
                if (processExec != null) {
                    processExec.destroy();
                }
            }
        }
        if (!z10) {
            try {
                try {
                    BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(new FileInputStream(String.format(Locale.US, "/proc/%d/mounts", Integer.valueOf(Process.myPid())))));
                    try {
                        String[] strArr3 = {"/sbin/.magisk/", "/sbin/.core/mirror", "/sbin/.core/img", "/sbin/.core/db-0/magisk.db"};
                        while (true) {
                            String line2 = bufferedReader3.readLine();
                            if (line2 == null) {
                                break;
                            }
                            for (int i12 = 0; i12 < 4; i12++) {
                                if (line2.contains(strArr3[i12])) {
                                    z10 = true;
                                    break;
                                }
                            }
                        }
                        bufferedReader3.close();
                    } catch (Throwable unused8) {
                        bufferedReader2 = bufferedReader3;
                        if (bufferedReader2 != null) {
                            bufferedReader2.close();
                        }
                        return z10;
                    }
                } catch (Throwable unused9) {
                }
            } catch (Throwable unused10) {
            }
        }
        return z10;
    }

    public final void c(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return;
        }
        addParam("rs", audioManager.getRingerMode() == 2 ? "1" : "0");
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0166 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e2 A[Catch: all -> 0x0287, TryCatch #3 {, blocks: (B:4:0x0007, B:8:0x000d, B:19:0x0090, B:37:0x00d8, B:39:0x00e2, B:41:0x00f1, B:43:0x00f8, B:45:0x0102, B:47:0x010b, B:52:0x012d, B:54:0x0137, B:58:0x013e, B:66:0x0161, B:80:0x01a6, B:81:0x023d, B:83:0x0243, B:84:0x0272, B:18:0x007d), top: B:103:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f1 A[Catch: all -> 0x0287, TryCatch #3 {, blocks: (B:4:0x0007, B:8:0x000d, B:19:0x0090, B:37:0x00d8, B:39:0x00e2, B:41:0x00f1, B:43:0x00f8, B:45:0x0102, B:47:0x010b, B:52:0x012d, B:54:0x0137, B:58:0x013e, B:66:0x0161, B:80:0x01a6, B:81:0x023d, B:83:0x0243, B:84:0x0272, B:18:0x007d), top: B:103:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:45:0x0102 A[Catch: all -> 0x0287, TryCatch #3 {, blocks: (B:4:0x0007, B:8:0x000d, B:19:0x0090, B:37:0x00d8, B:39:0x00e2, B:41:0x00f1, B:43:0x00f8, B:45:0x0102, B:47:0x010b, B:52:0x012d, B:54:0x0137, B:58:0x013e, B:66:0x0161, B:80:0x01a6, B:81:0x023d, B:83:0x0243, B:84:0x0272, B:18:0x007d), top: B:103:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x010b A[Catch: all -> 0x0287, TryCatch #3 {, blocks: (B:4:0x0007, B:8:0x000d, B:19:0x0090, B:37:0x00d8, B:39:0x00e2, B:41:0x00f1, B:43:0x00f8, B:45:0x0102, B:47:0x010b, B:52:0x012d, B:54:0x0137, B:58:0x013e, B:66:0x0161, B:80:0x01a6, B:81:0x023d, B:83:0x0243, B:84:0x0272, B:18:0x007d), top: B:103:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x011e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0123  */
    /* JADX WARN: Code duplicated, block: B:54:0x0137 A[Catch: all -> 0x0287, TryCatch #3 {, blocks: (B:4:0x0007, B:8:0x000d, B:19:0x0090, B:37:0x00d8, B:39:0x00e2, B:41:0x00f1, B:43:0x00f8, B:45:0x0102, B:47:0x010b, B:52:0x012d, B:54:0x0137, B:58:0x013e, B:66:0x0161, B:80:0x01a6, B:81:0x023d, B:83:0x0243, B:84:0x0272, B:18:0x007d), top: B:103:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x013c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0155  */
    /* JADX WARN: Code duplicated, block: B:61:0x0157  */
    /* JADX WARN: Code duplicated, block: B:64:0x015c  */
    /* JADX WARN: Code duplicated, block: B:65:0x015f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0170  */
    /* JADX WARN: Code duplicated, block: B:71:0x0173  */
    /* JADX WARN: Code duplicated, block: B:75:0x0181 A[Catch: all -> 0x0188, TRY_LEAVE, TryCatch #4 {all -> 0x0188, blocks: (B:73:0x0178, B:75:0x0181), top: B:105:0x0178 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0243 A[Catch: all -> 0x0287, LOOP:0: B:81:0x023d->B:83:0x0243, LOOP_END, TryCatch #3 {, blocks: (B:4:0x0007, B:8:0x000d, B:19:0x0090, B:37:0x00d8, B:39:0x00e2, B:41:0x00f1, B:43:0x00f8, B:45:0x0102, B:47:0x010b, B:52:0x012d, B:54:0x0137, B:58:0x013e, B:66:0x0161, B:80:0x01a6, B:81:0x023d, B:83:0x0243, B:84:0x0272, B:18:0x007d), top: B:103:0x0007 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:83:0x0243, please report this as an issue */
    @Override // com.my.target.i1
    @SuppressLint({"HardwareIds"})
    public synchronized void collectData(Context context) {
        String str;
        String str2;
        PackageManager packageManager;
        String str3;
        String str4;
        String str5;
        TelephonyManager telephonyManager;
        String str6;
        String str7;
        String str8;
        int i10;
        int i11;
        boolean z10;
        String str9;
        PackageInfo packageInfo;
        String str10;
        String networkOperatorName;
        String simOperator;
        PackageManager packageManager2;
        if (this.f8935c) {
            return;
        }
        c9.a("DeviceParamsDataProvider: Collect application info...");
        String str11 = Build.DEVICE;
        String str12 = Build.MANUFACTURER;
        String str13 = Build.MODEL;
        String str14 = Build.VERSION.RELEASE;
        String packageName = context.getPackageName();
        String language = Locale.getDefault().getLanguage();
        String language2 = context.getResources().getConfiguration().locale.getLanguage();
        String networkOperator = "";
        int iB = d9.b();
        float fA = d9.a();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        TimeZone timeZone = TimeZone.getDefault();
        String string = "";
        try {
            StringBuilder sb2 = new StringBuilder();
            str = "";
            str2 = "";
            try {
                sb2.append(timeZone.getDisplayName(false, 0));
                sb2.append(" ");
                sb2.append(timeZone.getID());
                string = sb2.toString();
            } catch (Throwable th2) {
                th = th2;
                c9.b("DeviceParamsDataProvider: Timezone name error - " + th.getMessage());
            }
        } catch (Throwable th3) {
            th = th3;
            str = "";
            str2 = "";
        }
        String str15 = string;
        z.b(new a.d(this, 16));
        try {
            try {
                PackageManager packageManager3 = context.getPackageManager();
                try {
                    PackageInfo packageInfo2 = packageManager3.getPackageInfo(packageName, 0);
                    str3 = packageInfo2.versionName;
                    try {
                        packageManager2 = packageManager3;
                        try {
                            String string2 = Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfo2.getLongVersionCode()) : Integer.toString(packageInfo2.versionCode);
                            packageManager = packageManager2;
                            str4 = str3;
                            str5 = string2;
                        } catch (Throwable unused) {
                            packageManager = packageManager2;
                            str4 = str3;
                            str5 = str;
                        }
                    } catch (Throwable unused2) {
                        packageManager2 = packageManager3;
                    }
                } catch (Throwable unused3) {
                    packageManager = packageManager3;
                    str3 = "";
                    str4 = str3;
                    str5 = str;
                    telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    if (telephonyManager != null) {
                        networkOperatorName = telephonyManager.getNetworkOperatorName();
                        if (telephonyManager.getSimState() == 5) {
                            simOperator = telephonyManager.getSimOperator();
                        } else {
                            simOperator = "";
                        }
                        networkOperator = telephonyManager.getNetworkOperator();
                        if (!TextUtils.isEmpty(networkOperator)) {
                            str6 = simOperator;
                            if (networkOperator.length() > 3) {
                                String strSubstring = networkOperator.substring(3);
                                String strSubstring2 = networkOperator.substring(0, 3);
                                networkOperator = strSubstring;
                                str7 = networkOperatorName;
                                str8 = strSubstring2;
                            }
                            DisplayMetrics displayMetricsA = d9.a(context);
                            String str16 = str7;
                            i10 = displayMetricsA.widthPixels;
                            if (i10 > 0) {
                                i10 = 0;
                                i11 = 0;
                            } else {
                                i10 = 0;
                                i11 = 0;
                            }
                            String str17 = networkOperator;
                            int i12 = i11;
                            int i13 = i10;
                            if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                str9 = "1";
                            } else {
                                str9 = "0";
                            }
                            addParam("dkm", str9);
                            if (packageManager != null) {
                                try {
                                    if (packageManager.hasSystemFeature("android.hardware.touchscreen")) {
                                        str10 = "1";
                                    } else {
                                        str10 = "0";
                                    }
                                    addParam("tscr", str10);
                                } catch (Throwable unused4) {
                                }
                                try {
                                    packageInfo = packageManager.getPackageInfo("com.google.android.webview", 0);
                                    if (packageInfo != null) {
                                        addParam("swvv", packageInfo.versionName);
                                    }
                                } catch (Throwable unused5) {
                                }
                            }
                            addParam("uimd", String.valueOf(((UiModeManager) context.getSystemService("uimode")).getCurrentModeType()));
                            a(context);
                            c(context);
                            b(context);
                            addParam("device", str11);
                            addParam("os", "Android");
                            addParam("manufacture", str12);
                            addParam("osver", str14);
                            addParam("app", packageName);
                            addParam("appver", str4);
                            addParam("appbuild", str5);
                            addParam("lang", language);
                            addParam("app_lang", language2);
                            addParam("sim_loc", str8);
                            addParam("euname", str13);
                            addParam("w", String.valueOf(i13));
                            addParam(ADRequestList.ORDER_H, String.valueOf(i12));
                            addParam("dpi", String.valueOf(iB));
                            addParam("density", String.valueOf(fA));
                            addParam("operator_id", str17);
                            addParam("operator_name", str16);
                            addParam("sim_operator_id", str6);
                            addParam("timezone", str15);
                            addParam("instance_id", d(context));
                            addParam("btms", String.valueOf(jElapsedRealtime));
                            for (Map.Entry<String, String> entry : getMap().entrySet()) {
                                c9.a("DeviceParamsDataProvider: " + entry.getKey() + " = " + entry.getValue());
                            }
                            this.f8934b = a.a(this.f8933a, "Android", str14, packageName, str4, MyTargetVersion.VERSION);
                            this.f8935c = true;
                            c9.a("DeviceParamsDataProvider: Collected");
                        }
                        str6 = simOperator;
                        str7 = networkOperatorName;
                    } else {
                        str6 = "";
                        str7 = str2;
                    }
                    str8 = "";
                    DisplayMetrics displayMetricsA2 = d9.a(context);
                    String str18 = str7;
                    i10 = displayMetricsA2.widthPixels;
                    if (i10 > 0) {
                        i10 = 0;
                        i11 = 0;
                    } else {
                        i10 = 0;
                        i11 = 0;
                    }
                    String str19 = networkOperator;
                    int i14 = i11;
                    int i15 = i10;
                    if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        str9 = "1";
                    } else {
                        str9 = "0";
                    }
                    addParam("dkm", str9);
                    if (packageManager != null) {
                        if (packageManager.hasSystemFeature("android.hardware.touchscreen")) {
                            str10 = "1";
                        } else {
                            str10 = "0";
                        }
                        addParam("tscr", str10);
                        packageInfo = packageManager.getPackageInfo("com.google.android.webview", 0);
                        if (packageInfo != null) {
                            addParam("swvv", packageInfo.versionName);
                        }
                    }
                    addParam("uimd", String.valueOf(((UiModeManager) context.getSystemService("uimode")).getCurrentModeType()));
                    a(context);
                    c(context);
                    b(context);
                    addParam("device", str11);
                    addParam("os", "Android");
                    addParam("manufacture", str12);
                    addParam("osver", str14);
                    addParam("app", packageName);
                    addParam("appver", str4);
                    addParam("appbuild", str5);
                    addParam("lang", language);
                    addParam("app_lang", language2);
                    addParam("sim_loc", str8);
                    addParam("euname", str13);
                    addParam("w", String.valueOf(i15));
                    addParam(ADRequestList.ORDER_H, String.valueOf(i14));
                    addParam("dpi", String.valueOf(iB));
                    addParam("density", String.valueOf(fA));
                    addParam("operator_id", str19);
                    addParam("operator_name", str18);
                    addParam("sim_operator_id", str6);
                    addParam("timezone", str15);
                    addParam("instance_id", d(context));
                    addParam("btms", String.valueOf(jElapsedRealtime));
                    while (r0.hasNext()) {
                        c9.a("DeviceParamsDataProvider: " + entry.getKey() + " = " + entry.getValue());
                    }
                    this.f8934b = a.a(this.f8933a, "Android", str14, packageName, str4, MyTargetVersion.VERSION);
                    this.f8935c = true;
                    c9.a("DeviceParamsDataProvider: Collected");
                }
            } catch (Throwable unused6) {
                packageManager = null;
            }
            try {
                try {
                    try {
                        if (telephonyManager != null) {
                            networkOperatorName = telephonyManager.getNetworkOperatorName();
                            if (telephonyManager.getSimState() == 5) {
                                simOperator = telephonyManager.getSimOperator();
                            } else {
                                simOperator = "";
                            }
                            networkOperator = telephonyManager.getNetworkOperator();
                            if (!TextUtils.isEmpty(networkOperator)) {
                                str6 = simOperator;
                                if (networkOperator.length() > 3) {
                                    String strSubstring3 = networkOperator.substring(3);
                                    String strSubstring4 = networkOperator.substring(0, 3);
                                    networkOperator = strSubstring3;
                                    str7 = networkOperatorName;
                                    str8 = strSubstring4;
                                }
                                DisplayMetrics displayMetricsA3 = d9.a(context);
                                String str110 = str7;
                                i10 = displayMetricsA3.widthPixels;
                                if (i10 > 0 || (i11 = displayMetricsA3.heightPixels) <= 0) {
                                    i10 = 0;
                                    i11 = 0;
                                }
                                String str111 = networkOperator;
                                int i16 = i11;
                                int i17 = i10;
                                if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (z10) {
                                    str9 = "1";
                                } else {
                                    str9 = "0";
                                }
                                addParam("dkm", str9);
                                if (packageManager != null) {
                                    if (packageManager.hasSystemFeature("android.hardware.touchscreen")) {
                                        str10 = "1";
                                    } else {
                                        str10 = "0";
                                    }
                                    addParam("tscr", str10);
                                    packageInfo = packageManager.getPackageInfo("com.google.android.webview", 0);
                                    if (packageInfo != null) {
                                        addParam("swvv", packageInfo.versionName);
                                    }
                                }
                                addParam("uimd", String.valueOf(((UiModeManager) context.getSystemService("uimode")).getCurrentModeType()));
                                a(context);
                                c(context);
                                b(context);
                                addParam("device", str11);
                                addParam("os", "Android");
                                addParam("manufacture", str12);
                                addParam("osver", str14);
                                addParam("app", packageName);
                                addParam("appver", str4);
                                addParam("appbuild", str5);
                                addParam("lang", language);
                                addParam("app_lang", language2);
                                addParam("sim_loc", str8);
                                addParam("euname", str13);
                                addParam("w", String.valueOf(i17));
                                addParam(ADRequestList.ORDER_H, String.valueOf(i16));
                                addParam("dpi", String.valueOf(iB));
                                addParam("density", String.valueOf(fA));
                                addParam("operator_id", str111);
                                addParam("operator_name", str110);
                                addParam("sim_operator_id", str6);
                                addParam("timezone", str15);
                                addParam("instance_id", d(context));
                                addParam("btms", String.valueOf(jElapsedRealtime));
                                while (r0.hasNext()) {
                                    c9.a("DeviceParamsDataProvider: " + entry.getKey() + " = " + entry.getValue());
                                }
                                this.f8934b = a.a(this.f8933a, "Android", str14, packageName, str4, MyTargetVersion.VERSION);
                                this.f8935c = true;
                                c9.a("DeviceParamsDataProvider: Collected");
                            }
                            str6 = simOperator;
                            str7 = networkOperatorName;
                        } else {
                            str6 = "";
                            str7 = str2;
                        }
                        a(context);
                    } catch (Throwable unused7) {
                    }
                    c(context);
                } catch (Throwable unused8) {
                }
                b(context);
            } catch (Throwable unused9) {
            }
            addParam("uimd", String.valueOf(((UiModeManager) context.getSystemService("uimode")).getCurrentModeType()));
        } catch (Throwable unused10) {
        }
        telephonyManager = (TelephonyManager) context.getSystemService("phone");
        str8 = "";
        DisplayMetrics displayMetricsA4 = d9.a(context);
        String str112 = str7;
        i10 = displayMetricsA4.widthPixels;
        if (i10 > 0) {
            i10 = 0;
            i11 = 0;
        } else {
            i10 = 0;
            i11 = 0;
        }
        String str113 = networkOperator;
        int i18 = i11;
        int i19 = i10;
        if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            str9 = "1";
        } else {
            str9 = "0";
        }
        addParam("dkm", str9);
        if (packageManager != null) {
            if (packageManager.hasSystemFeature("android.hardware.touchscreen")) {
                str10 = "1";
            } else {
                str10 = "0";
            }
            addParam("tscr", str10);
            packageInfo = packageManager.getPackageInfo("com.google.android.webview", 0);
            if (packageInfo != null) {
                addParam("swvv", packageInfo.versionName);
            }
        }
        addParam("device", str11);
        addParam("os", "Android");
        addParam("manufacture", str12);
        addParam("osver", str14);
        addParam("app", packageName);
        addParam("appver", str4);
        addParam("appbuild", str5);
        addParam("lang", language);
        addParam("app_lang", language2);
        addParam("sim_loc", str8);
        addParam("euname", str13);
        addParam("w", String.valueOf(i19));
        addParam(ADRequestList.ORDER_H, String.valueOf(i18));
        addParam("dpi", String.valueOf(iB));
        addParam("density", String.valueOf(fA));
        addParam("operator_id", str113);
        addParam("operator_name", str112);
        addParam("sim_operator_id", str6);
        addParam("timezone", str15);
        addParam("instance_id", d(context));
        addParam("btms", String.valueOf(jElapsedRealtime));
        while (r0.hasNext()) {
            c9.a("DeviceParamsDataProvider: " + entry.getKey() + " = " + entry.getValue());
        }
        this.f8934b = a.a(this.f8933a, "Android", str14, packageName, str4, MyTargetVersion.VERSION);
        this.f8935c = true;
        c9.a("DeviceParamsDataProvider: Collected");
    }

    public String d(Context context) {
        if (z.a()) {
            c9.a("DeviceParamsDataProvider: You must not call getInstanceId method from main thread");
            return "";
        }
        if (this.f8933a == null) {
            synchronized (this) {
                if (this.f8933a == null) {
                    String strG = z6.a(context).g();
                    if (TextUtils.isEmpty(strG)) {
                        strG = UUID.randomUUID().toString();
                        z6.a(context).g(strG);
                    }
                    this.f8933a = strG;
                }
            }
        }
        String str = this.f8933a;
        return str == null ? "" : str;
    }
}
