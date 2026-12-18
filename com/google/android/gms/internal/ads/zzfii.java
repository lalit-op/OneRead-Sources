package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Base64;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.nio.ByteBuffer;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import zb.g;
import zb.j;
import zb.x;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfii {
    private final Context zza;
    private final Executor zzb;
    private final zzfhp zzc;
    private final zzfhr zzd;
    private final zzfih zze;
    private final zzfih zzf;
    private g zzg;
    private g zzh;

    public zzfii(Context context, Executor executor, zzfhp zzfhpVar, zzfhr zzfhrVar, zzfif zzfifVar, zzfig zzfigVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzfhpVar;
        this.zzd = zzfhrVar;
        this.zze = zzfifVar;
        this.zzf = zzfigVar;
    }

    public static zzfii zze(Context context, Executor executor, zzfhp zzfhpVar, zzfhr zzfhrVar) {
        final zzfii zzfiiVar = new zzfii(context, executor, zzfhpVar, zzfhrVar, new zzfif(), new zzfig());
        zzfiiVar.zzg = zzfiiVar.zzd.zzd() ? zzfiiVar.zzh(new Callable() { // from class: com.google.android.gms.internal.ads.zzfic
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc();
            }
        }) : j.e(zzfiiVar.zze.zza());
        zzfiiVar.zzh = zzfiiVar.zzh(new Callable() { // from class: com.google.android.gms.internal.ads.zzfid
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzd();
            }
        });
        return zzfiiVar;
    }

    private static zzans zzg(g gVar, zzans zzansVar) {
        return !gVar.o() ? zzansVar : (zzans) gVar.l();
    }

    private final g zzh(Callable callable) {
        x xVarC = j.c(callable, this.zzb);
        xVarC.d(this.zzb, new zb.d() { // from class: com.google.android.gms.internal.ads.zzfie
            @Override // zb.d
            public final void onFailure(Exception exc) {
                this.zza.zzf(exc);
            }
        });
        return xVarC;
    }

    public final zzans zza() {
        return zzg(this.zzg, this.zze.zza());
    }

    public final zzans zzb() {
        return zzg(this.zzh, this.zzf.zza());
    }

    public final /* synthetic */ zzans zzc() {
        Context context = this.zza;
        zzamv zzamvVarZza = zzans.zza();
        AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
        String id2 = advertisingIdInfo.getId();
        if (id2 != null && id2.matches("^[a-fA-F0-9]{8}-([a-fA-F0-9]{4}-){3}[a-fA-F0-9]{12}$")) {
            UUID uuidFromString = UUID.fromString(id2);
            byte[] bArr = new byte[16];
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.putLong(uuidFromString.getMostSignificantBits());
            byteBufferWrap.putLong(uuidFromString.getLeastSignificantBits());
            id2 = Base64.encodeToString(bArr, 11);
        }
        if (id2 != null) {
            zzamvVarZza.zzs(id2);
            zzamvVarZza.zzr(advertisingIdInfo.isLimitAdTrackingEnabled());
            zzamvVarZza.zzab(6);
        }
        return (zzans) zzamvVarZza.zzal();
    }

    public final /* synthetic */ zzans zzd() throws PackageManager.NameNotFoundException {
        Context context = this.zza;
        return zzfhx.zza(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
    }

    public final /* synthetic */ void zzf(Exception exc) {
        if (exc instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
        this.zzc.zzc(2025, -1L, exc);
    }
}
