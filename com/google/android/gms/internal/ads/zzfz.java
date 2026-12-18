package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.PlaybackException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public class zzfz extends zzfh {
    public final zzfl zzb;
    public final int zzc;

    public zzfz(zzfl zzflVar, int i10, int i11) {
        super(zzb(2008, 1));
        this.zzb = zzflVar;
        this.zzc = 1;
    }

    public zzfz(IOException iOException, zzfl zzflVar, int i10, int i11) {
        super(iOException, zzb(i10, i11));
        this.zzb = zzflVar;
        this.zzc = i11;
    }

    public zzfz(String str, zzfl zzflVar, int i10, int i11) {
        super(str, zzb(i10, i11));
        this.zzb = zzflVar;
        this.zzc = i11;
    }

    public zzfz(String str, IOException iOException, zzfl zzflVar, int i10, int i11) {
        super(str, iOException, zzb(i10, i11));
        this.zzb = zzflVar;
        this.zzc = i11;
    }

    public static zzfz zza(IOException iOException, zzfl zzflVar, int i10) {
        int i11;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i11 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i11 = PlaybackException.ERROR_CODE_FAILED_RUNTIME_CHECK;
        } else {
            i11 = (message == null || !zzfnb.zza(message).matches("cleartext.*not permitted.*")) ? 2001 : PlaybackException.ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED;
        }
        return i11 == 2007 ? new zzfy(iOException, zzflVar) : new zzfz(iOException, zzflVar, i11, i10);
    }

    private static int zzb(int i10, int i11) {
        if (i10 == 2000) {
            return i11 != 1 ? 2000 : 2001;
        }
        return i10;
    }
}
