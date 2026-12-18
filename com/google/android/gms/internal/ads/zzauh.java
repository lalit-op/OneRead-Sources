package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
final class zzauh implements Comparator {
    public zzauh(zzauj zzaujVar) {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        zzaun zzaunVar = (zzaun) obj;
        zzaun zzaunVar2 = (zzaun) obj2;
        int i10 = zzaunVar.zzc - zzaunVar2.zzc;
        return i10 != 0 ? i10 : (zzaunVar.zza > zzaunVar2.zza ? 1 : (zzaunVar.zza == zzaunVar2.zza ? 0 : -1));
    }
}
