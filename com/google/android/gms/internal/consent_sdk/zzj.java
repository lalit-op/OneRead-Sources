package com.google.android.gms.internal.consent_sdk;

import android.util.Log;
import cd.e;

/* JADX INFO: loaded from: classes2.dex */
public final class zzj extends Exception {
    private final int zza;

    public zzj(int i10, String str) {
        super(str);
        this.zza = i10;
    }

    public zzj(int i10, String str, Throwable th2) {
        super(str, th2);
        this.zza = i10;
    }

    public final e zza() {
        if (getCause() == null) {
            Log.w("UserMessagingPlatform", getMessage());
        } else {
            Log.w("UserMessagingPlatform", getMessage(), getCause());
        }
        return new e(getMessage());
    }
}
