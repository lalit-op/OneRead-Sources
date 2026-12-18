package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfn implements zzfg {
    private final Context zza;
    private final List zzb = new ArrayList();
    private final zzfg zzc;
    private zzfg zzd;
    private zzfg zze;
    private zzfg zzf;
    private zzfg zzg;
    private zzfg zzh;
    private zzfg zzi;
    private zzfg zzj;
    private zzfg zzk;

    public zzfn(Context context, zzfg zzfgVar) {
        this.zza = context.getApplicationContext();
        this.zzc = zzfgVar;
    }

    private final zzfg zzg() {
        if (this.zze == null) {
            zzez zzezVar = new zzez(this.zza);
            this.zze = zzezVar;
            zzh(zzezVar);
        }
        return this.zze;
    }

    private final void zzh(zzfg zzfgVar) {
        for (int i10 = 0; i10 < this.zzb.size(); i10++) {
            zzfgVar.zzf((zzgi) this.zzb.get(i10));
        }
    }

    private static final void zzi(zzfg zzfgVar, zzgi zzgiVar) {
        if (zzfgVar != null) {
            zzfgVar.zzf(zzgiVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzr
    public final int zza(byte[] bArr, int i10, int i11) {
        zzfg zzfgVar = this.zzk;
        zzfgVar.getClass();
        return zzfgVar.zza(bArr, i10, i11);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    @Override // com.google.android.gms.internal.ads.zzfg
    public final long zzb(zzfl zzflVar) {
        zzfg zzfgVarZzg;
        zzdl.zzf(this.zzk == null);
        String scheme = zzflVar.zza.getScheme();
        if (zzew.zzX(zzflVar.zza)) {
            String path = zzflVar.zza.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.zzd == null) {
                    zzfw zzfwVar = new zzfw();
                    this.zzd = zzfwVar;
                    zzh(zzfwVar);
                }
                zzfgVarZzg = this.zzd;
            } else {
                zzfgVarZzg = zzg();
            }
        } else if ("asset".equals(scheme)) {
            zzfgVarZzg = zzg();
        } else if ("content".equals(scheme)) {
            if (this.zzf == null) {
                zzfd zzfdVar = new zzfd(this.zza);
                this.zzf = zzfdVar;
                zzh(zzfdVar);
            }
            zzfgVarZzg = this.zzf;
        } else if ("rtmp".equals(scheme)) {
            if (this.zzg == null) {
                try {
                    zzfg zzfgVar = (zzfg) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                    this.zzg = zzfgVar;
                    zzh(zzfgVar);
                } catch (ClassNotFoundException unused) {
                    zzee.zze("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                } catch (Exception e4) {
                    throw new RuntimeException("Error instantiating RTMP extension", e4);
                }
                if (this.zzg == null) {
                    this.zzg = this.zzc;
                }
            }
            zzfgVarZzg = this.zzg;
        } else if ("udp".equals(scheme)) {
            if (this.zzh == null) {
                zzgk zzgkVar = new zzgk(2000);
                this.zzh = zzgkVar;
                zzh(zzgkVar);
            }
            zzfgVarZzg = this.zzh;
        } else if ("data".equals(scheme)) {
            if (this.zzi == null) {
                zzfe zzfeVar = new zzfe();
                this.zzi = zzfeVar;
                zzh(zzfeVar);
            }
            zzfgVarZzg = this.zzi;
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            if (this.zzj == null) {
                zzgg zzggVar = new zzgg(this.zza);
                this.zzj = zzggVar;
                zzh(zzggVar);
            }
            zzfgVarZzg = this.zzj;
        } else {
            zzfgVarZzg = this.zzc;
        }
        this.zzk = zzfgVarZzg;
        return this.zzk.zzb(zzflVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final Uri zzc() {
        zzfg zzfgVar = this.zzk;
        if (zzfgVar == null) {
            return null;
        }
        return zzfgVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final void zzd() {
        zzfg zzfgVar = this.zzk;
        if (zzfgVar != null) {
            try {
                zzfgVar.zzd();
            } finally {
                this.zzk = null;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final Map zze() {
        zzfg zzfgVar = this.zzk;
        return zzfgVar == null ? Collections.emptyMap() : zzfgVar.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final void zzf(zzgi zzgiVar) {
        zzgiVar.getClass();
        this.zzc.zzf(zzgiVar);
        this.zzb.add(zzgiVar);
        zzi(this.zzd, zzgiVar);
        zzi(this.zze, zzgiVar);
        zzi(this.zzf, zzgiVar);
        zzi(this.zzg, zzgiVar);
        zzi(this.zzh, zzgiVar);
        zzi(this.zzi, zzgiVar);
        zzi(this.zzj, zzgiVar);
    }
}
