package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import va.q;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzezj {
    public zzezj() {
        try {
            zzfxi.zza();
        } catch (GeneralSecurityException e4) {
            x0.a("Failed to Configure Aead. ".concat(e4.toString()));
            q.B.f17163g.zzu(e4, "CryptoUtils.registerAead");
        }
    }

    public static final String zza() {
        zzgpb zzgpbVarZzt = zzgpe.zzt();
        try {
            zzfvs.zzb(zzfwp.zzb(zzfwi.zza("AES128_GCM")), zzfvq.zzb(zzgpbVarZzt));
        } catch (IOException | GeneralSecurityException e4) {
            x0.a("Failed to generate key".concat(e4.toString()));
            q.B.f17163g.zzu(e4, "CryptoUtils.generateKey");
        }
        String strEncodeToString = Base64.encodeToString(zzgpbVarZzt.zzb().zzE(), 11);
        zzgpbVarZzt.zzc();
        return strEncodeToString;
    }

    @Nullable
    public static final String zzb(byte[] bArr, byte[] bArr2, String str, zzdpd zzdpdVar) {
        zzfwp zzfwpVarZzc = zzc(str);
        if (zzfwpVarZzc == null) {
            return null;
        }
        try {
            byte[] bArrZza = ((zzfvo) zzfwpVarZzc.zzd(zzfvo.class)).zza(bArr, bArr2);
            zzdpdVar.zza().put("ds", "1");
            return new String(bArrZza, "UTF-8");
        } catch (UnsupportedEncodingException | GeneralSecurityException e4) {
            x0.a("Failed to decrypt ".concat(e4.toString()));
            q.B.f17163g.zzu(e4, "CryptoUtils.decrypt");
            zzdpdVar.zza().put("dsf", e4.toString());
            return null;
        }
    }

    @Nullable
    private static final zzfwp zzc(String str) {
        try {
            return zzfvs.zza(zzfvp.zzb(Base64.decode(str, 11)));
        } catch (IOException | GeneralSecurityException e4) {
            x0.a("Failed to get keysethandle".concat(e4.toString()));
            q.B.f17163g.zzu(e4, "CryptoUtils.getHandle");
            return null;
        }
    }
}
