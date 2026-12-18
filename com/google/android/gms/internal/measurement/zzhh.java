package com.google.android.gms.internal.measurement;

import android.net.Uri;
import javax.annotation.Nullable;
import t3.h;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhh {
    private final h zza;

    public zzhh(h hVar) {
        this.zza = hVar;
    }

    @Nullable
    public final String zza(@Nullable Uri uri, @Nullable String str, @Nullable String str2, String str3) {
        if (uri == null) {
            return null;
        }
        h hVar = (h) this.zza.getOrDefault(uri.toString(), null);
        if (hVar == null) {
            return null;
        }
        return (String) hVar.getOrDefault("".concat(str3), null);
    }
}
