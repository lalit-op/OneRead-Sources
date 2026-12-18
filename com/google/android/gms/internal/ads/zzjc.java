package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import com.google.android.exoplayer2.PlaybackException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
final class zzjc extends zzm implements zzhu {
    public static final /* synthetic */ int zzd = 0;
    private final zzkz zzA;
    private final zzla zzB;
    private final long zzC;
    private int zzD;
    private int zzE;
    private boolean zzF;
    private int zzG;
    private zzkq zzH;
    private zzcc zzI;
    private zzbm zzJ;
    private zzbm zzK;
    private zzaf zzL;
    private zzaf zzM;
    private AudioTrack zzN;
    private Object zzO;
    private Surface zzP;
    private int zzQ;
    private zzeo zzR;
    private zzhb zzS;
    private zzhb zzT;
    private int zzU;
    private zzk zzV;
    private float zzW;
    private boolean zzX;
    private zzdk zzY;
    private boolean zzZ;
    private boolean zzaa;
    private zzt zzab;
    private zzda zzac;
    private zzbm zzad;
    private zzkh zzae;
    private int zzaf;
    private long zzag;
    private final zzip zzah;
    private zzum zzai;
    final zzwl zzb;
    final zzcc zzc;
    private final zzdo zze;
    private final Context zzf;
    private final zzcg zzg;
    private final zzkn[] zzh;
    private final zzwk zzi;
    private final zzdv zzj;
    private final zzjm zzk;
    private final zzeb zzl;
    private final CopyOnWriteArraySet zzm;
    private final zzck zzn;
    private final List zzo;
    private final boolean zzp;
    private final zzsr zzq;
    private final zzlb zzr;
    private final Looper zzs;
    private final zzws zzt;
    private final zzdm zzu;
    private final zziy zzv;
    private final zzja zzw;
    private final zzgv zzx;
    private final zzgz zzy;
    private final zzky zzz;

