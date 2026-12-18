package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.exoplayer2.PlaybackException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzapt implements zzaps {
    protected static volatile zzaqx zza;
    protected MotionEvent zzb;
    protected double zzk;
    protected float zzl;
    protected float zzm;
    protected float zzn;
    protected float zzo;
    protected DisplayMetrics zzq;
    protected zzaqp zzr;
    private double zzs;
    private double zzt;
    protected final LinkedList zzc = new LinkedList();
    protected long zzd = 0;
    protected long zze = 0;
    protected long zzf = 0;
    protected long zzg = 0;
    protected long zzh = 0;
    protected long zzi = 0;
    protected long zzj = 0;
    private boolean zzu = false;
    protected boolean zzp = false;

    public zzapt(Context context) {
        try {
            zzbaj zzbajVar = zzbar.zzcO;
            u uVar = u.d;
            if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                zzaol.zzd();
            } else {
                zzaqz.zza(zza);
            }
            this.zzq = context.getResources().getDisplayMetrics();
            if (((Boolean) uVar.f17802c.zzb(zzbar.zzcn)).booleanValue()) {
                this.zzr = new zzaqp();
            }
        } catch (Throwable unused) {
        }
    }

    private final void zzj() {
        this.zzh = 0L;
        this.zzd = 0L;
        this.zze = 0L;
        this.zzf = 0L;
        this.zzg = 0L;
        this.zzi = 0L;
        this.zzj = 0L;
        if (this.zzc.size() > 0) {
            Iterator it = this.zzc.iterator();
            while (it.hasNext()) {
                ((MotionEvent) it.next()).recycle();
            }
            this.zzc.clear();
        } else {
            MotionEvent motionEvent = this.zzb;
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        }
        this.zzb = null;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c7 A[Catch: Exception -> 0x00ff, TryCatch #0 {Exception -> 0x00ff, blocks: (B:47:0x00ba, B:50:0x00c7, B:58:0x00e9, B:59:0x00f9), top: B:73:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f9 A[Catch: Exception -> 0x00ff, TRY_LEAVE, TryCatch #0 {Exception -> 0x00ff, blocks: (B:47:0x00ba, B:50:0x00c7, B:58:0x00e9, B:59:0x00f9), top: B:73:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:73:0x00ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final String zzm(Context context, String str, int i10, View view, Activity activity, byte[] bArr) {
        String str2;
        zzapr zzaprVarZzd;
        int i11;
        Exception exc;
        int i12;
        int i13;
        long jCurrentTimeMillis;
        String strZza;
        int i14;
        int i15;
        int i16;
        int i17 = i10;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        zzbaj zzbajVar = zzbar.zzcf;
        u uVar = u.d;
        boolean zBooleanValue = ((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue();
        zzamv zzamvVarZzc = null;
        if (zBooleanValue) {
            zzaprVarZzd = zza != null ? zza.zzd() : null;
            str2 = true != ((Boolean) uVar.f17802c.zzb(zzbar.zzcO)).booleanValue() ? "te" : "be";
        } else {
            str2 = null;
            zzaprVarZzd = null;
        }
        try {
            if (i17 == 3) {
                zzamvVarZzc = zzb(context, view, activity);
                try {
                    this.zzu = true;
                    i16 = 1002;
                } catch (Exception e4) {
                    exc = e4;
                    i11 = 3;
                    if (!zBooleanValue) {
                    }
                    jCurrentTimeMillis = System.currentTimeMillis();
                    if (zzamvVarZzc != null) {
                        try {
                            if (((zzans) zzamvVarZzc.zzal()).zzaz() == 0) {
                                strZza = Integer.toString(5);
                            } else {
                                strZza = zzaol.zza((zzans) zzamvVarZzc.zzal(), str);
                                if (zBooleanValue) {
                                    if (i17 == i11) {
                                        i14 = 1006;
                                    } else if (i17 == i12) {
                                        i14 = 1010;
                                    } else {
                                        i14 = PlaybackException.ERROR_CODE_FAILED_RUNTIME_CHECK;
                                    }
                                    zzaprVarZzd.zzc(i14, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, null);
                                }
                            }
                        } catch (Exception e10) {
                            strZza = Integer.toString(7);
                            if (zBooleanValue && zzaprVarZzd != null) {
                                if (i17 == i11) {
                                    i15 = 1007;
                                } else {
                                    i15 = i17 == i12 ? 1011 : 1005;
                                }
                                zzaprVarZzd.zzc(i15, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, e10);
                            }
                        }
                    } else {
                        strZza = Integer.toString(5);
                    }
                    return strZza;
                }
            } else if (i17 == 2) {
                zzamvVarZzc = zzd(context, view, activity);
                i16 = 1008;
            } else {
                zzamvVarZzc = zzc(context, null);
                i16 = 1000;
            }
            if (!zBooleanValue || zzaprVarZzd == null) {
                i11 = 3;
            } else {
                i11 = 3;
                try {
                    zzaprVarZzd.zzc(i16, -1, System.currentTimeMillis() - jCurrentTimeMillis2, str2, null);
                } catch (Exception e11) {
                    e = e11;
                    exc = e;
                    if (!zBooleanValue && zzaprVarZzd != null) {
                        if (i17 == i11) {
                            i12 = 2;
                            i13 = PlaybackException.ERROR_CODE_TIMEOUT;
                        } else {
                            i12 = 2;
                            if (i17 == 2) {
                                i13 = 1009;
                            } else {
                                i17 = 1;
                                i13 = 1001;
                            }
                        }
                        zzaprVarZzd.zzc(i13, -1, System.currentTimeMillis() - jCurrentTimeMillis2, str2, exc);
                    }
                    jCurrentTimeMillis = System.currentTimeMillis();
                    if (zzamvVarZzc != null) {
                        strZza = Integer.toString(5);
                    } else if (((zzans) zzamvVarZzc.zzal()).zzaz() == 0) {
                        strZza = Integer.toString(5);
                    } else {
                        strZza = zzaol.zza((zzans) zzamvVarZzc.zzal(), str);
                        if (zBooleanValue) {
                            if (i17 == i11) {
                                i14 = 1006;
                            } else if (i17 == i12) {
                                i14 = 1010;
                            } else {
                                i14 = PlaybackException.ERROR_CODE_FAILED_RUNTIME_CHECK;
                            }
                            zzaprVarZzd.zzc(i14, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, null);
                        }
                    }
                    return strZza;
                }
            }
        } catch (Exception e12) {
            e = e12;
            i11 = 3;
        }
        i12 = 2;
        jCurrentTimeMillis = System.currentTimeMillis();
        if (zzamvVarZzc != null) {
            strZza = Integer.toString(5);
        } else if (((zzans) zzamvVarZzc.zzal()).zzaz() == 0) {
            strZza = Integer.toString(5);
        } else {
            strZza = zzaol.zza((zzans) zzamvVarZzc.zzal(), str);
            if (zBooleanValue && zzaprVarZzd != null) {
                if (i17 == i11) {
                    i14 = 1006;
                } else if (i17 == i12) {
                    i14 = 1010;
                } else {
                    i14 = PlaybackException.ERROR_CODE_FAILED_RUNTIME_CHECK;
                }
                zzaprVarZzd.zzc(i14, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, null);
            }
        }
        return strZza;
    }

    public abstract long zza(StackTraceElement[] stackTraceElementArr);

    public abstract zzamv zzb(Context context, View view, Activity activity);

    public abstract zzamv zzc(Context context, zzamo zzamoVar);

    public abstract zzamv zzd(Context context, View view, Activity activity);

    @Override // com.google.android.gms.internal.ads.zzaps
    public final String zze(Context context, String str, View view) {
        return zzm(context, str, 3, view, null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final String zzf(Context context, String str, View view, Activity activity) {
        return zzm(context, str, 3, view, activity, null);
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final String zzg(Context context) {
        if (zzarb.zzf()) {
            throw new IllegalStateException("The caller must not be called from the UI thread.");
        }
        return zzm(context, null, 1, null, null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final String zzh(Context context, View view, Activity activity) {
        return zzm(context, null, 2, view, activity, null);
    }

    public abstract zzara zzi(MotionEvent motionEvent);

    @Override // com.google.android.gms.internal.ads.zzaps
    public final synchronized void zzk(MotionEvent motionEvent) {
        Long l10;
        if (this.zzu) {
            zzj();
            this.zzu = false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.zzk = 0.0d;
            this.zzs = motionEvent.getRawX();
            this.zzt = motionEvent.getRawY();
        } else if (action == 1 || action == 2) {
            double rawX = motionEvent.getRawX();
            double rawY = motionEvent.getRawY();
            double d = rawX - this.zzs;
            double d10 = rawY - this.zzt;
            this.zzk += Math.sqrt((d10 * d10) + (d * d));
            this.zzs = rawX;
            this.zzt = rawY;
        }
        int action2 = motionEvent.getAction();
        if (action2 != 0) {
            try {
                if (action2 == 1) {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    this.zzb = motionEventObtain;
                    this.zzc.add(motionEventObtain);
                    if (this.zzc.size() > 6) {
                        ((MotionEvent) this.zzc.remove()).recycle();
                    }
                    this.zzf++;
                    this.zzh = zza(new Throwable().getStackTrace());
                } else if (action2 == 2) {
                    this.zze += (long) (motionEvent.getHistorySize() + 1);
                    zzara zzaraVarZzi = zzi(motionEvent);
                    Long l11 = zzaraVarZzi.zzd;
                    if (l11 != null && zzaraVarZzi.zzg != null) {
                        this.zzi = l11.longValue() + zzaraVarZzi.zzg.longValue() + this.zzi;
                    }
                    if (this.zzq != null && (l10 = zzaraVarZzi.zze) != null && zzaraVarZzi.zzh != null) {
                        this.zzj = l10.longValue() + zzaraVarZzi.zzh.longValue() + this.zzj;
                    }
                } else if (action2 == 3) {
                    this.zzg++;
                }
            } catch (zzaqn unused) {
            }
        } else {
            this.zzl = motionEvent.getX();
            this.zzm = motionEvent.getY();
            this.zzn = motionEvent.getRawX();
            this.zzo = motionEvent.getRawY();
            this.zzd++;
        }
        this.zzp = true;
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final synchronized void zzl(int i10, int i11, int i12) {
        if (this.zzb != null) {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzcd)).booleanValue()) {
                zzj();
            } else {
                this.zzb.recycle();
            }
        }
        DisplayMetrics displayMetrics = this.zzq;
        if (displayMetrics != null) {
            float f10 = displayMetrics.density;
            this.zzb = MotionEvent.obtain(0L, i12, 1, i10 * f10, i11 * f10, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        } else {
            this.zzb = null;
        }
        this.zzp = false;
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final void zzn(StackTraceElement[] stackTraceElementArr) {
        zzaqp zzaqpVar;
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzcn)).booleanValue() || (zzaqpVar = this.zzr) == null) {
            return;
        }
        zzaqpVar.zzb(Arrays.asList(stackTraceElementArr));
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public void zzo(View view) {
    }
}
