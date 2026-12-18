package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Process;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.concurrent.Callable;
import va.q;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzepc implements zzepn {
    private final zzfuu zza;
    private final Context zzb;
    private final zzbzg zzc;

    public zzepc(zzfuu zzfuuVar, Context context, zzbzg zzbzgVar) {
        this.zza = zzfuuVar;
        this.zzb = context;
        this.zzc = zzbzgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 35;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzepb
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc();
            }
        });
    }

    public final zzepd zzc() {
        boolean zC = rb.c.a(this.zzb).c();
        h1 h1Var = q.B.f17160c;
        boolean zA = h1.a(this.zzb);
        String str = this.zzc.zza;
        int iMyUid = Process.myUid();
        boolean z10 = iMyUid == 0 || iMyUid == 1000;
        ApplicationInfo applicationInfo = this.zzb.getApplicationInfo();
        return new zzepd(zC, zA, str, z10, applicationInfo == null ? 0 : applicationInfo.targetSdkVersion, DynamiteModule.d(this.zzb, ModuleDescriptor.MODULE_ID, false), DynamiteModule.a(this.zzb, ModuleDescriptor.MODULE_ID));
    }
}
