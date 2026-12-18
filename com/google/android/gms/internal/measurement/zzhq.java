package com.google.android.gms.internal.measurement;

import android.net.Uri;
import t3.b;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhq {
    private static final b zza = new b();

    /* JADX WARN: Multi-variable type inference failed */
    public static synchronized Uri zza(String str) {
        b bVar = zza;
        Uri uri = (Uri) bVar.getOrDefault("com.google.android.gms.measurement", null);
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
        bVar.put("com.google.android.gms.measurement", uri2);
        return uri2;
    }
}
