package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbvg implements fb.b {
    private final zzbut zza;

    public zzbvg(zzbut zzbutVar) {
        this.zza = zzbutVar;
    }

    @Override // fb.b
    public final int getAmount() {
        zzbut zzbutVar = this.zza;
        if (zzbutVar != null) {
            try {
                return zzbutVar.zze();
            } catch (RemoteException e4) {
                zzbza.zzk("Could not forward getAmount to RewardItem", e4);
            }
        }
        return 0;
    }

    @Override // fb.b
    public final String getType() {
        zzbut zzbutVar = this.zza;
        if (zzbutVar != null) {
            try {
                return zzbutVar.zzf();
            } catch (RemoteException e4) {
                zzbza.zzk("Could not forward getType to RewardItem", e4);
            }
        }
        return null;
    }
}
