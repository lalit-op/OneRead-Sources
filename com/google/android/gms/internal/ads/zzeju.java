package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import wa.e4;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeju implements zzepm {
    public final e4 zza;
    public final String zzb;
    public final boolean zzc;
    public final String zzd;
    public final float zze;
    public final int zzf;
    public final int zzg;
    public final String zzh;
    public final boolean zzi;

    public zzeju(e4 e4Var, String str, boolean z10, String str2, float f10, int i10, int i11, String str3, boolean z11) {
        if (e4Var == null) {
            throw new NullPointerException("the adSize must not be null");
        }
        this.zza = e4Var;
        this.zzb = str;
        this.zzc = z10;
        this.zzd = str2;
        this.zze = f10;
        this.zzf = i10;
        this.zzg = i11;
        this.zzh = str3;
        this.zzi = z11;
    }

    @Override // com.google.android.gms.internal.ads.zzepm
    public final /* bridge */ /* synthetic */ void zzh(Object obj) {
        Bundle bundle = (Bundle) obj;
        zzezi.zzf(bundle, "smart_w", "full", this.zza.f17662e == -1);
        zzezi.zzf(bundle, "smart_h", "auto", this.zza.f17660b == -2);
        zzezi.zzg(bundle, "ene", true, this.zza.f17667j);
        zzezi.zzf(bundle, "rafmt", "102", this.zza.f17670m);
        zzezi.zzf(bundle, "rafmt", "103", this.zza.f17671n);
        zzezi.zzf(bundle, "rafmt", "105", this.zza.f17672o);
        zzezi.zzg(bundle, "inline_adaptive_slot", true, this.zzi);
        zzezi.zzg(bundle, "interscroller_slot", true, this.zza.f17672o);
        zzezi.zzc(bundle, "format", this.zzb);
        zzezi.zzf(bundle, "fluid", "height", this.zzc);
        String str = this.zzd;
        zzezi.zzf(bundle, "sz", str, !TextUtils.isEmpty(str));
        bundle.putFloat("u_sd", this.zze);
        bundle.putInt("sw", this.zzf);
        bundle.putInt("sh", this.zzg);
        String str2 = this.zzh;
        zzezi.zzf(bundle, "sc", str2, !TextUtils.isEmpty(str2));
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        e4[] e4VarArr = this.zza.f17664g;
        if (e4VarArr == null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("height", this.zza.f17660b);
            bundle2.putInt("width", this.zza.f17662e);
            bundle2.putBoolean("is_fluid_height", this.zza.f17666i);
            arrayList.add(bundle2);
        } else {
            for (e4 e4Var : e4VarArr) {
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("is_fluid_height", e4Var.f17666i);
                bundle3.putInt("height", e4Var.f17660b);
                bundle3.putInt("width", e4Var.f17662e);
                arrayList.add(bundle3);
            }
        }
        bundle.putParcelableArrayList("valid_ad_sizes", arrayList);
    }
}
