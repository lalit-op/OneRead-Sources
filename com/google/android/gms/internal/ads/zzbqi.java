package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbqi implements db.c.a {
    private final zzber zza;

    public zzbqi(zzber zzberVar) {
        this.zza = zzberVar;
        try {
            zzberVar.zzm();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    public final void setView(View view) {
        try {
            this.zza.zzp(new sb.b(view));
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    public final boolean start() {
        try {
            return this.zza.zzs();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return false;
        }
    }
}
