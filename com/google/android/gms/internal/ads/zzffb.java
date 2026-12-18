package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzffb {
    private final zzeeh zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final Context zze;
    private final zzeyp zzf;
    private final zzeyq zzg;
    private final qb.c zzh;
    private final zzapw zzi;

    public zzffb(zzeeh zzeehVar, zzbzg zzbzgVar, String str, String str2, Context context, zzeyp zzeypVar, zzeyq zzeyqVar, qb.c cVar, zzapw zzapwVar) {
        this.zza = zzeehVar;
        this.zzb = zzbzgVar.zza;
        this.zzc = str;
        this.zzd = str2;
        this.zze = context;
        this.zzf = zzeypVar;
        this.zzg = zzeyqVar;
        this.zzh = cVar;
        this.zzi = zzapwVar;
    }

    public static final List zzf(int i10, int i11, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(zzi((String) it.next(), "@gw_mpe@", alldocumentreader.office.viewer.filereader.utils.d.b("2.", i11)));
        }
        return arrayList;
    }

    public static final List zzg(List list, String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(zzi((String) it.next(), "@gw_adnetstatus@", str));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zzh(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return zzbyz.zzl() ? "fakeForAdDebugLog" : str;
    }

    private static String zzi(String str, String str2, String str3) {
        if (true == TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        return str.replaceAll(str2, str3);
    }

    public final List zzc(zzeyo zzeyoVar, zzeyc zzeycVar, List list) {
        return zzd(zzeyoVar, zzeycVar, false, "", "", list);
    }

    public final List zzd(zzeyo zzeyoVar, zzeyc zzeycVar, boolean z10, String str, String str2, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            boolean z11 = true;
            String strZzi = zzi(zzi(zzi((String) it.next(), "@gw_adlocid@", zzeyoVar.zza.zza.zzf), "@gw_adnetrefresh@", true != z10 ? "0" : "1"), "@gw_sdkver@", this.zzb);
            if (zzeycVar != null) {
                strZzi = zzbxh.zzc(zzi(zzi(zzi(strZzi, "@gw_qdata@", zzeycVar.zzz), "@gw_adnetid@", zzeycVar.zzy), "@gw_allocid@", zzeycVar.zzx), this.zze, zzeycVar.zzX);
            }
            String strZzi2 = zzi(zzi(zzi(strZzi, "@gw_adnetstatus@", this.zza.zzf()), "@gw_seqnum@", this.zzc), "@gw_sessid@", this.zzd);
            boolean z12 = false;
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzda)).booleanValue() && !TextUtils.isEmpty(str)) {
                z12 = true;
            }
            boolean z13 = !TextUtils.isEmpty(str2);
            if (z12) {
                z11 = z13;
            } else {
                if (z13) {
                }
                arrayList.add(strZzi2);
            }
            if (this.zzi.zzf(Uri.parse(strZzi2))) {
                Uri.Builder builderBuildUpon = Uri.parse(strZzi2).buildUpon();
                if (z12) {
                    builderBuildUpon = builderBuildUpon.appendQueryParameter("ms", str);
                }
                if (z11) {
                    builderBuildUpon = builderBuildUpon.appendQueryParameter("attok", str2);
                }
                strZzi2 = builderBuildUpon.build().toString();
            }
            arrayList.add(strZzi2);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005f A[LOOP:0: B:13:0x0059->B:15:0x005f, LOOP_END] */
    public final List zze(zzeyc zzeycVar, List list, zzbud zzbudVar) {
        zzeyp zzeypVar;
        zzfnq zzfnqVarZzd;
        String str;
        String str2;
        Iterator it;
        ArrayList arrayList = new ArrayList();
        long jB = this.zzh.b();
        try {
            String strZzc = zzbudVar.zzc();
            String string = Integer.toString(zzbudVar.zzb());
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzdb)).booleanValue()) {
                zzeyq zzeyqVar = this.zzg;
                if (zzeyqVar == null) {
                    zzfnqVarZzd = zzfnq.zzc();
                } else {
                    zzeypVar = zzeyqVar.zza;
                }
                str = (String) zzfnqVarZzd.zza(new zzfnj() { // from class: com.google.android.gms.internal.ads.zzfez
                    @Override // com.google.android.gms.internal.ads.zzfnj
                    public final Object apply(Object obj) {
                        return zzffb.zzh(((zzeyp) obj).zza);
                    }
                }).zzb("");
                str2 = (String) zzfnqVarZzd.zza(new zzfnj() { // from class: com.google.android.gms.internal.ads.zzffa
                    @Override // com.google.android.gms.internal.ads.zzfnj
                    public final Object apply(Object obj) {
                        return zzffb.zzh(((zzeyp) obj).zzb);
                    }
                }).zzb("");
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(zzbxh.zzc(zzi(zzi(zzi(zzi(zzi(zzi((String) it.next(), "@gw_rwd_userid@", Uri.encode(str)), "@gw_rwd_custom_data@", Uri.encode(str2)), "@gw_tmstmp@", Long.toString(jB)), "@gw_rwd_itm@", Uri.encode(strZzc)), "@gw_rwd_amt@", string), "@gw_sdkver@", this.zzb), this.zze, zzeycVar.zzX));
                }
                return arrayList;
            }
            zzeypVar = this.zzf;
            zzfnqVarZzd = zzfnq.zzd(zzeypVar);
            str = (String) zzfnqVarZzd.zza(new zzfnj() { // from class: com.google.android.gms.internal.ads.zzfez
                @Override // com.google.android.gms.internal.ads.zzfnj
                public final Object apply(Object obj) {
                    return zzffb.zzh(((zzeyp) obj).zza);
                }
            }).zzb("");
            str2 = (String) zzfnqVarZzd.zza(new zzfnj() { // from class: com.google.android.gms.internal.ads.zzffa
                @Override // com.google.android.gms.internal.ads.zzfnj
                public final Object apply(Object obj) {
                    return zzffb.zzh(((zzeyp) obj).zzb);
                }
            }).zzb("");
            it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(zzbxh.zzc(zzi(zzi(zzi(zzi(zzi(zzi((String) it.next(), "@gw_rwd_userid@", Uri.encode(str)), "@gw_rwd_custom_data@", Uri.encode(str2)), "@gw_tmstmp@", Long.toString(jB)), "@gw_rwd_itm@", Uri.encode(strZzc)), "@gw_rwd_amt@", string), "@gw_sdkver@", this.zzb), this.zze, zzeycVar.zzX));
            }
            return arrayList;
        } catch (RemoteException e4) {
            zzbza.zzh("Unable to determine award type and amount.", e4);
            return arrayList;
        }
    }
}
