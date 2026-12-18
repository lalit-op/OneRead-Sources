package com.google.android.gms.internal.appset;

import android.content.Context;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import hb.b;
import lb.d;
import lb.f;
import mb.l;
import mb.n;
import mb.o0;
import zb.g;
import zb.h;
import zb.j;

/* JADX INFO: loaded from: classes2.dex */
public final class zzp extends c<a.c.C0071c> implements hb.a {
    private static final a.f<zzd> zza;
    private static final a.AbstractC0069a<zzd, a.c.C0071c> zzb;
    private static final a<a.c.C0071c> zzc;
    private final Context zzd;
    private final f zze;

    static {
        a.f<zzd> fVar = new a.f<>();
        zza = fVar;
        zzn zznVar = new zzn();
        zzb = zznVar;
        zzc = new a<>("AppSet.API", zznVar, fVar);
    }

    public zzp(Context context, f fVar) {
        super(context, zzc, a.c.f7233a, c.a.f7234c);
        this.zzd = context;
        this.zze = fVar;
    }

    @Override // hb.a
    public final g<b> getAppSetIdInfo() {
        if (this.zze.c(this.zzd, 212800000) != 0) {
            return j.d(new ApiException(new Status(17, null)));
        }
        n.a aVar = new n.a();
        aVar.f14525c = new d[]{hb.g.f12235a};
        aVar.f14523a = new l() { // from class: com.google.android.gms.internal.appset.zzm
            /* JADX WARN: Multi-variable type inference failed */
            @Override // mb.l
            public final void accept(Object obj, Object obj2) {
                ((zzg) ((zzd) obj).getService()).zzc(new hb.c(null, null), new zzo(this.zza, (h) obj2));
            }
        };
        aVar.f14524b = false;
        aVar.d = 27601;
        return doRead(new o0(aVar, aVar.f14525c, aVar.f14524b, aVar.d));
    }
}
