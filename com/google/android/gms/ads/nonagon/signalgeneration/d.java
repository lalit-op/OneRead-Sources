package com.google.android.gms.ads.nonagon.signalgeneration;

import android.content.Context;
import com.google.android.gms.internal.ads.zzapw;
import com.google.android.gms.internal.ads.zzbzn;
import com.google.android.gms.internal.ads.zzcgd;
import com.google.android.gms.internal.ads.zzcgj;
import com.google.android.gms.internal.ads.zzcgu;
import com.google.android.gms.internal.ads.zzdpn;
import com.google.android.gms.internal.ads.zzezt;
import com.google.android.gms.internal.ads.zzfbv;
import com.google.android.gms.internal.ads.zzfff;
import com.google.android.gms.internal.ads.zzfuu;
import com.google.android.gms.internal.ads.zzgwy;
import com.google.android.gms.internal.ads.zzgxg;
import com.google.android.gms.internal.ads.zzgxl;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class d implements zzgwy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzgxl f7126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zzgxl f7127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zzgxl f7128c;
    public final zzgxl d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final zzgxl f7129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final zzgxl f7130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final zzgxl f7131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zzgxl f7132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final zzgxl f7133i;

    public d(zzgwy zzgwyVar, zzcgj zzcgjVar, zzgxl zzgxlVar, zzgxl zzgxlVar2, zzfbv zzfbvVar, zzgxl zzgxlVar3, zzgxl zzgxlVar4, zzgxl zzgxlVar5, zzcgu zzcguVar) {
        this.f7126a = zzgwyVar;
        this.f7127b = zzcgjVar;
        this.f7128c = zzgxlVar;
        this.d = zzgxlVar2;
        this.f7129e = zzfbvVar;
        this.f7130f = zzgxlVar3;
        this.f7131g = zzgxlVar4;
        this.f7132h = zzgxlVar5;
        this.f7133i = zzcguVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcgd zzcgdVar = (zzcgd) this.f7126a.zzb();
        Context contextZza = ((zzcgj) this.f7127b).zza();
        zzapw zzapwVar = (zzapw) this.f7128c.zzb();
        zzezt zzeztVar = (zzezt) this.d.zzb();
        zzfuu zzfuuVar = zzbzn.zza;
        zzgxg.zzb(zzfuuVar);
        return new c(zzcgdVar, contextZza, zzapwVar, zzeztVar, zzfuuVar, (ScheduledExecutorService) this.f7130f.zzb(), (zzdpn) this.f7131g.zzb(), (zzfff) this.f7132h.zzb(), ((zzcgu) this.f7133i).zza());
    }
}
