package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzefw implements zzeat {
    private final zzeav zza;
    private final zzeba zzb;
    private final zzfda zzc;
    private final zzfuu zzd;

    public zzefw(zzfda zzfdaVar, zzfuu zzfuuVar, zzeav zzeavVar, zzeba zzebaVar) {
        this.zzc = zzfdaVar;
        this.zzd = zzfuuVar;
        this.zzb = zzebaVar;
        this.zza = zzeavVar;
    }

    public static final String zze(String str, int i10) {
        return "Error from: " + str + ", code: " + i10;
    }

    @Override // com.google.android.gms.internal.ads.zzeat
    public final zzfut zza(final zzeyo zzeyoVar, final zzeyc zzeycVar) {
        final zzeaw zzeawVarZza;
        Iterator it = zzeycVar.zzu.iterator();
        while (true) {
            if (!it.hasNext()) {
                zzeawVarZza = null;
                break;
            }
            try {
                zzeawVarZza = this.zza.zza((String) it.next(), zzeycVar.zzw);
                break;
            } catch (zzezc unused) {
            }
        }
        if (zzeawVarZza == null) {
            return zzfuj.zzg(new zzedw("Unable to instantiate mediation adapter class."));
        }
        zzbzs zzbzsVar = new zzbzs();
        zzeawVarZza.zzc.zza(new zzefv(this, zzeawVarZza, zzbzsVar));
        if (zzeycVar.zzN) {
            Bundle bundle = zzeyoVar.zza.zza.zzd.f17835m;
            Bundle bundle2 = bundle.getBundle(AdMobAdapter.class.getName());
            if (bundle2 == null) {
                bundle2 = new Bundle();
                bundle.putBundle(AdMobAdapter.class.getName(), bundle2);
            }
            bundle2.putBoolean("render_test_ad_label", true);
        }
        zzfda zzfdaVar = this.zzc;
        return zzfck.zzd(new zzfce() { // from class: com.google.android.gms.internal.ads.zzeft
            @Override // com.google.android.gms.internal.ads.zzfce
            public final void zza() {
                this.zza.zzd(zzeyoVar, zzeycVar, zzeawVarZza);
            }
        }, this.zzd, zzfcu.ADAPTER_LOAD_AD_SYN, zzfdaVar).zzb(zzfcu.ADAPTER_LOAD_AD_ACK).zzd(zzbzsVar).zzb(zzfcu.ADAPTER_WRAP_ADAPTER).zze(new zzfcd() { // from class: com.google.android.gms.internal.ads.zzefu
            @Override // com.google.android.gms.internal.ads.zzfcd
            public final Object zza(Object obj) {
                return this.zza.zzc(zzeyoVar, zzeycVar, zzeawVarZza, (Void) obj);
            }
        }).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzeat
    public final boolean zzb(zzeyo zzeyoVar, zzeyc zzeycVar) {
        return !zzeycVar.zzu.isEmpty();
    }

    public final /* synthetic */ Object zzc(zzeyo zzeyoVar, zzeyc zzeycVar, zzeaw zzeawVar, Void r10) {
        return this.zzb.zza(zzeyoVar, zzeycVar, zzeawVar);
    }

    public final /* synthetic */ void zzd(zzeyo zzeyoVar, zzeyc zzeycVar, zzeaw zzeawVar) {
        this.zzb.zzb(zzeyoVar, zzeycVar, zzeawVar);
    }
}
