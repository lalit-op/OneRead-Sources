package com.google.android.gms.internal.ads;

import android.content.Context;
import wa.e4;

/* JADX INFO: loaded from: classes2.dex */
final class zzcjo implements zzewh {
    private final zzchy zza;
    private Context zzb;
    private String zzc;
    private e4 zzd;

    public /* synthetic */ zzcjo(zzchy zzchyVar, zzcjn zzcjnVar) {
        this.zza = zzchyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzewh
    public final /* synthetic */ zzewh zza(e4 e4Var) {
        e4Var.getClass();
        this.zzd = e4Var;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzewh
    public final /* synthetic */ zzewh zzb(String str) {
        str.getClass();
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzewh
    public final /* synthetic */ zzewh zzc(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzewh
    public final zzewi zzd() {
        zzgxg.zzc(this.zzb, Context.class);
        zzgxg.zzc(this.zzc, String.class);
        zzgxg.zzc(this.zzd, e4.class);
        return new zzcjq(this.zza, this.zzb, this.zzc, this.zzd, null);
    }
}
