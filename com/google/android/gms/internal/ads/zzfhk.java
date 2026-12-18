package com.google.android.gms.internal.ads;

import android.os.Build;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.io.File;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.cert.X509Certificate;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfhk {
    protected static final byte[] zza = {61, 122, 18, Field.QUOTE, 1, -102, -93, -99, -98, -96, -29, Field.INCLUDEPICTURE, 106, -73, -64, -119, 107, -5, Field.AUTOTEXT, -74, 121, -12, -34, Field.SHAPE, -25, -62, Field.BARCODE, Field.GOTOBUTTON, 108, -113, -103, 74};
    protected static final byte[] zzb = {-110, -13, -34, Field.FORMTEXT, -83, 43, 97, 21, -44, 16, -54, -125, -28, -57, -125, -127, -7, 17, 102, -69, 116, -121, -79, 43, -13, 120, 58, Field.IMPORT, -29, -108, Field.SHAPE, Field.FORMDROPDOWN};
    private final byte[] zzc = zzb;
    private final byte[] zzd = zza;

    public final boolean zza(File file) throws Throwable {
        try {
            X509Certificate[][] x509CertificateArrZza = zzaju.zza(file.getAbsolutePath());
            if (x509CertificateArrZza.length != 1) {
                throw new GeneralSecurityException("APK has more than one signature.");
            }
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(x509CertificateArrZza[0][0].getEncoded());
            if (Arrays.equals(this.zzd, bArrDigest)) {
                return true;
            }
            return !"user".equals(Build.TYPE) && Arrays.equals(this.zzc, bArrDigest);
        } catch (zzajr e4) {
            throw new GeneralSecurityException("Package is not signed", e4);
        } catch (IOException e10) {
            e = e10;
            throw new GeneralSecurityException("Failed to verify signatures", e);
        } catch (RuntimeException e11) {
            e = e11;
            throw new GeneralSecurityException("Failed to verify signatures", e);
        }
    }
}
