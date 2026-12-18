package com.google.android.gms.internal.ads;

import ab.z;
import android.location.Location;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oa.t;
import wa.h1;
import wa.t3;
import wa.w2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzboj implements z {
    private final Date zza;
    private final int zzb;
    private final Set zzc;
    private final boolean zzd;
    private final Location zze;
    private final int zzf;
    private final zzbdl zzg;
    private final boolean zzi;
    private final String zzk;
    private final List zzh = new ArrayList();
    private final Map zzj = new HashMap();

    public zzboj(Date date, int i10, Set set, Location location, boolean z10, int i11, zzbdl zzbdlVar, List list, boolean z11, int i12, String str) {
        Map map;
        String str2;
        Boolean bool;
        this.zza = date;
        this.zzb = i10;
        this.zzc = set;
        this.zze = location;
        this.zzd = z10;
        this.zzf = i11;
        this.zzg = zzbdlVar;
        this.zzi = z11;
        this.zzk = str;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (str3.startsWith("custom:")) {
                    String[] strArrSplit = str3.split(":", 3);
                    if (strArrSplit.length == 3) {
                        if ("true".equals(strArrSplit[2])) {
                            map = this.zzj;
                            str2 = strArrSplit[1];
                            bool = Boolean.TRUE;
                        } else if ("false".equals(strArrSplit[2])) {
                            map = this.zzj;
                            str2 = strArrSplit[1];
                            bool = Boolean.FALSE;
                        }
                        map.put(str2, bool);
                    }
                } else {
                    this.zzh.add(str3);
                }
            }
        }
    }

    public final float getAdVolume() {
        float fZze;
        w2 w2VarB = w2.b();
        synchronized (w2VarB.f17813e) {
            h1 h1Var = w2VarB.f17814f;
            fZze = 1.0f;
            if (h1Var != null) {
                try {
                    fZze = h1Var.zze();
                } catch (RemoteException e4) {
                    zzbza.zzh("Unable to get app volume.", e4);
                }
            }
        }
        return fZze;
    }

    @Override // ab.f
    @Deprecated
    public final Date getBirthday() {
        return this.zza;
    }

    @Override // ab.f
    @Deprecated
    public final int getGender() {
        return this.zzb;
    }

    @Override // ab.f
    public final Set<String> getKeywords() {
        return this.zzc;
    }

    public final Location getLocation() {
        return this.zze;
    }

    @Override // ab.z
    public final ra.d getNativeAdOptions() {
        zzbdl zzbdlVar = this.zzg;
        ra.d.a aVar = new ra.d.a();
        if (zzbdlVar != null) {
            int i10 = zzbdlVar.zza;
            if (i10 == 2) {
                aVar.f15819f = zzbdlVar.zze;
            } else {
                if (i10 != 3) {
                    if (i10 == 4) {
                        aVar.f15820g = zzbdlVar.zzg;
                        aVar.f15817c = zzbdlVar.zzh;
                    }
                }
                t3 t3Var = zzbdlVar.zzf;
                if (t3Var != null) {
                    aVar.f15818e = new t(t3Var);
                }
                aVar.f15819f = zzbdlVar.zze;
            }
            aVar.f15815a = zzbdlVar.zzb;
            aVar.f15816b = zzbdlVar.zzc;
            aVar.d = zzbdlVar.zzd;
        }
        return aVar.a();
    }

    @Override // ab.z
    public final db.b getNativeAdRequestOptions() {
        return zzbdl.zza(this.zzg);
    }

    public final boolean isAdMuted() {
        boolean zZzv;
        w2 w2VarB = w2.b();
        synchronized (w2VarB.f17813e) {
            h1 h1Var = w2VarB.f17814f;
            zZzv = false;
            if (h1Var != null) {
                try {
                    zZzv = h1Var.zzv();
                } catch (RemoteException e4) {
                    zzbza.zzh("Unable to get app mute state.", e4);
                }
            }
        }
        return zZzv;
    }

    @Override // ab.f
    @Deprecated
    public final boolean isDesignedForFamilies() {
        return this.zzi;
    }

    @Override // ab.f
    public final boolean isTesting() {
        return this.zzd;
    }

    @Override // ab.z
    public final boolean isUnifiedNativeAdRequested() {
        return this.zzh.contains("6");
    }

    @Override // ab.f
    public final int taggedForChildDirectedTreatment() {
        return this.zzf;
    }

    @Override // ab.z
    public final Map zza() {
        return this.zzj;
    }

    @Override // ab.z
    public final boolean zzb() {
        return this.zzh.contains("3");
    }
}
