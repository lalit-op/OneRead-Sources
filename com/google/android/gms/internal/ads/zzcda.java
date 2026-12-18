package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.nio.ByteBuffer;
import va.q;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcda extends zzccu implements zzgi {
    private String zzd;
    private final zzcbi zze;
    private boolean zzf;
    private final zzccz zzg;
    private final zzccf zzh;
    private ByteBuffer zzi;
    private boolean zzj;
    private final Object zzk;
    private final String zzl;
    private final int zzm;
    private boolean zzn;

    public zzcda(zzcbj zzcbjVar, zzcbi zzcbiVar) {
        super(zzcbjVar);
        this.zze = zzcbiVar;
        this.zzg = new zzccz();
        this.zzh = new zzccf();
        this.zzk = new Object();
        this.zzl = (String) zzfnq.zzd(zzcbjVar != null ? zzcbjVar.zzbl() : null).zzb("");
        this.zzm = zzcbjVar != null ? zzcbjVar.zzf() : 0;
    }

    public static final String zzm(String str) {
        return "cache:".concat(String.valueOf(zzbyt.zze(str)));
    }

    private final void zzv() {
        int iZza = (int) this.zzg.zza();
        int iZza2 = (int) this.zzh.zza(this.zzi);
        int iPosition = this.zzi.position();
        int iRound = Math.round((iPosition / iZza) * iZza2);
        int iZzs = zzcba.zzs();
        int iZzu = zzcba.zzu();
        String str = this.zzd;
        zzn(str, zzm(str), iPosition, iZza, iRound, iZza2, iRound > 0, iZzs, iZzu);
    }

    @Override // com.google.android.gms.internal.ads.zzgi
    public final void zza(zzfg zzfgVar, zzfl zzflVar, boolean z10, int i10) {
    }

    @Override // com.google.android.gms.internal.ads.zzgi
    public final void zzb(zzfg zzfgVar, zzfl zzflVar, boolean z10) {
    }

    @Override // com.google.android.gms.internal.ads.zzgi
    public final void zzc(zzfg zzfgVar, zzfl zzflVar, boolean z10) {
    }

    @Override // com.google.android.gms.internal.ads.zzgi
    public final void zzd(zzfg zzfgVar, zzfl zzflVar, boolean z10) {
        if (zzfgVar instanceof zzft) {
            this.zzg.zzb((zzft) zzfgVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzccu
    public final void zzf() {
        this.zzf = true;
    }

    public final String zzi() {
        return this.zzd;
    }

    public final ByteBuffer zzk() {
        synchronized (this.zzk) {
            ByteBuffer byteBuffer = this.zzi;
            if (byteBuffer != null && !this.zzj) {
                byteBuffer.flip();
                this.zzj = true;
            }
            this.zzf = true;
        }
        return this.zzi;
    }

    public final boolean zzl() {
        return this.zzn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.zzccu
    public final boolean zzt(String str) {
        String str2;
        this.zzd = str;
        String strZzm = zzm(str);
        int i10 = 0;
        try {
            zzfo zzfoVar = new zzfo();
            zzfoVar.zzf(this.zzb);
            zzfoVar.zzc(this.zze.zzd);
            zzfoVar.zzd(this.zze.zzf);
            zzfoVar.zzb(true);
            zzfoVar.zze(this);
            zzfg zzfgVarZza = zzfoVar.zza();
            if (this.zze.zzj) {
                zzfgVarZza = new zzccd(this.zza, zzfgVarZza, this.zzl, this.zzm, null, null);
            }
            zzfgVarZza.zzb(new zzfl(Uri.parse(str)));
            zzcbj zzcbjVar = (zzcbj) this.zzc.get();
            if (zzcbjVar != null) {
                zzcbjVar.zzt(strZzm, this);
            }
            q.B.f17166j.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            zzbaj zzbajVar = zzbar.zzw;
            u uVar = u.d;
            long jLongValue = ((Long) uVar.f17802c.zzb(zzbajVar)).longValue();
            long jLongValue2 = ((Long) uVar.f17802c.zzb(zzbar.zzv)).longValue();
            this.zzi = ByteBuffer.allocate(this.zze.zzc);
            int i11 = 8192;
            byte[] bArr = new byte[8192];
            long j10 = jCurrentTimeMillis;
            while (true) {
                try {
                    int iZza = zzfgVarZza.zza(bArr, i10, Math.min(this.zzi.remaining(), i11));
                    if (iZza == -1) {
                        this.zzn = true;
                        zzj(str, strZzm, (int) this.zzh.zza(this.zzi));
                        return true;
                    }
                    str2 = this.zzk;
                    synchronized (str2) {
                        if (!this.zzf) {
                            this.zzi.put(bArr, 0, iZza);
                        }
                    }
                    if (this.zzi.remaining() <= 0) {
                        zzv();
                        return true;
                    }
                    try {
                        if (this.zzf) {
                            throw new IOException("Precache abort at " + this.zzi.limit() + " bytes");
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (jCurrentTimeMillis2 - j10 >= jLongValue) {
                            zzv();
                            j10 = jCurrentTimeMillis2;
                        }
                        if (jCurrentTimeMillis2 - jCurrentTimeMillis > 1000 * jLongValue2) {
                            throw new IOException("Timeout exceeded. Limit: " + jLongValue2 + " sec");
                        }
                        i11 = 8192;
                        i10 = 0;
                        zzfgVarZza = zzfgVarZza;
                    } catch (Exception e4) {
                        e = e4;
                    }
                } catch (Exception e10) {
                    e = e10;
                    str2 = "error";
                }
                String strD = alldocumentreader.office.viewer.filereader.utils.d.d(e.getClass().getCanonicalName(), ":", e.getMessage());
                zzbza.zzj("Failed to preload url " + str + " Exception: " + strD);
                zzg(str, strZzm, str2, strD);
                return false;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }
}
