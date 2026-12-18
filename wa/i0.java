package wa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasw;
import com.google.android.gms.internal.ads.zzasx;
import com.google.android.gms.internal.ads.zzbdl;
import com.google.android.gms.internal.ads.zzbeu;
import com.google.android.gms.internal.ads.zzbev;
import com.google.android.gms.internal.ads.zzbex;
import com.google.android.gms.internal.ads.zzbey;
import com.google.android.gms.internal.ads.zzbfa;
import com.google.android.gms.internal.ads.zzbfb;
import com.google.android.gms.internal.ads.zzbfd;
import com.google.android.gms.internal.ads.zzbfe;
import com.google.android.gms.internal.ads.zzbfh;
import com.google.android.gms.internal.ads.zzbfi;
import com.google.android.gms.internal.ads.zzbfk;
import com.google.android.gms.internal.ads.zzbfl;
import com.google.android.gms.internal.ads.zzbjx;
import com.google.android.gms.internal.ads.zzbkf;
import com.google.android.gms.internal.ads.zzbkg;

/* JADX INFO: loaded from: classes.dex */
public abstract class i0 extends zzasw implements j0 {
    public i0() {
        super("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        a0 yVar = null;
        y0 y0Var = null;
        switch (i10) {
            case 1:
                g0 g0VarZze = zze();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, g0VarZze);
                return true;
            case 2:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    yVar = iInterfaceQueryLocalInterface instanceof a0 ? (a0) iInterfaceQueryLocalInterface : new y(strongBinder);
                }
                zzasx.zzc(parcel);
                zzl(yVar);
                break;
            case 3:
                zzbev zzbevVarZzb = zzbeu.zzb(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzf(zzbevVarZzb);
                break;
            case 4:
                zzbey zzbeyVarZzb = zzbex.zzb(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzg(zzbeyVarZzb);
                break;
            case 5:
                String string = parcel.readString();
                zzbfe zzbfeVarZzb = zzbfd.zzb(parcel.readStrongBinder());
                zzbfb zzbfbVarZzb = zzbfa.zzb(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzh(string, zzbfeVarZzb, zzbfbVarZzb);
                break;
            case 6:
                zzbdl zzbdlVar = (zzbdl) zzasx.zza(parcel, zzbdl.CREATOR);
                zzasx.zzc(parcel);
                zzo(zzbdlVar);
                break;
            case 7:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    y0Var = iInterfaceQueryLocalInterface2 instanceof y0 ? (y0) iInterfaceQueryLocalInterface2 : new y0(strongBinder2);
                }
                zzasx.zzc(parcel);
                zzq(y0Var);
                break;
            case 8:
                zzbfi zzbfiVarZzb = zzbfh.zzb(parcel.readStrongBinder());
                e4 e4Var = (e4) zzasx.zza(parcel, e4.CREATOR);
                zzasx.zzc(parcel);
                zzj(zzbfiVarZzb, e4Var);
                break;
            case 9:
                ra.g gVar = (ra.g) zzasx.zza(parcel, ra.g.CREATOR);
                zzasx.zzc(parcel);
                zzp(gVar);
                break;
            case 10:
                zzbfl zzbflVarZzb = zzbfk.zzb(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzk(zzbflVarZzb);
                break;
            case 11:
            case 12:
            default:
                return false;
            case 13:
                zzbjx zzbjxVar = (zzbjx) zzasx.zza(parcel, zzbjx.CREATOR);
                zzasx.zzc(parcel);
                zzn(zzbjxVar);
                break;
            case 14:
                zzbkg zzbkgVarZzb = zzbkf.zzb(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzi(zzbkgVarZzb);
                break;
            case 15:
                ra.a aVar = (ra.a) zzasx.zza(parcel, ra.a.CREATOR);
                zzasx.zzc(parcel);
                zzm(aVar);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
