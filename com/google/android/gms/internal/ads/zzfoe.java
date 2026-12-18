package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class zzfoe implements Iterable {
    final /* synthetic */ CharSequence zza;
    final /* synthetic */ zzfoh zzb;

    public zzfoe(zzfoh zzfohVar, CharSequence charSequence) {
        this.zzb = zzfohVar;
        this.zza = charSequence;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.zzb.zzg(this.zza);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        zzfnk.zzb(sb2, this, ", ");
        sb2.append(']');
        return sb2.toString();
    }
}
