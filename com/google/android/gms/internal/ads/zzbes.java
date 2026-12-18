package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.MediaView;
import java.util.List;
import oa.s;
import wa.h2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbes implements ra.e {
    private final zzber zza;
    private final MediaView zzb;
    private final s zzc = new s();
    private ra.e.a zzd;

    public zzbes(zzber zzberVar) {
        Context context;
        this.zza = zzberVar;
        MediaView mediaView = null;
        try {
            context = (Context) sb.b.I(zzberVar.zzh());
        } catch (RemoteException | NullPointerException e4) {
            zzbza.zzh("", e4);
            context = null;
        }
        if (context != null) {
            MediaView mediaView2 = new MediaView(context);
            try {
                if (true == this.zza.zzr(new sb.b(mediaView2))) {
                    mediaView = mediaView2;
                }
            } catch (RemoteException e10) {
                zzbza.zzh("", e10);
            }
        }
        this.zzb = mediaView;
    }

    public final void destroy() {
        try {
            this.zza.zzl();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    public final List<String> getAvailableAssetNames() {
        try {
            return this.zza.zzk();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    @Override // ra.e
    public final String getCustomTemplateId() {
        try {
            return this.zza.zzi();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    public final ra.e.a getDisplayOpenMeasurement() {
        try {
            if (this.zzd == null && this.zza.zzq()) {
                this.zzd = new zzbdr(this.zza);
            }
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
        return this.zzd;
    }

    public final ra.c getImage(String str) {
        try {
            zzbdx zzbdxVarZzg = this.zza.zzg(str);
            if (zzbdxVarZzg != null) {
                return new zzbdy(zzbdxVarZzg);
            }
            return null;
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    public final CharSequence getText(String str) {
        try {
            return this.zza.zzj(str);
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    public final s getVideoController() {
        try {
            h2 h2VarZze = this.zza.zze();
            if (h2VarZze != null) {
                this.zzc.b(h2VarZze);
            }
        } catch (RemoteException e4) {
            zzbza.zzh("Exception occurred while getting video controller", e4);
        }
        return this.zzc;
    }

    public final MediaView getVideoMediaView() {
        return this.zzb;
    }

    public final void performClick(String str) {
        try {
            this.zza.zzn(str);
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    public final void recordImpression() {
        try {
            this.zza.zzo();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    public final zzber zza() {
        return this.zza;
    }
}
