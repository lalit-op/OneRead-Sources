package com.google.android.gms.internal.ads;

import a.m;
import android.os.Parcel;
import android.os.Parcelable;
import oa.t;
import wa.t3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbdl extends nb.a {
    public static final Parcelable.Creator<zzbdl> CREATOR = new zzbdm();
    public final int zza;
    public final boolean zzb;
    public final int zzc;
    public final boolean zzd;
    public final int zze;
    public final t3 zzf;
    public final boolean zzg;
    public final int zzh;
    public final int zzi;
    public final boolean zzj;

    public zzbdl(int i10, boolean z10, int i11, boolean z11, int i12, t3 t3Var, boolean z12, int i13, int i14, boolean z13) {
        this.zza = i10;
        this.zzb = z10;
        this.zzc = i11;
        this.zzd = z11;
        this.zze = i12;
        this.zzf = t3Var;
        this.zzg = z12;
        this.zzh = i13;
        this.zzj = z13;
        this.zzi = i14;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public zzbdl(ra.d dVar) {
        boolean z10 = dVar.f15809a;
        int i10 = dVar.f15810b;
        boolean z11 = dVar.d;
        int i11 = dVar.f15812e;
        t tVar = dVar.f15813f;
        this(4, z10, i10, z11, i11, tVar != null ? new t3(tVar) : null, dVar.f15814g, dVar.f15811c, 0, false);
    }

    public static db.b zza(zzbdl zzbdlVar) {
        db.b.a aVar = new db.b.a();
        if (zzbdlVar == null) {
            return new db.b(aVar);
        }
        int i10 = zzbdlVar.zza;
        if (i10 == 2) {
            aVar.f10363e = zzbdlVar.zze;
        } else {
            if (i10 != 3) {
                if (i10 == 4) {
                    aVar.f10364f = zzbdlVar.zzg;
                    aVar.f10361b = zzbdlVar.zzh;
                    int i11 = zzbdlVar.zzi;
                    aVar.f10365g = zzbdlVar.zzj;
                    aVar.f10366h = i11;
                }
            }
            t3 t3Var = zzbdlVar.zzf;
            if (t3Var != null) {
                aVar.d = new t(t3Var);
            }
            aVar.f10363e = zzbdlVar.zze;
        }
        aVar.f10360a = zzbdlVar.zzb;
        aVar.f10362c = zzbdlVar.zzd;
        return new db.b(aVar);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.I0(parcel, 1, this.zza);
        m.E0(parcel, 2, this.zzb);
        m.I0(parcel, 3, this.zzc);
        m.E0(parcel, 4, this.zzd);
        m.I0(parcel, 5, this.zze);
        m.K0(parcel, 6, this.zzf, i10);
        m.E0(parcel, 7, this.zzg);
        m.I0(parcel, 8, this.zzh);
        m.I0(parcel, 9, this.zzi);
        m.E0(parcel, 10, this.zzj);
        m.T0(parcel, iQ0);
    }
}
