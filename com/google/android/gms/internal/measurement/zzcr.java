package com.google.android.gms.internal.measurement;

import android.app.Activity;
import com.google.android.gms.common.internal.l;
import sb.b;

/* JADX INFO: loaded from: classes2.dex */
final class zzcr extends zzdu {
    final /* synthetic */ Activity zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzef zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcr(zzef zzefVar, Activity activity, String str, String str2) {
        super(zzefVar, true);
        this.zzd = zzefVar;
        this.zza = activity;
        this.zzb = str;
        this.zzc = str2;
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    public final void zza() {
        zzcc zzccVar = this.zzd.zzj;
        l.h(zzccVar);
        zzccVar.setCurrentScreen(new b(this.zza), this.zzb, this.zzc, this.zzh);
    }
}
