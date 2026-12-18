package com.google.android.gms.ads.nonagon.signalgeneration;

import android.util.Pair;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzb extends LinkedHashMap {
    final /* synthetic */ s zza;

    public zzb(s sVar) {
        this.zza = sVar;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        synchronized (this.zza) {
            int size = size();
            s sVar = this.zza;
            if (size <= sVar.f7185a) {
                return false;
            }
            sVar.f7189f.add(new Pair((String) entry.getKey(), (String) ((Pair) entry.getValue()).second));
            return size() > this.zza.f7185a;
        }
    }
}
