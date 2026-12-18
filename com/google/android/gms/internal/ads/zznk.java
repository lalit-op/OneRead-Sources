package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import com.google.android.exoplayer2.PlaybackException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zznk implements zzle, zznl {
    private final Context zza;
    private final zznm zzb;
    private final PlaybackSession zzc;
    private String zzi;
    private PlaybackMetrics.Builder zzj;
    private int zzk;
    private zzbw zzn;
    private zznj zzo;
    private zznj zzp;
    private zznj zzq;
    private zzaf zzr;
    private zzaf zzs;
    private zzaf zzt;
    private boolean zzu;
    private boolean zzv;
    private int zzw;
    private int zzx;
    private int zzy;
    private boolean zzz;
    private final zzcm zze = new zzcm();
    private final zzck zzf = new zzck();
    private final HashMap zzh = new HashMap();
    private final HashMap zzg = new HashMap();
    private final long zzd = SystemClock.elapsedRealtime();
    private int zzl = 0;
    private int zzm = 0;

    private zznk(Context context, PlaybackSession playbackSession) {
        this.zza = context.getApplicationContext();
        this.zzc = playbackSession;
        zzni zzniVar = new zzni(zzni.zza);
        this.zzb = zzniVar;
        zzniVar.zzg(this);
    }

    public static zznk zzb(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new zznk(context, mediaMetricsManager.createPlaybackSession());
    }

    @SuppressLint({"SwitchIntDef"})
    private static int zzr(int i10) {
        switch (zzew.zzl(i10)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case PlaybackException.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED /* 6004 */:
                return 25;
            case PlaybackException.ERROR_CODE_DRM_DISALLOWED_OPERATION /* 6005 */:
                return 26;
            default:
                return 27;
        }
    }

    private final void zzs() {
        PlaybackMetrics.Builder builder = this.zzj;
        if (builder != null && this.zzz) {
            builder.setAudioUnderrunCount(this.zzy);
            this.zzj.setVideoFramesDropped(this.zzw);
            this.zzj.setVideoFramesPlayed(this.zzx);
            Long l10 = (Long) this.zzg.get(this.zzi);
            this.zzj.setNetworkTransferDurationMillis(l10 == null ? 0L : l10.longValue());
            Long l11 = (Long) this.zzh.get(this.zzi);
            this.zzj.setNetworkBytesRead(l11 == null ? 0L : l11.longValue());
            this.zzj.setStreamSource((l11 == null || l11.longValue() <= 0) ? 0 : 1);
            this.zzc.reportPlaybackMetrics(this.zzj.build());
        }
        this.zzj = null;
        this.zzi = null;
        this.zzy = 0;
        this.zzw = 0;
        this.zzx = 0;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzz = false;
    }

    private final void zzt(long j10, zzaf zzafVar, int i10) {
        if (zzew.zzU(this.zzs, zzafVar)) {
            return;
        }
        int i11 = this.zzs == null ? 1 : 0;
        this.zzs = zzafVar;
        zzx(0, j10, zzafVar, i11);
    }

    private final void zzu(long j10, zzaf zzafVar, int i10) {
        if (zzew.zzU(this.zzt, zzafVar)) {
            return;
        }
        int i11 = this.zzt == null ? 1 : 0;
        this.zzt = zzafVar;
        zzx(2, j10, zzafVar, i11);
    }

    @RequiresNonNull({"metricsBuilder"})
    private final void zzv(zzcn zzcnVar, zzss zzssVar) {
        int iZza;
        PlaybackMetrics.Builder builder = this.zzj;
        if (zzssVar == null || (iZza = zzcnVar.zza(zzssVar.zza)) == -1) {
            return;
        }
        int i10 = 0;
        zzcnVar.zzd(iZza, this.zzf, false);
        zzcnVar.zze(this.zzf.zzd, this.zze, 0L);
        zzay zzayVar = this.zze.zzd.zzd;
        if (zzayVar != null) {
            int iZzp = zzew.zzp(zzayVar.zza);
            if (iZzp == 0) {
                i10 = 3;
            } else if (iZzp != 1) {
                i10 = iZzp != 2 ? 1 : 4;
            } else {
                i10 = 5;
            }
        }
        builder.setStreamType(i10);
        zzcm zzcmVar = this.zze;
        if (zzcmVar.zzn != -9223372036854775807L && !zzcmVar.zzl && !zzcmVar.zzi && !zzcmVar.zzb()) {
            builder.setMediaDurationMillis(zzew.zzz(this.zze.zzn));
        }
        builder.setPlaybackType(true != this.zze.zzb() ? 1 : 2);
        this.zzz = true;
    }

    private final void zzw(long j10, zzaf zzafVar, int i10) {
        if (zzew.zzU(this.zzr, zzafVar)) {
            return;
        }
        int i11 = this.zzr == null ? 1 : 0;
        this.zzr = zzafVar;
        zzx(1, j10, zzafVar, i11);
    }

    private final void zzx(int i10, long j10, zzaf zzafVar, int i11) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i10).setTimeSinceCreatedMillis(j10 - this.zzd);
        if (zzafVar != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(i11 != 1 ? 1 : 2);
            String str = zzafVar.zzl;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = zzafVar.zzm;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = zzafVar.zzj;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i12 = zzafVar.zzi;
            if (i12 != -1) {
                timeSinceCreatedMillis.setBitrate(i12);
            }
            int i13 = zzafVar.zzr;
            if (i13 != -1) {
                timeSinceCreatedMillis.setWidth(i13);
            }
            int i14 = zzafVar.zzs;
            if (i14 != -1) {
                timeSinceCreatedMillis.setHeight(i14);
            }
            int i15 = zzafVar.zzz;
            if (i15 != -1) {
                timeSinceCreatedMillis.setChannelCount(i15);
            }
            int i16 = zzafVar.zzA;
            if (i16 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i16);
            }
            String str4 = zzafVar.zzd;
            if (str4 != null) {
                String[] strArrZzah = zzew.zzah(str4, "-");
                Pair pairCreate = Pair.create(strArrZzah[0], strArrZzah.length >= 2 ? strArrZzah[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f10 = zzafVar.zzt;
            if (f10 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f10);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.zzz = true;
        this.zzc.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }

    @EnsuresNonNullIf(expression = {"#1"}, result = true)
    private final boolean zzy(zznj zznjVar) {
        return zznjVar != null && zznjVar.zzc.equals(this.zzb.zzd());
    }

    public final LogSessionId zza() {
        return this.zzc.getSessionId();
    }

    @Override // com.google.android.gms.internal.ads.zznl
    public final void zzc(zzlc zzlcVar, String str) {
        zzss zzssVar = zzlcVar.zzd;
        if (zzssVar == null || !zzssVar.zzb()) {
            zzs();
            this.zzi = str;
            this.zzj = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.0.0-beta03");
            zzv(zzlcVar.zzb, zzlcVar.zzd);
        }
    }

    @Override // com.google.android.gms.internal.ads.zznl
    public final void zzd(zzlc zzlcVar, String str, boolean z10) {
        zzss zzssVar = zzlcVar.zzd;
        if ((zzssVar == null || !zzssVar.zzb()) && str.equals(this.zzi)) {
            zzs();
        }
        this.zzg.remove(str);
        this.zzh.remove(str);
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final /* synthetic */ void zze(zzlc zzlcVar, zzaf zzafVar, zzhc zzhcVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final void zzf(zzlc zzlcVar, int i10, long j10, long j11) {
        zzss zzssVar = zzlcVar.zzd;
        if (zzssVar != null) {
            String strZze = this.zzb.zze(zzlcVar.zzb, zzssVar);
            Long l10 = (Long) this.zzh.get(strZze);
            Long l11 = (Long) this.zzg.get(strZze);
            this.zzh.put(strZze, Long.valueOf((l10 == null ? 0L : l10.longValue()) + j10));
            this.zzg.put(strZze, Long.valueOf((l11 != null ? l11.longValue() : 0L) + ((long) i10)));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final void zzg(zzlc zzlcVar, zzso zzsoVar) {
        zzss zzssVar = zzlcVar.zzd;
        if (zzssVar == null) {
            return;
        }
        zzaf zzafVar = zzsoVar.zzb;
        zzafVar.getClass();
        zznj zznjVar = new zznj(zzafVar, 0, this.zzb.zze(zzlcVar.zzb, zzssVar));
        int i10 = zzsoVar.zza;
        if (i10 != 0) {
            if (i10 == 1) {
                this.zzp = zznjVar;
                return;
            } else if (i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                this.zzq = zznjVar;
                return;
            }
        }
        this.zzo = zznjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final /* synthetic */ void zzh(zzlc zzlcVar, int i10, long j10) {
    }

    /* JADX WARN: Code duplicated, block: B:141:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x01ef A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:149:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:150:0x0205  */
    /* JADX WARN: Code duplicated, block: B:152:0x020b  */
    /* JADX WARN: Code duplicated, block: B:153:0x0217  */
    /* JADX WARN: Code duplicated, block: B:155:0x021b  */
    /* JADX WARN: Code duplicated, block: B:156:0x021f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0223  */
    /* JADX WARN: Code duplicated, block: B:159:0x022d  */
    /* JADX WARN: Code duplicated, block: B:161:0x0231  */
    /* JADX WARN: Code duplicated, block: B:162:0x023b  */
    /* JADX WARN: Code duplicated, block: B:164:0x0241  */
    /* JADX WARN: Code duplicated, block: B:166:0x0251  */
    /* JADX WARN: Code duplicated, block: B:176:0x029a  */
    /* JADX WARN: Code duplicated, block: B:178:0x029f  */
    /* JADX WARN: Code duplicated, block: B:180:0x02a4  */
    @Override // com.google.android.gms.internal.ads.zzle
    public final void zzi(zzcg zzcgVar, zzld zzldVar) {
        int i10;
        int i11;
        int iZzr;
        int errorCode;
        int iZzm;
        zzx zzxVar;
        int i12;
        int i13;
        if (zzldVar.zzb() != 0) {
            for (int i14 = 0; i14 < zzldVar.zzb(); i14++) {
                int iZza = zzldVar.zza(i14);
                zzlc zzlcVarZzc = zzldVar.zzc(iZza);
                if (iZza == 0) {
                    this.zzb.zzj(zzlcVarZzc);
                } else if (iZza == 11) {
                    this.zzb.zzi(zzlcVarZzc, this.zzk);
                } else {
                    this.zzb.zzh(zzlcVarZzc);
                }
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (zzldVar.zzd(0)) {
                zzlc zzlcVarZzc2 = zzldVar.zzc(0);
                if (this.zzj != null) {
                    zzv(zzlcVarZzc2.zzb, zzlcVarZzc2.zzd);
                }
            }
            if (zzldVar.zzd(2) && this.zzj != null) {
                zzfqk zzfqkVarZza = zzcgVar.zzr().zza();
                int size = zzfqkVarZza.size();
                int i15 = 0;
                loop1: while (true) {
                    if (i15 >= size) {
                        zzxVar = null;
                        break;
                    }
                    zzcx zzcxVar = (zzcx) zzfqkVarZza.get(i15);
                    int i16 = 0;
                    while (true) {
                        int i17 = zzcxVar.zzb;
                        i13 = i15 + 1;
                        if (i16 <= 0) {
                            if (zzcxVar.zzd(i16) && (zzxVar = zzcxVar.zzb(i16).zzp) != null) {
                                break loop1;
                            } else {
                                i16++;
                            }
                        }
                    }
                    i15 = i13;
                }
                if (zzxVar != null) {
                    PlaybackMetrics.Builder builder = this.zzj;
                    int i18 = zzew.zza;
                    int i19 = 0;
                    while (true) {
                        if (i19 >= zzxVar.zzb) {
                            i12 = 1;
                            break;
                        }
                        UUID uuid = zzxVar.zza(i19).zza;
                        if (uuid.equals(zzo.zzd)) {
                            i12 = 3;
                            break;
                        } else if (uuid.equals(zzo.zze)) {
                            i12 = 2;
                            break;
                        } else {
                            if (uuid.equals(zzo.zzc)) {
                                i12 = 6;
                                break;
                            }
                            i19++;
                        }
                    }
                    builder.setDrmType(i12);
                }
            }
            if (zzldVar.zzd(1011)) {
                this.zzy++;
            }
            zzbw zzbwVar = this.zzn;
            if (zzbwVar != null) {
                Context context = this.zza;
                if (zzbwVar.zzb == 1001) {
                    iZzr = 20;
                } else {
                    zzhj zzhjVar = (zzhj) zzbwVar;
                    boolean z10 = zzhjVar.zze == 1;
                    int i20 = zzhjVar.zzi;
                    Throwable cause = zzbwVar.getCause();
                    cause.getClass();
                    if (cause instanceof IOException) {
                        if (cause instanceof zzgb) {
                            iZzm = ((zzgb) cause).zzd;
                            iZzr = 5;
                        } else if ((cause instanceof zzga) || (cause instanceof zzbu)) {
                            iZzr = 11;
                        } else {
                            boolean z11 = cause instanceof zzfz;
                            if (z11 || (cause instanceof zzgj)) {
                                if (zzel.zzb(context).zza() == 1) {
                                    iZzr = 3;
                                } else {
                                    Throwable cause2 = cause.getCause();
                                    if (cause2 instanceof UnknownHostException) {
                                        iZzr = 6;
                                    } else if (cause2 instanceof SocketTimeoutException) {
                                        iZzr = 7;
                                    } else {
                                        iZzr = (z11 && ((zzfz) cause).zzc == 1) ? 4 : 8;
                                    }
                                }
                            } else if (zzbwVar.zzb == 1002) {
                                iZzr = 21;
                            } else if (cause instanceof zzpr) {
                                Throwable cause3 = cause.getCause();
                                cause3.getClass();
                                int i21 = zzew.zza;
                                if (i21 >= 21 && (cause3 instanceof MediaDrm.MediaDrmStateException)) {
                                    errorCode = zzew.zzm(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                    iZzm = errorCode;
                                    iZzr = zzr(errorCode);
                                } else if (i21 >= 23 && (cause3 instanceof MediaDrmResetException)) {
                                    iZzr = 27;
                                } else if (cause3 instanceof NotProvisionedException) {
                                    iZzr = 24;
                                } else if (cause3 instanceof DeniedByServerException) {
                                    iZzr = 29;
                                } else if (cause3 instanceof zzqc) {
                                    iZzr = 23;
                                } else {
                                    iZzr = cause3 instanceof zzpp ? 28 : 30;
                                }
                            } else if ((cause instanceof zzfv) && (cause.getCause() instanceof FileNotFoundException)) {
                                Throwable cause4 = cause.getCause();
                                cause4.getClass();
                                Throwable cause5 = cause4.getCause();
                                iZzr = (zzew.zza >= 21 && (cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? 32 : 31;
                            } else {
                                iZzr = 9;
                            }
                        }
                    } else if (z10) {
                        iZzr = 35;
                        if (i20 != 0 && i20 != 1) {
                            if (!z10 && i20 == 3) {
                                iZzr = 15;
                            } else if (!z10 && i20 == 2) {
                                iZzr = 23;
                            } else if (cause instanceof zzqz) {
                                iZzm = zzew.zzm(((zzqz) cause).zzd);
                                iZzr = 13;
                            } else if (cause instanceof zzqv) {
                                iZzm = zzew.zzm(((zzqv) cause).zzb);
                                iZzr = 14;
                            } else if (cause instanceof OutOfMemoryError) {
                                iZzr = 14;
                            } else if (cause instanceof zzoe) {
                                iZzm = ((zzoe) cause).zza;
                                iZzr = 17;
                            } else if (cause instanceof zzoh) {
                                iZzm = ((zzoh) cause).zza;
                                iZzr = 18;
                            } else {
                                int i22 = zzew.zza;
                                if (cause instanceof MediaCodec.CryptoException) {
                                    errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                                    iZzm = errorCode;
                                    iZzr = zzr(errorCode);
                                } else {
                                    iZzr = 22;
                                }
                            }
                        }
                    } else if (!z10) {
                        if (!z10) {
                        }
                        if (cause instanceof zzqz) {
                            iZzm = zzew.zzm(((zzqz) cause).zzd);
                            iZzr = 13;
                        } else if (cause instanceof zzqv) {
                            iZzm = zzew.zzm(((zzqv) cause).zzb);
                            iZzr = 14;
                        } else if (cause instanceof OutOfMemoryError) {
                            iZzr = 14;
                        } else if (cause instanceof zzoe) {
                            iZzm = ((zzoe) cause).zza;
                            iZzr = 17;
                        } else if (cause instanceof zzoh) {
                            iZzm = ((zzoh) cause).zza;
                            iZzr = 18;
                        } else {
                            int i23 = zzew.zza;
                            if (cause instanceof MediaCodec.CryptoException) {
                                errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                                iZzm = errorCode;
                                iZzr = zzr(errorCode);
                            } else {
                                iZzr = 22;
                            }
                        }
                    } else {
                        if (!z10) {
                        }
                        if (cause instanceof zzqz) {
                            iZzm = zzew.zzm(((zzqz) cause).zzd);
                            iZzr = 13;
                        } else if (cause instanceof zzqv) {
                            iZzm = zzew.zzm(((zzqv) cause).zzb);
                            iZzr = 14;
                        } else if (cause instanceof OutOfMemoryError) {
                            iZzr = 14;
                        } else if (cause instanceof zzoe) {
                            iZzm = ((zzoe) cause).zza;
                            iZzr = 17;
                        } else if (cause instanceof zzoh) {
                            iZzm = ((zzoh) cause).zza;
                            iZzr = 18;
                        } else {
                            int i24 = zzew.zza;
                            if (cause instanceof MediaCodec.CryptoException) {
                                errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                                iZzm = errorCode;
                                iZzr = zzr(errorCode);
                            } else {
                                iZzr = 22;
                            }
                        }
                    }
                    this.zzc.reportPlaybackErrorEvent(new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.zzd).setErrorCode(iZzr).setSubErrorCode(iZzm).setException(zzbwVar).build());
                    this.zzz = true;
                    this.zzn = null;
                }
                iZzm = 0;
                this.zzc.reportPlaybackErrorEvent(new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.zzd).setErrorCode(iZzr).setSubErrorCode(iZzm).setException(zzbwVar).build());
                this.zzz = true;
                this.zzn = null;
            }
            if (zzldVar.zzd(2)) {
                zzcy zzcyVarZzr = zzcgVar.zzr();
                boolean zZzb = zzcyVarZzr.zzb(2);
                boolean zZzb2 = zzcyVarZzr.zzb(1);
                boolean zZzb3 = zzcyVarZzr.zzb(3);
                if (zZzb || zZzb2) {
                    if (!zZzb) {
                        zzw(jElapsedRealtime, null, 0);
                    }
                    if (!zZzb2) {
                        zzt(jElapsedRealtime, null, 0);
                    }
                    if (!zZzb3) {
                        zzu(jElapsedRealtime, null, 0);
                    }
                } else if (zZzb3) {
                    zZzb3 = true;
                    if (!zZzb) {
                        zzw(jElapsedRealtime, null, 0);
                    }
                    if (!zZzb2) {
                        zzt(jElapsedRealtime, null, 0);
                    }
                    if (!zZzb3) {
                        zzu(jElapsedRealtime, null, 0);
                    }
                }
            }
            if (zzy(this.zzo)) {
                zzaf zzafVar = this.zzo.zza;
                if (zzafVar.zzs != -1) {
                    zzw(jElapsedRealtime, zzafVar, 0);
                    this.zzo = null;
                }
            }
            if (zzy(this.zzp)) {
                zzt(jElapsedRealtime, this.zzp.zza, 0);
                this.zzp = null;
            }
            if (zzy(this.zzq)) {
                zzu(jElapsedRealtime, this.zzq.zza, 0);
                this.zzq = null;
            }
            switch (zzel.zzb(this.zza).zza()) {
                case 0:
                    i10 = 0;
                    break;
                case 1:
                    i10 = 9;
                    break;
                case 2:
                    i10 = 2;
                    break;
                case 3:
                    i10 = 4;
                    break;
                case 4:
                    i10 = 5;
                    break;
                case 5:
                    i10 = 6;
                    break;
                case 6:
                case 8:
                default:
                    i10 = 1;
                    break;
                case 7:
                    i10 = 3;
                    break;
                case 9:
                    i10 = 8;
                    break;
                case 10:
                    i10 = 7;
                    break;
            }
            if (i10 != this.zzm) {
                this.zzm = i10;
                this.zzc.reportNetworkEvent(new NetworkEvent.Builder().setNetworkType(i10).setTimeSinceCreatedMillis(jElapsedRealtime - this.zzd).build());
            }
            if (zzcgVar.zzi() != 2) {
                this.zzu = false;
            }
            if (((zzks) zzcgVar).zzF() == null) {
                this.zzv = false;
            } else if (zzldVar.zzd(10)) {
                this.zzv = true;
            }
            int iZzi = zzcgVar.zzi();
            if (this.zzu) {
                i11 = 5;
            } else if (this.zzv) {
                i11 = 13;
            } else {
                i11 = 4;
                if (iZzi == 4) {
                    i11 = 11;
                } else if (iZzi == 2) {
                    int i25 = this.zzl;
                    if (i25 == 0 || i25 == 2) {
                        i11 = 2;
                    } else if (zzcgVar.zzy()) {
                        i11 = zzcgVar.zzj() != 0 ? 10 : 6;
                    } else {
                        i11 = 7;
                    }
                } else if (iZzi != 3) {
                    i11 = (iZzi != 1 || this.zzl == 0) ? this.zzl : 12;
                } else if (zzcgVar.zzy()) {
                    i11 = zzcgVar.zzj() != 0 ? 9 : 3;
                }
            }
            if (this.zzl != i11) {
                this.zzl = i11;
                this.zzz = true;
                this.zzc.reportPlaybackStateEvent(new PlaybackStateEvent.Builder().setState(this.zzl).setTimeSinceCreatedMillis(jElapsedRealtime - this.zzd).build());
            }
            if (zzldVar.zzd(1028)) {
                this.zzb.zzf(zzldVar.zzc(1028));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final void zzj(zzlc zzlcVar, zzsj zzsjVar, zzso zzsoVar, IOException iOException, boolean z10) {
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final /* synthetic */ void zzk(zzlc zzlcVar, int i10) {
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final void zzl(zzlc zzlcVar, zzbw zzbwVar) {
        this.zzn = zzbwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final void zzm(zzlc zzlcVar, zzcf zzcfVar, zzcf zzcfVar2, int i10) {
        if (i10 == 1) {
            this.zzu = true;
            i10 = 1;
        }
        this.zzk = i10;
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final /* synthetic */ void zzn(zzlc zzlcVar, Object obj, long j10) {
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final void zzo(zzlc zzlcVar, zzhb zzhbVar) {
        this.zzw += zzhbVar.zzg;
        this.zzx += zzhbVar.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final /* synthetic */ void zzp(zzlc zzlcVar, zzaf zzafVar, zzhc zzhcVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final void zzq(zzlc zzlcVar, zzda zzdaVar) {
        zznj zznjVar = this.zzo;
        if (zznjVar != null) {
            zzaf zzafVar = zznjVar.zza;
            if (zzafVar.zzs == -1) {
                zzad zzadVarZzb = zzafVar.zzb();
                zzadVarZzb.zzX(zzdaVar.zzc);
                zzadVarZzb.zzF(zzdaVar.zzd);
                this.zzo = new zznj(zzadVarZzb.zzY(), 0, zznjVar.zzc);
            }
        }
    }
}
