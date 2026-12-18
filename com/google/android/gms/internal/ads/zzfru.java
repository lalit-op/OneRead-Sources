package com.google.android.gms.internal.ads;

import java.util.AbstractMap;

/* JADX INFO: loaded from: classes2.dex */
final class zzfru extends zzfqk {
    final /* synthetic */ zzfrv zza;

    public zzfru(zzfrv zzfrvVar) {
        this.zza = zzfrvVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        zzfnu.zza(i10, this.zza.zzc, "index");
        zzfrv zzfrvVar = this.zza;
        int i11 = i10 + i10;
        Object obj = zzfrvVar.zzb[i11];
        obj.getClass();
        Object obj2 = zzfrvVar.zzb[i11 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzfqf
    public final boolean zzf() {
        return true;
    }
}
