package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import oa.s;
import wa.h2;
import wa.k2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdlp extends s.a {
    private final zzdgi zza;

    public zzdlp(zzdgi zzdgiVar) {
        this.zza = zzdgiVar;
    }

    private static k2 zza(zzdgi zzdgiVar) {
        h2 h2VarZzj = zzdgiVar.zzj();
        if (h2VarZzj == null) {
            return null;
        }
        try {
            return h2VarZzj.zzi();
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Override // oa.s.a
    public final void onVideoEnd() {
        k2 k2VarZza = zza(this.zza);
        if (k2VarZza == null) {
            return;
        }
        try {
            k2VarZza.zze();
        } catch (RemoteException e4) {
            zzbza.zzk("Unable to call onVideoEnd()", e4);
        }
    }

    @Override // oa.s.a
    public final void onVideoPause() {
        k2 k2VarZza = zza(this.zza);
        if (k2VarZza == null) {
            return;
        }
        try {
            k2VarZza.zzg();
        } catch (RemoteException e4) {
            zzbza.zzk("Unable to call onVideoEnd()", e4);
        }
    }

    @Override // oa.s.a
    public final void onVideoStart() {
        k2 k2VarZza = zza(this.zza);
        if (k2VarZza == null) {
            return;
        }
        try {
            k2VarZza.zzi();
        } catch (RemoteException e4) {
            zzbza.zzk("Unable to call onVideoEnd()", e4);
        }
    }
}
