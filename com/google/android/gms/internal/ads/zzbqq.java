package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.List;
import oa.k;
import wa.b3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbqq implements db.c {
    private final zzber zza;
    private db.c.a zzb;

    public zzbqq(zzber zzberVar) {
        this.zza = zzberVar;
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

    public final String getCustomFormatId() {
        try {
            return this.zza.zzi();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    public final db.c.a getDisplayOpenMeasurement() {
        try {
            if (this.zzb == null && this.zza.zzq()) {
                this.zzb = new zzbqi(this.zza);
            }
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
        return this.zzb;
    }

    public final db.a.b getImage(String str) {
        try {
            zzbdx zzbdxVarZzg = this.zza.zzg(str);
            if (zzbdxVarZzg != null) {
                return new zzbqj(zzbdxVarZzg);
            }
            return null;
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    public final k getMediaContent() {
        try {
            if (this.zza.zzf() != null) {
                return new b3(this.zza.zzf(), this.zza);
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
}
