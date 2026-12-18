package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzgwy;
import com.google.android.gms.internal.ads.zzgxg;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class h implements zzgwy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f7144a;

    public h(f fVar) {
        this.f7144a = fVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    public final Object zzb() {
        String lowerCase = this.f7144a.f7138a.toLowerCase(Locale.ROOT);
        zzgxg.zzb(lowerCase);
        return lowerCase;
    }
}
