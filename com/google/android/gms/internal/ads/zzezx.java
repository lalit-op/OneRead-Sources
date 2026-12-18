package com.google.android.gms.internal.ads;

import wa.r2;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzezx {
    public static r2 zza(Throwable th2) {
        if (th2 instanceof zzeax) {
            zzeax zzeaxVar = (zzeax) th2;
            return zzc(zzeaxVar.zza(), zzeaxVar.zzb());
        }
        if (th2 instanceof zzdtf) {
            return th2.getMessage() == null ? zzd(((zzdtf) th2).zza(), null, null) : zzd(((zzdtf) th2).zza(), th2.getMessage(), null);
        }
        if (!(th2 instanceof com.google.android.gms.ads.internal.util.zzay)) {
            return zzd(1, null, null);
        }
        com.google.android.gms.ads.internal.util.zzay zzayVar = (com.google.android.gms.ads.internal.util.zzay) th2;
        return new r2(zzayVar.zza(), zzfoj.zzc(zzayVar.getMessage()), "com.google.android.gms.ads", null, null);
    }

    public static r2 zzb(Throwable th2, zzeay zzeayVar) {
        r2 r2Var;
        r2 r2VarZza = zza(th2);
        int i10 = r2VarZza.f17767a;
        if ((i10 == 3 || i10 == 0) && (r2Var = r2VarZza.d) != null && !r2Var.f17769c.equals("com.google.android.gms.ads")) {
            r2VarZza.d = null;
        }
        if (zzeayVar != null) {
            r2VarZza.f17770e = zzeayVar.zzb();
        }
        return r2VarZza;
    }

    public static r2 zzc(int i10, r2 r2Var) {
        if (i10 == 0) {
            throw null;
        }
        if (i10 == 8) {
            if (((Integer) u.d.f17802c.zzb(zzbar.zzhE)).intValue() > 0) {
                return r2Var;
            }
            i10 = 8;
        }
        return zzd(i10, null, r2Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    public static r2 zzd(int i10, String str, r2 r2Var) {
        String str2;
        String str3;
        if (str == null) {
            int i11 = i10 - 1;
            if (i10 == 0) {
                throw null;
            }
            switch (i11) {
                case 1:
                    str = "Invalid request.";
                    str2 = str;
                    break;
                case 2:
                    str2 = "No fill.";
                    break;
                case 3:
                    str = "App ID missing.";
                    str2 = str;
                    break;
                case 4:
                    str = "Network error.";
                    str2 = str;
                    break;
                case 5:
                    str = "Invalid request: Invalid ad unit ID.";
                    str2 = str;
                    break;
                case 6:
                    str = "Invalid request: Invalid ad size.";
                    str2 = str;
                    break;
                case 7:
                    str = "A mediation adapter failed to show the ad.";
                    str2 = str;
                    break;
                case 8:
                    str = "The ad is not ready.";
                    str2 = str;
                    break;
                case 9:
                    str = "The ad has already been shown.";
                    str2 = str;
                    break;
                case 10:
                    str = "The ad can not be shown when app is not in foreground.";
                    str2 = str;
                    break;
                case 11:
                default:
                    str = "Internal error.";
                    str2 = str;
                    break;
                case 12:
                    if (((Integer) u.d.f17802c.zzb(zzbar.zzhH)).intValue() > 0) {
                        str2 = "No fill.";
                    } else {
                        str = "The mediation adapter did not return an ad.";
                        str2 = str;
                    }
                    break;
                case 13:
                    str = "Mismatch request IDs.";
                    str2 = str;
                    break;
                case 14:
                    str = "Invalid ad string.";
                    str2 = str;
                    break;
                case 15:
                    str = "Ad inspector had an internal error.";
                    str2 = str;
                    break;
                case 16:
                    str = "Ad inspector failed to load.";
                    str2 = str;
                    break;
                case 17:
                    str = "Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.";
                    str2 = str;
                    break;
                case 18:
                    str = "Ad inspector cannot be opened because it is already open.";
                    str2 = str;
                    break;
            }
        } else {
            str2 = str;
        }
        int i12 = i10 - 1;
        if (i10 == 0) {
            throw null;
        }
        int i13 = 0;
        switch (i12) {
            case 0:
            case 11:
            case 15:
                return new r2(i13, str2, "com.google.android.gms.ads", r2Var, null);
            case 1:
            case 5:
            case 6:
            case 9:
            case 16:
                i13 = 1;
                return new r2(i13, str2, "com.google.android.gms.ads", r2Var, null);
            case 2:
            case 10:
            case 18:
                i13 = 3;
                return new r2(i13, str2, "com.google.android.gms.ads", r2Var, null);
            case 3:
                i13 = 8;
                return new r2(i13, str2, "com.google.android.gms.ads", r2Var, null);
            case 4:
            case 8:
            case 17:
                i13 = 2;
                return new r2(i13, str2, "com.google.android.gms.ads", r2Var, null);
            case 7:
                i13 = 4;
                return new r2(i13, str2, "com.google.android.gms.ads", r2Var, null);
            case 12:
                if (((Integer) u.d.f17802c.zzb(zzbar.zzhH)).intValue() <= 0) {
                    i13 = 9;
                } else {
                    i13 = 3;
                }
                return new r2(i13, str2, "com.google.android.gms.ads", r2Var, null);
            case 13:
                i13 = 10;
                return new r2(i13, str2, "com.google.android.gms.ads", r2Var, null);
            case 14:
                i13 = 11;
                return new r2(i13, str2, "com.google.android.gms.ads", r2Var, null);
            default:
                switch (i10) {
                    case 1:
                        str3 = "INTERNAL_ERROR";
                        break;
                    case 2:
                        str3 = "INVALID_REQUEST";
                        break;
                    case 3:
                        str3 = "NO_FILL";
                        break;
                    case 4:
                        str3 = "APP_ID_MISSING";
                        break;
                    case 5:
                        str3 = "NETWORK_ERROR";
                        break;
                    case 6:
                        str3 = "INVALID_AD_UNIT_ID";
                        break;
                    case 7:
                        str3 = "INVALID_AD_SIZE";
                        break;
                    case 8:
                        str3 = "MEDIATION_SHOW_ERROR";
                        break;
                    case 9:
                        str3 = "NOT_READY";
                        break;
                    case 10:
                        str3 = "AD_REUSED";
                        break;
                    case 11:
                        str3 = "APP_NOT_FOREGROUND";
                        break;
                    case 12:
                        str3 = "INTERNAL_SHOW_ERROR";
                        break;
                    case 13:
                        str3 = "MEDIATION_NO_FILL";
                        break;
                    case 14:
                        str3 = "REQUEST_ID_MISMATCH";
                        break;
                    case 15:
                        str3 = "INVALID_AD_STRING";
                        break;
                    case 16:
                        str3 = "AD_INSPECTOR_INTERNAL_ERROR";
                        break;
                    case 17:
                        str3 = "AD_INSPECTOR_FAILED_TO_LOAD";
                        break;
                    case 18:
                        str3 = "AD_INSPECTOR_NOT_IN_TEST_MODE";
                        break;
                    default:
                        str3 = "AD_INSPECTOR_ALREADY_OPEN";
                        break;
                }
                throw new AssertionError("Unknown SdkError: ".concat(str3));
        }
    }
}
