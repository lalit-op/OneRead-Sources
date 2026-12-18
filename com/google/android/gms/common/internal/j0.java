package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.internal.common.zzb;
import com.google.android.gms.internal.common.zzc;

/* JADX INFO: loaded from: classes.dex */
public abstract class j0 extends zzb {
    public j0() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // com.google.android.gms.internal.common.zzb
    public final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            int i12 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) zzc.zza(parcel, Bundle.CREATOR);
            zzc.zzb(parcel);
            s0 s0Var = (s0) this;
            l.i(s0Var.f7346a, "onPostInitComplete can be called only once per call to getRemoteService");
            s0Var.f7346a.onPostInitHandler(i12, strongBinder, bundle, s0Var.f7347b);
            s0Var.f7346a = null;
        } else if (i10 == 2) {
            parcel.readInt();
            zzc.zzb(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i10 != 3) {
                return false;
            }
            int i13 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            w0 w0Var = (w0) zzc.zza(parcel, w0.CREATOR);
            zzc.zzb(parcel);
            s0 s0Var2 = (s0) this;
            b bVar = s0Var2.f7346a;
            l.i(bVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            l.h(w0Var);
            b.zzj(bVar, w0Var);
            l.i(s0Var2.f7346a, "onPostInitComplete can be called only once per call to getRemoteService");
            s0Var2.f7346a.onPostInitHandler(i13, strongBinder2, w0Var.f7359a, s0Var2.f7347b);
            s0Var2.f7346a = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
