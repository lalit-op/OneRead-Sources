package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzadx extends zzadp {
    public static final Parcelable.Creator<zzadx> CREATOR = new zzadw();
    public final String zza;

    @Deprecated
    public final String zzb;
    public final zzfqk zzc;

    public zzadx(String str, String str2, List list) {
        super(str);
        zzdl.zzd(!list.isEmpty());
        this.zza = str2;
        zzfqk zzfqkVarZzm = zzfqk.zzm(list);
        this.zzc = zzfqkVarZzm;
        this.zzb = (String) zzfqkVarZzm.get(0);
    }

    private static List zzb(String str) {
        int i10;
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                i10 = Integer.parseInt(str.substring(8, 10));
            } else {
                if (str.length() < 7) {
                    if (str.length() >= 4) {
                        i10 = Integer.parseInt(str.substring(0, 4));
                    }
                    return arrayList;
                }
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                i10 = Integer.parseInt(str.substring(5, 7));
            }
            arrayList.add(Integer.valueOf(i10));
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzadx.class == obj.getClass()) {
            zzadx zzadxVar = (zzadx) obj;
            if (zzew.zzU(this.zzf, zzadxVar.zzf) && zzew.zzU(this.zza, zzadxVar.zza) && this.zzc.equals(zzadxVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zzf.hashCode() + 527;
        String str = this.zza;
        return this.zzc.hashCode() + (((iHashCode * 31) + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // com.google.android.gms.internal.ads.zzadp
    public final String toString() {
        return this.zzf + ": description=" + this.zza + ": values=" + String.valueOf(this.zzc);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.zzf);
        parcel.writeString(this.zza);
        parcel.writeStringArray((String[]) this.zzc.toArray(new String[0]));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:71:0x0106  */
    @Override // com.google.android.gms.internal.ads.zzadp, com.google.android.gms.internal.ads.zzbp
    public final void zza(zzbk zzbkVar) {
        switch (this.zzf) {
            case "TT2":
            case "TIT2":
                zzbkVar.zzq((CharSequence) this.zzc.get(0));
                break;
            case "TP1":
            case "TPE1":
                zzbkVar.zze((CharSequence) this.zzc.get(0));
                break;
            case "TP2":
            case "TPE2":
                zzbkVar.zzc((CharSequence) this.zzc.get(0));
                break;
            case "TAL":
            case "TALB":
                zzbkVar.zzd((CharSequence) this.zzc.get(0));
                break;
            case "TRK":
            case "TRCK":
                String[] strArrZzah = zzew.zzah((String) this.zzc.get(0), PackagingURIHelper.FORWARD_SLASH_STRING);
                try {
                    int i10 = Integer.parseInt(strArrZzah[0]);
                    Integer numValueOf = strArrZzah.length > 1 ? Integer.valueOf(Integer.parseInt(strArrZzah[1])) : null;
                    zzbkVar.zzs(Integer.valueOf(i10));
                    zzbkVar.zzr(numValueOf);
                    break;
                } catch (NumberFormatException unused) {
                    return;
                }
                break;
            case "TYE":
            case "TYER":
                try {
                    zzbkVar.zzl(Integer.valueOf(Integer.parseInt((String) this.zzc.get(0))));
                    break;
                } catch (NumberFormatException unused2) {
                    return;
                }
                break;
            case "TDA":
            case "TDAT":
                try {
                    String str = (String) this.zzc.get(0);
                    int i11 = Integer.parseInt(str.substring(2, 4));
                    int i12 = Integer.parseInt(str.substring(0, 2));
                    zzbkVar.zzk(Integer.valueOf(i11));
                    zzbkVar.zzj(Integer.valueOf(i12));
                    break;
                } catch (NumberFormatException | StringIndexOutOfBoundsException unused3) {
                    return;
                }
                break;
            case "TDRC":
                List listZzb = zzb((String) this.zzc.get(0));
                int size = listZzb.size();
                if (size != 1) {
                    if (size != 2) {
                        if (size == 3) {
                            zzbkVar.zzj((Integer) listZzb.get(2));
                        }
                    }
                    zzbkVar.zzk((Integer) listZzb.get(1));
                }
                zzbkVar.zzl((Integer) listZzb.get(0));
                break;
            case "TDRL":
                List listZzb2 = zzb((String) this.zzc.get(0));
                int size2 = listZzb2.size();
                if (size2 != 1) {
                    if (size2 != 2) {
                        if (size2 == 3) {
                            zzbkVar.zzm((Integer) listZzb2.get(2));
                        }
                    }
                    zzbkVar.zzn((Integer) listZzb2.get(1));
                }
                zzbkVar.zzo((Integer) listZzb2.get(0));
                break;
            case "TCM":
            case "TCOM":
                zzbkVar.zzf((CharSequence) this.zzc.get(0));
                break;
            case "TP3":
            case "TPE3":
                zzbkVar.zzg((CharSequence) this.zzc.get(0));
                break;
            case "TXT":
            case "TEXT":
                zzbkVar.zzt((CharSequence) this.zzc.get(0));
                break;
        }
    }
}
