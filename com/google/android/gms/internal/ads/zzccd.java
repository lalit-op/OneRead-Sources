package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import qb.g;
import va.q;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzccd implements zzfg {
    private final Context zza;
    private final zzfg zzb;
    private final String zzc;
    private final int zzd;
    private InputStream zzf;
    private boolean zzg;
    private Uri zzh;
    private volatile zzavq zzi;
    private zzfl zzm;
    private boolean zzj = false;
    private boolean zzk = false;
    private final AtomicLong zzl = new AtomicLong(-1);
    private final boolean zze = ((Boolean) u.d.f17802c.zzb(zzbar.zzbG)).booleanValue();

    public zzccd(Context context, zzfg zzfgVar, String str, int i10, zzgi zzgiVar, zzccc zzcccVar) {
        this.zza = context;
        this.zzb = zzfgVar;
        this.zzc = str;
        this.zzd = i10;
    }

    private final boolean zzg() {
        if (!this.zze) {
            return false;
        }
        zzbaj zzbajVar = zzbar.zzdT;
        u uVar = u.d;
        if (!((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() || this.zzj) {
            return ((Boolean) uVar.f17802c.zzb(zzbar.zzdU)).booleanValue() && !this.zzk;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzr
    public final int zza(byte[] bArr, int i10, int i11) throws IOException {
        if (!this.zzg) {
            throw new IOException("Attempt to read closed CacheDataSource.");
        }
        InputStream inputStream = this.zzf;
        return inputStream != null ? inputStream.read(bArr, i10, i11) : this.zzb.zza(bArr, i10, i11);
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final long zzb(zzfl zzflVar) throws IOException {
        if (this.zzg) {
            throw new IOException("Attempt to open an already open CacheDataSource.");
        }
        this.zzg = true;
        Uri uri = zzflVar.zza;
        this.zzh = uri;
        this.zzm = zzflVar;
        this.zzi = zzavq.zza(uri);
        zzbaj zzbajVar = zzbar.zzdQ;
        u uVar = u.d;
        zzavn zzavnVarZzb = null;
        if (!((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            if (this.zzi != null) {
                this.zzi.zzh = zzflVar.zzf;
                this.zzi.zzi = zzfoj.zzc(this.zzc);
                this.zzi.zzj = this.zzd;
                zzavnVarZzb = q.B.f17165i.zzb(this.zzi);
            }
            if (zzavnVarZzb != null && zzavnVarZzb.zze()) {
                this.zzj = zzavnVarZzb.zzg();
                this.zzk = zzavnVarZzb.zzf();
                if (!zzg()) {
                    this.zzf = zzavnVarZzb.zzc();
                    return -1L;
                }
            }
        } else if (this.zzi != null) {
            this.zzi.zzh = zzflVar.zzf;
            this.zzi.zzi = zzfoj.zzc(this.zzc);
            this.zzi.zzj = this.zzd;
            long jLongValue = ((Long) uVar.f17802c.zzb(this.zzi.zzg ? zzbar.zzdS : zzbar.zzdR)).longValue();
            q qVar = q.B;
            qVar.f17166j.getClass();
            SystemClock.elapsedRealtime();
            Future futureZza = zzawb.zza(this.zza, this.zzi);
            try {
                try {
                    zzawc zzawcVar = (zzawc) futureZza.get(jLongValue, TimeUnit.MILLISECONDS);
                    zzawcVar.zzd();
                    this.zzj = zzawcVar.zzf();
                    this.zzk = zzawcVar.zze();
                    zzawcVar.zza();
                    if (zzg()) {
                        qVar.f17166j.getClass();
                        SystemClock.elapsedRealtime();
                        throw null;
                    }
                    this.zzf = zzawcVar.zzc();
                    qVar.f17166j.getClass();
                    SystemClock.elapsedRealtime();
                    throw null;
                } catch (InterruptedException unused) {
                    futureZza.cancel(false);
                    Thread.currentThread().interrupt();
                    q.B.f17166j.getClass();
                    SystemClock.elapsedRealtime();
                    throw null;
                } catch (ExecutionException | TimeoutException unused2) {
                    futureZza.cancel(false);
                    q.B.f17166j.getClass();
                    SystemClock.elapsedRealtime();
                    throw null;
                }
            } catch (Throwable unused3) {
                q.B.f17166j.getClass();
                SystemClock.elapsedRealtime();
                throw null;
            }
        }
        if (this.zzi != null) {
            this.zzm = new zzfl(Uri.parse(this.zzi.zza), null, zzflVar.zze, zzflVar.zzf, zzflVar.zzg, null, zzflVar.zzi);
        }
        return this.zzb.zzb(this.zzm);
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final Uri zzc() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final void zzd() throws IOException {
        if (!this.zzg) {
            throw new IOException("Attempt to close an already closed CacheDataSource.");
        }
        this.zzg = false;
        this.zzh = null;
        InputStream inputStream = this.zzf;
        if (inputStream == null) {
            this.zzb.zzd();
        } else {
            g.a(inputStream);
            this.zzf = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final /* synthetic */ Map zze() {
        return Collections.emptyMap();
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final void zzf(zzgi zzgiVar) {
    }
}
