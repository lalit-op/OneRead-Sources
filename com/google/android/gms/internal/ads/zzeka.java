package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONObject;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeka implements zzepn {
    private final zzfuu zza;
    private final zzdnd zzb;
    private final zzdrk zzc;
    private final zzekd zzd;

    public zzeka(zzfuu zzfuuVar, zzdnd zzdndVar, zzdrk zzdrkVar, zzekd zzekdVar) {
        this.zza = zzfuuVar;
        this.zzb = zzdndVar;
        this.zzc = zzdrkVar;
        this.zzd = zzekdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        if (zzfoj.zzd((String) u.d.f17802c.zzb(zzbar.zzbk)) || this.zzd.zzb() || !this.zzc.zzt()) {
            return zzfuj.zzh(new zzekc(new Bundle(), null));
        }
        this.zzd.zza(true);
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzejz
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc();
            }
        });
    }

    public final zzekc zzc() {
        List<String> listAsList = Arrays.asList(((String) u.d.f17802c.zzb(zzbar.zzbk)).split(";"));
        Bundle bundle = new Bundle();
        for (String str : listAsList) {
            try {
                zzezs zzezsVarZzc = this.zzb.zzc(str, new JSONObject());
                zzezsVarZzc.zzC();
                Bundle bundle2 = new Bundle();
                try {
                    zzbpq zzbpqVarZzf = zzezsVarZzc.zzf();
                    if (zzbpqVarZzf != null) {
                        bundle2.putString("sdk_version", zzbpqVarZzf.toString());
                    }
                } catch (zzezc unused) {
                }
                try {
                    zzbpq zzbpqVarZze = zzezsVarZzc.zze();
                    if (zzbpqVarZze != null) {
                        bundle2.putString("adapter_version", zzbpqVarZze.toString());
                    }
                } catch (zzezc unused2) {
                }
                bundle.putBundle(str, bundle2);
            } catch (zzezc unused3) {
            }
        }
        return new zzekc(bundle, null);
    }
}
