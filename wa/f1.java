package wa;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasv;
import com.google.android.gms.internal.ads.zzasx;
import com.google.android.gms.internal.ads.zzbjl;
import com.google.android.gms.internal.ads.zzbjs;
import com.google.android.gms.internal.ads.zzbnf;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f1 extends zzasv implements h1 {
    public f1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
    }

    @Override // wa.h1
    public final float zze() {
        Parcel parcelZzbg = zzbg(7, zza());
        float f10 = parcelZzbg.readFloat();
        parcelZzbg.recycle();
        return f10;
    }

    @Override // wa.h1
    public final List zzg() {
        Parcel parcelZzbg = zzbg(13, zza());
        ArrayList arrayListCreateTypedArrayList = parcelZzbg.createTypedArrayList(zzbjl.CREATOR);
        parcelZzbg.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // wa.h1
    public final void zzk() {
        zzbh(1, zza());
    }

    @Override // wa.h1
    public final void zzl(String str, sb.a aVar) {
        Parcel parcelZza = zza();
        parcelZza.writeString(null);
        zzasx.zzg(parcelZza, aVar);
        zzbh(6, parcelZza);
    }

    @Override // wa.h1
    public final void zzo(zzbnf zzbnfVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, zzbnfVar);
        zzbh(11, parcelZza);
    }

    @Override // wa.h1
    public final void zzp(boolean z10) {
        Parcel parcelZza = zza();
        zzasx.zzd(parcelZza, z10);
        zzbh(4, parcelZza);
    }

    @Override // wa.h1
    public final void zzs(zzbjs zzbjsVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, zzbjsVar);
        zzbh(12, parcelZza);
    }

    @Override // wa.h1
    public final void zzt(String str) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzbh(18, parcelZza);
    }

    @Override // wa.h1
    public final void zzu(o3 o3Var) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, o3Var);
        zzbh(14, parcelZza);
    }

    @Override // wa.h1
    public final boolean zzv() {
        Parcel parcelZzbg = zzbg(8, zza());
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }
}
