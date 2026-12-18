package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import org.json.JSONException;
import org.json.JSONObject;
import va.q;
import wa.s1;
import wa.u;
import xa.k;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdsn implements k, zzcft {
    private final Context zza;
    private final zzbzg zzb;
    private zzdsf zzc;
    private zzcei zzd;
    private boolean zze;
    private boolean zzf;
    private long zzg;
    private s1 zzh;
    private boolean zzi;

    public zzdsn(Context context, zzbzg zzbzgVar) {
        this.zza = context;
        this.zzb = zzbzgVar;
    }

    private final synchronized boolean zzl(s1 s1Var) {
        zzbaj zzbajVar = zzbar.zzif;
        u uVar = u.d;
        if (!((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            zzbza.zzj("Ad inspector had an internal error.");
            try {
                s1Var.zze(zzezx.zzd(16, null, null));
            } catch (RemoteException unused) {
            }
            return false;
        }
        if (this.zzc == null) {
            zzbza.zzj("Ad inspector had an internal error.");
            try {
                s1Var.zze(zzezx.zzd(16, null, null));
            } catch (RemoteException unused2) {
            }
            return false;
        }
        if (!this.zze && !this.zzf) {
            q.B.f17166j.getClass();
            if (System.currentTimeMillis() >= this.zzg + ((long) ((Integer) uVar.f17802c.zzb(zzbar.zzii)).intValue())) {
                return true;
            }
        }
        zzbza.zzj("Ad inspector cannot be opened because it is already open.");
        try {
            s1Var.zze(zzezx.zzd(19, null, null));
        } catch (RemoteException unused3) {
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzcft
    public final synchronized void zza(boolean z10) {
        try {
            if (z10) {
                x0.a("Ad inspector loaded.");
                this.zze = true;
                zzk("");
            } else {
                zzbza.zzj("Ad inspector failed to load.");
                try {
                    s1 s1Var = this.zzh;
                    if (s1Var != null) {
                        s1Var.zze(zzezx.zzd(17, null, null));
                    }
                } catch (RemoteException unused) {
                }
                this.zzi = true;
                this.zzd.destroy();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // xa.k
    public final synchronized void zzb() {
        this.zzf = true;
        zzk("");
    }

    @Override // xa.k
    public final void zzbF() {
    }

    @Override // xa.k
    public final void zzbo() {
    }

    @Override // xa.k
    public final void zzby() {
    }

    @Override // xa.k
    public final void zze() {
    }

    @Override // xa.k
    public final synchronized void zzf(int i10) {
        this.zzd.destroy();
        if (!this.zzi) {
            x0.a("Inspector closed.");
            s1 s1Var = this.zzh;
            if (s1Var != null) {
                try {
                    s1Var.zze(null);
                } catch (RemoteException unused) {
                }
            }
        }
        this.zzf = false;
        this.zze = false;
        this.zzg = 0L;
        this.zzi = false;
        this.zzh = null;
    }

    public final Activity zzg() {
        zzcei zzceiVar = this.zzd;
        if (zzceiVar == null || zzceiVar.zzaz()) {
            return null;
        }
        return this.zzd.zzi();
    }

    public final void zzh(zzdsf zzdsfVar) {
        this.zzc = zzdsfVar;
    }

    public final /* synthetic */ void zzi(String str) {
        JSONObject jSONObjectZze = this.zzc.zze();
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObjectZze.put("redirectUrl", str);
            } catch (JSONException unused) {
            }
        }
        this.zzd.zzb("window.inspectorInfo", jSONObjectZze.toString());
    }

    public final synchronized void zzj(s1 s1Var, zzbih zzbihVar, zzbia zzbiaVar) {
        if (zzl(s1Var)) {
            try {
                q qVar = q.B;
                zzceu zzceuVar = qVar.d;
                zzcei zzceiVarZza = zzceu.zza(this.zza, zzcfx.zza(), "", false, false, null, null, this.zzb, null, null, null, zzawe.zza(), null, null);
                this.zzd = zzceiVarZza;
                zzcfv zzcfvVarZzN = zzceiVarZza.zzN();
                if (zzcfvVarZzN == null) {
                    zzbza.zzj("Failed to obtain a web view for the ad inspector");
                    try {
                        s1Var.zze(zzezx.zzd(17, "Failed to obtain a web view for the ad inspector", null));
                        return;
                    } catch (RemoteException unused) {
                        return;
                    }
                }
                this.zzh = s1Var;
                zzcfvVarZzN.zzM(null, null, null, null, null, false, null, null, null, null, null, null, null, null, zzbihVar, null, new zzbig(this.zza), zzbiaVar);
                zzcfvVarZzN.zzA(this);
                this.zzd.loadUrl((String) u.d.f17802c.zzb(zzbar.zzig));
                rb.a.v0(this.zza, new AdOverlayInfoParcel(this, this.zzd, this.zzb), true);
                qVar.f17166j.getClass();
                this.zzg = System.currentTimeMillis();
            } catch (zzcet e4) {
                zzbza.zzk("Failed to obtain a web view for the ad inspector", e4);
                try {
                    s1Var.zze(zzezx.zzd(17, "Failed to obtain a web view for the ad inspector", null));
                } catch (RemoteException unused2) {
                }
            }
        }
    }

    public final synchronized void zzk(final String str) {
        if (this.zze && this.zzf) {
            zzbzn.zze.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdsm
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzi(str);
                }
            });
        }
    }
}
