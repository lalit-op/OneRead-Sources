package com.google.android.gms.internal.ads;

import android.provider.Settings;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzark extends zzasm {
    public zzark(zzaqx zzaqxVar, String str, String str2, zzamv zzamvVar, int i10, int i11) {
        super(zzaqxVar, "/ZAb7KorQmWKePlIS1me8K7MD7h0ktYv6a7eQSuPpVWqAkHhSCd1Ee0//urPm/Fl", "19q79G2Hoay9HG8W07mTTjUi2VQ2m7mmzg4dFY+yKc8=", zzamvVar, i10, 49);
    }

    @Override // com.google.android.gms.internal.ads.zzasm
    public final void zza() throws InvocationTargetException {
        this.zze.zzaa(3);
        try {
            int i10 = 1;
            boolean zBooleanValue = ((Boolean) this.zzf.invoke(null, this.zzb.zzb())).booleanValue();
            zzamv zzamvVar = this.zze;
            if (true == zBooleanValue) {
                i10 = 2;
            }
            zzamvVar.zzaa(i10);
        } catch (InvocationTargetException e4) {
            if (!(e4.getTargetException() instanceof Settings.SettingNotFoundException)) {
                throw e4;
            }
        }
    }
}
