package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzdzm implements zzfuf {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzdzn zzb;

    public zzdzm(zzdzn zzdznVar, boolean z10) {
        this.zzb = zzdznVar;
        this.zza = z10;
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zza(Throwable th2) {
        zzbza.zzg("Failed to get signals bundle");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0080  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    /* JADX WARN: Code duplicated, block: B:37:0x0094  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a9  */
    @Override // com.google.android.gms.internal.ads.zzfuf
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        List listEmptyList;
        List listAsList;
        final ArrayList arrayList;
        Iterator it;
        byte b10;
        zzaxc zzaxcVar;
        Bundle bundle = (Bundle) obj;
        if (this.zzb.zzf()) {
            return;
        }
        Object obj2 = bundle.get("ad_types");
        if (!(obj2 instanceof List)) {
            if (obj2 instanceof String[]) {
                listAsList = Arrays.asList((String[]) obj2);
            } else {
                listEmptyList = Collections.emptyList();
            }
            arrayList = new ArrayList();
            it = listEmptyList.iterator();
            while (it.hasNext()) {
                switch ((String) it.next()) {
                    case "banner":
                        b10 = 0;
                        break;
                    case "native":
                        b10 = 2;
                        break;
                    case "rewarded":
                        b10 = 3;
                        break;
                    case "interstitial":
                        b10 = 1;
                        break;
                    default:
                        b10 = -1;
                        break;
                }
                if (b10 != 0) {
                    zzaxcVar = zzaxc.BANNER;
                } else if (b10 != 1) {
                    zzaxcVar = zzaxc.INTERSTITIAL;
                } else if (b10 != 2) {
                    zzaxcVar = zzaxc.NATIVE_APP_INSTALL;
                } else if (b10 != 3) {
                    zzaxcVar = zzaxc.AD_FORMAT_TYPE_UNSPECIFIED;
                } else {
                    zzaxcVar = zzaxc.REWARD_BASED_VIDEO_AD;
                }
                arrayList.add(zzaxcVar);
            }
            final zzayr zzayrVarZzb = zzdzn.zzb(this.zzb, bundle);
            final zzayi zzayiVarZza = zzdzn.zza(this.zzb, bundle);
            zzdzb zzdzbVar = this.zzb.zza;
            final boolean z10 = this.zza;
            zzdzbVar.zza(new zzfcd() { // from class: com.google.android.gms.internal.ads.zzdzl
                @Override // com.google.android.gms.internal.ads.zzfcd
                public final Object zza(Object obj3) {
                    zzdzm zzdzmVar = this.zza;
                    boolean z11 = z10;
                    ArrayList arrayList2 = arrayList;
                    zzayi zzayiVar = zzayiVarZza;
                    zzayr zzayrVar = zzayrVarZzb;
                    SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj3;
                    if (zzdzmVar.zzb.zzf()) {
                        return null;
                    }
                    byte[] bArrZze = zzdzn.zze(zzdzmVar.zzb, z11, arrayList2, zzayiVar, zzayrVar);
                    zzdzq.zzg(sQLiteDatabase, z11, true);
                    zzdzq.zzd(sQLiteDatabase, zzdzmVar.zzb.zzf.zzd(), bArrZze);
                    return null;
                }
            });
        }
        listAsList = (List) obj2;
        ArrayList arrayList2 = new ArrayList(listAsList.size());
        for (Object obj3 : listAsList) {
            if (obj3 instanceof String) {
                arrayList2.add((String) obj3);
            }
        }
        listEmptyList = Collections.unmodifiableList(arrayList2);
        arrayList = new ArrayList();
        it = listEmptyList.iterator();
        while (it.hasNext()) {
            switch ((String) it.next()) {
                case -1396342996:
                    if (!r1.equals("banner")) {
                        b10 = 0;
                    } else {
                        b10 = -1;
                    }
                    break;
                case -1052618729:
                    if (!r1.equals("native")) {
                        b10 = 2;
                    } else {
                        b10 = -1;
                    }
                    break;
                case -239580146:
                    if (!r1.equals("rewarded")) {
                        b10 = 3;
                    } else {
                        b10 = -1;
                    }
                    break;
                case 604727084:
                    if (!r1.equals("interstitial")) {
                        b10 = 1;
                    } else {
                        b10 = -1;
                    }
                    break;
                default:
                    b10 = -1;
                    break;
            }
            if (b10 != 0) {
                zzaxcVar = zzaxc.BANNER;
            } else if (b10 != 1) {
                zzaxcVar = zzaxc.INTERSTITIAL;
            } else if (b10 != 2) {
                zzaxcVar = zzaxc.NATIVE_APP_INSTALL;
            } else if (b10 != 3) {
                zzaxcVar = zzaxc.AD_FORMAT_TYPE_UNSPECIFIED;
            } else {
                zzaxcVar = zzaxc.REWARD_BASED_VIDEO_AD;
            }
            arrayList.add(zzaxcVar);
        }
        final zzayr zzayrVarZzb2 = zzdzn.zzb(this.zzb, bundle);
        final zzayi zzayiVarZza2 = zzdzn.zza(this.zzb, bundle);
        zzdzb zzdzbVar2 = this.zzb.zza;
        final boolean z11 = this.zza;
        zzdzbVar2.zza(new zzfcd() { // from class: com.google.android.gms.internal.ads.zzdzl
            @Override // com.google.android.gms.internal.ads.zzfcd
            public final Object zza(Object obj4) {
                zzdzm zzdzmVar = this.zza;
                boolean z12 = z11;
                ArrayList arrayList3 = arrayList;
                zzayi zzayiVar = zzayiVarZza2;
                zzayr zzayrVar = zzayrVarZzb2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj4;
                if (zzdzmVar.zzb.zzf()) {
                    return null;
                }
                byte[] bArrZze = zzdzn.zze(zzdzmVar.zzb, z12, arrayList3, zzayiVar, zzayrVar);
                zzdzq.zzg(sQLiteDatabase, z12, true);
                zzdzq.zzd(sQLiteDatabase, zzdzmVar.zzb.zzf.zzd(), bArrZze);
                return null;
            }
        });
    }
}
