package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import java.util.ArrayList;
import javax.annotation.concurrent.GuardedBy;
import wa.d4;
import wa.o2;
import wa.q;
import wa.s;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbrt {

    @GuardedBy("InternalQueryInfoGenerator.class")
    private static zzbxr zza;
    private final Context zzb;
    private final AdFormat zzc;
    private final o2 zzd;

    public zzbrt(Context context, AdFormat adFormat, o2 o2Var) {
        this.zzb = context;
        this.zzc = adFormat;
        this.zzd = o2Var;
    }

    public static zzbxr zza(Context context) {
        zzbxr zzbxrVar;
        synchronized (zzbrt.class) {
            try {
                if (zza == null) {
                    q qVar = s.f17771f.f17773b;
                    zzbnc zzbncVar = new zzbnc();
                    qVar.getClass();
                    zza = (zzbxr) new wa.d(context, zzbncVar).d(context, false);
                }
                zzbxrVar = zza;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zzbxrVar;
    }

    public final void zzb(eb.b bVar) {
        String str;
        zzbxr zzbxrVarZza = zza(this.zzb);
        if (zzbxrVarZza == null) {
            str = "Internal Error, query info generator is null.";
        } else {
            sb.b bVar2 = new sb.b(this.zzb);
            o2 o2Var = this.zzd;
            try {
                zzbxrVarZza.zze(bVar2, new zzbxv(null, this.zzc.name(), null, o2Var == null ? new z3(8, -1L, new Bundle(), -1, new ArrayList(), false, -1, false, null, null, null, null, new Bundle(), new Bundle(), new ArrayList(), null, null, false, null, -1, null, new ArrayList(), 60000, null) : d4.a(this.zzb, o2Var)), new zzbrs(this, bVar));
                return;
            } catch (RemoteException unused) {
                str = "Internal Error.";
            }
        }
        bVar.a(str);
    }
}
