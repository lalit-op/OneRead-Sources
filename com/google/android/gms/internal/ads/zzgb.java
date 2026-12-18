package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgb extends zzfz {
    public final int zzd;
    public final String zze;
    public final Map zzf;
    public final byte[] zzg;

    public zzgb(int i10, String str, IOException iOException, Map map, zzfl zzflVar, byte[] bArr) {
        super(alldocumentreader.office.viewer.filereader.utils.d.b("Response code: ", i10), iOException, zzflVar, 2004, 1);
        this.zzd = i10;
        this.zze = str;
        this.zzf = map;
        this.zzg = bArr;
    }
}
