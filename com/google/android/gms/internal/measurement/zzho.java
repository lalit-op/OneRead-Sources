package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import t3.h;

/* JADX INFO: loaded from: classes2.dex */
public final class zzho {
    private static volatile zzii zza;

    private zzho() {
    }

    public static zzii zza(Context context) {
        zzii zziiVar;
        zzii zziiVarZzd;
        zzii zziiVarZzc;
        synchronized (zzho.class) {
            zziiVar = zza;
            if (zziiVar == null) {
                String str = Build.TYPE;
                String str2 = Build.TAGS;
                if ((str.equals("eng") || str.equals("userdebug")) && (str2.contains("dev-keys") || str2.contains("test-keys"))) {
                    if (zzhb.zzb() && !context.isDeviceProtectedStorage()) {
                        context = context.createDeviceProtectedStorageContext();
                    }
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        StrictMode.allowThreadDiskWrites();
                        try {
                            File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
                            zziiVarZzd = file.exists() ? zzii.zzd(file) : zzii.zzc();
                        } catch (RuntimeException e4) {
                            Log.e("HermeticFileOverrides", "no data dir", e4);
                        }
                        if (zziiVarZzd.zzb()) {
                            File file2 = (File) zziiVarZzd.zza();
                            try {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                                try {
                                    h hVar = new h();
                                    HashMap map = new HashMap();
                                    while (true) {
                                        String line = bufferedReader.readLine();
                                        if (line == null) {
                                            break;
                                        }
                                        String[] strArrSplit = line.split(" ", 3);
                                        if (strArrSplit.length != 3) {
                                            Log.e("HermeticFileOverrides", "Invalid: " + line);
                                        } else {
                                            String str3 = new String(strArrSplit[0]);
                                            String strDecode = Uri.decode(new String(strArrSplit[1]));
                                            String strDecode2 = (String) map.get(strArrSplit[2]);
                                            if (strDecode2 == null) {
                                                String str4 = new String(strArrSplit[2]);
                                                strDecode2 = Uri.decode(str4);
                                                if (strDecode2.length() < 1024 || strDecode2 == str4) {
                                                    map.put(str4, strDecode2);
                                                }
                                            }
                                            if (!hVar.containsKey(str3)) {
                                                hVar.put(str3, new h());
                                            }
                                            ((h) hVar.getOrDefault(str3, null)).put(strDecode, strDecode2);
                                        }
                                    }
                                    Log.w("HermeticFileOverrides", "Parsed " + file2.toString() + " for Android package " + context.getPackageName());
                                    zzhh zzhhVar = new zzhh(hVar);
                                    bufferedReader.close();
                                    zziiVarZzc = zzii.zzd(zzhhVar);
                                } catch (Throwable th2) {
                                    try {
                                        bufferedReader.close();
                                    } catch (Throwable th3) {
                                        try {
                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                        } catch (Exception unused) {
                                        }
                                    }
                                    throw th2;
                                }
                            } catch (IOException e10) {
                                throw new RuntimeException(e10);
                            }
                        } else {
                            zziiVarZzc = zzii.zzc();
                        }
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    } catch (Throwable th4) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        throw th4;
                    }
                } else {
                    zziiVarZzc = zzii.zzc();
                }
                zziiVar = zziiVarZzc;
                zza = zziiVar;
            }
        }
        return zziiVar;
    }
}
