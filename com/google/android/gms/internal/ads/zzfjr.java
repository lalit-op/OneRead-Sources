package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfjr {
    final zzfju zza;
    final boolean zzb;

    private zzfjr(zzfju zzfjuVar) {
        this.zza = zzfjuVar;
        this.zzb = zzfjuVar != null;
    }

    public static zzfjr zzb(Context context, String str, String str2) {
        zzfju zzfjsVar;
        try {
            try {
                try {
                    IBinder iBinderB = DynamiteModule.c(context, DynamiteModule.f7365b, ModuleDescriptor.MODULE_ID).b("com.google.android.gms.gass.internal.clearcut.GassDynamiteClearcutLogger");
                    if (iBinderB == null) {
                        zzfjsVar = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
                        zzfjsVar = iInterfaceQueryLocalInterface instanceof zzfju ? (zzfju) iInterfaceQueryLocalInterface : new zzfjs(iBinderB);
                    }
                    zzfjsVar.zze(new sb.b(context), str, null);
                    Log.i("GASS", "GassClearcutLogger Initialized.");
                    return new zzfjr(zzfjsVar);
                } catch (Exception e4) {
                    throw new zzfit(e4);
                }
            } catch (RemoteException | zzfit | NullPointerException | SecurityException unused) {
                Log.d("GASS", "Cannot dynamite load clearcut");
                return new zzfjr(new zzfjv());
            }
        } catch (Exception e10) {
            throw new zzfit(e10);
        }
    }

    public static zzfjr zzc() {
        zzfjv zzfjvVar = new zzfjv();
        Log.d("GASS", "Clearcut logging disabled");
        return new zzfjr(zzfjvVar);
    }

    public final zzfjq zza(byte[] bArr) {
        return new zzfjq(this, bArr, null);
    }
}
