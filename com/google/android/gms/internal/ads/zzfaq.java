package com.google.android.gms.internal.ads;

import a.m;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzfaq extends nb.a {
    public static final Parcelable.Creator<zzfaq> CREATOR = new zzfar();

    @Nullable
    public final Context zza;
    public final zzfan zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final String zzf;
    public final int zzg;
    private final zzfan[] zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int[] zzl;
    private final int[] zzm;

    public zzfaq(int i10, int i11, int i12, int i13, String str, int i14, int i15) {
        zzfan[] zzfanVarArrValues = zzfan.values();
        this.zzh = zzfanVarArrValues;
        int[] iArrZza = zzfao.zza();
        this.zzl = iArrZza;
        int[] iArrZza2 = zzfap.zza();
        this.zzm = iArrZza2;
        this.zza = null;
        this.zzi = i10;
        this.zzb = zzfanVarArrValues[i10];
        this.zzc = i11;
        this.zzd = i12;
        this.zze = i13;
        this.zzf = str;
        this.zzj = i14;
        this.zzg = iArrZza[i14];
        this.zzk = i15;
        int i16 = iArrZza2[i15];
    }

    private zzfaq(@Nullable Context context, zzfan zzfanVar, int i10, int i11, int i12, String str, String str2, String str3) {
        this.zzh = zzfan.values();
        this.zzl = zzfao.zza();
        this.zzm = zzfap.zza();
        this.zza = context;
        this.zzi = zzfanVar.ordinal();
        this.zzb = zzfanVar;
        this.zzc = i10;
        this.zzd = i11;
        this.zze = i12;
        this.zzf = str;
        int i13 = "oldest".equals(str2) ? 1 : (!"lru".equals(str2) && "lfu".equals(str2)) ? 3 : 2;
        this.zzg = i13;
        this.zzj = i13 - 1;
        "onAdClosed".equals(str3);
        this.zzk = 0;
    }

    @Nullable
    public static zzfaq zza(zzfan zzfanVar, Context context) {
        if (zzfanVar == zzfan.Rewarded) {
            zzbaj zzbajVar = zzbar.zzfV;
            u uVar = u.d;
            return new zzfaq(context, zzfanVar, ((Integer) uVar.f17802c.zzb(zzbajVar)).intValue(), ((Integer) uVar.f17802c.zzb(zzbar.zzgb)).intValue(), ((Integer) uVar.f17802c.zzb(zzbar.zzgd)).intValue(), (String) uVar.f17802c.zzb(zzbar.zzgf), (String) uVar.f17802c.zzb(zzbar.zzfX), (String) uVar.f17802c.zzb(zzbar.zzfZ));
        }
        if (zzfanVar == zzfan.Interstitial) {
            zzbaj zzbajVar2 = zzbar.zzfW;
            u uVar2 = u.d;
            return new zzfaq(context, zzfanVar, ((Integer) uVar2.f17802c.zzb(zzbajVar2)).intValue(), ((Integer) uVar2.f17802c.zzb(zzbar.zzgc)).intValue(), ((Integer) uVar2.f17802c.zzb(zzbar.zzge)).intValue(), (String) uVar2.f17802c.zzb(zzbar.zzgg), (String) uVar2.f17802c.zzb(zzbar.zzfY), (String) uVar2.f17802c.zzb(zzbar.zzga));
        }
        if (zzfanVar != zzfan.AppOpen) {
            return null;
        }
        zzbaj zzbajVar3 = zzbar.zzgj;
        u uVar3 = u.d;
        return new zzfaq(context, zzfanVar, ((Integer) uVar3.f17802c.zzb(zzbajVar3)).intValue(), ((Integer) uVar3.f17802c.zzb(zzbar.zzgl)).intValue(), ((Integer) uVar3.f17802c.zzb(zzbar.zzgm)).intValue(), (String) uVar3.f17802c.zzb(zzbar.zzgh), (String) uVar3.f17802c.zzb(zzbar.zzgi), (String) uVar3.f17802c.zzb(zzbar.zzgk));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.I0(parcel, 1, this.zzi);
        m.I0(parcel, 2, this.zzc);
        m.I0(parcel, 3, this.zzd);
        m.I0(parcel, 4, this.zze);
        m.L0(parcel, 5, this.zzf);
        m.I0(parcel, 6, this.zzj);
        m.I0(parcel, 7, this.zzk);
        m.T0(parcel, iQ0);
    }
}
