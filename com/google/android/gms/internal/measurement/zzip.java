package com.google.android.gms.internal.measurement;

import androidx.appcompat.widget.wps.fc.codec.a;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
final class zzip implements zzim {
    private static final zzim zza = new zzim() { // from class: com.google.android.gms.internal.measurement.zzio
        @Override // com.google.android.gms.internal.measurement.zzim
        public final Object zza() {
            throw new IllegalStateException();
        }
    };
    private volatile zzim zzb;

    @CheckForNull
    private Object zzc;

    public zzip(zzim zzimVar) {
        zzimVar.getClass();
        this.zzb = zzimVar;
    }

    public final String toString() {
        Object objI = this.zzb;
        if (objI == zza) {
            objI = a.i("<supplier that returned ", String.valueOf(this.zzc), ">");
        }
        return a.i("Suppliers.memoize(", String.valueOf(objI), ")");
    }

    @Override // com.google.android.gms.internal.measurement.zzim
    public final Object zza() {
        zzim zzimVar = this.zzb;
        zzim zzimVar2 = zza;
        if (zzimVar != zzimVar2) {
            synchronized (this) {
                if (this.zzb != zzimVar2) {
                    Object objZza = this.zzb.zza();
                    this.zzc = objZza;
                    this.zzb = zzimVar2;
                    return objZza;
                }
            }
        }
        return this.zzc;
    }
}
