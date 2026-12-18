package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.os.SystemClock;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
final class zzom {
    private long zzA;
    private long zzB;
    private long zzC;
    private boolean zzD;
    private long zzE;
    private long zzF;
    private final zzol zza;
    private final long[] zzb;
    private AudioTrack zzc;
    private int zzd;
    private int zze;
    private zzok zzf;
    private int zzg;
    private boolean zzh;
    private long zzi;
    private float zzj;
    private boolean zzk;
    private long zzl;
    private long zzm;
    private Method zzn;
    private long zzo;
    private boolean zzp;
    private boolean zzq;
    private long zzr;
    private long zzs;
    private long zzt;
    private long zzu;
    private int zzv;
    private int zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    public zzom(zzol zzolVar) {
        this.zza = zzolVar;
        int i10 = zzew.zza;
        try {
            this.zzn = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.zzb = new long[10];
    }

    private final long zzl(long j10) {
        return (j10 * 1000000) / ((long) this.zzg);
    }

    private final long zzm() {
        AudioTrack audioTrack = this.zzc;
        audioTrack.getClass();
        if (this.zzx != -9223372036854775807L) {
            return Math.min(this.zzA, ((((SystemClock.elapsedRealtime() * 1000) - this.zzx) * ((long) this.zzg)) / 1000000) + this.zzz);
        }
        int playState = audioTrack.getPlayState();
        long j10 = 0;
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.zzh) {
            if (playState == 2) {
                if (playbackHeadPosition == 0) {
                    this.zzu = this.zzs;
                }
                playState = 2;
            }
            playbackHeadPosition += this.zzu;
        }
        if (zzew.zza <= 29) {
            if (playbackHeadPosition != 0) {
                j10 = playbackHeadPosition;
            } else if (this.zzs > 0 && playState == 3) {
                if (this.zzy == -9223372036854775807L) {
                    this.zzy = SystemClock.elapsedRealtime();
                }
                return this.zzs;
            }
            this.zzy = -9223372036854775807L;
            playbackHeadPosition = j10;
        }
        if (this.zzs > playbackHeadPosition) {
            this.zzt++;
        }
        this.zzs = playbackHeadPosition;
        return playbackHeadPosition + (this.zzt << 32);
    }

    private final void zzn() {
        this.zzl = 0L;
        this.zzw = 0;
        this.zzv = 0;
        this.zzm = 0L;
        this.zzC = 0L;
        this.zzF = 0L;
        this.zzk = false;
    }

    public final int zza(long j10) {
        return this.zze - ((int) (j10 - (zzm() * ((long) this.zzd))));
    }

