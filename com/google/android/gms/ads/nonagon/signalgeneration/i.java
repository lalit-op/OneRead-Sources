package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzgwy;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class i implements zzgwy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f7148a;

    public i(f fVar) {
        this.f7148a = fVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    public final Object zzb() {
        f fVar = this.f7148a;
        fVar.getClass();
        HashSet hashSet = new HashSet();
        hashSet.add(fVar.f7138a.toLowerCase(Locale.ROOT));
        return hashSet;
    }
}
