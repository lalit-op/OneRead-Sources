package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgnd {
    private final ECPublicKey zza;

    public zzgnd(ECPublicKey eCPublicKey) {
        this.zza = eCPublicKey;
    }

    public final zzgnc zza(String str, byte[] bArr, byte[] bArr2, int i10, int i11) throws GeneralSecurityException {
        KeyPair keyPairZzb = zzgne.zzb(this.zza.getParams());
        ECPublicKey eCPublicKey = (ECPublicKey) keyPairZzb.getPublic();
        byte[] bArrZze = zzgne.zze((ECPrivateKey) keyPairZzb.getPrivate(), this.zza);
        byte[] bArrZzj = zzgne.zzj(eCPublicKey.getParams().getCurve(), i11, eCPublicKey.getW());
        int i12 = 1;
        byte[] bArrZzb = zzgmv.zzb(bArrZzj, bArrZze);
        Mac mac = (Mac) zzgnn.zzb.zza(str);
        if (i10 > mac.getMacLength() * FunctionEval.FunctionID.EXTERNAL_FUNC) {
            throw new GeneralSecurityException("size too large");
        }
        if (bArr == null || bArr.length == 0) {
            mac.init(new SecretKeySpec(new byte[mac.getMacLength()], str));
        } else {
            mac.init(new SecretKeySpec(bArr, str));
        }
        byte[] bArrDoFinal = mac.doFinal(bArrZzb);
        byte[] bArr3 = new byte[i10];
        mac.init(new SecretKeySpec(bArrDoFinal, str));
        byte[] bArrDoFinal2 = new byte[0];
        int i13 = 0;
        while (true) {
            mac.update(bArrDoFinal2);
            mac.update(bArr2);
            mac.update((byte) i12);
            bArrDoFinal2 = mac.doFinal();
            int length = bArrDoFinal2.length;
            int i14 = i13 + length;
            if (i14 >= i10) {
                System.arraycopy(bArrDoFinal2, 0, bArr3, i13, i10 - i13);
                return new zzgnc(bArrZzj, bArr3);
            }
            System.arraycopy(bArrDoFinal2, 0, bArr3, i13, length);
            i12++;
            i13 = i14;
        }
    }
}
