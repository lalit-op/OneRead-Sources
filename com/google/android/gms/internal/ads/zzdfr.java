package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import wa.h2;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdfr extends zzbdt {
    private final zzdgi zza;
    private sb.a zzb;

    public zzdfr(zzdgi zzdgiVar) {
        this.zza = zzdgiVar;
    }

    private static float zzb(sb.a aVar) {
        Drawable drawable;
        if (aVar == null || (drawable = (Drawable) sb.b.I(aVar)) == null || drawable.getIntrinsicWidth() == -1 || drawable.getIntrinsicHeight() == -1) {
            return 0.0f;
        }
        return drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
    }

    @Override // com.google.android.gms.internal.ads.zzbdu
    public final float zze() {
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzfO)).booleanValue()) {
            return 0.0f;
        }
        if (this.zza.zzb() != 0.0f) {
            return this.zza.zzb();
        }
        if (this.zza.zzj() != null) {
            try {
                return this.zza.zzj().zze();
            } catch (RemoteException e4) {
                zzbza.zzh("Remote exception getting video controller aspect ratio.", e4);
                return 0.0f;
            }
        }
        sb.a aVar = this.zzb;
        if (aVar != null) {
            return zzb(aVar);
        }
        zzbdx zzbdxVarZzm = this.zza.zzm();
        if (zzbdxVarZzm == null) {
            return 0.0f;
        }
        float fZzd = (zzbdxVarZzm.zzd() == -1 || zzbdxVarZzm.zzc() == -1) ? 0.0f : zzbdxVarZzm.zzd() / zzbdxVarZzm.zzc();
        return fZzd == 0.0f ? zzb(zzbdxVarZzm.zzf()) : fZzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbdu
    public final float zzf() {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzfP)).booleanValue() && this.zza.zzj() != null) {
            return this.zza.zzj().zzf();
        }
        return 0.0f;
    }

    @Override // com.google.android.gms.internal.ads.zzbdu
    public final float zzg() {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzfP)).booleanValue() && this.zza.zzj() != null) {
            return this.zza.zzj().zzg();
        }
        return 0.0f;
    }

    @Override // com.google.android.gms.internal.ads.zzbdu
    public final h2 zzh() {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzfP)).booleanValue()) {
            return this.zza.zzj();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbdu
    public final sb.a zzi() {
        sb.a aVar = this.zzb;
        if (aVar != null) {
            return aVar;
        }
        zzbdx zzbdxVarZzm = this.zza.zzm();
        if (zzbdxVarZzm == null) {
            return null;
        }
        return zzbdxVarZzm.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzbdu
    public final void zzj(sb.a aVar) {
        this.zzb = aVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbdu
    public final boolean zzk() {
        return ((Boolean) u.d.f17802c.zzb(zzbar.zzfP)).booleanValue() && this.zza.zzj() != null;
    }

    @Override // com.google.android.gms.internal.ads.zzbdu
    public final void zzl(zzbff zzbffVar) {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzfP)).booleanValue() && (this.zza.zzj() instanceof zzcfe)) {
            ((zzcfe) this.zza.zzj()).zzv(zzbffVar);
        }
    }
}
