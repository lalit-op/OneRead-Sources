package com.google.android.gms.internal.ads;

import android.content.Context;
import wa.e4;

/* JADX INFO: loaded from: classes2.dex */
final class zzciq implements zzeuq {
    private final zzchy zza;
    private Context zzb;
    private String zzc;
    private e4 zzd;

    public /* synthetic */ zzciq(zzchy zzchyVar, zzcip zzcipVar) {
        this.zza = zzchyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeuq
    public final /* synthetic */ zzeuq zza(e4 e4Var) {
        e4Var.getClass();
        this.zzd = e4Var;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzeuq
    public final /* synthetic */ zzeuq zzb(String str) {
        str.getClass();
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzeuq
    public final /* synthetic */ zzeuq zzc(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzeuq
    public final zzeur zzd() {
        zzgxg.zzc(this.zzb, Context.class);
        zzgxg.zzc(this.zzc, String.class);
        zzgxg.zzc(this.zzd, e4.class);
        return new zzcis(this.zza, this.zzb, this.zzc, this.zzd, null);
    }
}
