package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import va.q;
import wa.u;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbjk implements zzakh {
    private volatile zzbix zza;
    private final Context zzb;

    public zzbjk(Context context) {
        this.zzb = context;
    }

    public static /* bridge */ /* synthetic */ void zzc(zzbjk zzbjkVar) {
        if (zzbjkVar.zza == null) {
            return;
        }
        zzbjkVar.zza.disconnect();
        Binder.flushPendingCommands();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzakh
    public final zzakk zza(zzako zzakoVar) throws zzakx {
        Parcelable.Creator<zzbiy> creator = zzbiy.CREATOR;
        Map mapZzl = zzakoVar.zzl();
        int size = mapZzl.size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        int i10 = 0;
        int i11 = 0;
        for (Map.Entry entry : mapZzl.entrySet()) {
            strArr[i11] = (String) entry.getKey();
            strArr2[i11] = (String) entry.getValue();
            i11++;
        }
        zzbiy zzbiyVar = new zzbiy(zzakoVar.zzk(), strArr, strArr2);
        q qVar = q.B;
        qVar.f17166j.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            zzbzs zzbzsVar = new zzbzs();
            this.zza = new zzbix(this.zzb, qVar.f17174r.a(), new zzbji(this, zzbzsVar), new zzbjj(this, zzbzsVar));
            this.zza.checkAvailabilityAndConnect();
            zzbjg zzbjgVar = new zzbjg(this, zzbiyVar);
            zzfuu zzfuuVar = zzbzn.zza;
            zzfut zzfutVarZzn = zzfuj.zzn(zzfuj.zzm(zzbzsVar, zzbjgVar, zzfuuVar), ((Integer) u.d.f17802c.zzb(zzbar.zzea)).intValue(), TimeUnit.MILLISECONDS, zzbzn.zzd);
            zzfutVarZzn.zzc(new zzbjh(this), zzfuuVar);
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) zzfutVarZzn.get();
            qVar.f17166j.getClass();
            x0.a("Http assets remote cache took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
            zzbja zzbjaVar = (zzbja) new zzbtl(parcelFileDescriptor).zza(zzbja.CREATOR);
            if (zzbjaVar == null) {
                return null;
            }
            if (zzbjaVar.zza) {
                throw new zzakx(zzbjaVar.zzb);
            }
            if (zzbjaVar.zze.length != zzbjaVar.zzf.length) {
                return null;
            }
            HashMap map = new HashMap();
            while (true) {
                String[] strArr3 = zzbjaVar.zze;
                if (i10 >= strArr3.length) {
                    return new zzakk(zzbjaVar.zzc, zzbjaVar.zzd, map, zzbjaVar.zzg, zzbjaVar.zzh);
                }
                map.put(strArr3[i10], zzbjaVar.zzf[i10]);
                i10++;
            }
        } catch (InterruptedException | ExecutionException unused) {
            q.B.f17166j.getClass();
            x0.a("Http assets remote cache took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
            return null;
        } catch (Throwable th2) {
            q.B.f17166j.getClass();
            x0.a("Http assets remote cache took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
            throw th2;
        }
    }
}
