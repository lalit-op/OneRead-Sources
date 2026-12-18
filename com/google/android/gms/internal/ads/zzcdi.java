package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import qb.g;
import va.q;
import wa.u;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcdi extends zzfa {
    private final Context zza;
    private final zzfg zzb;
    private final String zzc;
    private final int zzd;
    private final boolean zze;
    private InputStream zzf;
    private boolean zzg;
    private Uri zzh;
    private volatile zzavq zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;
    private long zzn;
    private zzfut zzo;
    private final AtomicLong zzp;
    private final zzcdl zzq;

    public zzcdi(Context context, zzfg zzfgVar, String str, int i10, zzgi zzgiVar, zzcdl zzcdlVar, byte[] bArr) {
        super(false);
        this.zza = context;
        this.zzb = zzfgVar;
        this.zzq = zzcdlVar;
        this.zzc = str;
        this.zzd = i10;
        this.zzj = false;
        this.zzk = false;
        this.zzl = false;
        this.zzm = false;
        this.zzn = 0L;
        this.zzp = new AtomicLong(-1L);
        this.zzo = null;
        this.zze = ((Boolean) u.d.f17802c.zzb(zzbar.zzbG)).booleanValue();
        zzf(zzgiVar);
    }

    private final boolean zzr() {
        if (!this.zze) {
            return false;
        }
        zzbaj zzbajVar = zzbar.zzdT;
        u uVar = u.d;
        if (!((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() || this.zzl) {
            return ((Boolean) uVar.f17802c.zzb(zzbar.zzdU)).booleanValue() && !this.zzm;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzr
    public final int zza(byte[] bArr, int i10, int i11) throws IOException {
        if (!this.zzg) {
            throw new IOException("Attempt to read closed GcacheDataSource.");
        }
        InputStream inputStream = this.zzf;
        int iZza = inputStream != null ? inputStream.read(bArr, i10, i11) : this.zzb.zza(bArr, i10, i11);
        if (!this.zze || this.zzf != null) {
            zzg(iZza);
        }
        return iZza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.concurrent.Future] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v21, types: [long] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.google.android.gms.internal.ads.zzcdv] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzfg
    public final long zzb(zzfl zzflVar) throws Throwable {
        zzavn zzavnVarZzb;
        boolean z10;
        boolean z11;
        long jElapsedRealtime;
        StringBuilder sb2;
        if (this.zzg) {
            throw new IOException("Attempt to open an already open GcacheDataSource.");
        }
        ?? r3 = 1;
        this.zzg = true;
        this.zzh = zzflVar.zza;
        if (!this.zze) {
            zzj(zzflVar);
        }
        this.zzi = zzavq.zza(zzflVar.zza);
        zzbaj zzbajVar = zzbar.zzdQ;
        u uVar = u.d;
        if (!((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            if (this.zzi != null) {
                this.zzi.zzh = zzflVar.zzf;
                this.zzi.zzi = zzfoj.zzc(this.zzc);
                this.zzi.zzj = this.zzd;
                zzavnVarZzb = q.B.f17165i.zzb(this.zzi);
            } else {
                zzavnVarZzb = null;
            }
            if (zzavnVarZzb != null && zzavnVarZzb.zze()) {
                this.zzj = zzavnVarZzb.zzd();
                this.zzl = zzavnVarZzb.zzg();
                this.zzm = zzavnVarZzb.zzf();
                this.zzn = zzavnVarZzb.zza();
                this.zzk = true;
                if (!zzr()) {
                    this.zzf = zzavnVarZzb.zzc();
                    if (this.zze) {
                        zzj(zzflVar);
                    }
                    return -1L;
                }
            }
        } else if (this.zzi != null) {
            this.zzi.zzh = zzflVar.zzf;
            this.zzi.zzi = zzfoj.zzc(this.zzc);
            this.zzi.zzj = this.zzd;
            ?? LongValue = ((Long) uVar.f17802c.zzb(this.zzi.zzg ? zzbar.zzdS : zzbar.zzdR)).longValue();
            q qVar = q.B;
            qVar.f17166j.getClass();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            ?? Zza = zzawb.zza(this.zza, this.zzi);
            try {
                try {
                    zzawc zzawcVar = (zzawc) Zza.get(LongValue, TimeUnit.MILLISECONDS);
                    try {
                        this.zzj = zzawcVar.zzd();
                        this.zzl = zzawcVar.zzf();
                        this.zzm = zzawcVar.zze();
                        this.zzn = zzawcVar.zza();
                        if (!zzr()) {
                            this.zzf = zzawcVar.zzc();
                            if (this.zze) {
                                zzj(zzflVar);
                            }
                            qVar.f17166j.getClass();
                            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                            this.zzq.zza.zzZ(true, jElapsedRealtime3);
                            this.zzk = true;
                            x0.a("Cache connection took " + jElapsedRealtime3 + "ms");
                            return -1L;
                        }
                        qVar.f17166j.getClass();
                        long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        this.zzq.zza.zzZ(true, jElapsedRealtime4);
                        this.zzk = true;
                        sb2 = new StringBuilder("Cache connection took ");
                        sb2.append(jElapsedRealtime4);
                    } catch (InterruptedException unused) {
                        z11 = true;
                        Zza.cancel(true);
                        Thread.currentThread().interrupt();
                        q.B.f17166j.getClass();
                        jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        this.zzq.zza.zzZ(z11, jElapsedRealtime);
                        this.zzk = z11;
                        sb2 = new StringBuilder("Cache connection took ");
                        LongValue = z11;
                        sb2.append(jElapsedRealtime);
                    } catch (ExecutionException | TimeoutException unused2) {
                        z10 = true;
                        Zza.cancel(true);
                        q.B.f17166j.getClass();
                        jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        this.zzq.zza.zzZ(z10, jElapsedRealtime);
                        this.zzk = z10;
                        sb2 = new StringBuilder("Cache connection took ");
                        LongValue = z10;
                        sb2.append(jElapsedRealtime);
                    } catch (Throwable th2) {
                        th = th2;
                        q.B.f17166j.getClass();
                        long jElapsedRealtime5 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        this.zzq.zza.zzZ(r3, jElapsedRealtime5);
                        this.zzk = r3;
                        x0.a("Cache connection took " + jElapsedRealtime5 + "ms");
                        throw th;
                    }
                } catch (InterruptedException unused3) {
                    z11 = false;
                } catch (ExecutionException | TimeoutException unused4) {
                    z10 = false;
                } catch (Throwable th3) {
                    th = th3;
                    r3 = 0;
                }
                sb2.append("ms");
                x0.a(sb2.toString());
            } catch (Throwable th4) {
                th = th4;
                r3 = LongValue;
            }
        }
        this.zzk = false;
        if (this.zzi != null) {
            zzflVar = new zzfl(Uri.parse(this.zzi.zza), null, zzflVar.zze, zzflVar.zzf, zzflVar.zzg, null, zzflVar.zzi);
        }
        return this.zzb.zzb(zzflVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final Uri zzc() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final void zzd() throws IOException {
        if (!this.zzg) {
            throw new IOException("Attempt to close an already closed GcacheDataSource.");
        }
        this.zzg = false;
        this.zzh = null;
        boolean z10 = (this.zze && this.zzf == null) ? false : true;
        InputStream inputStream = this.zzf;
        if (inputStream != null) {
            g.a(inputStream);
            this.zzf = null;
        } else {
            this.zzb.zzd();
        }
        if (z10) {
            zzh();
        }
    }

    public final long zzk() {
        return this.zzn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long zzl() {
        if (this.zzi == null) {
            return -1L;
        }
        if (this.zzp.get() == -1) {
            synchronized (this) {
                if (this.zzo == null) {
                    this.zzo = zzbzn.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzcdh
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return this.zza.zzm();
                        }
                    });
                }
            }
            if (!this.zzo.isDone()) {
                return -1L;
            }
            try {
                this.zzp.compareAndSet(-1L, ((Long) this.zzo.get()).longValue());
            } catch (InterruptedException | ExecutionException unused) {
                return -1L;
            }
        }
        return this.zzp.get();
    }

    public final Long zzm() {
        return Long.valueOf(q.B.f17165i.zza(this.zzi));
    }

    public final boolean zzn() {
        return this.zzj;
    }

    public final boolean zzo() {
        return this.zzm;
    }

    public final boolean zzp() {
        return this.zzl;
    }

    public final boolean zzq() {
        return this.zzk;
    }
}
