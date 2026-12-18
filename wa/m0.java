package wa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.ads.zzasw;
import com.google.android.gms.internal.ads.zzasx;
import com.google.android.gms.internal.ads.zzava;
import com.google.android.gms.internal.ads.zzavb;
import com.google.android.gms.internal.ads.zzbbo;
import com.google.android.gms.internal.ads.zzbbp;
import com.google.android.gms.internal.ads.zzbrk;
import com.google.android.gms.internal.ads.zzbrl;
import com.google.android.gms.internal.ads.zzbrn;
import com.google.android.gms.internal.ads.zzbro;
import com.google.android.gms.internal.ads.zzbui;
import com.google.android.gms.internal.ads.zzbuj;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 extends zzasw implements n0 {
    public m0() {
        super("com.google.android.gms.ads.internal.client.IAdManager");
    }

    public static n0 zzac(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
        return iInterfaceQueryLocalInterface instanceof n0 ? (n0) iInterfaceQueryLocalInterface : new l0(iBinder);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        IInterface iInterfaceZzn;
        boolean zZzZ;
        Parcelable parcelableZzg;
        String strZzs;
        a0 yVar = null;
        b1 z0Var = null;
        d0 b0Var = null;
        x1 v1Var = null;
        q0 p0Var = null;
        y0 y0Var = null;
        x wVar = null;
        u0 r0Var = null;
        switch (i10) {
            case 1:
                iInterfaceZzn = zzn();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzn);
                return true;
            case 2:
                zzx();
                parcel2.writeNoException();
                return true;
            case 3:
                zZzZ = zzZ();
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzZ);
                return true;
            case 4:
                z3 z3Var = (z3) zzasx.zza(parcel, z3.CREATOR);
                zzasx.zzc(parcel);
                zZzZ = zzaa(z3Var);
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzZ);
                return true;
            case 5:
                zzz();
                parcel2.writeNoException();
                return true;
            case 6:
                zzB();
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    yVar = iInterfaceQueryLocalInterface instanceof a0 ? (a0) iInterfaceQueryLocalInterface : new y(strongBinder);
                }
                zzasx.zzc(parcel);
                zzD(yVar);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
                    r0Var = iInterfaceQueryLocalInterface2 instanceof u0 ? (u0) iInterfaceQueryLocalInterface2 : new r0(strongBinder2);
                }
                zzasx.zzc(parcel);
                zzG(r0Var);
                parcel2.writeNoException();
                return true;
            case 9:
                zzX();
                parcel2.writeNoException();
                return true;
            case 10:
                parcel2.writeNoException();
                return true;
            case 11:
                zzA();
                parcel2.writeNoException();
                return true;
            case 12:
                parcelableZzg = zzg();
                parcel2.writeNoException();
                zzasx.zzf(parcel2, parcelableZzg);
                return true;
            case 13:
                e4 e4Var = (e4) zzasx.zza(parcel, e4.CREATOR);
                zzasx.zzc(parcel);
                zzF(e4Var);
                parcel2.writeNoException();
                return true;
            case 14:
                zzbrl zzbrlVarZzb = zzbrk.zzb(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzM(zzbrlVarZzb);
                parcel2.writeNoException();
                return true;
            case 15:
                zzbro zzbroVarZzb = zzbrn.zzb(parcel.readStrongBinder());
                String string = parcel.readString();
                zzasx.zzc(parcel);
                zzQ(zzbroVarZzb, string);
                parcel2.writeNoException();
                return true;
            case 16:
            case 17:
            case 27:
            case 28:
            default:
                return false;
            case 18:
                strZzs = zzs();
                parcel2.writeNoException();
                parcel2.writeString(strZzs);
                return true;
            case 19:
                zzbbp zzbbpVarZzb = zzbbo.zzb(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzO(zzbbpVarZzb);
                parcel2.writeNoException();
                return true;
            case 20:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdClickListener");
                    wVar = iInterfaceQueryLocalInterface3 instanceof x ? (x) iInterfaceQueryLocalInterface3 : new w(strongBinder3);
                }
                zzasx.zzc(parcel);
                zzC(wVar);
                parcel2.writeNoException();
                return true;
            case 21:
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    y0Var = iInterfaceQueryLocalInterface4 instanceof y0 ? (y0) iInterfaceQueryLocalInterface4 : new y0(strongBinder4);
                }
                zzasx.zzc(parcel);
                zzab(y0Var);
                parcel2.writeNoException();
                return true;
            case 22:
                boolean zZzh = zzasx.zzh(parcel);
                zzasx.zzc(parcel);
                zzN(zZzh);
                parcel2.writeNoException();
                return true;
            case 23:
                zZzZ = zzY();
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzZ);
                return true;
            case 24:
                zzbuj zzbujVarZzb = zzbui.zzb(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzS(zzbujVarZzb);
                parcel2.writeNoException();
                return true;
            case 25:
                String string2 = parcel.readString();
                zzasx.zzc(parcel);
                zzT(string2);
                parcel2.writeNoException();
                return true;
            case 26:
                iInterfaceZzn = zzl();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzn);
                return true;
            case 29:
                t3 t3Var = (t3) zzasx.zza(parcel, t3.CREATOR);
                zzasx.zzc(parcel);
                zzU(t3Var);
                parcel2.writeNoException();
                return true;
            case 30:
                l2 l2Var = (l2) zzasx.zza(parcel, l2.CREATOR);
                zzasx.zzc(parcel);
                zzK(l2Var);
                parcel2.writeNoException();
                return true;
            case 31:
                strZzs = zzr();
                parcel2.writeNoException();
                parcel2.writeString(strZzs);
                return true;
            case 32:
                iInterfaceZzn = zzj();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzn);
                return true;
            case 33:
                iInterfaceZzn = zzi();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzn);
                return true;
            case 34:
                boolean zZzh2 = zzasx.zzh(parcel);
                zzasx.zzc(parcel);
                zzL(zZzh2);
                parcel2.writeNoException();
                return true;
            case 35:
                strZzs = zzt();
                parcel2.writeNoException();
                parcel2.writeString(strZzs);
                return true;
            case 36:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                    p0Var = iInterfaceQueryLocalInterface5 instanceof q0 ? (q0) iInterfaceQueryLocalInterface5 : new p0(strongBinder5);
                }
                zzasx.zzc(parcel);
                zzE(p0Var);
                parcel2.writeNoException();
                return true;
            case 37:
                parcelableZzg = zzd();
                parcel2.writeNoException();
                zzasx.zzf(parcel2, parcelableZzg);
                return true;
            case 38:
                String string3 = parcel.readString();
                zzasx.zzc(parcel);
                zzR(string3);
                parcel2.writeNoException();
                return true;
            case 39:
                k4 k4Var = (k4) zzasx.zza(parcel, k4.CREATOR);
                zzasx.zzc(parcel);
                zzI(k4Var);
                parcel2.writeNoException();
                return true;
            case 40:
                zzavb zzavbVarZze = zzava.zze(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzH(zzavbVarZze);
                parcel2.writeNoException();
                return true;
            case 41:
                iInterfaceZzn = zzk();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzn);
                return true;
            case 42:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
                    v1Var = iInterfaceQueryLocalInterface6 instanceof x1 ? (x1) iInterfaceQueryLocalInterface6 : new v1(strongBinder6);
                }
                zzasx.zzc(parcel);
                zzP(v1Var);
                parcel2.writeNoException();
                return true;
            case 43:
                z3 z3Var2 = (z3) zzasx.zza(parcel, z3.CREATOR);
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoadCallback");
                    b0Var = iInterfaceQueryLocalInterface7 instanceof d0 ? (d0) iInterfaceQueryLocalInterface7 : new b0(strongBinder7);
                }
                zzasx.zzc(parcel);
                zzy(z3Var2, b0Var);
                parcel2.writeNoException();
                return true;
            case 44:
                sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzW(aVarR);
                parcel2.writeNoException();
                return true;
            case 45:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
                    z0Var = iInterfaceQueryLocalInterface8 instanceof b1 ? (b1) iInterfaceQueryLocalInterface8 : new z0(strongBinder8);
                }
                zzasx.zzc(parcel);
                zzJ(z0Var);
                parcel2.writeNoException();
                return true;
        }
    }
}
