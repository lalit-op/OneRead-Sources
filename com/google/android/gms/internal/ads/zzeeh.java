package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeeh {
    private final qb.c zza;
    private final zzeei zzb;
    private final zzfff zzc;
    private final List zzd = Collections.synchronizedList(new ArrayList());
    private final boolean zze = ((Boolean) u.d.f17802c.zzb(zzbar.zzgu)).booleanValue();
    private final zzeay zzf;

    public zzeeh(qb.c cVar, zzeei zzeeiVar, zzeay zzeayVar, zzfff zzfffVar) {
        this.zza = cVar;
        this.zzb = zzeeiVar;
        this.zzf = zzeayVar;
        this.zzc = zzfffVar;
    }

    public static void zzg(zzeeh zzeehVar, String str, int i10, long j10, String str2, Integer num) {
        String strD = str + "." + i10 + "." + j10;
        if (!TextUtils.isEmpty(str2)) {
            strD = alldocumentreader.office.viewer.filereader.utils.d.d(strD, ".", str2);
        }
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzbv)).booleanValue() && num != null && !TextUtils.isEmpty(str2)) {
            strD = strD + "." + num;
        }
        zzeehVar.zzd.add(strD);
    }

    public final zzfut zze(zzeyo zzeyoVar, zzeyc zzeycVar, zzfut zzfutVar, zzffb zzffbVar) {
        zzeyf zzeyfVar = zzeyoVar.zzb.zzb;
        long jA = this.zza.a();
        String str = zzeycVar.zzx;
        if (str != null) {
            zzfuj.zzq(zzfutVar, new zzeeg(this, jA, str, zzeycVar, zzeyfVar, zzffbVar, zzeyoVar), zzbzn.zzf);
        }
        return zzfutVar;
    }

    public final String zzf() {
        return TextUtils.join("_", this.zzd);
    }
}
