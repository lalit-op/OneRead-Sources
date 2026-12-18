package com.google.android.gms.ads.nonagon.signalgeneration;

import android.util.JsonReader;
import com.google.android.gms.internal.ads.zzbtn;
import com.google.android.gms.internal.ads.zzdue;
import com.google.android.gms.internal.ads.zzftq;
import com.google.android.gms.internal.ads.zzfuj;
import com.google.android.gms.internal.ads.zzfut;
import com.google.android.gms.internal.ads.zzfuu;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.Executor;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class l implements zzftq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f7158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zzdue f7159b;

    public l(zzfuu zzfuuVar, zzdue zzdueVar) {
        this.f7158a = zzfuuVar;
        this.f7159b = zzdueVar;
    }

    @Override // com.google.android.gms.internal.ads.zzftq
    public final /* bridge */ /* synthetic */ zzfut zza(Object obj) {
        final zzbtn zzbtnVar = (zzbtn) obj;
        return zzfuj.zzm(this.f7159b.zzb(zzbtnVar), new zzftq() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.k
            @Override // com.google.android.gms.internal.ads.zzftq
            public final zzfut zza(Object obj2) {
                n nVar = new n(new JsonReader(new InputStreamReader((InputStream) obj2)));
                try {
                    nVar.f7171b = wa.s.f17771f.f17772a.zzi(zzbtnVar.zza).toString();
                } catch (JSONException unused) {
                    nVar.f7171b = "{}";
                }
                return zzfuj.zzh(nVar);
            }
        }, this.f7158a);
    }
}
