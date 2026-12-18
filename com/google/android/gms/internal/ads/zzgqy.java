package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class zzgqy extends IOException {
    private zzgrw zza;
    private boolean zzb;

    public zzgqy(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.zza = null;
    }

    public zzgqy(String str) {
        super(str);
        this.zza = null;
    }

    public static zzgqx zza() {
        return new zzgqx("Protocol message tag had invalid wire type.");
    }

    public static zzgqy zzb() {
        return new zzgqy("Protocol message end-group tag did not match expected tag.");
    }

    public static zzgqy zzc() {
        return new zzgqy("Protocol message contained an invalid tag (zero).");
    }

    public static zzgqy zzd() {
        return new zzgqy("Protocol message had invalid UTF-8.");
    }

    public static zzgqy zze() {
        return new zzgqy("CodedInputStream encountered a malformed varint.");
    }

    public static zzgqy zzf() {
        return new zzgqy("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static zzgqy zzg() {
        return new zzgqy("Failed to parse the message.");
    }

    public static zzgqy zzi() {
        return new zzgqy("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public static zzgqy zzj() {
        return new zzgqy("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final zzgqy zzh(zzgrw zzgrwVar) {
        this.zza = zzgrwVar;
        return this;
    }

    public final void zzk() {
        this.zzb = true;
    }

    public final boolean zzl() {
        return this.zzb;
    }
}
