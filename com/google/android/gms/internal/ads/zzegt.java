package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zzegt {
    private final ConcurrentHashMap zza = new ConcurrentHashMap();
    private final zzdnd zzb;

    public zzegt(zzdnd zzdndVar) {
        this.zzb = zzdndVar;
    }

    @CheckForNull
    public final zzbpc zza(String str) {
        if (this.zza.containsKey(str)) {
            return (zzbpc) this.zza.get(str);
        }
        return null;
    }

    public final void zzb(String str) {
        try {
            this.zza.put(str, this.zzb.zzb(str));
        } catch (RemoteException e4) {
            zzbza.zzh("Couldn't create RTB adapter : ", e4);
        }
    }
}
