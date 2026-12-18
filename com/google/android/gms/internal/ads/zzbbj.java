package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;
import va.q;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
@Deprecated
public final class zzbbj {
    private final List zza = new LinkedList();
    private final Map zzb;
    private final Object zzc;

    public zzbbj(boolean z10, String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.zzb = linkedHashMap;
        this.zzc = new Object();
        linkedHashMap.put("action", "make_wv");
        linkedHashMap.put("ad_format", str2);
    }

    public static final zzbbg zzf() {
        q.B.f17166j.getClass();
        return new zzbbg(SystemClock.elapsedRealtime(), null, null);
    }

    public final zzbbi zza() {
        zzbbi zzbbiVar;
        boolean zBooleanValue = ((Boolean) u.d.f17802c.zzb(zzbar.zzbG)).booleanValue();
        StringBuilder sb2 = new StringBuilder();
        HashMap map = new HashMap();
        synchronized (this.zzc) {
            for (zzbbg zzbbgVar : this.zza) {
                long jZza = zzbbgVar.zza();
                String strZzc = zzbbgVar.zzc();
                zzbbg zzbbgVarZzb = zzbbgVar.zzb();
                if (zzbbgVarZzb != null && jZza > 0) {
                    long jZza2 = jZza - zzbbgVarZzb.zza();
                    sb2.append(strZzc);
                    sb2.append('.');
                    sb2.append(jZza2);
                    sb2.append(',');
                    if (zBooleanValue) {
                        if (map.containsKey(Long.valueOf(zzbbgVarZzb.zza()))) {
                            StringBuilder sb3 = (StringBuilder) map.get(Long.valueOf(zzbbgVarZzb.zza()));
                            sb3.append('+');
                            sb3.append(strZzc);
                        } else {
                            map.put(Long.valueOf(zzbbgVarZzb.zza()), new StringBuilder(strZzc));
                        }
                    }
                }
            }
            this.zza.clear();
            String string = null;
            if (!TextUtils.isEmpty(null)) {
                sb2.append((String) null);
            } else if (sb2.length() > 0) {
                sb2.setLength(sb2.length() - 1);
            }
            StringBuilder sb4 = new StringBuilder();
            if (zBooleanValue) {
                for (Map.Entry entry : map.entrySet()) {
                    sb4.append((CharSequence) entry.getValue());
                    sb4.append('.');
                    long jLongValue = ((Long) entry.getKey()).longValue();
                    q qVar = q.B;
                    qVar.f17166j.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    qVar.f17166j.getClass();
                    sb4.append((jLongValue - SystemClock.elapsedRealtime()) + jCurrentTimeMillis);
                    sb4.append(',');
                }
                if (sb4.length() > 0) {
                    sb4.setLength(sb4.length() - 1);
                }
                string = sb4.toString();
            }
            zzbbiVar = new zzbbi(sb2.toString(), string);
        }
        return zzbbiVar;
    }

    public final Map zzb() {
        Map map;
        synchronized (this.zzc) {
            q.B.f17163g.zzf();
            map = this.zzb;
        }
        return map;
    }

    public final void zzc(zzbbj zzbbjVar) {
        synchronized (this.zzc) {
        }
    }

    public final void zzd(String str, String str2) {
        zzbaz zzbazVarZzf;
        if (TextUtils.isEmpty(str2) || (zzbazVarZzf = q.B.f17163g.zzf()) == null) {
            return;
        }
        synchronized (this.zzc) {
            zzbbf zzbbfVarZza = zzbazVarZzf.zza(str);
            Map map = this.zzb;
            map.put(str, zzbbfVarZza.zza((String) map.get(str), str2));
        }
    }

    public final boolean zze(zzbbg zzbbgVar, long j10, String... strArr) {
        synchronized (this.zzc) {
            for (int i10 = 0; i10 <= 0; i10++) {
                this.zza.add(new zzbbg(j10, strArr[i10], zzbbgVar));
            }
        }
        return true;
    }
}
