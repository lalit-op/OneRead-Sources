package com.google.android.gms.internal.ads;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
final class zzevl implements zzfnj {
    final /* synthetic */ zzevp zza;

    public zzevl(zzevp zzevpVar) {
        this.zza = zzevpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfnj
    @NullableDecl
    public final /* bridge */ /* synthetic */ Object apply(@NullableDecl Object obj) {
        zzbza.zzh("", (zzdvi) obj);
        x0.a("Failed to get a cache key, reverting to legacy flow.");
        zzevp zzevpVar = this.zza;
        zzevpVar.zzd = new zzevo(null, zzevpVar.zze(), null);
        return this.zza.zzd;
    }
}
