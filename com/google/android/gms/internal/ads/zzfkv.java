package com.google.android.gms.internal.ads;

import android.content.Context;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfkv extends zzfkt {

    @GuardedBy("PaidV1LifecycleImpl.class")
    private static zzfkv zzc;

    private zzfkv(Context context) {
        super(context, "paidv1_id", "paidv1_creation_time", "PaidV1LifecycleImpl");
    }

    public static final zzfkv zzj(Context context) {
        zzfkv zzfkvVar;
        synchronized (zzfkv.class) {
            if (zzc == null) {
                zzc = new zzfkv(context);
            }
            zzfkvVar = zzc;
        }
        return zzfkvVar;
    }

    public final zzfks zzh(long j10, boolean z10) {
        zzfks zzfksVarZzb;
        synchronized (zzfkv.class) {
            zzfksVarZzb = zzb(null, null, j10, z10);
        }
        return zzfksVarZzb;
    }

    public final zzfks zzi(String str, String str2, long j10, boolean z10) {
        zzfks zzfksVarZzb;
        synchronized (zzfkv.class) {
            zzfksVarZzb = zzb(str, str2, j10, z10);
        }
        return zzfksVarZzb;
    }

    public final void zzk() {
        synchronized (zzfkv.class) {
            zzf(false);
        }
    }

    public final void zzl() {
        synchronized (zzfkv.class) {
            zzf(true);
        }
    }
}
