package wb;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.zzbm;
import com.google.android.gms.internal.measurement.zzbo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class x2 extends zzbm implements z2 {
    public x2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // wb.z2
    public final List C(String str, String str2, m7 m7Var) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzbo.zzd(parcelZza, m7Var);
        Parcel parcelZzb = zzb(16, parcelZza);
        ArrayList arrayListCreateTypedArrayList = parcelZzb.createTypedArrayList(c.CREATOR);
        parcelZzb.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // wb.z2
    public final void D(m7 m7Var) {
        Parcel parcelZza = zza();
        zzbo.zzd(parcelZza, m7Var);
        zzc(4, parcelZza);
    }

    @Override // wb.z2
    public final void E(Bundle bundle, m7 m7Var) {
        Parcel parcelZza = zza();
        zzbo.zzd(parcelZza, bundle);
        zzbo.zzd(parcelZza, m7Var);
        zzc(19, parcelZza);
    }

    @Override // wb.z2
    public final byte[] F(s sVar, String str) {
        Parcel parcelZza = zza();
        zzbo.zzd(parcelZza, sVar);
        parcelZza.writeString(str);
        Parcel parcelZzb = zzb(9, parcelZza);
        byte[] bArrCreateByteArray = parcelZzb.createByteArray();
        parcelZzb.recycle();
        return bArrCreateByteArray;
    }

    @Override // wb.z2
    public final void a(m7 m7Var) {
        Parcel parcelZza = zza();
        zzbo.zzd(parcelZza, m7Var);
        zzc(6, parcelZza);
    }

    @Override // wb.z2
    public final List b(String str, String str2, String str3, boolean z10) {
        Parcel parcelZza = zza();
        parcelZza.writeString(null);
        parcelZza.writeString(str2);
        parcelZza.writeString(str3);
        int i10 = zzbo.zza;
        parcelZza.writeInt(z10 ? 1 : 0);
        Parcel parcelZzb = zzb(15, parcelZza);
        ArrayList arrayListCreateTypedArrayList = parcelZzb.createTypedArrayList(g7.CREATOR);
        parcelZzb.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // wb.z2
    public final List f(String str, String str2, String str3) {
        Parcel parcelZza = zza();
        parcelZza.writeString(null);
        parcelZza.writeString(str2);
        parcelZza.writeString(str3);
        Parcel parcelZzb = zzb(17, parcelZza);
        ArrayList arrayListCreateTypedArrayList = parcelZzb.createTypedArrayList(c.CREATOR);
        parcelZzb.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // wb.z2
    public final void g(s sVar, m7 m7Var) {
        Parcel parcelZza = zza();
        zzbo.zzd(parcelZza, sVar);
        zzbo.zzd(parcelZza, m7Var);
        zzc(1, parcelZza);
    }

    @Override // wb.z2
    public final void h(m7 m7Var) {
        Parcel parcelZza = zza();
        zzbo.zzd(parcelZza, m7Var);
        zzc(18, parcelZza);
    }

    @Override // wb.z2
    public final List j(String str, String str2, boolean z10, m7 m7Var) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        int i10 = zzbo.zza;
        parcelZza.writeInt(z10 ? 1 : 0);
        zzbo.zzd(parcelZza, m7Var);
        Parcel parcelZzb = zzb(14, parcelZza);
        ArrayList arrayListCreateTypedArrayList = parcelZzb.createTypedArrayList(g7.CREATOR);
        parcelZzb.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // wb.z2
    public final String k(m7 m7Var) {
        Parcel parcelZza = zza();
        zzbo.zzd(parcelZza, m7Var);
        Parcel parcelZzb = zzb(11, parcelZza);
        String string = parcelZzb.readString();
        parcelZzb.recycle();
        return string;
    }

    @Override // wb.z2
    public final void l(g7 g7Var, m7 m7Var) {
        Parcel parcelZza = zza();
        zzbo.zzd(parcelZza, g7Var);
        zzbo.zzd(parcelZza, m7Var);
        zzc(2, parcelZza);
    }

    @Override // wb.z2
    public final void p(long j10, String str, String str2, String str3) {
        Parcel parcelZza = zza();
        parcelZza.writeLong(j10);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        parcelZza.writeString(str3);
        zzc(10, parcelZza);
    }

    @Override // wb.z2
    public final void q(c cVar, m7 m7Var) {
        Parcel parcelZza = zza();
        zzbo.zzd(parcelZza, cVar);
        zzbo.zzd(parcelZza, m7Var);
        zzc(12, parcelZza);
    }

    @Override // wb.z2
    public final void v(m7 m7Var) {
        Parcel parcelZza = zza();
        zzbo.zzd(parcelZza, m7Var);
        zzc(20, parcelZza);
    }
}
