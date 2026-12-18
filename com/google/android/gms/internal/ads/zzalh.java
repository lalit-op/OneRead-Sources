package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzalh {
    long zza;
    final String zzb;
    final String zzc;
    final long zzd;
    final long zze;
    final long zzf;
    final long zzg;
    final List zzh;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    public zzalh(String str, zzajx zzajxVar) {
        String str2 = zzajxVar.zzb;
        long j10 = zzajxVar.zzc;
        long j11 = zzajxVar.zzd;
        long j12 = zzajxVar.zze;
        long j13 = zzajxVar.zzf;
        ?? arrayList = zzajxVar.zzh;
        if (arrayList == 0) {
            Map map = zzajxVar.zzg;
            arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new zzakg((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        this(str, str2, j10, j11, j12, j13, arrayList);
    }

    private zzalh(String str, String str2, long j10, long j11, long j12, long j13, List list) {
        this.zzb = str;
        this.zzc = true == "".equals(str2) ? null : str2;
        this.zzd = j10;
        this.zze = j11;
        this.zzf = j12;
        this.zzg = j13;
        this.zzh = list;
    }

    public static zzalh zza(zzali zzaliVar) throws IOException {
        if (zzalk.zze(zzaliVar) != 538247942) {
            throw new IOException();
        }
        String strZzh = zzalk.zzh(zzaliVar);
        String strZzh2 = zzalk.zzh(zzaliVar);
        long jZzf = zzalk.zzf(zzaliVar);
        long jZzf2 = zzalk.zzf(zzaliVar);
        long jZzf3 = zzalk.zzf(zzaliVar);
        long jZzf4 = zzalk.zzf(zzaliVar);
        int iZze = zzalk.zze(zzaliVar);
        if (iZze < 0) {
            throw new IOException(alldocumentreader.office.viewer.filereader.utils.d.b("readHeaderList size=", iZze));
        }
        List listEmptyList = iZze == 0 ? Collections.emptyList() : new ArrayList();
        for (int i10 = 0; i10 < iZze; i10++) {
            listEmptyList.add(new zzakg(zzalk.zzh(zzaliVar).intern(), zzalk.zzh(zzaliVar).intern()));
        }
        return new zzalh(strZzh, strZzh2, jZzf, jZzf2, jZzf3, jZzf4, listEmptyList);
    }
}