    static {
        zzbh.zzb("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.google.android.gms.internal.ads.zzlb, com.google.android.gms.internal.ads.zzwr, java.lang.Object] */
    @SuppressLint({"HandlerLeak"})
    public zzjc(zzht zzhtVar, zzcg zzcgVar) {
        Object obj;
        zzdo zzdoVar = new zzdo(zzdm.zza);
        this.zze = zzdoVar;
        try {
            zzee.zzd("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.0.0-beta03] [" + zzew.zze + "]");
            Context applicationContext = zzhtVar.zza.getApplicationContext();
            this.zzf = applicationContext;
            ?? Apply = zzhtVar.zzh.apply(zzhtVar.zzb);
            this.zzr = Apply;
            this.zzV = zzhtVar.zzj;
            this.zzQ = zzhtVar.zzk;
            this.zzX = false;
            this.zzC = zzhtVar.zzo;
            zziy zziyVar = new zziy(this, null);
            this.zzv = zziyVar;
            zzja zzjaVar = new zzja(0 == true ? 1 : 0);
            this.zzw = zzjaVar;
            Handler handler = new Handler(zzhtVar.zzi);
            zzkn[] zzknVarArrZza = ((zzhn) zzhtVar.zzc).zza.zza(handler, zziyVar, zziyVar, zziyVar, zziyVar);
            this.zzh = zzknVarArrZza;
            int length = zzknVarArrZza.length;
            zzwk zzwkVar = (zzwk) zzhtVar.zze.zza();
            this.zzi = zzwkVar;
            this.zzq = zzht.zza(((zzho) zzhtVar.zzd).zza);
            zzww zzwwVarZzg = zzww.zzg(((zzhr) zzhtVar.zzg).zza);
            this.zzt = zzwwVarZzg;
            this.zzp = zzhtVar.zzl;
            this.zzH = zzhtVar.zzm;
            Looper looper = zzhtVar.zzi;
            this.zzs = looper;
            zzdm zzdmVar = zzhtVar.zzb;
            this.zzu = zzdmVar;
            this.zzg = zzcgVar;
            zzeb zzebVar = new zzeb(looper, zzdmVar, new zzdz() { // from class: com.google.android.gms.internal.ads.zzio
                @Override // com.google.android.gms.internal.ads.zzdz
                public final void zza(Object obj2, zzaa zzaaVar) {
                }
            });
            this.zzl = zzebVar;
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.zzm = copyOnWriteArraySet;
            this.zzo = new ArrayList();
            this.zzai = new zzum(0);
            int length2 = zzknVarArrZza.length;
            zzwl zzwlVar = new zzwl(new zzkp[2], new zzwe[2], zzcy.zza, null);
            this.zzb = zzwlVar;
            this.zzn = new zzck();
            zzca zzcaVar = new zzca();
            zzcaVar.zzc(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 22, 23, 24, 25, 26, 27, 28);
            zzwkVar.zzl();
            zzcaVar.zzd(29, true);
            zzcc zzccVarZze = zzcaVar.zze();
            this.zzc = zzccVarZze;
            zzca zzcaVar2 = new zzca();
            zzcaVar2.zzb(zzccVarZze);
            zzcaVar2.zza(4);
            zzcaVar2.zza(10);
            this.zzI = zzcaVar2.zze();
            this.zzj = zzdmVar.zzb(looper, null);
            zzip zzipVar = new zzip(this);
            this.zzah = zzipVar;
            this.zzae = zzkh.zzg(zzwlVar);
            Apply.zzS(zzcgVar, looper);
            int i10 = zzew.zza;
            this.zzk = new zzjm(zzknVarArrZza, zzwkVar, zzwlVar, (zzjp) zzhtVar.zzf.zza(), zzwwVarZzg, 0, false, Apply, this.zzH, zzhtVar.zzr, zzhtVar.zzn, false, looper, zzdmVar, zzipVar, i10 < 31 ? new zzno() : zzir.zza(applicationContext, this, zzhtVar.zzp), null, null);
            this.zzW = 1.0f;
            zzbm zzbmVar = zzbm.zza;
            this.zzJ = zzbmVar;
            this.zzK = zzbmVar;
            this.zzad = zzbmVar;
            this.zzaf = -1;
            if (i10 >= 21) {
                this.zzU = zzew.zzi(applicationContext);
                obj = null;
            } else {
                AudioTrack audioTrack = this.zzN;
                if (audioTrack == null || audioTrack.getAudioSessionId() == 0) {
                    obj = null;
                } else {
                    this.zzN.release();
                    obj = null;
                    this.zzN = null;
                }
                if (this.zzN == null) {
                    this.zzN = new AudioTrack(3, 4000, 4, 2, 2, 0, 0);
                }
                this.zzU = this.zzN.getAudioSessionId();
            }
            this.zzY = zzdk.zza;
            this.zzZ = true;
            Apply.getClass();
            zzebVar.zzb(Apply);
            zzwwVarZzg.zze(new Handler(looper), Apply);
            copyOnWriteArraySet.add(zziyVar);
            this.zzx = new zzgv(zzhtVar.zza, handler, zziyVar);
            this.zzy = new zzgz(zzhtVar.zza, handler, zziyVar);
            zzew.zzU(obj, obj);
            zzky zzkyVar = new zzky(zzhtVar.zza, handler, zziyVar);
            this.zzz = zzkyVar;
            int i11 = this.zzV.zzc;
            zzkyVar.zzf(3);
            this.zzA = new zzkz(zzhtVar.zza);
            this.zzB = new zzla(zzhtVar.zza);
            this.zzab = zzal(zzkyVar);
            this.zzac = zzda.zza;
            this.zzR = zzeo.zza;
            zzwkVar.zzi(this.zzV);
            zzap(1, 10, Integer.valueOf(this.zzU));
            zzap(2, 10, Integer.valueOf(this.zzU));
            zzap(1, 3, this.zzV);
            zzap(2, 4, Integer.valueOf(this.zzQ));
            zzap(2, 5, 0);
            zzap(1, 9, Boolean.valueOf(this.zzX));
            zzap(2, 7, zzjaVar);
            zzap(6, 8, zzjaVar);
            zzdoVar.zze();
        } catch (Throwable th2) {
            this.zze.zze();
            throw th2;
        }
    }

    public static /* bridge */ /* synthetic */ void zzW(zzjc zzjcVar, SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        zzjcVar.zzar(surface);
        zzjcVar.zzP = surface;
    }

    private final int zzaf() {
        if (this.zzae.zza.zzo()) {
            return this.zzaf;
        }
        zzkh zzkhVar = this.zzae;
        return zzkhVar.zza.zzn(zzkhVar.zzb.zza, this.zzn).zzd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzag(boolean z10, int i10) {
        return (!z10 || i10 == 1) ? 1 : 2;
    }

    private final long zzah(zzkh zzkhVar) {
        if (zzkhVar.zza.zzo()) {
            return zzew.zzv(this.zzag);
        }
        if (zzkhVar.zzb.zzb()) {
            return zzkhVar.zzr;
        }
        zzcn zzcnVar = zzkhVar.zza;
        zzss zzssVar = zzkhVar.zzb;
        long j10 = zzkhVar.zzr;
        zzaj(zzcnVar, zzssVar, j10);
        return j10;
    }

    private static long zzai(zzkh zzkhVar) {
        zzcm zzcmVar = new zzcm();
        zzck zzckVar = new zzck();
        zzkhVar.zza.zzn(zzkhVar.zzb.zza, zzckVar);
        long j10 = zzkhVar.zzc;
        if (j10 != -9223372036854775807L) {
            return j10;
        }
        long j11 = zzkhVar.zza.zze(zzckVar.zzd, zzcmVar, 0L).zzm;
        return 0L;
    }

    private final long zzaj(zzcn zzcnVar, zzss zzssVar, long j10) {
        zzcnVar.zzn(zzssVar.zza, this.zzn);
        return j10;
    }

    private final Pair zzak(zzcn zzcnVar, int i10, long j10) {
        if (zzcnVar.zzo()) {
            this.zzaf = i10;
            if (j10 == -9223372036854775807L) {
                j10 = 0;
            }
            this.zzag = j10;
            return null;
        }
        if (i10 == -1 || i10 >= zzcnVar.zzc()) {
            i10 = zzcnVar.zzg(false);
            long j11 = zzcnVar.zze(i10, this.zza, 0L).zzm;
            j10 = zzew.zzz(0L);
        }
        return zzcnVar.zzl(this.zza, this.zzn, i10, zzew.zzv(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzt zzal(zzky zzkyVar) {
        return new zzt(0, zzkyVar.zzb(), zzkyVar.zza());
    }

    private final zzkh zzam(zzkh zzkhVar, zzcn zzcnVar, Pair pair) {
        long jZzg;
        zzkh zzkhVarZzb;
        zzdl.zzd(zzcnVar.zzo() || pair != null);
        zzcn zzcnVar2 = zzkhVar.zza;
        zzkh zzkhVarZzf = zzkhVar.zzf(zzcnVar);
        if (zzcnVar.zzo()) {
            zzss zzssVarZzh = zzkh.zzh();
            long jZzv = zzew.zzv(this.zzag);
            zzkh zzkhVarZza = zzkhVarZzf.zzb(zzssVarZzh, jZzv, jZzv, jZzv, 0L, zzur.zza, this.zzb, zzfqk.zzo()).zza(zzssVarZzh);
            zzkhVarZza.zzp = zzkhVarZza.zzr;
            return zzkhVarZza;
        }
        Object obj = zzkhVarZzf.zzb.zza;
        int i10 = zzew.zza;
        boolean z10 = !obj.equals(pair.first);
        zzss zzssVar = z10 ? new zzss(pair.first) : zzkhVarZzf.zzb;
        long jLongValue = ((Long) pair.second).longValue();
        long jZzv2 = zzew.zzv(zzm());
        if (!zzcnVar2.zzo()) {
            zzcnVar2.zzn(obj, this.zzn);
        }
        if (z10 || jLongValue < jZzv2) {
            zzdl.zzf(!zzssVar.zzb());
            zzkh zzkhVarZza2 = zzkhVarZzf.zzb(zzssVar, jLongValue, jLongValue, jLongValue, 0L, z10 ? zzur.zza : zzkhVarZzf.zzh, z10 ? this.zzb : zzkhVarZzf.zzi, z10 ? zzfqk.zzo() : zzkhVarZzf.zzj).zza(zzssVar);
            zzkhVarZza2.zzp = jLongValue;
            return zzkhVarZza2;
        }
        if (jLongValue == jZzv2) {
            int iZza = zzcnVar.zza(zzkhVarZzf.zzk.zza);
            if (iZza != -1 && zzcnVar.zzd(iZza, this.zzn, false).zzd == zzcnVar.zzn(zzssVar.zza, this.zzn).zzd) {
                return zzkhVarZzf;
            }
            zzcnVar.zzn(zzssVar.zza, this.zzn);
            jZzg = zzssVar.zzb() ? this.zzn.zzg(zzssVar.zzb, zzssVar.zzc) : this.zzn.zze;
            zzkhVarZzb = zzkhVarZzf.zzb(zzssVar, zzkhVarZzf.zzr, zzkhVarZzf.zzr, zzkhVarZzf.zzd, jZzg - zzkhVarZzf.zzr, zzkhVarZzf.zzh, zzkhVarZzf.zzi, zzkhVarZzf.zzj).zza(zzssVar);
        } else {
            zzdl.zzf(!zzssVar.zzb());
            long jMax = Math.max(0L, zzkhVarZzf.zzq - (jLongValue - jZzv2));
            jZzg = zzkhVarZzf.zzp;
            if (zzkhVarZzf.zzk.equals(zzkhVarZzf.zzb)) {
                jZzg = jLongValue + jMax;
            }
            zzkhVarZzb = zzkhVarZzf.zzb(zzssVar, jLongValue, jLongValue, jLongValue, jMax, zzkhVarZzf.zzh, zzkhVarZzf.zzi, zzkhVarZzf.zzj);
        }
        zzkhVarZzb.zzp = jZzg;
        return zzkhVarZzb;
    }

    private final zzkk zzan(zzkj zzkjVar) {
        int iZzaf = zzaf();
        zzjm zzjmVar = this.zzk;
        return new zzkk(zzjmVar, zzkjVar, this.zzae.zza, iZzaf == -1 ? 0 : iZzaf, this.zzu, zzjmVar.zzb());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzao(final int i10, final int i11) {
        if (i10 == this.zzR.zzb() && i11 == this.zzR.zza()) {
            return;
        }
        this.zzR = new zzeo(i10, i11);
        zzeb zzebVar = this.zzl;
        zzebVar.zzd(24, new zzdy() { // from class: com.google.android.gms.internal.ads.zzhw
            @Override // com.google.android.gms.internal.ads.zzdy
            public final void zza(Object obj) {
                int i12 = i10;
                int i13 = i11;
                int i14 = zzjc.zzd;
                ((zzcd) obj).zzr(i12, i13);
            }
        });
        zzebVar.zzc();
        zzap(2, 13, new zzeo(i10, i11));
    }

    private final void zzap(int i10, int i11, Object obj) {
        zzkn[] zzknVarArr = this.zzh;
        int length = zzknVarArr.length;
        for (int i12 = 0; i12 < 2; i12++) {
            zzkn zzknVar = zzknVarArr[i12];
            if (zzknVar.zzb() == i10) {
                zzkk zzkkVarZzan = zzan(zzknVar);
                zzkkVarZzan.zzf(i11);
                zzkkVarZzan.zze(obj);
                zzkkVarZzan.zzd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzaq() {
        zzap(1, 2, Float.valueOf(this.zzW * this.zzy.zza()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzar(Object obj) {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        zzkn[] zzknVarArr = this.zzh;
        int length = zzknVarArr.length;
        int i10 = 0;
        while (true) {
            z10 = true;
            if (i10 >= 2) {
                break;
            }
            zzkn zzknVar = zzknVarArr[i10];
            if (zzknVar.zzb() == 2) {
                zzkk zzkkVarZzan = zzan(zzknVar);
                zzkkVarZzan.zzf(1);
                zzkkVarZzan.zze(obj);
                zzkkVarZzan.zzd();
                arrayList.add(zzkkVarZzan);
            }
            i10++;
        }
        Object obj2 = this.zzO;
        if (obj2 == null || obj2 == obj) {
            z10 = false;
        } else {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((zzkk) it.next()).zzi(this.zzC);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
            }
            z10 = false;
            Object obj3 = this.zzO;
            Surface surface = this.zzP;
            if (obj3 == surface) {
                surface.release();
                this.zzP = null;
            }
        }
        this.zzO = obj;
        if (z10) {
            zzas(false, zzhj.zzd(new zzjn(3), PlaybackException.ERROR_CODE_TIMEOUT));
        }
    }

    private final void zzas(boolean z10, zzhj zzhjVar) {
        zzkh zzkhVar = this.zzae;
        zzkh zzkhVarZza = zzkhVar.zza(zzkhVar.zzb);
        zzkhVarZza.zzp = zzkhVarZza.zzr;
        zzkhVarZza.zzq = 0L;
        zzkh zzkhVarZze = zzkhVarZza.zze(1);
        if (zzhjVar != null) {
            zzkhVarZze = zzkhVarZze.zzd(zzhjVar);
        }
        zzkh zzkhVar2 = zzkhVarZze;
        this.zzD++;
        this.zzk.zzo();
        zzau(zzkhVar2, 0, 1, false, zzkhVar2.zza.zzo() && !this.zzae.zza.zzo(), 4, zzah(zzkhVar2), -1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzat(boolean z10, int i10, int i11) {
        int i12 = 0;
        boolean z11 = z10 && i10 != -1;
        if (z11 && i10 != 1) {
            i12 = 1;
        }
        zzkh zzkhVar = this.zzae;
        if (zzkhVar.zzl == z11 && zzkhVar.zzm == i12) {
            return;
        }
        this.zzD++;
        zzkh zzkhVarZzc = zzkhVar.zzc(z11, i12);
        this.zzk.zzn(z11, i12);
        zzau(zzkhVarZzc, 0, i11, false, false, 5, -9223372036854775807L, -1, false);
    }

    private final void zzau(final zzkh zzkhVar, final int i10, final int i11, boolean z10, boolean z11, final int i12, long j10, int i13, boolean z12) {
        Pair pair;
        int i14;
        final zzbg zzbgVar;
        int i15;
        Object obj;
        zzbg zzbgVar2;
        Object obj2;
        int iZza;
        long jZzai;
        long jZzai2;
        Object obj3;
        zzbg zzbgVar3;
        Object obj4;
        int iZza2;
        zzkh zzkhVar2 = this.zzae;
        this.zzae = zzkhVar;
        boolean z13 = !zzkhVar2.zza.equals(zzkhVar.zza);
        zzcn zzcnVar = zzkhVar2.zza;
        zzcn zzcnVar2 = zzkhVar.zza;
        int i16 = 0;
        if (zzcnVar2.zzo() && zzcnVar.zzo()) {
            pair = new Pair(Boolean.FALSE, -1);
        } else if (zzcnVar2.zzo() != zzcnVar.zzo()) {
            pair = new Pair(Boolean.TRUE, 3);
        } else if (zzcnVar.zze(zzcnVar.zzn(zzkhVar2.zzb.zza, this.zzn).zzd, this.zza, 0L).zzc.equals(zzcnVar2.zze(zzcnVar2.zzn(zzkhVar.zzb.zza, this.zzn).zzd, this.zza, 0L).zzc)) {
            pair = (z11 && i12 == 0 && zzkhVar2.zzb.zzd < zzkhVar.zzb.zzd) ? new Pair(Boolean.TRUE, 0) : new Pair(Boolean.FALSE, -1);
        } else {
            if (z11 && i12 == 0) {
                i14 = 1;
            } else if (z11 && i12 == 1) {
                i14 = 2;
            } else {
                if (!z13) {
                    throw new IllegalStateException();
                }
                i14 = 3;
            }
            pair = new Pair(Boolean.TRUE, Integer.valueOf(i14));
        }
        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
        final int iIntValue = ((Integer) pair.second).intValue();
        zzbm zzbmVarZzu = this.zzJ;
        if (zBooleanValue) {
            if (zzkhVar.zza.zzo()) {
                zzbgVar = null;
            } else {
                zzbgVar = zzkhVar.zza.zze(zzkhVar.zza.zzn(zzkhVar.zzb.zza, this.zzn).zzd, this.zza, 0L).zzd;
            }
            this.zzad = zzbm.zza;
        } else {
            zzbgVar = null;
        }
        if (zBooleanValue || !zzkhVar2.zzj.equals(zzkhVar.zzj)) {
            zzbk zzbkVarZza = this.zzad.zza();
            List list = zzkhVar.zzj;
            int i17 = 0;
            while (i17 < list.size()) {
                zzbq zzbqVar = (zzbq) list.get(i17);
                while (i16 < zzbqVar.zza()) {
                    zzbqVar.zzb(i16).zza(zzbkVarZza);
                    i16++;
                }
                i17++;
                i16 = 0;
            }
            this.zzad = zzbkVarZza.zzu();
            zzcn zzcnVarZzq = zzq();
            if (zzcnVarZzq.zzo()) {
                zzbmVarZzu = this.zzad;
            } else {
                zzbg zzbgVar4 = zzcnVarZzq.zze(zzg(), this.zza, 0L).zzd;
                zzbk zzbkVarZza2 = this.zzad.zza();
                zzbkVarZza2.zzb(zzbgVar4.zzg);
                zzbmVarZzu = zzbkVarZza2.zzu();
            }
        }
        boolean z14 = !zzbmVarZzu.equals(this.zzJ);
        this.zzJ = zzbmVarZzu;
        boolean z15 = zzkhVar2.zzl != zzkhVar.zzl;
        boolean z16 = zzkhVar2.zze != zzkhVar.zze;
        if (z16 || z15) {
            zzav();
        }
        boolean z17 = zzkhVar2.zzg != zzkhVar.zzg;
        if (z13) {
            this.zzl.zzd(0, new zzdy() { // from class: com.google.android.gms.internal.ads.zzhx
                @Override // com.google.android.gms.internal.ads.zzdy
                public final void zza(Object obj5) {
                    zzkh zzkhVar3 = zzkhVar;
                    int i18 = i10;
                    int i19 = zzjc.zzd;
                    ((zzcd) obj5).zzs(zzkhVar3.zza, i18);
                }
            });
        }
        if (z11) {
            zzck zzckVar = new zzck();
            if (zzkhVar2.zza.zzo()) {
                i15 = i13;
                obj = null;
                zzbgVar2 = null;
                obj2 = null;
                iZza = -1;
            } else {
                Object obj5 = zzkhVar2.zzb.zza;
                zzkhVar2.zza.zzn(obj5, zzckVar);
                int i18 = zzckVar.zzd;
                iZza = zzkhVar2.zza.zza(obj5);
                obj2 = obj5;
                obj = zzkhVar2.zza.zze(i18, this.zza, 0L).zzc;
                zzbgVar2 = this.zza.zzd;
                i15 = i18;
            }
            if (i12 != 0) {
                boolean zZzb = zzkhVar2.zzb.zzb();
                jZzai = zzkhVar2.zzr;
                jZzai2 = zZzb ? zzai(zzkhVar2) : jZzai;
            } else if (zzkhVar2.zzb.zzb()) {
                zzss zzssVar = zzkhVar2.zzb;
                jZzai = zzckVar.zzg(zzssVar.zzb, zzssVar.zzc);
            } else {
                jZzai = zzkhVar2.zzb.zze != -1 ? zzai(this.zzae) : zzckVar.zze;
            }
            int i19 = zzew.zza;
            zzss zzssVar2 = zzkhVar2.zzb;
            final zzcf zzcfVar = new zzcf(obj, i15, zzbgVar2, obj2, iZza, zzew.zzz(jZzai), zzew.zzz(jZzai2), zzssVar2.zzb, zzssVar2.zzc);
            int iZzg = zzg();
            if (this.zzae.zza.zzo()) {
                obj3 = null;
                zzbgVar3 = null;
                obj4 = null;
                iZza2 = -1;
            } else {
                zzkh zzkhVar3 = this.zzae;
                Object obj6 = zzkhVar3.zzb.zza;
                zzkhVar3.zza.zzn(obj6, this.zzn);
                iZza2 = this.zzae.zza.zza(obj6);
                obj3 = this.zzae.zza.zze(iZzg, this.zza, 0L).zzc;
                zzbgVar3 = this.zza.zzd;
                obj4 = obj6;
            }
            long jZzz = zzew.zzz(j10);
            long jZzz2 = this.zzae.zzb.zzb() ? zzew.zzz(zzai(this.zzae)) : jZzz;
            zzss zzssVar3 = this.zzae.zzb;
            final zzcf zzcfVar2 = new zzcf(obj3, iZzg, zzbgVar3, obj4, iZza2, jZzz, jZzz2, zzssVar3.zzb, zzssVar3.zzc);
            this.zzl.zzd(11, new zzdy() { // from class: com.google.android.gms.internal.ads.zzid
                @Override // com.google.android.gms.internal.ads.zzdy
                public final void zza(Object obj7) {
                    int i20 = i12;
                    zzcf zzcfVar3 = zzcfVar;
                    zzcf zzcfVar4 = zzcfVar2;
                    int i21 = zzjc.zzd;
                    ((zzcd) obj7).zzo(zzcfVar3, zzcfVar4, i20);
                }
            });
        } else {
            z17 = z17;
        }
        if (zBooleanValue) {
            this.zzl.zzd(1, new zzdy() { // from class: com.google.android.gms.internal.ads.zzie
                @Override // com.google.android.gms.internal.ads.zzdy
                public final void zza(Object obj7) {
                    zzbg zzbgVar5 = zzbgVar;
                    int i20 = iIntValue;
                    int i21 = zzjc.zzd;
                    ((zzcd) obj7).zzf(zzbgVar5, i20);
                }
            });
        }
        if (zzkhVar2.zzf != zzkhVar.zzf) {
            this.zzl.zzd(10, new zzdy() { // from class: com.google.android.gms.internal.ads.zzif
                @Override // com.google.android.gms.internal.ads.zzdy
                public final void zza(Object obj7) {
                    zzkh zzkhVar4 = zzkhVar;
                    int i20 = zzjc.zzd;
                    ((zzcd) obj7).zzm(zzkhVar4.zzf);
                }
            });
            if (zzkhVar.zzf != null) {
                this.zzl.zzd(10, new zzdy() { // from class: com.google.android.gms.internal.ads.zzig
                    @Override // com.google.android.gms.internal.ads.zzdy
                    public final void zza(Object obj7) {
                        zzkh zzkhVar4 = zzkhVar;
                        int i20 = zzjc.zzd;
                        ((zzcd) obj7).zzl(zzkhVar4.zzf);
                    }
                });
            }
        }
        zzwl zzwlVar = zzkhVar2.zzi;
        zzwl zzwlVar2 = zzkhVar.zzi;
        if (zzwlVar != zzwlVar2) {
            this.zzi.zzo(zzwlVar2.zze);
            this.zzl.zzd(2, new zzdy() { // from class: com.google.android.gms.internal.ads.zzih
                @Override // com.google.android.gms.internal.ads.zzdy
                public final void zza(Object obj7) {
                    zzkh zzkhVar4 = zzkhVar;
                    int i20 = zzjc.zzd;
                    ((zzcd) obj7).zzt(zzkhVar4.zzi.zzd);
                }
            });
        }
        if (z14) {
            final zzbm zzbmVar = this.zzJ;
            this.zzl.zzd(14, new zzdy() { // from class: com.google.android.gms.internal.ads.zzii
                @Override // com.google.android.gms.internal.ads.zzdy
                public final void zza(Object obj7) {
                    zzbm zzbmVar2 = zzbmVar;
                    int i20 = zzjc.zzd;
                    ((zzcd) obj7).zzg(zzbmVar2);
                }
            });
        }
        if (z17) {
            this.zzl.zzd(3, new zzdy() { // from class: com.google.android.gms.internal.ads.zzij
                @Override // com.google.android.gms.internal.ads.zzdy
                public final void zza(Object obj7) {
                    zzkh zzkhVar4 = zzkhVar;
                    int i20 = zzjc.zzd;
                    ((zzcd) obj7).zzd(zzkhVar4.zzg);
                }
            });
        }
        if (z16 || z15) {
            this.zzl.zzd(-1, new zzdy() { // from class: com.google.android.gms.internal.ads.zzik
                @Override // com.google.android.gms.internal.ads.zzdy
                public final void zza(Object obj7) {
                    zzkh zzkhVar4 = zzkhVar;
                    int i20 = zzjc.zzd;
                    ((zzcd) obj7).zzn(zzkhVar4.zzl, zzkhVar4.zze);
                }
            });
        }
        if (z16) {
            this.zzl.zzd(4, new zzdy() { // from class: com.google.android.gms.internal.ads.zzil
                @Override // com.google.android.gms.internal.ads.zzdy
                public final void zza(Object obj7) {
                    zzkh zzkhVar4 = zzkhVar;
                    int i20 = zzjc.zzd;
                    ((zzcd) obj7).zzj(zzkhVar4.zze);
                }
            });
        }
        if (z15 != 0) {
            this.zzl.zzd(5, new zzdy() { // from class: com.google.android.gms.internal.ads.zzhy
                @Override // com.google.android.gms.internal.ads.zzdy
                public final void zza(Object obj7) {
                    zzkh zzkhVar4 = zzkhVar;
                    int i20 = i11;
                    int i21 = zzjc.zzd;
                    ((zzcd) obj7).zzh(zzkhVar4.zzl, i20);
                }
            });
        }
        if (zzkhVar2.zzm != zzkhVar.zzm) {
            this.zzl.zzd(6, new zzdy() { // from class: com.google.android.gms.internal.ads.zzhz
                @Override // com.google.android.gms.internal.ads.zzdy
                public final void zza(Object obj7) {
                    zzkh zzkhVar4 = zzkhVar;
                    int i20 = zzjc.zzd;
                    ((zzcd) obj7).zzk(zzkhVar4.zzm);
                }
            });
        }
        if (zzax(zzkhVar2) != zzax(zzkhVar)) {
            this.zzl.zzd(7, new zzdy() { // from class: com.google.android.gms.internal.ads.zzia
                @Override // com.google.android.gms.internal.ads.zzdy
                public final void zza(Object obj7) {
                    ((zzcd) obj7).zze(zzjc.zzax(zzkhVar));
                }
            });
        }
        if (!zzkhVar2.zzn.equals(zzkhVar.zzn)) {
            this.zzl.zzd(12, new zzdy() { // from class: com.google.android.gms.internal.ads.zzib
                @Override // com.google.android.gms.internal.ads.zzdy
                public final void zza(Object obj7) {
                    zzkh zzkhVar4 = zzkhVar;
                    int i20 = zzjc.zzd;
                    ((zzcd) obj7).zzi(zzkhVar4.zzn);
                }
            });
        }
        if (z10) {
            this.zzl.zzd(-1, new zzdy() { // from class: com.google.android.gms.internal.ads.zzic
                @Override // com.google.android.gms.internal.ads.zzdy
                public final void zza(Object obj7) {
                    ((zzcd) obj7).zzp();
                }
            });
        }
        zzcc zzccVar = this.zzI;
        zzcc zzccVarZzG = zzew.zzG(this.zzg, this.zzc);
        this.zzI = zzccVarZzG;
        if (!zzccVarZzG.equals(zzccVar)) {
            this.zzl.zzd(13, new zzdy() { // from class: com.google.android.gms.internal.ads.zzin
                @Override // com.google.android.gms.internal.ads.zzdy
                public final void zza(Object obj7) {
                    this.zza.zzac((zzcd) obj7);
                }
            });
        }
        this.zzl.zzc();
        if (zzkhVar2.zzo != zzkhVar.zzo) {
            Iterator it = this.zzm.iterator();
            while (it.hasNext()) {
                ((zzhk) it.next()).zza(zzkhVar.zzo);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzav() {
        int iZzi = zzi();
        if (iZzi == 2 || iZzi == 3) {
            zzaw();
            boolean z10 = this.zzae.zzo;
            zzy();
            zzy();
        }
    }

    private final void zzaw() {
        this.zze.zzb();
        if (Thread.currentThread() != this.zzs.getThread()) {
            String strZzI = zzew.zzI("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), this.zzs.getThread().getName());
            if (this.zzZ) {
                throw new IllegalStateException(strZzI);
            }
            zzee.zzf("ExoPlayerImpl", strZzI, this.zzaa ? null : new IllegalStateException());
            this.zzaa = true;
        }
    }

    private static boolean zzax(zzkh zzkhVar) {
        return zzkhVar.zze == 3 && zzkhVar.zzl && zzkhVar.zzm == 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final boolean zzA() {
        zzaw();
        return this.zzae.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzhu
    public final int zzB() {
        zzaw();
        int length = this.zzh.length;
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzhu
    public final void zzC(zzle zzleVar) {
        zzlb zzlbVar = this.zzr;
        zzleVar.getClass();
        zzlbVar.zzw(zzleVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhu
    public final void zzD(zzle zzleVar) {
        zzaw();
        this.zzr.zzR(zzleVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhu
    public final void zzE(zzsu zzsuVar) {
        zzaw();
        List listSingletonList = Collections.singletonList(zzsuVar);
        zzaw();
        zzaw();
        zzaf();
        zzn();
        this.zzD++;
        if (!this.zzo.isEmpty()) {
            int size = this.zzo.size();
            for (int i10 = size - 1; i10 >= 0; i10--) {
                this.zzo.remove(i10);
            }
            this.zzai = this.zzai.zzh(0, size);
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < listSingletonList.size(); i11++) {
            zzke zzkeVar = new zzke((zzsu) listSingletonList.get(i11), this.zzp);
            arrayList.add(zzkeVar);
            this.zzo.add(i11, new zzjb(zzkeVar.zzb, zzkeVar.zza.zzB()));
        }
        this.zzai = this.zzai.zzg(0, arrayList.size());
        zzkl zzklVar = new zzkl(this.zzo, this.zzai, null);
        if (!zzklVar.zzo() && zzklVar.zzc() < 0) {
            throw new zzag(zzklVar, -1, -9223372036854775807L);
        }
        int iZzg = zzklVar.zzg(false);
        zzkh zzkhVarZzam = zzam(this.zzae, zzklVar, zzak(zzklVar, iZzg, -9223372036854775807L));
        int i12 = zzkhVarZzam.zze;
        if (iZzg != -1 && i12 != 1) {
            i12 = 4;
            if (!zzklVar.zzo() && iZzg < zzklVar.zzc()) {
                i12 = 2;
            }
        }
        zzkh zzkhVarZze = zzkhVarZzam.zze(i12);
        this.zzk.zzq(arrayList, iZzg, zzew.zzv(-9223372036854775807L), this.zzai);
        zzau(zzkhVarZze, 0, 1, false, (this.zzae.zzb.zza.equals(zzkhVarZze.zzb.zza) || this.zzae.zza.zzo()) ? false : true, 4, zzah(zzkhVarZze), -1, false);
    }

    public final zzhj zzJ() {
        zzaw();
        return this.zzae.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzm
    public final void zza(int i10, long j10, int i11, boolean z10) {
        zzaw();
        zzdl.zzd(i10 >= 0);
        this.zzr.zzx();
        zzcn zzcnVar = this.zzae.zza;
        if (zzcnVar.zzo() || i10 < zzcnVar.zzc()) {
            this.zzD++;
            if (zzA()) {
                zzee.zze("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                zzjk zzjkVar = new zzjk(this.zzae);
                zzjkVar.zza(1);
                this.zzah.zza.zzab(zzjkVar);
                return;
            }
            int i12 = zzi() != 1 ? 2 : 1;
            int iZzg = zzg();
            zzkh zzkhVarZzam = zzam(this.zzae.zze(i12), zzcnVar, zzak(zzcnVar, i10, j10));
            this.zzk.zzl(zzcnVar, i10, zzew.zzv(j10));
            zzau(zzkhVarZzam, 0, 1, true, true, 1, zzah(zzkhVarZzam), iZzg, false);
        }
    }

    public final /* synthetic */ void zzaa(zzjk zzjkVar) {
        long j10;
        boolean z10;
        long j11;
        int i10 = this.zzD - zzjkVar.zzb;
        this.zzD = i10;
        boolean z11 = true;
        if (zzjkVar.zzc) {
            this.zzE = zzjkVar.zzd;
            this.zzF = true;
        }
        if (zzjkVar.zze) {
            this.zzG = zzjkVar.zzf;
        }
        if (i10 == 0) {
            zzcn zzcnVar = zzjkVar.zza.zza;
            if (!this.zzae.zza.zzo() && zzcnVar.zzo()) {
                this.zzaf = -1;
                this.zzag = 0L;
            }
            if (!zzcnVar.zzo()) {
                List listZzw = ((zzkl) zzcnVar).zzw();
                zzdl.zzf(listZzw.size() == this.zzo.size());
                for (int i11 = 0; i11 < listZzw.size(); i11++) {
                    ((zzjb) this.zzo.get(i11)).zzb = (zzcn) listZzw.get(i11);
                }
            }
            if (this.zzF) {
                if (zzjkVar.zza.zzb.equals(this.zzae.zzb) && zzjkVar.zza.zzd == this.zzae.zzr) {
                    z11 = false;
                }
                if (z11) {
                    if (zzcnVar.zzo() || zzjkVar.zza.zzb.zzb()) {
                        j11 = zzjkVar.zza.zzd;
                    } else {
                        zzkh zzkhVar = zzjkVar.zza;
                        zzss zzssVar = zzkhVar.zzb;
                        j11 = zzkhVar.zzd;
                        zzaj(zzcnVar, zzssVar, j11);
                    }
                    z10 = z11;
                    j10 = j11;
                } else {
                    j10 = -9223372036854775807L;
                    z10 = z11;
                }
            } else {
                j10 = -9223372036854775807L;
                z10 = false;
            }
            this.zzF = false;
            zzau(zzjkVar.zza, 1, this.zzG, false, z10, this.zzE, j10, -1, false);
        }
    }

    public final /* synthetic */ void zzab(final zzjk zzjkVar) {
        this.zzj.zzh(new Runnable() { // from class: com.google.android.gms.internal.ads.zziq
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzaa(zzjkVar);
            }
        });
    }

    public final /* synthetic */ void zzac(zzcd zzcdVar) {
        zzcdVar.zza(this.zzI);
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final int zze() {
        zzaw();
        if (zzA()) {
            return this.zzae.zzb.zzb;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final int zzf() {
        zzaw();
        if (zzA()) {
            return this.zzae.zzb.zzc;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final int zzg() {
        zzaw();
        int iZzaf = zzaf();
        if (iZzaf == -1) {
            return 0;
        }
        return iZzaf;
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final int zzh() {
        zzaw();
        if (this.zzae.zza.zzo()) {
            return 0;
        }
        zzkh zzkhVar = this.zzae;
        return zzkhVar.zza.zza(zzkhVar.zzb.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final int zzi() {
        zzaw();
        return this.zzae.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final int zzj() {
        zzaw();
        return this.zzae.zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final int zzk() {
        zzaw();
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final long zzl() {
        zzaw();
        if (zzA()) {
            zzkh zzkhVar = this.zzae;
            return zzkhVar.zzk.equals(zzkhVar.zzb) ? zzew.zzz(this.zzae.zzp) : zzo();
        }
        zzaw();
        if (this.zzae.zza.zzo()) {
            return this.zzag;
        }
        zzkh zzkhVar2 = this.zzae;
        long j10 = 0;
        if (zzkhVar2.zzk.zzd != zzkhVar2.zzb.zzd) {
            return zzew.zzz(zzkhVar2.zza.zze(zzg(), this.zza, 0L).zzn);
        }
        long j11 = zzkhVar2.zzp;
        if (this.zzae.zzk.zzb()) {
            zzkh zzkhVar3 = this.zzae;
            zzkhVar3.zza.zzn(zzkhVar3.zzk.zza, this.zzn).zzh(this.zzae.zzk.zzb);
        } else {
            j10 = j11;
        }
        zzkh zzkhVar4 = this.zzae;
        zzaj(zzkhVar4.zza, zzkhVar4.zzk, j10);
        return zzew.zzz(j10);
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final long zzm() {
        zzaw();
        if (!zzA()) {
            return zzn();
        }
        zzkh zzkhVar = this.zzae;
        zzkhVar.zza.zzn(zzkhVar.zzb.zza, this.zzn);
        zzkh zzkhVar2 = this.zzae;
        long j10 = zzkhVar2.zzc;
        if (j10 != -9223372036854775807L) {
            return zzew.zzz(j10) + zzew.zzz(0L);
        }
        long j11 = zzkhVar2.zza.zze(zzg(), this.zza, 0L).zzm;
        return zzew.zzz(0L);
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final long zzn() {
        zzaw();
        return zzew.zzz(zzah(this.zzae));
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final long zzo() {
        long jZzg;
        zzaw();
        if (zzA()) {
            zzkh zzkhVar = this.zzae;
            zzss zzssVar = zzkhVar.zzb;
            zzkhVar.zza.zzn(zzssVar.zza, this.zzn);
            jZzg = this.zzn.zzg(zzssVar.zzb, zzssVar.zzc);
        } else {
            zzcn zzcnVarZzq = zzq();
            if (zzcnVarZzq.zzo()) {
                return -9223372036854775807L;
            }
            jZzg = zzcnVarZzq.zze(zzg(), this.zza, 0L).zzn;
        }
        return zzew.zzz(jZzg);
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final long zzp() {
        zzaw();
        return zzew.zzz(this.zzae.zzq);
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final zzcn zzq() {
        zzaw();
        return this.zzae.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final zzcy zzr() {
        zzaw();
        return this.zzae.zzi.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final void zzs() {
        zzaw();
        boolean zZzy = zzy();
        int iZzb = this.zzy.zzb(zZzy, 2);
        zzat(zZzy, iZzb, zzag(zZzy, iZzb));
        zzkh zzkhVar = this.zzae;
        if (zzkhVar.zze != 1) {
            return;
        }
        zzkh zzkhVarZzd = zzkhVar.zzd(null);
        zzkh zzkhVarZze = zzkhVarZzd.zze(true == zzkhVarZzd.zza.zzo() ? 4 : 2);
        this.zzD++;
        this.zzk.zzk();
        zzau(zzkhVarZze, 1, 1, false, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final void zzt() {
        AudioTrack audioTrack;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = zzew.zze;
        String strZza = zzbh.zza();
        StringBuilder sbL = a.a.l("Release ", hexString, " [AndroidXMedia3/1.0.0-beta03] [", str, "] [");
        sbL.append(strZza);
        sbL.append("]");
        zzee.zzd("ExoPlayerImpl", sbL.toString());
        zzaw();
        if (zzew.zza < 21 && (audioTrack = this.zzN) != null) {
            audioTrack.release();
            this.zzN = null;
        }
        this.zzz.zze();
        this.zzy.zzd();
        if (!this.zzk.zzp()) {
            zzeb zzebVar = this.zzl;
            zzebVar.zzd(10, new zzdy() { // from class: com.google.android.gms.internal.ads.zzhv
                @Override // com.google.android.gms.internal.ads.zzdy
                public final void zza(Object obj) {
                    ((zzcd) obj).zzl(zzhj.zzd(new zzjn(1), PlaybackException.ERROR_CODE_TIMEOUT));
                }
            });
            zzebVar.zzc();
        }
        this.zzl.zze();
        this.zzj.zze(null);
        this.zzt.zzf(this.zzr);
        zzkh zzkhVarZze = this.zzae.zze(1);
        this.zzae = zzkhVarZze;
        zzkh zzkhVarZza = zzkhVarZze.zza(zzkhVarZze.zzb);
        this.zzae = zzkhVarZza;
        zzkhVarZza.zzp = zzkhVarZza.zzr;
        this.zzae.zzq = 0L;
        this.zzr.zzQ();
        this.zzi.zzh();
        Surface surface = this.zzP;
        if (surface != null) {
            surface.release();
            this.zzP = null;
        }
        this.zzY = zzdk.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final void zzu(boolean z10) {
        zzaw();
        int iZzb = this.zzy.zzb(z10, zzi());
        zzat(z10, iZzb, zzag(z10, iZzb));
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final void zzv(Surface surface) {
        zzaw();
        zzar(surface);
        int i10 = surface == null ? 0 : -1;
        zzao(i10, i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final void zzw(float f10) {
        zzaw();
        final float fZza = zzew.zza(f10, 0.0f, 1.0f);
        if (this.zzW == fZza) {
            return;
        }
        this.zzW = fZza;
        zzaq();
        zzeb zzebVar = this.zzl;
        zzebVar.zzd(22, new zzdy() { // from class: com.google.android.gms.internal.ads.zzim
            @Override // com.google.android.gms.internal.ads.zzdy
            public final void zza(Object obj) {
                float f11 = fZza;
                int i10 = zzjc.zzd;
                ((zzcd) obj).zzv(f11);
            }
        });
        zzebVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final void zzx() {
        zzaw();
        zzaw();
        this.zzy.zzb(zzy(), 1);
        zzas(false, null);
        this.zzY = new zzdk(zzfqk.zzo(), this.zzae.zzr);
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final boolean zzy() {
        zzaw();
        return this.zzae.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final boolean zzz() {
        zzaw();
        return false;
    }
}
