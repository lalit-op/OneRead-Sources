package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfir {
    public static boolean zza(int i10) {
        int i11 = i10 - 1;
        return i11 == 2 || i11 == 4 || i11 == 5 || i11 == 6;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    /* JADX WARN: Code duplicated, block: B:67:0x0111  */
    /* JADX WARN: Code duplicated, block: B:69:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x011c  */
    /* JADX WARN: Code duplicated, block: B:74:0x011f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0122  */
    /* JADX WARN: Code duplicated, block: B:76:0x0125  */
    /* JADX WARN: Code duplicated, block: B:77:0x0128  */
    /* JADX WARN: Code duplicated, block: B:78:0x012b  */
    public static final int zzb(Context context, zzfhp zzfhpVar) {
        String str;
        int i10;
        String str2;
        String strZzc;
        File file = new File(new File(context.getApplicationInfo().dataDir), "lib");
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles(new zzfsn(Pattern.compile(".*\\.so$", 2)));
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                str = "No .so";
            } else {
                try {
                    FileInputStream fileInputStream = new FileInputStream(fileArrListFiles[0]);
                    try {
                        byte[] bArr = new byte[20];
                        if (fileInputStream.read(bArr) == 20) {
                            byte[] bArr2 = {0, 0};
                            if (bArr[5] == 2) {
                                zzd(bArr, null, context, zzfhpVar);
                            } else {
                                bArr2[0] = bArr[19];
                                bArr2[1] = bArr[18];
                                short s10 = ByteBuffer.wrap(bArr2).getShort();
                                if (s10 == 3) {
                                    fileInputStream.close();
                                    i10 = 5;
                                } else if (s10 == 40) {
                                    fileInputStream.close();
                                    i10 = 3;
                                } else if (s10 == 62) {
                                    fileInputStream.close();
                                    i10 = 7;
                                } else if (s10 != 183) {
                                    zzd(bArr, null, context, zzfhpVar);
                                } else {
                                    fileInputStream.close();
                                    i10 = 6;
                                }
                            }
                        }
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th3) {
                            try {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                            } catch (Exception unused) {
                            }
                        }
                        throw th2;
                    }
                } catch (IOException e4) {
                    zzd(null, e4.toString(), context, zzfhpVar);
                }
                i10 = 1;
            }
            if (i10 == 1000) {
                strZzc = zzc(context, zzfhpVar);
                if (TextUtils.isEmpty(strZzc)) {
                    strZzc = "Empty dev arch";
                } else if (!strZzc.equalsIgnoreCase("i686") || strZzc.equalsIgnoreCase("x86")) {
                    i10 = 5;
                } else if (strZzc.equalsIgnoreCase("x86_64")) {
                    i10 = 7;
                } else if (strZzc.equalsIgnoreCase("arm64-v8a")) {
                    i10 = 6;
                } else if (strZzc.equalsIgnoreCase("armeabi-v7a") || strZzc.equalsIgnoreCase("armv71")) {
                    i10 = 3;
                }
                zzd(null, strZzc, context, zzfhpVar);
                i10 = 1;
            }
            if (i10 != 1) {
                str2 = "UNSUPPORTED";
            } else if (i10 != 3) {
                str2 = "ARM7";
            } else if (i10 != 5) {
                str2 = "X86";
            } else if (i10 != 6) {
                str2 = "ARM64";
            } else if (i10 != 7) {
                str2 = "null";
            } else {
                str2 = "X86_64";
            }
            zzfhpVar.zzb(5018, str2);
            return i10;
        }
        str = "No lib/";
        zzfhpVar.zzb(5017, str);
        i10 = 1000;
        if (i10 == 1000) {
            strZzc = zzc(context, zzfhpVar);
            if (TextUtils.isEmpty(strZzc)) {
                strZzc = "Empty dev arch";
            } else if (strZzc.equalsIgnoreCase("i686")) {
                i10 = 5;
            } else {
                i10 = 5;
            }
            zzd(null, strZzc, context, zzfhpVar);
            i10 = 1;
        }
        if (i10 != 1) {
            str2 = "UNSUPPORTED";
        } else if (i10 != 3) {
            str2 = "ARM7";
        } else if (i10 != 5) {
            str2 = "X86";
        } else if (i10 != 6) {
            str2 = "ARM64";
        } else if (i10 != 7) {
            str2 = "null";
        } else {
            str2 = "X86_64";
        }
        zzfhpVar.zzb(5018, str2);
        return i10;
    }

    private static final String zzc(Context context, zzfhp zzfhpVar) {
        HashSet hashSet = new HashSet(Arrays.asList("i686", "armv71"));
        String strZza = zzfoi.OS_ARCH.zza();
        if (!TextUtils.isEmpty(strZza) && hashSet.contains(strZza)) {
            return strZza;
        }
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null && strArr.length > 0) {
                return strArr[0];
            }
        } catch (IllegalAccessException | NoSuchFieldException e4) {
            zzfhpVar.zzc(2024, 0L, e4);
        }
        String str = Build.CPU_ABI;
        return str != null ? str : Build.CPU_ABI2;
    }

    private static final void zzd(byte[] bArr, String str, Context context, zzfhp zzfhpVar) {
        StringBuilder sb2 = new StringBuilder("os.arch:");
        sb2.append(zzfoi.OS_ARCH.zza());
        sb2.append(";");
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null) {
                sb2.append("supported_abis:");
                sb2.append(Arrays.toString(strArr));
                sb2.append(";");
            }
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
        sb2.append("CPU_ABI:");
        sb2.append(Build.CPU_ABI);
        sb2.append(";CPU_ABI2:");
        sb2.append(Build.CPU_ABI2);
        sb2.append(";");
        if (bArr != null) {
            sb2.append("ELF:");
            sb2.append(Arrays.toString(bArr));
            sb2.append(";");
        }
        if (str != null) {
            sb2.append("dbg:");
            sb2.append(str);
            sb2.append(";");
        }
        zzfhpVar.zzb(4007, sb2.toString());
    }
}
