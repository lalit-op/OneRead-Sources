package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.Display;
import android.view.Surface;

/* JADX INFO: loaded from: classes2.dex */
public final class zzyd {
    private final zzxn zza = new zzxn();
    private final zzxz zzb;
    private final zzyc zzc;
    private boolean zzd;
    private Surface zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;
    private int zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;

    public zzyd(Context context) {
        zzxz zzxzVarZzc;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            int i10 = zzew.zza;
            zzxzVarZzc = zzyb.zzc(applicationContext);
            if (zzxzVarZzc == null) {
                zzxzVarZzc = zzya.zzc(applicationContext);
            }
        } else {
            zzxzVarZzc = null;
        }
        this.zzb = zzxzVarZzc;
        this.zzc = zzxzVarZzc != null ? zzyc.zza() : null;
        this.zzk = -9223372036854775807L;
        this.zzl = -9223372036854775807L;
        this.zzf = -1.0f;
        this.zzi = 1.0f;
        this.zzj = 0;
    }

    public static /* synthetic */ void zzb(zzyd zzydVar, Display display) {
        long j10;
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            zzydVar.zzk = refreshRate;
            j10 = (refreshRate * 80) / 100;
        } else {
            zzee.zze("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            j10 = -9223372036854775807L;
            zzydVar.zzk = -9223372036854775807L;
        }
        zzydVar.zzl = j10;
    }

    private final void zzk() {
        Surface surface;
        if (zzew.zza < 30 || (surface = this.zze) == null || this.zzj == Integer.MIN_VALUE || this.zzh == 0.0f) {
            return;
        }
        this.zzh = 0.0f;
        zzxy.zza(surface, 0.0f);
    }

    private final void zzl() {
        this.zzm = 0L;
        this.zzp = -1L;
        this.zzn = -1L;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    /* JADX WARN: Code duplicated, block: B:33:0x0067 A[RETURN] */
    private final void zzm() {
        if (zzew.zza < 30 || this.zze == null) {
            return;
        }
        float fZza = this.zza.zzg() ? this.zza.zza() : this.zzf;
        float f10 = this.zzg;
        if (fZza == f10) {
            return;
        }
        boolean z10 = true;
        if (fZza != -1.0f && f10 != -1.0f) {
            float f11 = 1.0f;
            if (this.zza.zzg() && this.zza.zzd() >= 5000000000L) {
                f11 = 0.02f;
            }
            if (Math.abs(fZza - this.zzg) < f11) {
                z10 = false;
            }
            if (!z10) {
                return;
            }
        } else if (fZza == -1.0f) {
            if (this.zza.zzb() < 30) {
                z10 = false;
            }
            if (!z10) {
                return;
            }
        }
        this.zzg = fZza;
        zzn(false);
    }

    private final void zzn(boolean z10) {
        Surface surface;
        if (zzew.zza < 30 || (surface = this.zze) == null || this.zzj == Integer.MIN_VALUE) {
            return;
        }
        float f10 = 0.0f;
        if (this.zzd) {
            float f11 = this.zzg;
            if (f11 != -1.0f) {
                f10 = this.zzi * f11;
            }
        }
        if (z10 || this.zzh != f10) {
            this.zzh = f10;
            zzxy.zza(surface, f10);
        }
    }

    public final long zza(long j10) {
        long j11;
        if (this.zzp != -1 && this.zza.zzg()) {
            long jZzc = this.zzq + ((long) (((this.zzm - this.zzp) * this.zza.zzc()) / this.zzi));
            if (Math.abs(j10 - jZzc) > 20000000) {
                zzl();
            } else {
                j10 = jZzc;
            }
        }
        this.zzn = this.zzm;
        this.zzo = j10;
        zzyc zzycVar = this.zzc;
        if (zzycVar == null || this.zzk == -9223372036854775807L) {
            return j10;
        }
        long j12 = zzycVar.zza;
        if (j12 == -9223372036854775807L) {
            return j10;
        }
        long j13 = this.zzk;
        long j14 = (((j10 - j12) / j13) * j13) + j12;
        if (j10 <= j14) {
            j11 = j14 - j13;
        } else {
            j11 = j14;
            j14 = j13 + j14;
        }
        long j15 = this.zzl;
        if (j14 - j10 >= j10 - j11) {
            j14 = j11;
        }
        return j14 - j15;
    }

    public final void zzc(float f10) {
        this.zzf = f10;
        this.zza.zzf();
        zzm();
    }

    public final void zzd(long j10) {
        long j11 = this.zzn;
        if (j11 != -1) {
            this.zzp = j11;
            this.zzq = this.zzo;
        }
        this.zzm++;
        this.zza.zze(j10 * 1000);
        zzm();
    }

    public final void zze(float f10) {
        this.zzi = f10;
        zzl();
        zzn(false);
    }

    public final void zzf() {
        zzl();
    }

    public final void zzg() {
        this.zzd = true;
        zzl();
        if (this.zzb != null) {
            zzyc zzycVar = this.zzc;
            zzycVar.getClass();
            zzycVar.zzb();
            this.zzb.zzb(new zzxx(this));
        }
        zzn(false);
    }

    public final void zzh() {
        this.zzd = false;
        zzxz zzxzVar = this.zzb;
        if (zzxzVar != null) {
            zzxzVar.zza();
            zzyc zzycVar = this.zzc;
            zzycVar.getClass();
            zzycVar.zzc();
        }
        zzk();
    }

    public final void zzi(Surface surface) {
        if (true == (surface instanceof zzxv)) {
            surface = null;
        }
        if (this.zze == surface) {
            return;
        }
        zzk();
        this.zze = surface;
        zzn(true);
    }

    public final void zzj(int i10) {
        if (this.zzj == i10) {
            return;
        }
        this.zzj = i10;
        zzn(true);
    }
}
