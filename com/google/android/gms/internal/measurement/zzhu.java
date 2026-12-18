package com.google.android.gms.internal.measurement;

import alldocumentreader.office.viewer.filereader.utils.d;
import android.util.Log;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class zzhu extends zzib {
    public zzhu(zzhy zzhyVar, String str, Long l10, boolean z10) {
        super(zzhyVar, str, l10, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzib
    @Nullable
    public final /* synthetic */ Object zza(Object obj) {
        try {
            return Long.valueOf(Long.parseLong((String) obj));
        } catch (NumberFormatException unused) {
            StringBuilder sbF = d.f("Invalid long value for ", this.zzb, ": ");
            sbF.append((String) obj);
            Log.e("PhenotypeFlag", sbF.toString());
            return null;
        }
    }
}