    public final long zzb(boolean z10) {
        long jZzl;
        Method method;
        zzok zzokVar;
        String str;
        zzom zzomVar = this;
        AudioTrack audioTrack = zzomVar.zzc;
        audioTrack.getClass();
        if (audioTrack.getPlayState() == 3) {
            long jZzl2 = zzomVar.zzl(zzm());
            if (jZzl2 != 0) {
                long jNanoTime = System.nanoTime() / 1000;
                if (jNanoTime - zzomVar.zzm >= 30000) {
                    long[] jArr = zzomVar.zzb;
                    int i10 = zzomVar.zzv;
                    jArr[i10] = jZzl2 - jNanoTime;
                    zzomVar.zzv = (i10 + 1) % 10;
                    int i11 = zzomVar.zzw;
                    if (i11 < 10) {
                        zzomVar.zzw = i11 + 1;
                    }
                    zzomVar.zzm = jNanoTime;
                    zzomVar.zzl = 0L;
                    int i12 = 0;
                    while (true) {
                        int i13 = zzomVar.zzw;
                        if (i12 >= i13) {
                            break;
                        }
                        zzomVar.zzl = (zzomVar.zzb[i12] / ((long) i13)) + zzomVar.zzl;
                        i12++;
                    }
                }
                if (!zzomVar.zzh) {
                    zzok zzokVar2 = zzomVar.zzf;
                    zzokVar2.getClass();
                    if (zzokVar2.zzg(jNanoTime)) {
                        long jZzb = zzokVar2.zzb();
                        long jZza = zzokVar2.zza();
                        if (Math.abs(jZzb - jNanoTime) > 5000000) {
                            zzpa zzpaVar = (zzpa) zzomVar.zza;
                            zzokVar = zzokVar2;
                            str = "Spurious audio timestamp (system clock mismatch): " + jZza + ", " + jZzb + ", " + jNanoTime + ", " + jZzl2 + ", " + zzpaVar.zza.zzF() + ", " + zzpaVar.zza.zzG();
                        } else {
                            zzokVar = zzokVar2;
                            if (Math.abs(zzomVar.zzl(jZza) - jZzl2) > 5000000) {
                                zzpa zzpaVar2 = (zzpa) zzomVar.zza;
                                str = "Spurious audio timestamp (frame position mismatch): " + jZza + ", " + jZzb + ", " + jNanoTime + ", " + jZzl2 + ", " + zzpaVar2.zza.zzF() + ", " + zzpaVar2.zza.zzG();
                            } else {
                                zzokVar.zzc();
                            }
                            zzomVar = this;
                        }
                        zzee.zze("DefaultAudioSink", str);
                        zzokVar.zzd();
                        zzomVar = this;
                    }
                    if (zzomVar.zzq && (method = zzomVar.zzn) != null && jNanoTime - zzomVar.zzr >= 500000) {
                        try {
                            AudioTrack audioTrack2 = zzomVar.zzc;
                            audioTrack2.getClass();
                            Integer num = (Integer) method.invoke(audioTrack2, new Object[0]);
                            int i14 = zzew.zza;
                            long jIntValue = num.intValue();
                            long j10 = zzomVar.zzi;
                            Long.signum(jIntValue);
                            long j11 = (jIntValue * 1000) - j10;
                            zzomVar.zzo = j11;
                            long jMax = Math.max(j11, 0L);
                            zzomVar.zzo = jMax;
                            if (jMax > 5000000) {
                                zzee.zze("DefaultAudioSink", "Ignoring impossibly large audio latency: " + jMax);
                                zzomVar.zzo = 0L;
                            }
                        } catch (Exception unused) {
                            zzomVar.zzn = null;
                        }
                        zzomVar.zzr = jNanoTime;
                    }
                }
            }
        }
        long jNanoTime2 = System.nanoTime() / 1000;
        zzok zzokVar3 = zzomVar.zzf;
        zzokVar3.getClass();
        boolean zZzf = zzokVar3.zzf();
        if (zZzf) {
            jZzl = zzew.zzs(jNanoTime2 - zzokVar3.zzb(), zzomVar.zzj) + zzomVar.zzl(zzokVar3.zza());
        } else {
            jZzl = zzomVar.zzw == 0 ? zzomVar.zzl(zzm()) : zzomVar.zzl + jNanoTime2;
            if (!z10) {
                jZzl = Math.max(0L, jZzl - zzomVar.zzo);
            }
        }
        if (zzomVar.zzD != zZzf) {
            zzomVar.zzF = zzomVar.zzC;
            zzomVar.zzE = zzomVar.zzB;
        }
        long j12 = jNanoTime2 - zzomVar.zzF;
        if (j12 < 1000000) {
            long jZzs = zzew.zzs(j12, zzomVar.zzj) + zzomVar.zzE;
            long j13 = (j12 * 1000) / 1000000;
            jZzl = (((1000 - j13) * jZzs) + (jZzl * j13)) / 1000;
        }
        if (!zzomVar.zzk) {
            long j14 = zzomVar.zzB;
            if (jZzl > j14) {
                zzomVar.zzk = true;
                int i15 = zzew.zza;
                long jCurrentTimeMillis = System.currentTimeMillis() - zzew.zzz(zzew.zzu(zzew.zzz(jZzl - j14), zzomVar.zzj));
                zzpf zzpfVar = ((zzpa) zzomVar.zza).zza;
                if (zzpfVar.zzq != null) {
                    ((zzpk) zzpfVar.zzq).zza.zzc.zzr(jCurrentTimeMillis);
                }
            }
        }
        zzomVar.zzC = jNanoTime2;
        zzomVar.zzB = jZzl;
        zzomVar.zzD = zZzf;
        return jZzl;
    }

