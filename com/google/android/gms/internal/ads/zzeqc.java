package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import va.q;
import wa.s;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeqc implements zzepn {
    private final Context zza;
    private final ScheduledExecutorService zzb;
    private final Executor zzc;
    private final int zzd;
    private final boolean zze;
    private final boolean zzf;
    private final zzbya zzg;

    public zzeqc(zzbya zzbyaVar, Context context, ScheduledExecutorService scheduledExecutorService, Executor executor, int i10, boolean z10, boolean z11, byte[] bArr) {
        this.zzg = zzbyaVar;
        this.zza = context;
        this.zzb = scheduledExecutorService;
        this.zzc = executor;
        this.zzd = i10;
        this.zze = z10;
        this.zzf = z11;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 40;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        zzbaj zzbajVar = zzbar.zzaO;
        u uVar = u.d;
        if (!((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            return zzfuj.zzg(new Exception("Did not ad Ad ID into query param."));
        }
        return zzfuj.zze((zzfua) zzfuj.zzn(zzfuj.zzl(zzfua.zzv(this.zzg.zza(this.zza, this.zzd)), new zzfnj() { // from class: com.google.android.gms.internal.ads.zzeqa
            @Override // com.google.android.gms.internal.ads.zzfnj
            public final Object apply(Object obj) {
                return this.zza.zzc((AdvertisingIdClient.Info) obj);
            }
        }, this.zzc), ((Long) uVar.f17802c.zzb(zzbar.zzaP)).longValue(), TimeUnit.MILLISECONDS, this.zzb), Throwable.class, new zzfnj() { // from class: com.google.android.gms.internal.ads.zzeqb
            @Override // com.google.android.gms.internal.ads.zzfnj
            public final Object apply(Object obj) {
                return this.zza.zzd((Throwable) obj);
            }
        }, this.zzc);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001b  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    public final zzeqd zzc(AdvertisingIdClient.Info info) {
        zzfks zzfksVar = new zzfks();
        if (!this.zze) {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzcF)).booleanValue()) {
                zzfkv zzfkvVarZzj = zzfkv.zzj(this.zza);
                info.getClass();
                String id2 = info.getId();
                id2.getClass();
                zzfksVar = zzfkvVarZzj.zzi(id2, this.zza.getPackageName(), ((Long) u.d.f17802c.zzb(zzbar.zzcJ)).longValue(), this.zzf);
            } else if (this.zze) {
                if (((Boolean) u.d.f17802c.zzb(zzbar.zzcG)).booleanValue()) {
                    try {
                        zzfkv zzfkvVarZzj2 = zzfkv.zzj(this.zza);
                        info.getClass();
                        String id3 = info.getId();
                        id3.getClass();
                        zzfksVar = zzfkvVarZzj2.zzi(id3, this.zza.getPackageName(), ((Long) u.d.f17802c.zzb(zzbar.zzcJ)).longValue(), this.zzf);
                    } catch (IOException | IllegalArgumentException e4) {
                        q.B.f17163g.zzu(e4, "AdIdInfoSignalSource.getPaidV1");
                        zzfksVar = new zzfks();
                    }
                }
            }
        } else if (this.zze) {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzcG)).booleanValue()) {
                zzfkv zzfkvVarZzj3 = zzfkv.zzj(this.zza);
                info.getClass();
                String id4 = info.getId();
                id4.getClass();
                zzfksVar = zzfkvVarZzj3.zzi(id4, this.zza.getPackageName(), ((Long) u.d.f17802c.zzb(zzbar.zzcJ)).longValue(), this.zzf);
            }
        }
        return new zzeqd(info, null, zzfksVar);
    }

    public final zzeqd zzd(Throwable th2) {
        zzbyt zzbytVar = s.f17771f.f17772a;
        ContentResolver contentResolver = this.zza.getContentResolver();
        return new zzeqd(null, contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id"), new zzfks());
    }
}
