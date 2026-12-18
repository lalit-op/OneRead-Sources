package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import wa.e4;
import wa.h2;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbpb extends zzasw implements zzbpc {
    public zzbpb() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    public static zzbpc zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
        return iInterfaceQueryLocalInterface instanceof zzbpc ? (zzbpc) iInterfaceQueryLocalInterface : new zzbpa(iBinder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.google.android.gms.internal.ads.zzbpf] */
    /* JADX WARN: Type inference failed for: r11v4, types: [com.google.android.gms.internal.ads.zzboz] */
    /* JADX WARN: Type inference failed for: r11v5, types: [com.google.android.gms.internal.ads.zzbow] */
    /* JADX WARN: Type inference failed for: r11v6, types: [com.google.android.gms.internal.ads.zzboz] */
    /* JADX WARN: Type inference failed for: r11v8, types: [com.google.android.gms.internal.ads.zzbow] */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.google.android.gms.internal.ads.zzbpb, com.google.android.gms.internal.ads.zzbpc] */
    /* JADX WARN: Type inference failed for: r5v16, types: [com.google.android.gms.internal.ads.zzboq] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.google.android.gms.internal.ads.zzboq] */
    /* JADX WARN: Type inference failed for: r7v14, types: [com.google.android.gms.internal.ads.zzbon] */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.google.android.gms.internal.ads.zzbot] */
    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        zzbpq zzbpqVarZzf;
        boolean zZzs;
        IInterface zzbpdVar = null;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    zzbpqVarZzf = zzg();
                } else if (i10 != 5) {
                    if (i10 == 10) {
                        sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                    } else if (i10 != 11) {
                        switch (i10) {
                            case 13:
                                String string = parcel.readString();
                                String string2 = parcel.readString();
                                z3 z3Var = (z3) zzasx.zza(parcel, z3.CREATOR);
                                sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                                IBinder strongBinder = parcel.readStrongBinder();
                                if (strongBinder != null) {
                                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                                    zzbpdVar = iInterfaceQueryLocalInterface instanceof zzboq ? (zzboq) iInterfaceQueryLocalInterface : new zzboo(strongBinder);
                                }
                                ?? r10 = zzbpdVar;
                                zzbnl zzbnlVarZzb = zzbnk.zzb(parcel.readStrongBinder());
                                e4 e4Var = (e4) zzasx.zza(parcel, e4.CREATOR);
                                zzasx.zzc(parcel);
                                zzj(string, string2, z3Var, aVarR, r10, zzbnlVarZzb, e4Var);
                                break;
                            case 14:
                                String string3 = parcel.readString();
                                String string4 = parcel.readString();
                                z3 z3Var2 = (z3) zzasx.zza(parcel, z3.CREATOR);
                                sb.a aVarR2 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                                IBinder strongBinder2 = parcel.readStrongBinder();
                                if (strongBinder2 != null) {
                                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
                                    zzbpdVar = iInterfaceQueryLocalInterface2 instanceof zzbot ? (zzbot) iInterfaceQueryLocalInterface2 : new zzbor(strongBinder2);
                                }
                                ?? r11 = zzbpdVar;
                                zzbnl zzbnlVarZzb2 = zzbnk.zzb(parcel.readStrongBinder());
                                zzasx.zzc(parcel);
                                zzl(string3, string4, z3Var2, aVarR2, r11, zzbnlVarZzb2);
                                break;
                            case 15:
                                sb.a aVarR3 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                                zzasx.zzc(parcel);
                                zZzs = zzs(aVarR3);
                                parcel2.writeNoException();
                                zzasx.zzd(parcel2, zZzs);
                                break;
                            case 16:
                                String string5 = parcel.readString();
                                String string6 = parcel.readString();
                                z3 z3Var3 = (z3) zzasx.zza(parcel, z3.CREATOR);
                                sb.a aVarR4 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                                IBinder strongBinder3 = parcel.readStrongBinder();
                                if (strongBinder3 != null) {
                                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                                    zzbpdVar = iInterfaceQueryLocalInterface3 instanceof zzboz ? (zzboz) iInterfaceQueryLocalInterface3 : new zzbox(strongBinder3);
                                }
                                ?? r12 = zzbpdVar;
                                zzbnl zzbnlVarZzb3 = zzbnk.zzb(parcel.readStrongBinder());
                                zzasx.zzc(parcel);
                                zzp(string5, string6, z3Var3, aVarR4, r12, zzbnlVarZzb3);
                                break;
                            case 17:
                                sb.a aVarR5 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                                zzasx.zzc(parcel);
                                zZzs = zzt(aVarR5);
                                parcel2.writeNoException();
                                zzasx.zzd(parcel2, zZzs);
                                break;
                            case 18:
                                String string7 = parcel.readString();
                                String string8 = parcel.readString();
                                z3 z3Var4 = (z3) zzasx.zza(parcel, z3.CREATOR);
                                sb.a aVarR6 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                                IBinder strongBinder4 = parcel.readStrongBinder();
                                if (strongBinder4 != null) {
                                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                                    zzbpdVar = iInterfaceQueryLocalInterface4 instanceof zzbow ? (zzbow) iInterfaceQueryLocalInterface4 : new zzbou(strongBinder4);
                                }
                                ?? r13 = zzbpdVar;
                                zzbnl zzbnlVarZzb4 = zzbnk.zzb(parcel.readStrongBinder());
                                zzasx.zzc(parcel);
                                zzm(string7, string8, z3Var4, aVarR6, r13, zzbnlVarZzb4);
                                break;
                            case 19:
                                String string9 = parcel.readString();
                                zzasx.zzc(parcel);
                                zzq(string9);
                                break;
                            case 20:
                                String string10 = parcel.readString();
                                String string11 = parcel.readString();
                                z3 z3Var5 = (z3) zzasx.zza(parcel, z3.CREATOR);
                                sb.a aVarR7 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                                IBinder strongBinder5 = parcel.readStrongBinder();
                                if (strongBinder5 != null) {
                                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                                    zzbpdVar = iInterfaceQueryLocalInterface5 instanceof zzboz ? (zzboz) iInterfaceQueryLocalInterface5 : new zzbox(strongBinder5);
                                }
                                ?? r14 = zzbpdVar;
                                zzbnl zzbnlVarZzb5 = zzbnk.zzb(parcel.readStrongBinder());
                                zzasx.zzc(parcel);
                                zzo(string10, string11, z3Var5, aVarR7, r14, zzbnlVarZzb5);
                                break;
                            case 21:
                                String string12 = parcel.readString();
                                String string13 = parcel.readString();
                                z3 z3Var6 = (z3) zzasx.zza(parcel, z3.CREATOR);
                                sb.a aVarR8 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                                IBinder strongBinder6 = parcel.readStrongBinder();
                                if (strongBinder6 != null) {
                                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                                    zzbpdVar = iInterfaceQueryLocalInterface6 instanceof zzboq ? (zzboq) iInterfaceQueryLocalInterface6 : new zzboo(strongBinder6);
                                }
                                ?? r15 = zzbpdVar;
                                zzbnl zzbnlVarZzb6 = zzbnk.zzb(parcel.readStrongBinder());
                                e4 e4Var2 = (e4) zzasx.zza(parcel, e4.CREATOR);
                                zzasx.zzc(parcel);
                                zzk(string12, string13, z3Var6, aVarR8, r15, zzbnlVarZzb6, e4Var2);
                                break;
                            case 22:
                                String string14 = parcel.readString();
                                String string15 = parcel.readString();
                                z3 z3Var7 = (z3) zzasx.zza(parcel, z3.CREATOR);
                                sb.a aVarR9 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                                IBinder strongBinder7 = parcel.readStrongBinder();
                                if (strongBinder7 != null) {
                                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                                    zzbpdVar = iInterfaceQueryLocalInterface7 instanceof zzbow ? (zzbow) iInterfaceQueryLocalInterface7 : new zzbou(strongBinder7);
                                }
                                ?? r16 = zzbpdVar;
                                zzbnl zzbnlVarZzb7 = zzbnk.zzb(parcel.readStrongBinder());
                                zzbdl zzbdlVar = (zzbdl) zzasx.zza(parcel, zzbdl.CREATOR);
                                zzasx.zzc(parcel);
                                zzn(string14, string15, z3Var7, aVarR9, r16, zzbnlVarZzb7, zzbdlVar);
                                break;
                            case 23:
                                String string16 = parcel.readString();
                                String string17 = parcel.readString();
                                z3 z3Var8 = (z3) zzasx.zza(parcel, z3.CREATOR);
                                sb.a aVarR10 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                                IBinder strongBinder8 = parcel.readStrongBinder();
                                if (strongBinder8 != null) {
                                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IAppOpenCallback");
                                    zzbpdVar = iInterfaceQueryLocalInterface8 instanceof zzbon ? (zzbon) iInterfaceQueryLocalInterface8 : new zzbol(strongBinder8);
                                }
                                ?? r17 = zzbpdVar;
                                zzbnl zzbnlVarZzb8 = zzbnk.zzb(parcel.readStrongBinder());
                                zzasx.zzc(parcel);
                                zzi(string16, string17, z3Var8, aVarR10, r17, zzbnlVarZzb8);
                                break;
                            case 24:
                                sb.a aVarR11 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                                zzasx.zzc(parcel);
                                zZzs = zzr(aVarR11);
                                parcel2.writeNoException();
                                zzasx.zzd(parcel2, zZzs);
                                break;
                            default:
                                return false;
                        }
                    } else {
                        parcel.createStringArray();
                    }
                    zzasx.zzc(parcel);
                } else {
                    h2 h2VarZze = zze();
                    parcel2.writeNoException();
                    zzasx.zzg(parcel2, h2VarZze);
                }
                return true;
            }
            zzbpqVarZzf = zzf();
            parcel2.writeNoException();
            zzasx.zzf(parcel2, zzbpqVarZzf);
            return true;
        }
        sb.a aVarR12 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
        String string18 = parcel.readString();
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) zzasx.zza(parcel, creator);
        Bundle bundle2 = (Bundle) zzasx.zza(parcel, creator);
        e4 e4Var3 = (e4) zzasx.zza(parcel, e4.CREATOR);
        IBinder strongBinder9 = parcel.readStrongBinder();
        if (strongBinder9 != null) {
            IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
            zzbpdVar = iInterfaceQueryLocalInterface9 instanceof zzbpf ? (zzbpf) iInterfaceQueryLocalInterface9 : new zzbpd(strongBinder9);
        }
        ?? r18 = zzbpdVar;
        zzasx.zzc(parcel);
        zzh(aVarR12, string18, bundle, bundle2, e4Var3, r18);
        parcel2.writeNoException();
        return true;
    }
}
