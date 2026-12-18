package com.google.android.gms.internal.ads;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes2.dex */
final class zzbqb implements DialogInterface.OnClickListener {
    final /* synthetic */ zzbqc zza;

    public zzbqb(zzbqc zzbqcVar) {
        this.zza = zzbqcVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.zza.zzg("User canceled the download.");
    }
}
