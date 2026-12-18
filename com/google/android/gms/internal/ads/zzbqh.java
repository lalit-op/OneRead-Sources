package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbqh extends db.a.AbstractC0099a {
    private final List zza = new ArrayList();
    private String zzb;

    public zzbqh(zzbdp zzbdpVar) {
        try {
            this.zzb = zzbdpVar.zzg();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            this.zzb = "";
        }
        try {
            for (Object obj : zzbdpVar.zzh()) {
                zzbdx zzbdxVarZzg = obj instanceof IBinder ? zzbdw.zzg((IBinder) obj) : null;
                if (zzbdxVarZzg != null) {
                    this.zza.add(new zzbqj(zzbdxVarZzg));
                }
            }
        } catch (RemoteException e10) {
            zzbza.zzh("", e10);
        }
    }

    @Override // db.a.AbstractC0099a
    public final List<db.a.b> getImages() {
        return this.zza;
    }

    @Override // db.a.AbstractC0099a
    public final CharSequence getText() {
        return this.zzb;
    }
}
