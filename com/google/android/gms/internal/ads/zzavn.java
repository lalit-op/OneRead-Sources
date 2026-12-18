package com.google.android.gms.internal.ads;

import a.m;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.io.InputStream;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public final class zzavn extends nb.a {
    public static final Parcelable.Creator<zzavn> CREATOR = new zzavo();

    @GuardedBy("this")
    private ParcelFileDescriptor zza;

    @GuardedBy("this")
    private final boolean zzb;

    @GuardedBy("this")
    private final boolean zzc;

    @GuardedBy("this")
    private final long zzd;

    @GuardedBy("this")
    private final boolean zze;

    public zzavn() {
        this(null, false, false, 0L, false);
    }

    public zzavn(ParcelFileDescriptor parcelFileDescriptor, boolean z10, boolean z11, long j10, boolean z12) {
        this.zza = parcelFileDescriptor;
        this.zzb = z10;
        this.zzc = z11;
        this.zzd = j10;
        this.zze = z12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.K0(parcel, 2, zzb(), i10);
        m.E0(parcel, 3, zzd());
        m.E0(parcel, 4, zzf());
        m.J0(parcel, 5, zza());
        m.E0(parcel, 6, zzg());
        m.T0(parcel, iQ0);
    }

    public final synchronized long zza() {
        return this.zzd;
    }

    public final synchronized ParcelFileDescriptor zzb() {
        return this.zza;
    }

    public final synchronized InputStream zzc() {
        if (this.zza == null) {
            return null;
        }
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(this.zza);
        this.zza = null;
        return autoCloseInputStream;
    }

    public final synchronized boolean zzd() {
        return this.zzb;
    }

    public final synchronized boolean zze() {
        return this.zza != null;
    }

    public final synchronized boolean zzf() {
        return this.zzc;
    }

    public final synchronized boolean zzg() {
        return this.zze;
    }
}
