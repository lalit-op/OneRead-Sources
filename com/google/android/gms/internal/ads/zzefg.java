package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import va.i;
import va.q;
import wa.u;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
final class zzefg implements zzdee {
    private final Context zza;
    private final zzdmq zzb;
    private final zzeyx zzc;
    private final zzbzg zzd;
    private final zzeyc zze;
    private final zzfut zzf;
    private final zzcei zzg;
    private final zzbhr zzh;
    private final boolean zzi;

    public zzefg(Context context, zzdmq zzdmqVar, zzeyx zzeyxVar, zzbzg zzbzgVar, zzeyc zzeycVar, zzfut zzfutVar, zzcei zzceiVar, zzbhr zzbhrVar, boolean z10) {
        this.zza = context;
        this.zzb = zzdmqVar;
        this.zzc = zzeyxVar;
        this.zzd = zzbzgVar;
        this.zze = zzeycVar;
        this.zzf = zzfutVar;
        this.zzg = zzceiVar;
        this.zzh = zzbhrVar;
        this.zzi = z10;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0086  */
    /* JADX WARN: Code duplicated, block: B:18:0x008e  */
    /* JADX WARN: Code duplicated, block: B:21:0x009d  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c4  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzdee
    public final void zza(boolean z10, Context context, zzcvb zzcvbVar) {
        zzcei zzceiVar;
        boolean zZze;
        boolean z11;
        boolean zZzd;
        float fZza;
        zzdlv zzdlvVar = (zzdlv) zzfuj.zzp(this.zzf);
        try {
            zzeyc zzeycVar = this.zze;
            if (this.zzg.zzaB()) {
                if (((Boolean) u.d.f17802c.zzb(zzbar.zzaG)).booleanValue()) {
                    final zzcei zzceiVarZza = this.zzb.zza(this.zzc.zze, null, null);
                    zzbif.zzb(zzceiVarZza, zzdlvVar.zzg());
                    final zzdmu zzdmuVar = new zzdmu();
                    zzdmuVar.zza(this.zza, (View) zzceiVarZza);
                    zzdlvVar.zzl().zzi(zzceiVarZza, true, this.zzi ? this.zzh : null);
                    zzceiVarZza.zzN().zzA(new zzcft() { // from class: com.google.android.gms.internal.ads.zzefe
                        @Override // com.google.android.gms.internal.ads.zzcft
                        public final void zza(boolean z12) {
                            zzdmu zzdmuVar2 = zzdmuVar;
                            zzcei zzceiVar2 = zzceiVarZza;
                            zzdmuVar2.zzb();
                            zzceiVar2.zzY();
                            zzceiVar2.zzN().zzq();
                        }
                    });
                    zzceiVarZza.zzN().zzG(new zzcfu() { // from class: com.google.android.gms.internal.ads.zzeff
                        @Override // com.google.android.gms.internal.ads.zzcfu
                        public final void zza() {
                            zzceiVarZza.zzX();
                        }
                    });
                    zzeyh zzeyhVar = zzeycVar.zzt;
                    zzceiVarZza.zzab(zzeyhVar.zzb, zzeyhVar.zza, null);
                    zzceiVar = zzceiVarZza;
                }
                zzceiVar.zzan(true);
                if (this.zzi) {
                    zZze = this.zzh.zze(false);
                } else {
                    zZze = false;
                }
                h1 h1Var = q.B.f17160c;
                boolean zD = h1.d(this.zza);
                z11 = this.zzi;
                if (z11) {
                    zZzd = this.zzh.zzd();
                } else {
                    zZzd = false;
                }
                if (z11) {
                    fZza = this.zzh.zza();
                } else {
                    fZza = 0.0f;
                }
                zzeyc zzeycVar2 = this.zze;
                i iVar = new i(zZze, zD, zZzd, fZza, z10, zzeycVar2.zzP, zzeycVar2.zzQ);
                if (zzcvbVar != null) {
                    zzcvbVar.zzf();
                }
                zzddt zzddtVarZzh = zzdlvVar.zzh();
                zzeyc zzeycVar3 = this.zze;
                int i10 = zzeycVar3.zzR;
                zzbzg zzbzgVar = this.zzd;
                String str = zzeycVar3.zzC;
                zzeyh zzeyhVar2 = zzeycVar3.zzt;
                rb.a.v0(context, new AdOverlayInfoParcel(zzddtVarZzh, zzceiVar, i10, zzbzgVar, str, iVar, zzeyhVar2.zzb, zzeyhVar2.zza, this.zzc.zzf, zzcvbVar), true);
            }
            zzceiVar = this.zzg;
            zzceiVar.zzan(true);
            if (this.zzi) {
                zZze = this.zzh.zze(false);
            } else {
                zZze = false;
            }
            h1 h1Var2 = q.B.f17160c;
            boolean zD2 = h1.d(this.zza);
            z11 = this.zzi;
            if (z11) {
                zZzd = this.zzh.zzd();
            } else {
                zZzd = false;
            }
            if (z11) {
                fZza = this.zzh.zza();
            } else {
                fZza = 0.0f;
            }
            zzeyc zzeycVar4 = this.zze;
            i iVar2 = new i(zZze, zD2, zZzd, fZza, z10, zzeycVar4.zzP, zzeycVar4.zzQ);
            if (zzcvbVar != null) {
                zzcvbVar.zzf();
            }
            zzddt zzddtVarZzh2 = zzdlvVar.zzh();
            zzeyc zzeycVar5 = this.zze;
            int i11 = zzeycVar5.zzR;
            zzbzg zzbzgVar2 = this.zzd;
            String str2 = zzeycVar5.zzC;
            zzeyh zzeyhVar3 = zzeycVar5.zzt;
            rb.a.v0(context, new AdOverlayInfoParcel(zzddtVarZzh2, zzceiVar, i11, zzbzgVar2, str2, iVar2, zzeyhVar3.zzb, zzeyhVar3.zza, this.zzc.zzf, zzcvbVar), true);
        } catch (zzcet e4) {
            zzbza.zzh("", e4);
        }
    }
}
