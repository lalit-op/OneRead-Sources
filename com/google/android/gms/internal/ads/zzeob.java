package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.IOException;
import java.util.concurrent.Callable;
import va.q;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeob implements zzepn {
    private final Context zza;
    private final zzfuu zzb;
    private final zzeyx zzc;

    public zzeob(Context context, zzfuu zzfuuVar, zzeyx zzeyxVar) {
        this.zza = context;
        this.zzb = zzfuuVar;
        this.zzc = zzeyxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 53;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        return this.zzb.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzeoa
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc();
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x0047 A[Catch: IOException -> 0x002e, TryCatch #0 {IOException -> 0x002e, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:10:0x0033, B:15:0x0059, B:17:0x007f, B:22:0x00a5, B:24:0x00d8, B:20:0x0093, B:13:0x0047), top: B:28:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0059 A[Catch: IOException -> 0x002e, TryCatch #0 {IOException -> 0x002e, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:10:0x0033, B:15:0x0059, B:17:0x007f, B:22:0x00a5, B:24:0x00d8, B:20:0x0093, B:13:0x0047), top: B:28:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0093 A[Catch: IOException -> 0x002e, TryCatch #0 {IOException -> 0x002e, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:10:0x0033, B:15:0x0059, B:17:0x007f, B:22:0x00a5, B:24:0x00d8, B:20:0x0093, B:13:0x0047), top: B:28:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00a5 A[Catch: IOException -> 0x002e, TryCatch #0 {IOException -> 0x002e, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:10:0x0033, B:15:0x0059, B:17:0x007f, B:22:0x00a5, B:24:0x00d8, B:20:0x0093, B:13:0x0047), top: B:28:0x0000 }] */
    public final zzeoc zzc() {
        zzfks zzfksVar;
        boolean z10;
        boolean zZzp;
        try {
            Context context = this.zza;
            boolean zZzb = this.zzc.zzb();
            zzfks zzfksVar2 = new zzfks();
            zzfks zzfksVar3 = new zzfks();
            if (zZzb) {
                if (!((Boolean) u.d.f17802c.zzb(zzbar.zzcC)).booleanValue()) {
                    return new zzeoc(true);
                }
            }
            if (!zZzb) {
                if (((Boolean) u.d.f17802c.zzb(zzbar.zzcy)).booleanValue()) {
                    zzfksVar2 = zzfkv.zzj(context).zzh(((Long) u.d.f17802c.zzb(zzbar.zzcJ)).longValue(), q.B.f17163g.zzh().zzP());
                } else if (zZzb) {
                    if (((Boolean) u.d.f17802c.zzb(zzbar.zzcA)).booleanValue()) {
                        zzfksVar2 = zzfkv.zzj(context).zzh(((Long) u.d.f17802c.zzb(zzbar.zzcJ)).longValue(), q.B.f17163g.zzh().zzP());
                    }
                }
            } else if (zZzb) {
                if (((Boolean) u.d.f17802c.zzb(zzbar.zzcA)).booleanValue()) {
                    zzfksVar2 = zzfkv.zzj(context).zzh(((Long) u.d.f17802c.zzb(zzbar.zzcJ)).longValue(), q.B.f17163g.zzh().zzP());
                }
            }
            if (zZzb) {
                if (zZzb) {
                    if (((Boolean) u.d.f17802c.zzb(zzbar.zzcB)).booleanValue()) {
                        zzfkw zzfkwVarZzi = zzfkw.zzi(context);
                        zzfks zzfksVarZzh = zzfkwVarZzi.zzh(((Long) u.d.f17802c.zzb(zzbar.zzcK)).longValue(), q.B.f17163g.zzh().zzP());
                        boolean zZzo = zzfkwVarZzi.zzo();
                        zZzp = zzfkwVarZzi.zzp();
                        zzfksVar = zzfksVarZzh;
                        z10 = zZzo;
                    }
                }
                zzfksVar = zzfksVar3;
                z10 = true;
                zZzp = true;
            } else {
                if (((Boolean) u.d.f17802c.zzb(zzbar.zzcz)).booleanValue()) {
                    zzfkw zzfkwVarZzi2 = zzfkw.zzi(context);
                    zzfks zzfksVarZzh2 = zzfkwVarZzi2.zzh(((Long) u.d.f17802c.zzb(zzbar.zzcK)).longValue(), q.B.f17163g.zzh().zzP());
                    boolean zZzo2 = zzfkwVarZzi2.zzo();
                    zZzp = zzfkwVarZzi2.zzp();
                    zzfksVar = zzfksVarZzh2;
                    z10 = zZzo2;
                } else {
                    if (zZzb) {
                        if (((Boolean) u.d.f17802c.zzb(zzbar.zzcB)).booleanValue()) {
                            zzfkw zzfkwVarZzi3 = zzfkw.zzi(context);
                            zzfks zzfksVarZzh3 = zzfkwVarZzi3.zzh(((Long) u.d.f17802c.zzb(zzbar.zzcK)).longValue(), q.B.f17163g.zzh().zzP());
                            boolean zZzo3 = zzfkwVarZzi3.zzo();
                            zZzp = zzfkwVarZzi3.zzp();
                            zzfksVar = zzfksVarZzh3;
                            z10 = zZzo3;
                        }
                    }
                    zzfksVar = zzfksVar3;
                    z10 = true;
                    zZzp = true;
                }
            }
            return new zzeoc(zzfksVar2, zzfksVar, z10, zZzp, zZzb);
        } catch (IOException e4) {
            q.B.f17163g.zzu(e4, "PerAppIdSignal");
            return new zzeoc(this.zzc.zzb());
        }
    }
}
