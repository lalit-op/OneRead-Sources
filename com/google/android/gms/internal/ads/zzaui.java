package com.google.android.gms.internal.ads;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzaui {
    ByteArrayOutputStream zza = new ByteArrayOutputStream(4096);
    Base64OutputStream zzb = new Base64OutputStream(this.zza, 10);

    public final String toString() {
        String string;
        try {
            this.zzb.close();
        } catch (IOException e4) {
            zzbza.zzh("HashManager: Unable to convert to Base64.", e4);
        }
        try {
            try {
                this.zza.close();
                string = this.zza.toString();
            } catch (IOException e10) {
                zzbza.zzh("HashManager: Unable to convert to Base64.", e10);
                string = "";
            }
            return string;
        } finally {
            this.zza = null;
            this.zzb = null;
        }
    }
}
