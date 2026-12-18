package com.google.android.gms.internal.ads;

import a.m;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import ya.i0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbvy extends nb.a {
    public static final Parcelable.Creator<zzbvy> CREATOR = new zzbvz();
    public final String zza;
    public final String zzb;
    public final boolean zzc;
    public final boolean zzd;
    public final List zze;
    public final boolean zzf;
    public final boolean zzg;
    public final List zzh;

    public zzbvy(String str, String str2, boolean z10, boolean z11, List list, boolean z12, boolean z13, List list2) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = z10;
        this.zzd = z11;
        this.zze = list;
        this.zzf = z12;
        this.zzg = z13;
        this.zzh = list2 == null ? new ArrayList() : list2;
    }

    public static zzbvy zza(JSONObject jSONObject) {
        return new zzbvy(jSONObject.optString("click_string", ""), jSONObject.optString("report_url", ""), jSONObject.optBoolean("rendered_ad_enabled", false), jSONObject.optBoolean("non_malicious_reporting_enabled", false), i0.b(jSONObject.optJSONArray("allowed_headers"), null), jSONObject.optBoolean("protection_enabled", false), jSONObject.optBoolean("malicious_reporting_enabled", false), i0.b(jSONObject.optJSONArray("webview_permissions"), null));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.L0(parcel, 2, this.zza);
        m.L0(parcel, 3, this.zzb);
        m.E0(parcel, 4, this.zzc);
        m.E0(parcel, 5, this.zzd);
        m.N0(parcel, 6, this.zze);
        m.E0(parcel, 7, this.zzf);
        m.E0(parcel, 8, this.zzg);
        m.N0(parcel, 9, this.zzh);
        m.T0(parcel, iQ0);
    }
}
