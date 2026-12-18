package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhb {
    private static UserManager zza;
    private static volatile boolean zzb = !zzb();

    private zzhb() {
    }

    /* JADX WARN: Code duplicated, block: B:31:0x004f A[Catch: all -> 0x0059, TryCatch #1 {, blocks: (B:9:0x000f, B:11:0x0013, B:16:0x001b, B:18:0x001f, B:19:0x0027, B:33:0x0053, B:34:0x0055, B:22:0x002d, B:24:0x0033, B:31:0x004f, B:28:0x0040), top: B:43:0x000f, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0053 A[Catch: all -> 0x0059, TryCatch #1 {, blocks: (B:9:0x000f, B:11:0x0013, B:16:0x001b, B:18:0x001f, B:19:0x0027, B:33:0x0053, B:34:0x0055, B:22:0x002d, B:24:0x0033, B:31:0x004f, B:28:0x0040), top: B:43:0x000f, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0058 A[RETURN] */
    public static boolean zza(Context context) {
        boolean z10;
        if (zzb() && !zzb) {
            synchronized (zzhb.class) {
                if (!zzb) {
                    int i10 = 1;
                    while (true) {
                        if (i10 <= 2) {
                            if (zza == null) {
                                zza = (UserManager) context.getSystemService(UserManager.class);
                            }
                            UserManager userManager = zza;
                            if (userManager == null) {
                                z10 = true;
                            } else {
                                try {
                                    z10 = userManager.isUserUnlocked() || !userManager.isUserRunning(Process.myUserHandle());
                                    if (z10) {
                                        zza = null;
                                    }
                                } catch (NullPointerException e4) {
                                    Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e4);
                                    zza = null;
                                    i10++;
                                }
                            }
                            if (z10) {
                                zzb = true;
                            }
                            if (!z10) {
                                return true;
                            }
                        }
                        if (z10) {
                            zza = null;
                        }
                        if (z10) {
                            zzb = true;
                        }
                        if (!z10) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean zzb() {
        return Build.VERSION.SDK_INT >= 24;
    }
}
