package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaaj {
    private static final Pattern zzc = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int zza = -1;
    public int zzb = -1;

    private final boolean zzc(String str) {
        Matcher matcher = zzc.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            int i10 = zzew.zza;
            int i11 = Integer.parseInt(strGroup, 16);
            int i12 = Integer.parseInt(matcher.group(2), 16);
            if (i11 <= 0 && i12 <= 0) {
                return false;
            }
            this.zza = i11;
            this.zzb = i12;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final boolean zza() {
        return (this.zza == -1 || this.zzb == -1) ? false : true;
    }

    public final boolean zzb(zzbq zzbqVar) {
        for (int i10 = 0; i10 < zzbqVar.zza(); i10++) {
            zzbp zzbpVarZzb = zzbqVar.zzb(i10);
            if (zzbpVarZzb instanceof zzadi) {
                zzadi zzadiVar = (zzadi) zzbpVarZzb;
                if ("iTunSMPB".equals(zzadiVar.zzb) && zzc(zzadiVar.zzc)) {
                    return true;
                }
            } else if (zzbpVarZzb instanceof zzadr) {
                zzadr zzadrVar = (zzadr) zzbpVarZzb;
                if ("com.apple.iTunes".equals(zzadrVar.zza) && "iTunSMPB".equals(zzadrVar.zzb) && zzc(zzadrVar.zzc)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }
}
