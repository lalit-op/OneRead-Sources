package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzevh {
    public static void zza(AtomicReference atomicReference, zzevg zzevgVar) {
        Object obj = atomicReference.get();
        if (obj == null) {
            return;
        }
        try {
            zzevgVar.zza(obj);
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        } catch (NullPointerException e10) {
            zzbza.zzk("NullPointerException occurs when invoking a method from a delegating listener.", e10);
        }
    }
}
