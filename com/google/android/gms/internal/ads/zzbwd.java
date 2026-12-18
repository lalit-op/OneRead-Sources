package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import wa.u;
import ya.z0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbwd implements SharedPreferences.OnSharedPreferenceChangeListener {
    private final Context zza;
    private final SharedPreferences zzb;
    private final z0 zzc;
    private final zzbxf zzd;
    private String zze = "-1";
    private int zzf = -1;

    public zzbwd(Context context, z0 z0Var, zzbxf zzbxfVar) {
        this.zzb = PreferenceManager.getDefaultSharedPreferences(context);
        this.zzc = z0Var;
        this.zza = context;
        this.zzd = zzbxfVar;
    }

    private final void zzb(String str, int i10) {
        Context context;
        zzbaj zzbajVar = zzbar.zzat;
        u uVar = u.d;
        boolean z10 = false;
        if (!((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() ? str.isEmpty() || str.charAt(0) != '1' : i10 == 0 || str.isEmpty() || (str.charAt(0) != '1' && !str.equals("-1"))) {
            z10 = true;
        }
        if (((Boolean) uVar.f17802c.zzb(zzbar.zzar)).booleanValue()) {
            this.zzc.f(z10);
            if (((Boolean) uVar.f17802c.zzb(zzbar.zzfL)).booleanValue() && z10 && (context = this.zza) != null) {
                context.deleteDatabase("OfflineUpload.db");
            }
        }
        if (((Boolean) uVar.f17802c.zzb(zzbar.zzam)).booleanValue()) {
            this.zzd.zzt();
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        byte b10;
        zzbaj zzbajVar = zzbar.zzav;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            if (zzbwc.zza(str, "gad_has_consent_for_cookies")) {
                if (((Boolean) uVar.f17802c.zzb(zzbar.zzat)).booleanValue()) {
                    int i10 = sharedPreferences.getInt("gad_has_consent_for_cookies", -1);
                    if (i10 != this.zzc.zzb()) {
                        this.zzc.f(true);
                    }
                    this.zzc.zzE(i10);
                    return;
                }
                return;
            }
            if (zzbwc.zza(str, "IABTCF_gdprApplies") || zzbwc.zza(str, "IABTCF_TCString") || zzbwc.zza(str, "IABTCF_PurposeConsents")) {
                String string = sharedPreferences.getString(str, "-1");
                if (string != null && !string.equals(this.zzc.zzn(str))) {
                    this.zzc.f(true);
                }
                this.zzc.n(str, string);
                return;
            }
            return;
        }
        String string2 = sharedPreferences.getString("IABTCF_PurposeConsents", "-1");
        int i11 = sharedPreferences.getInt("gad_has_consent_for_cookies", -1);
        String strValueOf = String.valueOf(str);
        int iHashCode = strValueOf.hashCode();
        if (iHashCode != -2004976699) {
            if (iHashCode == -527267622 && strValueOf.equals("gad_has_consent_for_cookies")) {
                b10 = 1;
            } else {
                b10 = -1;
            }
        } else if (strValueOf.equals("IABTCF_PurposeConsents")) {
            b10 = 0;
        } else {
            b10 = -1;
        }
        if (b10 == 0) {
            if (string2.equals("-1") || this.zze.equals(string2)) {
                return;
            }
            this.zze = string2;
            zzb(string2, i11);
            return;
        }
        if (b10 != 1) {
            return;
        }
        if (!((Boolean) uVar.f17802c.zzb(zzbar.zzat)).booleanValue() || i11 == -1 || this.zzf == i11) {
            return;
        }
        this.zzf = i11;
        zzb(string2, i11);
    }

    public final void zza() {
        SharedPreferences sharedPreferences;
        String str;
        this.zzb.registerOnSharedPreferenceChangeListener(this);
        onSharedPreferenceChanged(this.zzb, "gad_has_consent_for_cookies");
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzav)).booleanValue()) {
            onSharedPreferenceChanged(this.zzb, "IABTCF_gdprApplies");
            sharedPreferences = this.zzb;
            str = "IABTCF_TCString";
        } else {
            sharedPreferences = this.zzb;
            str = "IABTCF_PurposeConsents";
        }
        onSharedPreferenceChanged(sharedPreferences, str);
    }
}
