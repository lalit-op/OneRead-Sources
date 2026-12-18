package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbdq extends ra.b {
    private final zzbdp zza;
    private final List zzb = new ArrayList();
    private String zzc;

    public zzbdq(zzbdp zzbdpVar) {
        IBinder iBinder;
        this.zza = zzbdpVar;
        try {
            this.zzc = zzbdpVar.zzg();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            this.zzc = "";
        }
        try {
            for (Object obj : zzbdpVar.zzh()) {
                zzbdx zzbdvVar = null;
                if ((obj instanceof IBinder) && (iBinder = (IBinder) obj) != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                    zzbdvVar = iInterfaceQueryLocalInterface instanceof zzbdx ? (zzbdx) iInterfaceQueryLocalInterface : new zzbdv(iBinder);
                }
                if (zzbdvVar != null) {
                    this.zzb.add(new zzbdy(zzbdvVar));
                }
            }
        } catch (RemoteException e10) {
            zzbza.zzh("", e10);
        }
    }

    @Override // ra.b
    public final List<ra.c> getImages() {
        return this.zzb;
    }

    @Override // ra.b
    public final CharSequence getText() {
        return this.zzc;
    }
}
