package com.google.android.gms.internal.measurement;

import alldocumentreader.office.viewer.filereader.utils.d;
import android.util.Log;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class zzhw extends zzib {
    public zzhw(zzhy zzhyVar, String str, Double d, boolean z10) {
        super(zzhyVar, "measurement.test.double_flag", d, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzib
    @Nullable
    public final /* synthetic */ Object zza(Object obj) {
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            StringBuilder sbF = d.f("Invalid double value for ", this.zzb, ": ");
            sbF.append((String) obj);
            Log.e("PhenotypeFlag", sbF.toString());
            return null;
        }
    }
}
