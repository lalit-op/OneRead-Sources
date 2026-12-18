package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.concurrent.GuardedBy;
import va.q;
import wa.u;
import ya.h1;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcdv extends zzcba implements zzgi, zzle {
    public static final /* synthetic */ int zza = 0;
    private final Context zzb;
    private final zzcdg zzc;
    private final zzwc zzd;
    private final zzcbi zze;
    private final WeakReference zzf;
    private final zzty zzg;
    private zzhu zzh;
    private ByteBuffer zzi;
    private boolean zzj;
    private zzcaz zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private final String zzo;
    private final int zzp;

    @GuardedBy("httpDataSourcesLock")
    private final ArrayList zzr;
    private volatile zzcdi zzs;
    private final Object zzq = new Object();
    private final Set zzt = new HashSet();

    /* JADX WARN: Code duplicated, block: B:22:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:24:0x00e7  */
    public zzcdv(Context context, zzcbi zzcbiVar, zzcbj zzcbjVar) {
        final boolean z10;
        final zzff zzffVar;
        this.zzb = context;
        this.zze = zzcbiVar;
        this.zzf = new WeakReference(zzcbjVar);
        zzcdg zzcdgVar = new zzcdg();
        this.zzc = zzcdgVar;
        zzwc zzwcVar = new zzwc(context);
        this.zzd = zzwcVar;
        if (x0.c()) {
            x0.a("SimpleExoPlayerAdapter initialize ".concat(toString()));
        }
        zzcba.zzC().incrementAndGet();
        zzkr zzkrVar = new zzkr(context, new zzcdr(this), null);
        zzkrVar.zzb(zzwcVar);
        zzkrVar.zza(zzcdgVar);
        zzks zzksVarZzc = zzkrVar.zzc();
        this.zzh = zzksVarZzc;
        zzksVarZzc.zzC(this);
        this.zzl = 0;
        this.zzn = 0L;
        this.zzm = 0;
        this.zzr = new ArrayList();
        this.zzs = null;
        this.zzo = (String) zzfnq.zzd(zzcbjVar != null ? zzcbjVar.zzbl() : null).zzb("");
        this.zzp = zzcbjVar != null ? zzcbjVar.zzf() : 0;
        final String strT = q.B.f17160c.t(context, zzcbjVar.zzn().zza);
        if (!this.zzj || this.zzi.limit() <= 0) {
            zzbaj zzbajVar = zzbar.zzbO;
            u uVar = u.d;
            if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                if (!((Boolean) uVar.f17802c.zzb(zzbar.zzbG)).booleanValue()) {
                    z10 = zzcbiVar.zzj ? false : true;
                }
            } else if (zzcbiVar.zzj) {
            }
            final zzff zzffVar2 = zzcbiVar.zzm ? new zzff() { // from class: com.google.android.gms.internal.ads.zzcdm
                @Override // com.google.android.gms.internal.ads.zzff
                public final zzfg zza() {
                    return this.zza.zzU(strT, z10);
                }
            } : zzcbiVar.zzi > 0 ? new zzff() { // from class: com.google.android.gms.internal.ads.zzcdn
                @Override // com.google.android.gms.internal.ads.zzff
                public final zzfg zza() {
                    return this.zza.zzV(strT, z10);
                }
            } : new zzff() { // from class: com.google.android.gms.internal.ads.zzcdo
                @Override // com.google.android.gms.internal.ads.zzff
                public final zzfg zza() {
                    return this.zza.zzW(strT, z10);
                }
            };
            zzffVar = zzcbiVar.zzj ? new zzff() { // from class: com.google.android.gms.internal.ads.zzcdp
                @Override // com.google.android.gms.internal.ads.zzff
                public final zzfg zza() {
                    return this.zza.zzX(zzffVar2);
                }
            } : zzffVar2;
            ByteBuffer byteBuffer = this.zzi;
            if (byteBuffer != null && byteBuffer.limit() > 0) {
                final byte[] bArr = new byte[this.zzi.limit()];
                this.zzi.get(bArr);
                zzffVar = new zzff() { // from class: com.google.android.gms.internal.ads.zzcdq
                    @Override // com.google.android.gms.internal.ads.zzff
                    public final zzfg zza() {
                        zzff zzffVar3 = zzffVar;
                        byte[] bArr2 = bArr;
                        int i10 = zzcdv.zza;
                        return new zzcdj(new zzfb(bArr2), bArr2.length, zzffVar3.zza());
                    }
                };
            }
        } else {
            final byte[] bArr2 = new byte[this.zzi.limit()];
            this.zzi.get(bArr2);
            zzffVar = new zzff() { // from class: com.google.android.gms.internal.ads.zzcdk
                @Override // com.google.android.gms.internal.ads.zzff
                public final zzfg zza() {
                    return new zzfb(bArr2);
                }
            };
        }
        this.zzg = new zzty(zzffVar, new zztx(((Boolean) u.d.f17802c.zzb(zzbar.zzm)).booleanValue() ? new zzaab() { // from class: com.google.android.gms.internal.ads.zzcdt
            @Override // com.google.android.gms.internal.ads.zzaab
            public final zzzu[] zza() {
                int i10 = zzcdv.zza;
                return new zzzu[]{new zzagc(0), new zzaeu(0), new zzafx(0, null)};
            }

            @Override // com.google.android.gms.internal.ads.zzaab
            public final /* synthetic */ zzzu[] zzb(Uri uri, Map map) {
                return zzaaa.zza(this, uri, map);
            }
        } : new zzaab() { // from class: com.google.android.gms.internal.ads.zzcdu
            @Override // com.google.android.gms.internal.ads.zzaab
            public final zzzu[] zza() {
                int i10 = zzcdv.zza;
                return new zzzu[]{new zzagc(0), new zzaeu(0)};
            }

            @Override // com.google.android.gms.internal.ads.zzaab
            public final /* synthetic */ zzzu[] zzb(Uri uri, Map map) {
                return zzaaa.zza(this, uri, map);
            }
        }), null);
    }

    private final boolean zzab() {
        return this.zzs != null && this.zzs.zzq();
    }

    public final void finalize() {
        zzcba.zzC().decrementAndGet();
        if (x0.c()) {
            x0.a("SimpleExoPlayerAdapter finalize ".concat(toString()));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final long zzA() {
        if (zzab()) {
            return 0L;
        }
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final long zzB() {
        if (zzab()) {
            return this.zzs.zzl();
        }
        synchronized (this.zzq) {
            while (!this.zzr.isEmpty()) {
                long j10 = this.zzn;
                Map mapZze = ((zzgd) this.zzr.remove(0)).zze();
                long j11 = 0;
                if (mapZze != null) {
                    for (Map.Entry entry : mapZze.entrySet()) {
                        if (entry != null) {
                            try {
                                if (entry.getKey() != null && zzfnb.zzc("content-length", (CharSequence) entry.getKey()) && entry.getValue() != null && ((List) entry.getValue()).get(0) != null) {
                                    j11 = Long.parseLong((String) ((List) entry.getValue()).get(0));
                                    break;
                                }
                            } catch (NumberFormatException unused) {
                                continue;
                            }
                        }
                    }
                }
                this.zzn = j10 + j11;
            }
        }
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final void zzE(Uri[] uriArr, String str) {
        zzF(uriArr, str, ByteBuffer.allocate(0), false);
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final void zzF(Uri[] uriArr, String str, ByteBuffer byteBuffer, boolean z10) {
        zzsu zztkVar;
        if (this.zzh != null) {
            this.zzi = byteBuffer;
            this.zzj = z10;
            int length = uriArr.length;
            if (length == 1) {
                zztkVar = zzY(uriArr[0]);
            } else {
                zzsu[] zzsuVarArr = new zzsu[length];
                for (int i10 = 0; i10 < uriArr.length; i10++) {
                    zzsuVarArr[i10] = zzY(uriArr[i10]);
                }
                zztkVar = new zztk(false, false, zzsuVarArr);
            }
            this.zzh.zzE(zztkVar);
            this.zzh.zzs();
            zzcba.zzD().incrementAndGet();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final void zzG() {
        zzhu zzhuVar = this.zzh;
        if (zzhuVar != null) {
            zzhuVar.zzD(this);
            this.zzh.zzt();
            this.zzh = null;
            zzcba.zzD().decrementAndGet();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final void zzH(long j10) {
        zzm zzmVar = (zzm) this.zzh;
        zzmVar.zza(zzmVar.zzg(), j10, 5, false);
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final void zzI(int i10) {
        this.zzc.zzk(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final void zzJ(int i10) {
        this.zzc.zzl(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final void zzK(zzcaz zzcazVar) {
        this.zzk = zzcazVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final void zzL(int i10) {
        this.zzc.zzm(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final void zzM(int i10) {
        this.zzc.zzn(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final void zzN(boolean z10) {
        this.zzh.zzu(z10);
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final void zzO(boolean z10) {
        if (this.zzh == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            this.zzh.zzB();
            if (i10 >= 2) {
                return;
            }
            zzwc zzwcVar = this.zzd;
            zzvo zzvoVarZzc = zzwcVar.zzc().zzc();
            zzvoVarZzc.zzo(i10, !z10);
            zzwcVar.zzj(zzvoVarZzc);
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final void zzP(int i10) {
        Iterator it = this.zzt.iterator();
        while (it.hasNext()) {
            zzcdf zzcdfVar = (zzcdf) ((WeakReference) it.next()).get();
            if (zzcdfVar != null) {
                zzcdfVar.zzm(i10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final void zzQ(Surface surface, boolean z10) {
        zzhu zzhuVar = this.zzh;
        if (zzhuVar != null) {
            zzhuVar.zzv(surface);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final void zzR(float f10, boolean z10) {
        zzhu zzhuVar = this.zzh;
        if (zzhuVar != null) {
            zzhuVar.zzw(f10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final void zzS() {
        this.zzh.zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final boolean zzT() {
        return this.zzh != null;
    }

    public final /* synthetic */ zzfg zzU(String str, boolean z10) {
        zzcbi zzcbiVar = this.zze;
        return new zzcdy(str, true != z10 ? null : this, zzcbiVar.zzd, zzcbiVar.zzf, zzcbiVar.zzn, zzcbiVar.zzo);
    }

    public final /* synthetic */ zzfg zzV(String str, boolean z10) {
        zzcbi zzcbiVar = this.zze;
        zzcdf zzcdfVar = new zzcdf(str, true != z10 ? null : this, zzcbiVar.zzd, zzcbiVar.zzf, zzcbiVar.zzi);
        this.zzt.add(new WeakReference(zzcdfVar));
        return zzcdfVar;
    }

    public final /* synthetic */ zzfg zzW(String str, boolean z10) {
        zzfo zzfoVar = new zzfo();
        zzfoVar.zzf(str);
        zzfoVar.zze(true != z10 ? null : this);
        zzfoVar.zzc(this.zze.zzd);
        zzfoVar.zzd(this.zze.zzf);
        zzfoVar.zzb(true);
        return zzfoVar.zza();
    }

    public final /* synthetic */ zzfg zzX(zzff zzffVar) {
        return new zzcdi(this.zzb, zzffVar.zza(), this.zzo, this.zzp, this, new zzcdl(this), null);
    }

    public final zzsu zzY(Uri uri) {
        zzaj zzajVar = new zzaj();
        zzajVar.zzb(uri);
        zzbg zzbgVarZzc = zzajVar.zzc();
        zzty zztyVar = this.zzg;
        zztyVar.zza(this.zze.zzg);
        return zztyVar.zzb(zzbgVarZzc);
    }

    public final /* synthetic */ void zzZ(boolean z10, long j10) {
        zzcaz zzcazVar = this.zzk;
        if (zzcazVar != null) {
            zzcazVar.zzi(z10, j10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgi
    public final void zza(zzfg zzfgVar, zzfl zzflVar, boolean z10, int i10) {
        this.zzl += i10;
    }

    public final /* synthetic */ zzkn[] zzaa(Handler handler, zzyp zzypVar, zzoc zzocVar, zzuu zzuuVar, zzrs zzrsVar) {
        Context context = this.zzb;
        zzrc zzrcVar = zzrc.zzb;
        zznq zznqVar = zznq.zza;
        zzde[] zzdeVarArr = new zzde[0];
        zzot zzotVar = new zzot();
        if (zznqVar == null && zznqVar == null) {
            throw new NullPointerException("Both parameters are null");
        }
        zzotVar.zzb(zznqVar);
        zzotVar.zzc(zzdeVarArr);
        zzpf zzpfVarZzd = zzotVar.zzd();
        zzqt zzqtVar = zzqt.zza;
        return new zzkn[]{new zzpl(context, zzqtVar, zzrcVar, false, handler, zzocVar, zzpfVarZzd), new zzxs(this.zzb, zzqtVar, zzrcVar, 0L, false, handler, zzypVar, -1, 30.0f)};
    }

    @Override // com.google.android.gms.internal.ads.zzgi
    public final void zzb(zzfg zzfgVar, zzfl zzflVar, boolean z10) {
    }

    @Override // com.google.android.gms.internal.ads.zzgi
    public final void zzc(zzfg zzfgVar, zzfl zzflVar, boolean z10) {
    }

    @Override // com.google.android.gms.internal.ads.zzgi
    public final void zzd(zzfg zzfgVar, zzfl zzflVar, boolean z10) {
        if (zzfgVar instanceof zzgd) {
            synchronized (this.zzq) {
                this.zzr.add((zzgd) zzfgVar);
            }
        } else if (zzfgVar instanceof zzcdi) {
            this.zzs = (zzcdi) zzfgVar;
            final zzcbj zzcbjVar = (zzcbj) this.zzf.get();
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzbG)).booleanValue() && zzcbjVar != null && this.zzs.zzn()) {
                final HashMap map = new HashMap();
                map.put("gcacheHit", String.valueOf(this.zzs.zzp()));
                map.put("gcacheDownloaded", String.valueOf(this.zzs.zzo()));
                h1.f19160i.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcds
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzcbj zzcbjVar2 = zzcbjVar;
                        Map map2 = map;
                        int i10 = zzcdv.zza;
                        zzcbjVar2.zzd("onGcacheInfoEvent", map2);
                    }
                });
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final void zze(zzlc zzlcVar, zzaf zzafVar, zzhc zzhcVar) {
        zzcbj zzcbjVar = (zzcbj) this.zzf.get();
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzbG)).booleanValue() || zzcbjVar == null || zzafVar == null) {
            return;
        }
        HashMap map = new HashMap();
        String str = zzafVar.zzl;
        if (str != null) {
            map.put("audioMime", str);
        }
        String str2 = zzafVar.zzm;
        if (str2 != null) {
            map.put("audioSampleMime", str2);
        }
        String str3 = zzafVar.zzj;
        if (str3 != null) {
            map.put("audioCodec", str3);
        }
        zzcbjVar.zzd("onMetadataEvent", map);
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final /* synthetic */ void zzf(zzlc zzlcVar, int i10, long j10, long j11) {
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final /* synthetic */ void zzg(zzlc zzlcVar, zzso zzsoVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final void zzh(zzlc zzlcVar, int i10, long j10) {
        this.zzm += i10;
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final /* synthetic */ void zzi(zzcg zzcgVar, zzld zzldVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final void zzj(zzlc zzlcVar, zzsj zzsjVar, zzso zzsoVar, IOException iOException, boolean z10) {
        zzcaz zzcazVar = this.zzk;
        if (zzcazVar != null) {
            if (this.zze.zzk) {
                zzcazVar.zzl("onLoadException", iOException);
            } else {
                zzcazVar.zzk("onLoadError", iOException);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final void zzk(zzlc zzlcVar, int i10) {
        zzcaz zzcazVar = this.zzk;
        if (zzcazVar != null) {
            zzcazVar.zzm(i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final void zzl(zzlc zzlcVar, zzbw zzbwVar) {
        zzcaz zzcazVar = this.zzk;
        if (zzcazVar != null) {
            zzcazVar.zzk("onPlayerError", zzbwVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final /* synthetic */ void zzm(zzlc zzlcVar, zzcf zzcfVar, zzcf zzcfVar2, int i10) {
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final void zzn(zzlc zzlcVar, Object obj, long j10) {
        zzcaz zzcazVar = this.zzk;
        if (zzcazVar != null) {
            zzcazVar.zzv();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final /* synthetic */ void zzo(zzlc zzlcVar, zzhb zzhbVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final void zzp(zzlc zzlcVar, zzaf zzafVar, zzhc zzhcVar) {
        zzcbj zzcbjVar = (zzcbj) this.zzf.get();
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzbG)).booleanValue() || zzcbjVar == null || zzafVar == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("frameRate", String.valueOf(zzafVar.zzt));
        map.put("bitRate", String.valueOf(zzafVar.zzi));
        map.put("resolution", zzafVar.zzr + "x" + zzafVar.zzs);
        String str = zzafVar.zzl;
        if (str != null) {
            map.put("videoMime", str);
        }
        String str2 = zzafVar.zzm;
        if (str2 != null) {
            map.put("videoSampleMime", str2);
        }
        String str3 = zzafVar.zzj;
        if (str3 != null) {
            map.put("videoCodec", str3);
        }
        zzcbjVar.zzd("onMetadataEvent", map);
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final void zzq(zzlc zzlcVar, zzda zzdaVar) {
        zzcaz zzcazVar = this.zzk;
        if (zzcazVar != null) {
            zzcazVar.zzC(zzdaVar.zzc, zzdaVar.zzd);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final int zzr() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final int zzt() {
        return this.zzh.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final long zzv() {
        return this.zzh.zzl();
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final long zzw() {
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final long zzx() {
        if (zzab() && this.zzs.zzp()) {
            return Math.min(this.zzl, this.zzs.zzk());
        }
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final long zzy() {
        return this.zzh.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzcba
    public final long zzz() {
        return this.zzh.zzo();
    }
}
