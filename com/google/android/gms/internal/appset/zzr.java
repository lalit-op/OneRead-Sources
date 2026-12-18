package com.google.android.gms.internal.appset;

import android.content.Context;
import com.google.android.gms.common.api.ApiException;
import hb.a;
import hb.b;
import lb.f;
import zb.g;
import zb.j;

/* JADX INFO: loaded from: classes2.dex */
public final class zzr implements a {
    private final a zza;
    private final a zzb;

    public zzr(Context context) {
        this.zza = new zzp(context, f.f13924b);
        this.zzb = zzl.zzc(context);
    }

    public static /* synthetic */ g zza(zzr zzrVar, g gVar) {
        if (gVar.o() || gVar.m()) {
            return gVar;
        }
        Exception excK = gVar.k();
        if (!(excK instanceof ApiException)) {
            return gVar;
        }
        int statusCode = ((ApiException) excK).getStatusCode();
        if (statusCode == 43001 || statusCode == 43002 || statusCode == 43003 || statusCode == 17) {
            return zzrVar.zzb.getAppSetIdInfo();
        }
        if (statusCode == 43000) {
            return j.d(new Exception("Failed to get app set ID due to an internal error. Please try again later."));
        }
        return statusCode != 15 ? gVar : j.d(new Exception("The operation to get app set ID timed out. Please try again later."));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.internal.appset.zzq] */
    @Override // hb.a
    public final g<b> getAppSetIdInfo() {
        return this.zza.getAppSetIdInfo().i(new zb.a() { // from class: com.google.android.gms.internal.appset.zzq
            @Override // zb.a
            public final Object then(g gVar) {
                return zzr.zza(this.zza, gVar);
            }
        });
    }
}
