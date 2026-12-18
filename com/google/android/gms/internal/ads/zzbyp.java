package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbyp {
    public static final ThreadPoolExecutor zza = new ThreadPoolExecutor(2, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, 10, TimeUnit.SECONDS, new SynchronousQueue(), new zzbyo("ClientDefault"));
    public static final ExecutorService zzb = Executors.newSingleThreadExecutor(new zzbyo("ClientSingle"));
}
