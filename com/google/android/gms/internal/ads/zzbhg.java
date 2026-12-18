package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzbhg implements zzbhp {
    @Override // com.google.android.gms.internal.ads.zzbhp
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcei zzceiVar = (zzcei) obj;
        if (zzceiVar.zzJ() != null) {
            zzceiVar.zzJ().zza();
        }
        com.google.android.gms.ads.internal.overlay.b bVarZzL = zzceiVar.zzL();
        if (bVarZzL != null) {
            bVarZzL.zzb();
            return;
        }
        com.google.android.gms.ads.internal.overlay.b bVarZzM = zzceiVar.zzM();
        if (bVarZzM != null) {
            bVarZzM.zzb();
        } else {
            zzbza.zzj("A GMSG tried to close something that wasn't an overlay.");
        }
    }
}
