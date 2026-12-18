package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: loaded from: classes2.dex */
final class zzgz {
    private final AudioManager zza;
    private final zzgx zzb;
    private zzgy zzc;
    private int zzd;
    private float zze = 1.0f;

    public zzgz(Context context, Handler handler, zzgy zzgyVar) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        audioManager.getClass();
        this.zza = audioManager;
        this.zzc = zzgyVar;
        this.zzb = new zzgx(this, handler);
        this.zzd = 0;
    }

    public static /* bridge */ /* synthetic */ void zzc(zzgz zzgzVar, int i10) {
        if (i10 == -3 || i10 == -2) {
            if (i10 != -2) {
                zzgzVar.zzg(3);
                return;
            } else {
                zzgzVar.zzf(0);
                zzgzVar.zzg(2);
                return;
            }
        }
        if (i10 == -1) {
            zzgzVar.zzf(-1);
            zzgzVar.zze();
        } else if (i10 == 1) {
            zzgzVar.zzg(1);
            zzgzVar.zzf(1);
        } else {
            zzee.zze("AudioFocusManager", "Unknown focus change type: " + i10);
        }
    }

    private final void zze() {
        if (this.zzd == 0) {
            return;
        }
        if (zzew.zza < 26) {
            this.zza.abandonAudioFocus(this.zzb);
        }
        zzg(0);
    }

    private final void zzf(int i10) {
        zzgy zzgyVar = this.zzc;
        if (zzgyVar != null) {
            zziy zziyVar = (zziy) zzgyVar;
            boolean zZzy = zziyVar.zza.zzy();
            zziyVar.zza.zzat(zZzy, i10, zzjc.zzag(zZzy, i10));
        }
    }

    private final void zzg(int i10) {
        if (this.zzd == i10) {
            return;
        }
        this.zzd = i10;
        float f10 = i10 == 3 ? 0.2f : 1.0f;
        if (this.zze == f10) {
            return;
        }
        this.zze = f10;
        zzgy zzgyVar = this.zzc;
        if (zzgyVar != null) {
            ((zziy) zzgyVar).zza.zzaq();
        }
    }

    public final float zza() {
        return this.zze;
    }

    public final int zzb(boolean z10, int i10) {
        zze();
        return z10 ? 1 : -1;
    }

    public final void zzd() {
        this.zzc = null;
        zze();
    }
}
