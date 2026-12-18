package wa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasw;
import com.google.android.gms.internal.ads.zzasx;
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzbjs;
import com.google.android.gms.internal.ads.zzbne;
import com.google.android.gms.internal.ads.zzbnf;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class g1 extends zzasw implements h1 {
    public g1() {
        super("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        s1 p1Var;
        switch (i10) {
            case 1:
                zzk();
                break;
            case 2:
                float f10 = parcel.readFloat();
                zzasx.zzc(parcel);
                zzq(f10);
                break;
            case 3:
                String string = parcel.readString();
                zzasx.zzc(parcel);
                zzr(string);
                break;
            case 4:
                boolean zZzh = zzasx.zzh(parcel);
                zzasx.zzc(parcel);
                zzp(zZzh);
                break;
            case 5:
                sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                String string2 = parcel.readString();
                zzasx.zzc(parcel);
                zzn(aVarR, string2);
                break;
            case 6:
                String string3 = parcel.readString();
                sb.a aVarR2 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzl(string3, aVarR2);
                break;
            case 7:
                float fZze = zze();
                parcel2.writeNoException();
                parcel2.writeFloat(fZze);
                return true;
            case 8:
                boolean zZzv = zzv();
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzv);
                return true;
            case 9:
                String strZzf = zzf();
                parcel2.writeNoException();
                parcel2.writeString(strZzf);
                return true;
            case 10:
                String string4 = parcel.readString();
                zzasx.zzc(parcel);
                zzh(string4);
                break;
            case 11:
                zzbnf zzbnfVarZzf = zzbne.zzf(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzo(zzbnfVarZzf);
                break;
            case 12:
                zzbjs zzbjsVarZzc = zzbjr.zzc(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzs(zzbjsVarZzc);
                break;
            case 13:
                List listZzg = zzg();
                parcel2.writeNoException();
                parcel2.writeTypedList(listZzg);
                return true;
            case 14:
                o3 o3Var = (o3) zzasx.zza(parcel, o3.CREATOR);
                zzasx.zzc(parcel);
                zzu(o3Var);
                break;
            case 15:
                zzi();
                break;
            case 16:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    p1Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener");
                    p1Var = iInterfaceQueryLocalInterface instanceof s1 ? (s1) iInterfaceQueryLocalInterface : new p1(strongBinder);
                }
                zzasx.zzc(parcel);
                zzm(p1Var);
                break;
            case 17:
                boolean zZzh2 = zzasx.zzh(parcel);
                zzasx.zzc(parcel);
                zzj(zZzh2);
                break;
            case 18:
                String string5 = parcel.readString();
                zzasx.zzc(parcel);
                zzt(string5);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