    public final void zzc(long j10) {
        this.zzz = zzm();
        this.zzx = SystemClock.elapsedRealtime() * 1000;
        this.zzA = j10;
    }

    public final void zzd() {
        zzn();
        this.zzc = null;
        this.zzf = null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    public final void zze(AudioTrack audioTrack, boolean z10, int i10, int i11, int i12) {
        boolean z11;
        this.zzc = audioTrack;
        this.zzd = i11;
        this.zze = i12;
        this.zzf = new zzok(audioTrack);
        this.zzg = audioTrack.getSampleRate();
        if (!z10 || zzew.zza >= 23) {
            z11 = false;
        } else {
            z11 = true;
            if (i10 != 5) {
                if (i10 == 6) {
                    i10 = 6;
                } else {
                    z11 = false;
                }
            }
        }
        this.zzh = z11;
        boolean zZzW = zzew.zzW(i10);
        this.zzq = zZzW;
        this.zzi = zZzW ? zzl(i12 / i11) : -9223372036854775807L;
        this.zzs = 0L;
        this.zzt = 0L;
        this.zzu = 0L;
        this.zzp = false;
        this.zzx = -9223372036854775807L;
        this.zzy = -9223372036854775807L;
        this.zzr = 0L;
        this.zzo = 0L;
        this.zzj = 1.0f;
    }

    public final void zzf() {
        zzok zzokVar = this.zzf;
        zzokVar.getClass();
        zzokVar.zze();
    }

    public final boolean zzg(long j10) {
        if (j10 > zzm()) {
            return true;
        }
        if (!this.zzh) {
            return false;
        }
        AudioTrack audioTrack = this.zzc;
        audioTrack.getClass();
        return audioTrack.getPlayState() == 2 && zzm() == 0;
    }

    public final boolean zzh() {
        AudioTrack audioTrack = this.zzc;
        audioTrack.getClass();
        return audioTrack.getPlayState() == 3;
    }

    public final boolean zzi(long j10) {
        return this.zzy != -9223372036854775807L && j10 > 0 && SystemClock.elapsedRealtime() - this.zzy >= 200;
    }

    public final boolean zzj(long j10) {
        AudioTrack audioTrack = this.zzc;
        audioTrack.getClass();
        int playState = audioTrack.getPlayState();
        if (this.zzh) {
            if (playState == 2) {
                this.zzp = false;
                return false;
            }
            if (playState == 1) {
                if (zzm() == 0) {
                    return false;
                }
                playState = 1;
            }
        }
        boolean z10 = this.zzp;
        boolean zZzg = zzg(j10);
        this.zzp = zZzg;
        if (z10 && !zZzg && playState != 1) {
            zzol zzolVar = this.zza;
            int i10 = this.zze;
            long jZzz = zzew.zzz(this.zzi);
            zzpa zzpaVar = (zzpa) zzolVar;
            if (zzpaVar.zza.zzq != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                zzpf zzpfVar = zzpaVar.zza;
                ((zzpk) zzpfVar.zzq).zza.zzc.zzt(i10, jZzz, jElapsedRealtime - zzpfVar.zzU);
            }
        }
        return true;
    }

    public final boolean zzk() {
        zzn();
        if (this.zzx != -9223372036854775807L) {
            return false;
        }
        zzok zzokVar = this.zzf;
        zzokVar.getClass();
        zzokVar.zze();
        return true;
    }
}
