package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgeu {

    @Nullable
    private Integer zza;

    @Nullable
    private Integer zzb;
    private zzgev zzc;

    private zzgeu() {
        this.zza = null;
        this.zzb = null;
        throw null;
    }

    public /* synthetic */ zzgeu(zzget zzgetVar) {
        this.zza = null;
        this.zzb = null;
        this.zzc = zzgev.zzd;
    }

    public final zzgeu zza(int i10) throws InvalidAlgorithmParameterException {
        if (i10 != 16 && i10 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i10 * 8)));
        }
        this.zza = Integer.valueOf(i10);
        return this;
    }

    public final zzgeu zzb(int i10) throws GeneralSecurityException {
        if (i10 < 10 || i10 > 16) {
            throw new GeneralSecurityException(alldocumentreader.office.viewer.filereader.utils.d.b("Invalid tag size for AesCmacParameters: ", i10));
        }
        this.zzb = Integer.valueOf(i10);
        return this;
    }

    public final zzgeu zzc(zzgev zzgevVar) {
        this.zzc = zzgevVar;
        return this;
    }

    public final zzgex zzd() throws GeneralSecurityException {
        Integer num = this.zza;
        if (num == null) {
            throw new GeneralSecurityException("key size not set");
        }
        if (this.zzb == null) {
            throw new GeneralSecurityException("tag size not set");
        }
        if (this.zzc != null) {
            return new zzgex(num.intValue(), this.zzb.intValue(), this.zzc, null);
        }
        throw new GeneralSecurityException("variant not set");
    }
}
