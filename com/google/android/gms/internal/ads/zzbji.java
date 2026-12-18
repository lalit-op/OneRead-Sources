package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.DeadObjectException;

/* JADX INFO: loaded from: classes2.dex */
final class zzbji implements com.google.android.gms.common.internal.b.a {
    final /* synthetic */ zzbzs zza;
    final /* synthetic */ zzbjk zzb;

    public zzbji(zzbjk zzbjkVar, zzbzs zzbzsVar) {
        this.zzb = zzbjkVar;
        this.zza = zzbzsVar;
    }

    @Override // com.google.android.gms.common.internal.b.a
    public final void onConnected(Bundle bundle) {
        try {
            this.zza.zzd(this.zzb.zza.zzp());
        } catch (DeadObjectException e4) {
            this.zza.zze(e4);
        }
    }

    @Override // com.google.android.gms.common.internal.b.a
    public final void onConnectionSuspended(int i10) {
        this.zza.zze(new RuntimeException(alldocumentreader.office.viewer.filereader.utils.d.b("onConnectionSuspended: ", i10)));
    }
}
