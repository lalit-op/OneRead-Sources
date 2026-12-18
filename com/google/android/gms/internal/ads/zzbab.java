package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.os.Environment;
import java.util.concurrent.Callable;
import ya.p0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbab {
    private final Context zza;

    public zzbab(Context context) {
        if (context == null) {
            throw new NullPointerException("Context can not be null");
        }
        this.zza = context;
    }

    public final boolean zza(Intent intent) {
        if (intent != null) {
            return !this.zza.getPackageManager().queryIntentActivities(intent, 0).isEmpty();
        }
        throw new NullPointerException("Intent can not be null");
    }

    public final boolean zzb() {
        return zza(new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.dir/event"));
    }

    public final boolean zzc() {
        return ((Boolean) p0.a(this.zza, new Callable() { // from class: com.google.android.gms.internal.ads.zzbaa
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf("mounted".equals(Environment.getExternalStorageState()));
            }
        })).booleanValue() && rb.c.a(this.zza).f15850a.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }
}
