package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeap implements zzeaq {
    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    private static zzffp zzf(String str) {
        byte b10;
        int iHashCode = str.hashCode();
        if (iHashCode != -382745961) {
            if (iHashCode != 112202875) {
                if (iHashCode == 714893483 && str.equals("nativeDisplay")) {
                    b10 = 1;
                } else {
                    b10 = -1;
                }
            } else if (str.equals("video")) {
                b10 = 2;
            } else {
                b10 = -1;
            }
        } else if (str.equals("htmlDisplay")) {
            b10 = 0;
        } else {
            b10 = -1;
        }
        if (b10 == 0) {
            return zzffp.HTML_DISPLAY;
        }
        if (b10 == 1) {
            return zzffp.NATIVE_DISPLAY;
        }
        if (b10 != 2) {
            return null;
        }
        return zzffp.VIDEO;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    private static zzffr zzg(String str) {
        byte b10;
        int iHashCode = str.hashCode();
        if (iHashCode != -1104128070) {
            if (iHashCode != 1318088141) {
                if (iHashCode == 1988248512 && str.equals("onePixel")) {
                    b10 = 2;
                } else {
                    b10 = -1;
                }
            } else if (str.equals("definedByJavascript")) {
                b10 = 1;
            } else {
                b10 = -1;
            }
        } else if (str.equals("beginToRender")) {
            b10 = 0;
        } else {
            b10 = -1;
        }
        if (b10 == 0) {
            return zzffr.BEGIN_TO_RENDER;
        }
        if (b10 != 1) {
            return b10 != 2 ? zzffr.UNSPECIFIED : zzffr.ONE_PIXEL;
        }
        return zzffr.DEFINED_BY_JAVASCRIPT;
    }

    private static zzffs zzh(String str) {
        if ("native".equals(str)) {
            return zzffs.NATIVE;
        }
        return "javascript".equals(str) ? zzffs.JAVASCRIPT : zzffs.NONE;
    }

    @Override // com.google.android.gms.internal.ads.zzeaq
    public final sb.a zza(String str, WebView webView, String str2, String str3, String str4, zzeas zzeasVar, zzear zzearVar, String str5) {
        String strValueOf;
        String str6;
        String strConcat;
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzeC)).booleanValue() || !zzffi.zzb()) {
            return null;
        }
        zzfft zzfftVarZza = zzfft.zza("Google", str);
        zzffs zzffsVarZzh = zzh("javascript");
        zzffp zzffpVarZzf = zzf(zzearVar.toString());
        zzffs zzffsVar = zzffs.NONE;
        if (zzffsVarZzh == zzffsVar) {
            strConcat = "Omid html session error; Unable to parse impression owner: javascript";
        } else {
            if (zzffpVarZzf == null) {
                strValueOf = String.valueOf(zzearVar);
                str6 = "Omid html session error; Unable to parse creative type: ";
            } else {
                zzffs zzffsVarZzh2 = zzh(str4);
                if (zzffpVarZzf != zzffp.VIDEO || zzffsVarZzh2 != zzffsVar) {
                    return new sb.b(zzffk.zza(zzffl.zza(zzffpVarZzf, zzg(zzeasVar.toString()), zzffsVarZzh, zzffsVarZzh2, true), zzffm.zzb(zzfftVarZza, webView, str5, "")));
                }
                strValueOf = String.valueOf(str4);
                str6 = "Omid html session error; Video events owner unknown for video creative: ";
            }
            strConcat = str6.concat(strValueOf);
        }
        zzbza.zzj(strConcat);
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzeaq
    public final sb.a zzb(String str, WebView webView, String str2, String str3, String str4, String str5, zzeas zzeasVar, zzear zzearVar, String str6) {
        String strValueOf;
        String str7;
        String strConcat;
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzeC)).booleanValue() || !zzffi.zzb()) {
            return null;
        }
        zzfft zzfftVarZza = zzfft.zza(str5, str);
        zzffs zzffsVarZzh = zzh("javascript");
        zzffs zzffsVarZzh2 = zzh(str4);
        zzffp zzffpVarZzf = zzf(zzearVar.toString());
        zzffs zzffsVar = zzffs.NONE;
        if (zzffsVarZzh == zzffsVar) {
            strConcat = "Omid js session error; Unable to parse impression owner: javascript";
        } else {
            if (zzffpVarZzf == null) {
                strValueOf = String.valueOf(zzearVar);
                str7 = "Omid js session error; Unable to parse creative type: ";
            } else {
                if (zzffpVarZzf != zzffp.VIDEO || zzffsVarZzh2 != zzffsVar) {
                    return new sb.b(zzffk.zza(zzffl.zza(zzffpVarZzf, zzg(zzeasVar.toString()), zzffsVarZzh, zzffsVarZzh2, true), zzffm.zzc(zzfftVarZza, webView, str6, "")));
                }
                strValueOf = String.valueOf(str4);
                str7 = "Omid js session error; Video events owner unknown for video creative: ";
            }
            strConcat = str7.concat(strValueOf);
        }
        zzbza.zzj(strConcat);
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzeaq
    public final void zzc(sb.a aVar, View view) {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzeC)).booleanValue() && zzffi.zzb()) {
            Object objI = sb.b.I(aVar);
            if (objI instanceof zzffk) {
                ((zzffk) objI).zzd(view);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzeaq
    public final void zzd(sb.a aVar) {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzeC)).booleanValue() && zzffi.zzb()) {
            Object objI = sb.b.I(aVar);
            if (objI instanceof zzffk) {
                ((zzffk) objI).zze();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzeaq
    public final boolean zze(Context context) {
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzeC)).booleanValue()) {
            zzbza.zzj("Omid flag is disabled");
            return false;
        }
        if (zzffi.zzb()) {
            return true;
        }
        zzffi.zza(context);
        return zzffi.zzb();
    }
}
