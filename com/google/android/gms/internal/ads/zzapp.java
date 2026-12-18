package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.exoplayer2.PlaybackException;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzapp implements zzaps {
    private static zzapp zzb;
    private final Context zzc;
    private final zzfje zzd;
    private final zzfjl zze;
    private final zzfjn zzf;
    private final zzaqr zzg;
    private final zzfhp zzh;
    private final Executor zzi;
    private final zzfjk zzj;
    private final zzarh zzl;
    private final zzaqy zzm;
    private final zzaqp zzn;
    private volatile boolean zzp;
    private volatile boolean zzq;
    private final int zzr;
    volatile long zza = 0;
    private final Object zzo = new Object();
    private final CountDownLatch zzk = new CountDownLatch(1);

    public zzapp(Context context, zzfhp zzfhpVar, zzfje zzfjeVar, zzfjl zzfjlVar, zzfjn zzfjnVar, zzaqr zzaqrVar, Executor executor, zzfhk zzfhkVar, int i10, zzarh zzarhVar, zzaqy zzaqyVar, zzaqp zzaqpVar) {
        this.zzq = false;
        this.zzc = context;
        this.zzh = zzfhpVar;
        this.zzd = zzfjeVar;
        this.zze = zzfjlVar;
        this.zzf = zzfjnVar;
        this.zzg = zzaqrVar;
        this.zzi = executor;
        this.zzr = i10;
        this.zzl = zzarhVar;
        this.zzm = zzaqyVar;
        this.zzn = zzaqpVar;
        this.zzq = false;
        this.zzj = new zzapn(this, zzfhkVar);
    }

    public static synchronized zzapp zza(String str, Context context, boolean z10, boolean z11) {
        return zzb(str, context, Executors.newCachedThreadPool(), z10, z11);
    }

    @Deprecated
    public static synchronized zzapp zzb(String str, Context context, Executor executor, boolean z10, boolean z11) {
        if (zzb == null) {
            zzfhq zzfhqVarZza = zzfhr.zza();
            zzfhqVarZza.zza(str);
            zzfhqVarZza.zzc(z10);
            zzfhr zzfhrVarZzd = zzfhqVarZza.zzd();
            zzfhp zzfhpVarZza = zzfhp.zza(context, executor, z11);
            zzbaj zzbajVar = zzbar.zzcT;
            u uVar = u.d;
            zzaqa zzaqaVarZzc = ((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() ? zzaqa.zzc(context) : null;
            zzarh zzarhVarZzd = ((Boolean) uVar.f17802c.zzb(zzbar.zzcU)).booleanValue() ? zzarh.zzd(context, executor) : null;
            zzaqy zzaqyVar = ((Boolean) uVar.f17802c.zzb(zzbar.zzcl)).booleanValue() ? new zzaqy() : null;
            zzaqp zzaqpVar = ((Boolean) uVar.f17802c.zzb(zzbar.zzcn)).booleanValue() ? new zzaqp() : null;
            zzfii zzfiiVarZze = zzfii.zze(context, executor, zzfhpVarZza, zzfhrVarZzd);
            zzaqq zzaqqVar = new zzaqq(context);
            zzaqr zzaqrVar = new zzaqr(zzfhrVarZzd, zzfiiVarZze, new zzarf(context, zzaqqVar), zzaqqVar, zzaqaVarZzc, zzarhVarZzd, zzaqyVar, zzaqpVar);
            int iZzb = zzfir.zzb(context, zzfhpVarZza);
            zzfhk zzfhkVar = new zzfhk();
            zzapp zzappVar = new zzapp(context, zzfhpVarZza, new zzfje(context, iZzb), new zzfjl(context, iZzb, new zzapm(zzfhpVarZza), ((Boolean) uVar.f17802c.zzb(zzbar.zzbU)).booleanValue()), new zzfjn(context, zzaqrVar, zzfhpVarZza, zzfhkVar), zzaqrVar, executor, zzfhkVar, iZzb, zzarhVarZzd, zzaqyVar, zzaqpVar);
            zzb = zzappVar;
            zzappVar.zzm();
            zzb.zzp();
        }
        return zzb;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00cd A[Catch: zzgqy -> 0x00f9, all -> 0x0122, TRY_LEAVE, TryCatch #1 {zzgqy -> 0x00f9, blocks: (B:6:0x0021, B:8:0x0032, B:11:0x0037, B:12:0x0043, B:14:0x0051, B:16:0x005f, B:19:0x006c, B:26:0x009b, B:30:0x00b4, B:36:0x00cd, B:39:0x00df, B:41:0x00e5, B:43:0x00ed, B:44:0x00ef, B:33:0x00be, B:34:0x00c5, B:22:0x0073, B:24:0x0089, B:47:0x00fb, B:48:0x0108, B:49:0x0115), top: B:57:0x0021, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00fb A[Catch: zzgqy -> 0x00f9, all -> 0x0122, TryCatch #1 {zzgqy -> 0x00f9, blocks: (B:6:0x0021, B:8:0x0032, B:11:0x0037, B:12:0x0043, B:14:0x0051, B:16:0x005f, B:19:0x006c, B:26:0x009b, B:30:0x00b4, B:36:0x00cd, B:39:0x00df, B:41:0x00e5, B:43:0x00ed, B:44:0x00ef, B:33:0x00be, B:34:0x00c5, B:22:0x0073, B:24:0x0089, B:47:0x00fb, B:48:0x0108, B:49:0x0115), top: B:57:0x0021, outer: #0 }] */
    public static void zzj(zzapp zzappVar) {
        String str;
        String strZzj;
        boolean zZza;
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzfjd zzfjdVarZzt = zzappVar.zzt(1);
        if (zzfjdVarZzt != null) {
            String strZzk = zzfjdVarZzt.zza().zzk();
            strZzj = zzfjdVarZzt.zza().zzj();
            str = strZzk;
        } else {
            str = null;
            strZzj = null;
        }
        try {
            try {
                zzfji zzfjiVarZza = zzfhz.zza(zzappVar.zzc, 1, zzappVar.zzr, str, strZzj, "1", zzappVar.zzh);
                byte[] bArr = zzfjiVarZza.zzb;
                if (bArr == null || bArr.length == 0) {
                    zzappVar.zzh.zzd(5009, System.currentTimeMillis() - jCurrentTimeMillis);
                } else {
                    try {
                        zzasr zzasrVarZzc = zzasr.zzc(zzgpe.zzv(bArr), zzgpy.zza());
                        if (zzasrVarZzc.zzd().zzk().isEmpty() || zzasrVarZzc.zzd().zzj().isEmpty() || zzasrVarZzc.zze().zzE().length == 0) {
                            zzappVar.zzh.zzd(5010, System.currentTimeMillis() - jCurrentTimeMillis);
                        } else {
                            zzfjd zzfjdVarZzt2 = zzappVar.zzt(1);
                            if (zzfjdVarZzt2 != null) {
                                zzasu zzasuVarZza = zzfjdVarZzt2.zza();
                                if (zzasrVarZzc.zzd().zzk().equals(zzasuVarZza.zzk()) && zzasrVarZzc.zzd().zzj().equals(zzasuVarZza.zzj())) {
                                    zzappVar.zzh.zzd(5010, System.currentTimeMillis() - jCurrentTimeMillis);
                                }
                            }
                            zzfjk zzfjkVar = zzappVar.zzj;
                            int i10 = zzfjiVarZza.zzc;
                            if (!((Boolean) u.d.f17802c.zzb(zzbar.zzbS)).booleanValue()) {
                                zZza = zzappVar.zzd.zza(zzasrVarZzc, zzfjkVar);
                            } else if (i10 == 3) {
                                zZza = zzappVar.zze.zza(zzasrVarZzc);
                            } else if (i10 == 4) {
                                zZza = zzappVar.zze.zzb(zzasrVarZzc, zzfjkVar);
                            } else {
                                zzappVar.zzh.zzd(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                            }
                            if (zZza) {
                                zzfjd zzfjdVarZzt3 = zzappVar.zzt(1);
                                if (zzfjdVarZzt3 != null) {
                                    if (zzappVar.zzf.zzc(zzfjdVarZzt3)) {
                                        zzappVar.zzq = true;
                                    }
                                    zzappVar.zza = System.currentTimeMillis() / 1000;
                                }
                            } else {
                                zzappVar.zzh.zzd(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                            }
                        }
                    } catch (NullPointerException unused) {
                        zzappVar.zzh.zzd(2030, System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                }
            } catch (zzgqy e4) {
                zzappVar.zzh.zzc(PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED, System.currentTimeMillis() - jCurrentTimeMillis, e4);
            }
        } finally {
            zzappVar.zzk.countDown();
        }
    }

    private final void zzs() {
        zzarh zzarhVar = this.zzl;
        if (zzarhVar != null) {
            zzarhVar.zzh();
        }
    }

    private final zzfjd zzt(int i10) {
        if (zzfir.zza(this.zzr)) {
            return ((Boolean) u.d.f17802c.zzb(zzbar.zzbS)).booleanValue() ? this.zze.zzc(1) : this.zzd.zzc(1);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final String zze(Context context, String str, View view) {
        return zzf(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final String zzf(Context context, String str, View view, Activity activity) {
        zzs();
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzcl)).booleanValue()) {
            this.zzm.zzi();
        }
        zzp();
        zzfhs zzfhsVarZza = this.zzf.zza();
        if (zzfhsVarZza == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZza = zzfhsVarZza.zza(context, null, str, view, activity);
        this.zzh.zzf(5000, System.currentTimeMillis() - jCurrentTimeMillis, strZza, null);
        return strZza;
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final String zzg(Context context) {
        zzs();
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzcl)).booleanValue()) {
            this.zzm.zzj();
        }
        zzp();
        zzfhs zzfhsVarZza = this.zzf.zza();
        if (zzfhsVarZza == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZzc = zzfhsVarZza.zzc(context, null);
        this.zzh.zzf(PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED, System.currentTimeMillis() - jCurrentTimeMillis, strZzc, null);
        return strZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final String zzh(Context context, View view, Activity activity) {
        zzs();
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzcl)).booleanValue()) {
            this.zzm.zzk(context, view);
        }
        zzp();
        zzfhs zzfhsVarZza = this.zzf.zza();
        if (zzfhsVarZza == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZzb = zzfhsVarZza.zzb(context, null, view, activity);
        this.zzh.zzf(PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED, System.currentTimeMillis() - jCurrentTimeMillis, strZzb, null);
        return strZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final void zzk(MotionEvent motionEvent) {
        zzfhs zzfhsVarZza = this.zzf.zza();
        if (zzfhsVarZza != null) {
            try {
                zzfhsVarZza.zzd(null, motionEvent);
            } catch (zzfjm e4) {
                this.zzh.zzc(e4.zza(), -1L, e4);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final void zzl(int i10, int i11, int i12) {
    }

    public final synchronized void zzm() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzfjd zzfjdVarZzt = zzt(1);
        if (zzfjdVarZzt == null) {
            this.zzh.zzd(4013, System.currentTimeMillis() - jCurrentTimeMillis);
        } else if (this.zzf.zzc(zzfjdVarZzt)) {
            this.zzq = true;
            this.zzk.countDown();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final void zzn(StackTraceElement[] stackTraceElementArr) {
        zzaqp zzaqpVar = this.zzn;
        if (zzaqpVar != null) {
            zzaqpVar.zzb(Arrays.asList(stackTraceElementArr));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final void zzo(View view) {
        this.zzg.zzd(view);
    }

    public final void zzp() {
        if (this.zzp) {
            return;
        }
        synchronized (this.zzo) {
            if (!this.zzp) {
                if ((System.currentTimeMillis() / 1000) - this.zza < 3600) {
                    return;
                }
                zzfjd zzfjdVarZzb = this.zzf.zzb();
                if ((zzfjdVarZzb == null || zzfjdVarZzb.zzd(3600L)) && zzfir.zza(this.zzr)) {
                    this.zzi.execute(new zzapo(this));
                }
            }
        }
    }

    public final synchronized boolean zzr() {
        return this.zzq;
    }
}
