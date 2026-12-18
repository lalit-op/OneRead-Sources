package com.google.android.gms.internal.measurement;

import alldocumentreader.office.viewer.filereader.utils.d;
import android.util.Log;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class zzhv extends zzib {
    public zzhv(zzhy zzhyVar, String str, Boolean bool, boolean z10) {
        super(zzhyVar, str, bool, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzib
    @Nullable
    public final /* synthetic */ Object zza(Object obj) {
        if (zzha.zzc.matcher(obj).matches()) {
            return Boolean.TRUE;
        }
        if (zzha.zzd.matcher(obj).matches()) {
            return Boolean.FALSE;
        }
        StringBuilder sbF = d.f("Invalid boolean value for ", this.zzb, ": ");
        sbF.append((String) obj);
        Log.e("PhenotypeFlag", sbF.toString());
        return null;
    }
}
