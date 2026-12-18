package com.google.android.gms.internal.ads;

import a.m;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.k;
import java.util.Arrays;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbup extends nb.a {
    public static final Parcelable.Creator<zzbup> CREATOR = new zzbuq();
    public final String zza;
    public final int zzb;

    public zzbup(String str, int i10) {
        this.zza = str;
        this.zzb = i10;
    }

    public static zzbup zza(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        return new zzbup(jSONArray.getJSONObject(0).optString("rb_type"), jSONArray.getJSONObject(0).optInt("rb_amount"));
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof zzbup)) {
            zzbup zzbupVar = (zzbup) obj;
            if (k.a(this.zza, zzbupVar.zza) && k.a(Integer.valueOf(this.zzb), Integer.valueOf(zzbupVar.zzb))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, Integer.valueOf(this.zzb)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.L0(parcel, 2, this.zza);
        m.I0(parcel, 3, this.zzb);
        m.T0(parcel, iQ0);
    }
}
