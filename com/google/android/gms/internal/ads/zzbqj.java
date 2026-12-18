package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbqj extends db.a.b {
    private final zzbdx zza;
    private final Drawable zzb;
    private final Uri zzc;
    private final double zzd;

    public zzbqj(zzbdx zzbdxVar) {
        Drawable drawable;
        double dZzb;
        this.zza = zzbdxVar;
        Uri uriZze = null;
        try {
            sb.a aVarZzf = zzbdxVar.zzf();
            drawable = aVarZzf != null ? (Drawable) sb.b.I(aVarZzf) : null;
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
        this.zzb = drawable;
        try {
            uriZze = this.zza.zze();
        } catch (RemoteException e10) {
            zzbza.zzh("", e10);
        }
        this.zzc = uriZze;
        try {
            dZzb = this.zza.zzb();
        } catch (RemoteException e11) {
            zzbza.zzh("", e11);
            dZzb = 1.0d;
        }
        this.zzd = dZzb;
        try {
            this.zza.zzd();
        } catch (RemoteException e12) {
            zzbza.zzh("", e12);
        }
        try {
            this.zza.zzc();
        } catch (RemoteException e13) {
            zzbza.zzh("", e13);
        }
    }

    @Override // db.a.b
    public final Drawable getDrawable() {
        return this.zzb;
    }

    @Override // db.a.b
    public final double getScale() {
        return this.zzd;
    }

    @Override // db.a.b
    public final Uri getUri() {
        return this.zzc;
    }
}
