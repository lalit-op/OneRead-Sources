package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbzn;
import com.google.android.gms.internal.ads.zzctu;
import com.google.android.gms.internal.ads.zzduf;
import com.google.android.gms.internal.ads.zzfcu;
import com.google.android.gms.internal.ads.zzfda;
import com.google.android.gms.internal.ads.zzfuu;
import com.google.android.gms.internal.ads.zzgwy;
import com.google.android.gms.internal.ads.zzgxg;
import com.google.android.gms.internal.ads.zzgxl;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class j implements zzgwy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzgxl f7150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zzgxl f7151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zzgxl f7152c;

    public j(zzgxl zzgxlVar, m mVar, zzctu zzctuVar) {
        this.f7150a = zzgxlVar;
        this.f7151b = mVar;
        this.f7152c = zzctuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    public final Object zzb() {
        zzfda zzfdaVar = (zzfda) this.f7150a.zzb();
        m mVar = (m) this.f7151b;
        mVar.getClass();
        zzfuu zzfuuVar = zzbzn.zza;
        zzgxg.zzb(zzfuuVar);
        return zzfdaVar.zzb(zzfcu.GENERATE_SIGNALS, ((zzctu) this.f7152c).zzb().zzc()).zzf(new l(zzfuuVar, ((zzduf) mVar.f7166b).zzb())).zzi(((Integer) wa.u.d.f17802c.zzb(zzbar.zzfc)).intValue(), TimeUnit.SECONDS).zza();
    }
}
