package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.exoplayer2.PlaybackException;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhj extends zzbw {
    public static final zzn zzd = new zzn() { // from class: com.google.android.gms.internal.ads.zzhi
    };
    private static final String zzl = zzew.zzP(1001);
    private static final String zzm = zzew.zzP(1002);
    private static final String zzn = zzew.zzP(PlaybackException.ERROR_CODE_TIMEOUT);
    private static final String zzo = zzew.zzP(PlaybackException.ERROR_CODE_FAILED_RUNTIME_CHECK);
    private static final String zzp = zzew.zzP(1005);
    private static final String zzq = zzew.zzP(1006);
    public final int zze;
    public final String zzf;
    public final int zzg;
    public final zzaf zzh;
    public final int zzi;
    public final zzbn zzj;
    final boolean zzk;

    private zzhj(int i10, Throwable th2, int i11) {
        this(i10, th2, null, i11, null, -1, null, 4, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private zzhj(int i10, Throwable th2, String str, int i11, String str2, int i12, zzaf zzafVar, int i13, boolean z10) {
        String strE;
        if (i10 == 0) {
            strE = "Source error";
        } else if (i10 != 1) {
            strE = "Unexpected runtime error";
        } else {
            String strValueOf = String.valueOf(zzafVar);
            String strZzM = zzew.zzM(i13);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append(" error, index=");
            sb2.append(i12);
            sb2.append(", format=");
            sb2.append(strValueOf);
            strE = alldocumentreader.office.viewer.filereader.utils.d.e(sb2, ", format_supported=", strZzM);
        }
        this(TextUtils.isEmpty(null) ? strE : strE.concat(": null"), th2, i11, i10, str2, i12, zzafVar, i13, null, SystemClock.elapsedRealtime(), z10);
    }

    private zzhj(String str, Throwable th2, int i10, int i11, String str2, int i12, zzaf zzafVar, int i13, zzbn zzbnVar, long j10, boolean z10) {
        boolean z11;
        super(str, th2, i10, j10);
        int i14 = i11;
        if (!z10) {
            z11 = true;
        } else if (i14 == 1) {
            i14 = 1;
            z11 = true;
        } else {
            z11 = false;
        }
        zzdl.zzd(z11);
        zzdl.zzd(th2 != null);
        this.zze = i14;
        this.zzf = str2;
        this.zzg = i12;
        this.zzh = zzafVar;
        this.zzi = i13;
        this.zzj = zzbnVar;
        this.zzk = z10;
    }

    public static zzhj zzb(Throwable th2, String str, int i10, zzaf zzafVar, int i11, boolean z10, int i12) {
        return new zzhj(1, th2, null, i12, str, i10, zzafVar, zzafVar == null ? 4 : i11, z10);
    }

    public static zzhj zzc(IOException iOException, int i10) {
        return new zzhj(0, iOException, i10);
    }

    public static zzhj zzd(RuntimeException runtimeException, int i10) {
        return new zzhj(2, runtimeException, i10);
    }

    public final zzhj zza(zzbn zzbnVar) {
        String message = getMessage();
        int i10 = zzew.zza;
        return new zzhj(message, getCause(), this.zzb, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, zzbnVar, this.zzc, this.zzk);
    }
}
