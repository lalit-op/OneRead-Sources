package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import java.util.concurrent.Callable;
import va.q;
import wa.u;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzema implements zzepn {
    private final Context zza;
    private final zzfuu zzb;

    public zzema(Context context, zzfuu zzfuuVar) {
        this.zza = context;
        this.zzb = zzfuuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 18;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        return this.zzb.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzelx
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc();
            }
        });
    }

    public final zzelz zzc() {
        Bundle bundle;
        q qVar = q.B;
        h1 h1Var = qVar.f17160c;
        Context context = this.zza;
        zzbaj zzbajVar = zzbar.zzfE;
        u uVar = u.d;
        String string = !((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() ? "" : context.getSharedPreferences("mobileads_consent", 0).getString("consent_string", "");
        String string2 = ((Boolean) uVar.f17802c.zzb(zzbar.zzfG)).booleanValue() ? this.zza.getSharedPreferences("mobileads_consent", 0).getString("fc_consent", "") : "";
        h1 h1Var2 = qVar.f17160c;
        Context context2 = this.zza;
        if (((Boolean) uVar.f17802c.zzb(zzbar.zzfF)).booleanValue()) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context2);
            bundle = new Bundle();
            if (defaultSharedPreferences.contains("IABConsent_CMPPresent")) {
                bundle.putBoolean("IABConsent_CMPPresent", defaultSharedPreferences.getBoolean("IABConsent_CMPPresent", false));
            }
            String[] strArr = {"IABConsent_SubjectToGDPR", "IABConsent_ConsentString", "IABConsent_ParsedPurposeConsents", "IABConsent_ParsedVendorConsents"};
            for (int i10 = 0; i10 < 4; i10++) {
                String str = strArr[i10];
                if (defaultSharedPreferences.contains(str)) {
                    bundle.putString(str, defaultSharedPreferences.getString(str, null));
                }
            }
        } else {
            bundle = null;
        }
        return new zzelz(string, string2, bundle, null);
    }
}
