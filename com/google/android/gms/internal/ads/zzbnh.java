package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import wa.e4;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbnh extends zzasw implements zzbni {
    public zzbnh() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        IInterface iInterfaceZzn;
        Parcelable parcelableZze;
        zzbnl zzbnjVar = null;
        switch (i10) {
            case 1:
                sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                e4 e4Var = (e4) zzasx.zza(parcel, e4.CREATOR);
                z3 z3Var = (z3) zzasx.zza(parcel, z3.CREATOR);
                String string = parcel.readString();
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbnjVar = iInterfaceQueryLocalInterface instanceof zzbnl ? (zzbnl) iInterfaceQueryLocalInterface : new zzbnj(strongBinder);
                }
                zzbnl zzbnlVar = zzbnjVar;
                zzasx.zzc(parcel);
                zzu(aVarR, e4Var, z3Var, string, zzbnlVar);
                parcel2.writeNoException();
                return true;
            case 2:
                iInterfaceZzn = zzn();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzn);
                return true;
            case 3:
                sb.a aVarR2 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                z3 z3Var2 = (z3) zzasx.zza(parcel, z3.CREATOR);
                String string2 = parcel.readString();
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbnjVar = iInterfaceQueryLocalInterface2 instanceof zzbnl ? (zzbnl) iInterfaceQueryLocalInterface2 : new zzbnj(strongBinder2);
                }
                zzasx.zzc(parcel);
                zzx(aVarR2, z3Var2, string2, zzbnjVar);
                parcel2.writeNoException();
                return true;
            case 4:
                zzI();
                parcel2.writeNoException();
                return true;
            case 5:
                zzo();
                parcel2.writeNoException();
                return true;
            case 6:
                sb.a aVarR3 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                e4 e4Var2 = (e4) zzasx.zza(parcel, e4.CREATOR);
                z3 z3Var3 = (z3) zzasx.zza(parcel, z3.CREATOR);
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbnjVar = iInterfaceQueryLocalInterface3 instanceof zzbnl ? (zzbnl) iInterfaceQueryLocalInterface3 : new zzbnj(strongBinder3);
                }
                zzbnl zzbnlVar2 = zzbnjVar;
                zzasx.zzc(parcel);
                zzv(aVarR3, e4Var2, z3Var3, string3, string4, zzbnlVar2);
                parcel2.writeNoException();
                return true;
            case 7:
                sb.a aVarR4 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                z3 z3Var4 = (z3) zzasx.zza(parcel, z3.CREATOR);
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbnjVar = iInterfaceQueryLocalInterface4 instanceof zzbnl ? (zzbnl) iInterfaceQueryLocalInterface4 : new zzbnj(strongBinder4);
                }
                zzbnl zzbnlVar3 = zzbnjVar;
                zzasx.zzc(parcel);
                zzy(aVarR4, z3Var4, string5, string6, zzbnlVar3);
                parcel2.writeNoException();
                return true;
            case 8:
                zzE();
                parcel2.writeNoException();
                return true;
            case 9:
                zzF();
                parcel2.writeNoException();
                return true;
            case 10:
                sb.a aVarR5 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                z3 z3Var5 = (z3) zzasx.zza(parcel, z3.CREATOR);
                String string7 = parcel.readString();
                zzbuo zzbuoVarZzb = zzbun.zzb(parcel.readStrongBinder());
                String string8 = parcel.readString();
                zzasx.zzc(parcel);
                zzp(aVarR5, z3Var5, string7, zzbuoVarZzb, string8);
                parcel2.writeNoException();
                return true;
            case 11:
                z3 z3Var6 = (z3) zzasx.zza(parcel, z3.CREATOR);
                String string9 = parcel.readString();
                zzasx.zzc(parcel);
                zzs(z3Var6, string9);
                parcel2.writeNoException();
                return true;
            case 12:
                zzL();
                parcel2.writeNoException();
                return true;
            case 13:
                boolean zZzN = zzN();
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzN);
                return true;
            case 14:
                sb.a aVarR6 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                z3 z3Var7 = (z3) zzasx.zza(parcel, z3.CREATOR);
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbnjVar = iInterfaceQueryLocalInterface5 instanceof zzbnl ? (zzbnl) iInterfaceQueryLocalInterface5 : new zzbnj(strongBinder5);
                }
                zzbnl zzbnlVar4 = zzbnjVar;
                zzbdl zzbdlVar = (zzbdl) zzasx.zza(parcel, zzbdl.CREATOR);
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                zzasx.zzc(parcel);
                zzz(aVarR6, z3Var7, string10, string11, zzbnlVar4, zzbdlVar, arrayListCreateStringArrayList);
                parcel2.writeNoException();
                return true;
            case 15:
            case 16:
                parcel2.writeNoException();
                zzasx.zzg(parcel2, null);
                return true;
            case 17:
                parcelableZze = zze();
                parcel2.writeNoException();
                zzasx.zzf(parcel2, parcelableZze);
                return true;
            case 18:
                parcelableZze = zzf();
                parcel2.writeNoException();
                zzasx.zzf(parcel2, parcelableZze);
                return true;
            case 19:
                parcelableZze = zzg();
                parcel2.writeNoException();
                zzasx.zzf(parcel2, parcelableZze);
                return true;
            case 20:
                z3 z3Var8 = (z3) zzasx.zza(parcel, z3.CREATOR);
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                zzasx.zzc(parcel);
                zzB(z3Var8, string12, string13);
                parcel2.writeNoException();
                return true;
            case 21:
                sb.a aVarR7 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzD(aVarR7);
                parcel2.writeNoException();
                return true;
            case 22:
                parcel2.writeNoException();
                zzasx.zzd(parcel2, false);
                return true;
            case 23:
                sb.a aVarR8 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzbuo zzbuoVarZzb2 = zzbun.zzb(parcel.readStrongBinder());
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                zzasx.zzc(parcel);
                zzr(aVarR8, zzbuoVarZzb2, arrayListCreateStringArrayList2);
                parcel2.writeNoException();
                return true;
            case 24:
                iInterfaceZzn = zzi();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzn);
                return true;
            case 25:
                boolean zZzh = zzasx.zzh(parcel);
                zzasx.zzc(parcel);
                zzG(zZzh);
                parcel2.writeNoException();
                return true;
            case 26:
                iInterfaceZzn = zzh();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzn);
                return true;
            case 27:
                iInterfaceZzn = zzk();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzn);
                return true;
            case 28:
                sb.a aVarR9 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                z3 z3Var9 = (z3) zzasx.zza(parcel, z3.CREATOR);
                String string14 = parcel.readString();
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbnjVar = iInterfaceQueryLocalInterface6 instanceof zzbnl ? (zzbnl) iInterfaceQueryLocalInterface6 : new zzbnj(strongBinder6);
                }
                zzasx.zzc(parcel);
                zzA(aVarR9, z3Var9, string14, zzbnjVar);
                parcel2.writeNoException();
                return true;
            case 29:
            default:
                return false;
            case 30:
                sb.a aVarR10 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzK(aVarR10);
                parcel2.writeNoException();
                return true;
            case 31:
                sb.a aVarR11 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzbjp zzbjpVarZzb = zzbjo.zzb(parcel.readStrongBinder());
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(zzbjv.CREATOR);
                zzasx.zzc(parcel);
                zzq(aVarR11, zzbjpVarZzb, arrayListCreateTypedArrayList);
                parcel2.writeNoException();
                return true;
            case 32:
                sb.a aVarR12 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                z3 z3Var10 = (z3) zzasx.zza(parcel, z3.CREATOR);
                String string15 = parcel.readString();
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbnjVar = iInterfaceQueryLocalInterface7 instanceof zzbnl ? (zzbnl) iInterfaceQueryLocalInterface7 : new zzbnj(strongBinder7);
                }
                zzasx.zzc(parcel);
                zzC(aVarR12, z3Var10, string15, zzbnjVar);
                parcel2.writeNoException();
                return true;
            case 33:
                parcelableZze = zzl();
                parcel2.writeNoException();
                zzasx.zzf(parcel2, parcelableZze);
                return true;
            case 34:
                parcelableZze = zzm();
                parcel2.writeNoException();
                zzasx.zzf(parcel2, parcelableZze);
                return true;
            case 35:
                sb.a aVarR13 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                e4 e4Var3 = (e4) zzasx.zza(parcel, e4.CREATOR);
                z3 z3Var11 = (z3) zzasx.zza(parcel, z3.CREATOR);
                String string16 = parcel.readString();
                String string17 = parcel.readString();
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbnjVar = iInterfaceQueryLocalInterface8 instanceof zzbnl ? (zzbnl) iInterfaceQueryLocalInterface8 : new zzbnj(strongBinder8);
                }
                zzbnl zzbnlVar5 = zzbnjVar;
                zzasx.zzc(parcel);
                zzw(aVarR13, e4Var3, z3Var11, string16, string17, zzbnlVar5);
                parcel2.writeNoException();
                return true;
            case 36:
                iInterfaceZzn = zzj();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzn);
                return true;
            case 37:
                sb.a aVarR14 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzJ(aVarR14);
                parcel2.writeNoException();
                return true;
            case 38:
                sb.a aVarR15 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                z3 z3Var12 = (z3) zzasx.zza(parcel, z3.CREATOR);
                String string18 = parcel.readString();
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbnjVar = iInterfaceQueryLocalInterface9 instanceof zzbnl ? (zzbnl) iInterfaceQueryLocalInterface9 : new zzbnj(strongBinder9);
                }
                zzasx.zzc(parcel);
                zzt(aVarR15, z3Var12, string18, zzbnjVar);
                parcel2.writeNoException();
                return true;
            case 39:
                sb.a aVarR16 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzH(aVarR16);
                parcel2.writeNoException();
                return true;
        }
    }
}
