package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.content.Intent;
import va.q;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
final class zzbpv implements DialogInterface.OnClickListener {
    final /* synthetic */ zzbpx zza;

    public zzbpv(zzbpx zzbpxVar) {
        this.zza = zzbpxVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        Intent intentZzb = this.zza.zzb();
        h1 h1Var = q.B.f17160c;
        h1.n(this.zza.zzb, intentZzb);
    }
}
