package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import java.util.concurrent.Callable;
import va.q;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzepy implements zzepn {
    private final zzfuu zza;
    private final Context zzb;

    public zzepy(zzfuu zzfuuVar, Context context) {
        this.zza = zzfuuVar;
        this.zzb = context;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 39;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzepx
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc();
            }
        });
    }

    public final zzepw zzc() {
        int i10;
        boolean zIsActiveNetworkMetered;
        int i11;
        int i12;
        TelephonyManager telephonyManager = (TelephonyManager) this.zzb.getSystemService("phone");
        String networkOperator = telephonyManager.getNetworkOperator();
        int phoneType = telephonyManager.getPhoneType();
        q qVar = q.B;
        h1 h1Var = qVar.f17160c;
        int i13 = -1;
        if (h1.G(this.zzb, "android.permission.ACCESS_NETWORK_STATE")) {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.zzb.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                int type = activeNetworkInfo.getType();
                int iOrdinal = activeNetworkInfo.getDetailedState().ordinal();
                i12 = type;
                i13 = iOrdinal;
            } else {
                i12 = -1;
            }
            zIsActiveNetworkMetered = connectivityManager.isActiveNetworkMetered();
            i11 = i13;
            i10 = i12;
        } else {
            i10 = -2;
            zIsActiveNetworkMetered = false;
            i11 = -1;
        }
        return new zzepw(networkOperator, i10, qVar.f17161e.g(this.zzb), phoneType, zIsActiveNetworkMetered, i11);
    }
}
